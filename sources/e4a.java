// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e4a implements f95 {
    public volatile h6a a;
    public volatile long b;
    public final boolean c;

    public e4a(h6a h6aVar, long j, boolean z) {
        this.a = h6aVar;
        this.b = j;
        this.c = z;
    }

    public static e4a h(hh7 hh7Var, File file) {
        long j;
        long j2;
        if (hh7Var == null || !hh7Var.s4() || hh7Var.I0() == null) {
            return null;
        }
        long j3 = hh7Var.I0().id;
        h6a V1 = hh7Var.V1(g6a.a(j3));
        if (V1 == null) {
            return null;
        }
        long[] jArr = (long[]) g6a.a.get(Long.valueOf(j3));
        if (jArr != null) {
            j = jArr[1];
            j2 = 0;
        } else {
            j = 0;
            j2 = 0;
        }
        if (j <= j2) {
            j = (long) (hh7Var.P0() * 1000.0d);
        }
        e4a e4aVar = new e4a(V1, j, false);
        if (g6a.a(j3) <= 0) {
            g6a.b(j3, file, new xo6((Object) e4aVar, (Object) hh7Var, j3, (byte) 26));
        }
        return e4aVar;
    }

    @Override // f95
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override // f95
    public final m95 f(Context context, boolean z) {
        return new d4a(this);
    }

    @Override // q14
    public final long g(long j) {
        return j;
    }
}
