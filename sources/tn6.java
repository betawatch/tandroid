// default package

import android.util.Pair;
import android.view.KeyEvent;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class tn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tn6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        x03 x03Var;
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 4;
        int i2 = 2;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        byte b4 = 0;
        switch (b) {
            case 0:
                un6 un6Var = (un6) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                o61 o61Var = un6Var.b;
                ko6 ko6Var = un6Var.w;
                un6Var.s = -1;
                if (tLObject instanceof TLRPC.auth_SentCode) {
                    un6Var.f = false;
                    o61Var.setLoading(false);
                    fr5 parentLayout = ko6Var.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) ds1.p(1, fragmentStack);
                        ArrayList arrayList2 = new ArrayList(fragmentStack);
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj4 = arrayList2.get(i3);
                            i3++;
                            e eVar2 = (e) obj4;
                            if ((eVar2 instanceof p) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof p) {
                            ((ActionBarLayout) parentLayout).j(true, false);
                        }
                    }
                    ko6Var.r1(un6Var.d, (TLRPC.auth_SentCode) tLObject, true);
                    break;
                } else if (tL_error != null) {
                    String str2 = tL_error.text;
                    if (str2 == null || !str2.startsWith("FLOOD_WAIT_")) {
                        String str3 = tL_error.text;
                        if (str3 == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                            un6Var.e = tL_error.text;
                            un6Var.f = false;
                            o61Var.setLoading(false);
                            new m41(ko6Var.a0, null).H(R.raw.error, hi6.a0(null, null, 2131743436, tL_error.text));
                            break;
                        } else {
                            ko6Var.L1(0, true, null, true);
                            ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, null));
                            break;
                        }
                    } else {
                        bm.g3(new pn6(un6Var, b4), Integer.parseInt(tL_error.text.substring(11)) * 1000);
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj2;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) obj;
                ko6 ko6Var2 = ((un6) obj3).w;
                ko6Var2.e = true;
                ko6 ko6Var3 = (ko6) LaunchActivity.M();
                if (ko6Var3 == null) {
                    i = ((e) ko6Var2).currentAccount;
                    ko6Var3 = new ko6(i);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(ko6Var3);
                    }
                }
                ko6Var3.H1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
            case 2:
                jo6 jo6Var = (jo6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                ho6 ho6Var = jo6Var.a;
                if (tLObject2 != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject2;
                    if (ho6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList3 = jo6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList3 != null) {
                            int i4 = 0;
                            while (true) {
                                if (i4 >= arrayList3.size()) {
                                    x03Var = null;
                                } else if (arrayList3.get(i4) == null || !((x03) arrayList3.get(i4)).a.equals(upperCase)) {
                                    i4++;
                                } else {
                                    x03Var = (x03) arrayList3.get(i4);
                                }
                            }
                            if (x03Var != null) {
                                ho6Var.setText(x03Var.c);
                                jo6Var.F = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                vq6 vq6Var = (vq6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    vq6Var.getClass();
                    break;
                } else {
                    vq6 vq6Var2 = vq6Var.t0.a;
                    while (true) {
                        ArrayList arrayList4 = vq6Var2.k0;
                        if (b4 >= arrayList4.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList4.get(b4)).link.equals(tL_chatInviteExported.link)) {
                            nq6 m0 = vq6Var2.m0();
                            arrayList4.remove(b4);
                            vq6Var2.o0(m0);
                            break;
                        } else {
                            b4++;
                        }
                    }
                }
            case 4:
                py6 py6Var = (py6) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                py6Var.R.put(str4, tL_messages_stickerSet);
                py6Var.S.k(tL_messages_stickerSet.set.id, str4);
                py6Var.getNotificationCenter().k(64, str4);
                break;
            case 5:
                ((py6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                break;
            case 6:
                py6 py6Var2 = (py6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                nw6 nw6Var = (nw6) obj;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    ab7 ab7Var = (ab7) arrayList5.get(i5);
                    TLRPC.TL_message e0 = py6Var2.getMessagesStorage().e0(ab7Var.f1(), ab7.B0(ab7Var.k));
                    TLRPC.Message message = ab7Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    ab7Var.k6(false);
                }
                nw6Var.run();
                break;
            case 7:
                py6 py6Var3 = (py6) obj3;
                ArrayList arrayList6 = (ArrayList) obj2;
                yl7 yl7Var = (yl7) obj;
                HashMap hashMap2 = py6Var3.A1;
                to6 to6Var = py6Var3.B1;
                to6 to6Var2 = py6Var3.z1;
                if (arrayList6 != null) {
                    for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                        int intValue = ((Integer) arrayList6.get(i6)).intValue();
                        long j = intValue;
                        yl7 yl7Var2 = (yl7) to6Var.f(j);
                        if (yl7Var2 != null) {
                            hashMap2.remove(yl7Var2);
                            ArrayList arrayList7 = (ArrayList) to6Var2.f(yl7Var2.a);
                            if (arrayList7 != null) {
                                int i7 = 0;
                                while (i7 < arrayList7.size()) {
                                    TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i7);
                                    if (message2 == null || message2.id == intValue) {
                                        arrayList7.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (arrayList7.isEmpty()) {
                                    to6Var2.l(yl7Var2.a);
                                }
                            }
                            to6Var.l(j);
                            py6Var3.getNotificationCenter().k(72, null, yl7Var2);
                        }
                    }
                    break;
                } else if (yl7Var != null) {
                    hashMap2.remove(yl7Var);
                    to6Var2.l(yl7Var.a);
                    py6Var3.getNotificationCenter().k(72, null, yl7Var);
                    break;
                }
                break;
            case 8:
                py6 py6Var4 = (py6) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject3 != null) {
                    boolean z3 = tLObject3 instanceof TL_account.TL_savedRingtoneConverted;
                    tv9 tv9Var = py6Var4.A0;
                    if (z3) {
                        tv9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject3).document);
                        break;
                    } else {
                        tv9Var.a(document);
                        break;
                    }
                }
                break;
            case 9:
                int i8 = 3;
                py6 py6Var5 = (py6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str5 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = py6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = py6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        py6Var5.getMessagesStorage().b.beginTransaction();
                        int size2 = tL_emojiKeywordsDifference.keywords.size();
                        int i9 = 0;
                        while (i9 < size2) {
                            TLRPC.EmojiKeyword emojiKeyword = tL_emojiKeywordsDifference.keywords.get(i9);
                            if (emojiKeyword instanceof TLRPC.TL_emojiKeyword) {
                                TLRPC.TL_emojiKeyword tL_emojiKeyword = (TLRPC.TL_emojiKeyword) emojiKeyword;
                                String lowerCase = tL_emojiKeyword.keyword.toLowerCase();
                                int size3 = tL_emojiKeyword.emoticons.size();
                                int i10 = 0;
                                while (i10 < size3) {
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
                                int size4 = tL_emojiKeywordDeleted.emoticons.size();
                                for (int i11 = 0; i11 < size4; i11++) {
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
                        py6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = py6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str5);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    bm.f3(new fw6(py6Var5, str5, b3));
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 10:
                z57 z57Var = (z57) obj;
                zc3 zc3Var = ((f07) obj3).c;
                ii9 f = ((vu5) obj2).f();
                eq eqVar = zc3Var.d;
                q94 q94Var = zc3Var.h;
                q94Var.getClass();
                eqVar.b = yu5.q(f);
                if (!f.isEmpty()) {
                    eqVar.e = (z57) f.get(0);
                    z57Var.getClass();
                    eqVar.f = z57Var;
                }
                if (((z57) eqVar.d) == null) {
                    eqVar.d = eq.e(q94Var, (yu5) eqVar.b, (z57) eqVar.e, (e2c) eqVar.a);
                }
                eqVar.s(q94Var.y0());
                break;
            case 11:
                d47 d47Var = (d47) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                pu6 pu6Var = d47Var.u;
                if (pu6Var != null) {
                    d47Var.t.p0(pu6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    d47Var.h.n0();
                    d47Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 12:
                a47 a47Var = (a47) obj3;
                a37 a37Var = (a37) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                d47 d47Var2 = a47Var.b;
                if (d47Var2.h(a37Var)) {
                    d47Var2.a(keyEvent, false, false);
                } else {
                    u47 u47Var = d47Var2.h;
                    v47 v47Var = a37Var.a;
                    v47Var.getClass();
                    u47Var.getClass();
                    u47Var.g0(1, new h47(u47Var, (byte) 9), v47Var, true);
                }
                a47Var.a = null;
                break;
            case 13:
                d47 d47Var3 = (d47) obj3;
                b37 b37Var = (b37) obj;
                if (!d47Var3.i()) {
                    d47Var3.t();
                    w4f.b(d47Var3.t, b37Var);
                    break;
                }
                break;
            case 14:
                Pair pair = (Pair) obj2;
                ((j67) obj3).b.i.N(((Integer) pair.first).intValue(), (z57) pair.second, (bm2) obj);
                break;
            case 15:
                Pair pair2 = (Pair) obj2;
                ((j67) obj3).b.i.a(((Integer) pair2.first).intValue(), (z57) pair2.second, (Exception) obj);
                break;
            case 16:
                w77 w77Var = (w77) obj3;
                String str6 = (String) obj;
                TLObject tLObject4 = (TLObject) obj2;
                w77Var.F0 = 0;
                if (str6.equals(w77Var.E0) && (tLObject4 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject4;
                    ArrayList arrayList8 = w77Var.B0;
                    int size5 = arrayList8 != null ? arrayList8.size() : 0;
                    w77Var.F("sticker_search_".concat(str6), tL_messages_stickers.stickers);
                    ArrayList arrayList9 = w77Var.B0;
                    int size6 = arrayList9 != null ? arrayList9.size() : 0;
                    if (!w77Var.p0 && (arrayList = w77Var.B0) != null && !arrayList.isEmpty()) {
                        w77Var.H();
                        w77Var.W.a(w77Var.K() > 0);
                        w77Var.p0 = true;
                    }
                    if (size5 != size6) {
                        w77Var.f();
                        break;
                    }
                }
                break;
            case 17:
                w77 w77Var2 = (w77) obj3;
                w77Var2.q0 = null;
                w77Var2.W((to6) obj, (ArrayList) obj2, true);
                break;
            case 18:
                fc7 fc7Var = (fc7) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                TLObject tLObject5 = (TLObject) obj2;
                yxb yxbVar = fc7Var.c;
                TextView textView = fc7Var.f;
                TextView textView2 = fc7Var.e;
                if (tL_error2 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error2.text)) {
                        textView2.setText(hi6.M0(2131746835, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error2.text)) {
                        fc7Var.F = true;
                        textView2.setText(hi6.M0(2131746839, null));
                        textView.setText(hi6.M0(2131746837, null));
                    } else {
                        textView2.setText(hi6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new m41(x21.a(fc7Var.getContext()), yxbVar).g0(tL_error2, false);
                    }
                } else if (tLObject5 instanceof TLRPC.TL_outboxReadDate) {
                    long j2 = ((TLRPC.TL_outboxReadDate) tLObject5).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i12 = calendar.get(6);
                        int i13 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i14 = calendar.get(6);
                        int i15 = calendar.get(1);
                        str = (i14 == i12 && i13 == i15) ? hi6.a0(null, null, 2131746836, hi6.D0().o0().format(new Date(j2))) : (i14 + 1 == i12 && i13 == i15) ? hi6.a0(null, null, 2131746834, hi6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? hi6.a0(null, null, 2131746838, hi6.D0().p0().format(new Date(j2)), hi6.D0().o0().format(new Date(j2))) : hi6.a0(null, null, 2131746838, hi6.D0().B0().format(new Date(j2)), hi6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        bg4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = fc7Var.d.animate().alpha(1.0f);
                f73 f73Var = f73.h;
                ct8.u(alpha, f73Var, 320L);
                fc7Var.h.animate().alpha(0.0f).setInterpolator(f73Var).setDuration(320L).start();
                if (fc7Var.F) {
                    int i16 = cyb.c6;
                    wv9 V = cyb.V(cyb.u0(i16, yxbVar), 6, 0);
                    azb M = ezb.M(i16);
                    fc7Var.setBackground(V);
                    ezb.j(fc7Var, V, null, M, yxbVar);
                    fc7Var.setOnClickListener(new dc7(fc7Var, b4));
                    break;
                } else {
                    fc7Var.setBackground(null);
                    fc7Var.setOnClickListener(null);
                    break;
                }
            case 19:
                lj7 lj7Var = (lj7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                to6 to6Var3 = lj7Var.X4;
                if (tLObject6 instanceof Vector) {
                    ArrayList<T> arrayList11 = ((Vector) tLObject6).objects;
                    int i17 = 0;
                    z = false;
                    while (i17 < Math.min(arrayList10.size(), arrayList11.size())) {
                        long longValue = ((Long) arrayList10.get(i17)).longValue();
                        if (arrayList11.get(i17) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList11.get(i17);
                            z = z;
                            if (!rlc.d((TL_account.RequirementToContact) to6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    to6Var3.l(longValue);
                                } else {
                                    to6Var3.k(longValue, requirementToContact);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = lj7Var.Y1(longValue);
                            if (Y1 == null) {
                                zl7 messagesStorage = lj7Var.getMessagesStorage();
                                messagesStorage.a.b(new hw6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 8));
                            } else if (rlc.a(Y1, requirementToContact)) {
                                lj7Var.getMessagesStorage().p2(Y1, true);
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
                    lj7Var.getNotificationCenter().k(rv7.l3, new Object[0]);
                    break;
                }
                break;
            case 20:
                lj7 lj7Var2 = (lj7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i18 = (int) jArr[1];
                lj7Var2.getSendMessagesHelper().c0(i18);
                lj7Var2.getSendMessagesHelper().h0(i18, false);
                rv7 notificationCenter = lj7Var2.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i18);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                lj7Var2.getNotificationCenter().k(22, Integer.valueOf(i18), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                break;
            case 21:
                ((lj7) obj3).getNotificationCenter().k(rv7.O2, (byb) obj2, (ayb) obj);
                break;
            case 22:
                de[] deVarArr = (de[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar3 = (e) obj;
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new jp1(zArr, b3));
                    eVar3.showDialog(deVarArr[0]);
                    break;
                }
                break;
            case 23:
                lj7 lj7Var3 = (lj7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                to6 to6Var4 = lj7Var3.T;
                ArrayList arrayList12 = lj7Var3.y;
                if (longSparseIntArray != null) {
                    int i19 = 0;
                    z2 = false;
                    while (i19 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i19);
                        TLRPC.Dialog dialog = (TLRPC.Dialog) to6Var4.f(keyAt);
                        int i20 = i2;
                        if (dialog == null) {
                            int i21 = 0;
                            while (true) {
                                if (i21 < arrayList12.size()) {
                                    if (((TLRPC.Dialog) arrayList12.get(i21)).id == keyAt) {
                                        to6Var4.k(keyAt, (TLRPC.Dialog) arrayList12.get(i21));
                                        dialog = (TLRPC.Dialog) arrayList12.get(i21);
                                    } else {
                                        i21++;
                                    }
                                }
                            }
                        }
                        if (dialog == null) {
                            boolean z4 = o21.a;
                            lj7Var3.d0.put(keyAt, longSparseIntArray.valueAt(i19));
                        } else {
                            int i22 = dialog.unread_count;
                            int valueAt = longSparseIntArray.valueAt(i19);
                            dialog.unread_count = valueAt;
                            boolean z5 = o21.a;
                            if (i22 != 0) {
                                if (valueAt == 0) {
                                    lj7Var3.p2(keyAt, 0L, null);
                                    if (!z2) {
                                        z2 = lj7Var3.l0();
                                    }
                                }
                            } else if (!dialog.unread_mark && valueAt != 0) {
                                lj7Var3.p2(keyAt, 0L, null);
                                if (!z2) {
                                    z2 = lj7Var3.l0();
                                }
                            }
                        }
                        i19++;
                        i2 = i20;
                    }
                } else {
                    z2 = false;
                }
                int i23 = i2;
                if (longSparseIntArray2 != null) {
                    for (int i24 = 0; i24 < longSparseIntArray2.size(); i24++) {
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) to6Var4.f(longSparseIntArray2.keyAt(i24));
                        if (dialog2 != null) {
                            dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i24);
                            if (lj7Var3.p0.contains(Long.valueOf(dialog2.id))) {
                                rv7 notificationCenter2 = lj7Var3.getNotificationCenter();
                                Long valueOf4 = Long.valueOf(dialog2.id);
                                Integer valueOf5 = Integer.valueOf(dialog2.unread_mentions_count);
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf4;
                                objArr[1] = 0L;
                                objArr[i23] = valueOf5;
                                notificationCenter2.k(96, objArr);
                            }
                            if (!z2) {
                                int i25 = 0;
                                while (true) {
                                    qi7[] qi7VarArr = lj7Var3.N;
                                    if (i25 < qi7VarArr.length) {
                                        qi7 qi7Var = qi7VarArr[i25];
                                        if (qi7Var == null || (qi7Var.g & 32) == 0) {
                                            i25++;
                                        } else {
                                            z2 = true;
                                        }
                                    }
                                }
                                if (!z2) {
                                    z2 = lj7Var3.l0();
                                }
                            }
                        }
                    }
                }
                if (z2) {
                    lj7Var3.i5(null);
                    lj7Var3.getNotificationCenter().k(3, new Object[0]);
                }
                lj7Var3.getNotificationCenter().k(i23, 256);
                if (longSparseIntArray != null) {
                    lj7Var3.getNotificationsController().J(longSparseIntArray);
                    break;
                }
                break;
            case 24:
                ((lj7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (og7) obj);
                break;
            case 25:
                ((lj7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (lk3) obj);
                break;
            case 26:
                lj7 lj7Var4 = (lj7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                lj7Var4.k4(updates.users, false);
                lj7Var4.d4(updates.chats, false);
                ((Runnable) obj).run();
                break;
            case 27:
                lj7 lj7Var5 = (lj7) obj3;
                ArrayList arrayList13 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList13.isEmpty()) {
                    bm.f3(new zd7(lj7Var5, arrayList13, b2));
                }
                lj7Var5.getMessagesStorage().n1(updates_channeldifference.new_messages, true, false, false, lj7Var5.getDownloadController().l(), false, 0, 0L);
                break;
            case 28:
                ((lj7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                break;
            default:
                lj7 lj7Var6 = (lj7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                lj7Var6.getMessagesStorage().S1(chatFull, false);
                rv7 notificationCenter3 = lj7Var6.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter3.k(33, chatFull, 0, bool2, bool2);
                break;
        }
    }

    public /* synthetic */ tn6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
