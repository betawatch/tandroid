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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh1 implements ac9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qh1(uh1 uh1Var, Context context, long j, stb stbVar, p7b p7bVar) {
        this.d = uh1Var;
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
                uh1 uh1Var = (uh1) this.d;
                Context context = this.c;
                long j2 = this.b;
                stb stbVar = (stb) this.e;
                p7b p7bVar = (p7b) this.f;
                if (view instanceof i15) {
                    i15 i15Var = (i15) view;
                    TL_stories.Boost boost = i15Var.getBoost();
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
                                a31 a31Var = new a31(p7bVar.getParentActivity(), p7bVar.getResourceProvider());
                                a31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                a31Var.b.setText(pf6.M0(2131753288, null));
                                a31Var.b.setSingleLine(false);
                                a31Var.b.setMaxLines(2);
                                t31.g(p7bVar, a31Var, 2750).j();
                            } else if (!z2 && !z) {
                                p7bVar.presentFragment(ProfileActivity.Q2(i15Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = zg7.s1(ygc.t0).y1(-uh1Var.J.id);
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
                        new cz4(p7bVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        f5b.i1(context, uh1Var.b, j2, boost, stbVar);
                    }
                }
                if (view instanceof qqb) {
                    ao0.y0(p7bVar, stbVar, j2, null);
                }
                if (view instanceof l15) {
                    ao0.y0(p7bVar, stbVar, j2, ((l15) view).getPrepaidGiveaway());
                }
                if (((th1) uh1Var.y.get(i)).a == 9) {
                    uh1Var.c(Boolean.valueOf(uh1Var.E == 1));
                    break;
                }
                break;
            default:
                hx5 hx5Var = (hx5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                am6 am6Var = (am6) this.f;
                Context context2 = this.c;
                sc9 adapter = hx5Var.j1.getAdapter();
                dx5 dx5Var = hx5Var.M1;
                if (adapter == dx5Var) {
                    int size = dx5Var.c.size();
                    int size2 = hx5Var.M1.e.e.size();
                    int size3 = hx5Var.M1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) hx5Var.M1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) hx5Var.M1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) hx5Var.M1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (hx5Var.c2 != null) {
                        ol.u1(hx5Var.r1.L);
                    }
                } else if (i == hx5Var.N1) {
                    TLRPC.Chat M0 = zg7.s1(hx5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = zg7.s1(hx5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = ne2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = ny6.o(zg7.s1(hx5Var.a).N2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                hx5Var.dismiss();
                                b41.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!hx5Var.o2) {
                            hx5Var.o2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = zg7.s1(hx5Var.a).j1(-hx5Var.l2);
                            ConnectionsManager.getInstance(hx5Var.a).sendRequest(tL_messages_exportChatInvite, new g55(hx5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= hx5Var.O1 && i < hx5Var.P1) {
                    tLObject = ((bx5) hx5Var.l1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (am6Var == null || am6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (hx5Var.V1.h(j4) >= 0) {
                                ug5 ug5Var = (ug5) hx5Var.V1.f(j4);
                                hx5Var.V1.l(j4);
                                hx5Var.K1.b(ug5Var);
                            } else {
                                ug5 ug5Var2 = new ug5(context2, tLObject);
                                ug5Var2.setOnClickListener(hx5Var.h2);
                                hx5Var.V1.k(j4, ug5Var2);
                                hx5Var.K1.a(ug5Var2, true);
                            }
                        }
                        hx5Var.I0(true);
                        ol.W3(hx5Var.j1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ qh1(hx5 hx5Var, long j, e eVar, am6 am6Var, Context context) {
        this.d = hx5Var;
        this.b = j;
        this.e = eVar;
        this.f = am6Var;
        this.c = context;
    }
}
