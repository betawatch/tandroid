// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mab implements q93 {
    public final q93 a;
    public long b;
    public Uri c;
    public Map d;

    public mab(q93 q93Var) {
        q93Var.getClass();
        this.a = q93Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // q93
    public final void addTransferListener(hbc hbcVar) {
        hbcVar.getClass();
        this.a.addTransferListener(hbcVar);
    }

    @Override // q93
    public final void close() {
        this.a.close();
    }

    @Override // q93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // q93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // q93
    public final long open(w93 w93Var) {
        q93 q93Var = this.a;
        this.c = w93Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return q93Var.open(w93Var);
        } finally {
            Uri uri = q93Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = q93Var.getResponseHeaders();
        }
    }

    @Override // i93
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
