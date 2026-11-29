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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r56 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j66 b;

    public /* synthetic */ r56(j66 j66Var, byte b) {
        this.a = b;
        this.b = j66Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        j66 j66Var = this.b;
        switch (b) {
            case 0:
                hm.g(j66Var.c1());
                j66Var.dismiss();
                break;
            case 1:
                y56 y56Var = j66Var.z2;
                if (!y56Var.r) {
                    y56Var.w.performClick();
                    break;
                } else {
                    y56Var.h.performClick();
                    break;
                }
            case 2:
                y56 y56Var2 = j66Var.z2;
                if (!y56Var2.r) {
                    y56Var2.w.performClick();
                    break;
                } else {
                    y56Var2.h.performClick();
                    break;
                }
            default:
                j66 j66Var2 = this.b;
                int i = j66Var2.c2;
                HashSet hashSet = j66Var2.t2;
                byte b2 = 1;
                if (!j66Var2.e2) {
                    if (i == 19 || i == 32 || j66Var2.k1()) {
                        wh1 wh1Var = j66Var2.X1;
                        if (!wh1Var.a) {
                            if (!wh1Var.d || !oo0.k() || j66Var2.X1.m) {
                                j66Var2.dismiss();
                                break;
                            } else {
                                yn0.i(j66Var2.V1, j66Var2);
                                break;
                            }
                        } else {
                            j66Var2.z2.w.callOnClick();
                            wh1 wh1Var2 = j66Var2.X1;
                            if (wh1Var2.d && wh1Var2.l) {
                                hm.d3(new t56(j66Var2, b2), wh1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = j66Var2.F2;
                    if (eVar != null) {
                        ch0 ch0Var = new ch0();
                        ch0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), ch0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                TLRPC.User Y1 = ye7.t1(j66Var2.a).Y1(Long.valueOf(aec.h(j66Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j66Var2.J0, j66Var2.getContext());
                                String G = nd6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = G;
                                if (arrayList.size() == 1) {
                                    ieVar.U = hm.S2(nd6.a0("ChannelLeaveAlertWithName", null, 2131752329, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    ieVar.U = hm.S2(nd6.a0("ChatsLeaveAlert", null, 2131752109, new Object[0]));
                                }
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                alertDialog$Builder.j(nd6.M0(2131742984, null), new kv2(j66Var2, arrayList, Y1, false, (byte) 15));
                                ieVar.show();
                                TextView textView = (TextView) ieVar.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, j66Var2.J0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                j66Var2.d2.add((TLRPC.Chat) it2.next());
                            }
                            j66Var2.p1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    j66Var2.q1(null);
                    break;
                } else {
                    j66Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
