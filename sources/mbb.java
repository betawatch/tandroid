// default package

import android.media.MediaDataSource;
import android.net.Uri;
import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mbb extends MediaDataSource {
    public final Uri a;
    public final long b;
    public volatile je4 c;
    public long d = -1;
    public volatile boolean e;

    public mbb(long j, Uri uri) {
        this.a = uri;
        this.b = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.e = true;
        je4 je4Var = this.c;
        if (je4Var != null) {
            try {
                je4Var.close();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return this.b;
    }

    @Override // android.media.MediaDataSource
    public final synchronized int readAt(long j, byte[] bArr, int i, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        if (j >= this.b) {
            return -1;
        }
        if (i2 == 0) {
            return 0;
        }
        if (this.c == null || j != this.d) {
            je4 je4Var = this.c;
            this.c = null;
            if (je4Var != null) {
                je4Var.close();
            }
            je4 je4Var2 = new je4();
            je4Var2.open(new z73(j, this.a));
            this.c = je4Var2;
            this.d = j;
        }
        int read = this.c.read(bArr, i, i2);
        if (this.e) {
            throw new IOException("closed");
        }
        if (read <= 0) {
            return read == 0 ? 0 : -1;
        }
        this.d += read;
        return read;
    }
}
