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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ie7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        qh7 qh7Var;
        int i;
        int i2;
        uw0 uw0Var;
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
                qh7 qh7Var2 = (qh7) obj4;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) obj3;
                qm6 qm6Var = (qm6) obj2;
                qm6 qm6Var2 = (qm6) obj;
                if (!updates_difference.new_messages.isEmpty() || !updates_difference.new_encrypted_messages.isEmpty()) {
                    qm6 qm6Var3 = new qm6();
                    for (int i3 = 0; i3 < updates_difference.new_encrypted_messages.size(); i3++) {
                        ArrayList g = qh7Var2.getSecretChatHelper().g(updates_difference.new_encrypted_messages.get(i3));
                        if (g != null && !g.isEmpty()) {
                            updates_difference.new_messages.addAll(g);
                        }
                    }
                    rr5.T(updates_difference.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = qh7Var2.getUserConfig().e();
                    int i4 = 0;
                    while (i4 < updates_difference.new_messages.size()) {
                        TLRPC.Message message = updates_difference.new_messages.get(i4);
                        if (!(message instanceof TLRPC.TL_messageEmpty)) {
                            k97.B0(message);
                            if (ai3.B(message.dialog_id)) {
                                z = z2;
                            } else {
                                TLRPC.MessageAction messageAction = message.action;
                                if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) qm6Var.f(messageAction.user_id)) != null && user.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                TLRPC.MessageAction messageAction2 = message.action;
                                if ((messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) || (messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    z = z2;
                                    message.unread = z;
                                    message.media_unread = z;
                                } else {
                                    ConcurrentHashMap concurrentHashMap = message.out ? qh7Var2.S : qh7Var2.R;
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(qh7Var2.getMessagesStorage().U(message.dialog_id, message.out));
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
                            boolean contains = qh7Var2.n0.contains(Long.valueOf(j));
                            k97 k97Var = new k97(qh7Var2.currentAccount, message, qm6Var, qm6Var2, contains, contains);
                            TLRPC.Message message2 = k97Var.k;
                            if ((!message2.out || message2.from_scheduled) && k97Var.F4()) {
                                arrayList.add(k97Var);
                            }
                            ArrayList arrayList2 = (ArrayList) qm6Var3.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                qm6Var3.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(k97Var);
                        }
                        i4++;
                        z2 = false;
                    }
                    qh7Var2.getMessagesStorage().a.b(new c37(qh7Var2, arrayList, updates_difference, qm6Var3));
                    qh7Var2.getSecretChatHelper().m();
                }
                if (updates_difference.other_updates.isEmpty()) {
                    qh7Var = qh7Var2;
                } else {
                    qh7Var = qh7Var2;
                    qh7Var.Y3(updates_difference.other_updates, updates_difference.users, updates_difference.chats, true, 0);
                }
                if (updates_difference instanceof TLRPC.TL_updates_difference) {
                    qh7Var.a2 = false;
                    qh7Var.getMessagesStorage().N1(updates_difference.state.seq);
                    qh7Var.getMessagesStorage().K1(updates_difference.state.date);
                    qh7Var.getMessagesStorage().L1(updates_difference.state.pts);
                    qh7Var.getMessagesStorage().M1(updates_difference.state.qts);
                    if4.b("received difference: isUpdating = false");
                    qh7Var.getConnectionsManager().setIsUpdating(false);
                    for (int i5 = 0; i5 < 3; i5++) {
                        qh7Var.a4(i5, 1);
                    }
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                    qh7Var.getMessagesStorage().K1(updates_difference.intermediate_state.date);
                    qh7Var.getMessagesStorage().L1(updates_difference.intermediate_state.pts);
                    qh7Var.getMessagesStorage().M1(updates_difference.intermediate_state.qts);
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceEmpty) {
                    qh7Var.a2 = false;
                    qh7Var.getMessagesStorage().N1(updates_difference.seq);
                    qh7Var.getMessagesStorage().K1(updates_difference.date);
                    qh7Var.getConnectionsManager().setIsUpdating(false);
                    if4.b("received differenceEmpty: isUpdating = false");
                    for (int i6 = 0; i6 < 3; i6++) {
                        qh7Var.a4(i6, 1);
                    }
                }
                gk7 messagesStorage = qh7Var.getMessagesStorage();
                gk7 messagesStorage2 = qh7Var.getMessagesStorage();
                messagesStorage2.I();
                int i7 = messagesStorage2.w;
                gk7 messagesStorage3 = qh7Var.getMessagesStorage();
                messagesStorage3.I();
                int i8 = messagesStorage3.r;
                gk7 messagesStorage4 = qh7Var.getMessagesStorage();
                messagesStorage4.I();
                int i9 = messagesStorage4.n;
                gk7 messagesStorage5 = qh7Var.getMessagesStorage();
                messagesStorage5.I();
                messagesStorage.C1(i7, i8, i9, messagesStorage5.s);
                if (j21.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    gk7 messagesStorage6 = qh7Var.getMessagesStorage();
                    messagesStorage6.I();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    gk7 messagesStorage7 = qh7Var.getMessagesStorage();
                    messagesStorage7.I();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    gk7 messagesStorage8 = qh7Var.getMessagesStorage();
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
                    if4.b(sb.toString());
                    break;
                }
                break;
            case 1:
                qh7 qh7Var3 = (qh7) obj4;
                xj.c0(qh7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_channels_createChannel) obj, new Object[0]);
                qh7Var3.getNotificationCenter().k(32, new Object[0]);
                break;
            case 2:
                qh7 qh7Var4 = (qh7) obj4;
                xj.c0(qh7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_createChat) obj, new Object[0]);
                qh7Var4.getNotificationCenter().k(32, new Object[0]);
                break;
            case 3:
                xj.c0(((qh7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_editChatAdmin) obj, Boolean.FALSE);
                break;
            case 4:
                sda sdaVar = (sda) obj;
                if (zq0.b(((vea) obj4).currentAccount).a((TLRPC.TL_messages_forwardMessages) obj3, (ArrayList) obj2, sdaVar)) {
                    sdaVar.run();
                    break;
                }
                break;
            case 5:
                String str = "https://t.me/addstyle/" + ((TL_aicompose.TL_aiComposeTone) obj3).slug;
                new w((b1) obj4, (Context) obj2, str, str, (nvb) obj).show();
                break;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                ?? r9 = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) fg6.M0(2131748250, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i10 = 0;
                while (true) {
                    if (i10 < iArr.length) {
                        if (iArr2[0] == iArr[i10]) {
                            spannableStringBuilder.append((CharSequence) strArr[i10]);
                            spannableStringBuilder.setSpan(new vfc(ul.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i10++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (uic.h(uic.t0).p()) {
                    ro2 ro2Var = new ro2(R.drawable.arrows_select, 0);
                    ro2Var.H = 0.7f;
                    float M = ul.M(-1.33f);
                    float M2 = ul.M(0.0f);
                    ro2Var.r = M;
                    ro2Var.s = M2;
                    ro2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    ro2 ro2Var2 = new ro2(R.drawable.mini_switch_lock, 0);
                    ro2Var2.H = 0.7f;
                    float M3 = ul.M(-1.33f);
                    float M4 = ul.M(0.0f);
                    ro2Var2.r = M3;
                    ro2Var2.s = M4;
                    ro2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(ro2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                r9.setText(spannableStringBuilder);
                break;
            case 7:
                wj wjVar = (wj) obj4;
                ua uaVar = (ua) obj3;
                wd[] wdVarArr = (wd[]) obj2;
                View view = (View) obj;
                String trim = wjVar.getText().toString().trim();
                Uri parse = Uri.parse(trim);
                if (parse == null || parse.getHost() == null) {
                    parse = Uri.parse("https://" + trim);
                }
                if (parse != null && parse.getHost() != null) {
                    String lowerCase = parse.getHost().toLowerCase();
                    if (lowerCase.startsWith("www.")) {
                        lowerCase = lowerCase.substring(4);
                    }
                    uaVar.a(lowerCase);
                    wd wdVar = wdVarArr[0];
                    if (wdVar != null) {
                        wdVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        break;
                    }
                } else {
                    ul.B3(wjVar);
                    break;
                }
                break;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                c61[] c61VarArr = (c61[]) obj3;
                k49 k49Var = (k49) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    rw6 rw6Var = new rw6((Object) zArr, (Object) c61VarArr, (Object) k49Var, (byte) 8);
                    SharedPreferences e1 = qh7.e1();
                    if (e1.getBoolean("proxycheckstatusip", false)) {
                        rw6Var.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = fg6.M0(2131746283, null);
                        wd wdVar2 = alertDialog$Builder.a;
                        wdVar2.S = M0;
                        wdVar2.U = fg6.M0(2131746282, null);
                        alertDialog$Builder.j(fg6.M0(2131746420, null), new o(e1, rw6Var, (byte) 11));
                        er8.y(null, 2131752563, alertDialog$Builder, null);
                        break;
                    }
                }
                break;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                mkc mkcVar = (mkc) obj3;
                TLObject tLObject = (TLObject) obj2;
                mkc mkcVar2 = (mkc) obj;
                if (tL_error != null) {
                    mkcVar.a(tL_error);
                    break;
                } else if (tLObject instanceof TLRPC.payments_GiveawayInfo) {
                    mkcVar2.a((TLRPC.payments_GiveawayInfo) tLObject);
                    break;
                }
                break;
            case 10:
                op0 op0Var = (op0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                ep0 ep0Var = (ep0) obj;
                ArrayList arrayList3 = op0Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    op0Var.m0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList = (TL_stories.TL_premium_boostsList) tLObject2;
                    qh7.s1(op0Var.T).k4(tL_premium_boostsList.users, false);
                    op0Var.l0 = tL_premium_boostsList.next_offset;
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
                    op0Var.c0 = Math.max(0, tL_premium_boostsList.count - i11);
                    op0Var.b0 = !TextUtils.isEmpty(tL_premium_boostsList.next_offset) && op0Var.c0 > 0;
                    op0Var.o0 = tL_premium_boostsList.count;
                    if (ep0Var != null) {
                        ep0Var.run();
                        break;
                    }
                }
                break;
            case 11:
                op0 op0Var2 = (op0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                ep0 ep0Var2 = (ep0) obj;
                ArrayList arrayList4 = op0Var2.X;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    op0Var2.n0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList2 = (TL_stories.TL_premium_boostsList) tLObject3;
                    qh7.s1(op0Var2.T).k4(tL_premium_boostsList2.users, false);
                    op0Var2.k0 = tL_premium_boostsList2.next_offset;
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
                    op0Var2.a0 = Math.max(0, tL_premium_boostsList2.count - i14);
                    op0Var2.Z = !TextUtils.isEmpty(tL_premium_boostsList2.next_offset) && op0Var2.a0 > 0;
                    op0Var2.p0 = tL_premium_boostsList2.count;
                    if (ep0Var2 != null) {
                        ep0Var2.run();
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
                h41 b0 = S != null ? h41.b0(S) : h41.Y();
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    b0.V(arrayList5, arrayList5.size() == 1 ? ul.U2(fg6.a0(null, null, 2131753045, ijc.r((TLRPC.User) arrayList5.get(0)), str2)) : ul.U2(fg6.G(arrayList5.size(), "BotInviteDoneMany", str2)), null, null).j();
                    break;
                } else {
                    if (tL_error2 != null) {
                        if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                            b0.t(arrayList5.size() == 1 ? ul.U2(fg6.a0(null, null, 2131753041, ijc.r((TLRPC.User) arrayList5.get(0)), str2)) : ul.U2(fg6.a0(null, null, 2131753040, str2)), null).j();
                            break;
                        } else {
                            String str3 = tL_error2.text;
                            if (str3 != null && !str3.startsWith("BOT_INVITE_")) {
                                b0.Z(tL_error2).j();
                                break;
                            }
                        }
                    }
                    b0.t(ul.U2(fg6.a0(null, null, 2131753039, str2)), null).j();
                    break;
                }
            case 13:
                du0 du0Var = (du0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                ys0 ys0Var = du0Var.n;
                eu0 eu0Var = du0Var.r;
                if (!eu0Var.P) {
                    du0Var.e = false;
                    if (tLObject5 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                        i = ((e) eu0Var).currentAccount;
                        qh7.s1(i).k4(starsStatus.users, false);
                        i2 = ((e) eu0Var).currentAccount;
                        qh7.s1(i2).d4(starsStatus.chats, false);
                        boolean z3 = ((starsStatus.flags & 1) == 0 || starsStatus.next_offset == null) ? false : true;
                        if (z3 && TextUtils.equals(str4, starsStatus.next_offset)) {
                            du0Var.h = true;
                        } else {
                            du0Var.b.addAll(starsStatus.history);
                            du0Var.d = starsStatus.next_offset;
                            du0Var.f = !z3;
                        }
                    } else {
                        du0Var.h = true;
                        if (tL_error3 != null) {
                            h41.e0(tL_error3);
                        }
                    }
                    du0Var.c.h3.O(false);
                    du0Var.removeCallbacks(ys0Var);
                    du0Var.post(ys0Var);
                    break;
                }
                break;
            case 14:
                qy0 qy0Var = (qy0) obj2;
                uu0 uu0Var = (uu0) obj;
                ((g61) obj4).setLoading(false);
                if (((TLObject) obj3) instanceof TLRPC.TL_boolTrue) {
                    qy0Var.dismiss();
                    uu0Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 15:
                qw0 qw0Var = (qw0) obj4;
                sw0 sw0Var = (sw0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (!qw0Var.c || ((uw0Var = qw0Var.R) != null && uw0Var.m(sw0Var))) {
                    qw0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                    break;
                } else {
                    if4.b("notifyEvent " + str5 + " dropped after document change");
                    break;
                }
                break;
            case 16:
                v51 v51Var = (v51) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                mx1 mx1Var = (mx1) obj;
                ArrayList arrayList6 = v51Var.b;
                if (tLObject6 instanceof TL_account.TL_businessChatLink) {
                    TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject6;
                    int indexOf = arrayList6.indexOf(tL_businessChatLink);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, tL_businessChatLink2);
                        yt7.f(v51Var.a).k(128, new Object[0]);
                        if (mx1Var != null) {
                            mx1Var.run();
                        }
                        v51Var.f();
                        break;
                    }
                }
                break;
            case 17:
                v71 v71Var = (v71) obj4;
                ((ku) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    v71Var.d.A0(true);
                    break;
                }
                break;
            case 18:
                v71 v71Var2 = (v71) obj4;
                long[] jArr = (long[]) obj2;
                u71 u71Var = (u71) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    v71Var2.d.showDialog(u71Var);
                    break;
                }
                break;
            case 19:
                ((p91) obj4).w0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                break;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                break;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                break;
            case 22:
                ((cg1) obj4).j0((wd) obj3, (TLRPC.TL_error) obj2, (TL_account.updateUsername) obj);
                break;
            case 23:
                ((uh1) obj4).H0((Context) obj3, (TLRPC.User) obj2, (TL_payments.connectedBotStarRef) obj);
                break;
            case 24:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj4;
                ul.g(connectedbotstarref.url);
                new h41(((qy0) obj3).E, (nvb) obj2).I(R.raw.copy, fg6.M0(2131754318, null), ul.U2(fg6.a0(null, null, 2131754319, ec.J0(connectedbotstarref.commission_permille), ijc.r((TLRPC.User) obj)))).j();
                break;
            case 25:
                ai1 ai1Var = (ai1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                xh1 xh1Var = (xh1) obj;
                ArrayList arrayList7 = ai1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    ai1Var.N = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList3 = (TL_stories.TL_premium_boostsList) tLObject7;
                    qh7.s1(ai1Var.b).k4(tL_premium_boostsList3.users, false);
                    ai1Var.K = tL_premium_boostsList3.next_offset;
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
                    ai1Var.s = Math.max(0, tL_premium_boostsList3.count - i17);
                    ai1Var.r = !TextUtils.isEmpty(tL_premium_boostsList3.next_offset) && ai1Var.s > 0;
                    ai1Var.P = tL_premium_boostsList3.count;
                    if (xh1Var != null) {
                        xh1Var.run();
                        break;
                    }
                }
                break;
            case 26:
                ai1 ai1Var2 = (ai1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                xh1 xh1Var2 = (xh1) obj;
                ArrayList arrayList8 = ai1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    ai1Var2.M = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList4 = (TL_stories.TL_premium_boostsList) tLObject8;
                    qh7.s1(ai1Var2.b).k4(tL_premium_boostsList4.users, false);
                    ai1Var2.L = tL_premium_boostsList4.next_offset;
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
                    ai1Var2.x = Math.max(0, tL_premium_boostsList4.count - i20);
                    ai1Var2.w = !TextUtils.isEmpty(tL_premium_boostsList4.next_offset) && ai1Var2.x > 0;
                    ai1Var2.O = tL_premium_boostsList4.count;
                    if (xh1Var2 != null) {
                        xh1Var2.run();
                        break;
                    }
                }
                break;
            case 27:
                gw1 gw1Var = (gw1) obj4;
                ?? r11 = (e) obj3;
                k97 k97Var2 = (k97) obj2;
                fp5 fp5Var = (fp5) obj;
                if (r11 instanceof ut7) {
                    gw1Var.getNotificationCenter().n((ut7) r11, 4);
                }
                gw1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", k97Var2.k.action.channel_id);
                ((ActionBarLayout) fp5Var).b(fp5Var.getFragmentStack().size() - 1, new gw1(bundle));
                r11.finishFragment();
                break;
            case 28:
                gw1 gw1Var2 = (gw1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                lv0 lv0Var = (lv0) obj;
                ((jr1) obj3).c(false);
                if (tLObject9 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject9;
                    gw1Var2.getMessagesController().k4(tL_contacts_resolvedPeer.users, false);
                    gw1Var2.getMessagesController().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = ai3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user2 = gw1Var2.getMessagesController().X1(Long.valueOf(n));
                    }
                }
                lv0Var.a(user2);
                break;
            default:
                gw1 gw1Var3 = (gw1) obj4;
                k97 k97Var3 = (k97) obj3;
                wd wdVar3 = (wd) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    tL_webPage = sp6.d(k97Var3);
                } catch (Throwable th) {
                    if4.g(th, true);
                    tL_webPage = null;
                    user2 = th;
                }
                ul.e3(new cea(gw1Var3, wdVar3, zArr2, user2 == null && tL_webPage != null, k97Var3, tL_webPage));
                break;
        }
    }
}
