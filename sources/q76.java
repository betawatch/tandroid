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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q76 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i86 b;

    public /* synthetic */ q76(i86 i86Var, byte b) {
        this.a = b;
        this.b = i86Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        i86 i86Var = this.b;
        switch (b) {
            case 0:
                ol.g(i86Var.W0());
                i86Var.dismiss();
                break;
            case 1:
                w76 w76Var = i86Var.v2;
                if (!w76Var.r) {
                    w76Var.w.performClick();
                    break;
                } else {
                    w76Var.h.performClick();
                    break;
                }
            case 2:
                w76 w76Var2 = i86Var.v2;
                if (!w76Var2.r) {
                    w76Var2.w.performClick();
                    break;
                } else {
                    w76Var2.h.performClick();
                    break;
                }
            default:
                i86 i86Var2 = this.b;
                int i = i86Var2.Y1;
                HashSet hashSet = i86Var2.p2;
                byte b2 = 1;
                if (!i86Var2.a2) {
                    if (i == 19 || i == 32 || i86Var2.e1()) {
                        xh1 xh1Var = i86Var2.T1;
                        if (!xh1Var.a) {
                            if (!xh1Var.d || !lo0.k() || i86Var2.T1.m) {
                                i86Var2.dismiss();
                                break;
                            } else {
                                vn0.i(i86Var2.R1, i86Var2);
                                break;
                            }
                        } else {
                            i86Var2.v2.w.callOnClick();
                            xh1 xh1Var2 = i86Var2.T1;
                            if (xh1Var2.d && xh1Var2.l) {
                                ol.e3(new s76(i86Var2, b2), xh1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = i86Var2.B2;
                    if (eVar != null) {
                        yg0 yg0Var = new yg0();
                        yg0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), yg0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                TLRPC.User X1 = yg7.s1(i86Var2.a).X1(Long.valueOf(xgc.h(i86Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, i86Var2.H0, i86Var2.getContext());
                                String G = of6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = G;
                                if (arrayList.size() == 1) {
                                    pdVar.U = ol.T2(of6.a0("ChannelLeaveAlertWithName", null, 2131752353, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    pdVar.U = ol.T2(of6.a0("ChatsLeaveAlert", null, 2131752133, new Object[0]));
                                }
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                alertDialog$Builder.j(of6.M0(2131743002, null), new bw2(i86Var2, arrayList, X1, false, (byte) 15));
                                pdVar.show();
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, i86Var2.H0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                i86Var2.Z1.add((TLRPC.Chat) it2.next());
                            }
                            i86Var2.j1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    i86Var2.k1(null);
                    break;
                } else {
                    i86Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
