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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r76 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j86 b;

    public /* synthetic */ r76(j86 j86Var, byte b) {
        this.a = b;
        this.b = j86Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        j86 j86Var = this.b;
        switch (b) {
            case 0:
                ol.g(j86Var.W0());
                j86Var.dismiss();
                break;
            case 1:
                x76 x76Var = j86Var.v2;
                if (!x76Var.r) {
                    x76Var.w.performClick();
                    break;
                } else {
                    x76Var.h.performClick();
                    break;
                }
            case 2:
                x76 x76Var2 = j86Var.v2;
                if (!x76Var2.r) {
                    x76Var2.w.performClick();
                    break;
                } else {
                    x76Var2.h.performClick();
                    break;
                }
            default:
                j86 j86Var2 = this.b;
                int i = j86Var2.Y1;
                HashSet hashSet = j86Var2.p2;
                byte b2 = 1;
                if (!j86Var2.a2) {
                    if (i == 19 || i == 32 || j86Var2.e1()) {
                        xh1 xh1Var = j86Var2.T1;
                        if (!xh1Var.a) {
                            if (!xh1Var.d || !lo0.k() || j86Var2.T1.m) {
                                j86Var2.dismiss();
                                break;
                            } else {
                                vn0.i(j86Var2.R1, j86Var2);
                                break;
                            }
                        } else {
                            j86Var2.v2.w.callOnClick();
                            xh1 xh1Var2 = j86Var2.T1;
                            if (xh1Var2.d && xh1Var2.l) {
                                ol.e3(new t76(j86Var2, b2), xh1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = j86Var2.B2;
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
                                TLRPC.User X1 = zg7.s1(j86Var2.a).X1(Long.valueOf(ygc.h(j86Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j86Var2.H0, j86Var2.getContext());
                                String G = pf6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = G;
                                if (arrayList.size() == 1) {
                                    pdVar.U = ol.T2(pf6.a0("ChannelLeaveAlertWithName", null, 2131752353, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    pdVar.U = ol.T2(pf6.a0("ChatsLeaveAlert", null, 2131752133, new Object[0]));
                                }
                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(pf6.M0(2131743002, null), new bw2(j86Var2, arrayList, X1, false, (byte) 15));
                                pdVar.show();
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    vub.X(textView, xtb.q7, j86Var2.H0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                j86Var2.Z1.add((TLRPC.Chat) it2.next());
                            }
                            j86Var2.j1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    j86Var2.k1(null);
                    break;
                } else {
                    j86Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
