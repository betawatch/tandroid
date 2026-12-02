// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ul1 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ ul1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.Wb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    ov1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                ov1Var.sa((String) obj, false);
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
                            ((eg2) view).getTextView().setTranslationX(ov1Var.n7() / 2.0f);
                            break;
                        }
                    } else {
                        rl1 rl1Var = (rl1) view;
                        rl1Var.f0 = ov1Var.R7();
                        rl1Var.j0 = ov1Var.e8();
                        ov1Var.d8();
                        ov1Var.m7();
                        int n7 = ov1Var.n7();
                        if (rl1Var.k0 != n7) {
                            rl1Var.k0 = n7;
                            rl1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    yc2 yc2Var = (yc2) view;
                    yc2Var.W6 = ov1Var.R7();
                    yc2Var.X6 = ov1Var.e8();
                    boolean d8 = ov1Var.d8();
                    if (yc2Var.Y6 != d8) {
                        yc2Var.Y6 = d8;
                        ov1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        yc2Var.F6 = true;
                        yc2Var.forceLayout();
                        if (S >= 0) {
                            ov1Var.D0.g(S);
                        }
                    }
                    yc2Var.Z6 = ov1Var.m7();
                    int n72 = ov1Var.n7();
                    if (yc2Var.a7 != n72) {
                        yc2Var.a7 = n72;
                        yc2Var.d4();
                        yc2Var.invalidate();
                        break;
                    }
                }
                break;
            case 5:
                Long l = (Long) obj;
                q6c q6cVar = ov1Var.g2;
                if (q6cVar != null) {
                    q6cVar.k(l.longValue(), true);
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
                ov1Var2.ac(true, null, ov1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                break;
            case 8:
            case 9:
                ov1Var.ec((la7) obj);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = ov1.Ed;
                ov1Var.Ta(intValue);
                break;
        }
    }
}
