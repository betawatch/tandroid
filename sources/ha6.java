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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ha6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za6 b;

    public /* synthetic */ ha6(za6 za6Var, byte b) {
        this.a = b;
        this.b = za6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        za6 za6Var = this.b;
        switch (b) {
            case 0:
                bm.g(za6Var.W0());
                za6Var.dismiss();
                break;
            case 1:
                na6 na6Var = za6Var.v2;
                if (!na6Var.r) {
                    na6Var.w.performClick();
                    break;
                } else {
                    na6Var.h.performClick();
                    break;
                }
            case 2:
                na6 na6Var2 = za6Var.v2;
                if (!na6Var2.r) {
                    na6Var2.w.performClick();
                    break;
                } else {
                    na6Var2.h.performClick();
                    break;
                }
            default:
                za6 za6Var2 = this.b;
                int i = za6Var2.Y1;
                HashSet hashSet = za6Var2.p2;
                byte b2 = 1;
                if (!za6Var2.a2) {
                    if (i == 19 || i == 32 || za6Var2.e1()) {
                        ii1 ii1Var = za6Var2.T1;
                        if (!ii1Var.a) {
                            if (!ii1Var.d || !xo0.k() || za6Var2.T1.m) {
                                za6Var2.dismiss();
                                break;
                            } else {
                                ho0.i(za6Var2.R1, za6Var2);
                                break;
                            }
                        } else {
                            za6Var2.v2.w.callOnClick();
                            ii1 ii1Var2 = za6Var2.T1;
                            if (ii1Var2.d && ii1Var2.l) {
                                bm.g3(new ja6(za6Var2, b2), ii1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = za6Var2.B2;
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
                                TLRPC.User X1 = ij7.s1(za6Var2.a).X1(Long.valueOf(wkc.h(za6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, za6Var2.H0, za6Var2.getContext());
                                String G = fi6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = G;
                                if (arrayList.size() == 1) {
                                    deVar.U = bm.V2(fi6.a0("ChannelLeaveAlertWithName", null, 2131752355, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    deVar.U = bm.V2(fi6.a0("ChatsLeaveAlert", null, 2131752135, new Object[0]));
                                }
                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                alertDialog$Builder.j(fi6.M0(2131742918, null), new ww2(za6Var2, arrayList, X1, false, (byte) 15));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    xyb.X(textView, vxb.k7, za6Var2.H0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                za6Var2.Z1.add((TLRPC.Chat) it2.next());
                            }
                            za6Var2.j1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    za6Var2.k1(null);
                    break;
                } else {
                    za6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
