// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sl1 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ sl1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.nc(true, false);
                if (((Boolean) obj).booleanValue()) {
                    ku1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                ku1Var.Da((String) obj, false);
                break;
            case 2:
            case 10:
                ku1Var.wc((s77) obj);
                break;
            case 3:
                usd usdVar = (usd) obj;
                if (usdVar != null) {
                    ku1Var.W1 = usdVar;
                    ku1Var.getMessagesController().I0().W(ku1Var.q6, usdVar, new sl1(ku1Var, (byte) 4));
                    break;
                }
                break;
            case 4:
                ku1Var.X1 = (ph1) obj;
                break;
            case 5:
                View view = (View) obj;
                if (!(view instanceof nb2)) {
                    if (!(view instanceof pl1)) {
                        if (!(view instanceof ne2)) {
                            if (!(view instanceof zp0)) {
                                if (view instanceof pr0) {
                                    view.invalidate();
                                    break;
                                }
                            } else {
                                view.invalidate();
                                break;
                            }
                        } else {
                            ((ne2) view).getTextView().setTranslationX(ku1Var.x7() / 2.0f);
                            break;
                        }
                    } else {
                        pl1 pl1Var = (pl1) view;
                        pl1Var.H = ku1Var.a8();
                        pl1Var.L = ku1Var.p8();
                        int x7 = ku1Var.x7();
                        if (pl1Var.M != x7) {
                            pl1Var.M = x7;
                            pl1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    nb2 nb2Var = (nb2) view;
                    nb2Var.e7 = ku1Var.a8();
                    nb2Var.f7 = ku1Var.p8();
                    boolean o8 = ku1Var.o8();
                    if (nb2Var.g7 != o8) {
                        nb2Var.g7 = o8;
                        ku1Var.E0.getClass();
                        int U = RecyclerView.U(view);
                        nb2Var.L6 = true;
                        nb2Var.forceLayout();
                        if (U >= 0) {
                            ku1Var.H0.g(U);
                        }
                    }
                    nb2Var.h7 = ku1Var.w7();
                    int x72 = ku1Var.x7();
                    if (nb2Var.i7 != x72) {
                        nb2Var.i7 = x72;
                        nb2Var.A4();
                        nb2Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                Long l = (Long) obj;
                c8f c8fVar = ku1Var.k2;
                if (c8fVar != null) {
                    c8fVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 7:
                if (ku1Var.getParentActivity() != null && ku1Var.fragmentView != null) {
                    d41.b0(ku1Var).o(c41.h, ku1Var.Na).j();
                    break;
                }
                break;
            case 8:
                ku1Var.j0.c.add(((t7) obj).getIconView());
                break;
            case 9:
                s77 s77Var = (s77) obj;
                ku1 ku1Var2 = this.b;
                ku1Var2.D5 = s77Var;
                ku1Var2.M5.k.suggested_post = s77Var.c();
                ku1Var2.rc(true, null, ku1Var2.M5, null, null, true, 0, null, false, 0L, null, true);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = ku1.Yd;
                ku1Var.eb(intValue);
                break;
        }
    }
}
