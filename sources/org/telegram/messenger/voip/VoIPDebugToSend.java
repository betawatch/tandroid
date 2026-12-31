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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class VoIPDebugToSend {
    private final int currentAccount;
    private final HashMap<Long, Data> pending = new HashMap<>();

    public VoIPDebugToSend(int i) {
        this.currentAccount = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$done$0(lke lkeVar, k1c k1cVar) {
        if (k1cVar == null) {
            return;
        }
        mke mkeVar = new mke();
        mkeVar.peer = lkeVar.peer;
        mkeVar.file = k1cVar;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(mkeVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$done$1(File file, lke lkeVar) {
        le4.I(this.currentAccount).i0(new li9(this, lkeVar, (byte) 28), file.getAbsolutePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$done$2(Data data, File file, lke lkeVar) {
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
                            pm.h3(new gmf(this, file, lkeVar, (byte) 6));
                            return;
                        }
                        gZIPOutputStream.write(bArr, 0, read);
                    }
                } finally {
                }
            } finally {
            }
        } catch (FileNotFoundException e) {
            qe4.g(e, true);
        } catch (IOException e2) {
            qe4.g(e2, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$done$3(final Data data, final lke lkeVar, TLObject tLObject, jxb jxbVar) {
        if (n21.a) {
            qe4.b("Sent debug logs, response = " + tLObject);
        }
        if (!loa.d(flb.a, tLObject) || TextUtils.isEmpty(data.logPath)) {
            return;
        }
        final File file = new File(c50.k(new StringBuilder(), data.logPath, ".gzip"));
        Utilities.g.b(new Runnable() { // from class: org.telegram.messenger.voip.c
            @Override // java.lang.Runnable
            public final void run() {
                VoIPDebugToSend.this.lambda$done$2(data, file, lkeVar);
            }
        });
    }

    public void done(long j, boolean z) {
        final Data remove = this.pending.remove(Long.valueOf(j));
        if (remove == null || !z) {
            return;
        }
        final lke lkeVar = new lke();
        nub nubVar = new nub();
        lkeVar.debug = nubVar;
        nubVar.data = remove.state.debugLog;
        v4c v4cVar = new v4c();
        lkeVar.peer = v4cVar;
        v4cVar.access_hash = remove.access_hash;
        v4cVar.id = remove.callId;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(lkeVar, new RequestDelegate() { // from class: org.telegram.messenger.voip.d
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                VoIPDebugToSend.this.lambda$done$3(remove, lkeVar, tLObject, jxbVar);
            }
        });
    }

    public void push(long j, long j2, Instance.FinalState finalState, String str) {
        if (TextUtils.isEmpty(finalState.debugLog)) {
            try {
                finalState.debugLog = VoIPService.getStringFromFile(pei.e(String.valueOf(j)));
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
    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
