// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ ur1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        du1 du1Var;
        vf2 vf2Var;
        hh7 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        byte b2 = 5;
        vf2 vf2Var2 = null;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                qx1Var.i6 = null;
                if (qx1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qx1Var.Na, qx1Var.getParentActivity());
                    boolean T = xg2.T(qx1Var.e);
                    df dfVar = alertDialog$Builder.a;
                    if (!T || qx1Var.e.megagroup) {
                        dfVar.X = oo6.M0(2131748725, null);
                        dfVar.V = oo6.M0(2131748724, null);
                    } else {
                        dfVar.X = oo6.M0(2131748727, null);
                        dfVar.V = oo6.M0(2131748726, null);
                    }
                    alertDialog$Builder.j(oo6.M0(2131748723, null), new ao1(qx1Var, b2));
                    alertDialog$Builder.g(oo6.M0(2131752532, null), new ao1(qx1Var, (byte) 6));
                    qx1Var.showDialog(dfVar);
                    break;
                }
                break;
            case 1:
                qx1Var.r5();
                break;
            case 2:
                qx1Var.d5();
                break;
            case 3:
                if (!e.hasSheets(qx1Var) && (du1Var = qx1Var.e0) != null) {
                    du1Var.setFieldFocused(true);
                    qx1Var.e0.u1();
                    break;
                }
                break;
            case 4:
                qx1Var.Wd();
                qx1Var.W7();
                an.e0(qx1Var.E0, new bo1(qx1Var, b2));
                qx1Var.N5();
                ut1 ut1Var = qx1Var.q3;
                if (ut1Var != null) {
                    ut1Var.setTranslationX(qx1Var.x7() / 2.0f);
                }
                tt1 tt1Var = qx1Var.r3;
                if (tt1Var != null) {
                    tt1Var.setTranslationX(qx1Var.x7() / 2.0f);
                }
                FrameLayout frameLayout = qx1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(qx1Var.x7() / 2.0f);
                }
                qx1Var.l5();
                qx1Var.M5();
                break;
            case 5:
                n0e n0 = n0e.n0(-qx1Var.q6, 0L);
                n0.H = qx1Var;
                qx1Var.presentFragment(n0);
                break;
            case 6:
                FrameLayout.LayoutParams e = hyg.e(-1, -2, 87);
                e.bottomMargin = qx1Var.e0.getMeasuredHeight();
                qx1Var.q1.addView(qx1Var.R1, e);
                qx1Var.R1.setTranslationY(-an.n);
                qx1Var.R1.q(0.0f, qx1Var.e0.getEmojiButton().getX() + an.M(22.0f));
                qx1Var.R1.y();
                break;
            case 7:
                int i = qx1.Yd;
                qx1Var.s5();
                break;
            case 8:
                int i2 = qx1.Yd;
                if (qx1Var.S1 == null) {
                    for (int childCount = qx1Var.E0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = qx1Var.E0.getChildAt(childCount);
                        if ((childAt instanceof vf2) && (primaryMessageObject = (vf2Var = (vf2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            vf2Var2 = vf2Var;
                        }
                    }
                    qx1Var.kc(vf2Var2);
                    break;
                }
                break;
            case 9:
                int i3 = qx1.Yd;
                qx1Var.sb();
                break;
            default:
                if (qx1Var.getParentLayout() != null) {
                    h2e.U0(qx1Var);
                    break;
                }
                break;
        }
    }
}
