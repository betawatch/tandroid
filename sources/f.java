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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f(int i, e eVar, k11 k11Var, qd qdVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = k11Var;
        this.e = qdVar;
    }

    @Override // yjc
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
                gta gtaVar = (gta) obj4;
                TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = (TLRPC.TL_messages_composeMessageWithAI) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = b1Var.z2;
                b1Var.S2 = -1;
                b1Var.T2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        xq8.u(frameLayout, b1Var.H0, tL_error, false);
                        gtaVar.i(null);
                        b1Var.C2 = true;
                        b1Var.D2 = false;
                        b1Var.o1(true);
                        break;
                    } else {
                        new c41(frameLayout, b1Var.H0).I(R.raw.star_premium_2, ag6.M0(2131754986, null), pl.U2(ag6.M0(2131754987, null))).j();
                        b1Var.D2 = true;
                        b1Var.o1(true);
                        break;
                    }
                } else if (tL_composedMessageWithAI == null) {
                    gtaVar.i(null);
                    b1Var.C2 = true;
                    b1Var.D2 = false;
                    b1Var.o1(true);
                    break;
                } else {
                    gtaVar.i(null);
                    b1Var.D2 = false;
                    b1Var.o1(true);
                    b1Var.U2[i] = tL_messages_composeMessageWithAI;
                    if (i == 0) {
                        b1Var.Q1 = false;
                        b1Var.R1 = e97.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 1) {
                        b1Var.T1 = false;
                        b1Var.U1 = e97.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 2) {
                        b1Var.W1 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_composedMessageWithAI.diff_text;
                        if (tL_textWithEntities != null) {
                            b1Var.X1 = e97.h0(tL_textWithEntities, false);
                            b1Var.Z1 = e97.h0(tL_composedMessageWithAI.result_text, false);
                        } else {
                            CharSequence h0 = e97.h0(tL_composedMessageWithAI.result_text, false);
                            b1Var.Z1 = h0;
                            b1Var.X1 = h0;
                        }
                    }
                    b1Var.M2.O(true);
                    break;
                }
            case 1:
                b1 b1Var2 = (b1) obj5;
                gta gtaVar2 = (gta) obj4;
                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = (TLRPC.TL_messages_composeRichMessageWithAI) obj3;
                TLRPC.TL_composedRichMessageWithAI tL_composedRichMessageWithAI = (TLRPC.TL_composedRichMessageWithAI) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = b1Var2.z2;
                b1Var2.S2 = -1;
                b1Var2.T2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        xq8.u(frameLayout2, b1Var2.H0, tL_error2, false);
                        gtaVar2.i(null);
                        b1Var2.C2 = true;
                        b1Var2.D2 = false;
                        b1Var2.o1(true);
                        break;
                    } else {
                        new c41(frameLayout2, b1Var2.H0).I(R.raw.star_premium_2, ag6.M0(2131754986, null), pl.U2(ag6.M0(2131754987, null))).j();
                        b1Var2.D2 = true;
                        b1Var2.o1(true);
                        break;
                    }
                } else if (tL_composedRichMessageWithAI == null) {
                    gtaVar2.i(null);
                    b1Var2.C2 = true;
                    b1Var2.D2 = false;
                    b1Var2.o1(true);
                    break;
                } else {
                    gtaVar2.i(null);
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
                ru ruVar = (ru) obj5;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i2 = this.d;
                if (tL_error3 != null) {
                    pl.e3(new pt6((Object) ruVar, i2, (Object) tL_error3, (Object) tL_channels_joinChannel, (byte) 3));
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
                        kh7.s1(i2).Z3(updates, false);
                        b5 = b;
                    } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                        pl.e3(new qj7(i2, chatInviteJoinResult, (Object) chat, (byte) 4));
                        b5 = 1;
                    }
                    if (b5 == 0) {
                        kh7.s1(i2).B0(chat.id, true);
                    }
                    pl.e3(new c1(ruVar, (byte) 19));
                    pl.f3(new he(i2, chat, b3), 1000L);
                    ak7 a0 = ak7.a0(i2);
                    long j = chat.id;
                    a0.U1(-j, j, new ArrayList(), null);
                    break;
                }
            case 3:
                at0 at0Var = (at0) obj4;
                nt7[] nt7VarArr = (nt7[]) obj3;
                ((int[]) obj5)[0] = -1;
                TLRPC.MessageMedia messageMedia = ((TL_account.webPagePreview) obj).media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    TLRPC.WebPage webPage = messageMedia.webpage;
                    if (!(webPage instanceof TLRPC.TL_webPageEmpty)) {
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            if (webPage instanceof TLRPC.TL_webPagePending) {
                                long j2 = webPage.id;
                                int i4 = this.d;
                                dt0 dt0Var = new dt0(j2, nt7VarArr, i4, at0Var);
                                nt7VarArr[0] = dt0Var;
                                rt7.f(i4).a(dt0Var, 62);
                                break;
                            } else {
                                at0Var.a(webPage instanceof TLRPC.TL_webPage ? webPage : null);
                                break;
                            }
                        } else {
                            at0Var.a(null);
                            break;
                        }
                    }
                }
                at0Var.a(null);
                break;
            case 4:
                a81 a81Var = (a81) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (a81Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && a81Var.b(obj6)) {
                        a81Var.a(pair, obj2);
                        tg tgVar = new tg((Object) a81Var, (Object) pair, obj2, false, (byte) 2);
                        a81Var = a81Var;
                        pair = pair;
                        pl.e3(tgVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    a81Var.f(i5, obj6, longValue, new z71(a81Var, pair, obj2, i5, obj6));
                    break;
                } else {
                    a81Var.a(pair, obj2);
                    pl.e3(new tg((Object) a81Var, (Object) pair, obj2, true, (byte) 2));
                    break;
                }
                break;
            case 5:
                qd[] qdVarArr = (qd[]) obj5;
                e eVar = (e) obj4;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    qdVar.dismiss();
                    qdVarArr[0] = null;
                }
                if (tL_error4 != null) {
                    c41.b0(eVar).g0(tL_error4, false);
                    break;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        zt2.u(null, 2131751862, c41.b0(eVar), R.raw.info, 36);
                        break;
                    } else if (arrayList.isEmpty()) {
                        c41.b0(eVar).Q(R.raw.info, 36, "").j();
                        break;
                    } else {
                        eVar.showDialog(new oq2(eVar, 0L, arrayList, new h71(eVar, chat2, i, b4)));
                        break;
                    }
                }
                break;
            case 6:
                e eVar2 = (e) obj5;
                k11 k11Var = (k11) obj4;
                qd qdVar2 = (qd) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 != null && tL_error5 == null) {
                    kh7.s1(i).Z3(updates2, false);
                }
                pl.e3(new dp1(eVar2, tL_error5, k11Var, qdVar2, false, (byte) 22));
                break;
            case 7:
                ((lr7) obj5).Z0(i, (hr7) obj4, (Context) obj3, (ArrayList) obj);
                break;
            case 8:
                Context context = (Context) obj4;
                ly0 ly0Var = (ly0) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                String str = (String) obj2;
                ((b61) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        String M0 = ag6.M0(2131747306, null);
                        qd qdVar3 = alertDialog$Builder.a;
                        qdVar3.S = M0;
                        qdVar3.U = ag6.M0(2131747307, null);
                        alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                        qdVar3.setOnDismissListener(new o1(ly0Var, (byte) 28));
                        alertDialog$Builder.o();
                        break;
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            if (str != null) {
                                new c41(ly0Var.E, ly0Var.H0).f0(str, false);
                                break;
                            } else if (passkey != null) {
                                kh7.s1(i).w4(0L, "SETUP_PASSKEY");
                                if (S instanceof PasskeysActivity) {
                                    ly0Var.dismiss();
                                    ((PasskeysActivity) S).Z(passkey);
                                    break;
                                } else if (S instanceof PrivacySettingsActivity) {
                                    ly0Var.dismiss();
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
                                    ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.getPasskeys(), new qc(b5), new p((Object) ly0Var, (Object) passkey, (Object) str, (byte) 25));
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
                hvb hvbVar = (hvb) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i6 = this.d;
                    gz4.c(i6).j(l2.longValue(), new r56(zArr, context2, hvbVar, i6, str2, (byte) 1));
                    break;
                } else {
                    zArr[0] = false;
                    break;
                }
                break;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                yjc yjcVar = (yjc) obj3;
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
                        yjcVar.a(TextUtils.join("", arrayList3), Boolean.FALSE);
                        break;
                    } else {
                        zArr2[0] = true;
                        yjcVar.a(null, bool);
                        break;
                    }
                }
                break;
            default:
                hvb hvbVar2 = (hvb) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(pyc.p0(i, j3, hvbVar2));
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
