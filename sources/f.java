// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f(int i, e eVar, l11 l11Var, ie ieVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = l11Var;
        this.e = ieVar;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        byte b2 = 2;
        int i = this.d;
        Object obj3 = this.e;
        byte b3 = 0;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj5;
                yoa yoaVar = (yoa) obj4;
                TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = (TLRPC.TL_messages_composeMessageWithAI) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = b1Var.D2;
                b1Var.W2 = -1;
                b1Var.X2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        um8.u(frameLayout, b1Var.J0, tL_error, false);
                        yoaVar.i(null);
                        b1Var.G2 = true;
                        b1Var.H2 = false;
                        b1Var.u1(true);
                        break;
                    } else {
                        new d41(frameLayout, b1Var.J0).I(R.raw.star_premium_2, nd6.M0(2131754986, null), hm.S2(nd6.M0(2131754987, null))).j();
                        b1Var.H2 = true;
                        b1Var.u1(true);
                        break;
                    }
                } else if (tL_composedMessageWithAI == null) {
                    yoaVar.i(null);
                    b1Var.G2 = true;
                    b1Var.H2 = false;
                    b1Var.u1(true);
                    break;
                } else {
                    yoaVar.i(null);
                    b1Var.H2 = false;
                    b1Var.u1(true);
                    b1Var.Y2[i] = tL_messages_composeMessageWithAI;
                    if (i == 0) {
                        b1Var.U1 = false;
                        b1Var.V1 = s67.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 1) {
                        b1Var.X1 = false;
                        b1Var.Y1 = s67.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 2) {
                        b1Var.a2 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_composedMessageWithAI.diff_text;
                        if (tL_textWithEntities != null) {
                            b1Var.b2 = s67.h0(tL_textWithEntities, false);
                            b1Var.d2 = s67.h0(tL_composedMessageWithAI.result_text, false);
                        } else {
                            CharSequence h0 = s67.h0(tL_composedMessageWithAI.result_text, false);
                            b1Var.d2 = h0;
                            b1Var.b2 = h0;
                        }
                    }
                    b1Var.Q2.O(true);
                    break;
                }
                break;
            case 1:
                b1 b1Var2 = (b1) obj5;
                yoa yoaVar2 = (yoa) obj4;
                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = (TLRPC.TL_messages_composeRichMessageWithAI) obj3;
                TLRPC.TL_composedRichMessageWithAI tL_composedRichMessageWithAI = (TLRPC.TL_composedRichMessageWithAI) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = b1Var2.D2;
                b1Var2.W2 = -1;
                b1Var2.X2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        um8.u(frameLayout2, b1Var2.J0, tL_error2, false);
                        yoaVar2.i(null);
                        b1Var2.G2 = true;
                        b1Var2.H2 = false;
                        b1Var2.u1(true);
                        break;
                    } else {
                        new d41(frameLayout2, b1Var2.J0).I(R.raw.star_premium_2, nd6.M0(2131754986, null), hm.S2(nd6.M0(2131754987, null))).j();
                        b1Var2.H2 = true;
                        b1Var2.u1(true);
                        break;
                    }
                } else if (tL_composedRichMessageWithAI == null) {
                    yoaVar2.i(null);
                    b1Var2.G2 = true;
                    b1Var2.H2 = false;
                    b1Var2.u1(true);
                    break;
                } else {
                    yoaVar2.i(null);
                    b1Var2.H2 = false;
                    b1Var2.u1(true);
                    b1Var2.Z2[i] = tL_messages_composeRichMessageWithAI;
                    if (i == 0) {
                        b1Var2.U1 = false;
                        b1Var2.W1 = tL_composedRichMessageWithAI.result;
                    } else if (i == 1) {
                        b1Var2.X1 = false;
                        b1Var2.Z1 = tL_composedRichMessageWithAI.result;
                    } else if (i == 2) {
                        b1Var2.a2 = false;
                        b1Var2.c2 = tL_composedRichMessageWithAI.result;
                    }
                    b1Var2.Q2.O(true);
                    break;
                }
                break;
            case 2:
                ev evVar = (ev) obj5;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i2 = this.d;
                if (tL_error3 != null) {
                    hm.c3(new er6((Object) evVar, i2, (Object) tL_error3, (Object) tL_channels_joinChannel, (byte) 3));
                    break;
                } else {
                    if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                        TLRPC.Updates updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                        int i3 = 0;
                        while (true) {
                            if (i3 < updates.updates.size()) {
                                TLRPC.Update update = updates.updates.get(i3);
                                if ((update instanceof TL_update.TL_updateNewChannelMessage) && (((TL_update.TL_updateNewChannelMessage) update).message.action instanceof TLRPC.TL_messageActionChatAddUser)) {
                                    z = true;
                                } else {
                                    i3++;
                                }
                            } else {
                                z = false;
                            }
                        }
                        ye7.t1(i2).Z3(updates, false);
                    } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                        hm.c3(new eh7(i2, chatInviteJoinResult, (Object) chat, (byte) 4));
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        ye7.t1(i2).B0(chat.id, true);
                    }
                    hm.c3(new c1(evVar, (byte) 21));
                    hm.d3(new ze(i2, chat, b2), 1000L);
                    nh7 a0 = nh7.a0(i2);
                    long j = chat.id;
                    a0.T1(-j, j, new ArrayList(), null);
                    break;
                }
            case 3:
                ct0 ct0Var = (ct0) obj4;
                kp7[] kp7VarArr = (kp7[]) obj3;
                ((int[]) obj5)[0] = -1;
                TLRPC.MessageMedia messageMedia = ((TL_account.webPagePreview) obj).media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    TLRPC.WebPage webPage = messageMedia.webpage;
                    if (!(webPage instanceof TLRPC.TL_webPageEmpty)) {
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            if (webPage instanceof TLRPC.TL_webPagePending) {
                                long j2 = webPage.id;
                                int i4 = this.d;
                                ft0 ft0Var = new ft0(j2, kp7VarArr, i4, ct0Var);
                                kp7VarArr[0] = ft0Var;
                                op7.f(i4).a(ft0Var, 60);
                                break;
                            } else {
                                ct0Var.a(webPage instanceof TLRPC.TL_webPage ? webPage : null);
                                break;
                            }
                        } else {
                            ct0Var.a(null);
                            break;
                        }
                    }
                }
                ct0Var.a(null);
                break;
            case 4:
                b81 b81Var = (b81) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (b81Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && b81Var.b(obj6)) {
                        b81Var.a(pair, obj2);
                        lh lhVar = new lh((Object) b81Var, (Object) pair, obj2, false, (byte) 2);
                        b81Var = b81Var;
                        pair = pair;
                        hm.c3(lhVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    b81Var.f(i5, obj6, longValue, new a81(b81Var, pair, obj2, i5, obj6));
                    break;
                } else {
                    b81Var.a(pair, obj2);
                    hm.c3(new lh((Object) b81Var, (Object) pair, obj2, true, (byte) 2));
                    break;
                }
            case 5:
                ie[] ieVarArr = (ie[]) obj5;
                e eVar = (e) obj4;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ie ieVar = ieVarArr[0];
                if (ieVar != null) {
                    ieVar.dismiss();
                    ieVarArr[0] = null;
                }
                if (tL_error4 != null) {
                    d41.b0(eVar).g0(tL_error4, false);
                    break;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        ht2.v(null, 2131751838, d41.b0(eVar), R.raw.info, 36);
                        break;
                    } else if (arrayList.isEmpty()) {
                        d41.b0(eVar).Q(R.raw.info, 36, "").j();
                        break;
                    } else {
                        eVar.showDialog(new dq2(eVar, 0L, arrayList, new i71((Object) eVar, (Object) chat2, i, (byte) 1)));
                        break;
                    }
                }
                break;
            case 6:
                e eVar2 = (e) obj5;
                l11 l11Var = (l11) obj4;
                ie ieVar2 = (ie) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 != null && tL_error5 == null) {
                    ye7.t1(i).Z3(updates2, false);
                }
                hm.c3(new bp1(eVar2, tL_error5, l11Var, ieVar2, false, (byte) 22));
                break;
            case 7:
                qo7 qo7Var = (qo7) obj5;
                oo7 oo7Var = (oo7) obj4;
                Context context = (Context) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                ArrayList arrayList3 = qo7Var.c;
                if (i != 2 || !TextUtils.isEmpty(qo7Var.Q)) {
                    ArrayList arrayList4 = oo7Var.a;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj7 = arrayList4.get(i6);
                        i6++;
                        if (obj7 instanceof s67) {
                            s67 s67Var = (s67) obj7;
                            ArrayList arrayList5 = (ArrayList) oo7Var.c.get(s67Var);
                            int i7 = va4.b;
                            ebc K = ebc.K(va4.class);
                            K.H = s67Var;
                            K.I = arrayList5 == null ? null : new ArrayList(arrayList5);
                            K.d = s67Var.e1();
                            K.C = s67.B0(s67Var.k);
                            arrayList2.add(K);
                        } else if (!arrayList3.isEmpty()) {
                            HashSet hashSet = qo7Var.d;
                            nk7 nk7Var = new nk7(qo7Var, (byte) 4);
                            int i8 = qa4.b;
                            ebc K2 = ebc.K(qa4.class);
                            K2.H = new ra4(arrayList3, hashSet, nk7Var);
                            arrayList2.add(K2);
                        } else if (qo7Var.r) {
                            arrayList2.add(ebc.e(-2, nd6.M0(2131745747, null)));
                        }
                    }
                    if ((i == 2 || !oo7Var.p) && (oo7Var.k || !oo7Var.l)) {
                        int i9 = 0;
                        while (true) {
                            if (i9 < (oo7Var.a.isEmpty() ? 3 : 1)) {
                                arrayList2.add(ebc.q((-10) - i9, 39));
                                i9++;
                            }
                        }
                    } else if (oo7Var.n) {
                        ViewGroup viewGroup = oo7Var.i;
                        if (viewGroup == null) {
                            viewGroup = i == 2 ? qo7Var.l0(context) : qo7Var.k0(context, oo7Var.j);
                            oo7Var.i = viewGroup;
                        }
                        ebc ebcVar = new ebc(-3);
                        ebcVar.c = viewGroup;
                        ebcVar.A = 0;
                        ebcVar.z = 1;
                        arrayList2.add(ebcVar);
                    } else if (!oo7Var.k && oo7Var.l && (arrayList2.isEmpty() || (oo7Var.m && i != 2))) {
                        if (oo7Var.i == null) {
                            oo7Var.i = i == 2 ? qo7Var.l0(context) : qo7Var.k0(context, oo7Var.j);
                        }
                        if (arrayList2.isEmpty()) {
                            ViewGroup viewGroup2 = oo7Var.i;
                            ebc ebcVar2 = new ebc(-3);
                            ebcVar2.c = viewGroup2;
                            ebcVar2.A = 0;
                            ebcVar2.z = 1;
                            arrayList2.add(ebcVar2);
                        } else {
                            ((ebc) b10.g(1, arrayList2)).j = true;
                            ViewGroup viewGroup3 = oo7Var.i;
                            ebc ebcVar3 = new ebc(-1);
                            ebcVar3.c = viewGroup3;
                            ebcVar3.A = -2;
                            arrayList2.add(ebcVar3);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ((ebc) b10.g(1, arrayList2)).j = true;
                        break;
                    }
                }
                break;
            case 8:
                Context context2 = (Context) obj4;
                my0 my0Var = (my0) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                String str = (String) obj2;
                ((c61) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context2);
                        String M0 = nd6.M0(2131747327, null);
                        ie ieVar3 = alertDialog$Builder.a;
                        ieVar3.S = M0;
                        ieVar3.U = nd6.M0(2131747328, null);
                        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                        ieVar3.setOnDismissListener(new o1(my0Var, (byte) 27));
                        alertDialog$Builder.o();
                        break;
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            if (str != null) {
                                new d41(my0Var.F, my0Var.J0).f0(str, false);
                                break;
                            } else if (passkey != null) {
                                ye7.t1(i).w4(0L, "SETUP_PASSKEY");
                                if (S instanceof PasskeysActivity) {
                                    my0Var.dismiss();
                                    ((PasskeysActivity) S).Z(passkey);
                                    break;
                                } else if (S instanceof PrivacySettingsActivity) {
                                    my0Var.dismiss();
                                    PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) S;
                                    ArrayList arrayList6 = privacySettingsActivity.e;
                                    if (arrayList6 == null) {
                                        arrayList6 = new ArrayList();
                                    }
                                    arrayList6.add(passkey);
                                    privacySettingsActivity.F0(true);
                                    S.presentFragment(new PasskeysActivity(arrayList6));
                                    break;
                                } else {
                                    ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.getPasskeys(), new lc(b3), new p((Object) my0Var, (Object) passkey, (Object) str, (byte) 24));
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 9:
                boolean[] zArr = (boolean[]) obj5;
                Context context3 = (Context) obj4;
                wqb wqbVar = (wqb) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i10 = this.d;
                    gx4.c(i10).j(l2.longValue(), new h36(zArr, context3, wqbVar, i10, str2, (byte) 1));
                    break;
                } else {
                    zArr[0] = false;
                    break;
                }
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList7 = (ArrayList) obj4;
                kfc kfcVar = (kfc) obj3;
                String str3 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (!zArr2[0]) {
                    if (str3 != null) {
                        arrayList7.set(i, str3);
                        for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                            if (arrayList7.get(i11) == null) {
                                break;
                            }
                        }
                        zArr2[0] = true;
                        kfcVar.a(TextUtils.join("", arrayList7), Boolean.FALSE);
                        break;
                    } else {
                        zArr2[0] = true;
                        kfcVar.a(null, bool);
                        break;
                    }
                }
                break;
            default:
                wqb wqbVar2 = (wqb) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(ytc.p0(i, j3, wqbVar2));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ f(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = i;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ f(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = obj3;
    }

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = i;
    }
}
