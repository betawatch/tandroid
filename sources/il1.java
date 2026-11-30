// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class il1 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ il1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.Vb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    cv1Var.finishFragment();
                    break;
                }
                break;
            case 1:
                cv1Var.sa((String) obj, false);
                break;
            case 2:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    cv1Var.S1 = tL_premium_boostsStatus;
                    cv1Var.getMessagesController().G0().b(cv1Var.l6, tL_premium_boostsStatus, new il1(cv1Var, (byte) 3));
                    break;
                }
                break;
            case 3:
                cv1Var.T1 = (yg1) obj;
                break;
            case 4:
                View view = (View) obj;
                if (!(view instanceof ec2)) {
                    if (!(view instanceof fl1)) {
                        if (!(view instanceof kf2)) {
                            if (!(view instanceof oo0)) {
                                if (view instanceof eq0) {
                                    view.invalidate();
                                    break;
                                }
                            } else {
                                view.invalidate();
                                break;
                            }
                        } else {
                            ((kf2) view).getTextView().setTranslationX(cv1Var.n7() / 2.0f);
                            break;
                        }
                    } else {
                        fl1 fl1Var = (fl1) view;
                        fl1Var.f0 = cv1Var.R7();
                        fl1Var.j0 = cv1Var.e8();
                        cv1Var.d8();
                        cv1Var.m7();
                        int n7 = cv1Var.n7();
                        if (fl1Var.k0 != n7) {
                            fl1Var.k0 = n7;
                            fl1Var.invalidate();
                            break;
                        }
                    }
                } else {
                    ec2 ec2Var = (ec2) view;
                    ec2Var.W6 = cv1Var.R7();
                    ec2Var.X6 = cv1Var.e8();
                    boolean d8 = cv1Var.d8();
                    if (ec2Var.Y6 != d8) {
                        ec2Var.Y6 = d8;
                        cv1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        ec2Var.F6 = true;
                        ec2Var.forceLayout();
                        if (S >= 0) {
                            cv1Var.D0.g(S);
                        }
                    }
                    ec2Var.Z6 = cv1Var.m7();
                    int n72 = cv1Var.n7();
                    if (ec2Var.a7 != n72) {
                        ec2Var.a7 = n72;
                        ec2Var.d4();
                        ec2Var.invalidate();
                        break;
                    }
                }
                break;
            case 5:
                Long l = (Long) obj;
                c4c c4cVar = cv1Var.g2;
                if (c4cVar != null) {
                    c4cVar.k(l.longValue(), true);
                    break;
                }
                break;
            case 6:
                cv1Var.f0.c.add(((r7) obj).getIconView());
                break;
            case 7:
                i87 i87Var = (i87) obj;
                cv1 cv1Var2 = this.b;
                cv1Var2.y5 = i87Var;
                cv1Var2.H5.k.suggested_post = i87Var.c();
                cv1Var2.Zb(true, null, cv1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                break;
            case 8:
            case 9:
                cv1Var.ec((i87) obj);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = cv1.Bd;
                cv1Var.Ta(intValue);
                break;
        }
    }
}
