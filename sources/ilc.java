// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ilc implements h93 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public ilc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // h93
    public final void addTransferListener(t8c t8cVar) {
        this.a.addTransferListener(t8cVar);
    }

    @Override // h93
    public final void close() {
        this.a.close();
    }

    @Override // h93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // h93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // h93
    public final long open(n93 n93Var) {
        m93 a = n93Var.a();
        a.e = n93Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // z83
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
