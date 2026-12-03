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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s76 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k86 b;

    public /* synthetic */ s76(k86 k86Var, byte b) {
        this.a = b;
        this.b = k86Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        k86 k86Var = this.b;
        switch (b) {
            case 0:
                pl.g(k86Var.W0());
                k86Var.dismiss();
                break;
            case 1:
                y76 y76Var = k86Var.v2;
                if (!y76Var.r) {
                    y76Var.w.performClick();
                    break;
                } else {
                    y76Var.h.performClick();
                    break;
                }
            case 2:
                y76 y76Var2 = k86Var.v2;
                if (!y76Var2.r) {
                    y76Var2.w.performClick();
                    break;
                } else {
                    y76Var2.h.performClick();
                    break;
                }
            default:
                k86 k86Var2 = this.b;
                int i = k86Var2.Y1;
                HashSet hashSet = k86Var2.p2;
                byte b2 = 1;
                if (!k86Var2.a2) {
                    if (i == 19 || i == 32 || k86Var2.e1()) {
                        yh1 yh1Var = k86Var2.T1;
                        if (!yh1Var.a) {
                            if (!yh1Var.d || !mo0.k() || k86Var2.T1.m) {
                                k86Var2.dismiss();
                                break;
                            } else {
                                wn0.i(k86Var2.R1, k86Var2);
                                break;
                            }
                        } else {
                            k86Var2.v2.w.callOnClick();
                            yh1 yh1Var2 = k86Var2.T1;
                            if (yh1Var2.d && yh1Var2.l) {
                                pl.f3(new u76(k86Var2, b2), yh1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = k86Var2.B2;
                    if (eVar != null) {
                        zg0 zg0Var = new zg0();
                        zg0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), zg0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                TLRPC.User X1 = ah7.s1(k86Var2.a).X1(Long.valueOf(ygc.h(k86Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k86Var2.H0, k86Var2.getContext());
                                String G = qf6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = G;
                                if (arrayList.size() == 1) {
                                    qdVar.U = pl.U2(qf6.a0("ChannelLeaveAlertWithName", null, 2131752353, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    qdVar.U = pl.U2(qf6.a0("ChatsLeaveAlert", null, 2131752133, new Object[0]));
                                }
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(qf6.M0(2131743000, null), new cw2(k86Var2, arrayList, X1, false, (byte) 15));
                                qdVar.show();
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, k86Var2.H0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                k86Var2.Z1.add((TLRPC.Chat) it2.next());
                            }
                            k86Var2.j1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    k86Var2.k1(null);
                    break;
                } else {
                    k86Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
