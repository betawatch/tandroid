// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ mp1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pr1 pr1Var;
        nb2 nb2Var;
        n57 primaryMessageObject;
        a9c a9cVar;
        byte b = this.a;
        nb2 nb2Var2 = null;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.i6 = null;
                if (ku1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ku1Var.Na, ku1Var.getParentActivity());
                    boolean T = lc2.T(ku1Var.e);
                    bf bfVar = alertDialog$Builder.a;
                    if (!T || ku1Var.e.megagroup) {
                        bfVar.X = md6.M0(2131748725, null);
                        bfVar.V = md6.M0(2131748724, null);
                    } else {
                        bfVar.X = md6.M0(2131748727, null);
                        bfVar.V = md6.M0(2131748726, null);
                    }
                    alertDialog$Builder.j(md6.M0(2131748723, null), new ql1(ku1Var, (byte) 6));
                    alertDialog$Builder.g(md6.M0(2131752532, null), new ql1(ku1Var, (byte) 7));
                    ku1Var.showDialog(bfVar);
                    break;
                }
                break;
            case 1:
                ku1Var.r5();
                break;
            case 2:
                ku1Var.d5();
                break;
            case 3:
                if (!e.hasSheets(ku1Var) && (pr1Var = ku1Var.e0) != null) {
                    pr1Var.setFieldFocused(true);
                    ku1Var.e0.v1();
                    break;
                }
                break;
            case 4:
                ku1Var.Yd();
                ku1Var.W7();
                pm.e0(ku1Var.E0, new sl1(ku1Var, (byte) 5));
                ku1Var.N5();
                ir1 ir1Var = ku1Var.q3;
                if (ir1Var != null) {
                    ir1Var.setTranslationX(ku1Var.x7() / 2.0f);
                }
                hr1 hr1Var = ku1Var.r3;
                if (hr1Var != null) {
                    hr1Var.setTranslationX(ku1Var.x7() / 2.0f);
                }
                FrameLayout frameLayout = ku1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(ku1Var.x7() / 2.0f);
                }
                ku1Var.l5();
                ku1Var.M5();
                break;
            case 5:
                a5f l0 = a5f.l0(-ku1Var.q6, 0L);
                l0.H = ku1Var;
                ku1Var.presentFragment(l0);
                break;
            case 6:
                FrameLayout.LayoutParams e = f2i.e(-1, -2, 87);
                e.bottomMargin = ku1Var.e0.getMeasuredHeight();
                ku1Var.q1.addView(ku1Var.R1, e);
                ku1Var.R1.setTranslationY(-pm.n);
                ku1Var.R1.q(0.0f, ku1Var.e0.getEmojiButton().getX() + pm.M(22.0f));
                ku1Var.R1.y();
                break;
            case 7:
                int i = ku1.Yd;
                ku1Var.s5();
                break;
            case 8:
                int i2 = ku1.Yd;
                if (ku1Var.S1 == null) {
                    for (int childCount = ku1Var.E0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = ku1Var.E0.getChildAt(childCount);
                        if ((childAt instanceof nb2) && (primaryMessageObject = (nb2Var = (nb2) childAt).getPrimaryMessageObject()) != null && (a9cVar = primaryMessageObject.k) != null && a9cVar.via_business_bot_id != 0) {
                            nb2Var2 = nb2Var;
                        }
                    }
                    ku1Var.mc(nb2Var2);
                    break;
                }
                break;
            case 9:
                int i3 = ku1.Yd;
                ku1Var.sb();
                break;
            default:
                if (ku1Var.getParentLayout() != null) {
                    n6f.U0(ku1Var);
                    break;
                }
                break;
        }
    }
}
