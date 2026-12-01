// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ul1 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ ul1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.Vb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    ov1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                ov1Var.ra((String) obj, false);
                break;
            case 2:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    ov1Var.S1 = tL_premium_boostsStatus;
                    ov1Var.getMessagesController().G0().b(ov1Var.l6, tL_premium_boostsStatus, new ul1(ov1Var, (byte) 3));
                    break;
                }
                break;
            case 3:
                ov1Var.T1 = (kh1) obj;
                break;
            case 4:
                View view = (View) obj;
                if (!(view instanceof yc2)) {
                    if (!(view instanceof rl1)) {
                        if (!(view instanceof eg2)) {
                            if (!(view instanceof zo0)) {
                                if (view instanceof pq0) {
                                    view.invalidate();
                                    break;
                                }
                            } else {
                                view.invalidate();
                                break;
                            }
                        } else {
                            ((eg2) view).getTextView().setTranslationX(ov1Var.m7() / 2.0f);
                            break;
                        }
                    } else {
                        rl1 rl1Var = (rl1) view;
                        rl1Var.f0 = ov1Var.Q7();
                        rl1Var.j0 = ov1Var.d8();
                        ov1Var.c8();
                        ov1Var.l7();
                        int m7 = ov1Var.m7();
                        if (rl1Var.k0 != m7) {
                            rl1Var.k0 = m7;
                            rl1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    yc2 yc2Var = (yc2) view;
                    yc2Var.W6 = ov1Var.Q7();
                    yc2Var.X6 = ov1Var.d8();
                    boolean c8 = ov1Var.c8();
                    if (yc2Var.Y6 != c8) {
                        yc2Var.Y6 = c8;
                        ov1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        yc2Var.F6 = true;
                        yc2Var.forceLayout();
                        if (S >= 0) {
                            ov1Var.D0.g(S);
                        }
                    }
                    yc2Var.Z6 = ov1Var.l7();
                    int m72 = ov1Var.m7();
                    if (yc2Var.a7 != m72) {
                        yc2Var.a7 = m72;
                        yc2Var.d4();
                        yc2Var.invalidate();
                        break;
                    }
                }
                break;
            case 5:
                Long l = (Long) obj;
                o6c o6cVar = ov1Var.g2;
                if (o6cVar != null) {
                    o6cVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 6:
                ov1Var.f0.c.add(((r7) obj).getIconView());
                break;
            case 7:
                la7 la7Var = (la7) obj;
                ov1 ov1Var2 = this.b;
                ov1Var2.y5 = la7Var;
                ov1Var2.H5.k.suggested_post = la7Var.c();
                ov1Var2.Zb(true, null, ov1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                break;
            case 8:
            case 9:
                ov1Var.dc((la7) obj);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = ov1.Ed;
                ov1Var.Sa(intValue);
                break;
        }
    }
}
