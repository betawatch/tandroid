// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jn9 implements p05 {
    public volatile jp9 a;
    public volatile long b;
    public final boolean c;

    public jn9(jp9 jp9Var, long j, boolean z) {
        this.a = jp9Var;
        this.b = j;
        this.c = z;
    }

    public static jn9 h(n57 n57Var, File file) {
        long j;
        long j2;
        if (n57Var == null || !n57Var.u4() || n57Var.I0() == null) {
            return null;
        }
        long j3 = n57Var.I0().id;
        jp9 W1 = n57Var.W1(ip9.a(j3));
        if (W1 == null) {
            return null;
        }
        long[] jArr = (long[]) ip9.a.get(Long.valueOf(j3));
        if (jArr != null) {
            j = jArr[1];
            j2 = 0;
        } else {
            j = 0;
            j2 = 0;
        }
        if (j <= j2) {
            j = (long) (n57Var.P0() * 1000.0d);
        }
        jn9 jn9Var = new jn9(W1, j, false);
        if (ip9.a(j3) <= 0) {
            ip9.b(j3, file, new vd6((Object) jn9Var, (Object) n57Var, j3, (byte) 27));
        }
        return jn9Var;
    }

    @Override // p05
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override // p05
    public final w05 f(Context context, boolean z) {
        return new in9(this);
    }

    @Override // ov3
    public final long g(long j) {
        return j;
    }
}
