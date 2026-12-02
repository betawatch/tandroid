// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm1 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ hm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.Wb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    bw1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                bw1Var.sa((String) obj, false);
                break;
            case 2:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    bw1Var.S1 = tL_premium_boostsStatus;
                    bw1Var.getMessagesController().G0().b(bw1Var.l6, tL_premium_boostsStatus, new hm1(bw1Var, (byte) 3));
                    break;
                }
                break;
            case 3:
                bw1Var.T1 = (xh1) obj;
                break;
            case 4:
                View view = (View) obj;
                if (!(view instanceof ld2)) {
                    if (!(view instanceof em1)) {
                        if (!(view instanceof rg2)) {
                            if (!(view instanceof lp0)) {
                                if (view instanceof br0) {
                                    view.invalidate();
                                    break;
                                }
                            } else {
                                view.invalidate();
                                break;
                            }
                        } else {
                            ((rg2) view).getTextView().setTranslationX(bw1Var.n7() / 2.0f);
                            break;
                        }
                    } else {
                        em1 em1Var = (em1) view;
                        em1Var.f0 = bw1Var.R7();
                        em1Var.j0 = bw1Var.e8();
                        bw1Var.d8();
                        bw1Var.m7();
                        int n7 = bw1Var.n7();
                        if (em1Var.k0 != n7) {
                            em1Var.k0 = n7;
                            em1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    ld2 ld2Var = (ld2) view;
                    ld2Var.Z6 = bw1Var.R7();
                    ld2Var.a7 = bw1Var.e8();
                    boolean d8 = bw1Var.d8();
                    if (ld2Var.b7 != d8) {
                        ld2Var.b7 = d8;
                        bw1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        ld2Var.I6 = true;
                        ld2Var.forceLayout();
                        if (S >= 0) {
                            bw1Var.D0.g(S);
                        }
                    }
                    ld2Var.c7 = bw1Var.m7();
                    int n72 = bw1Var.n7();
                    if (ld2Var.d7 != n72) {
                        ld2Var.d7 = n72;
                        ld2Var.e4();
                        ld2Var.invalidate();
                        break;
                    }
                }
                break;
            case 5:
                Long l = (Long) obj;
                j7c j7cVar = bw1Var.g2;
                if (j7cVar != null) {
                    j7cVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 6:
                bw1Var.f0.c.add(((r7) obj).getIconView());
                break;
            case 7:
                eb7 eb7Var = (eb7) obj;
                bw1 bw1Var2 = this.b;
                bw1Var2.y5 = eb7Var;
                bw1Var2.H5.k.suggested_post = eb7Var.c();
                bw1Var2.ac(true, null, bw1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                break;
            case 8:
            case 9:
                bw1Var.fc((eb7) obj);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = bw1.Ed;
                bw1Var.Ta(intValue);
                break;
        }
    }
}
