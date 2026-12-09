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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n96 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fa6 b;

    public /* synthetic */ n96(fa6 fa6Var, byte b) {
        this.a = b;
        this.b = fa6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        fa6 fa6Var = this.b;
        switch (b) {
            case 0:
                bm.g(fa6Var.W0());
                fa6Var.dismiss();
                break;
            case 1:
                t96 t96Var = fa6Var.v2;
                if (!t96Var.r) {
                    t96Var.w.performClick();
                    break;
                } else {
                    t96Var.h.performClick();
                    break;
                }
            case 2:
                t96 t96Var2 = fa6Var.v2;
                if (!t96Var2.r) {
                    t96Var2.w.performClick();
                    break;
                } else {
                    t96Var2.h.performClick();
                    break;
                }
            default:
                fa6 fa6Var2 = this.b;
                int i = fa6Var2.Y1;
                HashSet hashSet = fa6Var2.p2;
                byte b2 = 1;
                if (!fa6Var2.a2) {
                    if (i == 19 || i == 32 || fa6Var2.e1()) {
                        hi1 hi1Var = fa6Var2.T1;
                        if (!hi1Var.a) {
                            if (!hi1Var.d || !wo0.k() || fa6Var2.T1.m) {
                                fa6Var2.dismiss();
                                break;
                            } else {
                                go0.i(fa6Var2.R1, fa6Var2);
                                break;
                            }
                        } else {
                            fa6Var2.v2.w.callOnClick();
                            hi1 hi1Var2 = fa6Var2.T1;
                            if (hi1Var2.d && hi1Var2.l) {
                                bm.g3(new p96(fa6Var2, b2), hi1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = fa6Var2.B2;
                    if (eVar != null) {
                        jh0 jh0Var = new jh0();
                        jh0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), jh0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                TLRPC.User X1 = xi7.s1(fa6Var2.a).X1(Long.valueOf(njc.h(fa6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fa6Var2.H0, fa6Var2.getContext());
                                String G = kh6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = G;
                                if (arrayList.size() == 1) {
                                    deVar.U = bm.V2(kh6.a0("ChannelLeaveAlertWithName", null, 2131752354, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    deVar.U = bm.V2(kh6.a0("ChatsLeaveAlert", null, 2131752134, new Object[0]));
                                }
                                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                alertDialog$Builder.j(kh6.M0(2131742949, null), new lw2(fa6Var2, arrayList, X1, false, (byte) 15));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, fa6Var2.H0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                fa6Var2.Z1.add((TLRPC.Chat) it2.next());
                            }
                            fa6Var2.j1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    fa6Var2.k1(null);
                    break;
                } else {
                    fa6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
