// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ rm1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.lc(true, false);
                if (((Boolean) obj).booleanValue()) {
                    yv1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                yv1Var.Da((String) obj, false);
                break;
            case 2:
            case 10:
                yv1Var.uc((hd7) obj);
                break;
            case 3:
                ahd ahdVar = (ahd) obj;
                if (ahdVar != null) {
                    yv1Var.W1 = ahdVar;
                    yv1Var.getMessagesController().I0().b(yv1Var.q6, ahdVar, new rm1(yv1Var, (byte) 4));
                    break;
                }
                break;
            case 4:
                yv1Var.X1 = (ji1) obj;
                break;
            case 5:
                View view = (View) obj;
                if (!(view instanceof od2)) {
                    if (!(view instanceof om1)) {
                        if (!(view instanceof ug2)) {
                            if (!(view instanceof kq0)) {
                                if (view instanceof as0) {
                                    view.invalidate();
                                    break;
                                }
                            } else {
                                view.invalidate();
                                break;
                            }
                        } else {
                            ((ug2) view).getTextView().setTranslationX(yv1Var.x7() / 2.0f);
                            break;
                        }
                    } else {
                        om1 om1Var = (om1) view;
                        om1Var.H = yv1Var.a8();
                        om1Var.L = yv1Var.p8();
                        int x7 = yv1Var.x7();
                        if (om1Var.M != x7) {
                            om1Var.M = x7;
                            om1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    od2 od2Var = (od2) view;
                    od2Var.e7 = yv1Var.a8();
                    od2Var.f7 = yv1Var.p8();
                    boolean o8 = yv1Var.o8();
                    if (od2Var.g7 != o8) {
                        od2Var.g7 = o8;
                        yv1Var.E0.getClass();
                        int U = RecyclerView.U(view);
                        od2Var.L6 = true;
                        od2Var.forceLayout();
                        if (U >= 0) {
                            yv1Var.H0.g(U);
                        }
                    }
                    od2Var.h7 = yv1Var.w7();
                    int x72 = yv1Var.x7();
                    if (od2Var.i7 != x72) {
                        od2Var.i7 = x72;
                        od2Var.w4();
                        od2Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                Long l = (Long) obj;
                nwe nweVar = yv1Var.k2;
                if (nweVar != null) {
                    nweVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 7:
                if (yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
                    u41.b0(yv1Var).o(t41.h, yv1Var.Na).j();
                    break;
                }
                break;
            case 8:
                yv1Var.j0.c.add(((r7) obj).getIconView());
                break;
            case 9:
                hd7 hd7Var = (hd7) obj;
                yv1 yv1Var2 = this.b;
                yv1Var2.D5 = hd7Var;
                yv1Var2.M5.k.suggested_post = hd7Var.c();
                yv1Var2.pc(true, null, yv1Var2.M5, null, null, true, 0, null, false, 0L, null, true);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = yv1.Yd;
                yv1Var.eb(intValue);
                break;
        }
    }
}
