// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm1 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ sm1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.nc(true, false);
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
                yv1Var.wc((ne7) obj);
                break;
            case 3:
                ujd ujdVar = (ujd) obj;
                if (ujdVar != null) {
                    yv1Var.W1 = ujdVar;
                    yv1Var.getMessagesController().I0().b(yv1Var.q6, ujdVar, new sm1(yv1Var, (byte) 4));
                    break;
                }
                break;
            case 4:
                yv1Var.X1 = (ki1) obj;
                break;
            case 5:
                View view = (View) obj;
                if (!(view instanceof pd2)) {
                    if (!(view instanceof pm1)) {
                        if (!(view instanceof vg2)) {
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
                            ((vg2) view).getTextView().setTranslationX(yv1Var.x7() / 2.0f);
                            break;
                        }
                    } else {
                        pm1 pm1Var = (pm1) view;
                        pm1Var.H = yv1Var.a8();
                        pm1Var.L = yv1Var.p8();
                        int x7 = yv1Var.x7();
                        if (pm1Var.M != x7) {
                            pm1Var.M = x7;
                            pm1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    pd2 pd2Var = (pd2) view;
                    pd2Var.e7 = yv1Var.a8();
                    pd2Var.f7 = yv1Var.p8();
                    boolean o8 = yv1Var.o8();
                    if (pd2Var.g7 != o8) {
                        pd2Var.g7 = o8;
                        yv1Var.E0.getClass();
                        int U = RecyclerView.U(view);
                        pd2Var.L6 = true;
                        pd2Var.forceLayout();
                        if (U >= 0) {
                            yv1Var.H0.g(U);
                        }
                    }
                    pd2Var.h7 = yv1Var.w7();
                    int x72 = yv1Var.x7();
                    if (pd2Var.i7 != x72) {
                        pd2Var.i7 = x72;
                        pd2Var.A4();
                        pd2Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                Long l = (Long) obj;
                rze rzeVar = yv1Var.k2;
                if (rzeVar != null) {
                    rzeVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 7:
                if (yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
                    v41.b0(yv1Var).o(u41.h, yv1Var.Na).j();
                    break;
                }
                break;
            case 8:
                yv1Var.j0.c.add(((r7) obj).getIconView());
                break;
            case 9:
                ne7 ne7Var = (ne7) obj;
                yv1 yv1Var2 = this.b;
                yv1Var2.D5 = ne7Var;
                yv1Var2.M5.k.suggested_post = ne7Var.c();
                yv1Var2.rc(true, null, yv1Var2.M5, null, null, true, 0, null, false, 0L, null, true);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = yv1.Yd;
                yv1Var.eb(intValue);
                break;
        }
    }
}
