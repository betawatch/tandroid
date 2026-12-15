// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm1 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ pm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.Vb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    gw1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                gw1Var.pa((String) obj, false);
                break;
            case 2:
            case 9:
                gw1Var.ec((sd7) obj);
                break;
            case 3:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    gw1Var.S1 = tL_premium_boostsStatus;
                    gw1Var.getMessagesController().G0().b(gw1Var.l6, tL_premium_boostsStatus, new pm1(gw1Var, (byte) 4));
                    break;
                }
                break;
            case 4:
                gw1Var.T1 = (ii1) obj;
                break;
            case 5:
                View view = (View) obj;
                if (!(view instanceof yd2)) {
                    if (!(view instanceof lm1)) {
                        if (!(view instanceof jh2)) {
                            if (!(view instanceof xp0)) {
                                if (view instanceof nr0) {
                                    view.invalidate();
                                    break;
                                }
                            } else {
                                view.invalidate();
                                break;
                            }
                        } else {
                            ((jh2) view).getTextView().setTranslationX(gw1Var.l7() / 2.0f);
                            break;
                        }
                    } else {
                        lm1 lm1Var = (lm1) view;
                        lm1Var.E = gw1Var.O7();
                        lm1Var.I = gw1Var.b8();
                        int l7 = gw1Var.l7();
                        if (lm1Var.J != l7) {
                            lm1Var.J = l7;
                            lm1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    yd2 yd2Var = (yd2) view;
                    yd2Var.b7 = gw1Var.O7();
                    yd2Var.c7 = gw1Var.b8();
                    boolean a8 = gw1Var.a8();
                    if (yd2Var.d7 != a8) {
                        yd2Var.d7 = a8;
                        gw1Var.A0.getClass();
                        int T = RecyclerView.T(view);
                        yd2Var.I6 = true;
                        yd2Var.forceLayout();
                        if (T >= 0) {
                            gw1Var.D0.g(T);
                        }
                    }
                    yd2Var.e7 = gw1Var.k7();
                    int l72 = gw1Var.l7();
                    if (yd2Var.f7 != l72) {
                        yd2Var.f7 = l72;
                        yd2Var.i4();
                        yd2Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                Long l = (Long) obj;
                vbc vbcVar = gw1Var.g2;
                if (vbcVar != null) {
                    vbcVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 7:
                gw1Var.f0.c.add(((t7) obj).getIconView());
                break;
            case 8:
                sd7 sd7Var = (sd7) obj;
                gw1 gw1Var2 = this.b;
                gw1Var2.y5 = sd7Var;
                gw1Var2.H5.k.suggested_post = sd7Var.c();
                gw1Var2.Zb(true, null, gw1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = gw1.Pd;
                gw1Var.Qa(intValue);
                break;
        }
    }
}
