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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh1 implements ib9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dh1(hh1 hh1Var, Context context, long j, atb atbVar, w6b w6bVar) {
        this.d = hh1Var;
        this.c = context;
        this.b = j;
        this.e = atbVar;
        this.f = w6bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // ib9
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
                hh1 hh1Var = (hh1) this.d;
                Context context = this.c;
                long j2 = this.b;
                atb atbVar = (atb) this.e;
                w6b w6bVar = (w6b) this.f;
                if (view instanceof n05) {
                    n05 n05Var = (n05) view;
                    TL_stories.Boost boost = n05Var.getBoost();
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
                                o21 o21Var = new o21(w6bVar.getParentActivity(), w6bVar.getResourceProvider());
                                o21Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                o21Var.b.setText(ue6.M0(2131753288, null));
                                o21Var.b.setSingleLine(false);
                                o21Var.b.setMaxLines(2);
                                h31.g(w6bVar, o21Var, 2750).j();
                            } else if (!z2 && !z) {
                                w6bVar.presentFragment(ProfileActivity.Q2(n05Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = fg7.s1(dgc.t0).y1(-hh1Var.J.id);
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
                        new hy4(w6bVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        m4b.i1(context, hh1Var.b, j2, boost, atbVar);
                    }
                }
                if (view instanceof xpb) {
                    on0.y0(w6bVar, atbVar, j2, null);
                }
                if (view instanceof q05) {
                    on0.y0(w6bVar, atbVar, j2, ((q05) view).getPrepaidGiveaway());
                }
                if (((gh1) hh1Var.y.get(i)).a == 9) {
                    hh1Var.c(Boolean.valueOf(hh1Var.E == 1));
                    break;
                }
                break;
            default:
                mw5 mw5Var = (mw5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                fl6 fl6Var = (fl6) this.f;
                Context context2 = this.c;
                cc9 adapter = mw5Var.j1.getAdapter();
                iw5 iw5Var = mw5Var.M1;
                if (adapter == iw5Var) {
                    int size = iw5Var.c.size();
                    int size2 = mw5Var.M1.e.e.size();
                    int size3 = mw5Var.M1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) mw5Var.M1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) mw5Var.M1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) mw5Var.M1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (mw5Var.c2 != null) {
                        gl.u1(mw5Var.r1.L);
                    }
                } else if (i == mw5Var.N1) {
                    TLRPC.Chat M0 = fg7.s1(mw5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = fg7.s1(mw5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = ae2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = rw6.p(fg7.s1(mw5Var.a).N2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                mw5Var.dismiss();
                                p31.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!mw5Var.o2) {
                            mw5Var.o2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = fg7.s1(mw5Var.a).j1(-mw5Var.l2);
                            ConnectionsManager.getInstance(mw5Var.a).sendRequest(tL_messages_exportChatInvite, new l45(mw5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= mw5Var.O1 && i < mw5Var.P1) {
                    tLObject = ((gw5) mw5Var.l1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (fl6Var == null || fl6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (mw5Var.V1.h(j4) >= 0) {
                                zf5 zf5Var = (zf5) mw5Var.V1.f(j4);
                                mw5Var.V1.l(j4);
                                mw5Var.K1.b(zf5Var);
                            } else {
                                zf5 zf5Var2 = new zf5(context2, tLObject);
                                zf5Var2.setOnClickListener(mw5Var.h2);
                                mw5Var.V1.k(j4, zf5Var2);
                                mw5Var.K1.a(zf5Var2, true);
                            }
                        }
                        mw5Var.I0(true);
                        gl.W3(mw5Var.j1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ dh1(mw5 mw5Var, long j, e eVar, fl6 fl6Var, Context context) {
        this.d = mw5Var;
        this.b = j;
        this.e = eVar;
        this.f = fl6Var;
        this.c = context;
    }
}
