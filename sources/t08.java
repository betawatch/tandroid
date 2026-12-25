// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class t08 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new t08());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        int i;
        ww6 ww6Var = (ww6) view;
        long j = yrcVar.y;
        ww6Var.setDelegate(new j32((vwc) yrcVar.H, j, (byte) 10));
        TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(j));
        ww6Var.c(O0, O0 != null ? O0.title : "", (O0 == null || (i = O0.participants_count) <= 0) ? uo6.M0(2131752247, null) : uo6.H(',', "Subscribers", i), z);
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.y == yrcVar2.y;
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        ww6 ww6Var = new ww6(6, 2, z6cVar, context, true);
        for (int i2 = 0; i2 < ww6Var.getChildCount(); i2++) {
            View childAt = ww6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && uo6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = cn.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(uo6.a0 ? cn.M(2.7f) : -cn.M(2.7f));
                childAt.setBackground(d7c.d0(d7c.u0(d7c.c6, z6cVar), 1, -1));
            }
        }
        return ww6Var;
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.y == yrcVar2.y;
    }

    @Override // xrc
    public final boolean f() {
        return true;
    }
}
