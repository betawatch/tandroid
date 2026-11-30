// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p06 extends lx3 {
    public final /* synthetic */ b16 D1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p06(b16 b16Var, Context context, c06 c06Var) {
        super(c06Var, context, false, false);
        this.D1 = b16Var;
    }

    @Override // lx3
    public final boolean F0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        ic1 ic1Var = this.D1.P1;
        return ic1Var != null && ic1Var.c();
    }
}
