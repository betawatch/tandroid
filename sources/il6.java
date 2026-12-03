// default package

import android.util.Pair;
import android.util.SparseIntArray;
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
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class il6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ il6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d03 d03Var;
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        yg7 yg7Var;
        SparseIntArray sparseIntArray;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 4;
        int i = 2;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        int i2 = 0;
        int i3 = 0;
        switch (b) {
            case 0:
                ql6 ql6Var = (ql6) obj3;
                TLObject tLObject = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                nl6 nl6Var = ql6Var.a;
                if (tLObject != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject;
                    if (nl6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList2 = ql6Var.H;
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
                                nl6Var.setText(d03Var.c);
                                ql6Var.F = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                bo6 bo6Var = (bo6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    bo6Var.getClass();
                    break;
                } else {
                    bo6 bo6Var2 = bo6Var.t0.a;
                    while (true) {
                        ArrayList arrayList3 = bo6Var2.k0;
                        if (i2 >= arrayList3.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList3.get(i2)).link.equals(tL_chatInviteExported.link)) {
                            tn6 l0 = bo6Var2.l0();
                            arrayList3.remove(i2);
                            bo6Var2.n0(l0);
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            case 2:
                gw6 gw6Var = (gw6) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                gw6Var.R.put(str2, tL_messages_stickerSet);
                gw6Var.S.k(tL_messages_stickerSet.set.id, str2);
                gw6Var.getNotificationCenter().k(62, str2);
                break;
            case 3:
                ((gw6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                break;
            case 4:
                gw6 gw6Var2 = (gw6) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                eu6 eu6Var = (eu6) obj;
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    s87 s87Var = (s87) arrayList4.get(i5);
                    TLRPC.TL_message e0 = gw6Var2.getMessagesStorage().e0(s87Var.e1(), s87.B0(s87Var.k));
                    TLRPC.Message message = s87Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    s87Var.g6(false);
                }
                eu6Var.run();
                break;
            case 5:
                gw6 gw6Var3 = (gw6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                nj7 nj7Var = (nj7) obj;
                HashMap hashMap2 = gw6Var3.A1;
                zl6 zl6Var = gw6Var3.B1;
                zl6 zl6Var2 = gw6Var3.z1;
                if (arrayList5 != null) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        int intValue = ((Integer) arrayList5.get(i6)).intValue();
                        long j = intValue;
                        nj7 nj7Var2 = (nj7) zl6Var.f(j);
                        if (nj7Var2 != null) {
                            hashMap2.remove(nj7Var2);
                            ArrayList arrayList6 = (ArrayList) zl6Var2.f(nj7Var2.a);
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
                                    zl6Var2.l(nj7Var2.a);
                                }
                            }
                            zl6Var.l(j);
                            gw6Var3.getNotificationCenter().k(70, null, nj7Var2);
                        }
                    }
                    break;
                } else if (nj7Var != null) {
                    hashMap2.remove(nj7Var);
                    zl6Var2.l(nj7Var.a);
                    gw6Var3.getNotificationCenter().k(70, null, nj7Var);
                    break;
                }
                break;
            case 6:
                gw6 gw6Var4 = (gw6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject2 != null) {
                    boolean z3 = tLObject2 instanceof TL_account.TL_savedRingtoneConverted;
                    gs9 gs9Var = gw6Var4.A0;
                    if (z3) {
                        gs9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject2).document);
                        break;
                    } else {
                        gs9Var.a(document);
                        break;
                    }
                }
                break;
            case 7:
                int i8 = 3;
                gw6 gw6Var5 = (gw6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str3 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = gw6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = gw6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        gw6Var5.getMessagesStorage().b.beginTransaction();
                        int size = tL_emojiKeywordsDifference.keywords.size();
                        int i9 = 0;
                        while (i9 < size) {
                            TLRPC.EmojiKeyword emojiKeyword = tL_emojiKeywordsDifference.keywords.get(i9);
                            if (emojiKeyword instanceof TLRPC.TL_emojiKeyword) {
                                TLRPC.TL_emojiKeyword tL_emojiKeyword = (TLRPC.TL_emojiKeyword) emojiKeyword;
                                String lowerCase = tL_emojiKeyword.keyword.toLowerCase();
                                int size2 = tL_emojiKeyword.emoticons.size();
                                int i10 = 0;
                                while (i10 < size2) {
                                    executeFast.requery();
                                    executeFast.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(i8, tL_emojiKeyword.emoticons.get(i10));
                                    executeFast.step();
                                    i10++;
                                    i8 = 3;
                                }
                            } else if (emojiKeyword instanceof TLRPC.TL_emojiKeywordDeleted) {
                                TLRPC.TL_emojiKeywordDeleted tL_emojiKeywordDeleted = (TLRPC.TL_emojiKeywordDeleted) emojiKeyword;
                                String lowerCase2 = tL_emojiKeywordDeleted.keyword.toLowerCase();
                                int size3 = tL_emojiKeywordDeleted.emoticons.size();
                                for (int i11 = 0; i11 < size3; i11++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast2.bindString(2, lowerCase2);
                                    executeFast2.bindString(3, tL_emojiKeywordDeleted.emoticons.get(i11));
                                    executeFast2.step();
                                }
                            }
                            i9++;
                            i8 = 3;
                        }
                        gw6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = gw6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str3);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    ol.d3(new wt6(gw6Var5, str3, b3));
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 8:
                r37 r37Var = (r37) obj;
                dc3 dc3Var = ((wx6) obj3).c;
                se9 f = ((fs5) obj2).f();
                qp qpVar = dc3Var.d;
                t84 t84Var = dc3Var.h;
                t84Var.getClass();
                qpVar.b = is5.q(f);
                if (!f.isEmpty()) {
                    qpVar.e = (r37) f.get(0);
                    r37Var.getClass();
                    qpVar.f = r37Var;
                }
                if (((r37) qpVar.d) == null) {
                    qpVar.d = qp.e(t84Var, (is5) qpVar.b, (r37) qpVar.e, (txb) qpVar.a);
                }
                qpVar.s(t84Var.y0());
                break;
            case 9:
                u17 u17Var = (u17) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                hs6 hs6Var = u17Var.u;
                if (hs6Var != null) {
                    u17Var.t.p0(hs6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    u17Var.h.n0();
                    u17Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 10:
                r17 r17Var = (r17) obj3;
                t07 t07Var = (t07) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                u17 u17Var2 = r17Var.b;
                if (u17Var2.h(t07Var)) {
                    u17Var2.a(keyEvent, false, false);
                } else {
                    m27 m27Var = u17Var2.h;
                    n27 n27Var = t07Var.a;
                    n27Var.getClass();
                    m27Var.getClass();
                    m27Var.g0(1, new y17(m27Var, (byte) 9), n27Var, true);
                }
                r17Var.a = null;
                break;
            case 11:
                u17 u17Var3 = (u17) obj3;
                u07 u07Var = (u07) obj;
                if (!u17Var3.i()) {
                    u17Var3.t();
                    j0f.b(u17Var3.t, u07Var);
                    break;
                }
                break;
            case 12:
                Pair pair = (Pair) obj2;
                ((b47) obj3).b.i.N(((Integer) pair.first).intValue(), (r37) pair.second, (gl2) obj);
                break;
            case 13:
                Pair pair2 = (Pair) obj2;
                ((b47) obj3).b.i.h(((Integer) pair2.first).intValue(), (r37) pair2.second, (Exception) obj);
                break;
            case 14:
                o57 o57Var = (o57) obj3;
                String str4 = (String) obj;
                TLObject tLObject3 = (TLObject) obj2;
                o57Var.F0 = 0;
                if (str4.equals(o57Var.E0) && (tLObject3 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject3;
                    ArrayList arrayList7 = o57Var.B0;
                    int size4 = arrayList7 != null ? arrayList7.size() : 0;
                    o57Var.F("sticker_search_".concat(str4), tL_messages_stickers.stickers);
                    ArrayList arrayList8 = o57Var.B0;
                    int size5 = arrayList8 != null ? arrayList8.size() : 0;
                    if (!o57Var.p0 && (arrayList = o57Var.B0) != null && !arrayList.isEmpty()) {
                        o57Var.H();
                        o57Var.W.a(o57Var.K() > 0);
                        o57Var.p0 = true;
                    }
                    if (size4 != size5) {
                        o57Var.f();
                        break;
                    }
                }
                break;
            case 15:
                o57 o57Var2 = (o57) obj3;
                o57Var2.q0 = null;
                o57Var2.W((zl6) obj, (ArrayList) obj2, true);
                break;
            case 16:
                w97 w97Var = (w97) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject4 = (TLObject) obj2;
                rtb rtbVar = w97Var.c;
                TextView textView = w97Var.f;
                TextView textView2 = w97Var.e;
                if (tL_error != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        textView2.setText(of6.M0(2131746907, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        w97Var.F = true;
                        textView2.setText(of6.M0(2131746911, null));
                        textView.setText(of6.M0(2131746909, null));
                    } else {
                        textView2.setText(of6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new b41(m21.a(w97Var.getContext()), rtbVar).g0(tL_error, false);
                    }
                } else if (tLObject4 instanceof TLRPC.TL_outboxReadDate) {
                    long j2 = ((TLRPC.TL_outboxReadDate) tLObject4).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i12 = calendar.get(6);
                        int i13 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i14 = calendar.get(6);
                        int i15 = calendar.get(1);
                        str = (i14 == i12 && i13 == i15) ? of6.a0(null, null, 2131746908, of6.D0().o0().format(new Date(j2))) : (i14 + 1 == i12 && i13 == i15) ? of6.a0(null, null, 2131746906, of6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? of6.a0(null, null, 2131746910, of6.D0().p0().format(new Date(j2)), of6.D0().o0().format(new Date(j2))) : of6.a0(null, null, 2131746910, of6.D0().B0().format(new Date(j2)), of6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        ue4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = w97Var.d.animate().alpha(1.0f);
                j63 j63Var = j63.h;
                np8.t(alpha, j63Var, 320L);
                w97Var.h.animate().alpha(0.0f).setInterpolator(j63Var).setDuration(320L).start();
                if (w97Var.F) {
                    int i16 = wtb.i6;
                    eg0 Y = wtb.Y(wtb.v0(i16, rtbVar), 6, 0);
                    qub M = uub.M(i16);
                    w97Var.setBackground(Y);
                    uub.j(w97Var, Y, null, M, rtbVar);
                    w97Var.setOnClickListener(new me5(w97Var, (byte) 27));
                    break;
                } else {
                    w97Var.setBackground(null);
                    w97Var.setOnClickListener(null);
                    break;
                }
            case 17:
                yg7 yg7Var2 = (yg7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i17 = (int) jArr[1];
                yg7Var2.getSendMessagesHelper().c0(i17);
                yg7Var2.getSendMessagesHelper().h0(i17, false);
                ds7 notificationCenter = yg7Var2.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i17);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                yg7Var2.getNotificationCenter().k(22, Integer.valueOf(i17), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                break;
            case 18:
                yg7 yg7Var3 = (yg7) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                zl6 zl6Var3 = yg7Var3.T4;
                if (tLObject5 instanceof Vector) {
                    ArrayList<T> arrayList10 = ((Vector) tLObject5).objects;
                    int i18 = 0;
                    z = false;
                    while (i18 < Math.min(arrayList9.size(), arrayList10.size())) {
                        long longValue = ((Long) arrayList9.get(i18)).longValue();
                        if (arrayList10.get(i18) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList10.get(i18);
                            z = z;
                            if (!lhc.d((TL_account.RequirementToContact) zl6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    zl6Var3.l(longValue);
                                } else {
                                    zl6Var3.k(longValue, requirementToContact);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = yg7Var3.Y1(longValue);
                            if (Y1 == null) {
                                oj7 messagesStorage = yg7Var3.getMessagesStorage();
                                messagesStorage.a.c(new yt6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 8));
                            } else if (lhc.a(Y1, requirementToContact)) {
                                yg7Var3.getMessagesStorage().l2(Y1, true);
                            }
                            z = true;
                        }
                        i18++;
                        z = z;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    yg7Var3.getNotificationCenter().k(ds7.j3, new Object[0]);
                    break;
                }
                break;
            case 19:
                pd[] pdVarArr = (pd[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar = (e) obj;
                pd pdVar = pdVarArr[0];
                if (pdVar != null) {
                    pdVar.setOnCancelListener(new bp1(zArr, b3));
                    eVar.showDialog(pdVarArr[0]);
                    break;
                }
                break;
            case 20:
                yg7 yg7Var4 = (yg7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                zl6 zl6Var4 = yg7Var4.R;
                ArrayList arrayList11 = yg7Var4.y;
                if (longSparseIntArray != null) {
                    int i19 = 0;
                    z2 = false;
                    while (i19 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i19);
                        TLRPC.Dialog dialog = (TLRPC.Dialog) zl6Var4.f(keyAt);
                        int i20 = i;
                        if (dialog == null) {
                            int i21 = 0;
                            while (true) {
                                if (i21 < arrayList11.size()) {
                                    if (((TLRPC.Dialog) arrayList11.get(i21)).id == keyAt) {
                                        zl6Var4.k(keyAt, (TLRPC.Dialog) arrayList11.get(i21));
                                        dialog = (TLRPC.Dialog) arrayList11.get(i21);
                                    } else {
                                        i21++;
                                    }
                                }
                            }
                        }
                        if (dialog == null) {
                            boolean z4 = d21.a;
                            yg7Var4.b0.put(keyAt, longSparseIntArray.valueAt(i19));
                        } else {
                            int i22 = dialog.unread_count;
                            int valueAt = longSparseIntArray.valueAt(i19);
                            dialog.unread_count = valueAt;
                            boolean z5 = d21.a;
                            if (i22 == 0) {
                                yg7Var = yg7Var4;
                                if (!dialog.unread_mark && valueAt != 0) {
                                    yg7Var.p2(keyAt, 0L, null);
                                    yg7Var4 = yg7Var;
                                    if (!z2) {
                                        z2 = yg7Var4.l0();
                                    }
                                }
                                yg7Var4 = yg7Var;
                            } else if (valueAt == 0) {
                                yg7Var = yg7Var4;
                                yg7Var.p2(keyAt, 0L, null);
                                if (!z2) {
                                    z2 = yg7Var.l0();
                                }
                                yg7Var4 = yg7Var;
                            }
                        }
                        i19++;
                        i = i20;
                    }
                } else {
                    z2 = false;
                }
                int i23 = i;
                if (longSparseIntArray2 != null) {
                    for (int i24 = 0; i24 < longSparseIntArray2.size(); i24++) {
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) zl6Var4.f(longSparseIntArray2.keyAt(i24));
                        if (dialog2 != null) {
                            dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i24);
                            if (yg7Var4.n0.contains(Long.valueOf(dialog2.id))) {
                                ds7 notificationCenter2 = yg7Var4.getNotificationCenter();
                                Long valueOf4 = Long.valueOf(dialog2.id);
                                Integer valueOf5 = Integer.valueOf(dialog2.unread_mentions_count);
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf4;
                                objArr[1] = 0L;
                                objArr[i23] = valueOf5;
                                notificationCenter2.k(94, objArr);
                            }
                            if (!z2) {
                                int i25 = 0;
                                while (true) {
                                    eg7[] eg7VarArr = yg7Var4.N;
                                    if (i25 < eg7VarArr.length) {
                                        eg7 eg7Var = eg7VarArr[i25];
                                        if (eg7Var == null || (eg7Var.g & 32) == 0) {
                                            i25++;
                                        } else {
                                            z2 = true;
                                        }
                                    }
                                }
                                if (!z2) {
                                    z2 = yg7Var4.l0();
                                }
                            }
                        }
                    }
                }
                if (z2) {
                    yg7Var4.g5(null);
                    yg7Var4.getNotificationCenter().k(3, new Object[0]);
                }
                yg7Var4.getNotificationCenter().k(i23, 256);
                if (longSparseIntArray != null) {
                    yg7Var4.getNotificationsController().J(longSparseIntArray);
                    break;
                }
                break;
            case 21:
                ((yg7) obj3).getNotificationCenter().k(ds7.M2, (vtb) obj2, (utb) obj);
                break;
            case 22:
                ((yg7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (be7) obj);
                break;
            case 23:
                ((yg7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (oj3) obj);
                break;
            case 24:
                yg7 yg7Var5 = (yg7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                yg7Var5.i4(updates.users, false);
                yg7Var5.b4(updates.chats, false);
                ((Runnable) obj).run();
                break;
            case 25:
                yg7 yg7Var6 = (yg7) obj3;
                ArrayList arrayList12 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList12.isEmpty()) {
                    ol.d3(new mb7(yg7Var6, arrayList12, b2));
                }
                yg7Var6.getMessagesStorage().k1(updates_channeldifference.new_messages, true, false, false, yg7Var6.getDownloadController().l(), false, 0, 0L);
                break;
            case 26:
                ((yg7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                break;
            case 27:
                yg7 yg7Var7 = (yg7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                yg7Var7.getMessagesStorage().P1(chatFull, false);
                ds7 notificationCenter3 = yg7Var7.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter3.k(31, chatFull, 0, bool2, bool2);
                break;
            case 28:
                tg7 tg7Var = (tg7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList13 = (ArrayList) obj;
                ArrayList arrayList14 = tg7Var.c;
                if (tLObject6 instanceof TLRPC.TL_savedMusic) {
                    TLRPC.TL_savedMusic tL_savedMusic = (TLRPC.TL_savedMusic) tLObject6;
                    if (tg7Var.d <= 0 && arrayList14.size() == 1) {
                        if (((s87) arrayList14.get(0)).F0() == null || arrayList13.isEmpty() || ((s87) arrayList13.get(0)).F0() == null || ((s87) arrayList14.get(0)).F0().id != ((s87) arrayList13.get(0)).F0().id) {
                            arrayList14.clear();
                        } else {
                            arrayList13.remove(0);
                        }
                    }
                    tg7Var.d = tL_savedMusic.count;
                    arrayList14.addAll(arrayList13);
                    tg7Var.e = arrayList14.size() >= tg7Var.d;
                }
                tg7Var.f = false;
                ds7.f(tg7Var.a).k(ds7.V3, tg7Var);
                break;
            default:
                oj7 oj7Var = (oj7) obj3;
                ArrayList arrayList15 = (ArrayList) obj2;
                ob7 ob7Var = (ob7) obj;
                oj7Var.getClass();
                int size6 = arrayList15.size();
                while (i3 < size6) {
                    Object obj4 = arrayList15.get(i3);
                    i3++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage = (TL_ephemeral.EphemeralMessage) obj4;
                    long n = uh3.n(ephemeralMessage.peer_id);
                    long n2 = uh3.n(ephemeralMessage.from_id);
                    int i26 = ephemeralMessage.anchor_msg_id;
                    zo3 zo3Var = oj7Var.o0;
                    int i27 = ephemeralMessage.id;
                    zl6 zl6Var5 = (zl6) zo3Var.b;
                    SparseIntArray sparseIntArray2 = (SparseIntArray) zl6Var5.f(n);
                    if (sparseIntArray2 == null) {
                        sparseIntArray = new SparseIntArray();
                        zl6Var5.k(n, sparseIntArray);
                    } else {
                        sparseIntArray = sparseIntArray2;
                    }
                    sparseIntArray.put(i26, i27);
                    TLRPC.Message c0 = oj7Var.c0(n, i26);
                    if (c0 != null) {
                        ephemeralMessage.peer_id = c0.peer_id;
                        ephemeralMessage.from_id = c0.from_id;
                        ephemeralMessage.out = c0.out;
                        if (n2 > 0) {
                            ephemeralMessage.via_bot_id = n2;
                        }
                    }
                }
                oj7Var.h1(arrayList15, true);
                ob7Var.run();
                break;
        }
    }

    public /* synthetic */ il6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
