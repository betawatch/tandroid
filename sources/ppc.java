// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ppc implements ca3 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public ppc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // ca3
    public final void addTransferListener(bdc bdcVar) {
        this.a.addTransferListener(bdcVar);
    }

    @Override // ca3
    public final void close() {
        this.a.close();
    }

    @Override // ca3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // ca3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // ca3
    public final long open(ia3 ia3Var) {
        ha3 a = ia3Var.a();
        a.e = ia3Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // u93
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
