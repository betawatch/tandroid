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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai1 implements ve9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ai1(ei1 ei1Var, Context context, long j, iwb iwbVar, hab habVar) {
        this.d = ei1Var;
        this.c = context;
        this.b = j;
        this.e = iwbVar;
        this.f = habVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // ve9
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
                ei1 ei1Var = (ei1) this.d;
                Context context = this.c;
                long j2 = this.b;
                iwb iwbVar = (iwb) this.e;
                hab habVar = (hab) this.f;
                if (view instanceof b35) {
                    b35 b35Var = (b35) view;
                    TL_stories.Boost boost = b35Var.getBoost();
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
                                l31 l31Var = new l31(habVar.getParentActivity(), habVar.getResourceProvider());
                                l31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                l31Var.b.setText(kh6.M0(2131753289, null));
                                l31Var.b.setSingleLine(false);
                                l31Var.b.setMaxLines(2);
                                e41.g(habVar, l31Var, 2750).j();
                            } else if (!z2 && !z) {
                                habVar.presentFragment(ProfileActivity.a3(b35Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = xi7.s1(njc.t0).y1(-ei1Var.J.id);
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
                        new vz4(habVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        y7b.i1(context, ei1Var.b, j2, boost, iwbVar);
                    }
                }
                if (view instanceof gtb) {
                    lo0.y0(habVar, iwbVar, j2, null);
                }
                if (view instanceof f35) {
                    lo0.y0(habVar, iwbVar, j2, ((f35) view).getPrepaidGiveaway());
                }
                if (((di1) ei1Var.y.get(i)).a == 9) {
                    ei1Var.c(Boolean.valueOf(ei1Var.E == 1));
                    break;
                }
                break;
            default:
                az5 az5Var = (az5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                wn6 wn6Var = (wn6) this.f;
                Context context2 = this.c;
                mf9 adapter = az5Var.j1.getAdapter();
                wy5 wy5Var = az5Var.M1;
                if (adapter == wy5Var) {
                    int size = wy5Var.c.size();
                    int size2 = az5Var.M1.e.e.size();
                    int size3 = az5Var.M1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) az5Var.M1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) az5Var.M1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) az5Var.M1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (az5Var.c2 != null) {
                        bm.w1(az5Var.r1.L);
                    }
                } else if (i == az5Var.N1) {
                    TLRPC.Chat M0 = xi7.s1(az5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = xi7.s1(az5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = we2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = j07.o(xi7.s1(az5Var.a).P2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                az5Var.dismiss();
                                m41.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!az5Var.o2) {
                            az5Var.o2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = xi7.s1(az5Var.a).j1(-az5Var.l2);
                            ConnectionsManager.getInstance(az5Var.a).sendRequest(tL_messages_exportChatInvite, new z65(az5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= az5Var.O1 && i < az5Var.P1) {
                    tLObject = ((uy5) az5Var.l1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (wn6Var == null || wn6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (az5Var.V1.h(j4) >= 0) {
                                mi5 mi5Var = (mi5) az5Var.V1.f(j4);
                                az5Var.V1.l(j4);
                                az5Var.K1.b(mi5Var);
                            } else {
                                mi5 mi5Var2 = new mi5(context2, tLObject);
                                mi5Var2.setOnClickListener(az5Var.h2);
                                az5Var.V1.k(j4, mi5Var2);
                                az5Var.K1.a(mi5Var2, true);
                            }
                        }
                        az5Var.I0(true);
                        bm.Y3(az5Var.j1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ai1(az5 az5Var, long j, e eVar, wn6 wn6Var, Context context) {
        this.d = az5Var;
        this.b = j;
        this.e = eVar;
        this.f = wn6Var;
        this.c = context;
    }
}
