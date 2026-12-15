// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class a56 extends b04 {
    public final /* synthetic */ m56 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a56(m56 m56Var, Context context, n46 n46Var) {
        super(n46Var, context, false, false);
        this.z1 = m56Var;
    }

    @Override // b04
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        td1 td1Var = this.z1.A1;
        return td1Var != null && td1Var.c();
    }
}
