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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bb6 b;

    public /* synthetic */ ja6(bb6 bb6Var, byte b) {
        this.a = b;
        this.b = bb6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bb6 bb6Var = this.b;
        switch (b) {
            case 0:
                bm.g(bb6Var.W0());
                bb6Var.dismiss();
                break;
            case 1:
                pa6 pa6Var = bb6Var.v2;
                if (!pa6Var.r) {
                    pa6Var.w.performClick();
                    break;
                } else {
                    pa6Var.h.performClick();
                    break;
                }
            case 2:
                pa6 pa6Var2 = bb6Var.v2;
                if (!pa6Var2.r) {
                    pa6Var2.w.performClick();
                    break;
                } else {
                    pa6Var2.h.performClick();
                    break;
                }
            default:
                bb6 bb6Var2 = this.b;
                int i = bb6Var2.Y1;
                HashSet hashSet = bb6Var2.p2;
                byte b2 = 1;
                if (!bb6Var2.a2) {
                    if (i == 19 || i == 32 || bb6Var2.e1()) {
                        ii1 ii1Var = bb6Var2.T1;
                        if (!ii1Var.a) {
                            if (!ii1Var.d || !xo0.k() || bb6Var2.T1.m) {
                                bb6Var2.dismiss();
                                break;
                            } else {
                                ho0.i(bb6Var2.R1, bb6Var2);
                                break;
                            }
                        } else {
                            bb6Var2.v2.w.callOnClick();
                            ii1 ii1Var2 = bb6Var2.T1;
                            if (ii1Var2.d && ii1Var2.l) {
                                bm.g3(new la6(bb6Var2, b2), ii1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = bb6Var2.B2;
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
                                TLRPC.User X1 = lj7.s1(bb6Var2.a).X1(Long.valueOf(dlc.h(bb6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bb6Var2.H0, bb6Var2.getContext());
                                String G = hi6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = G;
                                if (arrayList.size() == 1) {
                                    deVar.U = bm.V2(hi6.a0("ChannelLeaveAlertWithName", null, 2131752355, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    deVar.U = bm.V2(hi6.a0("ChatsLeaveAlert", null, 2131752135, new Object[0]));
                                }
                                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                alertDialog$Builder.j(hi6.M0(2131742918, null), new ww2(bb6Var2, arrayList, X1, false, (byte) 15));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    ezb.X(textView, cyb.k7, bb6Var2.H0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                bb6Var2.Z1.add((TLRPC.Chat) it2.next());
                            }
                            bb6Var2.j1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    bb6Var2.k1(null);
                    break;
                } else {
                    bb6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
