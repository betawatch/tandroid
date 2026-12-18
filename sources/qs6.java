// default package

import android.os.Bundle;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qs6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e6  */
    /* JADX WARN: Type inference failed for: r5v34 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        ArrayList arrayList;
        String str;
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 4;
        c23 c23Var = null;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        int i6 = 0;
        int i7 = 1;
        switch (b) {
            case 0:
                ys6 ys6Var = (ys6) obj3;
                Bundle bundle = (Bundle) obj2;
                ys6Var.u0 = bundle;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) ((TLObject) obj);
                ys6Var.v0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    ys6Var.m0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    ys6Var.m0 = 16;
                }
                ys6Var.y0.y1(bundle, tL_auth_sentCode, true);
                break;
            case 1:
                dt6 dt6Var = (dt6) obj3;
                TLObject tLObject = (TLObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                f71 f71Var = dt6Var.b;
                ut6 ut6Var = dt6Var.w;
                dt6Var.s = -1;
                if (tLObject instanceof TLRPC.auth_SentCode) {
                    dt6Var.f = false;
                    f71Var.setLoading(false);
                    aw5 parentLayout = ut6Var.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) fr1.n(1, fragmentStack);
                        ArrayList arrayList2 = new ArrayList(fragmentStack);
                        int size = arrayList2.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj4 = arrayList2.get(i8);
                            i8++;
                            e eVar2 = (e) obj4;
                            if ((eVar2 instanceof p) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof p) {
                            z = true;
                            ((ActionBarLayout) parentLayout).j(true, false);
                            ut6Var.y1(dt6Var.d, (TLRPC.auth_SentCode) tLObject, z);
                            break;
                        }
                    }
                    z = true;
                    ut6Var.y1(dt6Var.d, (TLRPC.auth_SentCode) tLObject, z);
                } else if (tL_error != null) {
                    String str2 = tL_error.text;
                    if (str2 == null || !str2.startsWith("FLOOD_WAIT_")) {
                        String str3 = tL_error.text;
                        if (str3 == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                            dt6Var.e = tL_error.text;
                            dt6Var.f = false;
                            f71Var.setLoading(false);
                            new d51(ut6Var.d0, null).H(R.raw.error, on6.a0(null, null, 2131743400, tL_error.text));
                            break;
                        } else {
                            ut6Var.S1(0, true, null, true);
                            ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751980, null));
                            break;
                        }
                    } else {
                        cm.g3(new zs6(dt6Var, (byte) 0), Integer.parseInt(tL_error.text.substring(11)) * 1000);
                        break;
                    }
                }
                break;
            case 2:
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj2;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) obj;
                ut6 ut6Var2 = ((dt6) obj3).w;
                ut6Var2.e = true;
                ut6 ut6Var3 = (ut6) LaunchActivity.M();
                if (ut6Var3 == null) {
                    i = ((e) ut6Var2).currentAccount;
                    ut6Var3 = new ut6(i);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(ut6Var3);
                    }
                }
                ut6Var3.O1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
            case 3:
                tt6 tt6Var = (tt6) obj3;
                TLObject tLObject2 = (TLObject) obj;
                HashMap hashMap = (HashMap) obj2;
                rt6 rt6Var = tt6Var.a;
                if (tLObject2 != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject2;
                    if (rt6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList3 = tt6Var.K;
                        if (((String) hashMap.get(upperCase)) != null && arrayList3 != null) {
                            int i9 = 0;
                            while (true) {
                                if (i9 < arrayList3.size()) {
                                    if (arrayList3.get(i9) == null || !((c23) arrayList3.get(i9)).a.equals(upperCase)) {
                                        i9++;
                                    } else {
                                        c23Var = (c23) arrayList3.get(i9);
                                    }
                                }
                            }
                            if (c23Var != null) {
                                rt6Var.setText(c23Var.c);
                                tt6Var.I = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 4:
                fw6 fw6Var = (fw6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    fw6Var.getClass();
                    break;
                } else {
                    fw6 fw6Var2 = fw6Var.w0.a;
                    int i10 = 0;
                    while (true) {
                        ArrayList arrayList4 = fw6Var2.n0;
                        if (i10 >= arrayList4.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList4.get(i10)).link.equals(tL_chatInviteExported.link)) {
                            xv6 s0 = fw6Var2.s0();
                            arrayList4.remove(i10);
                            fw6Var2.u0(s0);
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            case 5:
                l47 l47Var = (l47) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                l47Var.U.put(str4, tL_messages_stickerSet);
                l47Var.V.k(tL_messages_stickerSet.set.id, str4);
                l47Var.getNotificationCenter().k(64, str4);
                break;
            case 6:
                ((l47) obj3).r2((TLRPC.Message) obj2, (String) obj);
                break;
            case 7:
                l47 l47Var2 = (l47) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                i27 i27Var = (i27) obj;
                for (int i11 = 0; i11 < arrayList5.size(); i11++) {
                    ug7 ug7Var = (ug7) arrayList5.get(i11);
                    TLRPC.TL_message e0 = l47Var2.getMessagesStorage().e0(ug7Var.f1(), ug7.B0(ug7Var.k));
                    TLRPC.Message message = ug7Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    ug7Var.n6(false);
                }
                i27Var.run();
                break;
            case 8:
                l47 l47Var3 = (l47) obj3;
                ArrayList arrayList6 = (ArrayList) obj2;
                rr7 rr7Var = (rr7) obj;
                HashMap hashMap2 = l47Var3.D1;
                cu6 cu6Var = l47Var3.E1;
                cu6 cu6Var2 = l47Var3.C1;
                if (arrayList6 != null) {
                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                        int intValue = ((Integer) arrayList6.get(i12)).intValue();
                        long j = intValue;
                        rr7 rr7Var2 = (rr7) cu6Var.f(j);
                        if (rr7Var2 != null) {
                            hashMap2.remove(rr7Var2);
                            ArrayList arrayList7 = (ArrayList) cu6Var2.f(rr7Var2.a);
                            if (arrayList7 != null) {
                                int i13 = 0;
                                while (i13 < arrayList7.size()) {
                                    TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i13);
                                    if (message2 == null || message2.id == intValue) {
                                        arrayList7.remove(i13);
                                        i13--;
                                    }
                                    i13++;
                                }
                                if (arrayList7.isEmpty()) {
                                    cu6Var2.l(rr7Var2.a);
                                }
                            }
                            cu6Var.l(j);
                            l47Var3.getNotificationCenter().k(72, null, rr7Var2);
                        }
                    }
                    break;
                } else if (rr7Var != null) {
                    hashMap2.remove(rr7Var);
                    cu6Var2.l(rr7Var.a);
                    l47Var3.getNotificationCenter().k(72, null, rr7Var);
                    break;
                }
                break;
            case 9:
                l47 l47Var4 = (l47) obj3;
                TLObject tLObject3 = (TLObject) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (tLObject3 != null) {
                    boolean z4 = tLObject3 instanceof TL_account.TL_savedRingtoneConverted;
                    t2a t2aVar = l47Var4.D0;
                    if (z4) {
                        t2aVar.a(((TL_account.TL_savedRingtoneConverted) tLObject3).document);
                        break;
                    } else {
                        t2aVar.a(document);
                        break;
                    }
                }
                break;
            case 10:
                l47 l47Var5 = (l47) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str5 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = l47Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = l47Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        l47Var5.getMessagesStorage().b.beginTransaction();
                        int size2 = tL_emojiKeywordsDifference.keywords.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            TLRPC.EmojiKeyword emojiKeyword = tL_emojiKeywordsDifference.keywords.get(i14);
                            if (emojiKeyword instanceof TLRPC.TL_emojiKeyword) {
                                TLRPC.TL_emojiKeyword tL_emojiKeyword = (TLRPC.TL_emojiKeyword) emojiKeyword;
                                String lowerCase = tL_emojiKeyword.keyword.toLowerCase();
                                int size3 = tL_emojiKeyword.emoticons.size();
                                for (int i15 = 0; i15 < size3; i15++) {
                                    executeFast.requery();
                                    executeFast.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(3, tL_emojiKeyword.emoticons.get(i15));
                                    executeFast.step();
                                }
                            } else if (emojiKeyword instanceof TLRPC.TL_emojiKeywordDeleted) {
                                TLRPC.TL_emojiKeywordDeleted tL_emojiKeywordDeleted = (TLRPC.TL_emojiKeywordDeleted) emojiKeyword;
                                String lowerCase2 = tL_emojiKeywordDeleted.keyword.toLowerCase();
                                int size4 = tL_emojiKeywordDeleted.emoticons.size();
                                for (int i16 = 0; i16 < size4; i16++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast2.bindString(2, lowerCase2);
                                    executeFast2.bindString(3, tL_emojiKeywordDeleted.emoticons.get(i16));
                                    executeFast2.step();
                                }
                            }
                        }
                        l47Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = l47Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str5);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    cm.f3(new b27(l47Var5, str5, b3));
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 11:
                sb7 sb7Var = (sb7) obj;
                je3 je3Var = ((a67) obj3).c;
                hp9 g = ((sz5) obj2).g();
                fq fqVar = je3Var.d;
                vc4 vc4Var = je3Var.h;
                vc4Var.getClass();
                fqVar.b = uz5.q(g);
                if (!g.isEmpty()) {
                    fqVar.e = (sb7) g.get(0);
                    sb7Var.getClass();
                    fqVar.f = sb7Var;
                }
                if (((sb7) fqVar.d) == null) {
                    fqVar.d = fq.e(vc4Var, (uz5) fqVar.b, (sb7) fqVar.e, (rac) fqVar.a);
                }
                fqVar.s(vc4Var.y0());
                break;
            case 12:
                w97 w97Var = (w97) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                hc4 hc4Var = w97Var.u;
                if (hc4Var != null) {
                    w97Var.t.p0(hc4Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    w97Var.h.n0();
                    w97Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 13:
                t97 t97Var = (t97) obj3;
                v87 v87Var = (v87) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                w97 w97Var2 = t97Var.b;
                if (w97Var2.h(v87Var)) {
                    w97Var2.a(keyEvent, false, false);
                } else {
                    na7 na7Var = w97Var2.h;
                    oa7 oa7Var = v87Var.a;
                    oa7Var.getClass();
                    na7Var.getClass();
                    na7Var.g0(1, new aa7(na7Var, (byte) 9), oa7Var, true);
                }
                t97Var.a = null;
                break;
            case 14:
                w97 w97Var3 = (w97) obj3;
                w87 w87Var = (w87) obj;
                if (!w97Var3.i()) {
                    w97Var3.t();
                    rff.b(w97Var3.t, w87Var);
                    break;
                }
                break;
            case 15:
                Pair pair = (Pair) obj2;
                ((cc7) obj3).b.i.m(((Integer) pair.first).intValue(), (sb7) pair.second, (c5g) obj);
                break;
            case 16:
                Pair pair2 = (Pair) obj2;
                ((cc7) obj3).b.i.a(((Integer) pair2.first).intValue(), (sb7) pair2.second, (Exception) obj);
                break;
            case 17:
                pd7 pd7Var = (pd7) obj3;
                String str6 = (String) obj2;
                TLObject tLObject4 = (TLObject) obj;
                pd7Var.I0 = 0;
                if (str6.equals(pd7Var.H0) && (tLObject4 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject4;
                    ArrayList arrayList8 = pd7Var.E0;
                    int size5 = arrayList8 != null ? arrayList8.size() : 0;
                    pd7Var.F("sticker_search_".concat(str6), tL_messages_stickers.stickers);
                    ArrayList arrayList9 = pd7Var.E0;
                    int size6 = arrayList9 != null ? arrayList9.size() : 0;
                    if (!pd7Var.s0 && (arrayList = pd7Var.E0) != null && !arrayList.isEmpty()) {
                        pd7Var.H();
                        pd7Var.Z.a(pd7Var.K() > 0);
                        pd7Var.s0 = true;
                    }
                    if (size5 != size6) {
                        pd7Var.f();
                        break;
                    }
                }
                break;
            case 18:
                pd7 pd7Var2 = (pd7) obj3;
                pd7Var2.t0 = null;
                pd7Var2.W((cu6) obj, (ArrayList) obj2, true);
                break;
            case 19:
                xh7 xh7Var = (xh7) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject5 = (TLObject) obj;
                f6c f6cVar = xh7Var.c;
                TextView textView = xh7Var.f;
                TextView textView2 = xh7Var.e;
                if (tL_error2 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error2.text)) {
                        textView2.setText(on6.M0(2131746799, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error2.text)) {
                        xh7Var.I = true;
                        textView2.setText(on6.M0(2131746803, null));
                        textView.setText(on6.M0(2131746801, null));
                    } else {
                        textView2.setText(on6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new d51(p31.a(xh7Var.getContext()), f6cVar).g0(tL_error2, false);
                    }
                } else if (tLObject5 instanceof TLRPC.TL_outboxReadDate) {
                    long j2 = ((TLRPC.TL_outboxReadDate) tLObject5).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i17 = calendar.get(6);
                        int i18 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i19 = calendar.get(6);
                        int i20 = calendar.get(1);
                        str = (i19 == i17 && i18 == i20) ? on6.a0(null, null, 2131746800, on6.D0().o0().format(new Date(j2))) : (i19 + 1 == i17 && i18 == i20) ? on6.a0(null, null, 2131746798, on6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? on6.a0(null, null, 2131746802, on6.D0().p0().format(new Date(j2)), on6.D0().o0().format(new Date(j2))) : on6.a0(null, null, 2131746802, on6.D0().B0().format(new Date(j2)), on6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = xh7Var.d.animate().alpha(1.0f);
                i83 i83Var = i83.h;
                wz8.u(alpha, i83Var, 320L);
                xh7Var.h.animate().alpha(0.0f).setInterpolator(i83Var).setDuration(320L).start();
                if (xh7Var.I) {
                    int i21 = j6c.c6;
                    w2a V = j6c.V(j6c.u0(i21, f6cVar), 6, 0);
                    i7c M = m7c.M(i21);
                    xh7Var.setBackground(V);
                    m7c.j(xh7Var, V, null, M, f6cVar);
                    xh7Var.setOnClickListener(new k67(xh7Var, (byte) 1));
                    break;
                } else {
                    xh7Var.setBackground(null);
                    xh7Var.setOnClickListener(null);
                    break;
                }
            case 20:
                ep7 ep7Var = (ep7) obj3;
                TLObject tLObject6 = (TLObject) obj;
                ArrayList arrayList10 = (ArrayList) obj2;
                cu6 cu6Var3 = ep7Var.a5;
                if (tLObject6 instanceof Vector) {
                    ArrayList<T> arrayList11 = ((Vector) tLObject6).objects;
                    z2 = false;
                    for (int i22 = 0; i22 < Math.min(arrayList10.size(), arrayList11.size()); i22++) {
                        long longValue = ((Long) arrayList10.get(i22)).longValue();
                        if (arrayList11.get(i22) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList11.get(i22);
                            if (!muc.d((TL_account.RequirementToContact) cu6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    cu6Var3.l(longValue);
                                } else {
                                    cu6Var3.k(longValue, requirementToContact);
                                }
                                z2 = true;
                            }
                            TLRPC.UserFull Y1 = ep7Var.Y1(longValue);
                            if (Y1 == null) {
                                sr7 messagesStorage = ep7Var.getMessagesStorage();
                                messagesStorage.a.b(new xn6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 10));
                            } else if (muc.a(Y1, requirementToContact)) {
                                ep7Var.getMessagesStorage().p2(Y1, true);
                            }
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    ep7Var.getNotificationCenter().k(v18.l3, new Object[0]);
                    break;
                }
                break;
            case 21:
                ep7 ep7Var2 = (ep7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i23 = (int) jArr[1];
                ep7Var2.getSendMessagesHelper().c0(i23);
                ep7Var2.getSendMessagesHelper().h0(i23, false);
                v18 notificationCenter = ep7Var2.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i23);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                ep7Var2.getNotificationCenter().k(22, Integer.valueOf(i23), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                break;
            case 22:
                ((ep7) obj3).getNotificationCenter().k(v18.O2, (i6c) obj2, (h6c) obj);
                break;
            case 23:
                ee[] eeVarArr = (ee[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar3 = (e) obj;
                ee eeVar = eeVarArr[0];
                if (eeVar != null) {
                    eeVar.setOnCancelListener(new dq1(zArr, b3));
                    eVar3.showDialog(eeVarArr[0]);
                    break;
                }
                break;
            case 24:
                ep7 ep7Var3 = (ep7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                cu6 cu6Var4 = ep7Var3.W;
                ArrayList arrayList12 = ep7Var3.y;
                if (longSparseIntArray != null) {
                    int i24 = 0;
                    boolean z5 = false;
                    while (i24 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i24);
                        TLRPC.Dialog dialog = (TLRPC.Dialog) cu6Var4.f(keyAt);
                        if (dialog == null) {
                            int i25 = i6;
                            while (i25 < arrayList12.size()) {
                                i4 = i6;
                                i5 = i7;
                                if (((TLRPC.Dialog) arrayList12.get(i25)).id == keyAt) {
                                    cu6Var4.k(keyAt, (TLRPC.Dialog) arrayList12.get(i25));
                                    dialog = (TLRPC.Dialog) arrayList12.get(i25);
                                    if (dialog != null) {
                                        boolean z6 = g31.a;
                                        ep7Var3.g0.put(keyAt, longSparseIntArray.valueAt(i24));
                                    } else {
                                        int i26 = dialog.unread_count;
                                        int valueAt = longSparseIntArray.valueAt(i24);
                                        dialog.unread_count = valueAt;
                                        boolean z7 = g31.a;
                                        if (i26 != 0) {
                                            if (valueAt == 0) {
                                                ep7Var3.p2(keyAt, 0L, null);
                                                if (!z5) {
                                                    z5 = ep7Var3.l0();
                                                }
                                            }
                                        } else if (!dialog.unread_mark && valueAt != 0) {
                                            ep7Var3.p2(keyAt, 0L, null);
                                            if (!z5) {
                                                z5 = ep7Var3.l0();
                                            }
                                        }
                                    }
                                    i24++;
                                    i7 = i5;
                                    i6 = i4;
                                    z5 = z5;
                                } else {
                                    i25++;
                                    i7 = i5;
                                    i6 = i4;
                                }
                            }
                        }
                        i4 = i6;
                        i5 = i7;
                        if (dialog != null) {
                        }
                        i24++;
                        i7 = i5;
                        i6 = i4;
                        z5 = z5;
                    }
                    i2 = i6;
                    z3 = z5;
                } else {
                    i2 = 0;
                    z3 = 0;
                }
                int i27 = i7;
                if (longSparseIntArray2 != null) {
                    int i28 = i2;
                    z3 = z3;
                    while (i28 < longSparseIntArray2.size()) {
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) cu6Var4.f(longSparseIntArray2.keyAt(i28));
                        if (dialog2 != null) {
                            dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i28);
                            if (ep7Var3.s0.contains(Long.valueOf(dialog2.id))) {
                                v18 notificationCenter2 = ep7Var3.getNotificationCenter();
                                Long valueOf4 = Long.valueOf(dialog2.id);
                                Integer valueOf5 = Integer.valueOf(dialog2.unread_mentions_count);
                                Object[] objArr = new Object[3];
                                objArr[i2] = valueOf4;
                                objArr[i27] = 0L;
                                objArr[2] = valueOf5;
                                notificationCenter2.k(96, objArr);
                            }
                            if (z3 == 0) {
                                int i29 = i2;
                                while (true) {
                                    ko7[] ko7VarArr = ep7Var3.Q;
                                    if (i29 < ko7VarArr.length) {
                                        ko7 ko7Var = ko7VarArr[i29];
                                        if (ko7Var == null || (ko7Var.g & 32) == 0) {
                                            i29++;
                                        } else {
                                            z3 = i27;
                                        }
                                    }
                                }
                                if (z3 == 0) {
                                    z3 = ep7Var3.l0();
                                }
                            }
                        }
                        i28++;
                        z3 = z3;
                    }
                }
                if (z3 != 0) {
                    ep7Var3.i5(null);
                    i3 = i2;
                    ep7Var3.getNotificationCenter().k(3, new Object[i3]);
                } else {
                    i3 = i2;
                }
                v18 notificationCenter3 = ep7Var3.getNotificationCenter();
                Object[] objArr2 = new Object[i27];
                objArr2[i3] = 256;
                notificationCenter3.k(2, objArr2);
                if (longSparseIntArray != null) {
                    ep7Var3.getNotificationsController().J(longSparseIntArray);
                    break;
                }
                break;
            case 25:
                ((ep7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (gm7) obj);
                break;
            case 26:
                ((ep7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (ym3) obj);
                break;
            case 27:
                ep7 ep7Var4 = (ep7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                ep7Var4.k4(updates.users, false);
                ep7Var4.d4(updates.chats, false);
                ((Runnable) obj).run();
                break;
            case 28:
                ep7 ep7Var5 = (ep7) obj3;
                ArrayList arrayList13 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList13.isEmpty()) {
                    cm.f3(new sj7(ep7Var5, arrayList13, b2));
                }
                ep7Var5.getMessagesStorage().n1(updates_channeldifference.new_messages, true, false, false, ep7Var5.getDownloadController().l(), false, 0, 0L);
                break;
            default:
                ((ep7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                break;
        }
    }

    public /* synthetic */ qs6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tLObject;
        this.d = obj2;
    }
}
