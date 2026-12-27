// default package

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx0 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bx0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0210, code lost:
    
        if (r6.charAt(r11) <= 57343) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x022a, code lost:
    
        if (r6.charAt(r11) != 9794) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // qhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        String a0;
        byte b = this.a;
        int i = R.raw.contact_check;
        byte b2 = 2;
        byte b3 = 0;
        byte b4 = 1;
        switch (b) {
            case 0:
                hy0 hy0Var = (hy0) this.b;
                ey0 ey0Var = (ey0) this.c;
                String str = (String) this.d;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) this.e;
                TLRPC.User user = (TLRPC.User) obj;
                if (user == null) {
                    hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str, "req_id"));
                    break;
                } else {
                    vad vadVar = new vad();
                    vadVar.peer = kq7.r1(hy0Var.b0);
                    vadVar.webapp_req_id = str;
                    vadVar.button_id = tL_buttonTypeRequestPeer.button_id;
                    vadVar.requested_peers.add(kq7.r1(user));
                    ConnectionsManager.getInstance(hy0Var.Q).sendRequestTyped(vadVar, new oc(b3), new ex0((Object) hy0Var, (Object) ey0Var, (Object) str, (Object) user, (byte) 0));
                    hy0Var.u(ey0Var, "requested_chat_sent", hy0.x(str, "req_id"));
                    break;
                }
            case 1:
                hy0 hy0Var2 = (hy0) this.b;
                ey0 ey0Var2 = (ey0) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                if (((Boolean) obj).booleanValue()) {
                    hy0Var2.p0.b(str2, str3);
                    hy0Var2.u(ey0Var2, "file_download_requested", hy0.x("downloading", "status"));
                    break;
                } else {
                    hy0Var2.u(ey0Var2, "file_download_requested", hy0.x("cancelled", "status"));
                    break;
                }
            case 2:
                uk1 uk1Var = (uk1) this.b;
                uk1Var.getClass();
                an.h3(new yn7((a38) uk1Var, this.c, this.d, this.e, (TLRPC.TL_error) obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                vh7 vh7Var = (vh7) this.c;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) this.e;
                TLRPC.User user2 = (TLRPC.User) this.d;
                TLRPC.User user3 = (TLRPC.User) obj;
                float f = ChatActivityEnterView.s9;
                if (user3 != null) {
                    vad vadVar2 = new vad();
                    vadVar2.peer = kq7.w1(chatActivityEnterView.U).q1(vh7Var.k.peer_id);
                    vadVar2.flags |= 1;
                    vadVar2.msg_id = vh7Var.i1();
                    vadVar2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    vadVar2.requested_peers.add(kq7.r1(user3));
                    ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(vadVar2, null);
                    long j = user2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user3.id);
                    i12 i12Var = new i12(bundle, user3, user2, j);
                    rx1 rx1Var = chatActivityEnterView.H3;
                    if (rx1Var != null) {
                        rx1Var.presentFragment(i12Var);
                        break;
                    }
                }
                break;
            case 4:
                ((a82) this.b).m0((rx1) this.c, (TLRPC.TL_messageMediaGeo) this.d, (krd) this.e, (Long) obj);
                break;
            case 5:
                ((a82) this.b).n0((rx1) this.c, (TLRPC.TL_messageMediaVenue) this.d, (krd) this.e);
                break;
            case 6:
                oa2 oa2Var = (oa2) this.b;
                rx1 rx1Var2 = (rx1) this.c;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                Long l = (Long) obj;
                if (rx1Var2.f8()) {
                    dl.J(rx1Var2.getParentActivity(), rx1Var2.a(), new mv((Object) oa2Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    oa2Var.y0.h(tL_messageMediaPoll, oa2Var.g0, oa2Var.C1, arrayList, true, 0, l.longValue());
                    oa2Var.d.V(true);
                    break;
                }
            case 7:
                zp3 zp3Var = (zp3) this.b;
                zp3Var.u5(zp3Var.getMessagesController().O0((Long) this.c), (Runnable) obj, new p33(zp3Var, (fl1) this.d, (e) this.e, b2));
                break;
            case 8:
                j84 j84Var = (j84) this.b;
                String str4 = (String) this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList3 = (ArrayList) obj;
                if (str4.equals(j84Var.w)) {
                    pn.g(j84Var.J.g1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj2 = arrayList3.get(b3);
                        m57 m57Var = new m57();
                        m57Var.a = "animated_" + ((TLRPC.Document) obj2).id;
                        m57Var.b = null;
                        arrayList2.add(m57Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                h55 h55Var = (h55) this.b;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) this.c;
                jhe jheVar = (jhe) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                h55Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                h55Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                jheVar.a(tL_StarGiftAuctionState, tL_error);
                break;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
                e eVar = (e) this.c;
                String str5 = (String) this.d;
                f31 f31Var = (f31) this.e;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!atomicBoolean.get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        TLRPC.User j2 = eVar instanceof rx1 ? ((rx1) eVar).j() : null;
                        if (j2 == null || j2.self) {
                            j2 = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = j2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e R = LaunchActivity.R();
                        if (R != null && w29.M2 == null) {
                            w29 w29Var = new w29(R, mfe.w0, user4, new p75(tL_premiumGiftOption), str5, z, R.getResourceProvider());
                            w29Var.show();
                            w29.M2 = w29Var;
                        }
                    } else {
                        eVar.showDialog(new q55(eVar, tL_payments_checkedGiftCode, str5));
                    }
                    if (f31Var != null) {
                        f31Var.b();
                        break;
                    }
                }
                break;
            case 11:
                x85 x85Var = (x85) this.b;
                f31 f31Var2 = (f31) this.c;
                qhe qheVar = (qhe) this.d;
                l85 l85Var = (l85) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                f31Var2.b();
                if (qheVar != null) {
                    qheVar.a(Boolean.FALSE);
                }
                x85Var.dismiss();
                if (tL_error2 != null) {
                    an.h3(new en4(l85Var, tL_error2, (byte) 23));
                    break;
                } else {
                    x85Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) this.b;
                ke5 ke5Var = (ke5) this.c;
                String str6 = (String) this.d;
                Runnable runnable2 = (Runnable) this.e;
                ke5Var.c = (byte[]) obj;
                if (cVar.R.get(str6) == ke5Var) {
                    cVar.F0(ke5Var);
                    cVar.Z();
                }
                runnable2.run();
                break;
            case 13:
                ((e28) this.b).h((TLRPC.Message) this.c, (String) this.d, (String) this.e, (String) obj);
                break;
            case 14:
                cm8 cm8Var = (cm8) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                String str7 = (String) this.d;
                Object obj3 = this.e;
                Long l2 = (Long) obj;
                fn8 fn8Var = cm8Var.a;
                wpa.B(fn8Var.g2).t0(tL_document, str7, fn8Var.f1, null, null, fn8Var.s1.a, null, null, true, 0, 0, false, obj3, null, l2.longValue(), fn8Var.F1.getSendMonoForumPeerId(), fn8Var.F1.getSendMessageSuggestionParams());
                fn8Var.F1.k(tL_document);
                fn8Var.F1.setFieldText("");
                fn8Var.U(l2.longValue() <= 0);
                break;
            case 15:
                qm8 qm8Var = (qm8) this.b;
                lqb lqbVar = (lqb) this.c;
                ewb ewbVar = (ewb) this.d;
                ua3 ua3Var = (ua3) this.e;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        storyItem.dialogId = lqbVar.b.longValue();
                        ewb createOverlayStoryViewer = R2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(qm8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.r1 = new pm8(ewbVar, (byte) 0);
                        ewbVar.U();
                        break;
                    }
                } else {
                    q51 Q = new x51(qm8Var.C0.G0, ua3Var).Q(R.raw.story_bomb2, 36, qo6.M0(2131744056, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 16:
                an8 an8Var = (an8) this.b;
                HashSet hashSet = (HashSet) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ua3 ua3Var2 = (ua3) this.e;
                gpb gpbVar = (gpb) obj;
                boolean contains = hashSet.contains(Integer.valueOf(gpbVar.a));
                fn8 fn8Var2 = an8Var.x;
                npb npbVar = fn8Var2.w1;
                if (contains) {
                    npbVar.b(gpbVar.a, fn8Var2.f1, storyItem2);
                    a0 = qo6.a0(null, null, 2131744184, gpbVar.b);
                } else {
                    long j3 = fn8Var2.f1;
                    int i2 = gpbVar.a;
                    npbVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    npbVar.e0(i2, j3, arrayList4);
                    a0 = qo6.a0(null, null, 2131743944, gpbVar.b);
                }
                w50.w(a0, new x51(fn8Var2.G0, ua3Var2), R.raw.contact_check, 36);
                an8 an8Var2 = fn8Var2.X0;
                if (an8Var2 != null) {
                    an8Var2.a();
                    break;
                }
                break;
            case 17:
                Runnable[] runnableArr = (Runnable[]) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                TextView textView = (TextView) this.d;
                TextView textView2 = (TextView) this.e;
                Boolean bool = (Boolean) obj;
                an.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new em(textView, textView2, (byte) 25));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(d93.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    an.i3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                wm9 wm9Var = (wm9) this.b;
                kq7.w1(wm9Var.a).I0().a(-((TLRPC.Chat) this.c).id, new bx0((Object) wm9Var, obj, this.d, this.e, (byte) 19));
                break;
            case 19:
                wm9 wm9Var2 = (wm9) this.b;
                ppc ppcVar = (ppc) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                wm9Var2.dismiss();
                e38.f(mfe.w0).k(e38.X2, ppcVar, Integer.valueOf(arrayList5.size()), Integer.valueOf(hashSet2.size()), (opc) obj);
                break;
            case 20:
                pja pjaVar = (pja) this.b;
                String[] strArr = (String[]) this.c;
                String str8 = (String) this.d;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.e;
                Runnable runnable3 = (Runnable) obj;
                int i3 = pjaVar.c0;
                if (ConnectionsManager.getInstance(i3).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    q57.e0(i3).d2(true, strArr.length != 0 ? strArr[0] : "", str8, new mn7((Object) pjaVar, (Object) linkedHashSet, (Object) runnable3, (byte) 9), false);
                    break;
                }
            case 21:
                pja pjaVar2 = (pja) this.b;
                String str9 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.e;
                Runnable runnable4 = (Runnable) obj;
                int i4 = pjaVar2.c0;
                if (pjaVar2.d0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList7 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = q57.e0(i4).h0;
                    if (str9.length() <= 14) {
                        int length = str9.length();
                        int i5 = 0;
                        CharSequence charSequence = str9;
                        while (i5 < length) {
                            if (i5 < length - 1) {
                                if (charSequence.charAt(i5) == 55356) {
                                    int i6 = i5 + 1;
                                    if (charSequence.charAt(i6) >= 57339) {
                                        break;
                                    }
                                }
                                if (charSequence.charAt(i5) == 8205) {
                                    int i7 = i5 + 1;
                                    if (charSequence.charAt(i7) != 9792) {
                                        break;
                                    }
                                    charSequence = TextUtils.concat(charSequence.subSequence(0, i5), charSequence.subSequence(i5 + 2, charSequence.length()));
                                    length -= 2;
                                    i5--;
                                    i5++;
                                }
                            }
                            if (charSequence.charAt(i5) == 65039) {
                                charSequence = TextUtils.concat(charSequence.subSequence(0, i5), charSequence.subSequence(i5 + 1, charSequence.length()));
                                length--;
                                i5--;
                                i5++;
                            } else {
                                i5++;
                            }
                        }
                        ArrayList arrayList8 = hashMap2 != null ? (ArrayList) hashMap2.get(charSequence.toString()) : null;
                        if (arrayList8 != null && !arrayList8.isEmpty()) {
                            arrayList7.addAll(arrayList8);
                            int size2 = arrayList8.size();
                            for (int i8 = 0; i8 < size2; i8++) {
                                TLRPC.Document document = (TLRPC.Document) arrayList8.get(i8);
                                longSparseArray.put(document.id, document);
                            }
                            arrayList6.add(arrayList7);
                        }
                    }
                    if (hashMap2 != null && !hashMap2.isEmpty() && str9.length() > 1) {
                        q57.e0(i4).X(pja.f2, str9, false, new mv((Object) hashMap2, (Object) hashMap, (Object) arrayList6, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((s1b) this.b).F0((HashSet) this.c, (TL_stories.StoryItem) this.d, (y66) this.e, (gpb) obj);
                break;
            case 23:
                geb gebVar = (geb) this.b;
                Runnable runnable5 = (Runnable) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                jhe jheVar2 = (jhe) this.e;
                if (((Boolean) obj).booleanValue()) {
                    if (!gebVar.L) {
                        su9 su9Var = gebVar.X2;
                        if (su9Var != null) {
                            su9Var.b();
                            gebVar.X2 = null;
                        }
                        cdd cddVar = new cdd();
                        cddVar.stargift = new ArrayList<>();
                        int size3 = arrayList9.size();
                        int i9 = 0;
                        while (i9 < size3) {
                            Object obj4 = arrayList9.get(i9);
                            i9++;
                            v4c v4cVar = new v4c();
                            v4cVar.slug = ((TL_stars.StarGift) obj4).slug;
                            cddVar.stargift.add(v4cVar);
                        }
                        ConnectionsManager.getInstance(gebVar.a).sendRequestTyped(cddVar, new oc(b3), new ex0((Object) gebVar, (Object) jheVar2, (Object) arrayList9, (Object) runnable5, (byte) 16));
                        break;
                    }
                } else {
                    runnable5.run();
                    break;
                }
                break;
            case 24:
                df dfVar = (df) this.b;
                rge rgeVar = (rge) this.c;
                pe5 pe5Var = (pe5) this.e;
                String str10 = (String) this.d;
                Boolean bool2 = (Boolean) obj;
                dfVar.dismiss();
                if (bool2.booleanValue()) {
                    wz4 wz4Var = rgeVar.c;
                    if (!wz4Var.L) {
                        int i10 = rgeVar.b;
                        String str11 = rgeVar.d;
                        c0 c0Var = new c0(wz4Var, i10, b4);
                        o2d o2dVar = new o2d();
                        g4c g4cVar = new g4c();
                        g4cVar.username = str11;
                        o2dVar.collectible = g4cVar;
                        ConnectionsManager.getInstance(i10).sendRequest(o2dVar, new ed5(c0Var, b2));
                    }
                }
                if (bool2.booleanValue() || !pe5Var.m) {
                    x51 k = tge.k();
                    if (!bool2.booleanValue()) {
                        i = R.raw.error;
                    }
                    w50.w(qo6.a0(null, null, bool2.booleanValue() ? 2131750408 : 2131750407, str10), k, i, 36);
                    break;
                } else {
                    tge.j(tge.k(), "WALLET_SEND_UNCERTAIN");
                    break;
                }
                break;
            case 25:
                ((yze) this.b).j0((String) this.d, (c) this.c, (e) this.e, (String) obj);
                break;
            case 26:
                f0f f0fVar = (f0f) this.b;
                c cVar2 = (c) this.c;
                cVar2.B((String) this.d, new bx0((Object) f0fVar, obj, this.e, (Object) cVar2, (byte) 27));
                break;
            default:
                f0f f0fVar2 = (f0f) this.b;
                qhe qheVar2 = (qhe) this.c;
                hf5 hf5Var = (hf5) this.d;
                c cVar3 = (c) this.e;
                ke5 ke5Var2 = (ke5) obj;
                if (ke5Var2 == null) {
                    qheVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = ke5Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = hf5Var.n();
                        if (n.length <= 0) {
                            qheVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (hf5Var.f(bArr)) {
                        hf5.i.execute(new wi2(hf5Var, hf5Var.l(), bArr != null ? hf5.p(bArr) : "", z2, new mn7(f0fVar2, qheVar2, cVar3, hf5Var)));
                        break;
                    } else {
                        qheVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ bx0(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = obj4;
    }

    public /* synthetic */ bx0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
