// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hab implements o93 {
    public final o93 a;
    public long b;
    public Uri c;
    public Map d;

    public hab(o93 o93Var) {
        o93Var.getClass();
        this.a = o93Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // o93
    public final void addTransferListener(bbc bbcVar) {
        bbcVar.getClass();
        this.a.addTransferListener(bbcVar);
    }

    @Override // o93
    public final void close() {
        this.a.close();
    }

    @Override // o93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // o93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // o93
    public final long open(u93 u93Var) {
        o93 o93Var = this.a;
        this.c = u93Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return o93Var.open(u93Var);
        } finally {
            Uri uri = o93Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = o93Var.getResponseHeaders();
        }
    }

    @Override // g93
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
