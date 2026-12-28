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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class VoIPDebugToSend {
    private final int currentAccount;
    private final HashMap<Long, Data> pending = new HashMap<>();

    public VoIPDebugToSend(int i) {
        this.currentAccount = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$done$0(n8e n8eVar, p3c p3cVar) {
        if (p3cVar == null) {
            return;
        }
        o8e o8eVar = new o8e();
        o8eVar.peer = n8eVar.peer;
        o8eVar.file = p3cVar;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(o8eVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$done$1(File file, n8e n8eVar) {
        og4.I(this.currentAccount).i0(new jl9(this, n8eVar, (byte) 28), file.getAbsolutePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$done$2(Data data, File file, n8e n8eVar) {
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
                            nm.h3(new ocf(this, file, n8eVar, (byte) 4));
                            return;
                        }
                        gZIPOutputStream.write(bArr, 0, read);
                    }
                } finally {
                }
            } finally {
            }
        } catch (FileNotFoundException e) {
            tg4.g(e, true);
        } catch (IOException e2) {
            tg4.g(e2, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$done$3(final Data data, final n8e n8eVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (y21.a) {
            tg4.b("Sent debug logs, response = " + tLObject);
        }
        if (!emb.d(hqb.a, tLObject) || TextUtils.isEmpty(data.logPath)) {
            return;
        }
        final File file = new File(h50.k(new StringBuilder(), data.logPath, ".gzip"));
        Utilities.g.b(new Runnable() { // from class: org.telegram.messenger.voip.d
            @Override // java.lang.Runnable
            public final void run() {
                VoIPDebugToSend.this.lambda$done$2(data, file, n8eVar);
            }
        });
    }

    public void done(long j, boolean z) {
        final Data remove = this.pending.remove(Long.valueOf(j));
        if (remove == null || !z) {
            return;
        }
        final n8e n8eVar = new n8e();
        vxb vxbVar = new vxb();
        n8eVar.debug = vxbVar;
        vxbVar.data = remove.state.debugLog;
        d6c d6cVar = new d6c();
        n8eVar.peer = d6cVar;
        d6cVar.access_hash = remove.access_hash;
        d6cVar.id = remove.callId;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(n8eVar, new RequestDelegate() { // from class: org.telegram.messenger.voip.c
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                VoIPDebugToSend.this.lambda$done$3(remove, n8eVar, tLObject, tL_error);
            }
        });
    }

    public void push(long j, long j2, Instance.FinalState finalState, String str) {
        if (TextUtils.isEmpty(finalState.debugLog)) {
            try {
                finalState.debugLog = VoIPService.getStringFromFile(yhf.e(String.valueOf(j)));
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
    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
