// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ke3 implements g95 {
    public final le3 a;
    public final lq2 b;

    public ke3(le3 le3Var, lq2 lq2Var) {
        this.a = le3Var;
        this.b = lq2Var;
    }

    @Override // g95
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override // g95
    public final n95 f(Context context, boolean z) {
        return new me3(context, this.a, this.b);
    }

    @Override // r14
    public final long g(long j) {
        return j;
    }
}
