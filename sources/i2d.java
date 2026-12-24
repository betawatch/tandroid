// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class i2d implements mc3 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public i2d(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // mc3
    public final void addTransferListener(snc sncVar) {
        this.a.addTransferListener(sncVar);
    }

    @Override // mc3
    public final void close() {
        this.a.close();
    }

    @Override // mc3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // mc3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // mc3
    public final long open(sc3 sc3Var) {
        rc3 a = sc3Var.a();
        a.e = sc3Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // ec3
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
