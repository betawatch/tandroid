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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi1 implements sf9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bi1(fi1 fi1Var, Context context, long j, ayb aybVar, tbb tbbVar) {
        this.d = fi1Var;
        this.c = context;
        this.b = j;
        this.e = aybVar;
        this.f = tbbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // sf9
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
                fi1 fi1Var = (fi1) this.d;
                Context context = this.c;
                long j2 = this.b;
                ayb aybVar = (ayb) this.e;
                tbb tbbVar = (tbb) this.f;
                if (view instanceof r35) {
                    r35 r35Var = (r35) view;
                    TL_stories.Boost boost = r35Var.getBoost();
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
                                l31 l31Var = new l31(tbbVar.getParentActivity(), tbbVar.getResourceProvider());
                                l31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                l31Var.b.setText(ii6.M0(2131753290, null));
                                l31Var.b.setSingleLine(false);
                                l31Var.b.setMaxLines(2);
                                e41.g(tbbVar, l31Var, 2750).j();
                            } else if (!z2 && !z) {
                                tbbVar.presentFragment(ProfileActivity.b3(r35Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = mj7.s1(glc.t0).y1(-fi1Var.J.id);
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
                        new m05(tbbVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        k9b.j1(context, fi1Var.b, j2, boost, aybVar);
                    }
                }
                if (view instanceof yub) {
                    mo0.y0(tbbVar, aybVar, j2, null);
                }
                if (view instanceof u35) {
                    mo0.y0(tbbVar, aybVar, j2, ((u35) view).getPrepaidGiveaway());
                }
                if (((ei1) fi1Var.y.get(i)).a == 9) {
                    fi1Var.c(Boolean.valueOf(fi1Var.E == 1));
                    break;
                }
                break;
            default:
                xz5 xz5Var = (xz5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                uo6 uo6Var = (uo6) this.f;
                Context context2 = this.c;
                jg9 adapter = xz5Var.j1.getAdapter();
                tz5 tz5Var = xz5Var.M1;
                if (adapter == tz5Var) {
                    int size = tz5Var.c.size();
                    int size2 = xz5Var.M1.e.e.size();
                    int size3 = xz5Var.M1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) xz5Var.M1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) xz5Var.M1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) xz5Var.M1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (xz5Var.c2 != null) {
                        bm.w1(xz5Var.r1.L);
                    }
                } else if (i == xz5Var.N1) {
                    TLRPC.Chat M0 = mj7.s1(xz5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = mj7.s1(xz5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = bf2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = e37.o(mj7.s1(xz5Var.a).P2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                xz5Var.dismiss();
                                m41.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!xz5Var.o2) {
                            xz5Var.o2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = mj7.s1(xz5Var.a).j1(-xz5Var.l2);
                            ConnectionsManager.getInstance(xz5Var.a).sendRequest(tL_messages_exportChatInvite, new s75(xz5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= xz5Var.O1 && i < xz5Var.P1) {
                    tLObject = ((qz5) xz5Var.l1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (uo6Var == null || uo6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (xz5Var.V1.h(j4) >= 0) {
                                jj5 jj5Var = (jj5) xz5Var.V1.f(j4);
                                xz5Var.V1.l(j4);
                                xz5Var.K1.b(jj5Var);
                            } else {
                                jj5 jj5Var2 = new jj5(context2, tLObject);
                                jj5Var2.setOnClickListener(xz5Var.h2);
                                xz5Var.V1.k(j4, jj5Var2);
                                xz5Var.K1.a(jj5Var2, true);
                            }
                        }
                        xz5Var.I0(true);
                        bm.Y3(xz5Var.j1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ bi1(xz5 xz5Var, long j, e eVar, uo6 uo6Var, Context context) {
        this.d = xz5Var;
        this.b = j;
        this.e = eVar;
        this.f = uo6Var;
        this.c = context;
    }
}
