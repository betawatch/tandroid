// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nle implements ec3 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public nle(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // ec3
    public final void addTransferListener(w6e w6eVar) {
        this.a.addTransferListener(w6eVar);
    }

    @Override // ec3
    public final void close() {
        this.a.close();
    }

    @Override // ec3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // ec3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // ec3
    public final long open(kc3 kc3Var) {
        jc3 a = kc3Var.a();
        a.e = kc3Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // wb3
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
