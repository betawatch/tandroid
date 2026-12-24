// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm1 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ lm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.Yb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    zv1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                zv1Var.ra((String) obj, false);
                break;
            case 2:
            case 9:
                zv1Var.hc((te7) obj);
                break;
            case 3:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    zv1Var.T1 = tL_premium_boostsStatus;
                    zv1Var.getMessagesController().G0().b(zv1Var.m6, tL_premium_boostsStatus, new lm1(zv1Var, (byte) 4));
                    break;
                }
                break;
            case 4:
                zv1Var.U1 = (fi1) obj;
                break;
            case 5:
                View view = (View) obj;
                if (!(view instanceof yd2)) {
                    if (!(view instanceof im1)) {
                        if (!(view instanceof jh2)) {
                            if (!(view instanceof vp0)) {
                                if (view instanceof lr0) {
                                    view.invalidate();
                                    break;
                                }
                            } else {
                                view.invalidate();
                                break;
                            }
                        } else {
                            ((jh2) view).getTextView().setTranslationX(zv1Var.m7() / 2.0f);
                            break;
                        }
                    } else {
                        im1 im1Var = (im1) view;
                        im1Var.E = zv1Var.P7();
                        im1Var.I = zv1Var.d8();
                        int m7 = zv1Var.m7();
                        if (im1Var.J != m7) {
                            im1Var.J = m7;
                            im1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    yd2 yd2Var = (yd2) view;
                    yd2Var.b7 = zv1Var.P7();
                    yd2Var.c7 = zv1Var.d8();
                    boolean c8 = zv1Var.c8();
                    if (yd2Var.d7 != c8) {
                        yd2Var.d7 = c8;
                        zv1Var.B0.getClass();
                        int U = RecyclerView.U(view);
                        yd2Var.I6 = true;
                        yd2Var.forceLayout();
                        if (U >= 0) {
                            zv1Var.E0.g(U);
                        }
                    }
                    yd2Var.e7 = zv1Var.l7();
                    int m72 = zv1Var.m7();
                    if (yd2Var.f7 != m72) {
                        yd2Var.f7 = m72;
                        yd2Var.s4();
                        yd2Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                Long l = (Long) obj;
                kec kecVar = zv1Var.h2;
                if (kecVar != null) {
                    kecVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 7:
                zv1Var.g0.c.add(((t7) obj).getIconView());
                break;
            case 8:
                te7 te7Var = (te7) obj;
                zv1 zv1Var2 = this.b;
                zv1Var2.z5 = te7Var;
                zv1Var2.I5.k.suggested_post = te7Var.c();
                zv1Var2.cc(true, null, zv1Var2.I5, null, null, true, 0, null, false, 0L, null, true);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = zv1.Sd;
                zv1Var.Sa(intValue);
                break;
        }
    }
}
