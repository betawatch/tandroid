// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rkb implements kc3 {
    public final kc3 a;
    public long b;
    public Uri c;
    public Map d;

    public rkb(kc3 kc3Var) {
        kc3Var.getClass();
        this.a = kc3Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // kc3
    public final void addTransferListener(kmc kmcVar) {
        kmcVar.getClass();
        this.a.addTransferListener(kmcVar);
    }

    @Override // kc3
    public final void close() {
        this.a.close();
    }

    @Override // kc3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // kc3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // kc3
    public final long open(qc3 qc3Var) {
        kc3 kc3Var = this.a;
        this.c = qc3Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return kc3Var.open(qc3Var);
        } finally {
            Uri uri = kc3Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = kc3Var.getResponseHeaders();
        }
    }

    @Override // cc3
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
