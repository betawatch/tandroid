// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d18 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new d18());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        int i;
        sw6 sw6Var = (sw6) view;
        long j = lceVar.y;
        sw6Var.setDelegate(new e32((jhe) lceVar.H, j, (byte) 11));
        TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(j));
        sw6Var.c(O0, O0 != null ? O0.title : "", (O0 == null || (i = O0.participants_count) <= 0) ? qo6.M0(2131752247, null) : qo6.H(',', "Subscribers", i), z);
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return lceVar.y == lceVar2.y;
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        sw6 sw6Var = new sw6(6, 2, krdVar, context, true);
        for (int i2 = 0; i2 < sw6Var.getChildCount(); i2++) {
            View childAt = sw6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && qo6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = an.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(qo6.a0 ? an.M(2.7f) : -an.M(2.7f));
                childAt.setBackground(ord.d0(ord.u0(ord.c6, krdVar), 1, -1));
            }
        }
        return sw6Var;
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.y == lceVar2.y;
    }

    @Override // kce
    public final boolean f() {
        return true;
    }
}
