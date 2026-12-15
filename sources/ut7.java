// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ut7 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new ut7());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        int i;
        hq6 hq6Var = (hq6) view;
        long j = kicVar.y;
        hq6Var.setDelegate(new m12((vmc) kicVar.H, j, (byte) 10));
        TLRPC.Chat M0 = oj7.s1(ilc.t0).M0(Long.valueOf(j));
        hq6Var.c(M0, M0 != null ? M0.title : "", (M0 == null || (i = M0.participants_count) <= 0) ? ki6.M0(2131752282, null) : ki6.H(',', "Subscribers", i), z);
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        return kicVar.y == kicVar2.y;
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        hq6 hq6Var = new hq6(context, 6, 2, true, cybVar);
        for (int i2 = 0; i2 < hq6Var.getChildCount(); i2++) {
            View childAt = hq6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && ki6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = bm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(ki6.a0 ? bm.M(2.7f) : -bm.M(2.7f));
                childAt.setBackground(gyb.c0(gyb.u0(gyb.c6, cybVar), 1, -1));
            }
        }
        return hq6Var;
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.y == kicVar2.y;
    }

    @Override // jic
    public final boolean f() {
        return true;
    }
}
