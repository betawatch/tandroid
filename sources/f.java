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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f(int i, e eVar, p11 p11Var, wd wdVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = p11Var;
        this.e = wdVar;
    }

    @Override // fkc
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
                tta ttaVar = (tta) obj4;
                TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = (TLRPC.TL_messages_composeMessageWithAI) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = b1Var.z2;
                b1Var.S2 = -1;
                b1Var.T2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        er8.u(frameLayout, b1Var.H0, tL_error, false);
                        ttaVar.i(null);
                        b1Var.C2 = true;
                        b1Var.D2 = false;
                        b1Var.o1(true);
                        break;
                    } else {
                        new h41(frameLayout, b1Var.H0).I(R.raw.star_premium_2, fg6.M0(2131754986, null), ul.U2(fg6.M0(2131754987, null))).j();
                        b1Var.D2 = true;
                        b1Var.o1(true);
                        break;
                    }
                } else if (tL_composedMessageWithAI == null) {
                    ttaVar.i(null);
                    b1Var.C2 = true;
                    b1Var.D2 = false;
                    b1Var.o1(true);
                    break;
                } else {
                    ttaVar.i(null);
                    b1Var.D2 = false;
                    b1Var.o1(true);
                    b1Var.U2[i] = tL_messages_composeMessageWithAI;
                    if (i == 0) {
                        b1Var.Q1 = false;
                        b1Var.R1 = k97.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 1) {
                        b1Var.T1 = false;
                        b1Var.U1 = k97.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 2) {
                        b1Var.W1 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_composedMessageWithAI.diff_text;
                        if (tL_textWithEntities != null) {
                            b1Var.X1 = k97.h0(tL_textWithEntities, false);
                            b1Var.Z1 = k97.h0(tL_composedMessageWithAI.result_text, false);
                        } else {
                            CharSequence h0 = k97.h0(tL_composedMessageWithAI.result_text, false);
                            b1Var.Z1 = h0;
                            b1Var.X1 = h0;
                        }
                    }
                    b1Var.M2.O(true);
                    break;
                }
            case 1:
                b1 b1Var2 = (b1) obj5;
                tta ttaVar2 = (tta) obj4;
                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = (TLRPC.TL_messages_composeRichMessageWithAI) obj3;
                TLRPC.TL_composedRichMessageWithAI tL_composedRichMessageWithAI = (TLRPC.TL_composedRichMessageWithAI) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = b1Var2.z2;
                b1Var2.S2 = -1;
                b1Var2.T2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        er8.u(frameLayout2, b1Var2.H0, tL_error2, false);
                        ttaVar2.i(null);
                        b1Var2.C2 = true;
                        b1Var2.D2 = false;
                        b1Var2.o1(true);
                        break;
                    } else {
                        new h41(frameLayout2, b1Var2.H0).I(R.raw.star_premium_2, fg6.M0(2131754986, null), ul.U2(fg6.M0(2131754987, null))).j();
                        b1Var2.D2 = true;
                        b1Var2.o1(true);
                        break;
                    }
                } else if (tL_composedRichMessageWithAI == null) {
                    ttaVar2.i(null);
                    b1Var2.C2 = true;
                    b1Var2.D2 = false;
                    b1Var2.o1(true);
                    break;
                } else {
                    ttaVar2.i(null);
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
                wu wuVar = (wu) obj5;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i2 = this.d;
                if (tL_error3 != null) {
                    ul.e3(new vt6((Object) wuVar, i2, (Object) tL_error3, (Object) tL_channels_joinChannel, (byte) 3));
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
                        qh7.s1(i2).Z3(updates, false);
                        b5 = b;
                    } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                        ul.e3(new wj7(i2, chatInviteJoinResult, (Object) chat, (byte) 4));
                        b5 = 1;
                    }
                    if (b5 == 0) {
                        qh7.s1(i2).B0(chat.id, true);
                    }
                    ul.e3(new c1(wuVar, (byte) 19));
                    ul.f3(new ne(i2, chat, b3), 1000L);
                    gk7 a0 = gk7.a0(i2);
                    long j = chat.id;
                    a0.U1(-j, j, new ArrayList(), null);
                    break;
                }
            case 3:
                ft0 ft0Var = (ft0) obj4;
                ut7[] ut7VarArr = (ut7[]) obj3;
                ((int[]) obj5)[0] = -1;
                TLRPC.MessageMedia messageMedia = ((TL_account.webPagePreview) obj).media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    TLRPC.WebPage webPage = messageMedia.webpage;
                    if (!(webPage instanceof TLRPC.TL_webPageEmpty)) {
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            if (webPage instanceof TLRPC.TL_webPagePending) {
                                long j2 = webPage.id;
                                int i4 = this.d;
                                it0 it0Var = new it0(j2, ut7VarArr, i4, ft0Var);
                                ut7VarArr[0] = it0Var;
                                yt7.f(i4).a(it0Var, 62);
                                break;
                            } else {
                                ft0Var.a(webPage instanceof TLRPC.TL_webPage ? webPage : null);
                                break;
                            }
                        } else {
                            ft0Var.a(null);
                            break;
                        }
                    }
                }
                ft0Var.a(null);
                break;
            case 4:
                f81 f81Var = (f81) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (f81Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && f81Var.b(obj6)) {
                        f81Var.a(pair, obj2);
                        zg zgVar = new zg((Object) f81Var, (Object) pair, obj2, false, (byte) 2);
                        f81Var = f81Var;
                        pair = pair;
                        ul.e3(zgVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    f81Var.f(i5, obj6, longValue, new e81(f81Var, pair, obj2, i5, obj6));
                    break;
                } else {
                    f81Var.a(pair, obj2);
                    ul.e3(new zg((Object) f81Var, (Object) pair, obj2, true, (byte) 2));
                    break;
                }
                break;
            case 5:
                wd[] wdVarArr = (wd[]) obj5;
                e eVar = (e) obj4;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                wd wdVar = wdVarArr[0];
                if (wdVar != null) {
                    wdVar.dismiss();
                    wdVarArr[0] = null;
                }
                if (tL_error4 != null) {
                    h41.b0(eVar).g0(tL_error4, false);
                    break;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        gu2.u(null, 2131751863, h41.b0(eVar), R.raw.info, 36);
                        break;
                    } else if (arrayList.isEmpty()) {
                        h41.b0(eVar).Q(R.raw.info, 36, "").j();
                        break;
                    } else {
                        eVar.showDialog(new sq2(eVar, 0L, arrayList, new m71(eVar, chat2, i, b4)));
                        break;
                    }
                }
                break;
            case 6:
                e eVar2 = (e) obj5;
                p11 p11Var = (p11) obj4;
                wd wdVar2 = (wd) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 != null && tL_error5 == null) {
                    qh7.s1(i).Z3(updates2, false);
                }
                ul.e3(new jp1(eVar2, tL_error5, p11Var, wdVar2, false, (byte) 22));
                break;
            case 7:
                ((rr7) obj5).a1(i, (nr7) obj4, (Context) obj3, (ArrayList) obj);
                break;
            case 8:
                Context context = (Context) obj4;
                qy0 qy0Var = (qy0) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                String str = (String) obj2;
                ((g61) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        String M0 = fg6.M0(2131747307, null);
                        wd wdVar3 = alertDialog$Builder.a;
                        wdVar3.S = M0;
                        wdVar3.U = fg6.M0(2131747308, null);
                        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                        wdVar3.setOnDismissListener(new o1(qy0Var, (byte) 28));
                        alertDialog$Builder.o();
                        break;
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            if (str != null) {
                                new h41(qy0Var.E, qy0Var.H0).f0(str, false);
                                break;
                            } else if (passkey != null) {
                                qh7.s1(i).w4(0L, "SETUP_PASSKEY");
                                if (S instanceof PasskeysActivity) {
                                    qy0Var.dismiss();
                                    ((PasskeysActivity) S).Z(passkey);
                                    break;
                                } else if (S instanceof PrivacySettingsActivity) {
                                    qy0Var.dismiss();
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
                                    ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.getPasskeys(), new sc(b5), new p((Object) qy0Var, (Object) passkey, (Object) str, (byte) 25));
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
                nvb nvbVar = (nvb) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i6 = this.d;
                    mz4.c(i6).j(l2.longValue(), new w56(zArr, context2, nvbVar, i6, str2, (byte) 1));
                    break;
                } else {
                    zArr[0] = false;
                    break;
                }
                break;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                fkc fkcVar = (fkc) obj3;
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
                        fkcVar.a(TextUtils.join("", arrayList3), Boolean.FALSE);
                        break;
                    } else {
                        zArr2[0] = true;
                        fkcVar.a(null, bool);
                        break;
                    }
                }
                break;
            default:
                nvb nvbVar2 = (nvb) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(wyc.p0(i, j3, nvbVar2));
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
