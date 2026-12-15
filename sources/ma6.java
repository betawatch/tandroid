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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ma6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb6 b;

    public /* synthetic */ ma6(eb6 eb6Var, byte b) {
        this.a = b;
        this.b = eb6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        eb6 eb6Var = this.b;
        switch (b) {
            case 0:
                bm.g(eb6Var.W0());
                eb6Var.dismiss();
                break;
            case 1:
                sa6 sa6Var = eb6Var.v2;
                if (!sa6Var.r) {
                    sa6Var.w.performClick();
                    break;
                } else {
                    sa6Var.h.performClick();
                    break;
                }
            case 2:
                sa6 sa6Var2 = eb6Var.v2;
                if (!sa6Var2.r) {
                    sa6Var2.w.performClick();
                    break;
                } else {
                    sa6Var2.h.performClick();
                    break;
                }
            default:
                eb6 eb6Var2 = this.b;
                int i = eb6Var2.Y1;
                HashSet hashSet = eb6Var2.p2;
                byte b2 = 1;
                if (!eb6Var2.a2) {
                    if (i == 19 || i == 32 || eb6Var2.e1()) {
                        ii1 ii1Var = eb6Var2.T1;
                        if (!ii1Var.a) {
                            if (!ii1Var.d || !xo0.k() || eb6Var2.T1.m) {
                                eb6Var2.dismiss();
                                break;
                            } else {
                                ho0.i(eb6Var2.R1, eb6Var2);
                                break;
                            }
                        } else {
                            eb6Var2.v2.w.callOnClick();
                            ii1 ii1Var2 = eb6Var2.T1;
                            if (ii1Var2.d && ii1Var2.l) {
                                bm.g3(new oa6(eb6Var2, b2), ii1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = eb6Var2.B2;
                    if (eVar != null) {
                        kh0 kh0Var = new kh0();
                        kh0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), kh0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                TLRPC.User X1 = oj7.s1(eb6Var2.a).X1(Long.valueOf(ilc.h(eb6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eb6Var2.H0, eb6Var2.getContext());
                                String G = ki6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = G;
                                if (arrayList.size() == 1) {
                                    deVar.U = bm.V2(ki6.a0("ChannelLeaveAlertWithName", null, 2131752355, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    deVar.U = bm.V2(ki6.a0("ChatsLeaveAlert", null, 2131752135, new Object[0]));
                                }
                                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                alertDialog$Builder.j(ki6.M0(2131742918, null), new ww2(eb6Var2, arrayList, X1, false, (byte) 15));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    izb.X(textView, gyb.k7, eb6Var2.H0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                eb6Var2.Z1.add((TLRPC.Chat) it2.next());
                            }
                            eb6Var2.j1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    eb6Var2.k1(null);
                    break;
                } else {
                    eb6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
