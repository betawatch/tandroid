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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh1 implements ac9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rh1(vh1 vh1Var, Context context, long j, stb stbVar, p7b p7bVar) {
        this.d = vh1Var;
        this.c = context;
        this.b = j;
        this.e = stbVar;
        this.f = p7bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // ac9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        long j;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        TLObject tLObject = null;
        switch (this.a) {
            case 0:
                vh1 vh1Var = (vh1) this.d;
                Context context = this.c;
                long j2 = this.b;
                stb stbVar = (stb) this.e;
                p7b p7bVar = (p7b) this.f;
                if (view instanceof j15) {
                    j15 j15Var = (j15) view;
                    TL_stories.Boost boost = j15Var.getBoost();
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
                                b31 b31Var = new b31(p7bVar.getParentActivity(), p7bVar.getResourceProvider());
                                b31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                b31Var.b.setText(qf6.M0(2131753288, null));
                                b31Var.b.setSingleLine(false);
                                b31Var.b.setMaxLines(2);
                                u31.g(p7bVar, b31Var, 2750).j();
                            } else if (!z2 && !z) {
                                p7bVar.presentFragment(ProfileActivity.Q2(j15Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = ah7.s1(ygc.t0).y1(-vh1Var.J.id);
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
                        new dz4(p7bVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        f5b.i1(context, vh1Var.b, j2, boost, stbVar);
                    }
                }
                if (view instanceof qqb) {
                    bo0.y0(p7bVar, stbVar, j2, null);
                }
                if (view instanceof m15) {
                    bo0.y0(p7bVar, stbVar, j2, ((m15) view).getPrepaidGiveaway());
                }
                if (((uh1) vh1Var.y.get(i)).a == 9) {
                    vh1Var.c(Boolean.valueOf(vh1Var.E == 1));
                    break;
                }
                break;
            default:
                ix5 ix5Var = (ix5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                bm6 bm6Var = (bm6) this.f;
                Context context2 = this.c;
                sc9 adapter = ix5Var.j1.getAdapter();
                ex5 ex5Var = ix5Var.M1;
                if (adapter == ex5Var) {
                    int size = ex5Var.c.size();
                    int size2 = ix5Var.M1.e.e.size();
                    int size3 = ix5Var.M1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) ix5Var.M1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) ix5Var.M1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) ix5Var.M1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (ix5Var.c2 != null) {
                        pl.v1(ix5Var.r1.L);
                    }
                } else if (i == ix5Var.N1) {
                    TLRPC.Chat M0 = ah7.s1(ix5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = ah7.s1(ix5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = oe2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = x07.o(ah7.s1(ix5Var.a).P2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                ix5Var.dismiss();
                                c41.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!ix5Var.o2) {
                            ix5Var.o2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = ah7.s1(ix5Var.a).j1(-ix5Var.l2);
                            ConnectionsManager.getInstance(ix5Var.a).sendRequest(tL_messages_exportChatInvite, new h55(ix5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= ix5Var.O1 && i < ix5Var.P1) {
                    tLObject = ((cx5) ix5Var.l1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (bm6Var == null || bm6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (ix5Var.V1.h(j4) >= 0) {
                                vg5 vg5Var = (vg5) ix5Var.V1.f(j4);
                                ix5Var.V1.l(j4);
                                ix5Var.K1.b(vg5Var);
                            } else {
                                vg5 vg5Var2 = new vg5(context2, tLObject);
                                vg5Var2.setOnClickListener(ix5Var.h2);
                                ix5Var.V1.k(j4, vg5Var2);
                                ix5Var.K1.a(vg5Var2, true);
                            }
                        }
                        ix5Var.I0(true);
                        pl.X3(ix5Var.j1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rh1(ix5 ix5Var, long j, e eVar, bm6 bm6Var, Context context) {
        this.d = ix5Var;
        this.b = j;
        this.e = eVar;
        this.f = bm6Var;
        this.c = context;
    }
}
