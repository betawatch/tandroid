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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg1 implements fa9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rg1(vg1 vg1Var, Context context, long j, trb trbVar, q5b q5bVar) {
        this.d = vg1Var;
        this.c = context;
        this.b = j;
        this.e = trbVar;
        this.f = q5bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // fa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        long j;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        TLObject tLObject = null;
        switch (this.a) {
            case 0:
                vg1 vg1Var = (vg1) this.d;
                Context context = this.c;
                long j2 = this.b;
                trb trbVar = (trb) this.e;
                q5b q5bVar = (q5b) this.f;
                if (view instanceof rz4) {
                    rz4 rz4Var = (rz4) view;
                    TL_stories.Boost boost = rz4Var.getBoost();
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
                                d21 d21Var = new d21(q5bVar.getParentActivity(), q5bVar.getResourceProvider());
                                d21Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                d21Var.b.setText(xd6.M0(2131753288, null));
                                d21Var.b.setSingleLine(false);
                                d21Var.b.setMaxLines(2);
                                w21.g(q5bVar, d21Var, 2750).j();
                            } else if (!z2 && !z) {
                                q5bVar.presentFragment(ProfileActivity.P2(rz4Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = ef7.s1(wec.t0).y1(-vg1Var.J.id);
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
                        new lx4(q5bVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        h3b.h1(context, vg1Var.b, j2, boost, trbVar);
                    }
                }
                if (view instanceof pob) {
                    dn0.E0(q5bVar, trbVar, j2, null);
                }
                if (view instanceof uz4) {
                    dn0.E0(q5bVar, trbVar, j2, ((uz4) view).getPrepaidGiveaway());
                }
                if (((ug1) vg1Var.y.get(i)).a == 9) {
                    vg1Var.c(Boolean.valueOf(vg1Var.E == 1));
                    break;
                }
                break;
            default:
                ov5 ov5Var = (ov5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                ik6 ik6Var = (ik6) this.f;
                Context context2 = this.c;
                xa9 adapter = ov5Var.n1.getAdapter();
                kv5 kv5Var = ov5Var.Q1;
                if (adapter == kv5Var) {
                    int size = kv5Var.c.size();
                    int size2 = ov5Var.Q1.e.e.size();
                    int size3 = ov5Var.Q1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) ov5Var.Q1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) ov5Var.Q1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) ov5Var.Q1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (ov5Var.g2 != null) {
                        hl.u1(ov5Var.v1.L);
                    }
                } else if (i == ov5Var.R1) {
                    TLRPC.Chat M0 = ef7.s1(ov5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = ef7.s1(ov5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = gd2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = uv6.p(ef7.s1(ov5Var.a).N2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                ov5Var.dismiss();
                                e31.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!ov5Var.s2) {
                            ov5Var.s2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = ef7.s1(ov5Var.a).j1(-ov5Var.p2);
                            ConnectionsManager.getInstance(ov5Var.a).sendRequest(tL_messages_exportChatInvite, new o35(ov5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= ov5Var.S1 && i < ov5Var.T1) {
                    tLObject = ((iv5) ov5Var.p1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (ik6Var == null || ik6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (ov5Var.Z1.h(j4) >= 0) {
                                bf5 bf5Var = (bf5) ov5Var.Z1.f(j4);
                                ov5Var.Z1.l(j4);
                                ov5Var.O1.b(bf5Var);
                            } else {
                                bf5 bf5Var2 = new bf5(context2, tLObject);
                                bf5Var2.setOnClickListener(ov5Var.l2);
                                ov5Var.Z1.k(j4, bf5Var2);
                                ov5Var.O1.a(bf5Var2, true);
                            }
                        }
                        ov5Var.O0(true);
                        hl.W3(ov5Var.n1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rg1(ov5 ov5Var, long j, e eVar, ik6 ik6Var, Context context) {
        this.d = ov5Var;
        this.b = j;
        this.e = eVar;
        this.f = ik6Var;
        this.c = context;
    }
}
