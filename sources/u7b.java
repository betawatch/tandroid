// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class u7b implements h93 {
    public final h93 a;
    public long b;
    public Uri c;
    public Map d;

    public u7b(h93 h93Var) {
        h93Var.getClass();
        this.a = h93Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // h93
    public final void addTransferListener(t8c t8cVar) {
        t8cVar.getClass();
        this.a.addTransferListener(t8cVar);
    }

    @Override // h93
    public final void close() {
        this.a.close();
    }

    @Override // h93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // h93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // h93
    public final long open(n93 n93Var) {
        h93 h93Var = this.a;
        this.c = n93Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return h93Var.open(n93Var);
        } finally {
            Uri uri = h93Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = h93Var.getResponseHeaders();
        }
    }

    @Override // z83
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
