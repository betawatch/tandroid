// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nf7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v125, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r11v33, types: [org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r9v29, types: [android.widget.TextView] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        TLRPC.User user;
        xi7 xi7Var;
        int i;
        int i2;
        zw0 zw0Var;
        TLRPC.TL_webPage tL_webPage;
        byte b = this.a;
        TLRPC.User user2 = null;
        boolean z2 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                xi7 xi7Var2 = (xi7) obj4;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) obj3;
                wn6 wn6Var = (wn6) obj2;
                wn6 wn6Var2 = (wn6) obj;
                if (!updates_difference.new_messages.isEmpty() || !updates_difference.new_encrypted_messages.isEmpty()) {
                    wn6 wn6Var3 = new wn6();
                    for (int i3 = 0; i3 < updates_difference.new_encrypted_messages.size(); i3++) {
                        ArrayList g = xi7Var2.getSecretChatHelper().g(updates_difference.new_encrypted_messages.get(i3));
                        if (g != null && !g.isEmpty()) {
                            updates_difference.new_messages.addAll(g);
                        }
                    }
                    vs5.T(updates_difference.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = xi7Var2.getUserConfig().e();
                    int i4 = 0;
                    while (i4 < updates_difference.new_messages.size()) {
                        TLRPC.Message message = updates_difference.new_messages.get(i4);
                        if (!(message instanceof TLRPC.TL_messageEmpty)) {
                            pa7.B0(message);
                            if (gi3.B(message.dialog_id)) {
                                z = z2;
                            } else {
                                TLRPC.MessageAction messageAction = message.action;
                                if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) wn6Var.f(messageAction.user_id)) != null && user.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                TLRPC.MessageAction messageAction2 = message.action;
                                if ((messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) || (messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    z = z2;
                                    message.unread = z;
                                    message.media_unread = z;
                                } else {
                                    ConcurrentHashMap concurrentHashMap = message.out ? xi7Var2.S : xi7Var2.R;
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(xi7Var2.getMessagesStorage().U(message.dialog_id, message.out));
                                        concurrentHashMap.put(Long.valueOf(message.dialog_id), num);
                                    }
                                    message.unread = num.intValue() < message.id;
                                    z = false;
                                }
                            }
                            long j = message.dialog_id;
                            if (j == e) {
                                message.unread = z;
                                message.media_unread = z;
                                message.out = true;
                            }
                            boolean contains = xi7Var2.n0.contains(Long.valueOf(j));
                            pa7 pa7Var = new pa7(xi7Var2.currentAccount, message, wn6Var, wn6Var2, contains, contains);
                            TLRPC.Message message2 = pa7Var.k;
                            if ((!message2.out || message2.from_scheduled) && pa7Var.F4()) {
                                arrayList.add(pa7Var);
                            }
                            ArrayList arrayList2 = (ArrayList) wn6Var3.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                wn6Var3.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(pa7Var);
                        }
                        i4++;
                        z2 = false;
                    }
                    xi7Var2.getMessagesStorage().a.b(new g47(xi7Var2, arrayList, updates_difference, wn6Var3));
                    xi7Var2.getSecretChatHelper().m();
                }
                if (updates_difference.other_updates.isEmpty()) {
                    xi7Var = xi7Var2;
                } else {
                    xi7Var = xi7Var2;
                    xi7Var.Y3(updates_difference.other_updates, updates_difference.users, updates_difference.chats, true, 0);
                }
                if (updates_difference instanceof TLRPC.TL_updates_difference) {
                    xi7Var.a2 = false;
                    xi7Var.getMessagesStorage().N1(updates_difference.state.seq);
                    xi7Var.getMessagesStorage().K1(updates_difference.state.date);
                    xi7Var.getMessagesStorage().L1(updates_difference.state.pts);
                    xi7Var.getMessagesStorage().M1(updates_difference.state.qts);
                    mf4.b("received difference: isUpdating = false");
                    xi7Var.getConnectionsManager().setIsUpdating(false);
                    for (int i5 = 0; i5 < 3; i5++) {
                        xi7Var.a4(i5, 1);
                    }
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                    xi7Var.getMessagesStorage().K1(updates_difference.intermediate_state.date);
                    xi7Var.getMessagesStorage().L1(updates_difference.intermediate_state.pts);
                    xi7Var.getMessagesStorage().M1(updates_difference.intermediate_state.qts);
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceEmpty) {
                    xi7Var.a2 = false;
                    xi7Var.getMessagesStorage().N1(updates_difference.seq);
                    xi7Var.getMessagesStorage().K1(updates_difference.date);
                    xi7Var.getConnectionsManager().setIsUpdating(false);
                    mf4.b("received differenceEmpty: isUpdating = false");
                    for (int i6 = 0; i6 < 3; i6++) {
                        xi7Var.a4(i6, 1);
                    }
                }
                ml7 messagesStorage = xi7Var.getMessagesStorage();
                ml7 messagesStorage2 = xi7Var.getMessagesStorage();
                messagesStorage2.I();
                int i7 = messagesStorage2.w;
                ml7 messagesStorage3 = xi7Var.getMessagesStorage();
                messagesStorage3.I();
                int i8 = messagesStorage3.r;
                ml7 messagesStorage4 = xi7Var.getMessagesStorage();
                messagesStorage4.I();
                int i9 = messagesStorage4.n;
                ml7 messagesStorage5 = xi7Var.getMessagesStorage();
                messagesStorage5.I();
                messagesStorage.C1(i7, i8, i9, messagesStorage5.s);
                if (o21.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    ml7 messagesStorage6 = xi7Var.getMessagesStorage();
                    messagesStorage6.I();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    ml7 messagesStorage7 = xi7Var.getMessagesStorage();
                    messagesStorage7.I();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    ml7 messagesStorage8 = xi7Var.getMessagesStorage();
                    messagesStorage8.I();
                    sb.append(messagesStorage8.w);
                    sb.append(" messages = ");
                    sb.append(updates_difference.new_messages.size());
                    sb.append(" users = ");
                    sb.append(updates_difference.users.size());
                    sb.append(" chats = ");
                    sb.append(updates_difference.chats.size());
                    sb.append(" other updates = ");
                    sb.append(updates_difference.other_updates.size());
                    mf4.b(sb.toString());
                    break;
                }
                break;
            case 1:
                xi7 xi7Var3 = (xi7) obj4;
                dk.c0(xi7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_channels_createChannel) obj, new Object[0]);
                xi7Var3.getNotificationCenter().k(32, new Object[0]);
                break;
            case 2:
                xi7 xi7Var4 = (xi7) obj4;
                dk.c0(xi7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_createChat) obj, new Object[0]);
                xi7Var4.getNotificationCenter().k(32, new Object[0]);
                break;
            case 3:
                dk.c0(((xi7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_editChatAdmin) obj, Boolean.FALSE);
                break;
            case 4:
                nea neaVar = (nea) obj;
                if (er0.b(((qfa) obj4).currentAccount).a((TLRPC.TL_messages_forwardMessages) obj3, (ArrayList) obj2, neaVar)) {
                    neaVar.run();
                    break;
                }
                break;
            case 5:
                String str = "https://t.me/addstyle/" + ((TL_aicompose.TL_aiComposeTone) obj3).slug;
                new w((b1) obj4, (Context) obj2, str, str, (iwb) obj).show();
                break;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                ?? r9 = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) kh6.M0(2131748241, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i10 = 0;
                while (true) {
                    if (i10 < iArr.length) {
                        if (iArr2[0] == iArr[i10]) {
                            spannableStringBuilder.append((CharSequence) strArr[i10]);
                            spannableStringBuilder.setSpan(new pgc(bm.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i10++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (njc.h(njc.t0).p()) {
                    wo2 wo2Var = new wo2(R.drawable.arrows_select, 0);
                    wo2Var.H = 0.7f;
                    float M = bm.M(-1.33f);
                    float M2 = bm.M(0.0f);
                    wo2Var.r = M;
                    wo2Var.s = M2;
                    wo2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    wo2 wo2Var2 = new wo2(R.drawable.mini_switch_lock, 0);
                    wo2Var2.H = 0.7f;
                    float M3 = bm.M(-1.33f);
                    float M4 = bm.M(0.0f);
                    wo2Var2.r = M3;
                    wo2Var2.s = M4;
                    wo2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(wo2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                r9.setText(spannableStringBuilder);
                break;
            case 7:
                ck ckVar = (ck) obj4;
                va vaVar = (va) obj3;
                de[] deVarArr = (de[]) obj2;
                View view = (View) obj;
                String trim = ckVar.getText().toString().trim();
                Uri parse = Uri.parse(trim);
                if (parse == null || parse.getHost() == null) {
                    parse = Uri.parse("https://" + trim);
                }
                if (parse != null && parse.getHost() != null) {
                    String lowerCase = parse.getHost().toLowerCase();
                    if (lowerCase.startsWith("www.")) {
                        lowerCase = lowerCase.substring(4);
                    }
                    vaVar.a(lowerCase);
                    de deVar = deVarArr[0];
                    if (deVar != null) {
                        deVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        break;
                    }
                } else {
                    bm.C3(ckVar);
                    break;
                }
                break;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                h61[] h61VarArr = (h61[]) obj3;
                u59 u59Var = (u59) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    wx6 wx6Var = new wx6((Object) zArr, (Object) h61VarArr, (Object) u59Var, (byte) 8);
                    SharedPreferences e1 = xi7.e1();
                    if (e1.getBoolean("proxycheckstatusip", false)) {
                        wx6Var.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = kh6.M0(2131746274, null);
                        de deVar2 = alertDialog$Builder.a;
                        deVar2.S = M0;
                        deVar2.U = kh6.M0(2131746273, null);
                        alertDialog$Builder.j(kh6.M0(2131746411, null), new o(e1, wx6Var, (byte) 11));
                        js8.y(null, 2131752563, alertDialog$Builder, null);
                        break;
                    }
                }
                break;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                glc glcVar = (glc) obj3;
                TLObject tLObject = (TLObject) obj2;
                glc glcVar2 = (glc) obj;
                if (tL_error != null) {
                    glcVar.a(tL_error);
                    break;
                } else if (tLObject instanceof TLRPC.payments_GiveawayInfo) {
                    glcVar2.a((TLRPC.payments_GiveawayInfo) tLObject);
                    break;
                }
                break;
            case 10:
                tp0 tp0Var = (tp0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                jp0 jp0Var = (jp0) obj;
                ArrayList arrayList3 = tp0Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    tp0Var.m0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList = (TL_stories.TL_premium_boostsList) tLObject2;
                    xi7.s1(tp0Var.T).k4(tL_premium_boostsList.users, false);
                    tp0Var.l0 = tL_premium_boostsList.next_offset;
                    arrayList3.addAll(tL_premium_boostsList.boosts);
                    int size = arrayList3.size();
                    int i11 = 0;
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj5 = arrayList3.get(i12);
                        i12++;
                        int i13 = ((TL_stories.Boost) obj5).multiplier;
                        if (i13 <= 0) {
                            i13 = 1;
                        }
                        i11 += i13;
                    }
                    tp0Var.c0 = Math.max(0, tL_premium_boostsList.count - i11);
                    tp0Var.b0 = !TextUtils.isEmpty(tL_premium_boostsList.next_offset) && tp0Var.c0 > 0;
                    tp0Var.o0 = tL_premium_boostsList.count;
                    if (jp0Var != null) {
                        jp0Var.run();
                        break;
                    }
                }
                break;
            case 11:
                tp0 tp0Var2 = (tp0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                jp0 jp0Var2 = (jp0) obj;
                ArrayList arrayList4 = tp0Var2.X;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    tp0Var2.n0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList2 = (TL_stories.TL_premium_boostsList) tLObject3;
                    xi7.s1(tp0Var2.T).k4(tL_premium_boostsList2.users, false);
                    tp0Var2.k0 = tL_premium_boostsList2.next_offset;
                    arrayList4.addAll(tL_premium_boostsList2.boosts);
                    int size2 = arrayList4.size();
                    int i14 = 0;
                    int i15 = 0;
                    while (i15 < size2) {
                        Object obj6 = arrayList4.get(i15);
                        i15++;
                        int i16 = ((TL_stories.Boost) obj6).multiplier;
                        if (i16 <= 0) {
                            i16 = 1;
                        }
                        i14 += i16;
                    }
                    tp0Var2.a0 = Math.max(0, tL_premium_boostsList2.count - i14);
                    tp0Var2.Z = !TextUtils.isEmpty(tL_premium_boostsList2.next_offset) && tp0Var2.a0 > 0;
                    tp0Var2.p0 = tL_premium_boostsList2.count;
                    if (jp0Var2 != null) {
                        jp0Var2.run();
                        break;
                    }
                }
                break;
            case 12:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList5 = (ArrayList) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                e S = LaunchActivity.S();
                m41 b0 = S != null ? m41.b0(S) : m41.Y();
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    b0.V(arrayList5, arrayList5.size() == 1 ? bm.V2(kh6.a0(null, null, 2131753045, bkc.r((TLRPC.User) arrayList5.get(0)), str2)) : bm.V2(kh6.G(arrayList5.size(), "BotInviteDoneMany", str2)), null, null).j();
                    break;
                } else {
                    if (tL_error2 != null) {
                        if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                            b0.t(arrayList5.size() == 1 ? bm.V2(kh6.a0(null, null, 2131753041, bkc.r((TLRPC.User) arrayList5.get(0)), str2)) : bm.V2(kh6.a0(null, null, 2131753040, str2)), null).j();
                            break;
                        } else {
                            String str3 = tL_error2.text;
                            if (str3 != null && !str3.startsWith("BOT_INVITE_")) {
                                b0.Z(tL_error2).j();
                                break;
                            }
                        }
                    }
                    b0.t(bm.V2(kh6.a0(null, null, 2131753039, str2)), null).j();
                    break;
                }
            case 13:
                iu0 iu0Var = (iu0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                ct0 ct0Var = iu0Var.n;
                ju0 ju0Var = iu0Var.r;
                if (!ju0Var.P) {
                    iu0Var.e = false;
                    if (tLObject5 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                        i = ((e) ju0Var).currentAccount;
                        xi7.s1(i).k4(starsStatus.users, false);
                        i2 = ((e) ju0Var).currentAccount;
                        xi7.s1(i2).d4(starsStatus.chats, false);
                        boolean z3 = ((starsStatus.flags & 1) == 0 || starsStatus.next_offset == null) ? false : true;
                        if (z3 && TextUtils.equals(str4, starsStatus.next_offset)) {
                            iu0Var.h = true;
                        } else {
                            iu0Var.b.addAll(starsStatus.history);
                            iu0Var.d = starsStatus.next_offset;
                            iu0Var.f = !z3;
                        }
                    } else {
                        iu0Var.h = true;
                        if (tL_error3 != null) {
                            m41.e0(tL_error3);
                        }
                    }
                    iu0Var.c.h3.O(false);
                    iu0Var.removeCallbacks(ct0Var);
                    iu0Var.post(ct0Var);
                    break;
                }
                break;
            case 14:
                vy0 vy0Var = (vy0) obj2;
                zu0 zu0Var = (zu0) obj;
                ((l61) obj4).setLoading(false);
                if (((TLObject) obj3) instanceof TLRPC.TL_boolTrue) {
                    vy0Var.dismiss();
                    zu0Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 15:
                vw0 vw0Var = (vw0) obj4;
                xw0 xw0Var = (xw0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (!vw0Var.c || ((zw0Var = vw0Var.R) != null && zw0Var.m(xw0Var))) {
                    vw0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                    break;
                } else {
                    mf4.b("notifyEvent " + str5 + " dropped after document change");
                    break;
                }
                break;
            case 16:
                a61 a61Var = (a61) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                qx1 qx1Var = (qx1) obj;
                ArrayList arrayList6 = a61Var.b;
                if (tLObject6 instanceof TL_account.TL_businessChatLink) {
                    TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject6;
                    int indexOf = arrayList6.indexOf(tL_businessChatLink);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, tL_businessChatLink2);
                        dv7.f(a61Var.a).k(128, new Object[0]);
                        if (qx1Var != null) {
                            qx1Var.run();
                        }
                        a61Var.f();
                        break;
                    }
                }
                break;
            case 17:
                a81 a81Var = (a81) obj4;
                ((pu) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    a81Var.d.A0(true);
                    break;
                }
                break;
            case 18:
                a81 a81Var2 = (a81) obj4;
                long[] jArr = (long[]) obj2;
                z71 z71Var = (z71) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    a81Var2.d.showDialog(z71Var);
                    break;
                }
                break;
            case 19:
                ((v91) obj4).w0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                break;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                break;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                break;
            case 22:
                ((gg1) obj4).j0((de) obj3, (TLRPC.TL_error) obj2, (TL_account.updateUsername) obj);
                break;
            case 23:
                ((yh1) obj4).H0((Context) obj3, (TLRPC.User) obj2, (TL_payments.connectedBotStarRef) obj);
                break;
            case 24:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj4;
                bm.g(connectedbotstarref.url);
                new m41(((vy0) obj3).E, (iwb) obj2).I(R.raw.copy, kh6.M0(2131754318, null), bm.V2(kh6.a0(null, null, 2131754319, fc.J0(connectedbotstarref.commission_permille), bkc.r((TLRPC.User) obj)))).j();
                break;
            case 25:
                ei1 ei1Var = (ei1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                bi1 bi1Var = (bi1) obj;
                ArrayList arrayList7 = ei1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    ei1Var.N = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList3 = (TL_stories.TL_premium_boostsList) tLObject7;
                    xi7.s1(ei1Var.b).k4(tL_premium_boostsList3.users, false);
                    ei1Var.K = tL_premium_boostsList3.next_offset;
                    arrayList7.addAll(tL_premium_boostsList3.boosts);
                    int size3 = arrayList7.size();
                    int i17 = 0;
                    int i18 = 0;
                    while (i18 < size3) {
                        Object obj7 = arrayList7.get(i18);
                        i18++;
                        int i19 = ((TL_stories.Boost) obj7).multiplier;
                        if (i19 <= 0) {
                            i19 = 1;
                        }
                        i17 += i19;
                    }
                    ei1Var.s = Math.max(0, tL_premium_boostsList3.count - i17);
                    ei1Var.r = !TextUtils.isEmpty(tL_premium_boostsList3.next_offset) && ei1Var.s > 0;
                    ei1Var.P = tL_premium_boostsList3.count;
                    if (bi1Var != null) {
                        bi1Var.run();
                        break;
                    }
                }
                break;
            case 26:
                ei1 ei1Var2 = (ei1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                bi1 bi1Var2 = (bi1) obj;
                ArrayList arrayList8 = ei1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    ei1Var2.M = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList4 = (TL_stories.TL_premium_boostsList) tLObject8;
                    xi7.s1(ei1Var2.b).k4(tL_premium_boostsList4.users, false);
                    ei1Var2.L = tL_premium_boostsList4.next_offset;
                    arrayList8.addAll(tL_premium_boostsList4.boosts);
                    int size4 = arrayList8.size();
                    int i20 = 0;
                    int i21 = 0;
                    while (i21 < size4) {
                        Object obj8 = arrayList8.get(i21);
                        i21++;
                        int i22 = ((TL_stories.Boost) obj8).multiplier;
                        if (i22 <= 0) {
                            i22 = 1;
                        }
                        i20 += i22;
                    }
                    ei1Var2.x = Math.max(0, tL_premium_boostsList4.count - i20);
                    ei1Var2.w = !TextUtils.isEmpty(tL_premium_boostsList4.next_offset) && ei1Var2.x > 0;
                    ei1Var2.O = tL_premium_boostsList4.count;
                    if (bi1Var2 != null) {
                        bi1Var2.run();
                        break;
                    }
                }
                break;
            case 27:
                kw1 kw1Var = (kw1) obj4;
                ?? r11 = (e) obj3;
                pa7 pa7Var2 = (pa7) obj2;
                jq5 jq5Var = (jq5) obj;
                if (r11 instanceof zu7) {
                    kw1Var.getNotificationCenter().n((zu7) r11, 4);
                }
                kw1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", pa7Var2.k.action.channel_id);
                ((ActionBarLayout) jq5Var).b(jq5Var.getFragmentStack().size() - 1, new kw1(bundle));
                r11.finishFragment();
                break;
            case 28:
                kw1 kw1Var2 = (kw1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                qv0 qv0Var = (qv0) obj;
                ((or1) obj3).c(false);
                if (tLObject9 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject9;
                    kw1Var2.getMessagesController().k4(tL_contacts_resolvedPeer.users, false);
                    kw1Var2.getMessagesController().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = gi3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user2 = kw1Var2.getMessagesController().X1(Long.valueOf(n));
                    }
                }
                qv0Var.a(user2);
                break;
            default:
                kw1 kw1Var3 = (kw1) obj4;
                pa7 pa7Var3 = (pa7) obj3;
                de deVar3 = (de) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    tL_webPage = zq6.d(pa7Var3);
                } catch (Throwable th) {
                    mf4.g(th, true);
                    tL_webPage = null;
                    user2 = th;
                }
                bm.f3(new xea(kw1Var3, deVar3, zArr2, user2 == null && tL_webPage != null, pa7Var3, tL_webPage));
                break;
        }
    }
}
