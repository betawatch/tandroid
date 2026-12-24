// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class l5a implements m95 {
    public volatile n7a a;
    public volatile long b;
    public final boolean c;

    public l5a(n7a n7aVar, long j, boolean z) {
        this.a = n7aVar;
        this.b = j;
        this.c = z;
    }

    public static l5a h(fi7 fi7Var, File file) {
        long j;
        long j2;
        if (fi7Var == null || !fi7Var.s4() || fi7Var.I0() == null) {
            return null;
        }
        long j3 = fi7Var.I0().id;
        n7a V1 = fi7Var.V1(m7a.a(j3));
        if (V1 == null) {
            return null;
        }
        long[] jArr = (long[]) m7a.a.get(Long.valueOf(j3));
        if (jArr != null) {
            j = jArr[1];
            j2 = 0;
        } else {
            j = 0;
            j2 = 0;
        }
        if (j <= j2) {
            j = (long) (fi7Var.P0() * 1000.0d);
        }
        l5a l5aVar = new l5a(V1, j, false);
        if (m7a.a(j3) <= 0) {
            m7a.b(j3, file, new gp6((Object) l5aVar, (Object) fi7Var, j3, (byte) 26));
        }
        return l5aVar;
    }

    @Override // m95
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override // m95
    public final t95 f(Context context, boolean z) {
        return new k5a(this);
    }

    @Override // w14
    public final long g(long j) {
        return j;
    }
}
