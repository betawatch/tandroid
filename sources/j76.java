// default package

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class j76 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z76 b;

    public /* synthetic */ j76(z76 z76Var, byte b) {
        this.a = b;
        this.b = z76Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        z76 z76Var = this.b;
        switch (b) {
            case 0:
                pm.g(z76Var.X0());
                z76Var.dismiss();
                break;
            case 1:
                p76 p76Var = z76Var.y2;
                if (!p76Var.w) {
                    p76Var.y.performClick();
                    break;
                } else {
                    p76Var.r.performClick();
                    break;
                }
            case 2:
                p76 p76Var2 = z76Var.y2;
                if (!p76Var2.w) {
                    p76Var2.y.performClick();
                    break;
                } else {
                    p76Var2.r.performClick();
                    break;
                }
            default:
                z76 z76Var2 = this.b;
                int i = z76Var2.b2;
                HashSet hashSet = z76Var2.s2;
                byte b2 = 1;
                if (!z76Var2.d2) {
                    if (i == 19 || i == 32 || z76Var2.f1()) {
                        vh1 vh1Var = z76Var2.W1;
                        if (!vh1Var.a) {
                            if (!vh1Var.d || !fp0.k() || z76Var2.W1.m) {
                                z76Var2.dismiss();
                                break;
                            } else {
                                x3h.i(z76Var2.U1, z76Var2);
                                break;
                            }
                        } else {
                            z76Var2.y2.y.callOnClick();
                            vh1 vh1Var2 = z76Var2.W1;
                            if (vh1Var2.d && vh1Var2.l) {
                                pm.i3(new m76(z76Var2, b2), vh1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = z76Var2.E2;
                    if (eVar != null) {
                        uh0 uh0Var = new uh0();
                        uh0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), uh0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                s8d b22 = gg7.w1(z76Var2.a).b2(Long.valueOf(zhf.h(z76Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((iqb) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z76Var2.K0, z76Var2.getContext());
                                String G = rf6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = G;
                                if (arrayList.size() == 1) {
                                    bfVar.X = pm.X2(rf6.a0("ChannelLeaveAlertWithName", null, 2131752320, ((iqb) arrayList.get(0)).title));
                                } else {
                                    bfVar.X = pm.X2(rf6.a0("ChatsLeaveAlert", null, 2131752099, new Object[0]));
                                }
                                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                alertDialog$Builder.j(rf6.M0(2131742772, null), new qu2(z76Var2, arrayList, b22, false, (byte) 15));
                                bfVar.show();
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    bwe.X(textView, ave.k7, z76Var2.K0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                z76Var2.c2.add((iqb) it2.next());
                            }
                            z76Var2.k1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    z76Var2.l1(null);
                    break;
                } else {
                    z76Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
