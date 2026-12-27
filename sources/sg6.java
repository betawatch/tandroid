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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh6 b;

    public /* synthetic */ sg6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                an.g(kh6Var.X0());
                kh6Var.dismiss();
                break;
            case 1:
                yg6 yg6Var = kh6Var.y2;
                if (!yg6Var.w) {
                    yg6Var.y.performClick();
                    break;
                } else {
                    yg6Var.r.performClick();
                    break;
                }
            case 2:
                yg6 yg6Var2 = kh6Var.y2;
                if (!yg6Var2.w) {
                    yg6Var2.y.performClick();
                    break;
                } else {
                    yg6Var2.r.performClick();
                    break;
                }
            default:
                kh6 kh6Var2 = this.b;
                int i = kh6Var2.b2;
                HashSet hashSet = kh6Var2.s2;
                byte b2 = 1;
                if (!kh6Var2.d2) {
                    if (i == 19 || i == 32 || kh6Var2.f1()) {
                        uj1 uj1Var = kh6Var2.W1;
                        if (!uj1Var.a) {
                            if (!uj1Var.d || !jq0.k() || kh6Var2.W1.m) {
                                kh6Var2.dismiss();
                                break;
                            } else {
                                tp0.i(kh6Var2.U1, kh6Var2);
                                break;
                            }
                        } else {
                            kh6Var2.y2.y.callOnClick();
                            uj1 uj1Var2 = kh6Var2.W1;
                            if (uj1Var2.d && uj1Var2.l) {
                                an.i3(new ug6(kh6Var2, b2), uj1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = kh6Var2.E2;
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
                                TLRPC.User b22 = kq7.w1(kh6Var2.a).b2(Long.valueOf(mfe.h(kh6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kh6Var2.K0, kh6Var2.getContext());
                                String G = qo6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = G;
                                if (arrayList.size() == 1) {
                                    dfVar.X = an.X2(qo6.a0("ChannelLeaveAlertWithName", null, 2131752320, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    dfVar.X = an.X2(qo6.a0("ChatsLeaveAlert", null, 2131752099, new Object[0]));
                                }
                                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(qo6.M0(2131742809, null), new wy2(kh6Var2, arrayList, b22, false, (byte) 15));
                                dfVar.show();
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    qsd.X(textView, ord.k7, kh6Var2.K0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                kh6Var2.c2.add((TLRPC.Chat) it2.next());
                            }
                            kh6Var2.k1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    kh6Var2.l1(null);
                    break;
                } else {
                    kh6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
