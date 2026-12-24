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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj1 implements io9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tj1(xj1 xj1Var, Context context, long j, h8c h8cVar, llb llbVar) {
        this.d = xj1Var;
        this.c = context;
        this.b = j;
        this.e = h8cVar;
        this.f = llbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // io9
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
                xj1 xj1Var = (xj1) this.d;
                Context context = this.c;
                long j2 = this.b;
                h8c h8cVar = (h8c) this.e;
                llb llbVar = (llb) this.f;
                if (view instanceof d95) {
                    d95 d95Var = (d95) view;
                    TL_stories.Boost boost = d95Var.getBoost();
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
                                d51 d51Var = new d51(llbVar.getParentActivity(), llbVar.getResourceProvider());
                                d51Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                d51Var.b.setText(xo6.M0(2131753258, null));
                                d51Var.b.setSingleLine(false);
                                d51Var.b.setMaxLines(2);
                                w51.g(llbVar, d51Var, 2750).j();
                            } else if (!z2 && !z) {
                                llbVar.presentFragment(ProfileActivity.m3(d95Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = pq7.v1(hwc.w0).B1(-xj1Var.M.id);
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
                        new v55(llbVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        djb.q1(context, xj1Var.b, j2, boost, h8cVar);
                    }
                }
                if (view instanceof c5c) {
                    cq0.z0(llbVar, h8cVar, j2, null);
                }
                if (view instanceof h95) {
                    cq0.z0(llbVar, h8cVar, j2, ((h95) view).getPrepaidGiveaway());
                }
                if (((wj1) xj1Var.y.get(i)).a == 9) {
                    xj1Var.c(Boolean.valueOf(xj1Var.H == 1));
                    break;
                }
                break;
            default:
                k66 k66Var = (k66) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                mv6 mv6Var = (mv6) this.f;
                Context context2 = this.c;
                zo9 adapter = k66Var.m1.getAdapter();
                g66 g66Var = k66Var.P1;
                if (adapter == g66Var) {
                    int size = g66Var.c.size();
                    int size2 = k66Var.P1.e.e.size();
                    int size3 = k66Var.P1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) k66Var.P1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) k66Var.P1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) k66Var.P1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (k66Var.f2 != null) {
                        cn.x1(k66Var.u1.O);
                    }
                } else if (i == k66Var.Q1) {
                    TLRPC.Chat N0 = pq7.v1(k66Var.a).N0(Long.valueOf(j3));
                    TLRPC.ChatFull O0 = pq7.v1(k66Var.a).O0(j3);
                    if (N0 != null) {
                        String K = hh2.K(N0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = yz6.o(pq7.v1(k66Var.a).S2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                k66Var.dismiss();
                                d61.j(eVar).j();
                            }
                        }
                    }
                    if (O0 == null || (tL_chatInviteExported = O0.exported_invite) == null) {
                        if (!k66Var.r2) {
                            k66Var.r2 = true;
                            TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
                            tLMethod_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tLMethod_messages_exportChatInvite.peer = pq7.v1(k66Var.a).m1(-k66Var.o2);
                            ConnectionsManager.getInstance(k66Var.a).sendRequest(tLMethod_messages_exportChatInvite, new uk5(k66Var, (byte) 3));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= k66Var.R1 && i < k66Var.S1) {
                    tLObject = ((e66) k66Var.o1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (mv6Var == null || mv6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (k66Var.Y1.h(j4) >= 0) {
                                lp5 lp5Var = (lp5) k66Var.Y1.f(j4);
                                k66Var.Y1.l(j4);
                                k66Var.N1.b(lp5Var);
                            } else {
                                lp5 lp5Var2 = new lp5(context2, tLObject);
                                lp5Var2.setOnClickListener(k66Var.k2);
                                k66Var.Y1.k(j4, lp5Var2);
                                k66Var.N1.a(lp5Var2, true);
                            }
                        }
                        k66Var.J0(true);
                        cn.Z3(k66Var.m1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ tj1(k66 k66Var, long j, e eVar, mv6 mv6Var, Context context) {
        this.d = k66Var;
        this.b = j;
        this.e = eVar;
        this.f = mv6Var;
        this.c = context;
    }
}
