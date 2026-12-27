// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kkb implements dc3 {
    public final dc3 a;
    public long b;
    public Uri c;
    public Map d;

    public kkb(dc3 dc3Var) {
        dc3Var.getClass();
        this.a = dc3Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // dc3
    public final void addTransferListener(k5e k5eVar) {
        k5eVar.getClass();
        this.a.addTransferListener(k5eVar);
    }

    @Override // dc3
    public final void close() {
        this.a.close();
    }

    @Override // dc3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // dc3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // dc3
    public final long open(jc3 jc3Var) {
        dc3 dc3Var = this.a;
        this.c = jc3Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return dc3Var.open(jc3Var);
        } finally {
            Uri uri = dc3Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = dc3Var.getResponseHeaders();
        }
    }

    @Override // vb3
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
