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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bf7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        li7 li7Var;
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
                li7 li7Var2 = (li7) obj4;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) obj3;
                vn6 vn6Var = (vn6) obj2;
                vn6 vn6Var2 = (vn6) obj;
                if (!updates_difference.new_messages.isEmpty() || !updates_difference.new_encrypted_messages.isEmpty()) {
                    vn6 vn6Var3 = new vn6();
                    for (int i3 = 0; i3 < updates_difference.new_encrypted_messages.size(); i3++) {
                        ArrayList g = li7Var2.getSecretChatHelper().g(updates_difference.new_encrypted_messages.get(i3));
                        if (g != null && !g.isEmpty()) {
                            updates_difference.new_messages.addAll(g);
                        }
                    }
                    us5.T(updates_difference.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = li7Var2.getUserConfig().e();
                    int i4 = 0;
                    while (i4 < updates_difference.new_messages.size()) {
                        TLRPC.Message message = updates_difference.new_messages.get(i4);
                        if (!(message instanceof TLRPC.TL_messageEmpty)) {
                            ca7.B0(message);
                            if (fi3.B(message.dialog_id)) {
                                z = z2;
                            } else {
                                TLRPC.MessageAction messageAction = message.action;
                                if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) vn6Var.f(messageAction.user_id)) != null && user.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                TLRPC.MessageAction messageAction2 = message.action;
                                if ((messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) || (messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    z = z2;
                                    message.unread = z;
                                    message.media_unread = z;
                                } else {
                                    ConcurrentHashMap concurrentHashMap = message.out ? li7Var2.S : li7Var2.R;
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(li7Var2.getMessagesStorage().U(message.dialog_id, message.out));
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
                            boolean contains = li7Var2.n0.contains(Long.valueOf(j));
                            ca7 ca7Var = new ca7(li7Var2.currentAccount, message, vn6Var, vn6Var2, contains, contains);
                            TLRPC.Message message2 = ca7Var.k;
                            if ((!message2.out || message2.from_scheduled) && ca7Var.F4()) {
                                arrayList.add(ca7Var);
                            }
                            ArrayList arrayList2 = (ArrayList) vn6Var3.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                vn6Var3.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(ca7Var);
                        }
                        i4++;
                        z2 = false;
                    }
                    li7Var2.getMessagesStorage().a.b(new u37(li7Var2, arrayList, updates_difference, vn6Var3));
                    li7Var2.getSecretChatHelper().m();
                }
                if (updates_difference.other_updates.isEmpty()) {
                    li7Var = li7Var2;
                } else {
                    li7Var = li7Var2;
                    li7Var.Y3(updates_difference.other_updates, updates_difference.users, updates_difference.chats, true, 0);
                }
                if (updates_difference instanceof TLRPC.TL_updates_difference) {
                    li7Var.a2 = false;
                    li7Var.getMessagesStorage().N1(updates_difference.state.seq);
                    li7Var.getMessagesStorage().K1(updates_difference.state.date);
                    li7Var.getMessagesStorage().L1(updates_difference.state.pts);
                    li7Var.getMessagesStorage().M1(updates_difference.state.qts);
                    lf4.b("received difference: isUpdating = false");
                    li7Var.getConnectionsManager().setIsUpdating(false);
                    for (int i5 = 0; i5 < 3; i5++) {
                        li7Var.a4(i5, 1);
                    }
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                    li7Var.getMessagesStorage().K1(updates_difference.intermediate_state.date);
                    li7Var.getMessagesStorage().L1(updates_difference.intermediate_state.pts);
                    li7Var.getMessagesStorage().M1(updates_difference.intermediate_state.qts);
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceEmpty) {
                    li7Var.a2 = false;
                    li7Var.getMessagesStorage().N1(updates_difference.seq);
                    li7Var.getMessagesStorage().K1(updates_difference.date);
                    li7Var.getConnectionsManager().setIsUpdating(false);
                    lf4.b("received differenceEmpty: isUpdating = false");
                    for (int i6 = 0; i6 < 3; i6++) {
                        li7Var.a4(i6, 1);
                    }
                }
                zk7 messagesStorage = li7Var.getMessagesStorage();
                zk7 messagesStorage2 = li7Var.getMessagesStorage();
                messagesStorage2.I();
                int i7 = messagesStorage2.w;
                zk7 messagesStorage3 = li7Var.getMessagesStorage();
                messagesStorage3.I();
                int i8 = messagesStorage3.r;
                zk7 messagesStorage4 = li7Var.getMessagesStorage();
                messagesStorage4.I();
                int i9 = messagesStorage4.n;
                zk7 messagesStorage5 = li7Var.getMessagesStorage();
                messagesStorage5.I();
                messagesStorage.C1(i7, i8, i9, messagesStorage5.s);
                if (o21.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    zk7 messagesStorage6 = li7Var.getMessagesStorage();
                    messagesStorage6.I();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    zk7 messagesStorage7 = li7Var.getMessagesStorage();
                    messagesStorage7.I();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    zk7 messagesStorage8 = li7Var.getMessagesStorage();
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
                    lf4.b(sb.toString());
                    break;
                }
                break;
            case 1:
                li7 li7Var3 = (li7) obj4;
                ck.c0(li7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_channels_createChannel) obj, new Object[0]);
                li7Var3.getNotificationCenter().k(32, new Object[0]);
                break;
            case 2:
                li7 li7Var4 = (li7) obj4;
                ck.c0(li7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_createChat) obj, new Object[0]);
                li7Var4.getNotificationCenter().k(32, new Object[0]);
                break;
            case 3:
                ck.c0(((li7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_editChatAdmin) obj, Boolean.FALSE);
                break;
            case 4:
                fea feaVar = (fea) obj;
                if (fr0.b(((ifa) obj4).currentAccount).a((TLRPC.TL_messages_forwardMessages) obj3, (ArrayList) obj2, feaVar)) {
                    feaVar.run();
                    break;
                }
                break;
            case 5:
                String str = "https://t.me/addstyle/" + ((TL_aicompose.TL_aiComposeTone) obj3).slug;
                new w((b1) obj4, (Context) obj2, str, str, (ewb) obj).show();
                break;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                ?? r9 = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) jh6.M0(2131748233, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i10 = 0;
                while (true) {
                    if (i10 < iArr.length) {
                        if (iArr2[0] == iArr[i10]) {
                            spannableStringBuilder.append((CharSequence) strArr[i10]);
                            spannableStringBuilder.setSpan(new dgc(am.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i10++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (djc.h(djc.t0).p()) {
                    wo2 wo2Var = new wo2(R.drawable.arrows_select, 0);
                    wo2Var.H = 0.7f;
                    float M = am.M(-1.33f);
                    float M2 = am.M(0.0f);
                    wo2Var.r = M;
                    wo2Var.s = M2;
                    wo2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    wo2 wo2Var2 = new wo2(R.drawable.mini_switch_lock, 0);
                    wo2Var2.H = 0.7f;
                    float M3 = am.M(-1.33f);
                    float M4 = am.M(0.0f);
                    wo2Var2.r = M3;
                    wo2Var2.s = M4;
                    wo2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(wo2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                r9.setText(spannableStringBuilder);
                break;
            case 7:
                bk bkVar = (bk) obj4;
                ua uaVar = (ua) obj3;
                ce[] ceVarArr = (ce[]) obj2;
                View view = (View) obj;
                String trim = bkVar.getText().toString().trim();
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
                    ce ceVar = ceVarArr[0];
                    if (ceVar != null) {
                        ceVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        break;
                    }
                } else {
                    am.C3(bkVar);
                    break;
                }
                break;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                h61[] h61VarArr = (h61[]) obj3;
                k59 k59Var = (k59) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    kx6 kx6Var = new kx6((Object) zArr, (Object) h61VarArr, (Object) k59Var, (byte) 8);
                    SharedPreferences e1 = li7.e1();
                    if (e1.getBoolean("proxycheckstatusip", false)) {
                        kx6Var.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = jh6.M0(2131746266, null);
                        ce ceVar2 = alertDialog$Builder.a;
                        ceVar2.S = M0;
                        ceVar2.U = jh6.M0(2131746265, null);
                        alertDialog$Builder.j(jh6.M0(2131746403, null), new o(e1, kx6Var, (byte) 11));
                        zr8.y(null, 2131752564, alertDialog$Builder, null);
                        break;
                    }
                }
                break;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                xkc xkcVar = (xkc) obj3;
                TLObject tLObject = (TLObject) obj2;
                xkc xkcVar2 = (xkc) obj;
                if (tL_error != null) {
                    xkcVar.a(tL_error);
                    break;
                } else if (tLObject instanceof TLRPC.payments_GiveawayInfo) {
                    xkcVar2.a((TLRPC.payments_GiveawayInfo) tLObject);
                    break;
                }
                break;
            case 10:
                up0 up0Var = (up0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                kp0 kp0Var = (kp0) obj;
                ArrayList arrayList3 = up0Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    up0Var.m0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList = (TL_stories.TL_premium_boostsList) tLObject2;
                    li7.s1(up0Var.T).k4(tL_premium_boostsList.users, false);
                    up0Var.l0 = tL_premium_boostsList.next_offset;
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
                    up0Var.c0 = Math.max(0, tL_premium_boostsList.count - i11);
                    up0Var.b0 = !TextUtils.isEmpty(tL_premium_boostsList.next_offset) && up0Var.c0 > 0;
                    up0Var.o0 = tL_premium_boostsList.count;
                    if (kp0Var != null) {
                        kp0Var.run();
                        break;
                    }
                }
                break;
            case 11:
                up0 up0Var2 = (up0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                kp0 kp0Var2 = (kp0) obj;
                ArrayList arrayList4 = up0Var2.X;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    up0Var2.n0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList2 = (TL_stories.TL_premium_boostsList) tLObject3;
                    li7.s1(up0Var2.T).k4(tL_premium_boostsList2.users, false);
                    up0Var2.k0 = tL_premium_boostsList2.next_offset;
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
                    up0Var2.a0 = Math.max(0, tL_premium_boostsList2.count - i14);
                    up0Var2.Z = !TextUtils.isEmpty(tL_premium_boostsList2.next_offset) && up0Var2.a0 > 0;
                    up0Var2.p0 = tL_premium_boostsList2.count;
                    if (kp0Var2 != null) {
                        kp0Var2.run();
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
                    b0.V(arrayList5, arrayList5.size() == 1 ? am.V2(jh6.a0(null, null, 2131753046, rjc.r((TLRPC.User) arrayList5.get(0)), str2)) : am.V2(jh6.G(arrayList5.size(), "BotInviteDoneMany", str2)), null, null).j();
                    break;
                } else {
                    if (tL_error2 != null) {
                        if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                            b0.t(arrayList5.size() == 1 ? am.V2(jh6.a0(null, null, 2131753042, rjc.r((TLRPC.User) arrayList5.get(0)), str2)) : am.V2(jh6.a0(null, null, 2131753041, str2)), null).j();
                            break;
                        } else {
                            String str3 = tL_error2.text;
                            if (str3 != null && !str3.startsWith("BOT_INVITE_")) {
                                b0.Z(tL_error2).j();
                                break;
                            }
                        }
                    }
                    b0.t(am.V2(jh6.a0(null, null, 2131753040, str2)), null).j();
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
                        li7.s1(i).k4(starsStatus.users, false);
                        i2 = ((e) ju0Var).currentAccount;
                        li7.s1(i2).d4(starsStatus.chats, false);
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
                uw0 uw0Var = (uw0) obj4;
                ww0 ww0Var = (ww0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (!uw0Var.c || ((zw0Var = uw0Var.R) != null && zw0Var.m(ww0Var))) {
                    uw0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                    break;
                } else {
                    lf4.b("notifyEvent " + str5 + " dropped after document change");
                    break;
                }
                break;
            case 16:
                a61 a61Var = (a61) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                mx1 mx1Var = (mx1) obj;
                ArrayList arrayList6 = a61Var.b;
                if (tLObject6 instanceof TL_account.TL_businessChatLink) {
                    TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject6;
                    int indexOf = arrayList6.indexOf(tL_businessChatLink);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, tL_businessChatLink2);
                        ru7.f(a61Var.a).k(128, new Object[0]);
                        if (mx1Var != null) {
                            mx1Var.run();
                        }
                        a61Var.f();
                        break;
                    }
                }
                break;
            case 17:
                a81 a81Var = (a81) obj4;
                ((f6a) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    a81Var.d.B0(true);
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
                ((v91) obj4).x0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                break;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                break;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                break;
            case 22:
                ((eg1) obj4).k0((ce) obj3, (TLRPC.TL_error) obj2, (TL_account.updateUsername) obj);
                break;
            case 23:
                ((wh1) obj4).I0((Context) obj3, (TLRPC.User) obj2, (TL_payments.connectedBotStarRef) obj);
                break;
            case 24:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj4;
                am.g(connectedbotstarref.url);
                new m41(((vy0) obj3).E, (ewb) obj2).I(R.raw.copy, jh6.M0(2131754318, null), am.V2(jh6.a0(null, null, 2131754319, ec.K0(connectedbotstarref.commission_permille), rjc.r((TLRPC.User) obj)))).j();
                break;
            case 25:
                ci1 ci1Var = (ci1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                zh1 zh1Var = (zh1) obj;
                ArrayList arrayList7 = ci1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    ci1Var.N = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList3 = (TL_stories.TL_premium_boostsList) tLObject7;
                    li7.s1(ci1Var.b).k4(tL_premium_boostsList3.users, false);
                    ci1Var.K = tL_premium_boostsList3.next_offset;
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
                    ci1Var.s = Math.max(0, tL_premium_boostsList3.count - i17);
                    ci1Var.r = !TextUtils.isEmpty(tL_premium_boostsList3.next_offset) && ci1Var.s > 0;
                    ci1Var.P = tL_premium_boostsList3.count;
                    if (zh1Var != null) {
                        zh1Var.run();
                        break;
                    }
                }
                break;
            case 26:
                ci1 ci1Var2 = (ci1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                zh1 zh1Var2 = (zh1) obj;
                ArrayList arrayList8 = ci1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    ci1Var2.M = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList4 = (TL_stories.TL_premium_boostsList) tLObject8;
                    li7.s1(ci1Var2.b).k4(tL_premium_boostsList4.users, false);
                    ci1Var2.L = tL_premium_boostsList4.next_offset;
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
                    ci1Var2.x = Math.max(0, tL_premium_boostsList4.count - i20);
                    ci1Var2.w = !TextUtils.isEmpty(tL_premium_boostsList4.next_offset) && ci1Var2.x > 0;
                    ci1Var2.O = tL_premium_boostsList4.count;
                    if (zh1Var2 != null) {
                        zh1Var2.run();
                        break;
                    }
                }
                break;
            case 27:
                hw1 hw1Var = (hw1) obj4;
                ?? r11 = (e) obj3;
                ca7 ca7Var2 = (ca7) obj2;
                iq5 iq5Var = (iq5) obj;
                if (r11 instanceof nu7) {
                    hw1Var.getNotificationCenter().n((nu7) r11, 4);
                }
                hw1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ca7Var2.k.action.channel_id);
                ((ActionBarLayout) iq5Var).b(iq5Var.getFragmentStack().size() - 1, new hw1(bundle));
                r11.finishFragment();
                break;
            case 28:
                hw1 hw1Var2 = (hw1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                qv0 qv0Var = (qv0) obj;
                ((mr1) obj3).c(false);
                if (tLObject9 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject9;
                    hw1Var2.getMessagesController().k4(tL_contacts_resolvedPeer.users, false);
                    hw1Var2.getMessagesController().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = fi3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user2 = hw1Var2.getMessagesController().X1(Long.valueOf(n));
                    }
                }
                qv0Var.a(user2);
                break;
            default:
                hw1 hw1Var3 = (hw1) obj4;
                ca7 ca7Var3 = (ca7) obj3;
                ce ceVar3 = (ce) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    tL_webPage = yq6.d(ca7Var3);
                } catch (Throwable th) {
                    lf4.g(th, true);
                    tL_webPage = null;
                    user2 = th;
                }
                am.f3(new pea(hw1Var3, ceVar3, zArr2, user2 == null && tL_webPage != null, ca7Var3, tL_webPage));
                break;
        }
    }
}
