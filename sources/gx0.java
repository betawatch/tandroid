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
import org.telegram.tlgen.TLMethod_messages_sendBotRequestedPeer;
import org.telegram.tlgen.TLMethod_payments_craftStarGift;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx0 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gx0(ChatActivityEnterView chatActivityEnterView, fi7 fi7Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = fi7Var;
        this.e = tL_buttonTypeRequestPeer;
        this.d = user;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0164, code lost:
    
        if (r10.charAt(r11) <= 57343) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017e, code lost:
    
        if (r10.charAt(r11) != 9794) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        String a0;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                my0 my0Var = (my0) obj5;
                jy0 jy0Var = (jy0) obj4;
                String str = (String) obj3;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (user == null) {
                    my0Var.u(jy0Var, "requested_chat_failed", my0.x(str, "req_id"));
                    break;
                } else {
                    TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer = new TLMethod_messages_sendBotRequestedPeer();
                    tLMethod_messages_sendBotRequestedPeer.peer = pq7.q1(my0Var.b0);
                    tLMethod_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tLMethod_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tLMethod_messages_sendBotRequestedPeer.requested_peers.add(pq7.q1(user));
                    ConnectionsManager.getInstance(my0Var.Q).sendRequestTyped(tLMethod_messages_sendBotRequestedPeer, new oc(b3), new jx0((Object) my0Var, (Object) jy0Var, (Object) str, (Object) user, (byte) 0));
                    my0Var.u(jy0Var, "requested_chat_sent", my0.x(str, "req_id"));
                    break;
                }
            case 1:
                my0 my0Var2 = (my0) obj5;
                jy0 jy0Var2 = (jy0) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    my0Var2.p0.b(str2, str3);
                    my0Var2.u(jy0Var2, "file_download_requested", my0.x("downloading", "status"));
                    break;
                } else {
                    my0Var2.u(jy0Var2, "file_download_requested", my0.x("cancelled", "status"));
                    break;
                }
            case 2:
                al1 al1Var = (al1) obj5;
                al1Var.getClass();
                cn.g3(new fo7((Object) al1Var, obj4, obj3, obj2, obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                fi7 fi7Var = (fi7) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                float f = ChatActivityEnterView.s9;
                if (user3 != null) {
                    TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer2 = new TLMethod_messages_sendBotRequestedPeer();
                    tLMethod_messages_sendBotRequestedPeer2.peer = pq7.v1(chatActivityEnterView.U).p1(fi7Var.k.peer_id);
                    tLMethod_messages_sendBotRequestedPeer2.flags |= 1;
                    tLMethod_messages_sendBotRequestedPeer2.msg_id = fi7Var.i1();
                    tLMethod_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tLMethod_messages_sendBotRequestedPeer2.requested_peers.add(pq7.q1(user3));
                    ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(tLMethod_messages_sendBotRequestedPeer2, null);
                    long j = user2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user3.id);
                    p12 p12Var = new p12(bundle, user3, user2, j);
                    yx1 yx1Var = chatActivityEnterView.H3;
                    if (yx1Var != null) {
                        yx1Var.presentFragment(p12Var);
                        break;
                    }
                }
                break;
            case 4:
                ((h82) obj5).l0((yx1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (h8c) obj2, (Long) obj);
                break;
            case 5:
                ((h82) obj5).m0((yx1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (h8c) obj2);
                break;
            case 6:
                va2 va2Var = (va2) obj5;
                yx1 yx1Var2 = (yx1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (yx1Var2.b8()) {
                    el.J(yx1Var2.getParentActivity(), yx1Var2.a(), new ov((Object) va2Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    va2Var.y0.a(tL_messageMediaPoll, va2Var.g0, va2Var.C1, arrayList, true, 0, l.longValue());
                    va2Var.d.V(true);
                    break;
                }
            case 7:
                gq3 gq3Var = (gq3) obj5;
                gq3Var.u5(gq3Var.getMessagesController().N0((Long) obj4), (Runnable) obj, new x33(gq3Var, (ll1) obj3, (e) obj2, b2));
                break;
            case 8:
                p84 p84Var = (p84) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(p84Var.w)) {
                    rn.g(p84Var.J.g1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj6 = arrayList3.get(b3);
                        t57 t57Var = new t57();
                        t57Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        t57Var.b = null;
                        arrayList2.add(t57Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                m55 m55Var = (m55) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                m55Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                m55Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((dyc) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
                break;
            case 10:
                e eVar = (e) obj4;
                String str4 = (String) obj3;
                l31 l31Var = (l31) obj2;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!((AtomicBoolean) obj5).get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        TLRPC.User j2 = eVar instanceof yx1 ? ((yx1) eVar).j() : null;
                        if (j2 == null || j2.self) {
                            j2 = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = j2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e R = LaunchActivity.R();
                        if (R != null && a39.M2 == null) {
                            a39 a39Var = new a39(R, hwc.w0, user4, new v75(tL_premiumGiftOption), str4, z, R.getResourceProvider());
                            a39Var.show();
                            a39.M2 = a39Var;
                        }
                    } else {
                        eVar.showDialog(new v55(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (l31Var != null) {
                        l31Var.b();
                        break;
                    }
                }
                break;
            case 11:
                c95 c95Var = (c95) obj5;
                kyc kycVar = (kyc) obj3;
                q85 q85Var = (q85) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((l31) obj4).b();
                if (kycVar != null) {
                    kycVar.a(Boolean.FALSE);
                }
                c95Var.dismiss();
                if (tL_error != null) {
                    cn.g3(new ln4(q85Var, tL_error, (byte) 23));
                    break;
                } else {
                    c95Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                re5 re5Var = (re5) obj4;
                Runnable runnable2 = (Runnable) obj2;
                re5Var.c = (byte[]) obj;
                if (cVar.R.get((String) obj3) == re5Var) {
                    cVar.F0(re5Var);
                    cVar.Z();
                }
                runnable2.run();
                break;
            case 13:
                ((j28) obj5).h((TLRPC.Message) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 14:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                jn8 jn8Var = ((gm8) obj5).a;
                eqa.B(jn8Var.g2).t0(tL_document, (String) obj3, jn8Var.f1, null, null, jn8Var.s1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), jn8Var.F1.getSendMonoForumPeerId(), jn8Var.F1.getSendMessageSuggestionParams());
                jn8Var.F1.k(tL_document);
                jn8Var.F1.setFieldText("");
                jn8Var.U(l2.longValue() <= 0);
                break;
            case 15:
                um8 um8Var = (um8) obj5;
                sqb sqbVar = (sqb) obj4;
                lwb lwbVar = (lwb) obj3;
                cb3 cb3Var = (cb3) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        storyItem.dialogId = sqbVar.b.longValue();
                        lwb createOverlayStoryViewer = R2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(um8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.r1 = new tm8(lwbVar, (byte) 0);
                        lwbVar.U();
                        break;
                    }
                } else {
                    w51 Q = new d61(um8Var.C0.G0, cb3Var).Q(R.raw.story_bomb2, 36, xo6.M0(2131744053, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 16:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                cb3 cb3Var2 = (cb3) obj2;
                npb npbVar = (npb) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(npbVar.a));
                jn8 jn8Var2 = ((en8) obj5).x;
                upb upbVar = jn8Var2.w1;
                if (contains) {
                    upbVar.b(npbVar.a, jn8Var2.f1, storyItem2);
                    a0 = xo6.a0(null, null, 2131744181, npbVar.b);
                } else {
                    long j3 = jn8Var2.f1;
                    int i = npbVar.a;
                    upbVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    upbVar.e0(i, j3, arrayList4);
                    a0 = xo6.a0(null, null, 2131743941, npbVar.b);
                }
                y50.w(a0, new d61(jn8Var2.G0, cb3Var2), R.raw.contact_check, 36);
                en8 en8Var = jn8Var2.X0;
                if (en8Var != null) {
                    en8Var.a();
                    break;
                }
                break;
            case 17:
                Runnable[] runnableArr = (Runnable[]) obj5;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                Boolean bool = (Boolean) obj;
                cn.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new gm(textView, textView2, (byte) 25));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(m93.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    cn.h3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                cn9 cn9Var = (cn9) obj5;
                pq7.v1(cn9Var.a).H0().a(-((TLRPC.Chat) obj4).id, new gx0((Object) cn9Var, obj, obj3, obj2, (byte) 19));
                break;
            case 19:
                ((cn9) obj5).dismiss();
                j38.f(hwc.w0).k(j38.X2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 20:
                xja xjaVar = (xja) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i2 = xjaVar.c0;
                if (ConnectionsManager.getInstance(i2).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    x57.e0(i2).d2(true, strArr.length != 0 ? strArr[0] : "", str5, new n18((Object) xjaVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
                    break;
                }
            case 21:
                xja xjaVar2 = (xja) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i3 = xjaVar2.c0;
                if (xjaVar2.d0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = x57.e0(i3).h0;
                    if (str6.length() <= 14) {
                        int length = str6.length();
                        int i4 = 0;
                        CharSequence charSequence = str6;
                        while (i4 < length) {
                            if (i4 < length - 1) {
                                if (charSequence.charAt(i4) == 55356) {
                                    int i5 = i4 + 1;
                                    if (charSequence.charAt(i5) >= 57339) {
                                        break;
                                    }
                                }
                                if (charSequence.charAt(i4) == 8205) {
                                    int i6 = i4 + 1;
                                    if (charSequence.charAt(i6) != 9792) {
                                        break;
                                    }
                                    charSequence = TextUtils.concat(charSequence.subSequence(0, i4), charSequence.subSequence(i4 + 2, charSequence.length()));
                                    length -= 2;
                                    i4--;
                                    i4++;
                                }
                            }
                            if (charSequence.charAt(i4) == 65039) {
                                charSequence = TextUtils.concat(charSequence.subSequence(0, i4), charSequence.subSequence(i4 + 1, charSequence.length()));
                                length--;
                                i4--;
                                i4++;
                            } else {
                                i4++;
                            }
                        }
                        ArrayList arrayList7 = hashMap2 != null ? (ArrayList) hashMap2.get(charSequence.toString()) : null;
                        if (arrayList7 != null && !arrayList7.isEmpty()) {
                            arrayList6.addAll(arrayList7);
                            int size2 = arrayList7.size();
                            for (int i7 = 0; i7 < size2; i7++) {
                                TLRPC.Document document = (TLRPC.Document) arrayList7.get(i7);
                                longSparseArray.put(document.id, document);
                            }
                            arrayList5.add(arrayList6);
                        }
                    }
                    if (hashMap2 != null && !hashMap2.isEmpty() && str6.length() > 1) {
                        x57.e0(i3).X(xja.f2, str6, false, new ov((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((a2b) obj5).F0((HashSet) obj4, (TL_stories.StoryItem) obj3, (g76) obj2, (npb) obj);
                break;
            case 23:
                meb mebVar = (meb) obj5;
                Runnable runnable5 = (Runnable) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                dyc dycVar = (dyc) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (!mebVar.L) {
                        xu9 xu9Var = mebVar.X2;
                        if (xu9Var != null) {
                            xu9Var.b();
                            mebVar.X2 = null;
                        }
                        TLMethod_payments_craftStarGift tLMethod_payments_craftStarGift = new TLMethod_payments_craftStarGift();
                        int size3 = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            Object obj7 = arrayList8.get(i8);
                            i8++;
                            TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                            tL_inputSavedStarGiftSlug.slug = ((TL_stars.StarGift) obj7).slug;
                            tLMethod_payments_craftStarGift.stargift.add(tL_inputSavedStarGiftSlug);
                        }
                        ConnectionsManager.getInstance(mebVar.a).sendRequestTyped(tLMethod_payments_craftStarGift, new oc(b3), new jx0((Object) mebVar, (Object) dycVar, (Object) arrayList8, (Object) runnable5, (byte) 15));
                        break;
                    }
                } else {
                    runnable5.run();
                    break;
                }
                break;
            case 24:
                ((pgd) obj5).i0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 25:
                c cVar2 = (c) obj4;
                cVar2.B((String) obj3, new gx0(obj5, obj, obj2, (Object) cVar2, (byte) 26));
                break;
            default:
                wgd wgdVar = (wgd) obj5;
                kyc kycVar2 = (kyc) obj4;
                pf5 pf5Var = (pf5) obj3;
                c cVar3 = (c) obj2;
                re5 re5Var2 = (re5) obj;
                if (re5Var2 == null) {
                    kycVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = re5Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = pf5Var.n();
                        if (n.length <= 0) {
                            kycVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (pf5Var.f(bArr)) {
                        pf5.i.execute(new fj2(pf5Var, pf5Var.l(), bArr != null ? pf5.p(bArr) : "", z2, new n18(wgdVar, kycVar2, cVar3, pf5Var)));
                        break;
                    } else {
                        kycVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ gx0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ gx0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
