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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class VoIPDebugToSend {
    private final int currentAccount;
    private final HashMap<Long, Data> pending = new HashMap<>();

    public VoIPDebugToSend(int i) {
        this.currentAccount = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$done$0(tke tkeVar, qzb qzbVar) {
        if (qzbVar == null) {
            return;
        }
        uke ukeVar = new uke();
        ukeVar.peer = tkeVar.peer;
        ukeVar.file = qzbVar;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(ukeVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$done$1(File file, tke tkeVar) {
        sc4.I(this.currentAccount).i0(new qe9(this, tkeVar, (byte) 28), file.getAbsolutePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$done$2(Data data, File file, tke tkeVar) {
        File file2 = new File(data.logPath);
        Typeface typeface = pm.a;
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
                            pm.h3(new gmf(this, file, tkeVar, (byte) 6));
                            return;
                        }
                        gZIPOutputStream.write(bArr, 0, read);
                    }
                } finally {
                }
            } finally {
            }
        } catch (FileNotFoundException e) {
            xc4.g(e, true);
        } catch (IOException e2) {
            xc4.g(e2, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$done$3(final Data data, final tke tkeVar, TLObject tLObject, bvb bvbVar) {
        if (i21.a) {
            xc4.b("Sent debug logs, response = " + tLObject);
        }
        if (!dja.b(xfb.a, tLObject) || TextUtils.isEmpty(data.logPath)) {
            return;
        }
        final File file = new File(b50.k(new StringBuilder(), data.logPath, ".gzip"));
        Utilities.g.b(new Runnable() { // from class: org.telegram.messenger.voip.c
            @Override // java.lang.Runnable
            public final void run() {
                VoIPDebugToSend.this.lambda$done$2(data, file, tkeVar);
            }
        });
    }

    public void done(long j, boolean z) {
        final Data remove = this.pending.remove(Long.valueOf(j));
        if (remove == null || !z) {
            return;
        }
        final tke tkeVar = new tke();
        vpb vpbVar = new vpb();
        tkeVar.debug = vpbVar;
        vpbVar.data = remove.state.debugLog;
        f3c f3cVar = new f3c();
        tkeVar.peer = f3cVar;
        f3cVar.access_hash = remove.access_hash;
        f3cVar.id = remove.callId;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tkeVar, new RequestDelegate() { // from class: org.telegram.messenger.voip.d
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                VoIPDebugToSend.this.lambda$done$3(remove, tkeVar, tLObject, bvbVar);
            }
        });
    }

    public void push(long j, long j2, Instance.FinalState finalState, String str) {
        if (TextUtils.isEmpty(finalState.debugLog)) {
            try {
                finalState.debugLog = VoIPService.getStringFromFile(efi.e(String.valueOf(j)));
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
    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
