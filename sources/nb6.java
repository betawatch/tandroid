// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nb6 extends d44 {
    public final /* synthetic */ zb6 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb6(zb6 zb6Var, Context context, za6 za6Var) {
        super(za6Var, context, false, false);
        this.C1 = zb6Var;
    }

    @Override // d44
    public final boolean A0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        kf1 kf1Var = this.C1.E1;
        return kf1Var != null && kf1Var.c();
    }
}
