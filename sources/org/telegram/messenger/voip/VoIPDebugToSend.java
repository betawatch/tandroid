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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class VoIPDebugToSend {
    private final int currentAccount;
    private final HashMap<Long, Data> pending = new HashMap<>();

    public VoIPDebugToSend(int i) {
        this.currentAccount = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$done$0(pgd pgdVar, TLRPC.InputFile inputFile) {
        if (inputFile == null) {
            return;
        }
        qgd qgdVar = new qgd();
        qgdVar.peer = pgdVar.peer;
        qgdVar.file = inputFile;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(qgdVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$done$1(File file, pgd pgdVar) {
        hk4.I(this.currentAccount).i0(new pu9(this, pgdVar, (byte) 28), file.getAbsolutePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$done$2(Data data, File file, pgd pgdVar) {
        File file2 = new File(data.logPath);
        Typeface typeface = an.a;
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
                            an.h3(new yle(this, file, pgdVar, (byte) 5));
                            return;
                        }
                        gZIPOutputStream.write(bArr, 0, read);
                    }
                } finally {
                }
            } finally {
            }
        } catch (FileNotFoundException e) {
            mk4.g(e, true);
        } catch (IOException e2) {
            mk4.g(e2, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$done$3(final Data data, final pgd pgdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (a41.a) {
            mk4.b("Sent debug logs, response = " + tLObject);
        }
        if (!(tLObject instanceof TLRPC.TL_boolFalse) || TextUtils.isEmpty(data.logPath)) {
            return;
        }
        final File file = new File(w50.k(new StringBuilder(), data.logPath, ".gzip"));
        Utilities.g.b(new Runnable() { // from class: org.telegram.messenger.voip.d
            @Override // java.lang.Runnable
            public final void run() {
                VoIPDebugToSend.this.lambda$done$2(data, file, pgdVar);
            }
        });
    }

    public void done(long j, boolean z) {
        final Data remove = this.pending.remove(Long.valueOf(j));
        if (remove == null || !z) {
            return;
        }
        final pgd pgdVar = new pgd();
        l2c l2cVar = new l2c();
        pgdVar.debug = l2cVar;
        l2cVar.data = remove.state.debugLog;
        o4c o4cVar = new o4c();
        pgdVar.peer = o4cVar;
        o4cVar.access_hash = remove.access_hash;
        o4cVar.id = remove.callId;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(pgdVar, new RequestDelegate() { // from class: org.telegram.messenger.voip.c
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                VoIPDebugToSend.this.lambda$done$3(remove, pgdVar, tLObject, tL_error);
            }
        });
    }

    public void push(long j, long j2, Instance.FinalState finalState, String str) {
        if (TextUtils.isEmpty(finalState.debugLog)) {
            try {
                finalState.debugLog = VoIPService.getStringFromFile(lre.e(String.valueOf(j)));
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
    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
