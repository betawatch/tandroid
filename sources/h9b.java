// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class h9b implements g93 {
    public final g93 a;
    public long b;
    public Uri c;
    public Map d;

    public h9b(g93 g93Var) {
        g93Var.getClass();
        this.a = g93Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // g93
    public final void addTransferListener(hac hacVar) {
        hacVar.getClass();
        this.a.addTransferListener(hacVar);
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
