// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo1 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ bo1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                qx1Var.lc(true, false);
                if (((Boolean) obj).booleanValue()) {
                    qx1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                qx1Var.Da((String) obj, false);
                break;
            case 2:
            case 10:
                qx1Var.uc((wj7) obj);
                break;
            case 3:
                goc gocVar = (goc) obj;
                if (gocVar != null) {
                    qx1Var.W1 = gocVar;
                    qx1Var.getMessagesController().I0().b(qx1Var.q6, gocVar, new bo1(qx1Var, (byte) 4));
                    break;
                }
                break;
            case 4:
                qx1Var.X1 = (tj1) obj;
                break;
            case 5:
                View view = (View) obj;
                if (!(view instanceof vf2)) {
                    if (!(view instanceof yn1)) {
                        if (!(view instanceof gj2)) {
                            if (!(view instanceof ir0)) {
                                if (view instanceof ys0) {
                                    view.invalidate();
                                    break;
                                }
                            } else {
                                view.invalidate();
                                break;
                            }
                        } else {
                            ((gj2) view).getTextView().setTranslationX(qx1Var.x7() / 2.0f);
                            break;
                        }
                    } else {
                        yn1 yn1Var = (yn1) view;
                        yn1Var.H = qx1Var.a8();
                        yn1Var.L = qx1Var.p8();
                        int x7 = qx1Var.x7();
                        if (yn1Var.M != x7) {
                            yn1Var.M = x7;
                            yn1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    vf2 vf2Var = (vf2) view;
                    vf2Var.e7 = qx1Var.a8();
                    vf2Var.f7 = qx1Var.p8();
                    boolean o8 = qx1Var.o8();
                    if (vf2Var.g7 != o8) {
                        vf2Var.g7 = o8;
                        qx1Var.E0.getClass();
                        int U = RecyclerView.U(view);
                        vf2Var.L6 = true;
                        vf2Var.forceLayout();
                        if (U >= 0) {
                            qx1Var.H0.g(U);
                        }
                    }
                    vf2Var.h7 = qx1Var.w7();
                    int x72 = qx1Var.x7();
                    if (vf2Var.i7 != x72) {
                        vf2Var.i7 = x72;
                        vf2Var.w4();
                        vf2Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                Long l = (Long) obj;
                z3e z3eVar = qx1Var.k2;
                if (z3eVar != null) {
                    z3eVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 7:
                if (qx1Var.getParentActivity() != null && qx1Var.fragmentView != null) {
                    w51.b0(qx1Var).o(v51.h, qx1Var.Na).j();
                    break;
                }
                break;
            case 8:
                qx1Var.j0.c.add(((t7) obj).getIconView());
                break;
            case 9:
                wj7 wj7Var = (wj7) obj;
                qx1 qx1Var2 = this.b;
                qx1Var2.D5 = wj7Var;
                qx1Var2.M5.k.suggested_post = wj7Var.c();
                qx1Var2.pc(true, null, qx1Var2.M5, null, null, true, 0, null, false, 0L, null, true);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = qx1.Yd;
                qx1Var.eb(intValue);
                break;
        }
    }
}
