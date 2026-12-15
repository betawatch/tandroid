// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rt7 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new rt7());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        int i;
        eq6 eq6Var = (eq6) view;
        long j = gicVar.y;
        eq6Var.setDelegate(new m12((qmc) gicVar.H, j, (byte) 10));
        TLRPC.Chat M0 = lj7.s1(dlc.t0).M0(Long.valueOf(j));
        eq6Var.c(M0, M0 != null ? M0.title : "", (M0 == null || (i = M0.participants_count) <= 0) ? hi6.M0(2131752282, null) : hi6.H(',', "Subscribers", i), z);
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        return gicVar.y == gicVar2.y;
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        eq6 eq6Var = new eq6(context, 6, 2, true, yxbVar);
        for (int i2 = 0; i2 < eq6Var.getChildCount(); i2++) {
            View childAt = eq6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && hi6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = bm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(hi6.a0 ? bm.M(2.7f) : -bm.M(2.7f));
                childAt.setBackground(cyb.c0(cyb.u0(cyb.c6, yxbVar), 1, -1));
            }
        }
        return eq6Var;
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.y == gicVar2.y;
    }

    @Override // fic
    public final boolean f() {
        return true;
    }
}
