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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l96 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da6 b;

    public /* synthetic */ l96(da6 da6Var, byte b) {
        this.a = b;
        this.b = da6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        da6 da6Var = this.b;
        switch (b) {
            case 0:
                am.g(da6Var.W0());
                da6Var.dismiss();
                break;
            case 1:
                r96 r96Var = da6Var.v2;
                if (!r96Var.r) {
                    r96Var.w.performClick();
                    break;
                } else {
                    r96Var.h.performClick();
                    break;
                }
            case 2:
                r96 r96Var2 = da6Var.v2;
                if (!r96Var2.r) {
                    r96Var2.w.performClick();
                    break;
                } else {
                    r96Var2.h.performClick();
                    break;
                }
            default:
                da6 da6Var2 = this.b;
                int i = da6Var2.Y1;
                HashSet hashSet = da6Var2.p2;
                byte b2 = 1;
                if (!da6Var2.a2) {
                    if (i == 19 || i == 32 || da6Var2.e1()) {
                        fi1 fi1Var = da6Var2.T1;
                        if (!fi1Var.a) {
                            if (!fi1Var.d || !xo0.k() || da6Var2.T1.m) {
                                da6Var2.dismiss();
                                break;
                            } else {
                                ho0.i(da6Var2.R1, da6Var2);
                                break;
                            }
                        } else {
                            da6Var2.v2.w.callOnClick();
                            fi1 fi1Var2 = da6Var2.T1;
                            if (fi1Var2.d && fi1Var2.l) {
                                am.g3(new n96(da6Var2, b2), fi1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = da6Var2.B2;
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
                                TLRPC.User X1 = li7.s1(da6Var2.a).X1(Long.valueOf(djc.h(da6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, da6Var2.H0, da6Var2.getContext());
                                String G = jh6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = G;
                                if (arrayList.size() == 1) {
                                    ceVar.U = am.V2(jh6.a0("ChannelLeaveAlertWithName", null, 2131752355, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    ceVar.U = am.V2(jh6.a0("ChatsLeaveAlert", null, 2131752135, new Object[0]));
                                }
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                alertDialog$Builder.j(jh6.M0(2131742935, null), new jw2(da6Var2, arrayList, X1, false, (byte) 15));
                                ceVar.show();
                                TextView textView = (TextView) ceVar.d(-1);
                                if (textView != null) {
                                    hxb.X(textView, jwb.q7, da6Var2.H0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                da6Var2.Z1.add((TLRPC.Chat) it2.next());
                            }
                            da6Var2.j1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    da6Var2.k1(null);
                    break;
                } else {
                    da6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
