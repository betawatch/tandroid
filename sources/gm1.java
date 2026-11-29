// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm1 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ gm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.Xb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    zv1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                zv1Var.ta((String) obj, false);
                break;
            case 2:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    zv1Var.S1 = tL_premium_boostsStatus;
                    zv1Var.getMessagesController().H0().b(zv1Var.l6, tL_premium_boostsStatus, new gm1(zv1Var, (byte) 3));
                    break;
                }
                break;
            case 3:
                zv1Var.T1 = (wh1) obj;
                break;
            case 4:
                View view = (View) obj;
                if (!(view instanceof bd2)) {
                    if (!(view instanceof dm1)) {
                        if (!(view instanceof hg2)) {
                            if (!(view instanceof op0)) {
                                if (view instanceof er0) {
                                    view.invalidate();
                                    break;
                                }
                            } else {
                                view.invalidate();
                                break;
                            }
                        } else {
                            ((hg2) view).getTextView().setTranslationX(zv1Var.o7() / 2.0f);
                            break;
                        }
                    } else {
                        dm1 dm1Var = (dm1) view;
                        dm1Var.f0 = zv1Var.S7();
                        dm1Var.j0 = zv1Var.f8();
                        zv1Var.e8();
                        zv1Var.n7();
                        int o7 = zv1Var.o7();
                        if (dm1Var.k0 != o7) {
                            dm1Var.k0 = o7;
                            dm1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    bd2 bd2Var = (bd2) view;
                    bd2Var.W6 = zv1Var.S7();
                    bd2Var.X6 = zv1Var.f8();
                    boolean e8 = zv1Var.e8();
                    if (bd2Var.Y6 != e8) {
                        bd2Var.Y6 = e8;
                        zv1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        bd2Var.F6 = true;
                        bd2Var.forceLayout();
                        if (S >= 0) {
                            zv1Var.D0.g(S);
                        }
                    }
                    bd2Var.Z6 = zv1Var.n7();
                    int o72 = zv1Var.o7();
                    if (bd2Var.a7 != o72) {
                        bd2Var.a7 = o72;
                        bd2Var.d4();
                        bd2Var.invalidate();
                        break;
                    }
                }
                break;
            case 5:
                Long l = (Long) obj;
                m4c m4cVar = zv1Var.g2;
                if (m4cVar != null) {
                    m4cVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 6:
                zv1Var.f0.c.add(((r7) obj).getIconView());
                break;
            case 7:
                e97 e97Var = (e97) obj;
                zv1 zv1Var2 = this.b;
                zv1Var2.y5 = e97Var;
                zv1Var2.H5.k.suggested_post = e97Var.c();
                zv1Var2.bc(true, null, zv1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                break;
            case 8:
            case 9:
                zv1Var.gc((e97) obj);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = zv1.Dd;
                zv1Var.Ua(intValue);
                break;
        }
    }
}
