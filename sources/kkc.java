// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kkc implements n83 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public kkc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // n83
    public final void addTransferListener(y7c y7cVar) {
        this.a.addTransferListener(y7cVar);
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
