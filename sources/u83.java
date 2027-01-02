// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u83 implements p05 {
    public final v83 a;
    public final nl2 b;

    public u83(v83 v83Var, nl2 nl2Var) {
        this.a = v83Var;
        this.b = nl2Var;
    }

    @Override // p05
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override // p05
    public final w05 f(Context context, boolean z) {
        return new w83(context, this.a, this.b);
    }

    @Override // ov3
    public final long g(long j) {
        return j;
    }
}
