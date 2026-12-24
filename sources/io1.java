// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io1 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;

    public /* synthetic */ io1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.hc(true, false);
                if (((Boolean) obj).booleanValue()) {
                    yx1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                yx1Var.za((String) obj, false);
                break;
            case 2:
            case 10:
                yx1Var.qc((uk7) obj);
                break;
            case 3:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    yx1Var.W1 = tL_premium_boostsStatus;
                    yx1Var.getMessagesController().H0().b(yx1Var.p6, tL_premium_boostsStatus, new io1(yx1Var, (byte) 4));
                    break;
                }
                break;
            case 4:
                yx1Var.X1 = (ak1) obj;
                break;
            case 5:
                View view = (View) obj;
                if (!(view instanceof eg2)) {
                    if (!(view instanceof fo1)) {
                        if (!(view instanceof qj2)) {
                            if (!(view instanceof nr0)) {
                                if (view instanceof dt0) {
                                    view.invalidate();
                                    break;
                                }
                            } else {
                                view.invalidate();
                                break;
                            }
                        } else {
                            ((qj2) view).getTextView().setTranslationX(yx1Var.u7() / 2.0f);
                            break;
                        }
                    } else {
                        fo1 fo1Var = (fo1) view;
                        fo1Var.H = yx1Var.X7();
                        fo1Var.L = yx1Var.l8();
                        int u7 = yx1Var.u7();
                        if (fo1Var.M != u7) {
                            fo1Var.M = u7;
                            fo1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    eg2 eg2Var = (eg2) view;
                    eg2Var.e7 = yx1Var.X7();
                    eg2Var.f7 = yx1Var.l8();
                    boolean k8 = yx1Var.k8();
                    if (eg2Var.g7 != k8) {
                        eg2Var.g7 = k8;
                        yx1Var.E0.getClass();
                        int U = RecyclerView.U(view);
                        eg2Var.L6 = true;
                        eg2Var.forceLayout();
                        if (U >= 0) {
                            yx1Var.H0.g(U);
                        }
                    }
                    eg2Var.h7 = yx1Var.t7();
                    int u72 = yx1Var.u7();
                    if (eg2Var.i7 != u72) {
                        eg2Var.i7 = u72;
                        eg2Var.v4();
                        eg2Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                Long l = (Long) obj;
                imc imcVar = yx1Var.k2;
                if (imcVar != null) {
                    imcVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 7:
                if (yx1Var.getParentActivity() != null && yx1Var.fragmentView != null) {
                    d61.b0(yx1Var).o(c61.h, yx1Var.Ma).j();
                    break;
                }
                break;
            case 8:
                yx1Var.j0.c.add(((t7) obj).getIconView());
                break;
            case 9:
                uk7 uk7Var = (uk7) obj;
                yx1 yx1Var2 = this.b;
                yx1Var2.C5 = uk7Var;
                yx1Var2.L5.k.suggested_post = uk7Var.c();
                yx1Var2.lc(true, null, yx1Var2.L5, null, null, true, 0, null, false, 0L, null, true);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = yx1.Xd;
                yx1Var.ab(intValue);
                break;
        }
    }
}
