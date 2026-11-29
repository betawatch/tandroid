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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph1 implements i99 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ph1(th1 th1Var, Context context, long j, wqb wqbVar, q4b q4bVar) {
        this.d = th1Var;
        this.c = context;
        this.b = j;
        this.e = wqbVar;
        this.f = q4bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // i99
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
                th1 th1Var = (th1) this.d;
                Context context = this.c;
                long j2 = this.b;
                wqb wqbVar = (wqb) this.e;
                q4b q4bVar = (q4b) this.f;
                if (view instanceof sz4) {
                    sz4 sz4Var = (sz4) view;
                    TL_stories.Boost boost = sz4Var.getBoost();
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
                                c31 c31Var = new c31(q4bVar.getParentActivity(), q4bVar.getResourceProvider());
                                c31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                c31Var.b.setText(nd6.M0(2131753264, null));
                                c31Var.b.setSingleLine(false);
                                c31Var.b.setMaxLines(2);
                                v31.g(q4bVar, c31Var, 2750).j();
                            } else if (!z2 && !z) {
                                q4bVar.presentFragment(ProfileActivity.S2(sz4Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = ye7.t1(aec.t0).z1(-th1Var.J.id);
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
                        new lx4(q4bVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        h2b.i1(context, th1Var.b, j2, boost, wqbVar);
                    }
                }
                if (view instanceof tnb) {
                    do0.E0(q4bVar, wqbVar, j2, null);
                }
                if (view instanceof vz4) {
                    do0.E0(q4bVar, wqbVar, j2, ((vz4) view).getPrepaidGiveaway());
                }
                if (((sh1) th1Var.y.get(i)).a == 9) {
                    th1Var.c(Boolean.valueOf(th1Var.E == 1));
                    break;
                }
                break;
            default:
                gv5 gv5Var = (gv5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                zj6 zj6Var = (zj6) this.f;
                Context context2 = this.c;
                aa9 adapter = gv5Var.n1.getAdapter();
                cv5 cv5Var = gv5Var.Q1;
                if (adapter == cv5Var) {
                    int size = cv5Var.c.size();
                    int size2 = gv5Var.Q1.e.e.size();
                    int size3 = gv5Var.Q1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) gv5Var.Q1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) gv5Var.Q1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) gv5Var.Q1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (gv5Var.g2 != null) {
                        hm.t1(gv5Var.v1.L);
                    }
                } else if (i == gv5Var.R1) {
                    TLRPC.Chat N0 = ye7.t1(gv5Var.a).N0(Long.valueOf(j3));
                    TLRPC.ChatFull O0 = ye7.t1(gv5Var.a).O0(j3);
                    if (N0 != null) {
                        String K = de2.K(N0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = ow6.o(ye7.t1(gv5Var.a).N2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                gv5Var.dismiss();
                                d41.j(eVar).j();
                            }
                        }
                    }
                    if (O0 == null || (tL_chatInviteExported = O0.exported_invite) == null) {
                        if (!gv5Var.s2) {
                            gv5Var.s2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = ye7.t1(gv5Var.a).k1(-gv5Var.p2);
                            ConnectionsManager.getInstance(gv5Var.a).sendRequest(tL_messages_exportChatInvite, new o35(gv5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= gv5Var.S1 && i < gv5Var.T1) {
                    tLObject = ((av5) gv5Var.p1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (zj6Var == null || zj6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (gv5Var.Z1.h(j4) >= 0) {
                                te5 te5Var = (te5) gv5Var.Z1.f(j4);
                                gv5Var.Z1.l(j4);
                                gv5Var.O1.b(te5Var);
                            } else {
                                te5 te5Var2 = new te5(context2, tLObject);
                                te5Var2.setOnClickListener(gv5Var.l2);
                                gv5Var.Z1.k(j4, te5Var2);
                                gv5Var.O1.a(te5Var2, true);
                            }
                        }
                        gv5Var.O0(true);
                        hm.V3(gv5Var.n1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ph1(gv5 gv5Var, long j, e eVar, zj6 zj6Var, Context context) {
        this.d = gv5Var;
        this.b = j;
        this.e = eVar;
        this.f = zj6Var;
        this.c = context;
    }
}
