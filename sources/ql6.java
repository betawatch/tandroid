// default package

import android.util.Pair;
import android.view.KeyEvent;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ql6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ql6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0193  */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v29 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        TLRPC.Dialog dialog;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 4;
        i03 i03Var = null;
        int i4 = 2;
        int i5 = 1;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        int i6 = 0;
        switch (b) {
            case 0:
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj2;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) obj;
                im6 im6Var = ((rl6) obj3).w;
                im6Var.e = true;
                im6 im6Var2 = (im6) LaunchActivity.M();
                if (im6Var2 == null) {
                    i = ((e) im6Var).currentAccount;
                    im6Var2 = new im6(i);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(im6Var2);
                    }
                }
                im6Var2.F1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
            case 1:
                hm6 hm6Var = (hm6) obj3;
                TLObject tLObject = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                em6 em6Var = hm6Var.a;
                if (tLObject != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject;
                    if (em6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList2 = hm6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList2 != null) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (arrayList2.get(i7) == null || !((i03) arrayList2.get(i7)).a.equals(upperCase)) {
                                        i7++;
                                    } else {
                                        i03Var = (i03) arrayList2.get(i7);
                                    }
                                }
                            }
                            if (i03Var != null) {
                                em6Var.setText(i03Var.c);
                                hm6Var.F = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                to6 to6Var = (to6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    to6Var.getClass();
                    break;
                } else {
                    to6 to6Var2 = to6Var.t0.a;
                    while (true) {
                        ArrayList arrayList3 = to6Var2.k0;
                        if (i6 >= arrayList3.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList3.get(i6)).link.equals(tL_chatInviteExported.link)) {
                            lo6 l0 = to6Var2.l0();
                            arrayList3.remove(i6);
                            to6Var2.n0(l0);
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            case 3:
                yw6 yw6Var = (yw6) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                yw6Var.R.put(str2, tL_messages_stickerSet);
                yw6Var.S.k(tL_messages_stickerSet.set.id, str2);
                yw6Var.getNotificationCenter().k(64, str2);
                break;
            case 4:
                ((yw6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                break;
            case 5:
                yw6 yw6Var2 = (yw6) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                wu6 wu6Var = (wu6) obj;
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    k97 k97Var = (k97) arrayList4.get(i8);
                    TLRPC.TL_message e0 = yw6Var2.getMessagesStorage().e0(k97Var.f1(), k97.B0(k97Var.k));
                    TLRPC.Message message = k97Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    k97Var.h6(false);
                }
                wu6Var.run();
                break;
            case 6:
                yw6 yw6Var3 = (yw6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                fk7 fk7Var = (fk7) obj;
                HashMap hashMap2 = yw6Var3.A1;
                qm6 qm6Var = yw6Var3.B1;
                qm6 qm6Var2 = yw6Var3.z1;
                if (arrayList5 != null) {
                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                        int intValue = ((Integer) arrayList5.get(i9)).intValue();
                        long j = intValue;
                        fk7 fk7Var2 = (fk7) qm6Var.f(j);
                        if (fk7Var2 != null) {
                            hashMap2.remove(fk7Var2);
                            ArrayList arrayList6 = (ArrayList) qm6Var2.f(fk7Var2.a);
                            if (arrayList6 != null) {
                                int i10 = 0;
                                while (i10 < arrayList6.size()) {
                                    TLRPC.Message message2 = (TLRPC.Message) arrayList6.get(i10);
                                    if (message2 == null || message2.id == intValue) {
                                        arrayList6.remove(i10);
                                        i10--;
                                    }
                                    i10++;
                                }
                                if (arrayList6.isEmpty()) {
                                    qm6Var2.l(fk7Var2.a);
                                }
                            }
                            qm6Var.l(j);
                            yw6Var3.getNotificationCenter().k(72, null, fk7Var2);
                        }
                    }
                    break;
                } else if (fk7Var != null) {
                    hashMap2.remove(fk7Var);
                    qm6Var2.l(fk7Var.a);
                    yw6Var3.getNotificationCenter().k(72, null, fk7Var);
                    break;
                }
                break;
            case 7:
                yw6 yw6Var4 = (yw6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject2 != null) {
                    boolean z3 = tLObject2 instanceof TL_account.TL_savedRingtoneConverted;
                    xt9 xt9Var = yw6Var4.A0;
                    if (z3) {
                        xt9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject2).document);
                        break;
                    } else {
                        xt9Var.a(document);
                        break;
                    }
                }
                break;
            case 8:
                int i11 = 3;
                yw6 yw6Var5 = (yw6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str3 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = yw6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = yw6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        yw6Var5.getMessagesStorage().b.beginTransaction();
                        int size = tL_emojiKeywordsDifference.keywords.size();
                        int i12 = 0;
                        while (i12 < size) {
                            TLRPC.EmojiKeyword emojiKeyword = tL_emojiKeywordsDifference.keywords.get(i12);
                            if (emojiKeyword instanceof TLRPC.TL_emojiKeyword) {
                                TLRPC.TL_emojiKeyword tL_emojiKeyword = (TLRPC.TL_emojiKeyword) emojiKeyword;
                                String lowerCase = tL_emojiKeyword.keyword.toLowerCase();
                                int size2 = tL_emojiKeyword.emoticons.size();
                                int i13 = 0;
                                while (i13 < size2) {
                                    executeFast.requery();
                                    executeFast.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(i11, tL_emojiKeyword.emoticons.get(i13));
                                    executeFast.step();
                                    i13++;
                                    i11 = 3;
                                }
                            } else if (emojiKeyword instanceof TLRPC.TL_emojiKeywordDeleted) {
                                TLRPC.TL_emojiKeywordDeleted tL_emojiKeywordDeleted = (TLRPC.TL_emojiKeywordDeleted) emojiKeyword;
                                String lowerCase2 = tL_emojiKeywordDeleted.keyword.toLowerCase();
                                int size3 = tL_emojiKeywordDeleted.emoticons.size();
                                for (int i14 = 0; i14 < size3; i14++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast2.bindString(2, lowerCase2);
                                    executeFast2.bindString(3, tL_emojiKeywordDeleted.emoticons.get(i14));
                                    executeFast2.step();
                                }
                            }
                            i12++;
                            i11 = 3;
                        }
                        yw6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = yw6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str3);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    ul.e3(new ou6(yw6Var5, str3, b3));
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 9:
                j47 j47Var = (j47) obj;
                ic3 ic3Var = ((oy6) obj3).c;
                ig9 f = ((vs5) obj2).f();
                wp wpVar = ic3Var.d;
                x84 x84Var = ic3Var.h;
                x84Var.getClass();
                wpVar.b = ys5.q(f);
                if (!f.isEmpty()) {
                    wpVar.e = (j47) f.get(0);
                    j47Var.getClass();
                    wpVar.f = j47Var;
                }
                if (((j47) wpVar.d) == null) {
                    wpVar.d = wp.e(x84Var, (ys5) wpVar.b, (j47) wpVar.e, (rzb) wpVar.a);
                }
                wpVar.s(x84Var.y0());
                break;
            case 10:
                m27 m27Var = (m27) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                zs6 zs6Var = m27Var.u;
                if (zs6Var != null) {
                    m27Var.t.p0(zs6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    m27Var.h.n0();
                    m27Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 11:
                j27 j27Var = (j27) obj3;
                l17 l17Var = (l17) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                m27 m27Var2 = j27Var.b;
                if (m27Var2.h(l17Var)) {
                    m27Var2.a(keyEvent, false, false);
                } else {
                    e37 e37Var = m27Var2.h;
                    f37 f37Var = l17Var.a;
                    f37Var.getClass();
                    e37Var.getClass();
                    e37Var.g0(1, new q27(e37Var, (byte) 9), f37Var, true);
                }
                j27Var.a = null;
                break;
            case 12:
                m27 m27Var3 = (m27) obj3;
                m17 m17Var = (m17) obj;
                if (!m27Var3.i()) {
                    m27Var3.t();
                    e2f.b(m27Var3.t, m17Var);
                    break;
                }
                break;
            case 13:
                Pair pair = (Pair) obj2;
                ((t47) obj3).b.i.N(((Integer) pair.first).intValue(), (j47) pair.second, (ll2) obj);
                break;
            case 14:
                Pair pair2 = (Pair) obj2;
                ((t47) obj3).b.i.a(((Integer) pair2.first).intValue(), (j47) pair2.second, (Exception) obj);
                break;
            case 15:
                g67 g67Var = (g67) obj3;
                String str4 = (String) obj2;
                TLObject tLObject3 = (TLObject) obj;
                g67Var.F0 = 0;
                if (str4.equals(g67Var.E0) && (tLObject3 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject3;
                    ArrayList arrayList7 = g67Var.B0;
                    int size4 = arrayList7 != null ? arrayList7.size() : 0;
                    g67Var.F("sticker_search_".concat(str4), tL_messages_stickers.stickers);
                    ArrayList arrayList8 = g67Var.B0;
                    int size5 = arrayList8 != null ? arrayList8.size() : 0;
                    if (!g67Var.p0 && (arrayList = g67Var.B0) != null && !arrayList.isEmpty()) {
                        g67Var.H();
                        g67Var.W.a(g67Var.K() > 0);
                        g67Var.p0 = true;
                    }
                    if (size4 != size5) {
                        g67Var.f();
                        break;
                    }
                }
                break;
            case 16:
                g67 g67Var2 = (g67) obj3;
                g67Var2.q0 = null;
                g67Var2.W((qm6) obj, (ArrayList) obj2, true);
                break;
            case 17:
                oa7 oa7Var = (oa7) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                nvb nvbVar = oa7Var.c;
                TextView textView = oa7Var.f;
                TextView textView2 = oa7Var.e;
                if (tL_error != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        textView2.setText(fg6.M0(2131746868, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        oa7Var.F = true;
                        textView2.setText(fg6.M0(2131746872, null));
                        textView.setText(fg6.M0(2131746870, null));
                    } else {
                        textView2.setText(fg6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new h41(s21.a(oa7Var.getContext()), nvbVar).g0(tL_error, false);
                    }
                } else if (tLObject4 instanceof TLRPC.TL_outboxReadDate) {
                    long j2 = ((TLRPC.TL_outboxReadDate) tLObject4).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i15 = calendar.get(6);
                        int i16 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i17 = calendar.get(6);
                        int i18 = calendar.get(1);
                        str = (i17 == i15 && i16 == i18) ? fg6.a0(null, null, 2131746869, fg6.D0().o0().format(new Date(j2))) : (i17 + 1 == i15 && i16 == i18) ? fg6.a0(null, null, 2131746867, fg6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? fg6.a0(null, null, 2131746871, fg6.D0().p0().format(new Date(j2)), fg6.D0().o0().format(new Date(j2))) : fg6.a0(null, null, 2131746871, fg6.D0().B0().format(new Date(j2)), fg6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        if4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = oa7Var.d.animate().alpha(1.0f);
                n63 n63Var = n63.h;
                er8.t(alpha, n63Var, 320L);
                oa7Var.h.animate().alpha(0.0f).setInterpolator(n63Var).setDuration(320L).start();
                if (oa7Var.F) {
                    int i19 = svb.i6;
                    kg0 Y = svb.Y(svb.w0(i19, nvbVar), 6, 0);
                    mwb M = qwb.M(i19);
                    oa7Var.setBackground(Y);
                    qwb.j(oa7Var, Y, null, M, nvbVar);
                    oa7Var.setOnClickListener(new bf5(oa7Var, (byte) 27));
                    break;
                } else {
                    oa7Var.setBackground(null);
                    oa7Var.setOnClickListener(null);
                    break;
                }
            case 18:
                qh7 qh7Var = (qh7) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                qm6 qm6Var3 = qh7Var.X4;
                if (tLObject5 instanceof Vector) {
                    ArrayList<T> arrayList10 = ((Vector) tLObject5).objects;
                    z = false;
                    for (int i20 = 0; i20 < Math.min(arrayList9.size(), arrayList10.size()); i20++) {
                        long longValue = ((Long) arrayList9.get(i20)).longValue();
                        if (arrayList10.get(i20) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList10.get(i20);
                            if (!ijc.d((TL_account.RequirementToContact) qm6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    qm6Var3.l(longValue);
                                } else {
                                    qm6Var3.k(longValue, requirementToContact);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = qh7Var.Y1(longValue);
                            if (Y1 == null) {
                                gk7 messagesStorage = qh7Var.getMessagesStorage();
                                messagesStorage.a.b(new qu6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 8));
                            } else if (ijc.a(Y1, requirementToContact)) {
                                qh7Var.getMessagesStorage().m2(Y1, true);
                            }
                            z = true;
                        }
                    }
                } else {
                    z = false;
                }
                if (z) {
                    qh7Var.getNotificationCenter().k(yt7.l3, new Object[0]);
                    break;
                }
                break;
            case 19:
                qh7 qh7Var2 = (qh7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i21 = (int) jArr[1];
                qh7Var2.getSendMessagesHelper().c0(i21);
                qh7Var2.getSendMessagesHelper().h0(i21, false);
                yt7 notificationCenter = qh7Var2.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i21);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                qh7Var2.getNotificationCenter().k(22, Integer.valueOf(i21), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                break;
            case 20:
                ((qh7) obj3).getNotificationCenter().k(yt7.O2, (rvb) obj2, (qvb) obj);
                break;
            case 21:
                wd[] wdVarArr = (wd[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar = (e) obj;
                wd wdVar = wdVarArr[0];
                if (wdVar != null) {
                    wdVar.setOnCancelListener(new ip1(zArr, b3));
                    eVar.showDialog(wdVarArr[0]);
                    break;
                }
                break;
            case 22:
                qh7 qh7Var3 = (qh7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                qm6 qm6Var4 = qh7Var3.T;
                ArrayList arrayList11 = qh7Var3.y;
                if (longSparseIntArray != null) {
                    int i22 = 0;
                    z2 = 0;
                    while (i22 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i22);
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) qm6Var4.f(keyAt);
                        if (dialog2 == null) {
                            int i23 = 0;
                            while (i23 < arrayList11.size()) {
                                i2 = i4;
                                i3 = i5;
                                if (((TLRPC.Dialog) arrayList11.get(i23)).id == keyAt) {
                                    qm6Var4.k(keyAt, (TLRPC.Dialog) arrayList11.get(i23));
                                    dialog2 = (TLRPC.Dialog) arrayList11.get(i23);
                                    dialog = dialog2;
                                    if (dialog != null) {
                                        boolean z4 = j21.a;
                                        qh7Var3.d0.put(keyAt, longSparseIntArray.valueAt(i22));
                                    } else {
                                        int i24 = dialog.unread_count;
                                        int valueAt = longSparseIntArray.valueAt(i22);
                                        dialog.unread_count = valueAt;
                                        boolean z5 = j21.a;
                                        if (i24 != 0) {
                                            if (valueAt == 0) {
                                                qh7Var3.p2(keyAt, 0L, null);
                                                if (z2 == 0) {
                                                    z2 = qh7Var3.l0();
                                                }
                                            }
                                        } else if (!dialog.unread_mark && valueAt != 0) {
                                            qh7Var3.p2(keyAt, 0L, null);
                                            if (z2 == 0) {
                                                z2 = qh7Var3.l0();
                                            }
                                        }
                                    }
                                    i22++;
                                    i4 = i2;
                                    i5 = i3;
                                    z2 = z2;
                                } else {
                                    i23++;
                                    i4 = i2;
                                    i5 = i3;
                                }
                            }
                        }
                        i2 = i4;
                        i3 = i5;
                        dialog = dialog2;
                        if (dialog != null) {
                        }
                        i22++;
                        i4 = i2;
                        i5 = i3;
                        z2 = z2;
                    }
                } else {
                    z2 = 0;
                }
                int i25 = i4;
                int i26 = i5;
                if (longSparseIntArray2 != null) {
                    int i27 = 0;
                    z2 = z2;
                    while (i27 < longSparseIntArray2.size()) {
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) qm6Var4.f(longSparseIntArray2.keyAt(i27));
                        if (dialog3 != null) {
                            dialog3.unread_mentions_count = longSparseIntArray2.valueAt(i27);
                            if (qh7Var3.p0.contains(Long.valueOf(dialog3.id))) {
                                yt7 notificationCenter2 = qh7Var3.getNotificationCenter();
                                Long valueOf4 = Long.valueOf(dialog3.id);
                                Integer valueOf5 = Integer.valueOf(dialog3.unread_mentions_count);
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf4;
                                objArr[i26] = 0L;
                                objArr[i25] = valueOf5;
                                notificationCenter2.k(96, objArr);
                            }
                            if (z2 == 0) {
                                int i28 = 0;
                                while (true) {
                                    wg7[] wg7VarArr = qh7Var3.N;
                                    if (i28 < wg7VarArr.length) {
                                        wg7 wg7Var = wg7VarArr[i28];
                                        if (wg7Var == null || (wg7Var.g & 32) == 0) {
                                            i28++;
                                        } else {
                                            z2 = i26;
                                        }
                                    }
                                }
                                if (z2 == 0) {
                                    z2 = qh7Var3.l0();
                                }
                            }
                        }
                        i27++;
                        z2 = z2;
                    }
                }
                if (z2 != 0) {
                    qh7Var3.i5(null);
                    qh7Var3.getNotificationCenter().k(3, new Object[0]);
                }
                yt7 notificationCenter3 = qh7Var3.getNotificationCenter();
                Object[] objArr2 = new Object[i26];
                objArr2[0] = 256;
                notificationCenter3.k(i25, objArr2);
                if (longSparseIntArray != null) {
                    qh7Var3.getNotificationsController().J(longSparseIntArray);
                    break;
                }
                break;
            case 23:
                ((qh7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (ve7) obj);
                break;
            case 24:
                ((qh7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (uj3) obj);
                break;
            case 25:
                qh7 qh7Var4 = (qh7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                qh7Var4.k4(updates.users, false);
                qh7Var4.d4(updates.chats, false);
                ((Runnable) obj).run();
                break;
            case 26:
                qh7 qh7Var5 = (qh7) obj3;
                ArrayList arrayList12 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList12.isEmpty()) {
                    ul.e3(new gc7(qh7Var5, arrayList12, b2));
                }
                qh7Var5.getMessagesStorage().l1(updates_channeldifference.new_messages, true, false, false, qh7Var5.getDownloadController().l(), false, 0, 0L);
                break;
            case 27:
                ((qh7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                break;
            case 28:
                qh7 qh7Var6 = (qh7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                qh7Var6.getMessagesStorage().Q1(chatFull, false);
                yt7 notificationCenter4 = qh7Var6.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter4.k(33, chatFull, 0, bool2, bool2);
                break;
            default:
                lh7 lh7Var = (lh7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList13 = (ArrayList) obj;
                ArrayList arrayList14 = lh7Var.c;
                if (tLObject6 instanceof TLRPC.TL_savedMusic) {
                    TLRPC.TL_savedMusic tL_savedMusic = (TLRPC.TL_savedMusic) tLObject6;
                    if (lh7Var.d <= 0 && arrayList14.size() == 1) {
                        if (((k97) arrayList14.get(0)).F0() == null || arrayList13.isEmpty() || ((k97) arrayList13.get(0)).F0() == null || ((k97) arrayList14.get(0)).F0().id != ((k97) arrayList13.get(0)).F0().id) {
                            arrayList14.clear();
                        } else {
                            arrayList13.remove(0);
                        }
                    }
                    lh7Var.d = tL_savedMusic.count;
                    arrayList14.addAll(arrayList13);
                    lh7Var.e = arrayList14.size() >= lh7Var.d;
                }
                lh7Var.f = false;
                yt7.f(lh7Var.a).k(yt7.X3, lh7Var);
                break;
        }
    }
}
