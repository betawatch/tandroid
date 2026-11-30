// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fjc implements t73 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public fjc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // t73
    public final void addTransferListener(t6c t6cVar) {
        this.a.addTransferListener(t6cVar);
    }

    @Override // t73
    public final void close() {
        this.a.close();
    }

    @Override // t73
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // t73
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // t73
    public final long open(z73 z73Var) {
        y73 a = z73Var.a();
        a.e = z73Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // l73
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
