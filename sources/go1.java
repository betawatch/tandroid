// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class go1 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;

    public /* synthetic */ go1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.ic(true, false);
                if (((Boolean) obj).booleanValue()) {
                    wx1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                wx1Var.Aa((String) obj, false);
                break;
            case 2:
            case 10:
                wx1Var.rc((fk7) obj);
                break;
            case 3:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    wx1Var.W1 = tL_premium_boostsStatus;
                    wx1Var.getMessagesController().I0().b(wx1Var.p6, tL_premium_boostsStatus, new go1(wx1Var, (byte) 4));
                    break;
                }
                break;
            case 4:
                wx1Var.X1 = (yj1) obj;
                break;
            case 5:
                View view = (View) obj;
                if (!(view instanceof dg2)) {
                    if (!(view instanceof do1)) {
                        if (!(view instanceof oj2)) {
                            if (!(view instanceof mr0)) {
                                if (view instanceof ct0) {
                                    view.invalidate();
                                    break;
                                }
                            } else {
                                view.invalidate();
                                break;
                            }
                        } else {
                            ((oj2) view).getTextView().setTranslationX(wx1Var.u7() / 2.0f);
                            break;
                        }
                    } else {
                        do1 do1Var = (do1) view;
                        do1Var.H = wx1Var.X7();
                        do1Var.L = wx1Var.m8();
                        int u7 = wx1Var.u7();
                        if (do1Var.M != u7) {
                            do1Var.M = u7;
                            do1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    dg2 dg2Var = (dg2) view;
                    dg2Var.e7 = wx1Var.X7();
                    dg2Var.f7 = wx1Var.m8();
                    boolean l8 = wx1Var.l8();
                    if (dg2Var.g7 != l8) {
                        dg2Var.g7 = l8;
                        wx1Var.E0.getClass();
                        int U = RecyclerView.U(view);
                        dg2Var.L6 = true;
                        dg2Var.forceLayout();
                        if (U >= 0) {
                            wx1Var.H0.g(U);
                        }
                    }
                    dg2Var.h7 = wx1Var.t7();
                    int u72 = wx1Var.u7();
                    if (dg2Var.i7 != u72) {
                        dg2Var.i7 = u72;
                        dg2Var.v4();
                        dg2Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                Long l = (Long) obj;
                ykc ykcVar = wx1Var.k2;
                if (ykcVar != null) {
                    ykcVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 7:
                if (wx1Var.getParentActivity() != null && wx1Var.fragmentView != null) {
                    b61.b0(wx1Var).o(a61.h, wx1Var.Ma).j();
                    break;
                }
                break;
            case 8:
                wx1Var.j0.c.add(((t7) obj).getIconView());
                break;
            case 9:
                fk7 fk7Var = (fk7) obj;
                wx1 wx1Var2 = this.b;
                wx1Var2.C5 = fk7Var;
                wx1Var2.L5.k.suggested_post = fk7Var.c();
                wx1Var2.mc(true, null, wx1Var2.L5, null, null, true, 0, null, false, 0L, null, true);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = wx1.Xd;
                wx1Var.bb(intValue);
                break;
        }
    }
}
