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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx0 implements ege {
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
    @Override // ege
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
                    l9d l9dVar = new l9d();
                    l9dVar.peer = wp7.r1(hy0Var.b0);
                    l9dVar.webapp_req_id = str;
                    l9dVar.button_id = tL_buttonTypeRequestPeer.button_id;
                    l9dVar.requested_peers.add(wp7.r1(user));
                    ConnectionsManager.getInstance(hy0Var.Q).sendRequestTyped(l9dVar, new oc(b3), new ex0((Object) hy0Var, (Object) ey0Var, (Object) str, (Object) user, (byte) 0));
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
                tk1 tk1Var = (tk1) this.b;
                tk1Var.getClass();
                an.h3(new jn7((m28) tk1Var, this.c, this.d, this.e, (TLRPC.TL_error) obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                hh7 hh7Var = (hh7) this.c;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) this.e;
                TLRPC.User user2 = (TLRPC.User) this.d;
                TLRPC.User user3 = (TLRPC.User) obj;
                float f = ChatActivityEnterView.s9;
                if (user3 != null) {
                    l9d l9dVar2 = new l9d();
                    l9dVar2.peer = wp7.w1(chatActivityEnterView.U).q1(hh7Var.k.peer_id);
                    l9dVar2.flags |= 1;
                    l9dVar2.msg_id = hh7Var.i1();
                    l9dVar2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    l9dVar2.requested_peers.add(wp7.r1(user3));
                    ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(l9dVar2, null);
                    long j = user2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user3.id);
                    h12 h12Var = new h12(bundle, user3, user2, j);
                    qx1 qx1Var = chatActivityEnterView.H3;
                    if (qx1Var != null) {
                        qx1Var.presentFragment(h12Var);
                        break;
                    }
                }
                break;
            case 4:
                ((z72) this.b).m0((qx1) this.c, (TLRPC.TL_messageMediaGeo) this.d, (bqd) this.e, (Long) obj);
                break;
            case 5:
                ((z72) this.b).n0((qx1) this.c, (TLRPC.TL_messageMediaVenue) this.d, (bqd) this.e);
                break;
            case 6:
                na2 na2Var = (na2) this.b;
                qx1 qx1Var2 = (qx1) this.c;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                Long l = (Long) obj;
                if (qx1Var2.f8()) {
                    dl.J(qx1Var2.getParentActivity(), qx1Var2.a(), new mv((Object) na2Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    na2Var.y0.c(tL_messageMediaPoll, na2Var.g0, na2Var.C1, arrayList, true, 0, l.longValue());
                    na2Var.d.V(true);
                    break;
                }
            case 7:
                yp3 yp3Var = (yp3) this.b;
                yp3Var.u5(yp3Var.getMessagesController().O0((Long) this.c), (Runnable) obj, new o33(yp3Var, (el1) this.d, (e) this.e, b2));
                break;
            case 8:
                i84 i84Var = (i84) this.b;
                String str4 = (String) this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList3 = (ArrayList) obj;
                if (str4.equals(i84Var.w)) {
                    pn.g(i84Var.J.g1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj2 = arrayList3.get(b3);
                        y47 y47Var = new y47();
                        y47Var.a = "animated_" + ((TLRPC.Document) obj2).id;
                        y47Var.b = null;
                        arrayList2.add(y47Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                g55 g55Var = (g55) this.b;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) this.c;
                xfe xfeVar = (xfe) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                g55Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                g55Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                xfeVar.a(tL_StarGiftAuctionState, tL_error);
                break;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
                e eVar = (e) this.c;
                String str5 = (String) this.d;
                e31 e31Var = (e31) this.e;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!atomicBoolean.get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        TLRPC.User j2 = eVar instanceof qx1 ? ((qx1) eVar).j() : null;
                        if (j2 == null || j2.self) {
                            j2 = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = j2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e R = LaunchActivity.R();
                        if (R != null && w19.M2 == null) {
                            w19 w19Var = new w19(R, aee.w0, user4, new o75(tL_premiumGiftOption), str5, z, R.getResourceProvider());
                            w19Var.show();
                            w19.M2 = w19Var;
                        }
                    } else {
                        eVar.showDialog(new p55(eVar, tL_payments_checkedGiftCode, str5));
                    }
                    if (e31Var != null) {
                        e31Var.b();
                        break;
                    }
                }
                break;
            case 11:
                w85 w85Var = (w85) this.b;
                e31 e31Var2 = (e31) this.c;
                ege egeVar = (ege) this.d;
                k85 k85Var = (k85) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                e31Var2.b();
                if (egeVar != null) {
                    egeVar.a(Boolean.FALSE);
                }
                w85Var.dismiss();
                if (tL_error2 != null) {
                    an.h3(new dn4(k85Var, tL_error2, (byte) 23));
                    break;
                } else {
                    w85Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) this.b;
                je5 je5Var = (je5) this.c;
                String str6 = (String) this.d;
                Runnable runnable2 = (Runnable) this.e;
                je5Var.c = (byte[]) obj;
                if (cVar.R.get(str6) == je5Var) {
                    cVar.F0(je5Var);
                    cVar.Z();
                }
                runnable2.run();
                break;
            case 13:
                ((q18) this.b).h((TLRPC.Message) this.c, (String) this.d, (String) this.e, (String) obj);
                break;
            case 14:
                cl8 cl8Var = (cl8) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                String str7 = (String) this.d;
                Object obj3 = this.e;
                Long l2 = (Long) obj;
                fm8 fm8Var = cl8Var.a;
                xoa.B(fm8Var.g2).t0(tL_document, str7, fm8Var.f1, null, null, fm8Var.s1.a, null, null, true, 0, 0, false, obj3, null, l2.longValue(), fm8Var.F1.getSendMonoForumPeerId(), fm8Var.F1.getSendMessageSuggestionParams());
                fm8Var.F1.k(tL_document);
                fm8Var.F1.setFieldText("");
                fm8Var.U(l2.longValue() <= 0);
                break;
            case 15:
                ql8 ql8Var = (ql8) this.b;
                mpb mpbVar = (mpb) this.c;
                gvb gvbVar = (gvb) this.d;
                ta3 ta3Var = (ta3) this.e;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        storyItem.dialogId = mpbVar.b.longValue();
                        gvb createOverlayStoryViewer = R2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(ql8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.r1 = new pl8(gvbVar, (byte) 0);
                        gvbVar.U();
                        break;
                    }
                } else {
                    p51 Q = new w51(ql8Var.C0.G0, ta3Var).Q(R.raw.story_bomb2, 36, oo6.M0(2131744056, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 16:
                am8 am8Var = (am8) this.b;
                HashSet hashSet = (HashSet) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ta3 ta3Var2 = (ta3) this.e;
                hob hobVar = (hob) obj;
                boolean contains = hashSet.contains(Integer.valueOf(hobVar.a));
                fm8 fm8Var2 = am8Var.x;
                nob nobVar = fm8Var2.w1;
                if (contains) {
                    nobVar.b(hobVar.a, fm8Var2.f1, storyItem2);
                    a0 = oo6.a0(null, null, 2131744184, hobVar.b);
                } else {
                    long j3 = fm8Var2.f1;
                    int i2 = hobVar.a;
                    nobVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    nobVar.e0(i2, j3, arrayList4);
                    a0 = oo6.a0(null, null, 2131743944, hobVar.b);
                }
                w50.w(a0, new w51(fm8Var2.G0, ta3Var2), R.raw.contact_check, 36);
                am8 am8Var2 = fm8Var2.X0;
                if (am8Var2 != null) {
                    am8Var2.a();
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
                valueAnimatorArr[0].setInterpolator(c93.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    an.i3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                xl9 xl9Var = (xl9) this.b;
                wp7.w1(xl9Var.a).I0().a(-((TLRPC.Chat) this.c).id, new bx0((Object) xl9Var, obj, this.d, this.e, (byte) 19));
                break;
            case 19:
                xl9 xl9Var2 = (xl9) this.b;
                hoc hocVar = (hoc) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                xl9Var2.dismiss();
                q28.f(aee.w0).k(q28.X2, hocVar, Integer.valueOf(arrayList5.size()), Integer.valueOf(hashSet2.size()), (goc) obj);
                break;
            case 20:
                pia piaVar = (pia) this.b;
                String[] strArr = (String[]) this.c;
                String str8 = (String) this.d;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.e;
                Runnable runnable3 = (Runnable) obj;
                int i3 = piaVar.c0;
                if (ConnectionsManager.getInstance(i3).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    c57.e0(i3).d2(true, strArr.length != 0 ? strArr[0] : "", str8, new xm7((Object) piaVar, (Object) linkedHashSet, (Object) runnable3, (byte) 9), false);
                    break;
                }
            case 21:
                pia piaVar2 = (pia) this.b;
                String str9 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.e;
                Runnable runnable4 = (Runnable) obj;
                int i4 = piaVar2.c0;
                if (piaVar2.d0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList7 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = c57.e0(i4).h0;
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
                        c57.e0(i4).X(pia.f2, str9, false, new mv((Object) hashMap2, (Object) hashMap, (Object) arrayList6, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((t0b) this.b).F0((HashSet) this.c, (TL_stories.StoryItem) this.d, (w66) this.e, (hob) obj);
                break;
            case 23:
                hdb hdbVar = (hdb) this.b;
                Runnable runnable5 = (Runnable) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                xfe xfeVar2 = (xfe) this.e;
                if (((Boolean) obj).booleanValue()) {
                    if (!hdbVar.L) {
                        tt9 tt9Var = hdbVar.X2;
                        if (tt9Var != null) {
                            tt9Var.b();
                            hdbVar.X2 = null;
                        }
                        sbd sbdVar = new sbd();
                        sbdVar.stargift = new ArrayList<>();
                        int size3 = arrayList9.size();
                        int i9 = 0;
                        while (i9 < size3) {
                            Object obj4 = arrayList9.get(i9);
                            i9++;
                            o3c o3cVar = new o3c();
                            o3cVar.slug = ((TL_stars.StarGift) obj4).slug;
                            sbdVar.stargift.add(o3cVar);
                        }
                        ConnectionsManager.getInstance(hdbVar.a).sendRequestTyped(sbdVar, new oc(b3), new ex0((Object) hdbVar, (Object) xfeVar2, (Object) arrayList9, (Object) runnable5, (byte) 16));
                        break;
                    }
                } else {
                    runnable5.run();
                    break;
                }
                break;
            case 24:
                df dfVar = (df) this.b;
                efe efeVar = (efe) this.c;
                oe5 oe5Var = (oe5) this.e;
                String str10 = (String) this.d;
                Boolean bool2 = (Boolean) obj;
                dfVar.dismiss();
                if (bool2.booleanValue()) {
                    vz4 vz4Var = efeVar.c;
                    if (!vz4Var.L) {
                        int i10 = efeVar.b;
                        String str11 = efeVar.d;
                        c0 c0Var = new c0(vz4Var, i10, b4);
                        g1d g1dVar = new g1d();
                        z2c z2cVar = new z2c();
                        z2cVar.username = str11;
                        g1dVar.collectible = z2cVar;
                        ConnectionsManager.getInstance(i10).sendRequest(g1dVar, new dd5(c0Var, b2));
                    }
                }
                if (bool2.booleanValue() || !oe5Var.m) {
                    w51 k = gfe.k();
                    if (!bool2.booleanValue()) {
                        i = R.raw.error;
                    }
                    w50.w(oo6.a0(null, null, bool2.booleanValue() ? 2131750408 : 2131750407, str10), k, i, 36);
                    break;
                } else {
                    gfe.j(gfe.k(), "WALLET_SEND_UNCERTAIN");
                    break;
                }
                break;
            case 25:
                ((kye) this.b).j0((String) this.d, (c) this.c, (e) this.e, (String) obj);
                break;
            case 26:
                rye ryeVar = (rye) this.b;
                c cVar2 = (c) this.c;
                cVar2.B((String) this.d, new bx0((Object) ryeVar, obj, this.e, (Object) cVar2, (byte) 27));
                break;
            default:
                rye ryeVar2 = (rye) this.b;
                ege egeVar2 = (ege) this.c;
                ff5 ff5Var = (ff5) this.d;
                c cVar3 = (c) this.e;
                je5 je5Var2 = (je5) obj;
                if (je5Var2 == null) {
                    egeVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = je5Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = ff5Var.n();
                        if (n.length <= 0) {
                            egeVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (ff5Var.f(bArr)) {
                        ff5.i.execute(new vi2(ff5Var, ff5Var.l(), bArr != null ? ff5.p(bArr) : "", z2, new xm7(ryeVar2, egeVar2, cVar3, ff5Var)));
                        break;
                    } else {
                        egeVar2.a("STORAGE_OLD_PUBLIC_KEY");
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
