// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sjb implements ib3 {
    public final ib3 a;
    public long b;
    public Uri c;
    public Map d;

    public sjb(ib3 ib3Var) {
        ib3Var.getClass();
        this.a = ib3Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // ib3
    public final void addTransferListener(olc olcVar) {
        olcVar.getClass();
        this.a.addTransferListener(olcVar);
    }

    @Override // ib3
    public final void close() {
        this.a.close();
    }

    @Override // ib3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // ib3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // ib3
    public final long open(ob3 ob3Var) {
        ib3 ib3Var = this.a;
        this.c = ob3Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return ib3Var.open(ob3Var);
        } finally {
            Uri uri = ib3Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = ib3Var.getResponseHeaders();
        }
    }

    @Override // ab3
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
