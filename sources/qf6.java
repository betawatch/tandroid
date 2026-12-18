// default package

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig6 b;

    public /* synthetic */ qf6(ig6 ig6Var, byte b) {
        this.a = b;
        this.b = ig6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ig6 ig6Var = this.b;
        switch (b) {
            case 0:
                cm.g(ig6Var.W0());
                ig6Var.dismiss();
                break;
            case 1:
                wf6 wf6Var = ig6Var.y2;
                if (!wf6Var.w) {
                    wf6Var.y.performClick();
                    break;
                } else {
                    wf6Var.r.performClick();
                    break;
                }
            case 2:
                wf6 wf6Var2 = ig6Var.y2;
                if (!wf6Var2.w) {
                    wf6Var2.y.performClick();
                    break;
                } else {
                    wf6Var2.r.performClick();
                    break;
                }
            default:
                ig6 ig6Var2 = this.b;
                int i = ig6Var2.b2;
                HashSet hashSet = ig6Var2.s2;
                byte b2 = 1;
                if (!ig6Var2.d2) {
                    if (i == 19 || i == 32 || ig6Var2.e1()) {
                        cj1 cj1Var = ig6Var2.W1;
                        if (!cj1Var.a) {
                            if (!cj1Var.d || !np0.k() || ig6Var2.W1.m) {
                                ig6Var2.dismiss();
                                break;
                            } else {
                                xo0.i(ig6Var2.U1, ig6Var2);
                                break;
                            }
                        } else {
                            ig6Var2.y2.y.callOnClick();
                            cj1 cj1Var2 = ig6Var2.W1;
                            if (cj1Var2.d && cj1Var2.l) {
                                cm.g3(new sf6(ig6Var2, b2), cj1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = ig6Var2.E2;
                    if (eVar != null) {
                        vh0 vh0Var = new vh0();
                        vh0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), vh0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                TLRPC.User X1 = ep7.s1(ig6Var2.a).X1(Long.valueOf(ztc.h(ig6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ig6Var2.K0, ig6Var2.getContext());
                                String G = on6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = G;
                                if (arrayList.size() == 1) {
                                    eeVar.X = cm.V2(on6.a0("ChannelLeaveAlertWithName", null, 2131752355, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    eeVar.X = cm.V2(on6.a0("ChatsLeaveAlert", null, 2131752135, new Object[0]));
                                }
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                alertDialog$Builder.j(on6.M0(2131742882, null), new by2(ig6Var2, arrayList, X1, false, (byte) 15));
                                eeVar.show();
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, ig6Var2.K0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                ig6Var2.c2.add((TLRPC.Chat) it2.next());
                            }
                            ig6Var2.j1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    ig6Var2.k1(null);
                    break;
                } else {
                    ig6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
