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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ol7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        TLRPC.User user;
        wp7 wp7Var;
        int i;
        int i2;
        hy0 hy0Var;
        byte b = this.a;
        TLRPC.User user2 = null;
        boolean z2 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                wp7 wp7Var2 = (wp7) obj4;
                woc wocVar = (woc) obj3;
                dv6 dv6Var = (dv6) obj2;
                dv6 dv6Var2 = (dv6) obj;
                if (!wocVar.new_messages.isEmpty() || !wocVar.new_encrypted_messages.isEmpty()) {
                    dv6 dv6Var3 = new dv6();
                    for (int i3 = 0; i3 < wocVar.new_encrypted_messages.size(); i3++) {
                        ArrayList g = wp7Var2.getSecretChatHelper().g(wocVar.new_encrypted_messages.get(i3));
                        if (g != null && !g.isEmpty()) {
                            wocVar.new_messages.addAll(g);
                        }
                    }
                    lz5.T(wocVar.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = wp7Var2.getUserConfig().e();
                    int i4 = 0;
                    while (i4 < wocVar.new_messages.size()) {
                        TLRPC.Message message = wocVar.new_messages.get(i4);
                        if (!(message instanceof TLRPC.TL_messageEmpty)) {
                            hh7.E0(message);
                            if (cm3.B(message.dialog_id)) {
                                z = z2;
                            } else {
                                TLRPC.MessageAction messageAction = message.action;
                                if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) dv6Var.f(messageAction.user_id)) != null && user.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                TLRPC.MessageAction messageAction2 = message.action;
                                if ((messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) || (messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    z = z2;
                                    message.unread = z;
                                    message.media_unread = z;
                                } else {
                                    ConcurrentHashMap concurrentHashMap = message.out ? wp7Var2.V : wp7Var2.U;
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(wp7Var2.getMessagesStorage().V(message.dialog_id, message.out));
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
                            boolean contains = wp7Var2.q0.contains(Long.valueOf(j));
                            hh7 hh7Var = new hh7(wp7Var2.currentAccount, message, dv6Var, dv6Var2, contains, contains);
                            TLRPC.Message message2 = hh7Var.k;
                            if ((!message2.out || message2.from_scheduled) && hh7Var.R4()) {
                                arrayList.add(hh7Var);
                            }
                            ArrayList arrayList2 = (ArrayList) dv6Var3.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                dv6Var3.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(hh7Var);
                        }
                        i4++;
                        z2 = false;
                    }
                    wp7Var2.getMessagesStorage().a.b(new cb7(wp7Var2, arrayList, wocVar, dv6Var3));
                    wp7Var2.getSecretChatHelper().m();
                }
                if (wocVar.other_updates.isEmpty()) {
                    wp7Var = wp7Var2;
                } else {
                    wp7Var = wp7Var2;
                    wp7Var.e4(wocVar.other_updates, wocVar.users, wocVar.chats, true, 0);
                }
                if (wocVar instanceof xoc) {
                    wp7Var.d2 = false;
                    wp7Var.getMessagesStorage().Q1(wocVar.state.seq);
                    wp7Var.getMessagesStorage().N1(wocVar.state.date);
                    wp7Var.getMessagesStorage().O1(wocVar.state.pts);
                    wp7Var.getMessagesStorage().P1(wocVar.state.qts);
                    lk4.b("received difference: isUpdating = false");
                    wp7Var.getConnectionsManager().setIsUpdating(false);
                    for (int i5 = 0; i5 < 3; i5++) {
                        wp7Var.g4(i5, 1);
                    }
                } else if (wocVar instanceof zoc) {
                    wp7Var.getMessagesStorage().N1(wocVar.intermediate_state.date);
                    wp7Var.getMessagesStorage().O1(wocVar.intermediate_state.pts);
                    wp7Var.getMessagesStorage().P1(wocVar.intermediate_state.qts);
                } else if (wocVar instanceof yoc) {
                    wp7Var.d2 = false;
                    wp7Var.getMessagesStorage().Q1(wocVar.seq);
                    wp7Var.getMessagesStorage().N1(wocVar.date);
                    wp7Var.getConnectionsManager().setIsUpdating(false);
                    lk4.b("received differenceEmpty: isUpdating = false");
                    for (int i6 = 0; i6 < 3; i6++) {
                        wp7Var.g4(i6, 1);
                    }
                }
                ms7 messagesStorage = wp7Var.getMessagesStorage();
                ms7 messagesStorage2 = wp7Var.getMessagesStorage();
                messagesStorage2.J();
                int i7 = messagesStorage2.w;
                ms7 messagesStorage3 = wp7Var.getMessagesStorage();
                messagesStorage3.J();
                int i8 = messagesStorage3.r;
                ms7 messagesStorage4 = wp7Var.getMessagesStorage();
                messagesStorage4.J();
                int i9 = messagesStorage4.n;
                ms7 messagesStorage5 = wp7Var.getMessagesStorage();
                messagesStorage5.J();
                messagesStorage.F1(i7, i8, i9, messagesStorage5.s);
                if (z31.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    ms7 messagesStorage6 = wp7Var.getMessagesStorage();
                    messagesStorage6.J();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    ms7 messagesStorage7 = wp7Var.getMessagesStorage();
                    messagesStorage7.J();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    ms7 messagesStorage8 = wp7Var.getMessagesStorage();
                    messagesStorage8.J();
                    sb.append(messagesStorage8.w);
                    sb.append(" messages = ");
                    sb.append(wocVar.new_messages.size());
                    sb.append(" users = ");
                    sb.append(wocVar.users.size());
                    sb.append(" chats = ");
                    sb.append(wocVar.chats.size());
                    sb.append(" other updates = ");
                    sb.append(wocVar.other_updates.size());
                    lk4.b(sb.toString());
                    break;
                }
                break;
            case 1:
                wp7 wp7Var3 = (wp7) obj4;
                dl.c0(wp7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (swc) obj, new Object[0]);
                wp7Var3.getNotificationCenter().k(32, new Object[0]);
                break;
            case 2:
                wp7 wp7Var4 = (wp7) obj4;
                dl.c0(wp7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (p2d) obj, new Object[0]);
                wp7Var4.getNotificationCenter().k(32, new Object[0]);
                break;
            case 3:
                dl.c0(((wp7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (k3d) obj, Boolean.FALSE);
                break;
            case 4:
                una unaVar = (una) obj;
                if (qs0.b(((xoa) obj4).currentAccount).a((w3d) obj3, (ArrayList) obj2, unaVar)) {
                    unaVar.run();
                    break;
                }
                break;
            case 5:
                String str = "https://t.me/addstyle/" + ((TL_aicompose.TL_aiComposeTone) obj3).slug;
                new v((a1) obj4, (Context) obj2, str, str, (bqd) obj).show();
                break;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                TextView textView = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) oo6.M0(2131748145, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i10 = 0;
                while (true) {
                    if (i10 < iArr.length) {
                        if (iArr2[0] == iArr[i10]) {
                            spannableStringBuilder.append((CharSequence) strArr[i10]);
                            spannableStringBuilder.setSpan(new wae(an.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i10++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (aee.h(aee.w0).p()) {
                    gr2 gr2Var = new gr2(R.drawable.arrows_select, 0);
                    gr2Var.K = 0.7f;
                    float M = an.M(-1.33f);
                    float M2 = an.M(0.0f);
                    gr2Var.r = M;
                    gr2Var.s = M2;
                    gr2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(gr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    gr2 gr2Var2 = new gr2(R.drawable.mini_switch_lock, 0);
                    gr2Var2.K = 0.7f;
                    float M3 = an.M(-1.33f);
                    float M4 = an.M(0.0f);
                    gr2Var2.r = M3;
                    gr2Var2.s = M4;
                    gr2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(gr2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                textView.setText(spannableStringBuilder);
                break;
            case 7:
                cl clVar = (cl) obj4;
                va vaVar = (va) obj3;
                df[] dfVarArr = (df[]) obj2;
                View view = (View) obj;
                String trim = clVar.getText().toString().trim();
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
                    df dfVar = dfVarArr[0];
                    if (dfVar != null) {
                        dfVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        break;
                    }
                } else {
                    an.E3(clVar);
                    break;
                }
                break;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                u71[] u71VarArr = (u71[]) obj3;
                yd9 yd9Var = (yd9) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    t47 t47Var = new t47((Object) zArr, (Object) u71VarArr, (Object) yd9Var, (byte) 8);
                    SharedPreferences g1 = wp7.g1();
                    if (g1.getBoolean("proxycheckstatusip", false)) {
                        t47Var.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = oo6.M0(2131746172, null);
                        df dfVar2 = alertDialog$Builder.a;
                        dfVar2.V = M0;
                        dfVar2.X = oo6.M0(2131746171, null);
                        alertDialog$Builder.j(oo6.M0(2131746309, null), new n(g1, t47Var, (byte) 11));
                        g09.z(null, 2131752532, alertDialog$Builder, null);
                        break;
                    }
                }
                break;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                ege egeVar = (ege) obj3;
                TLObject tLObject = (TLObject) obj2;
                ege egeVar2 = (ege) obj;
                if (tL_error != null) {
                    egeVar.a(tL_error);
                    break;
                } else if (tLObject instanceof TLRPC.payments_GiveawayInfo) {
                    egeVar2.a((TLRPC.payments_GiveawayInfo) tLObject);
                    break;
                }
                break;
            case 10:
                fr0 fr0Var = (fr0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                wq0 wq0Var = (wq0) obj;
                ArrayList arrayList3 = fr0Var.b0;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    fr0Var.p0 = (byte) 20;
                    eoc eocVar = (eoc) tLObject2;
                    wp7.w1(fr0Var.W).q4(eocVar.users, false);
                    fr0Var.o0 = eocVar.next_offset;
                    arrayList3.addAll(eocVar.boosts);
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
                    fr0Var.f0 = Math.max(0, eocVar.count - i11);
                    fr0Var.e0 = !TextUtils.isEmpty(eocVar.next_offset) && fr0Var.f0 > 0;
                    fr0Var.r0 = eocVar.count;
                    if (wq0Var != null) {
                        wq0Var.run();
                        break;
                    }
                }
                break;
            case 11:
                fr0 fr0Var2 = (fr0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                wq0 wq0Var2 = (wq0) obj;
                ArrayList arrayList4 = fr0Var2.a0;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    fr0Var2.q0 = (byte) 20;
                    eoc eocVar2 = (eoc) tLObject3;
                    wp7.w1(fr0Var2.W).q4(eocVar2.users, false);
                    fr0Var2.n0 = eocVar2.next_offset;
                    arrayList4.addAll(eocVar2.boosts);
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
                    fr0Var2.d0 = Math.max(0, eocVar2.count - i14);
                    fr0Var2.c0 = !TextUtils.isEmpty(eocVar2.next_offset) && fr0Var2.d0 > 0;
                    fr0Var2.s0 = eocVar2.count;
                    if (wq0Var2 != null) {
                        wq0Var2.run();
                        break;
                    }
                }
                break;
            case 12:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList5 = (ArrayList) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                e T = LaunchActivity.T();
                w51 b0 = T != null ? w51.b0(T) : w51.Y();
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    b0.V(arrayList5, arrayList5.size() == 1 ? an.X2(oo6.a0(null, null, 2131753014, nee.r((TLRPC.User) arrayList5.get(0)), str2)) : an.X2(oo6.G(arrayList5.size(), "BotInviteDoneMany", str2)), null, null).j();
                    break;
                } else {
                    if (tL_error2 != null) {
                        if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                            b0.t(arrayList5.size() == 1 ? an.X2(oo6.a0(null, null, 2131753010, nee.r((TLRPC.User) arrayList5.get(0)), str2)) : an.X2(oo6.a0(null, null, 2131753009, str2)), null).j();
                            break;
                        } else {
                            String str3 = tL_error2.text;
                            if (str3 != null && !str3.startsWith("BOT_INVITE_")) {
                                b0.Z(tL_error2).j();
                                break;
                            }
                        }
                    }
                    b0.t(an.X2(oo6.a0(null, null, 2131753008, str2)), null).j();
                    break;
                }
            case 13:
                qv0 qv0Var = (qv0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                lu0 lu0Var = qv0Var.n;
                rv0 rv0Var = qv0Var.r;
                if (!rv0Var.S) {
                    qv0Var.e = false;
                    if (tLObject5 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                        i = ((e) rv0Var).currentAccount;
                        wp7.w1(i).q4(starsStatus.users, false);
                        i2 = ((e) rv0Var).currentAccount;
                        wp7.w1(i2).j4(starsStatus.chats, false);
                        boolean z3 = ((starsStatus.flags & 1) == 0 || starsStatus.next_offset == null) ? false : true;
                        if (z3 && TextUtils.equals(str4, starsStatus.next_offset)) {
                            qv0Var.h = true;
                        } else {
                            qv0Var.b.addAll(starsStatus.history);
                            qv0Var.d = starsStatus.next_offset;
                            qv0Var.f = !z3;
                        }
                    } else {
                        qv0Var.h = true;
                        if (tL_error3 != null) {
                            w51.e0(tL_error3);
                        }
                    }
                    qv0Var.c.j3.O(false);
                    qv0Var.removeCallbacks(lu0Var);
                    qv0Var.post(lu0Var);
                    break;
                }
                break;
            case 14:
                d01 d01Var = (d01) obj2;
                hw0 hw0Var = (hw0) obj;
                ((y71) obj4).setLoading(false);
                if (((TLObject) obj3) instanceof TLRPC.TL_boolTrue) {
                    d01Var.dismiss();
                    hw0Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 15:
                cy0 cy0Var = (cy0) obj4;
                ey0 ey0Var = (ey0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (!cy0Var.c || ((hy0Var = cy0Var.U) != null && hy0Var.m(ey0Var))) {
                    cy0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                    break;
                } else {
                    lk4.b("notifyEvent " + str5 + " dropped after document change");
                    break;
                }
                break;
            case 16:
                k71 k71Var = (k71) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                az1 az1Var = (az1) obj;
                ArrayList arrayList6 = k71Var.b;
                if (tLObject6 instanceof TL_account.TL_businessChatLink) {
                    TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject6;
                    int indexOf = arrayList6.indexOf(tL_businessChatLink);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, tL_businessChatLink2);
                        q28.f(k71Var.a).k(128, new Object[0]);
                        if (az1Var != null) {
                            az1Var.run();
                        }
                        k71Var.f();
                        break;
                    }
                }
                break;
            case 17:
                n91 n91Var = (n91) obj4;
                ((qfa) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    n91Var.d.I0(true);
                    break;
                }
                break;
            case 18:
                n91 n91Var2 = (n91) obj4;
                long[] jArr = (long[]) obj2;
                m91 m91Var = (m91) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    n91Var2.d.showDialog(m91Var);
                    break;
                }
                break;
            case 19:
                ((hb1) obj4).E0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                break;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                break;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                break;
            case 22:
                ((th1) obj4).r0((df) obj3, (TLRPC.TL_error) obj2, (auc) obj);
                break;
            case 23:
                c1c c1cVar = (c1c) obj4;
                an.g(c1cVar.url);
                new w51(((d01) obj3).H, (bqd) obj2).I(R.raw.copy, oo6.M0(2131754318, null), an.X2(oo6.a0(null, null, 2131754319, fc.R0(c1cVar.commission_permille), nee.r((TLRPC.User) obj)))).j();
                break;
            case 24:
                ((kj1) obj4).P0((Context) obj3, (TLRPC.User) obj2, (c1c) obj);
                break;
            case 25:
                qj1 qj1Var = (qj1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                nj1 nj1Var = (nj1) obj;
                ArrayList arrayList7 = qj1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    qj1Var.Q = (byte) 20;
                    eoc eocVar3 = (eoc) tLObject7;
                    wp7.w1(qj1Var.b).q4(eocVar3.users, false);
                    qj1Var.N = eocVar3.next_offset;
                    arrayList7.addAll(eocVar3.boosts);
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
                    qj1Var.s = Math.max(0, eocVar3.count - i17);
                    qj1Var.r = !TextUtils.isEmpty(eocVar3.next_offset) && qj1Var.s > 0;
                    qj1Var.S = eocVar3.count;
                    if (nj1Var != null) {
                        nj1Var.run();
                        break;
                    }
                }
                break;
            case 26:
                qj1 qj1Var2 = (qj1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                nj1 nj1Var2 = (nj1) obj;
                ArrayList arrayList8 = qj1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    qj1Var2.P = (byte) 20;
                    eoc eocVar4 = (eoc) tLObject8;
                    wp7.w1(qj1Var2.b).q4(eocVar4.users, false);
                    qj1Var2.O = eocVar4.next_offset;
                    arrayList8.addAll(eocVar4.boosts);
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
                    qj1Var2.x = Math.max(0, eocVar4.count - i20);
                    qj1Var2.w = !TextUtils.isEmpty(eocVar4.next_offset) && qj1Var2.x > 0;
                    qj1Var2.R = eocVar4.count;
                    if (nj1Var2 != null) {
                        nj1Var2.run();
                        break;
                    }
                }
                break;
            case 27:
                qx1 qx1Var = (qx1) obj4;
                e eVar = (e) obj3;
                hh7 hh7Var2 = (hh7) obj2;
                ww5 ww5Var = (ww5) obj;
                if (eVar instanceof m28) {
                    qx1Var.getNotificationCenter().n((m28) eVar, 4);
                }
                qx1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", hh7Var2.k.action.channel_id);
                ((ActionBarLayout) ww5Var).b(ww5Var.getFragmentStack().size() - 1, new qx1(bundle));
                eVar.finishFragment();
                break;
            case 28:
                qx1 qx1Var2 = (qx1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                yw0 yw0Var = (yw0) obj;
                ((vs1) obj3).c(false);
                if (tLObject9 instanceof aic) {
                    aic aicVar = (aic) tLObject9;
                    qx1Var2.getMessagesController().q4(aicVar.users, false);
                    qx1Var2.getMessagesController().j4(aicVar.chats, false);
                    long n = cm3.n(aicVar.peer);
                    if (n >= 0) {
                        user2 = qx1Var2.getMessagesController().b2(Long.valueOf(n));
                    }
                }
                yw0Var.a(user2);
                break;
            default:
                qx1 qx1Var3 = (qx1) obj4;
                ms7 ms7Var = (ms7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) != null || messages_messages.messages.isEmpty()) {
                    if (messages_messages != null) {
                        qx1Var3.I6 = messages_messages.count;
                    } else {
                        qx1Var3.I6 = 0;
                    }
                    ms7Var.a.b(new cr7(ms7Var, qx1Var3.c(), qx1Var3.q6, qx1Var3.I6, (byte) 1));
                    int i23 = qx1Var3.I6;
                    if (i23 == 0) {
                        qx1Var3.J6 = true;
                        qx1Var3.Bc(false);
                        break;
                    } else {
                        qx1Var3.C1.c(2, i23, true);
                        qx1Var3.ha();
                        break;
                    }
                } else {
                    int i24 = messages_messages.messages.get(0).id;
                    hh7 hh7Var3 = (hh7) qx1Var3.L6[0].get(i24);
                    ms7Var.a.b(new nq7(ms7Var, i24, qx1Var3.q6, (byte) 4));
                    if (hh7Var3 != null) {
                        TLRPC.Message message3 = hh7Var3.k;
                        message3.media_unread = true;
                        message3.mentioned = true;
                    }
                    qx1Var3.l(i24, 0, false, 0, true, 0);
                    break;
                }
                break;
        }
    }
}
