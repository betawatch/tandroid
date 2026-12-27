// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj1 implements dn9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mj1(qj1 qj1Var, Context context, long j, bqd bqdVar, fkb fkbVar) {
        this.d = qj1Var;
        this.c = context;
        this.b = j;
        this.e = bqdVar;
        this.f = fkbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // dn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, View view) {
        long j;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        TLObject tLObject = null;
        switch (this.a) {
            case 0:
                qj1 qj1Var = (qj1) this.d;
                Context context = this.c;
                long j2 = this.b;
                bqd bqdVar = (bqd) this.e;
                fkb fkbVar = (fkb) this.f;
                if (view instanceof x85) {
                    x85 x85Var = (x85) view;
                    TL_stories.Boost boost = x85Var.getBoost();
                    boolean z = boost.giveaway;
                    if (!z || boost.stars <= 0) {
                        boolean z2 = boost.gift;
                        if (z2 || z) {
                            j = -1;
                            break;
                        } else {
                            j = -1;
                        }
                        if (!boost.unclaimed) {
                            if (z && boost.user_id == j) {
                                w41 w41Var = new w41(fkbVar.getParentActivity(), fkbVar.getResourceProvider());
                                w41Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                w41Var.b.setText(oo6.M0(2131753258, null));
                                w41Var.b.setSingleLine(false);
                                w41Var.b.setMaxLines(2);
                                p51.g(fkbVar, w41Var, 2750).j();
                            } else if (!z2 && !z) {
                                fkbVar.presentFragment(ProfileActivity.m3(x85Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = wp7.w1(aee.w0).C1(-qj1Var.M.id);
                        int i2 = boost.date;
                        tL_payments_checkedGiftCode.date = i2;
                        tL_payments_checkedGiftCode.via_giveaway = boost.giveaway;
                        int i3 = boost.expires - i2;
                        tL_payments_checkedGiftCode.days = i3 / 86400;
                        tL_payments_checkedGiftCode.months = (i3 / 30) / 86400;
                        if (boost.unclaimed) {
                            tL_payments_checkedGiftCode.to_id = j;
                            tL_payments_checkedGiftCode.flags = -1;
                        } else {
                            tL_payments_checkedGiftCode.boost = boost;
                        }
                        new p55(fkbVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        xhb.q1(context, qj1Var.b, j2, boost, bqdVar);
                    }
                }
                if (view instanceof ymd) {
                    yp0.z0(fkbVar, bqdVar, j2, null);
                }
                if (view instanceof a95) {
                    yp0.z0(fkbVar, bqdVar, j2, ((a95) view).getPrepaidGiveaway());
                }
                if (((pj1) qj1Var.y.get(i)).a == 9) {
                    qj1Var.c(Boolean.valueOf(qj1Var.H == 1));
                    break;
                }
                break;
            default:
                a66 a66Var = (a66) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                dv6 dv6Var = (dv6) this.f;
                Context context2 = this.c;
                un9 adapter = a66Var.m1.getAdapter();
                w56 w56Var = a66Var.P1;
                if (adapter == w56Var) {
                    int size = w56Var.c.size();
                    int size2 = a66Var.P1.e.e.size();
                    int size3 = a66Var.P1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) a66Var.P1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) a66Var.P1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) a66Var.P1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (a66Var.f2 != null) {
                        an.x1(a66Var.u1.O);
                    }
                } else if (i == a66Var.Q1) {
                    TLRPC.Chat O0 = wp7.w1(a66Var.a).O0(Long.valueOf(j3));
                    TLRPC.ChatFull P0 = wp7.w1(a66Var.a).P0(j3);
                    if (O0 != null) {
                        String K = xg2.K(O0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = cz6.p(wp7.w1(a66Var.a).S2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                a66Var.dismiss();
                                w51.j(eVar).j();
                            }
                        }
                    }
                    if (P0 == null || (tL_chatInviteExported = P0.exported_invite) == null) {
                        if (!a66Var.r2) {
                            a66Var.r2 = true;
                            u3d u3dVar = new u3d();
                            u3dVar.legacy_revoke_permanent = true;
                            u3dVar.peer = wp7.w1(a66Var.a).n1(-a66Var.o2);
                            ConnectionsManager.getInstance(a66Var.a).sendRequest(u3dVar, new jk5(a66Var, (byte) 3));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= a66Var.R1 && i < a66Var.S1) {
                    tLObject = ((u56) a66Var.o1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (dv6Var == null || dv6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (a66Var.Y1.h(j4) >= 0) {
                                ap5 ap5Var = (ap5) a66Var.Y1.f(j4);
                                a66Var.Y1.l(j4);
                                a66Var.N1.b(ap5Var);
                            } else {
                                ap5 ap5Var2 = new ap5(context2, tLObject);
                                ap5Var2.setOnClickListener(a66Var.k2);
                                a66Var.Y1.k(j4, ap5Var2);
                                a66Var.N1.a(ap5Var2, true);
                            }
                        }
                        a66Var.J0(true);
                        an.a4(a66Var.m1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mj1(a66 a66Var, long j, e eVar, dv6 dv6Var, Context context) {
        this.d = a66Var;
        this.b = j;
        this.e = eVar;
        this.f = dv6Var;
        this.c = context;
    }
}
