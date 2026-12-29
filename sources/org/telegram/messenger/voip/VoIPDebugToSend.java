package org.telegram.messenger.voip;

import android.graphics.Typeface;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.Instance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class VoIPDebugToSend {
    private final int currentAccount;
    private final HashMap<Long, Data> pending = new HashMap<>();

    public VoIPDebugToSend(int i) {
        this.currentAccount = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$done$0(kbe kbeVar, g6c g6cVar) {
        if (g6cVar == null) {
            return;
        }
        lbe lbeVar = new lbe();
        lbeVar.peer = kbeVar.peer;
        lbeVar.file = g6cVar;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(lbeVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$done$1(File file, kbe kbeVar) {
        pg4.I(this.currentAccount).i0(new yn9(this, kbeVar, (byte) 28), file.getAbsolutePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$done$2(Data data, File file, kbe kbeVar) {
        File file2 = new File(data.logPath);
        Typeface typeface = nm.a;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
                try {
                    byte[] bArr = new byte[TLObject.FLAG_13];
                    while (true) {
                        int read = bufferedInputStream.read(bArr);
                        if (read == -1) {
                            gZIPOutputStream.close();
                            bufferedInputStream.close();
                            nm.h3(new def(this, file, kbeVar, (byte) 6));
                            return;
                        }
                        gZIPOutputStream.write(bArr, 0, read);
                    }
                } finally {
                }
            } finally {
            }
        } catch (FileNotFoundException e) {
            ug4.g(e, true);
        } catch (IOException e2) {
            ug4.g(e2, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$done$3(final Data data, final kbe kbeVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (z21.a) {
            ug4.b("Sent debug logs, response = " + tLObject);
        }
        if (!mob.d(psb.a, tLObject) || TextUtils.isEmpty(data.logPath)) {
            return;
        }
        final File file = new File(h50.k(new StringBuilder(), data.logPath, ".gzip"));
        Utilities.g.b(new Runnable() { // from class: org.telegram.messenger.voip.d
            @Override // java.lang.Runnable
            public final void run() {
                VoIPDebugToSend.this.lambda$done$2(data, file, kbeVar);
            }
        });
    }

    public void done(long j, boolean z) {
        final Data remove = this.pending.remove(Long.valueOf(j));
        if (remove == null || !z) {
            return;
        }
        final kbe kbeVar = new kbe();
        d0c d0cVar = new d0c();
        kbeVar.debug = d0cVar;
        d0cVar.data = remove.state.debugLog;
        u8c u8cVar = new u8c();
        kbeVar.peer = u8cVar;
        u8cVar.access_hash = remove.access_hash;
        u8cVar.id = remove.callId;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(kbeVar, new RequestDelegate() { // from class: org.telegram.messenger.voip.c
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                VoIPDebugToSend.this.lambda$done$3(remove, kbeVar, tLObject, tL_error);
            }
        });
    }

    public void push(long j, long j2, Instance.FinalState finalState, String str) {
        if (TextUtils.isEmpty(finalState.debugLog)) {
            try {
                finalState.debugLog = VoIPService.getStringFromFile(ulf.e(String.valueOf(j)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Data data = new Data(this, 0);
        data.callId = j;
        data.access_hash = j2;
        data.state = finalState;
        data.logPath = str;
        this.pending.put(Long.valueOf(j), data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    final class Data {
        long access_hash;
        long callId;
        String logPath;
        Instance.FinalState state;

        private Data() {
        }

        public /* synthetic */ Data(VoIPDebugToSend voIPDebugToSend, int i) {
            this();
        }
    }
}
