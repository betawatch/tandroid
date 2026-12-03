// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hlc implements g93 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public hlc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // g93
    public final void addTransferListener(s8c s8cVar) {
        this.a.addTransferListener(s8cVar);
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
        l93 a = m93Var.a();
        a.e = m93Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // y83
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
