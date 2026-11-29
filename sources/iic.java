// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class iic implements p83 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public iic(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // p83
    public final void addTransferListener(w5c w5cVar) {
        this.a.addTransferListener(w5cVar);
    }

    @Override // p83
    public final void close() {
        this.a.close();
    }

    @Override // p83
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // p83
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // p83
    public final long open(v83 v83Var) {
        u83 a = v83Var.a();
        a.e = v83Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // h83
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
