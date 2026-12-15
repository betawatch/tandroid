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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ka6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb6 b;

    public /* synthetic */ ka6(cb6 cb6Var, byte b) {
        this.a = b;
        this.b = cb6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cb6 cb6Var = this.b;
        switch (b) {
            case 0:
                bm.g(cb6Var.W0());
                cb6Var.dismiss();
                break;
            case 1:
                qa6 qa6Var = cb6Var.v2;
                if (!qa6Var.r) {
                    qa6Var.w.performClick();
                    break;
                } else {
                    qa6Var.h.performClick();
                    break;
                }
            case 2:
                qa6 qa6Var2 = cb6Var.v2;
                if (!qa6Var2.r) {
                    qa6Var2.w.performClick();
                    break;
                } else {
                    qa6Var2.h.performClick();
                    break;
                }
            default:
                cb6 cb6Var2 = this.b;
                int i = cb6Var2.Y1;
                HashSet hashSet = cb6Var2.p2;
                byte b2 = 1;
                if (!cb6Var2.a2) {
                    if (i == 19 || i == 32 || cb6Var2.e1()) {
                        ii1 ii1Var = cb6Var2.T1;
                        if (!ii1Var.a) {
                            if (!ii1Var.d || !xo0.k() || cb6Var2.T1.m) {
                                cb6Var2.dismiss();
                                break;
                            } else {
                                ho0.i(cb6Var2.R1, cb6Var2);
                                break;
                            }
                        } else {
                            cb6Var2.v2.w.callOnClick();
                            ii1 ii1Var2 = cb6Var2.T1;
                            if (ii1Var2.d && ii1Var2.l) {
                                bm.g3(new ma6(cb6Var2, b2), ii1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = cb6Var2.B2;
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
                                TLRPC.User X1 = mj7.s1(cb6Var2.a).X1(Long.valueOf(glc.h(cb6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cb6Var2.H0, cb6Var2.getContext());
                                String G = ii6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = G;
                                if (arrayList.size() == 1) {
                                    deVar.U = bm.V2(ii6.a0("ChannelLeaveAlertWithName", null, 2131752355, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    deVar.U = bm.V2(ii6.a0("ChatsLeaveAlert", null, 2131752135, new Object[0]));
                                }
                                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                alertDialog$Builder.j(ii6.M0(2131742918, null), new ww2(cb6Var2, arrayList, X1, false, (byte) 15));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    gzb.X(textView, eyb.k7, cb6Var2.H0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                cb6Var2.Z1.add((TLRPC.Chat) it2.next());
                            }
                            cb6Var2.j1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    cb6Var2.k1(null);
                    break;
                } else {
                    cb6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
