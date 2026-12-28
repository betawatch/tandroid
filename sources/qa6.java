// default package

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gb6 b;

    public /* synthetic */ qa6(gb6 gb6Var, byte b) {
        this.a = b;
        this.b = gb6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gb6 gb6Var = this.b;
        switch (b) {
            case 0:
                nm.g(gb6Var.X0());
                gb6Var.dismiss();
                break;
            case 1:
                wa6 wa6Var = gb6Var.y2;
                if (!wa6Var.w) {
                    wa6Var.y.performClick();
                    break;
                } else {
                    wa6Var.r.performClick();
                    break;
                }
            case 2:
                wa6 wa6Var2 = gb6Var.y2;
                if (!wa6Var2.w) {
                    wa6Var2.y.performClick();
                    break;
                } else {
                    wa6Var2.r.performClick();
                    break;
                }
            default:
                gb6 gb6Var2 = this.b;
                int i = gb6Var2.b2;
                HashSet hashSet = gb6Var2.s2;
                byte b2 = 1;
                if (!gb6Var2.d2) {
                    if (i == 19 || i == 32 || gb6Var2.f1()) {
                        ji1 ji1Var = gb6Var2.W1;
                        if (!ji1Var.a) {
                            if (!ji1Var.d || !mp0.k() || gb6Var2.W1.m) {
                                gb6Var2.dismiss();
                                break;
                            } else {
                                xo0.i(gb6Var2.U1, gb6Var2);
                                break;
                            }
                        } else {
                            gb6Var2.y2.y.callOnClick();
                            ji1 ji1Var2 = gb6Var2.W1;
                            if (ji1Var2.d && ji1Var2.l) {
                                nm.i3(new sa6(gb6Var2, b2), ji1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = gb6Var2.E2;
                    if (eVar != null) {
                        ai0 ai0Var = new ai0();
                        ai0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), ai0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                qzc b22 = gj7.w1(gb6Var2.a).b2(Long.valueOf(b6f.h(gb6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((tub) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gb6Var2.K0, gb6Var2.getContext());
                                String G = ki6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = G;
                                if (arrayList.size() == 1) {
                                    zeVar.X = nm.X2(ki6.a0("ChannelLeaveAlertWithName", null, 2131752320, ((tub) arrayList.get(0)).title));
                                } else {
                                    zeVar.X = nm.X2(ki6.a0("ChatsLeaveAlert", null, 2131752099, new Object[0]));
                                }
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                alertDialog$Builder.j(ki6.M0(2131742809, null), new ew2(gb6Var2, arrayList, b22, false, (byte) 15));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, gb6Var2.K0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                gb6Var2.c2.add((tub) it2.next());
                            }
                            gb6Var2.k1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    gb6Var2.l1(null);
                    break;
                } else {
                    gb6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
