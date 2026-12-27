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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;

    public /* synthetic */ qg6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                an.g(ih6Var.X0());
                ih6Var.dismiss();
                break;
            case 1:
                wg6 wg6Var = ih6Var.y2;
                if (!wg6Var.w) {
                    wg6Var.y.performClick();
                    break;
                } else {
                    wg6Var.r.performClick();
                    break;
                }
            case 2:
                wg6 wg6Var2 = ih6Var.y2;
                if (!wg6Var2.w) {
                    wg6Var2.y.performClick();
                    break;
                } else {
                    wg6Var2.r.performClick();
                    break;
                }
            default:
                ih6 ih6Var2 = this.b;
                int i = ih6Var2.b2;
                HashSet hashSet = ih6Var2.s2;
                byte b2 = 1;
                if (!ih6Var2.d2) {
                    if (i == 19 || i == 32 || ih6Var2.f1()) {
                        tj1 tj1Var = ih6Var2.W1;
                        if (!tj1Var.a) {
                            if (!tj1Var.d || !jq0.k() || ih6Var2.W1.m) {
                                ih6Var2.dismiss();
                                break;
                            } else {
                                tp0.i(ih6Var2.U1, ih6Var2);
                                break;
                            }
                        } else {
                            ih6Var2.y2.y.callOnClick();
                            tj1 tj1Var2 = ih6Var2.W1;
                            if (tj1Var2.d && tj1Var2.l) {
                                an.i3(new sg6(ih6Var2, b2), tj1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = ih6Var2.E2;
                    if (eVar != null) {
                        ti0 ti0Var = new ti0();
                        ti0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), ti0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                TLRPC.User b22 = wp7.w1(ih6Var2.a).b2(Long.valueOf(aee.h(ih6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ih6Var2.K0, ih6Var2.getContext());
                                String G = oo6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = G;
                                if (arrayList.size() == 1) {
                                    dfVar.X = an.X2(oo6.a0("ChannelLeaveAlertWithName", null, 2131752320, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    dfVar.X = an.X2(oo6.a0("ChatsLeaveAlert", null, 2131752099, new Object[0]));
                                }
                                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(oo6.M0(2131742809, null), new vy2(ih6Var2, arrayList, b22, false, (byte) 15));
                                dfVar.show();
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    hrd.X(textView, fqd.k7, ih6Var2.K0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                ih6Var2.c2.add((TLRPC.Chat) it2.next());
                            }
                            ih6Var2.k1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    ih6Var2.l1(null);
                    break;
                } else {
                    ih6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
