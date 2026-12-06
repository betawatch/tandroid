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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class g86 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z86 b;

    public /* synthetic */ g86(z86 z86Var, byte b) {
        this.a = b;
        this.b = z86Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        z86 z86Var = this.b;
        switch (b) {
            case 0:
                ul.g(z86Var.W0());
                z86Var.dismiss();
                break;
            case 1:
                n86 n86Var = z86Var.v2;
                if (!n86Var.r) {
                    n86Var.w.performClick();
                    break;
                } else {
                    n86Var.h.performClick();
                    break;
                }
            case 2:
                n86 n86Var2 = z86Var.v2;
                if (!n86Var2.r) {
                    n86Var2.w.performClick();
                    break;
                } else {
                    n86Var2.h.performClick();
                    break;
                }
            default:
                z86 z86Var2 = this.b;
                int i = z86Var2.Y1;
                HashSet hashSet = z86Var2.p2;
                byte b2 = 1;
                if (!z86Var2.a2) {
                    if (i == 19 || i == 32 || z86Var2.e1()) {
                        di1 di1Var = z86Var2.T1;
                        if (!di1Var.a) {
                            if (!di1Var.d || !ro0.k() || z86Var2.T1.m) {
                                z86Var2.dismiss();
                                break;
                            } else {
                                bo0.i(z86Var2.R1, z86Var2);
                                break;
                            }
                        } else {
                            z86Var2.v2.w.callOnClick();
                            di1 di1Var2 = z86Var2.T1;
                            if (di1Var2.d && di1Var2.l) {
                                ul.f3(new i86(z86Var2, b2), di1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = z86Var2.B2;
                    if (eVar != null) {
                        eh0 eh0Var = new eh0();
                        eh0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), eh0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                TLRPC.User X1 = qh7.s1(z86Var2.a).X1(Long.valueOf(uic.h(z86Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z86Var2.H0, z86Var2.getContext());
                                String G = fg6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = G;
                                if (arrayList.size() == 1) {
                                    wdVar.U = ul.U2(fg6.a0("ChannelLeaveAlertWithName", null, 2131752354, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    wdVar.U = ul.U2(fg6.a0("ChatsLeaveAlert", null, 2131752134, new Object[0]));
                                }
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                alertDialog$Builder.j(fg6.M0(2131742958, null), new gw2(z86Var2, arrayList, X1, false, (byte) 15));
                                wdVar.show();
                                TextView textView = (TextView) wdVar.f(-1);
                                if (textView != null) {
                                    qwb.X(textView, svb.q7, z86Var2.H0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                z86Var2.Z1.add((TLRPC.Chat) it2.next());
                            }
                            z86Var2.j1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    z86Var2.k1(null);
                    break;
                } else {
                    z86Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
