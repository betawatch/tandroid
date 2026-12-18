// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn1 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;

    public /* synthetic */ kn1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.dc(true, false);
                if (((Boolean) obj).booleanValue()) {
                    zw1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                zw1Var.wa((String) obj, false);
                break;
            case 2:
            case 10:
                zw1Var.lc((ij7) obj);
                break;
            case 3:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    zw1Var.V1 = tL_premium_boostsStatus;
                    zw1Var.getMessagesController().G0().b(zw1Var.o6, tL_premium_boostsStatus, new kn1(zw1Var, (byte) 4));
                    break;
                }
                break;
            case 4:
                zw1Var.W1 = (cj1) obj;
                break;
            case 5:
                View view = (View) obj;
                if (!(view instanceof bf2)) {
                    if (!(view instanceof hn1)) {
                        if (!(view instanceof mi2)) {
                            if (!(view instanceof nq0)) {
                                if (view instanceof ds0) {
                                    view.invalidate();
                                    break;
                                }
                            } else {
                                view.invalidate();
                                break;
                            }
                        } else {
                            ((mi2) view).getTextView().setTranslationX(zw1Var.s7() / 2.0f);
                            break;
                        }
                    } else {
                        hn1 hn1Var = (hn1) view;
                        hn1Var.H = zw1Var.V7();
                        hn1Var.L = zw1Var.i8();
                        int s7 = zw1Var.s7();
                        if (hn1Var.M != s7) {
                            hn1Var.M = s7;
                            hn1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    bf2 bf2Var = (bf2) view;
                    bf2Var.e7 = zw1Var.V7();
                    bf2Var.f7 = zw1Var.i8();
                    boolean h8 = zw1Var.h8();
                    if (bf2Var.g7 != h8) {
                        bf2Var.g7 = h8;
                        zw1Var.D0.getClass();
                        int U = RecyclerView.U(view);
                        bf2Var.L6 = true;
                        bf2Var.forceLayout();
                        if (U >= 0) {
                            zw1Var.G0.g(U);
                        }
                    }
                    bf2Var.h7 = zw1Var.r7();
                    int s72 = zw1Var.s7();
                    if (bf2Var.i7 != s72) {
                        bf2Var.i7 = s72;
                        bf2Var.l4();
                        bf2Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                Long l = (Long) obj;
                ekc ekcVar = zw1Var.j2;
                if (ekcVar != null) {
                    ekcVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 7:
                if (zw1Var.getParentActivity() != null && zw1Var.fragmentView != null) {
                    d51.b0(zw1Var).o(c51.h, zw1Var.Ka).j();
                    break;
                }
                break;
            case 8:
                zw1Var.i0.c.add(((t7) obj).getIconView());
                break;
            case 9:
                ij7 ij7Var = (ij7) obj;
                zw1 zw1Var2 = this.b;
                zw1Var2.B5 = ij7Var;
                zw1Var2.K5.k.suggested_post = ij7Var.c();
                zw1Var2.hc(true, null, zw1Var2.K5, null, null, true, 0, null, false, 0L, null, true);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = zw1.Td;
                zw1Var.Xa(intValue);
                break;
        }
    }
}
