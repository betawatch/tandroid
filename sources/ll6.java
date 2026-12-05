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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ll6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ll6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        d03 d03Var;
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        byte b = this.a;
        byte b2 = 7;
        byte b3 = 4;
        int i2 = 2;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        int i3 = 0;
        switch (b) {
            case 0:
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj2;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) obj;
                dm6 dm6Var = ((ml6) obj3).w;
                dm6Var.e = true;
                dm6 dm6Var2 = (dm6) LaunchActivity.M();
                if (dm6Var2 == null) {
                    i = ((e) dm6Var).currentAccount;
                    dm6Var2 = new dm6(i);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(dm6Var2);
                    }
                }
                dm6Var2.F1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
            case 1:
                cm6 cm6Var = (cm6) obj3;
                TLObject tLObject = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                zl6 zl6Var = cm6Var.a;
                if (tLObject != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject;
                    if (zl6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList2 = cm6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList2 != null) {
                            int i4 = 0;
                            while (true) {
                                if (i4 >= arrayList2.size()) {
                                    d03Var = null;
                                } else if (arrayList2.get(i4) == null || !((d03) arrayList2.get(i4)).a.equals(upperCase)) {
                                    i4++;
                                } else {
                                    d03Var = (d03) arrayList2.get(i4);
                                }
                            }
                            if (d03Var != null) {
                                zl6Var.setText(d03Var.c);
                                cm6Var.F = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                no6 no6Var = (no6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    no6Var.getClass();
                    break;
                } else {
                    no6 no6Var2 = no6Var.t0.a;
                    while (true) {
                        ArrayList arrayList3 = no6Var2.k0;
                        if (i3 >= arrayList3.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList3.get(i3)).link.equals(tL_chatInviteExported.link)) {
                            fo6 l0 = no6Var2.l0();
                            arrayList3.remove(i3);
                            no6Var2.n0(l0);
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            case 3:
                sw6 sw6Var = (sw6) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                sw6Var.R.put(str2, tL_messages_stickerSet);
                sw6Var.S.k(tL_messages_stickerSet.set.id, str2);
                sw6Var.getNotificationCenter().k(64, str2);
                break;
            case 4:
                ((sw6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                break;
            case 5:
                sw6 sw6Var2 = (sw6) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                qu6 qu6Var = (qu6) obj;
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    e97 e97Var = (e97) arrayList4.get(i5);
                    TLRPC.TL_message e0 = sw6Var2.getMessagesStorage().e0(e97Var.f1(), e97.B0(e97Var.k));
                    TLRPC.Message message = e97Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    e97Var.h6(false);
                }
                qu6Var.run();
                break;
            case 6:
                sw6 sw6Var3 = (sw6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                zj7 zj7Var = (zj7) obj;
                HashMap hashMap2 = sw6Var3.A1;
                lm6 lm6Var = sw6Var3.B1;
                lm6 lm6Var2 = sw6Var3.z1;
                if (arrayList5 != null) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        int intValue = ((Integer) arrayList5.get(i6)).intValue();
                        long j = intValue;
                        zj7 zj7Var2 = (zj7) lm6Var.f(j);
                        if (zj7Var2 != null) {
                            hashMap2.remove(zj7Var2);
                            ArrayList arrayList6 = (ArrayList) lm6Var2.f(zj7Var2.a);
                            if (arrayList6 != null) {
                                int i7 = 0;
                                while (i7 < arrayList6.size()) {
                                    TLRPC.Message message2 = (TLRPC.Message) arrayList6.get(i7);
                                    if (message2 == null || message2.id == intValue) {
                                        arrayList6.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (arrayList6.isEmpty()) {
                                    lm6Var2.l(zj7Var2.a);
                                }
                            }
                            lm6Var.l(j);
                            sw6Var3.getNotificationCenter().k(72, null, zj7Var2);
                        }
                    }
                    break;
                } else if (zj7Var != null) {
                    hashMap2.remove(zj7Var);
                    lm6Var2.l(zj7Var.a);
                    sw6Var3.getNotificationCenter().k(72, null, zj7Var);
                    break;
                }
                break;
            case 7:
                sw6 sw6Var4 = (sw6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject2 != null) {
                    boolean z3 = tLObject2 instanceof TL_account.TL_savedRingtoneConverted;
                    nt9 nt9Var = sw6Var4.A0;
                    if (z3) {
                        nt9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject2).document);
                        break;
                    } else {
                        nt9Var.a(document);
                        break;
                    }
                }
                break;
            case 8:
                sw6 sw6Var5 = (sw6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str3 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = sw6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = sw6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        sw6Var5.getMessagesStorage().b.beginTransaction();
                        int size = tL_emojiKeywordsDifference.keywords.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            TLRPC.EmojiKeyword emojiKeyword = tL_emojiKeywordsDifference.keywords.get(i8);
                            if (emojiKeyword instanceof TLRPC.TL_emojiKeyword) {
                                TLRPC.TL_emojiKeyword tL_emojiKeyword = (TLRPC.TL_emojiKeyword) emojiKeyword;
                                String lowerCase = tL_emojiKeyword.keyword.toLowerCase();
                                int size2 = tL_emojiKeyword.emoticons.size();
                                for (int i9 = 0; i9 < size2; i9++) {
                                    executeFast.requery();
                                    executeFast.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(3, tL_emojiKeyword.emoticons.get(i9));
                                    executeFast.step();
                                }
                            } else if (emojiKeyword instanceof TLRPC.TL_emojiKeywordDeleted) {
                                TLRPC.TL_emojiKeywordDeleted tL_emojiKeywordDeleted = (TLRPC.TL_emojiKeywordDeleted) emojiKeyword;
                                String lowerCase2 = tL_emojiKeywordDeleted.keyword.toLowerCase();
                                int size3 = tL_emojiKeywordDeleted.emoticons.size();
                                for (int i10 = 0; i10 < size3; i10++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast2.bindString(2, lowerCase2);
                                    executeFast2.bindString(3, tL_emojiKeywordDeleted.emoticons.get(i10));
                                    executeFast2.step();
                                }
                            }
                        }
                        sw6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = sw6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str3);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    pl.e3(new iu6(sw6Var5, str3, b3));
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 9:
                d47 d47Var = (d47) obj;
                dc3 dc3Var = ((jy6) obj3).c;
                yf9 f = ((os5) obj2).f();
                rp rpVar = dc3Var.d;
                t84 t84Var = dc3Var.h;
                t84Var.getClass();
                rpVar.b = rs5.q(f);
                if (!f.isEmpty()) {
                    rpVar.e = (d47) f.get(0);
                    d47Var.getClass();
                    rpVar.f = d47Var;
                }
                if (((d47) rpVar.d) == null) {
                    rpVar.d = rp.e(t84Var, (rs5) rpVar.b, (d47) rpVar.e, (kzb) rpVar.a);
                }
                rpVar.s(t84Var.y0());
                break;
            case 10:
                g27 g27Var = (g27) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                ts6 ts6Var = g27Var.u;
                if (ts6Var != null) {
                    g27Var.t.p0(ts6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    g27Var.h.n0();
                    g27Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 11:
                d27 d27Var = (d27) obj3;
                f17 f17Var = (f17) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                g27 g27Var2 = d27Var.b;
                if (g27Var2.h(f17Var)) {
                    g27Var2.a(keyEvent, false, false);
                } else {
                    y27 y27Var = g27Var2.h;
                    z27 z27Var = f17Var.a;
                    z27Var.getClass();
                    y27Var.getClass();
                    y27Var.g0(1, new k27(y27Var, (byte) 9), z27Var, true);
                }
                d27Var.a = null;
                break;
            case 12:
                g27 g27Var3 = (g27) obj3;
                g17 g17Var = (g17) obj;
                if (!g27Var3.i()) {
                    g27Var3.t();
                    a2f.b(g27Var3.t, g17Var);
                    break;
                }
                break;
            case 13:
                Pair pair = (Pair) obj2;
                ((n47) obj3).b.i.N(((Integer) pair.first).intValue(), (d47) pair.second, (gl2) obj);
                break;
            case 14:
                Pair pair2 = (Pair) obj2;
                ((n47) obj3).b.i.a(((Integer) pair2.first).intValue(), (d47) pair2.second, (Exception) obj);
                break;
            case 15:
                a67 a67Var = (a67) obj3;
                String str4 = (String) obj2;
                TLObject tLObject3 = (TLObject) obj;
                a67Var.F0 = 0;
                if (str4.equals(a67Var.E0) && (tLObject3 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject3;
                    ArrayList arrayList7 = a67Var.B0;
                    int size4 = arrayList7 != null ? arrayList7.size() : 0;
                    a67Var.F("sticker_search_".concat(str4), tL_messages_stickers.stickers);
                    ArrayList arrayList8 = a67Var.B0;
                    int size5 = arrayList8 != null ? arrayList8.size() : 0;
                    if (!a67Var.p0 && (arrayList = a67Var.B0) != null && !arrayList.isEmpty()) {
                        a67Var.H();
                        a67Var.W.a(a67Var.K() > 0);
                        a67Var.p0 = true;
                    }
                    if (size4 != size5) {
                        a67Var.f();
                        break;
                    }
                }
                break;
            case 16:
                a67 a67Var2 = (a67) obj3;
                a67Var2.q0 = null;
                a67Var2.W((lm6) obj, (ArrayList) obj2, true);
                break;
            case 17:
                ia7 ia7Var = (ia7) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                hvb hvbVar = ia7Var.c;
                TextView textView = ia7Var.f;
                TextView textView2 = ia7Var.e;
                if (tL_error != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        textView2.setText(ag6.M0(2131746867, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        ia7Var.F = true;
                        textView2.setText(ag6.M0(2131746871, null));
                        textView.setText(ag6.M0(2131746869, null));
                    } else {
                        textView2.setText(ag6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new c41(n21.a(ia7Var.getContext()), hvbVar).g0(tL_error, false);
                    }
                } else if (tLObject4 instanceof TLRPC.TL_outboxReadDate) {
                    long j2 = ((TLRPC.TL_outboxReadDate) tLObject4).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i11 = calendar.get(6);
                        int i12 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i13 = calendar.get(6);
                        int i14 = calendar.get(1);
                        str = (i13 == i11 && i12 == i14) ? ag6.a0(null, null, 2131746868, ag6.D0().o0().format(new Date(j2))) : (i13 + 1 == i11 && i12 == i14) ? ag6.a0(null, null, 2131746866, ag6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? ag6.a0(null, null, 2131746870, ag6.D0().p0().format(new Date(j2)), ag6.D0().o0().format(new Date(j2))) : ag6.a0(null, null, 2131746870, ag6.D0().B0().format(new Date(j2)), ag6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = ia7Var.d.animate().alpha(1.0f);
                j63 j63Var = j63.h;
                xq8.t(alpha, j63Var, 320L);
                ia7Var.h.animate().alpha(0.0f).setInterpolator(j63Var).setDuration(320L).start();
                if (ia7Var.F) {
                    int i15 = lvb.i6;
                    fg0 Y = lvb.Y(lvb.v0(i15, hvbVar), 6, 0);
                    fwb M = jwb.M(i15);
                    ia7Var.setBackground(Y);
                    jwb.j(ia7Var, Y, null, M, hvbVar);
                    ia7Var.setOnClickListener(new ve5(ia7Var, (byte) 27));
                    break;
                } else {
                    ia7Var.setBackground(null);
                    ia7Var.setOnClickListener(null);
                    break;
                }
            case 18:
                kh7 kh7Var = (kh7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i16 = (int) jArr[1];
                kh7Var.getSendMessagesHelper().c0(i16);
                kh7Var.getSendMessagesHelper().h0(i16, false);
                rt7 notificationCenter = kh7Var.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i16);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                kh7Var.getNotificationCenter().k(22, Integer.valueOf(i16), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                break;
            case 19:
                qd[] qdVarArr = (qd[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar = (e) obj;
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    qdVar.setOnCancelListener(new cp1(zArr, b3));
                    eVar.showDialog(qdVarArr[0]);
                    break;
                }
                break;
            case 20:
                kh7 kh7Var2 = (kh7) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                lm6 lm6Var3 = kh7Var2.V4;
                if (tLObject5 instanceof Vector) {
                    ArrayList<T> arrayList10 = ((Vector) tLObject5).objects;
                    int i17 = 0;
                    z = false;
                    while (i17 < Math.min(arrayList9.size(), arrayList10.size())) {
                        long longValue = ((Long) arrayList9.get(i17)).longValue();
                        if (arrayList10.get(i17) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList10.get(i17);
                            z = z;
                            if (!bjc.d((TL_account.RequirementToContact) lm6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    lm6Var3.l(longValue);
                                } else {
                                    lm6Var3.k(longValue, requirementToContact);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = kh7Var2.Y1(longValue);
                            if (Y1 == null) {
                                ak7 messagesStorage = kh7Var2.getMessagesStorage();
                                messagesStorage.a.b(new ku6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 8));
                            } else if (bjc.a(Y1, requirementToContact)) {
                                kh7Var2.getMessagesStorage().m2(Y1, true);
                            }
                            z = true;
                        }
                        i17++;
                        z = z;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    kh7Var2.getNotificationCenter().k(rt7.l3, new Object[0]);
                    break;
                }
                break;
            case 21:
                kh7 kh7Var3 = (kh7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                lm6 lm6Var4 = kh7Var3.T;
                ArrayList arrayList11 = kh7Var3.y;
                if (longSparseIntArray != null) {
                    int i18 = 0;
                    z2 = false;
                    while (i18 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i18);
                        TLRPC.Dialog dialog = (TLRPC.Dialog) lm6Var4.f(keyAt);
                        int i19 = i2;
                        if (dialog == null) {
                            int i20 = 0;
                            while (true) {
                                if (i20 < arrayList11.size()) {
                                    if (((TLRPC.Dialog) arrayList11.get(i20)).id == keyAt) {
                                        lm6Var4.k(keyAt, (TLRPC.Dialog) arrayList11.get(i20));
                                        dialog = (TLRPC.Dialog) arrayList11.get(i20);
                                    } else {
                                        i20++;
                                    }
                                }
                            }
                        }
                        if (dialog == null) {
                            boolean z4 = e21.a;
                            kh7Var3.d0.put(keyAt, longSparseIntArray.valueAt(i18));
                        } else {
                            int i21 = dialog.unread_count;
                            int valueAt = longSparseIntArray.valueAt(i18);
                            dialog.unread_count = valueAt;
                            boolean z5 = e21.a;
                            if (i21 != 0) {
                                if (valueAt == 0) {
                                    kh7Var3.p2(keyAt, 0L, null);
                                    if (!z2) {
                                        z2 = kh7Var3.l0();
                                    }
                                }
                            } else if (!dialog.unread_mark && valueAt != 0) {
                                kh7Var3.p2(keyAt, 0L, null);
                                if (!z2) {
                                    z2 = kh7Var3.l0();
                                }
                            }
                        }
                        i18++;
                        i2 = i19;
                    }
                } else {
                    z2 = false;
                }
                int i22 = i2;
                if (longSparseIntArray2 != null) {
                    for (int i23 = 0; i23 < longSparseIntArray2.size(); i23++) {
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) lm6Var4.f(longSparseIntArray2.keyAt(i23));
                        if (dialog2 != null) {
                            dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i23);
                            if (kh7Var3.p0.contains(Long.valueOf(dialog2.id))) {
                                rt7 notificationCenter2 = kh7Var3.getNotificationCenter();
                                Long valueOf4 = Long.valueOf(dialog2.id);
                                Integer valueOf5 = Integer.valueOf(dialog2.unread_mentions_count);
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf4;
                                objArr[1] = 0L;
                                objArr[i22] = valueOf5;
                                notificationCenter2.k(96, objArr);
                            }
                            if (!z2) {
                                int i24 = 0;
                                while (true) {
                                    qg7[] qg7VarArr = kh7Var3.N;
                                    if (i24 < qg7VarArr.length) {
                                        qg7 qg7Var = qg7VarArr[i24];
                                        if (qg7Var == null || (qg7Var.g & 32) == 0) {
                                            i24++;
                                        } else {
                                            z2 = true;
                                        }
                                    }
                                }
                                if (!z2) {
                                    z2 = kh7Var3.l0();
                                }
                            }
                        }
                    }
                }
                if (z2) {
                    kh7Var3.i5(null);
                    kh7Var3.getNotificationCenter().k(3, new Object[0]);
                }
                kh7Var3.getNotificationCenter().k(i22, 256);
                if (longSparseIntArray != null) {
                    kh7Var3.getNotificationsController().J(longSparseIntArray);
                    break;
                }
                break;
            case 22:
                ((kh7) obj3).getNotificationCenter().k(rt7.O2, (kvb) obj2, (jvb) obj);
                break;
            case 23:
                kh7 kh7Var4 = (kh7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                kh7Var4.k4(updates.users, false);
                kh7Var4.d4(updates.chats, false);
                ((Runnable) obj).run();
                break;
            case 24:
                ((kh7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (qe7) obj);
                break;
            case 25:
                ((kh7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (oj3) obj);
                break;
            case 26:
                ((kh7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                break;
            case 27:
                kh7 kh7Var5 = (kh7) obj3;
                ArrayList arrayList12 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList12.isEmpty()) {
                    pl.e3(new wb7(kh7Var5, arrayList12, b2));
                }
                kh7Var5.getMessagesStorage().l1(updates_channeldifference.new_messages, true, false, false, kh7Var5.getDownloadController().l(), false, 0, 0L);
                break;
            case 28:
                kh7 kh7Var6 = (kh7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                kh7Var6.getMessagesStorage().Q1(chatFull, false);
                rt7 notificationCenter3 = kh7Var6.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter3.k(33, chatFull, 0, bool2, bool2);
                break;
            default:
                fh7 fh7Var = (fh7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList13 = (ArrayList) obj;
                ArrayList arrayList14 = fh7Var.c;
                if (tLObject6 instanceof TLRPC.TL_savedMusic) {
                    TLRPC.TL_savedMusic tL_savedMusic = (TLRPC.TL_savedMusic) tLObject6;
                    if (fh7Var.d <= 0 && arrayList14.size() == 1) {
                        if (((e97) arrayList14.get(0)).F0() == null || arrayList13.isEmpty() || ((e97) arrayList13.get(0)).F0() == null || ((e97) arrayList14.get(0)).F0().id != ((e97) arrayList13.get(0)).F0().id) {
                            arrayList14.clear();
                        } else {
                            arrayList13.remove(0);
                        }
                    }
                    fh7Var.d = tL_savedMusic.count;
                    arrayList14.addAll(arrayList13);
                    fh7Var.e = arrayList14.size() >= fh7Var.d;
                }
                fh7Var.f = false;
                rt7.f(fh7Var.a).k(rt7.X3, fh7Var);
                break;
        }
    }
}
