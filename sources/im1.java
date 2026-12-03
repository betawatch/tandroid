// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im1 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;

    public /* synthetic */ im1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.Wb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    cw1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                cw1Var.sa((String) obj, false);
                break;
            case 2:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    cw1Var.S1 = tL_premium_boostsStatus;
                    cw1Var.getMessagesController().G0().b(cw1Var.l6, tL_premium_boostsStatus, new im1(cw1Var, (byte) 4));
                    break;
                }
                break;
            case 3:
            case 9:
                cw1Var.ec((fb7) obj);
                break;
            case 4:
                cw1Var.T1 = (yh1) obj;
                break;
            case 5:
                Long l = (Long) obj;
                j7c j7cVar = cw1Var.g2;
                if (j7cVar != null) {
                    j7cVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 6:
                View view = (View) obj;
                if (!(view instanceof md2)) {
                    if (!(view instanceof fm1)) {
                        if (!(view instanceof sg2)) {
                            if (!(view instanceof mp0)) {
                                if (view instanceof cr0) {
                                    view.invalidate();
                                    break;
                                }
                            } else {
                                view.invalidate();
                                break;
                            }
                        } else {
                            ((sg2) view).getTextView().setTranslationX(cw1Var.n7() / 2.0f);
                            break;
                        }
                    } else {
                        fm1 fm1Var = (fm1) view;
                        fm1Var.f0 = cw1Var.R7();
                        fm1Var.j0 = cw1Var.e8();
                        cw1Var.d8();
                        cw1Var.m7();
                        int n7 = cw1Var.n7();
                        if (fm1Var.k0 != n7) {
                            fm1Var.k0 = n7;
                            fm1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    md2 md2Var = (md2) view;
                    md2Var.Z6 = cw1Var.R7();
                    md2Var.a7 = cw1Var.e8();
                    boolean d8 = cw1Var.d8();
                    if (md2Var.b7 != d8) {
                        md2Var.b7 = d8;
                        cw1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        md2Var.I6 = true;
                        md2Var.forceLayout();
                        if (S >= 0) {
                            cw1Var.D0.g(S);
                        }
                    }
                    md2Var.c7 = cw1Var.m7();
                    int n72 = cw1Var.n7();
                    if (md2Var.d7 != n72) {
                        md2Var.d7 = n72;
                        md2Var.e4();
                        md2Var.invalidate();
                        break;
                    }
                }
                break;
            case 7:
                cw1Var.f0.c.add(((r7) obj).getIconView());
                break;
            case 8:
                fb7 fb7Var = (fb7) obj;
                cw1 cw1Var2 = this.b;
                cw1Var2.y5 = fb7Var;
                cw1Var2.H5.k.suggested_post = fb7Var.c();
                cw1Var2.ac(true, null, cw1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = cw1.Hd;
                cw1Var.Ta(intValue);
                break;
        }
    }
}
