// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class uff implements i93 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public uff(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // i93
    public final void addTransferListener(b1f b1fVar) {
        this.a.addTransferListener(b1fVar);
    }

    @Override // i93
    public final void close() {
        this.a.close();
    }

    @Override // i93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // i93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // i93
    public final long open(o93 o93Var) {
        n93 a = o93Var.a();
        a.e = o93Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // a93
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
