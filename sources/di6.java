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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class di6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ di6(Object obj, Object obj2, Object obj3, byte b) {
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
        py2 py2Var = null;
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
                vi6 vi6Var = ((ei6) obj3).w;
                vi6Var.e = true;
                vi6 vi6Var2 = (vi6) LaunchActivity.M();
                if (vi6Var2 == null) {
                    i = ((e) vi6Var).currentAccount;
                    vi6Var2 = new vi6(i);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(vi6Var2);
                    }
                }
                vi6Var2.E1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
            case 1:
                ui6 ui6Var = (ui6) obj3;
                TLObject tLObject = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                ri6 ri6Var = ui6Var.a;
                if (tLObject != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject;
                    if (ri6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList2 = ui6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList2 != null) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (arrayList2.get(i7) == null || !((py2) arrayList2.get(i7)).a.equals(upperCase)) {
                                        i7++;
                                    } else {
                                        py2Var = (py2) arrayList2.get(i7);
                                    }
                                }
                            }
                            if (py2Var != null) {
                                ri6Var.setText(py2Var.c);
                                ui6Var.F = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                hl6 hl6Var = (hl6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    hl6Var.getClass();
                    break;
                } else {
                    hl6 hl6Var2 = hl6Var.t0.a;
                    while (true) {
                        ArrayList arrayList3 = hl6Var2.k0;
                        if (i6 >= arrayList3.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList3.get(i6)).link.equals(tL_chatInviteExported.link)) {
                            zk6 j0 = hl6Var2.j0();
                            arrayList3.remove(i6);
                            hl6Var2.l0(j0);
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            case 3:
                ot6 ot6Var = (ot6) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ot6Var.R.put(str2, tL_messages_stickerSet);
                ot6Var.S.k(tL_messages_stickerSet.set.id, str2);
                ot6Var.getNotificationCenter().k(62, str2);
                break;
            case 4:
                ((ot6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                break;
            case 5:
                ot6 ot6Var2 = (ot6) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                lr6 lr6Var = (lr6) obj;
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    y57 y57Var = (y57) arrayList4.get(i8);
                    TLRPC.TL_message e0 = ot6Var2.getMessagesStorage().e0(y57Var.e1(), y57.B0(y57Var.k));
                    TLRPC.Message message = y57Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    y57Var.f6(false);
                }
                lr6Var.run();
                break;
            case 6:
                ot6 ot6Var3 = (ot6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                qg7 qg7Var = (qg7) obj;
                HashMap hashMap2 = ot6Var3.A1;
                ej6 ej6Var = ot6Var3.B1;
                ej6 ej6Var2 = ot6Var3.z1;
                if (arrayList5 != null) {
                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                        int intValue = ((Integer) arrayList5.get(i9)).intValue();
                        long j = intValue;
                        qg7 qg7Var2 = (qg7) ej6Var.f(j);
                        if (qg7Var2 != null) {
                            hashMap2.remove(qg7Var2);
                            ArrayList arrayList6 = (ArrayList) ej6Var2.f(qg7Var2.a);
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
                                    ej6Var2.l(qg7Var2.a);
                                }
                            }
                            ej6Var.l(j);
                            ot6Var3.getNotificationCenter().k(70, null, qg7Var2);
                        }
                    }
                    break;
                } else if (qg7Var != null) {
                    hashMap2.remove(qg7Var);
                    ej6Var2.l(qg7Var.a);
                    ot6Var3.getNotificationCenter().k(70, null, qg7Var);
                    break;
                }
                break;
            case 7:
                ot6 ot6Var4 = (ot6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject2 != null) {
                    boolean z3 = tLObject2 instanceof TL_account.TL_savedRingtoneConverted;
                    gp9 gp9Var = ot6Var4.A0;
                    if (z3) {
                        gp9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject2).document);
                        break;
                    } else {
                        gp9Var.a(document);
                        break;
                    }
                }
                break;
            case 8:
                int i11 = 3;
                ot6 ot6Var5 = (ot6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str3 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = ot6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = ot6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        ot6Var5.getMessagesStorage().b.beginTransaction();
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
                        ot6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = ot6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str3);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    gl.d3(new dr6(ot6Var5, str3, b3));
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 9:
                z07 z07Var = (z07) obj;
                na3 na3Var = ((ev6) obj3).c;
                rb9 f = ((lp5) obj2).f();
                ep epVar = na3Var.d;
                b74 b74Var = na3Var.h;
                b74Var.getClass();
                epVar.b = op5.q(f);
                if (!f.isEmpty()) {
                    epVar.e = (z07) f.get(0);
                    z07Var.getClass();
                    epVar.f = z07Var;
                }
                if (((z07) epVar.d) == null) {
                    epVar.d = ep.e(b74Var, (op5) epVar.b, (z07) epVar.e, (nub) epVar.a);
                }
                epVar.q(b74Var.y0());
                break;
            case 10:
                cz6 cz6Var = (cz6) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                op6 op6Var = cz6Var.u;
                if (op6Var != null) {
                    cz6Var.t.p0(op6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    cz6Var.h.n0();
                    cz6Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 11:
                zy6 zy6Var = (zy6) obj3;
                by6 by6Var = (by6) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                cz6 cz6Var2 = zy6Var.b;
                if (cz6Var2.h(by6Var)) {
                    cz6Var2.a(keyEvent, false, false);
                } else {
                    uz6 uz6Var = cz6Var2.h;
                    vz6 vz6Var = by6Var.a;
                    vz6Var.getClass();
                    uz6Var.getClass();
                    uz6Var.g0(1, new gz6(uz6Var, (byte) 9), vz6Var, true);
                }
                zy6Var.a = null;
                break;
            case 12:
                cz6 cz6Var3 = (cz6) obj3;
                cy6 cy6Var = (cy6) obj;
                if (!cz6Var3.i()) {
                    cz6Var3.t();
                    lwe.b(cz6Var3.t, cy6Var);
                    break;
                }
                break;
            case 13:
                Pair pair = (Pair) obj2;
                ((j17) obj3).b.i.N(((Integer) pair.first).intValue(), (z07) pair.second, (zj2) obj);
                break;
            case 14:
                Pair pair2 = (Pair) obj2;
                ((j17) obj3).b.i.i(((Integer) pair2.first).intValue(), (z07) pair2.second, (Exception) obj);
                break;
            case 15:
                v27 v27Var = (v27) obj3;
                String str4 = (String) obj2;
                TLObject tLObject3 = (TLObject) obj;
                v27Var.F0 = 0;
                if (str4.equals(v27Var.E0) && (tLObject3 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject3;
                    ArrayList arrayList7 = v27Var.B0;
                    int size4 = arrayList7 != null ? arrayList7.size() : 0;
                    v27Var.F("sticker_search_".concat(str4), tL_messages_stickers.stickers);
                    ArrayList arrayList8 = v27Var.B0;
                    int size5 = arrayList8 != null ? arrayList8.size() : 0;
                    if (!v27Var.p0 && (arrayList = v27Var.B0) != null && !arrayList.isEmpty()) {
                        v27Var.H();
                        v27Var.W.a(v27Var.K() > 0);
                        v27Var.p0 = true;
                    }
                    if (size4 != size5) {
                        v27Var.f();
                        break;
                    }
                }
                break;
            case 16:
                v27 v27Var2 = (v27) obj3;
                v27Var2.q0 = null;
                v27Var2.W((ej6) obj, (ArrayList) obj2, true);
                break;
            case 17:
                b77 b77Var = (b77) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                kqb kqbVar = b77Var.c;
                TextView textView = b77Var.f;
                TextView textView2 = b77Var.e;
                if (tL_error != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        textView2.setText(sc6.M0(2131746912, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        b77Var.F = true;
                        textView2.setText(sc6.M0(2131746916, null));
                        textView.setText(sc6.M0(2131746914, null));
                    } else {
                        textView2.setText(sc6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new e31(p11.a(b77Var.getContext()), kqbVar).g0(tL_error, false);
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
                        str = (i17 == i15 && i16 == i18) ? sc6.a0(null, null, 2131746913, sc6.D0().o0().format(new Date(j2))) : (i17 + 1 == i15 && i16 == i18) ? sc6.a0(null, null, 2131746911, sc6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? sc6.a0(null, null, 2131746915, sc6.D0().p0().format(new Date(j2)), sc6.D0().o0().format(new Date(j2))) : sc6.a0(null, null, 2131746915, sc6.D0().B0().format(new Date(j2)), sc6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = b77Var.d.animate().alpha(1.0f);
                t43 t43Var = t43.h;
                km8.t(alpha, t43Var, 320L);
                b77Var.h.animate().alpha(0.0f).setInterpolator(t43Var).setDuration(320L).start();
                if (b77Var.F) {
                    int i19 = pqb.i6;
                    hf0 Y = pqb.Y(pqb.v0(i19, kqbVar), 6, 0);
                    jrb M = nrb.M(i19);
                    b77Var.setBackground(Y);
                    nrb.j(b77Var, Y, null, M, kqbVar);
                    b77Var.setOnClickListener(new qb5(b77Var, (byte) 27));
                    break;
                } else {
                    b77Var.setBackground(null);
                    b77Var.setOnClickListener(null);
                    break;
                }
            case 18:
                ce7 ce7Var = (ce7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i20 = (int) jArr[1];
                ce7Var.getSendMessagesHelper().c0(i20);
                ce7Var.getSendMessagesHelper().h0(i20, false);
                ep7 notificationCenter = ce7Var.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i20);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                ce7Var.getNotificationCenter().k(22, Integer.valueOf(i20), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                break;
            case 19:
                ce7 ce7Var2 = (ce7) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                ej6 ej6Var3 = ce7Var2.T4;
                if (tLObject5 instanceof Vector) {
                    ArrayList<T> arrayList10 = ((Vector) tLObject5).objects;
                    z = false;
                    for (int i21 = 0; i21 < Math.min(arrayList9.size(), arrayList10.size()); i21++) {
                        long longValue = ((Long) arrayList9.get(i21)).longValue();
                        if (arrayList10.get(i21) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList10.get(i21);
                            if (!cec.d((TL_account.RequirementToContact) ej6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    ej6Var3.l(longValue);
                                } else {
                                    ej6Var3.k(longValue, requirementToContact);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = ce7Var2.Y1(longValue);
                            if (Y1 == null) {
                                rg7 messagesStorage = ce7Var2.getMessagesStorage();
                                messagesStorage.a.c(new fr6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 8));
                            } else if (cec.a(Y1, requirementToContact)) {
                                ce7Var2.getMessagesStorage().l2(Y1, true);
                            }
                            z = true;
                        }
                    }
                } else {
                    z = false;
                }
                if (z) {
                    ce7Var2.getNotificationCenter().k(ep7.k3, new Object[0]);
                    break;
                }
                break;
            case 20:
                hd[] hdVarArr = (hd[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar = (e) obj;
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new bo1(zArr, b3));
                    eVar.showDialog(hdVarArr[0]);
                    break;
                }
                break;
            case 21:
                ce7 ce7Var3 = (ce7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                ej6 ej6Var4 = ce7Var3.R;
                ArrayList arrayList11 = ce7Var3.y;
                if (longSparseIntArray != null) {
                    int i22 = 0;
                    z2 = 0;
                    while (i22 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i22);
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) ej6Var4.f(keyAt);
                        if (dialog2 == null) {
                            int i23 = 0;
                            while (i23 < arrayList11.size()) {
                                i2 = i4;
                                i3 = i5;
                                if (((TLRPC.Dialog) arrayList11.get(i23)).id == keyAt) {
                                    ej6Var4.k(keyAt, (TLRPC.Dialog) arrayList11.get(i23));
                                    dialog2 = (TLRPC.Dialog) arrayList11.get(i23);
                                    dialog = dialog2;
                                    if (dialog != null) {
                                        boolean z4 = g11.a;
                                        ce7Var3.b0.put(keyAt, longSparseIntArray.valueAt(i22));
                                    } else {
                                        int i24 = dialog.unread_count;
                                        int valueAt = longSparseIntArray.valueAt(i22);
                                        dialog.unread_count = valueAt;
                                        boolean z5 = g11.a;
                                        if (i24 != 0) {
                                            if (valueAt == 0) {
                                                ce7Var3.p2(keyAt, 0L, null);
                                                if (z2 == 0) {
                                                    z2 = ce7Var3.l0();
                                                }
                                            }
                                        } else if (!dialog.unread_mark && valueAt != 0) {
                                            ce7Var3.p2(keyAt, 0L, null);
                                            if (z2 == 0) {
                                                z2 = ce7Var3.l0();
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
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) ej6Var4.f(longSparseIntArray2.keyAt(i27));
                        if (dialog3 != null) {
                            dialog3.unread_mentions_count = longSparseIntArray2.valueAt(i27);
                            if (ce7Var3.n0.contains(Long.valueOf(dialog3.id))) {
                                ep7 notificationCenter2 = ce7Var3.getNotificationCenter();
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
                                    id7[] id7VarArr = ce7Var3.N;
                                    if (i28 < id7VarArr.length) {
                                        id7 id7Var = id7VarArr[i28];
                                        if (id7Var == null || (id7Var.g & 32) == 0) {
                                            i28++;
                                        } else {
                                            z2 = i26;
                                        }
                                    }
                                }
                                if (z2 == 0) {
                                    z2 = ce7Var3.l0();
                                }
                            }
                        }
                        i27++;
                        z2 = z2;
                    }
                }
                if (z2 != 0) {
                    ce7Var3.h5(null);
                    ce7Var3.getNotificationCenter().k(3, new Object[0]);
                }
                ep7 notificationCenter3 = ce7Var3.getNotificationCenter();
                Object[] objArr2 = new Object[i26];
                objArr2[0] = 256;
                notificationCenter3.k(i25, objArr2);
                if (longSparseIntArray != null) {
                    ce7Var3.getNotificationsController().J(longSparseIntArray);
                    break;
                }
                break;
            case 22:
                ((ce7) obj3).getNotificationCenter().k(ep7.N2, (oqb) obj2, (nqb) obj);
                break;
            case 23:
                ((ce7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (gb7) obj);
                break;
            case 24:
                ((ce7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (zh3) obj);
                break;
            case 25:
                ce7 ce7Var4 = (ce7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                ce7Var4.j4(updates.users, false);
                ce7Var4.c4(updates.chats, false);
                ((Runnable) obj).run();
                break;
            case 26:
                ce7 ce7Var5 = (ce7) obj3;
                ArrayList arrayList12 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList12.isEmpty()) {
                    gl.d3(new r87(ce7Var5, arrayList12, b2));
                }
                ce7Var5.getMessagesStorage().k1(updates_channeldifference.new_messages, true, false, false, ce7Var5.getDownloadController().l(), false, 0, 0L);
                break;
            case 27:
                ((ce7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                break;
            case 28:
                ce7 ce7Var6 = (ce7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                ce7Var6.getMessagesStorage().P1(chatFull, false);
                ep7 notificationCenter4 = ce7Var6.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter4.k(31, chatFull, 0, bool2, bool2);
                break;
            default:
                xd7 xd7Var = (xd7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList13 = (ArrayList) obj;
                ArrayList arrayList14 = xd7Var.c;
                if (tLObject6 instanceof TLRPC.TL_savedMusic) {
                    TLRPC.TL_savedMusic tL_savedMusic = (TLRPC.TL_savedMusic) tLObject6;
                    if (xd7Var.d <= 0 && arrayList14.size() == 1) {
                        if (((y57) arrayList14.get(0)).F0() == null || arrayList13.isEmpty() || ((y57) arrayList13.get(0)).F0() == null || ((y57) arrayList14.get(0)).F0().id != ((y57) arrayList13.get(0)).F0().id) {
                            arrayList14.clear();
                        } else {
                            arrayList13.remove(0);
                        }
                    }
                    xd7Var.d = tL_savedMusic.count;
                    arrayList14.addAll(arrayList13);
                    xd7Var.e = arrayList14.size() >= xd7Var.d;
                }
                xd7Var.f = false;
                ep7.f(xd7Var.a).k(ep7.W3, xd7Var);
                break;
        }
    }
}
