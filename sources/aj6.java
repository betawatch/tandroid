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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class aj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ aj6(Object obj, Object obj2, Object obj3, byte b) {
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
        mz2 mz2Var = null;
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
                rj6 rj6Var = ((bj6) obj3).w;
                rj6Var.e = true;
                rj6 rj6Var2 = (rj6) LaunchActivity.M();
                if (rj6Var2 == null) {
                    i = ((e) rj6Var).currentAccount;
                    rj6Var2 = new rj6(i);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(rj6Var2);
                    }
                }
                rj6Var2.F1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
            case 1:
                qj6 qj6Var = (qj6) obj3;
                TLObject tLObject = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                oj6 oj6Var = qj6Var.a;
                if (tLObject != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject;
                    if (oj6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList2 = qj6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList2 != null) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (arrayList2.get(i7) == null || !((mz2) arrayList2.get(i7)).a.equals(upperCase)) {
                                        i7++;
                                    } else {
                                        mz2Var = (mz2) arrayList2.get(i7);
                                    }
                                }
                            }
                            if (mz2Var != null) {
                                oj6Var.setText(mz2Var.c);
                                qj6Var.F = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                cm6 cm6Var = (cm6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    cm6Var.getClass();
                    break;
                } else {
                    cm6 cm6Var2 = cm6Var.t0.a;
                    while (true) {
                        ArrayList arrayList3 = cm6Var2.k0;
                        if (i6 >= arrayList3.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList3.get(i6)).link.equals(tL_chatInviteExported.link)) {
                            ul6 l0 = cm6Var2.l0();
                            arrayList3.remove(i6);
                            cm6Var2.n0(l0);
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            case 3:
                iu6 iu6Var = (iu6) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                iu6Var.R.put(str2, tL_messages_stickerSet);
                iu6Var.S.k(tL_messages_stickerSet.set.id, str2);
                iu6Var.getNotificationCenter().k(62, str2);
                break;
            case 4:
                ((iu6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                break;
            case 5:
                iu6 iu6Var2 = (iu6) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                gs6 gs6Var = (gs6) obj;
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    s67 s67Var = (s67) arrayList4.get(i8);
                    TLRPC.TL_message e0 = iu6Var2.getMessagesStorage().e0(s67Var.e1(), s67.B0(s67Var.k));
                    TLRPC.Message message = s67Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    s67Var.f6(false);
                }
                gs6Var.run();
                break;
            case 6:
                iu6 iu6Var3 = (iu6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                mh7 mh7Var = (mh7) obj;
                HashMap hashMap2 = iu6Var3.A1;
                zj6 zj6Var = iu6Var3.B1;
                zj6 zj6Var2 = iu6Var3.z1;
                if (arrayList5 != null) {
                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                        int intValue = ((Integer) arrayList5.get(i9)).intValue();
                        long j = intValue;
                        mh7 mh7Var2 = (mh7) zj6Var.f(j);
                        if (mh7Var2 != null) {
                            hashMap2.remove(mh7Var2);
                            ArrayList arrayList6 = (ArrayList) zj6Var2.f(mh7Var2.a);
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
                                    zj6Var2.l(mh7Var2.a);
                                }
                            }
                            zj6Var.l(j);
                            iu6Var3.getNotificationCenter().k(70, null, mh7Var2);
                        }
                    }
                    break;
                } else if (mh7Var != null) {
                    hashMap2.remove(mh7Var);
                    zj6Var2.l(mh7Var.a);
                    iu6Var3.getNotificationCenter().k(70, null, mh7Var);
                    break;
                }
                break;
            case 7:
                iu6 iu6Var4 = (iu6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject2 != null) {
                    boolean z3 = tLObject2 instanceof TL_account.TL_savedRingtoneConverted;
                    qp9 qp9Var = iu6Var4.A0;
                    if (z3) {
                        qp9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject2).document);
                        break;
                    } else {
                        qp9Var.a(document);
                        break;
                    }
                }
                break;
            case 8:
                int i11 = 3;
                iu6 iu6Var5 = (iu6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str3 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = iu6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = iu6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        iu6Var5.getMessagesStorage().b.beginTransaction();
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
                        iu6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = iu6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str3);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    hm.c3(new yr6(iu6Var5, str3, b3));
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 9:
                s17 s17Var = (s17) obj;
                mb3 mb3Var = ((yv6) obj3).c;
                bc9 f = ((hq5) obj2).f();
                eq eqVar = mb3Var.d;
                v74 v74Var = mb3Var.h;
                v74Var.getClass();
                eqVar.b = kq5.q(f);
                if (!f.isEmpty()) {
                    eqVar.e = (s17) f.get(0);
                    s17Var.getClass();
                    eqVar.f = s17Var;
                }
                if (((s17) eqVar.d) == null) {
                    eqVar.d = eq.e(v74Var, (kq5) eqVar.b, (s17) eqVar.e, (zub) eqVar.a);
                }
                eqVar.s(v74Var.y0());
                break;
            case 10:
                vz6 vz6Var = (vz6) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                iq6 iq6Var = vz6Var.u;
                if (iq6Var != null) {
                    vz6Var.t.p0(iq6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    vz6Var.h.n0();
                    vz6Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 11:
                sz6 sz6Var = (sz6) obj3;
                uy6 uy6Var = (uy6) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                vz6 vz6Var2 = sz6Var.b;
                if (vz6Var2.h(uy6Var)) {
                    vz6Var2.a(keyEvent, false, false);
                } else {
                    n07 n07Var = vz6Var2.h;
                    o07 o07Var = uy6Var.a;
                    o07Var.getClass();
                    n07Var.getClass();
                    n07Var.g0(1, new zz6(n07Var, (byte) 9), o07Var, true);
                }
                sz6Var.a = null;
                break;
            case 12:
                vz6 vz6Var3 = (vz6) obj3;
                vy6 vy6Var = (vy6) obj;
                if (!vz6Var3.i()) {
                    vz6Var3.t();
                    axe.b(vz6Var3.t, vy6Var);
                    break;
                }
                break;
            case 13:
                Pair pair = (Pair) obj2;
                ((c27) obj3).b.i.N(((Integer) pair.first).intValue(), (s17) pair.second, (yk2) obj);
                break;
            case 14:
                Pair pair2 = (Pair) obj2;
                ((c27) obj3).b.i.i(((Integer) pair2.first).intValue(), (s17) pair2.second, (Exception) obj);
                break;
            case 15:
                p37 p37Var = (p37) obj3;
                String str4 = (String) obj2;
                TLObject tLObject3 = (TLObject) obj;
                p37Var.F0 = 0;
                if (str4.equals(p37Var.E0) && (tLObject3 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject3;
                    ArrayList arrayList7 = p37Var.B0;
                    int size4 = arrayList7 != null ? arrayList7.size() : 0;
                    p37Var.F("sticker_search_".concat(str4), tL_messages_stickers.stickers);
                    ArrayList arrayList8 = p37Var.B0;
                    int size5 = arrayList8 != null ? arrayList8.size() : 0;
                    if (!p37Var.p0 && (arrayList = p37Var.B0) != null && !arrayList.isEmpty()) {
                        p37Var.H();
                        p37Var.W.a(p37Var.K() > 0);
                        p37Var.p0 = true;
                    }
                    if (size4 != size5) {
                        p37Var.f();
                        break;
                    }
                }
                break;
            case 16:
                p37 p37Var2 = (p37) obj3;
                p37Var2.q0 = null;
                p37Var2.W((zj6) obj, (ArrayList) obj2, true);
                break;
            case 17:
                v77 v77Var = (v77) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                wqb wqbVar = v77Var.c;
                TextView textView = v77Var.f;
                TextView textView2 = v77Var.e;
                if (tL_error != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        textView2.setText(nd6.M0(2131746888, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        v77Var.F = true;
                        textView2.setText(nd6.M0(2131746892, null));
                        textView.setText(nd6.M0(2131746890, null));
                    } else {
                        textView2.setText(nd6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new d41(o21.a(v77Var.getContext()), wqbVar).g0(tL_error, false);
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
                        str = (i17 == i15 && i16 == i18) ? nd6.a0(null, null, 2131746889, nd6.D0().o0().format(new Date(j2))) : (i17 + 1 == i15 && i16 == i18) ? nd6.a0(null, null, 2131746887, nd6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? nd6.a0(null, null, 2131746891, nd6.D0().p0().format(new Date(j2)), nd6.D0().o0().format(new Date(j2))) : nd6.a0(null, null, 2131746891, nd6.D0().B0().format(new Date(j2)), nd6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = v77Var.d.animate().alpha(1.0f);
                r53 r53Var = r53.h;
                um8.t(alpha, r53Var, 320L);
                v77Var.h.animate().alpha(0.0f).setInterpolator(r53Var).setDuration(320L).start();
                if (v77Var.F) {
                    int i19 = brb.i6;
                    hg0 Y = brb.Y(brb.v0(i19, wqbVar), 6, 0);
                    wrb M = asb.M(i19);
                    v77Var.setBackground(Y);
                    asb.j(v77Var, Y, null, M, wqbVar);
                    v77Var.setOnClickListener(new fc5(v77Var, (byte) 28));
                    break;
                } else {
                    v77Var.setBackground(null);
                    v77Var.setOnClickListener(null);
                    break;
                }
            case 18:
                ye7 ye7Var = (ye7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i20 = (int) jArr[1];
                ye7Var.getSendMessagesHelper().c0(i20);
                ye7Var.getSendMessagesHelper().h0(i20, false);
                op7 notificationCenter = ye7Var.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i20);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                ye7Var.getNotificationCenter().k(22, Integer.valueOf(i20), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                break;
            case 19:
                ye7 ye7Var2 = (ye7) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                zj6 zj6Var3 = ye7Var2.U4;
                if (tLObject5 instanceof Vector) {
                    ArrayList<T> arrayList10 = ((Vector) tLObject5).objects;
                    z = false;
                    for (int i21 = 0; i21 < Math.min(arrayList9.size(), arrayList10.size()); i21++) {
                        long longValue = ((Long) arrayList9.get(i21)).longValue();
                        if (arrayList10.get(i21) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList10.get(i21);
                            if (!nec.d((TL_account.RequirementToContact) zj6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    zj6Var3.l(longValue);
                                } else {
                                    zj6Var3.k(longValue, requirementToContact);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Z1 = ye7Var2.Z1(longValue);
                            if (Z1 == null) {
                                nh7 messagesStorage = ye7Var2.getMessagesStorage();
                                messagesStorage.a.c(new as6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 8));
                            } else if (nec.a(Z1, requirementToContact)) {
                                ye7Var2.getMessagesStorage().l2(Z1, true);
                            }
                            z = true;
                        }
                    }
                } else {
                    z = false;
                }
                if (z) {
                    ye7Var2.getNotificationCenter().k(op7.j3, new Object[0]);
                    break;
                }
                break;
            case 20:
                ie[] ieVarArr = (ie[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar = (e) obj;
                ie ieVar = ieVarArr[0];
                if (ieVar != null) {
                    ieVar.setOnCancelListener(new ap1(zArr, b3));
                    eVar.showDialog(ieVarArr[0]);
                    break;
                }
                break;
            case 21:
                ye7 ye7Var3 = (ye7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                zj6 zj6Var4 = ye7Var3.R;
                ArrayList arrayList11 = ye7Var3.y;
                if (longSparseIntArray != null) {
                    int i22 = 0;
                    z2 = 0;
                    while (i22 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i22);
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) zj6Var4.f(keyAt);
                        if (dialog2 == null) {
                            int i23 = 0;
                            while (i23 < arrayList11.size()) {
                                i2 = i4;
                                i3 = i5;
                                if (((TLRPC.Dialog) arrayList11.get(i23)).id == keyAt) {
                                    zj6Var4.k(keyAt, (TLRPC.Dialog) arrayList11.get(i23));
                                    dialog2 = (TLRPC.Dialog) arrayList11.get(i23);
                                    dialog = dialog2;
                                    if (dialog != null) {
                                        boolean z4 = f21.a;
                                        ye7Var3.b0.put(keyAt, longSparseIntArray.valueAt(i22));
                                    } else {
                                        int i24 = dialog.unread_count;
                                        int valueAt = longSparseIntArray.valueAt(i22);
                                        dialog.unread_count = valueAt;
                                        boolean z5 = f21.a;
                                        if (i24 != 0) {
                                            if (valueAt == 0) {
                                                ye7Var3.q2(keyAt, 0L, null);
                                                if (z2 == 0) {
                                                    z2 = ye7Var3.l0();
                                                }
                                            }
                                        } else if (!dialog.unread_mark && valueAt != 0) {
                                            ye7Var3.q2(keyAt, 0L, null);
                                            if (z2 == 0) {
                                                z2 = ye7Var3.l0();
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
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) zj6Var4.f(longSparseIntArray2.keyAt(i27));
                        if (dialog3 != null) {
                            dialog3.unread_mentions_count = longSparseIntArray2.valueAt(i27);
                            if (ye7Var3.n0.contains(Long.valueOf(dialog3.id))) {
                                op7 notificationCenter2 = ye7Var3.getNotificationCenter();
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
                                    ee7[] ee7VarArr = ye7Var3.N;
                                    if (i28 < ee7VarArr.length) {
                                        ee7 ee7Var = ee7VarArr[i28];
                                        if (ee7Var == null || (ee7Var.g & 32) == 0) {
                                            i28++;
                                        } else {
                                            z2 = i26;
                                        }
                                    }
                                }
                                if (z2 == 0) {
                                    z2 = ye7Var3.l0();
                                }
                            }
                        }
                        i27++;
                        z2 = z2;
                    }
                }
                if (z2 != 0) {
                    ye7Var3.i5(null);
                    ye7Var3.getNotificationCenter().k(3, new Object[0]);
                }
                op7 notificationCenter3 = ye7Var3.getNotificationCenter();
                Object[] objArr2 = new Object[i26];
                objArr2[0] = 256;
                notificationCenter3.k(i25, objArr2);
                if (longSparseIntArray != null) {
                    ye7Var3.getNotificationsController().J(longSparseIntArray);
                    break;
                }
                break;
            case 22:
                ((ye7) obj3).getNotificationCenter().k(op7.M2, (arb) obj2, (zqb) obj);
                break;
            case 23:
                ((ye7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (dc7) obj);
                break;
            case 24:
                ((ye7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (xi3) obj);
                break;
            case 25:
                ye7 ye7Var4 = (ye7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                ye7Var4.k4(updates.users, false);
                ye7Var4.d4(updates.chats, false);
                ((Runnable) obj).run();
                break;
            case 26:
                ye7 ye7Var5 = (ye7) obj3;
                ArrayList arrayList12 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList12.isEmpty()) {
                    hm.c3(new n97(ye7Var5, arrayList12, b2));
                }
                ye7Var5.getMessagesStorage().k1(updates_channeldifference.new_messages, true, false, false, ye7Var5.getDownloadController().l(), false, 0, 0L);
                break;
            case 27:
                ((ye7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                break;
            case 28:
                ye7 ye7Var6 = (ye7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                ye7Var6.getMessagesStorage().P1(chatFull, false);
                op7 notificationCenter4 = ye7Var6.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter4.k(31, chatFull, 0, bool2, bool2);
                break;
            default:
                te7 te7Var = (te7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList13 = (ArrayList) obj;
                ArrayList arrayList14 = te7Var.c;
                if (tLObject6 instanceof TLRPC.TL_savedMusic) {
                    TLRPC.TL_savedMusic tL_savedMusic = (TLRPC.TL_savedMusic) tLObject6;
                    if (te7Var.d <= 0 && arrayList14.size() == 1) {
                        if (((s67) arrayList14.get(0)).F0() == null || arrayList13.isEmpty() || ((s67) arrayList13.get(0)).F0() == null || ((s67) arrayList14.get(0)).F0().id != ((s67) arrayList13.get(0)).F0().id) {
                            arrayList14.clear();
                        } else {
                            arrayList13.remove(0);
                        }
                    }
                    te7Var.d = tL_savedMusic.count;
                    arrayList14.addAll(arrayList13);
                    te7Var.e = arrayList14.size() >= te7Var.d;
                }
                te7Var.f = false;
                op7.f(te7Var.a).k(op7.V3, te7Var);
                break;
        }
    }
}
