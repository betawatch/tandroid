// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co1 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ co1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.lc(true, false);
                if (((Boolean) obj).booleanValue()) {
                    rx1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                rx1Var.Da((String) obj, false);
                break;
            case 2:
            case 10:
                rx1Var.uc((kk7) obj);
                break;
            case 3:
                opc opcVar = (opc) obj;
                if (opcVar != null) {
                    rx1Var.W1 = opcVar;
                    rx1Var.getMessagesController().I0().b(rx1Var.q6, opcVar, new co1(rx1Var, (byte) 4));
                    break;
                }
                break;
            case 4:
                rx1Var.X1 = (uj1) obj;
                break;
            case 5:
                View view = (View) obj;
                if (!(view instanceof wf2)) {
                    if (!(view instanceof zn1)) {
                        if (!(view instanceof hj2)) {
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
                            ((hj2) view).getTextView().setTranslationX(rx1Var.x7() / 2.0f);
                            break;
                        }
                    } else {
                        zn1 zn1Var = (zn1) view;
                        zn1Var.H = rx1Var.a8();
                        zn1Var.L = rx1Var.p8();
                        int x7 = rx1Var.x7();
                        if (zn1Var.M != x7) {
                            zn1Var.M = x7;
                            zn1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    wf2 wf2Var = (wf2) view;
                    wf2Var.e7 = rx1Var.a8();
                    wf2Var.f7 = rx1Var.p8();
                    boolean o8 = rx1Var.o8();
                    if (wf2Var.g7 != o8) {
                        wf2Var.g7 = o8;
                        rx1Var.E0.getClass();
                        int U = RecyclerView.U(view);
                        wf2Var.L6 = true;
                        wf2Var.forceLayout();
                        if (U >= 0) {
                            rx1Var.H0.g(U);
                        }
                    }
                    wf2Var.h7 = rx1Var.w7();
                    int x72 = rx1Var.x7();
                    if (wf2Var.i7 != x72) {
                        wf2Var.i7 = x72;
                        wf2Var.w4();
                        wf2Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                Long l = (Long) obj;
                m5e m5eVar = rx1Var.k2;
                if (m5eVar != null) {
                    m5eVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 7:
                if (rx1Var.getParentActivity() != null && rx1Var.fragmentView != null) {
                    x51.b0(rx1Var).o(w51.h, rx1Var.Na).j();
                    break;
                }
                break;
            case 8:
                rx1Var.j0.c.add(((t7) obj).getIconView());
                break;
            case 9:
                kk7 kk7Var = (kk7) obj;
                rx1 rx1Var2 = this.b;
                rx1Var2.D5 = kk7Var;
                rx1Var2.M5.k.suggested_post = kk7Var.c();
                rx1Var2.pc(true, null, rx1Var2.M5, null, null, true, 0, null, false, 0L, null, true);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = rx1.Yd;
                rx1Var.eb(intValue);
                break;
        }
    }
}
