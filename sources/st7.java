// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class st7 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new st7());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        int i;
        fq6 fq6Var = (fq6) view;
        long j = iicVar.y;
        fq6Var.setDelegate(new m12((smc) iicVar.H, j, (byte) 10));
        TLRPC.Chat M0 = mj7.s1(glc.t0).M0(Long.valueOf(j));
        fq6Var.c(M0, M0 != null ? M0.title : "", (M0 == null || (i = M0.participants_count) <= 0) ? ii6.M0(2131752282, null) : ii6.H(',', "Subscribers", i), z);
    }

    @Override // hic
    public final boolean c(iic iicVar, iic iicVar2) {
        return iicVar.y == iicVar2.y;
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        fq6 fq6Var = new fq6(context, 6, 2, true, aybVar);
        for (int i2 = 0; i2 < fq6Var.getChildCount(); i2++) {
            View childAt = fq6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && ii6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = bm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(ii6.a0 ? bm.M(2.7f) : -bm.M(2.7f));
                childAt.setBackground(eyb.c0(eyb.u0(eyb.c6, aybVar), 1, -1));
            }
        }
        return fq6Var;
    }

    @Override // hic
    public final boolean e(iic iicVar, iic iicVar2) {
        return iicVar.y == iicVar2.y;
    }

    @Override // hic
    public final boolean f() {
        return true;
    }
}
