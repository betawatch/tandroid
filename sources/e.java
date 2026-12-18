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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e(int i, org.telegram.ui.ActionBar.e eVar, k21 k21Var, ee eeVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = k21Var;
        this.e = eeVar;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b;
        byte b2 = this.a;
        byte b3 = 1;
        int i = this.d;
        byte b4 = 0;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b2) {
            case 0:
                a1 a1Var = (a1) obj5;
                t3b t3bVar = (t3b) obj4;
                TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = (TLRPC.TL_messages_composeMessageWithAI) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = a1Var.C2;
                a1Var.V2 = -1;
                a1Var.W2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        wz8.v(frameLayout, a1Var.K0, tL_error, false);
                        t3bVar.i(null);
                        a1Var.F2 = true;
                        a1Var.G2 = false;
                        a1Var.o1(true);
                        break;
                    } else {
                        new d51(frameLayout, a1Var.K0).I(R.raw.star_premium_2, on6.M0(2131754986, null), cm.V2(on6.M0(2131754987, null))).j();
                        a1Var.G2 = true;
                        a1Var.o1(true);
                        break;
                    }
                } else if (tL_composedMessageWithAI == null) {
                    t3bVar.i(null);
                    a1Var.F2 = true;
                    a1Var.G2 = false;
                    a1Var.o1(true);
                    break;
                } else {
                    t3bVar.i(null);
                    a1Var.G2 = false;
                    a1Var.o1(true);
                    a1Var.X2[i] = tL_messages_composeMessageWithAI;
                    if (i == 0) {
                        a1Var.T1 = false;
                        a1Var.U1 = ug7.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 1) {
                        a1Var.W1 = false;
                        a1Var.X1 = ug7.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 2) {
                        a1Var.Z1 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_composedMessageWithAI.diff_text;
                        if (tL_textWithEntities != null) {
                            a1Var.a2 = ug7.h0(tL_textWithEntities, false);
                            a1Var.c2 = ug7.h0(tL_composedMessageWithAI.result_text, false);
                        } else {
                            CharSequence h0 = ug7.h0(tL_composedMessageWithAI.result_text, false);
                            a1Var.c2 = h0;
                            a1Var.a2 = h0;
                        }
                    }
                    a1Var.P2.O(true);
                    break;
                }
                break;
            case 1:
                a1 a1Var2 = (a1) obj5;
                t3b t3bVar2 = (t3b) obj4;
                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = (TLRPC.TL_messages_composeRichMessageWithAI) obj3;
                TLRPC.TL_composedRichMessageWithAI tL_composedRichMessageWithAI = (TLRPC.TL_composedRichMessageWithAI) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = a1Var2.C2;
                a1Var2.V2 = -1;
                a1Var2.W2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        wz8.v(frameLayout2, a1Var2.K0, tL_error2, false);
                        t3bVar2.i(null);
                        a1Var2.F2 = true;
                        a1Var2.G2 = false;
                        a1Var2.o1(true);
                        break;
                    } else {
                        new d51(frameLayout2, a1Var2.K0).I(R.raw.star_premium_2, on6.M0(2131754986, null), cm.V2(on6.M0(2131754987, null))).j();
                        a1Var2.G2 = true;
                        a1Var2.o1(true);
                        break;
                    }
                } else if (tL_composedRichMessageWithAI == null) {
                    t3bVar2.i(null);
                    a1Var2.F2 = true;
                    a1Var2.G2 = false;
                    a1Var2.o1(true);
                    break;
                } else {
                    t3bVar2.i(null);
                    a1Var2.G2 = false;
                    a1Var2.o1(true);
                    a1Var2.Y2[i] = tL_messages_composeRichMessageWithAI;
                    if (i == 0) {
                        a1Var2.T1 = false;
                        a1Var2.V1 = tL_composedRichMessageWithAI.result;
                    } else if (i == 1) {
                        a1Var2.W1 = false;
                        a1Var2.Y1 = tL_composedRichMessageWithAI.result;
                    } else if (i == 2) {
                        a1Var2.Z1 = false;
                        a1Var2.b2 = tL_composedRichMessageWithAI.result;
                    }
                    a1Var2.P2.O(true);
                    break;
                }
                break;
            case 2:
                dv dvVar = (dv) obj5;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i2 = this.d;
                if (tL_error3 != null) {
                    cm.f3(new i17((Object) dvVar, i2, (Object) tL_error3, (Object) tL_channels_joinChannel, (byte) 3));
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
                        ep7.s1(i2).Z3(updates, false);
                        b4 = b;
                    } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                        cm.f3(new ir7(i2, chatInviteJoinResult, (Object) chat, (byte) 4));
                        b4 = 1;
                    }
                    if (b4 == 0) {
                        ep7.s1(i2).B0(chat.id, true);
                    }
                    cm.f3(new b1(dvVar, (byte) 20));
                    cm.g3(new ce(i2, (Object) chat, (byte) 3), 1000L);
                    sr7 a0 = sr7.a0(i2);
                    long j = chat.id;
                    a0.W1(-j, j, new ArrayList(), null);
                    break;
                }
                break;
            case 3:
                yt0 yt0Var = (yt0) obj4;
                r18[] r18VarArr = (r18[]) obj3;
                ((int[]) obj5)[0] = -1;
                TLRPC.MessageMedia messageMedia = ((TL_account.webPagePreview) obj).media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    TLRPC.WebPage webPage = messageMedia.webpage;
                    if (!(webPage instanceof TLRPC.TL_webPageEmpty)) {
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            if (webPage instanceof TLRPC.TL_webPagePending) {
                                long j2 = webPage.id;
                                int i4 = this.d;
                                bu0 bu0Var = new bu0(j2, r18VarArr, i4, yt0Var);
                                r18VarArr[0] = bu0Var;
                                v18.f(i4).a(bu0Var, 62);
                                break;
                            } else {
                                yt0Var.a(webPage instanceof TLRPC.TL_webPage ? webPage : null);
                                break;
                            }
                        } else {
                            yt0Var.a(null);
                            break;
                        }
                    }
                }
                yt0Var.a(null);
                break;
            case 4:
                e91 e91Var = (e91) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (e91Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && e91Var.b(obj6)) {
                        e91Var.a(pair, obj2);
                        gh ghVar = new gh((Object) e91Var, (Object) pair, obj2, false, (byte) 2);
                        e91Var = e91Var;
                        pair = pair;
                        cm.f3(ghVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    e91Var.f(i5, obj6, longValue, new d91(e91Var, pair, obj2, i5, obj6));
                    break;
                } else {
                    e91Var.a(pair, obj2);
                    cm.f3(new gh((Object) e91Var, (Object) pair, obj2, true, (byte) 2));
                    break;
                }
                break;
            case 5:
                ee[] eeVarArr = (ee[]) obj5;
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj4;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ee eeVar = eeVarArr[0];
                if (eeVar != null) {
                    eeVar.dismiss();
                    eeVarArr[0] = null;
                }
                if (tL_error4 != null) {
                    d51.b0(eVar).g0(tL_error4, false);
                    break;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        xv2.v(null, 2131751864, d51.b0(eVar), R.raw.info, 36);
                        break;
                    } else if (arrayList.isEmpty()) {
                        d51.b0(eVar).Q(R.raw.info, 36, "").j();
                        break;
                    } else {
                        eVar.showDialog(new ns2(eVar, 0L, arrayList, new l81(eVar, chat2, i, b3)));
                        break;
                    }
                }
                break;
            case 6:
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj5;
                k21 k21Var = (k21) obj4;
                ee eeVar2 = (ee) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 != null && tL_error5 == null) {
                    ep7.s1(i).Z3(updates2, false);
                }
                cm.f3(new eq1(eVar2, tL_error5, k21Var, eeVar2));
                break;
            case 7:
                ((pz7) obj5).k1(i, (lz7) obj4, (Context) obj3, (ArrayList) obj);
                break;
            case 8:
                Context context = (Context) obj4;
                jz0 jz0Var = (jz0) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                String str = (String) obj2;
                ((f71) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        String M0 = on6.M0(2131747238, null);
                        ee eeVar3 = alertDialog$Builder.a;
                        eeVar3.V = M0;
                        eeVar3.X = on6.M0(2131747239, null);
                        alertDialog$Builder.j(on6.M0(2131747437, null), null);
                        eeVar3.setOnDismissListener(new n1(jz0Var, (byte) 28));
                        alertDialog$Builder.o();
                        break;
                    } else {
                        org.telegram.ui.ActionBar.e S = LaunchActivity.S();
                        if (S != null) {
                            if (str != null) {
                                new d51(jz0Var.H, jz0Var.K0).f0(str, false);
                                break;
                            } else if (passkey != null) {
                                ep7.s1(i).w4(0L, "SETUP_PASSKEY");
                                if (S instanceof PasskeysActivity) {
                                    jz0Var.dismiss();
                                    ((PasskeysActivity) S).g0(passkey);
                                    break;
                                } else if (S instanceof PrivacySettingsActivity) {
                                    jz0Var.dismiss();
                                    PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) S;
                                    ArrayList arrayList2 = privacySettingsActivity.e;
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    arrayList2.add(passkey);
                                    privacySettingsActivity.N0(true);
                                    S.presentFragment(new PasskeysActivity(arrayList2));
                                    break;
                                } else {
                                    ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.getPasskeys(), new tc(b4), new o((Object) jz0Var, (Object) passkey, (Object) str, (byte) 25));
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
                f6c f6cVar = (f6c) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i6 = this.d;
                    i45.c(i6).j(l2.longValue(), new fd6(zArr, context2, f6cVar, i6, str2, (byte) 1));
                    break;
                } else {
                    zArr[0] = false;
                    break;
                }
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                rvc rvcVar = (rvc) obj3;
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
                        rvcVar.a(TextUtils.join("", arrayList3), Boolean.FALSE);
                        break;
                    } else {
                        zArr2[0] = true;
                        rvcVar.a(null, bool);
                        break;
                    }
                }
                break;
            default:
                f6c f6cVar2 = (f6c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(vbd.w0(i, j3, f6cVar2));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ e(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = i;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ e(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = obj3;
    }

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = i;
    }
}
