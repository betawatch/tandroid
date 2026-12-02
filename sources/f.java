// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f(int i, e eVar, j11 j11Var, pd pdVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = j11Var;
        this.e = pdVar;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b;
        byte b2 = this.a;
        byte b3 = 2;
        byte b4 = 1;
        int i = this.d;
        byte b5 = 0;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b2) {
            case 0:
                b1 b1Var = (b1) obj5;
                ura uraVar = (ura) obj4;
                TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = (TLRPC.TL_messages_composeMessageWithAI) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = b1Var.z2;
                b1Var.S2 = -1;
                b1Var.T2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        op8.u(frameLayout, b1Var.H0, tL_error, false);
                        uraVar.i(null);
                        b1Var.C2 = true;
                        b1Var.D2 = false;
                        b1Var.o1(true);
                        break;
                    } else {
                        new b41(frameLayout, b1Var.H0).I(R.raw.star_premium_2, pf6.M0(2131754986, null), ol.T2(pf6.M0(2131754987, null))).j();
                        b1Var.D2 = true;
                        b1Var.o1(true);
                        break;
                    }
                } else if (tL_composedMessageWithAI == null) {
                    uraVar.i(null);
                    b1Var.C2 = true;
                    b1Var.D2 = false;
                    b1Var.o1(true);
                    break;
                } else {
                    uraVar.i(null);
                    b1Var.D2 = false;
                    b1Var.o1(true);
                    b1Var.U2[i] = tL_messages_composeMessageWithAI;
                    if (i == 0) {
                        b1Var.Q1 = false;
                        b1Var.R1 = t87.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 1) {
                        b1Var.T1 = false;
                        b1Var.U1 = t87.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 2) {
                        b1Var.W1 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_composedMessageWithAI.diff_text;
                        if (tL_textWithEntities != null) {
                            b1Var.X1 = t87.h0(tL_textWithEntities, false);
                            b1Var.Z1 = t87.h0(tL_composedMessageWithAI.result_text, false);
                        } else {
                            CharSequence h0 = t87.h0(tL_composedMessageWithAI.result_text, false);
                            b1Var.Z1 = h0;
                            b1Var.X1 = h0;
                        }
                    }
                    b1Var.M2.O(true);
                    break;
                }
            case 1:
                b1 b1Var2 = (b1) obj5;
                ura uraVar2 = (ura) obj4;
                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = (TLRPC.TL_messages_composeRichMessageWithAI) obj3;
                TLRPC.TL_composedRichMessageWithAI tL_composedRichMessageWithAI = (TLRPC.TL_composedRichMessageWithAI) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = b1Var2.z2;
                b1Var2.S2 = -1;
                b1Var2.T2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        op8.u(frameLayout2, b1Var2.H0, tL_error2, false);
                        uraVar2.i(null);
                        b1Var2.C2 = true;
                        b1Var2.D2 = false;
                        b1Var2.o1(true);
                        break;
                    } else {
                        new b41(frameLayout2, b1Var2.H0).I(R.raw.star_premium_2, pf6.M0(2131754986, null), ol.T2(pf6.M0(2131754987, null))).j();
                        b1Var2.D2 = true;
                        b1Var2.o1(true);
                        break;
                    }
                } else if (tL_composedRichMessageWithAI == null) {
                    uraVar2.i(null);
                    b1Var2.C2 = true;
                    b1Var2.D2 = false;
                    b1Var2.o1(true);
                    break;
                } else {
                    uraVar2.i(null);
                    b1Var2.D2 = false;
                    b1Var2.o1(true);
                    b1Var2.V2[i] = tL_messages_composeRichMessageWithAI;
                    if (i == 0) {
                        b1Var2.Q1 = false;
                        b1Var2.S1 = tL_composedRichMessageWithAI.result;
                    } else if (i == 1) {
                        b1Var2.T1 = false;
                        b1Var2.V1 = tL_composedRichMessageWithAI.result;
                    } else if (i == 2) {
                        b1Var2.W1 = false;
                        b1Var2.Y1 = tL_composedRichMessageWithAI.result;
                    }
                    b1Var2.M2.O(true);
                    break;
                }
                break;
            case 2:
                qu quVar = (qu) obj5;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i2 = this.d;
                if (tL_error3 != null) {
                    ol.d3(new et6((Object) quVar, i2, (Object) tL_error3, (Object) tL_channels_joinChannel, (byte) 3));
                    break;
                } else {
                    if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                        TLRPC.Updates updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                        int i3 = 0;
                        while (true) {
                            if (i3 < updates.updates.size()) {
                                TLRPC.Update update = updates.updates.get(i3);
                                if ((update instanceof TL_update.TL_updateNewChannelMessage) && (((TL_update.TL_updateNewChannelMessage) update).message.action instanceof TLRPC.TL_messageActionChatAddUser)) {
                                    b = 1;
                                } else {
                                    i3++;
                                }
                            } else {
                                b = 0;
                            }
                        }
                        zg7.s1(i2).X3(updates, false);
                        b5 = b;
                    } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                        ol.d3(new fj7(i2, chatInviteJoinResult, (Object) chat, (byte) 4));
                        b5 = 1;
                    }
                    if (b5 == 0) {
                        zg7.s1(i2).B0(chat.id, true);
                    }
                    ol.d3(new c1(quVar, (byte) 19));
                    ol.e3(new ge(i2, chat, b3), 1000L);
                    pj7 a0 = pj7.a0(i2);
                    long j = chat.id;
                    a0.T1(-j, j, new ArrayList(), null);
                    break;
                }
            case 3:
                zs0 zs0Var = (zs0) obj4;
                as7[] as7VarArr = (as7[]) obj3;
                ((int[]) obj5)[0] = -1;
                TLRPC.MessageMedia messageMedia = ((TL_account.webPagePreview) obj).media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    TLRPC.WebPage webPage = messageMedia.webpage;
                    if (!(webPage instanceof TLRPC.TL_webPageEmpty)) {
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            if (webPage instanceof TLRPC.TL_webPagePending) {
                                long j2 = webPage.id;
                                int i4 = this.d;
                                ct0 ct0Var = new ct0(j2, as7VarArr, i4, zs0Var);
                                as7VarArr[0] = ct0Var;
                                es7.f(i4).a(ct0Var, 60);
                                break;
                            } else {
                                zs0Var.a(webPage instanceof TLRPC.TL_webPage ? webPage : null);
                                break;
                            }
                        } else {
                            zs0Var.a(null);
                            break;
                        }
                    }
                }
                zs0Var.a(null);
                break;
            case 4:
                z71 z71Var = (z71) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (z71Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && z71Var.b(obj6)) {
                        z71Var.a(pair, obj2);
                        sg sgVar = new sg((Object) z71Var, (Object) pair, obj2, false, (byte) 2);
                        z71Var = z71Var;
                        pair = pair;
                        ol.d3(sgVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    z71Var.f(i5, obj6, longValue, new y71(z71Var, pair, obj2, i5, obj6));
                    break;
                } else {
                    z71Var.a(pair, obj2);
                    ol.d3(new sg((Object) z71Var, (Object) pair, obj2, true, (byte) 2));
                    break;
                }
                break;
            case 5:
                pd[] pdVarArr = (pd[]) obj5;
                e eVar = (e) obj4;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                pd pdVar = pdVarArr[0];
                if (pdVar != null) {
                    pdVar.dismiss();
                    pdVarArr[0] = null;
                }
                if (tL_error4 != null) {
                    b41.b0(eVar).g0(tL_error4, false);
                    break;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        wt2.v(null, 2131751862, b41.b0(eVar), R.raw.info, 36);
                        break;
                    } else if (arrayList.isEmpty()) {
                        b41.b0(eVar).Q(R.raw.info, 36, "").j();
                        break;
                    } else {
                        eVar.showDialog(new nq2(eVar, 0L, arrayList, new g71(eVar, chat2, i, b4)));
                        break;
                    }
                }
                break;
            case 6:
                e eVar2 = (e) obj5;
                j11 j11Var = (j11) obj4;
                pd pdVar2 = (pd) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 != null && tL_error5 == null) {
                    zg7.s1(i).X3(updates2, false);
                }
                ol.d3(new cp1(eVar2, tL_error5, j11Var, pdVar2, false, (byte) 22));
                break;
            case 7:
                ((xq7) obj5).L0(i, (uq7) obj4, (Context) obj3, (ArrayList) obj);
                break;
            case 8:
                Context context = (Context) obj4;
                ky0 ky0Var = (ky0) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                String str = (String) obj2;
                ((a61) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        String M0 = pf6.M0(2131747346, null);
                        pd pdVar3 = alertDialog$Builder.a;
                        pdVar3.S = M0;
                        pdVar3.U = pf6.M0(2131747347, null);
                        alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                        pdVar3.setOnDismissListener(new o1(ky0Var, (byte) 28));
                        alertDialog$Builder.o();
                        break;
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            if (str != null) {
                                new b41(ky0Var.E, ky0Var.H0).f0(str, false);
                                break;
                            } else if (passkey != null) {
                                zg7.s1(i).u4(0L, "SETUP_PASSKEY");
                                if (S instanceof PasskeysActivity) {
                                    ky0Var.dismiss();
                                    ((PasskeysActivity) S).Z(passkey);
                                    break;
                                } else if (S instanceof PrivacySettingsActivity) {
                                    ky0Var.dismiss();
                                    PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) S;
                                    ArrayList arrayList2 = privacySettingsActivity.e;
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    arrayList2.add(passkey);
                                    privacySettingsActivity.F0(true);
                                    S.presentFragment(new PasskeysActivity(arrayList2));
                                    break;
                                } else {
                                    ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.getPasskeys(), new pc(b5), new p((Object) ky0Var, (Object) passkey, (Object) str, (byte) 25));
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 9:
                boolean[] zArr = (boolean[]) obj5;
                Context context2 = (Context) obj4;
                stb stbVar = (stb) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i6 = this.d;
                    xy4.c(i6).j(l2.longValue(), new h56(zArr, context2, stbVar, i6, str2, (byte) 1));
                    break;
                } else {
                    zArr[0] = false;
                    break;
                }
                break;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                jic jicVar = (jic) obj3;
                String str3 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (!zArr2[0]) {
                    if (str3 != null) {
                        arrayList3.set(i, str3);
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            if (arrayList3.get(i7) == null) {
                                break;
                            }
                        }
                        zArr2[0] = true;
                        jicVar.a(TextUtils.join("", arrayList3), Boolean.FALSE);
                        break;
                    } else {
                        zArr2[0] = true;
                        jicVar.a(null, bool);
                        break;
                    }
                }
                break;
            default:
                stb stbVar2 = (stb) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(ywc.p0(i, j3, stbVar2));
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
