// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j56 extends w04 {
    public final /* synthetic */ u56 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j56(u56 u56Var, Context context, v46 v46Var) {
        super(v46Var, context, false, false);
        this.C1 = u56Var;
    }

    @Override // w04
    public final boolean A0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        wd1 wd1Var = this.C1.E1;
        return wd1Var != null && wd1Var.c();
    }
}
