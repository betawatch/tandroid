// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class u7b implements g93 {
    public final g93 a;
    public long b;
    public Uri c;
    public Map d;

    public u7b(g93 g93Var) {
        g93Var.getClass();
        this.a = g93Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // g93
    public final void addTransferListener(t8c t8cVar) {
        t8cVar.getClass();
        this.a.addTransferListener(t8cVar);
    }

    @Override // g93
    public final void close() {
        this.a.close();
    }

    @Override // g93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // g93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // g93
    public final long open(m93 m93Var) {
        g93 g93Var = this.a;
        this.c = m93Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return g93Var.open(m93Var);
        } finally {
            Uri uri = g93Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = g93Var.getResponseHeaders();
        }
    }

    @Override // y83
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
