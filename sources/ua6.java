// default package

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb6 b;

    public /* synthetic */ ua6(kb6 kb6Var, byte b) {
        this.a = b;
        this.b = kb6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        kb6 kb6Var = this.b;
        switch (b) {
            case 0:
                nm.g(kb6Var.X0());
                kb6Var.dismiss();
                break;
            case 1:
                ab6 ab6Var = kb6Var.y2;
                if (!ab6Var.w) {
                    ab6Var.y.performClick();
                    break;
                } else {
                    ab6Var.r.performClick();
                    break;
                }
            case 2:
                ab6 ab6Var2 = kb6Var.y2;
                if (!ab6Var2.w) {
                    ab6Var2.y.performClick();
                    break;
                } else {
                    ab6Var2.r.performClick();
                    break;
                }
            default:
                kb6 kb6Var2 = this.b;
                int i = kb6Var2.b2;
                HashSet hashSet = kb6Var2.s2;
                byte b2 = 1;
                if (!kb6Var2.d2) {
                    if (i == 19 || i == 32 || kb6Var2.f1()) {
                        ki1 ki1Var = kb6Var2.W1;
                        if (!ki1Var.a) {
                            if (!ki1Var.d || !mp0.k() || kb6Var2.W1.m) {
                                kb6Var2.dismiss();
                                break;
                            } else {
                                xo0.i(kb6Var2.U1, kb6Var2);
                                break;
                            }
                        } else {
                            kb6Var2.y2.y.callOnClick();
                            ki1 ki1Var2 = kb6Var2.W1;
                            if (ki1Var2.d && ki1Var2.l) {
                                nm.i3(new wa6(kb6Var2, b2), ki1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = kb6Var2.E2;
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
                                k2d b22 = mk7.w1(kb6Var2.a).b2(Long.valueOf(t9f.h(kb6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((bxb) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kb6Var2.K0, kb6Var2.getContext());
                                String G = fj6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = G;
                                if (arrayList.size() == 1) {
                                    zeVar.X = nm.X2(fj6.a0("ChannelLeaveAlertWithName", null, 2131752320, ((bxb) arrayList.get(0)).title));
                                } else {
                                    zeVar.X = nm.X2(fj6.a0("ChatsLeaveAlert", null, 2131752099, new Object[0]));
                                }
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                alertDialog$Builder.j(fj6.M0(2131742774, null), new fw2(kb6Var2, arrayList, b22, false, (byte) 15));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, kb6Var2.K0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                kb6Var2.c2.add((bxb) it2.next());
                            }
                            kb6Var2.k1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    kb6Var2.l1(null);
                    break;
                } else {
                    kb6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
