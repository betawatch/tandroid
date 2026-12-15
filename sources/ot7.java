// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ot7 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new ot7());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        int i;
        cq6 cq6Var = (cq6) view;
        long j = zhcVar.y;
        cq6Var.setDelegate(new m12((jmc) zhcVar.H, j, (byte) 10));
        TLRPC.Chat M0 = ij7.s1(wkc.t0).M0(Long.valueOf(j));
        cq6Var.c(M0, M0 != null ? M0.title : "", (M0 == null || (i = M0.participants_count) <= 0) ? fi6.M0(2131752282, null) : fi6.H(',', "Subscribers", i), z);
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.y == zhcVar2.y;
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        cq6 cq6Var = new cq6(context, 6, 2, true, rxbVar);
        for (int i2 = 0; i2 < cq6Var.getChildCount(); i2++) {
            View childAt = cq6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && fi6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = bm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(fi6.a0 ? bm.M(2.7f) : -bm.M(2.7f));
                childAt.setBackground(vxb.c0(vxb.u0(vxb.c6, rxbVar), 1, -1));
            }
        }
        return cq6Var;
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.y == zhcVar2.y;
    }

    @Override // yhc
    public final boolean f() {
        return true;
    }
}
