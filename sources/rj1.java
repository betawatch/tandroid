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
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj1 implements in9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rj1(vj1 vj1Var, Context context, long j, z6c z6cVar, mkb mkbVar) {
        this.d = vj1Var;
        this.c = context;
        this.b = j;
        this.e = z6cVar;
        this.f = mkbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // in9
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
                vj1 vj1Var = (vj1) this.d;
                Context context = this.c;
                long j2 = this.b;
                z6c z6cVar = (z6c) this.e;
                mkb mkbVar = (mkb) this.f;
                if (view instanceof c95) {
                    c95 c95Var = (c95) view;
                    TL_stories.Boost boost = c95Var.getBoost();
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
                                b51 b51Var = new b51(mkbVar.getParentActivity(), mkbVar.getResourceProvider());
                                b51Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                b51Var.b.setText(uo6.M0(2131753258, null));
                                b51Var.b.setSingleLine(false);
                                b51Var.b.setMaxLines(2);
                                u51.g(mkbVar, b51Var, 2750).j();
                            } else if (!z2 && !z) {
                                mkbVar.presentFragment(ProfileActivity.m3(c95Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = cq7.w1(yuc.w0).C1(-vj1Var.M.id);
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
                        new t55(mkbVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        eib.q1(context, vj1Var.b, j2, boost, z6cVar);
                    }
                }
                if (view instanceof w3c) {
                    bq0.z0(mkbVar, z6cVar, j2, null);
                }
                if (view instanceof f95) {
                    bq0.z0(mkbVar, z6cVar, j2, ((f95) view).getPrepaidGiveaway());
                }
                if (((uj1) vj1Var.y.get(i)).a == 9) {
                    vj1Var.c(Boolean.valueOf(vj1Var.H == 1));
                    break;
                }
                break;
            default:
                h66 h66Var = (h66) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                jv6 jv6Var = (jv6) this.f;
                Context context2 = this.c;
                zn9 adapter = h66Var.m1.getAdapter();
                d66 d66Var = h66Var.P1;
                if (adapter == d66Var) {
                    int size = d66Var.c.size();
                    int size2 = h66Var.P1.e.e.size();
                    int size3 = h66Var.P1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) h66Var.P1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) h66Var.P1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) h66Var.P1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (h66Var.f2 != null) {
                        cn.x1(h66Var.u1.O);
                    }
                } else if (i == h66Var.Q1) {
                    TLRPC.Chat O0 = cq7.w1(h66Var.a).O0(Long.valueOf(j3));
                    TLRPC.ChatFull P0 = cq7.w1(h66Var.a).P0(j3);
                    if (O0 != null) {
                        String K = fh2.K(O0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = jz6.p(cq7.w1(h66Var.a).S2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                h66Var.dismiss();
                                b61.j(eVar).j();
                            }
                        }
                    }
                    if (P0 == null || (tL_chatInviteExported = P0.exported_invite) == null) {
                        if (!h66Var.r2) {
                            h66Var.r2 = true;
                            TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
                            tLMethod_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tLMethod_messages_exportChatInvite.peer = cq7.w1(h66Var.a).n1(-h66Var.o2);
                            ConnectionsManager.getInstance(h66Var.a).sendRequest(tLMethod_messages_exportChatInvite, new qk5(h66Var, (byte) 3));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= h66Var.R1 && i < h66Var.S1) {
                    tLObject = ((b66) h66Var.o1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (jv6Var == null || jv6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (h66Var.Y1.h(j4) >= 0) {
                                hp5 hp5Var = (hp5) h66Var.Y1.f(j4);
                                h66Var.Y1.l(j4);
                                h66Var.N1.b(hp5Var);
                            } else {
                                hp5 hp5Var2 = new hp5(context2, tLObject);
                                hp5Var2.setOnClickListener(h66Var.k2);
                                h66Var.Y1.k(j4, hp5Var2);
                                h66Var.N1.a(hp5Var2, true);
                            }
                        }
                        h66Var.J0(true);
                        cn.Z3(h66Var.m1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rj1(h66 h66Var, long j, e eVar, jv6 jv6Var, Context context) {
        this.d = h66Var;
        this.b = j;
        this.e = eVar;
        this.f = jv6Var;
        this.c = context;
    }
}
