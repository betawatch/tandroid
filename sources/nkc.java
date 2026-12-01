// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class nkc implements n83 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public nkc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // n83
    public final void addTransferListener(a8c a8cVar) {
        this.a.addTransferListener(a8cVar);
    }

    @Override // n83
    public final void close() {
        this.a.close();
    }

    @Override // n83
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // n83
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // n83
    public final long open(t83 t83Var) {
        s83 a = t83Var.a();
        a.e = t83Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // f83
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
