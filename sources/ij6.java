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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ij6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ij6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a9  */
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
        ry2 ry2Var = null;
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
                ak6 ak6Var = ((jj6) obj3).w;
                ak6Var.e = true;
                ak6 ak6Var2 = (ak6) LaunchActivity.M();
                if (ak6Var2 == null) {
                    i = ((e) ak6Var).currentAccount;
                    ak6Var2 = new ak6(i);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(ak6Var2);
                    }
                }
                ak6Var2.E1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
            case 1:
                zj6 zj6Var = (zj6) obj3;
                TLObject tLObject = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                wj6 wj6Var = zj6Var.a;
                if (tLObject != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject;
                    if (wj6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList2 = zj6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList2 != null) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (arrayList2.get(i7) == null || !((ry2) arrayList2.get(i7)).a.equals(upperCase)) {
                                        i7++;
                                    } else {
                                        ry2Var = (ry2) arrayList2.get(i7);
                                    }
                                }
                            }
                            if (ry2Var != null) {
                                wj6Var.setText(ry2Var.c);
                                zj6Var.F = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                lm6 lm6Var = (lm6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    lm6Var.getClass();
                    break;
                } else {
                    lm6 lm6Var2 = lm6Var.t0.a;
                    while (true) {
                        ArrayList arrayList3 = lm6Var2.k0;
                        if (i6 >= arrayList3.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList3.get(i6)).link.equals(tL_chatInviteExported.link)) {
                            dm6 k0 = lm6Var2.k0();
                            arrayList3.remove(i6);
                            lm6Var2.m0(k0);
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            case 3:
                qu6 qu6Var = (qu6) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                qu6Var.R.put(str2, tL_messages_stickerSet);
                qu6Var.S.k(tL_messages_stickerSet.set.id, str2);
                qu6Var.getNotificationCenter().k(62, str2);
                break;
            case 4:
                ((qu6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                break;
            case 5:
                qu6 qu6Var2 = (qu6) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                os6 os6Var = (os6) obj;
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    a77 a77Var = (a77) arrayList4.get(i8);
                    TLRPC.TL_message e0 = qu6Var2.getMessagesStorage().e0(a77Var.e1(), a77.B0(a77Var.k));
                    TLRPC.Message message = a77Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    a77Var.f6(false);
                }
                os6Var.run();
                break;
            case 6:
                qu6 qu6Var3 = (qu6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                th7 th7Var = (th7) obj;
                HashMap hashMap2 = qu6Var3.A1;
                ik6 ik6Var = qu6Var3.B1;
                ik6 ik6Var2 = qu6Var3.z1;
                if (arrayList5 != null) {
                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                        int intValue = ((Integer) arrayList5.get(i9)).intValue();
                        long j = intValue;
                        th7 th7Var2 = (th7) ik6Var.f(j);
                        if (th7Var2 != null) {
                            hashMap2.remove(th7Var2);
                            ArrayList arrayList6 = (ArrayList) ik6Var2.f(th7Var2.a);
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
                                    ik6Var2.l(th7Var2.a);
                                }
                            }
                            ik6Var.l(j);
                            qu6Var3.getNotificationCenter().k(70, null, th7Var2);
                        }
                    }
                    break;
                } else if (th7Var != null) {
                    hashMap2.remove(th7Var);
                    ik6Var2.l(th7Var.a);
                    qu6Var3.getNotificationCenter().k(70, null, th7Var);
                    break;
                }
                break;
            case 7:
                qu6 qu6Var4 = (qu6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject2 != null) {
                    boolean z3 = tLObject2 instanceof TL_account.TL_savedRingtoneConverted;
                    nq9 nq9Var = qu6Var4.A0;
                    if (z3) {
                        nq9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject2).document);
                        break;
                    } else {
                        nq9Var.a(document);
                        break;
                    }
                }
                break;
            case 8:
                int i11 = 3;
                qu6 qu6Var5 = (qu6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str3 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = qu6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = qu6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        qu6Var5.getMessagesStorage().b.beginTransaction();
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
                        qu6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = qu6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str3);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    hl.d3(new gs6(qu6Var5, str3, b3));
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 9:
                a27 a27Var = (a27) obj;
                qa3 qa3Var = ((hw6) obj3).c;
                yc9 f = ((pq5) obj2).f();
                ep epVar = qa3Var.d;
                d74 d74Var = qa3Var.h;
                d74Var.getClass();
                epVar.b = sq5.q(f);
                if (!f.isEmpty()) {
                    epVar.e = (a27) f.get(0);
                    a27Var.getClass();
                    epVar.f = a27Var;
                }
                if (((a27) epVar.d) == null) {
                    epVar.d = ep.e(d74Var, (sq5) epVar.b, (a27) epVar.e, (uvb) epVar.a);
                }
                epVar.s(d74Var.y0());
                break;
            case 10:
                d07 d07Var = (d07) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                rq6 rq6Var = d07Var.u;
                if (rq6Var != null) {
                    d07Var.t.p0(rq6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    d07Var.h.n0();
                    d07Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 11:
                a07 a07Var = (a07) obj3;
                cz6 cz6Var = (cz6) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                d07 d07Var2 = a07Var.b;
                if (d07Var2.h(cz6Var)) {
                    d07Var2.a(keyEvent, false, false);
                } else {
                    v07 v07Var = d07Var2.h;
                    w07 w07Var = cz6Var.a;
                    w07Var.getClass();
                    v07Var.getClass();
                    v07Var.g0(1, new h07(v07Var, (byte) 9), w07Var, true);
                }
                a07Var.a = null;
                break;
            case 12:
                d07 d07Var3 = (d07) obj3;
                dz6 dz6Var = (dz6) obj;
                if (!d07Var3.i()) {
                    d07Var3.t();
                    iye.b(d07Var3.t, dz6Var);
                    break;
                }
                break;
            case 13:
                Pair pair = (Pair) obj2;
                ((k27) obj3).b.i.N(((Integer) pair.first).intValue(), (a27) pair.second, (ak2) obj);
                break;
            case 14:
                Pair pair2 = (Pair) obj2;
                ((k27) obj3).b.i.i(((Integer) pair2.first).intValue(), (a27) pair2.second, (Exception) obj);
                break;
            case 15:
                x37 x37Var = (x37) obj3;
                String str4 = (String) obj2;
                TLObject tLObject3 = (TLObject) obj;
                x37Var.F0 = 0;
                if (str4.equals(x37Var.E0) && (tLObject3 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject3;
                    ArrayList arrayList7 = x37Var.B0;
                    int size4 = arrayList7 != null ? arrayList7.size() : 0;
                    x37Var.F("sticker_search_".concat(str4), tL_messages_stickers.stickers);
                    ArrayList arrayList8 = x37Var.B0;
                    int size5 = arrayList8 != null ? arrayList8.size() : 0;
                    if (!x37Var.p0 && (arrayList = x37Var.B0) != null && !arrayList.isEmpty()) {
                        x37Var.H();
                        x37Var.W.a(x37Var.K() > 0);
                        x37Var.p0 = true;
                    }
                    if (size4 != size5) {
                        x37Var.f();
                        break;
                    }
                }
                break;
            case 16:
                x37 x37Var2 = (x37) obj3;
                x37Var2.q0 = null;
                x37Var2.W((ik6) obj, (ArrayList) obj2, true);
                break;
            case 17:
                d87 d87Var = (d87) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                trb trbVar = d87Var.c;
                TextView textView = d87Var.f;
                TextView textView2 = d87Var.e;
                if (tL_error != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        textView2.setText(xd6.M0(2131746912, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        d87Var.F = true;
                        textView2.setText(xd6.M0(2131746916, null));
                        textView.setText(xd6.M0(2131746914, null));
                    } else {
                        textView2.setText(xd6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new e31(p11.a(d87Var.getContext()), trbVar).g0(tL_error, false);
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
                        str = (i17 == i15 && i16 == i18) ? xd6.a0(null, null, 2131746913, xd6.D0().o0().format(new Date(j2))) : (i17 + 1 == i15 && i16 == i18) ? xd6.a0(null, null, 2131746911, xd6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? xd6.a0(null, null, 2131746915, xd6.D0().p0().format(new Date(j2)), xd6.D0().o0().format(new Date(j2))) : xd6.a0(null, null, 2131746915, xd6.D0().B0().format(new Date(j2)), xd6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = d87Var.d.animate().alpha(1.0f);
                v43 v43Var = v43.h;
                tn8.t(alpha, v43Var, 320L);
                d87Var.h.animate().alpha(0.0f).setInterpolator(v43Var).setDuration(320L).start();
                if (d87Var.F) {
                    int i19 = xrb.i6;
                    hf0 Y = xrb.Y(xrb.v0(i19, trbVar), 6, 0);
                    rsb M = vsb.M(i19);
                    d87Var.setBackground(Y);
                    vsb.j(d87Var, Y, null, M, trbVar);
                    d87Var.setOnClickListener(new uc5(d87Var, (byte) 27));
                    break;
                } else {
                    d87Var.setBackground(null);
                    d87Var.setOnClickListener(null);
                    break;
                }
            case 18:
                ef7 ef7Var = (ef7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i20 = (int) jArr[1];
                ef7Var.getSendMessagesHelper().c0(i20);
                ef7Var.getSendMessagesHelper().h0(i20, false);
                lq7 notificationCenter = ef7Var.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i20);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                ef7Var.getNotificationCenter().k(22, Integer.valueOf(i20), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                break;
            case 19:
                ef7 ef7Var2 = (ef7) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                ik6 ik6Var3 = ef7Var2.T4;
                if (tLObject5 instanceof Vector) {
                    ArrayList<T> arrayList10 = ((Vector) tLObject5).objects;
                    z = false;
                    for (int i21 = 0; i21 < Math.min(arrayList9.size(), arrayList10.size()); i21++) {
                        long longValue = ((Long) arrayList9.get(i21)).longValue();
                        if (arrayList10.get(i21) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList10.get(i21);
                            if (!jfc.d((TL_account.RequirementToContact) ik6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    ik6Var3.l(longValue);
                                } else {
                                    ik6Var3.k(longValue, requirementToContact);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = ef7Var2.Y1(longValue);
                            if (Y1 == null) {
                                uh7 messagesStorage = ef7Var2.getMessagesStorage();
                                messagesStorage.a.c(new is6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 8));
                            } else if (jfc.a(Y1, requirementToContact)) {
                                ef7Var2.getMessagesStorage().l2(Y1, true);
                            }
                            z = true;
                        }
                    }
                } else {
                    z = false;
                }
                if (z) {
                    ef7Var2.getNotificationCenter().k(lq7.j3, new Object[0]);
                    break;
                }
                break;
            case 20:
                id[] idVarArr = (id[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar = (e) obj;
                id idVar = idVarArr[0];
                if (idVar != null) {
                    idVar.setOnCancelListener(new bo1(zArr, b3));
                    eVar.showDialog(idVarArr[0]);
                    break;
                }
                break;
            case 21:
                ef7 ef7Var3 = (ef7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                ik6 ik6Var4 = ef7Var3.R;
                ArrayList arrayList11 = ef7Var3.y;
                if (longSparseIntArray != null) {
                    int i22 = 0;
                    z2 = 0;
                    while (i22 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i22);
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) ik6Var4.f(keyAt);
                        if (dialog2 == null) {
                            int i23 = 0;
                            while (i23 < arrayList11.size()) {
                                i2 = i4;
                                i3 = i5;
                                if (((TLRPC.Dialog) arrayList11.get(i23)).id == keyAt) {
                                    ik6Var4.k(keyAt, (TLRPC.Dialog) arrayList11.get(i23));
                                    dialog2 = (TLRPC.Dialog) arrayList11.get(i23);
                                    dialog = dialog2;
                                    if (dialog != null) {
                                        boolean z4 = g11.a;
                                        ef7Var3.b0.put(keyAt, longSparseIntArray.valueAt(i22));
                                    } else {
                                        int i24 = dialog.unread_count;
                                        int valueAt = longSparseIntArray.valueAt(i22);
                                        dialog.unread_count = valueAt;
                                        boolean z5 = g11.a;
                                        if (i24 != 0) {
                                            if (valueAt == 0) {
                                                ef7Var3.p2(keyAt, 0L, null);
                                                if (z2 == 0) {
                                                    z2 = ef7Var3.l0();
                                                }
                                            }
                                        } else if (!dialog.unread_mark && valueAt != 0) {
                                            ef7Var3.p2(keyAt, 0L, null);
                                            if (z2 == 0) {
                                                z2 = ef7Var3.l0();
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
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) ik6Var4.f(longSparseIntArray2.keyAt(i27));
                        if (dialog3 != null) {
                            dialog3.unread_mentions_count = longSparseIntArray2.valueAt(i27);
                            if (ef7Var3.n0.contains(Long.valueOf(dialog3.id))) {
                                lq7 notificationCenter2 = ef7Var3.getNotificationCenter();
                                Long valueOf4 = Long.valueOf(dialog3.id);
                                Integer valueOf5 = Integer.valueOf(dialog3.unread_mentions_count);
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf4;
                                objArr[i26] = 0L;
                                objArr[i25] = valueOf5;
                                notificationCenter2.k(94, objArr);
                            }
                            if (z2 == 0) {
                                int i28 = 0;
                                while (true) {
                                    ke7[] ke7VarArr = ef7Var3.N;
                                    if (i28 < ke7VarArr.length) {
                                        ke7 ke7Var = ke7VarArr[i28];
                                        if (ke7Var == null || (ke7Var.g & 32) == 0) {
                                            i28++;
                                        } else {
                                            z2 = i26;
                                        }
                                    }
                                }
                                if (z2 == 0) {
                                    z2 = ef7Var3.l0();
                                }
                            }
                        }
                        i27++;
                        z2 = z2;
                    }
                }
                if (z2 != 0) {
                    ef7Var3.h5(null);
                    ef7Var3.getNotificationCenter().k(3, new Object[0]);
                }
                lq7 notificationCenter3 = ef7Var3.getNotificationCenter();
                Object[] objArr2 = new Object[i26];
                objArr2[0] = 256;
                notificationCenter3.k(i25, objArr2);
                if (longSparseIntArray != null) {
                    ef7Var3.getNotificationsController().J(longSparseIntArray);
                    break;
                }
                break;
            case 22:
                ((ef7) obj3).getNotificationCenter().k(lq7.M2, (wrb) obj2, (vrb) obj);
                break;
            case 23:
                ((ef7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (ic7) obj);
                break;
            case 24:
                ((ef7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (ci3) obj);
                break;
            case 25:
                ef7 ef7Var4 = (ef7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                ef7Var4.j4(updates.users, false);
                ef7Var4.c4(updates.chats, false);
                ((Runnable) obj).run();
                break;
            case 26:
                ef7 ef7Var5 = (ef7) obj3;
                ArrayList arrayList12 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList12.isEmpty()) {
                    hl.d3(new t97(ef7Var5, arrayList12, b2));
                }
                ef7Var5.getMessagesStorage().k1(updates_channeldifference.new_messages, true, false, false, ef7Var5.getDownloadController().l(), false, 0, 0L);
                break;
            case 27:
                ((ef7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                break;
            case 28:
                ef7 ef7Var6 = (ef7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                ef7Var6.getMessagesStorage().P1(chatFull, false);
                lq7 notificationCenter4 = ef7Var6.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter4.k(31, chatFull, 0, bool2, bool2);
                break;
            default:
                ze7 ze7Var = (ze7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList13 = (ArrayList) obj;
                ArrayList arrayList14 = ze7Var.c;
                if (tLObject6 instanceof TLRPC.TL_savedMusic) {
                    TLRPC.TL_savedMusic tL_savedMusic = (TLRPC.TL_savedMusic) tLObject6;
                    if (ze7Var.d <= 0 && arrayList14.size() == 1) {
                        if (((a77) arrayList14.get(0)).F0() == null || arrayList13.isEmpty() || ((a77) arrayList13.get(0)).F0() == null || ((a77) arrayList14.get(0)).F0().id != ((a77) arrayList13.get(0)).F0().id) {
                            arrayList14.clear();
                        } else {
                            arrayList13.remove(0);
                        }
                    }
                    ze7Var.d = tL_savedMusic.count;
                    arrayList14.addAll(arrayList13);
                    ze7Var.e = arrayList14.size() >= ze7Var.d;
                }
                ze7Var.f = false;
                lq7.f(ze7Var.a).k(lq7.V3, ze7Var);
                break;
        }
    }
}
