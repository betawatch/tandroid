// default package

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e56 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u56 b;

    public /* synthetic */ e56(u56 u56Var, byte b) {
        this.a = b;
        this.b = u56Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        u56 u56Var = this.b;
        switch (b) {
            case 0:
                pm.g(u56Var.X0());
                u56Var.dismiss();
                break;
            case 1:
                k56 k56Var = u56Var.y2;
                if (!k56Var.w) {
                    k56Var.y.performClick();
                    break;
                } else {
                    k56Var.r.performClick();
                    break;
                }
            case 2:
                k56 k56Var2 = u56Var.y2;
                if (!k56Var2.w) {
                    k56Var2.y.performClick();
                    break;
                } else {
                    k56Var2.r.performClick();
                    break;
                }
            default:
                u56 u56Var2 = this.b;
                int i = u56Var2.b2;
                HashSet hashSet = u56Var2.s2;
                byte b2 = 1;
                if (!u56Var2.d2) {
                    if (i == 19 || i == 32 || u56Var2.f1()) {
                        ph1 ph1Var = u56Var2.W1;
                        if (!ph1Var.a) {
                            if (!ph1Var.d || !cp0.k() || u56Var2.W1.m) {
                                u56Var2.dismiss();
                                break;
                            } else {
                                q3h.i(u56Var2.U1, u56Var2);
                                break;
                            }
                        } else {
                            u56Var2.y2.y.callOnClick();
                            ph1 ph1Var2 = u56Var2.W1;
                            if (ph1Var2.d && ph1Var2.l) {
                                pm.i3(new h56(u56Var2, b2), ph1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = u56Var2.E2;
                    if (eVar != null) {
                        th0 th0Var = new th0();
                        th0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), th0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                w8d b22 = rd7.w1(u56Var2.a).b2(Long.valueOf(yhf.h(u56Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((jlb) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, u56Var2.K0, u56Var2.getContext());
                                String G = md6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = G;
                                if (arrayList.size() == 1) {
                                    bfVar.X = pm.X2(md6.a0("ChannelLeaveAlertWithName", null, 2131752320, ((jlb) arrayList.get(0)).title));
                                } else {
                                    bfVar.X = pm.X2(md6.a0("ChatsLeaveAlert", null, 2131752099, new Object[0]));
                                }
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                alertDialog$Builder.j(md6.M0(2131742710, null), new st2(u56Var2, arrayList, b22, false, (byte) 15));
                                bfVar.show();
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    fwe.X(textView, eve.k7, u56Var2.K0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                u56Var2.c2.add((jlb) it2.next());
                            }
                            u56Var2.k1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    u56Var2.l1(null);
                    break;
                } else {
                    u56Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
