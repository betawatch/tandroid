// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class enc implements l93 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public enc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // l93
    public final void addTransferListener(nac nacVar) {
        this.a.addTransferListener(nacVar);
    }

    @Override // l93
    public final void close() {
        this.a.close();
    }

    @Override // l93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // l93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // l93
    public final long open(r93 r93Var) {
        q93 a = r93Var.a();
        a.e = r93Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // d93
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
