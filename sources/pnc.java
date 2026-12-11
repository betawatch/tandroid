// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pnc implements o93 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public pnc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // o93
    public final void addTransferListener(bbc bbcVar) {
        this.a.addTransferListener(bbcVar);
    }

    @Override // o93
    public final void close() {
        this.a.close();
    }

    @Override // o93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // o93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // o93
    public final long open(u93 u93Var) {
        t93 a = u93Var.a();
        a.e = u93Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // g93
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
