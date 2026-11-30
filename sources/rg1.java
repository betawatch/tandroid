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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg1 implements z89 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rg1(vg1 vg1Var, Context context, long j, kqb kqbVar, k4b k4bVar) {
        this.d = vg1Var;
        this.c = context;
        this.b = j;
        this.e = kqbVar;
        this.f = k4bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // z89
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
                vg1 vg1Var = (vg1) this.d;
                Context context = this.c;
                long j2 = this.b;
                kqb kqbVar = (kqb) this.e;
                k4b k4bVar = (k4b) this.f;
                if (view instanceof wy4) {
                    wy4 wy4Var = (wy4) view;
                    TL_stories.Boost boost = wy4Var.getBoost();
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
                                d21 d21Var = new d21(k4bVar.getParentActivity(), k4bVar.getResourceProvider());
                                d21Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                d21Var.b.setText(sc6.M0(2131753288, null));
                                d21Var.b.setSingleLine(false);
                                d21Var.b.setMaxLines(2);
                                w21.g(k4bVar, d21Var, 2750).j();
                            } else if (!z2 && !z) {
                                k4bVar.presentFragment(ProfileActivity.P2(wy4Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = ce7.s1(pdc.t0).y1(-vg1Var.J.id);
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
                        new qw4(k4bVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        b2b.h1(context, vg1Var.b, j2, boost, kqbVar);
                    }
                }
                if (view instanceof hnb) {
                    dn0.E0(k4bVar, kqbVar, j2, null);
                }
                if (view instanceof zy4) {
                    dn0.E0(k4bVar, kqbVar, j2, ((zy4) view).getPrepaidGiveaway());
                }
                if (((ug1) vg1Var.y.get(i)).a == 9) {
                    vg1Var.c(Boolean.valueOf(vg1Var.E == 1));
                    break;
                }
                break;
            default:
                lu5 lu5Var = (lu5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                ej6 ej6Var = (ej6) this.f;
                Context context2 = this.c;
                r99 adapter = lu5Var.n1.getAdapter();
                hu5 hu5Var = lu5Var.Q1;
                if (adapter == hu5Var) {
                    int size = hu5Var.c.size();
                    int size2 = lu5Var.Q1.e.e.size();
                    int size3 = lu5Var.Q1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) lu5Var.Q1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) lu5Var.Q1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) lu5Var.Q1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (lu5Var.g2 != null) {
                        gl.u1(lu5Var.v1.L);
                    }
                } else if (i == lu5Var.R1) {
                    TLRPC.Chat M0 = ce7.s1(lu5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = ce7.s1(lu5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = fd2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = uv6.o(ce7.s1(lu5Var.a).N2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                lu5Var.dismiss();
                                e31.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!lu5Var.s2) {
                            lu5Var.s2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = ce7.s1(lu5Var.a).j1(-lu5Var.p2);
                            ConnectionsManager.getInstance(lu5Var.a).sendRequest(tL_messages_exportChatInvite, new t25(lu5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= lu5Var.S1 && i < lu5Var.T1) {
                    tLObject = ((fu5) lu5Var.p1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (ej6Var == null || ej6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (lu5Var.Z1.h(j4) >= 0) {
                                xd5 xd5Var = (xd5) lu5Var.Z1.f(j4);
                                lu5Var.Z1.l(j4);
                                lu5Var.O1.b(xd5Var);
                            } else {
                                xd5 xd5Var2 = new xd5(context2, tLObject);
                                xd5Var2.setOnClickListener(lu5Var.l2);
                                lu5Var.Z1.k(j4, xd5Var2);
                                lu5Var.O1.a(xd5Var2, true);
                            }
                        }
                        lu5Var.O0(true);
                        gl.W3(lu5Var.n1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rg1(lu5 lu5Var, long j, e eVar, ej6 ej6Var, Context context) {
        this.d = lu5Var;
        this.b = j;
        this.e = eVar;
        this.f = ej6Var;
        this.c = context;
    }
}
