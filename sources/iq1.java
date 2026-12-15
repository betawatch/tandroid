// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ iq1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ws1 ws1Var;
        yd2 yd2Var;
        db7 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.j5();
                break;
            case 1:
                gw1Var.V4();
                break;
            case 2:
                if (!e.hasSheets(gw1Var) && (ws1Var = gw1Var.a0) != null) {
                    ws1Var.setFieldFocused(true);
                    gw1Var.a0.n1();
                    break;
                }
                break;
            case 3:
                gw1Var.Ed();
                gw1Var.K7();
                bm.e0(gw1Var.A0, new pm1(gw1Var, (byte) 5));
                gw1Var.F5();
                ns1 ns1Var = gw1Var.m3;
                if (ns1Var != null) {
                    ns1Var.setTranslationX(gw1Var.l7() / 2.0f);
                }
                ms1 ms1Var = gw1Var.n3;
                if (ms1Var != null) {
                    ms1Var.setTranslationX(gw1Var.l7() / 2.0f);
                }
                FrameLayout frameLayout = gw1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(gw1Var.l7() / 2.0f);
                }
                gw1Var.d5();
                gw1Var.E5();
                break;
            case 4:
                j8c g0 = j8c.g0(-gw1Var.l6, 0L);
                g0.E = gw1Var;
                gw1Var.presentFragment(g0);
                break;
            case 5:
                FrameLayout.LayoutParams e = l3f.e(-1, -2, 87);
                e.bottomMargin = gw1Var.a0.getMeasuredHeight();
                gw1Var.m1.addView(gw1Var.N1, e);
                gw1Var.N1.setTranslationY(-bm.n);
                gw1Var.N1.p(0.0f, gw1Var.a0.getEmojiButton().getX() + bm.M(22.0f));
                gw1Var.N1.w();
                break;
            case 6:
                int i = gw1.Pd;
                gw1Var.k5();
                break;
            case 7:
                int i2 = gw1.Pd;
                if (gw1Var.O1 == null) {
                    yd2 yd2Var2 = null;
                    for (int childCount = gw1Var.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = gw1Var.A0.getChildAt(childCount);
                        if ((childAt instanceof yd2) && (primaryMessageObject = (yd2Var = (yd2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            yd2Var2 = yd2Var;
                        }
                    }
                    gw1Var.Ub(yd2Var2);
                    break;
                }
                break;
            case 8:
                int i3 = gw1.Pd;
                gw1Var.eb();
                break;
            default:
                if (gw1Var.getParentLayout() != null) {
                    dac.N0(gw1Var);
                    break;
                }
                break;
        }
    }
}
