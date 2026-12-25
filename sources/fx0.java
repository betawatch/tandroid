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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_fragment_getCollectibleInfo;
import org.telegram.tlgen.TLMethod_messages_sendBotRequestedPeer;
import org.telegram.tlgen.TLMethod_payments_craftStarGift;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx0 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fx0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0209, code lost:
    
        if (r6.charAt(r11) <= 57343) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0223, code lost:
    
        if (r6.charAt(r11) != 9794) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // cxc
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
                ly0 ly0Var = (ly0) this.b;
                iy0 iy0Var = (iy0) this.c;
                String str = (String) this.d;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) this.e;
                TLRPC.User user = (TLRPC.User) obj;
                if (user == null) {
                    ly0Var.u(iy0Var, "requested_chat_failed", ly0.x(str, "req_id"));
                    break;
                } else {
                    TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer = new TLMethod_messages_sendBotRequestedPeer();
                    tLMethod_messages_sendBotRequestedPeer.peer = cq7.r1(ly0Var.b0);
                    tLMethod_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tLMethod_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tLMethod_messages_sendBotRequestedPeer.requested_peers.add(cq7.r1(user));
                    ConnectionsManager.getInstance(ly0Var.Q).sendRequestTyped(tLMethod_messages_sendBotRequestedPeer, new oc(b3), new ix0((Object) ly0Var, (Object) iy0Var, (Object) str, (Object) user, (byte) 0));
                    ly0Var.u(iy0Var, "requested_chat_sent", ly0.x(str, "req_id"));
                    break;
                }
            case 1:
                ly0 ly0Var2 = (ly0) this.b;
                iy0 iy0Var2 = (iy0) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                if (((Boolean) obj).booleanValue()) {
                    ly0Var2.p0.b(str2, str3);
                    ly0Var2.u(iy0Var2, "file_download_requested", ly0.x("downloading", "status"));
                    break;
                } else {
                    ly0Var2.u(iy0Var2, "file_download_requested", ly0.x("cancelled", "status"));
                    break;
                }
            case 2:
                yk1 yk1Var = (yk1) this.b;
                yk1Var.getClass();
                cn.g3(new rn7((Object) yk1Var, this.c, this.d, this.e, obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                qh7 qh7Var = (qh7) this.c;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) this.e;
                TLRPC.User user2 = (TLRPC.User) this.d;
                TLRPC.User user3 = (TLRPC.User) obj;
                float f = ChatActivityEnterView.s9;
                if (user3 != null) {
                    TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer2 = new TLMethod_messages_sendBotRequestedPeer();
                    tLMethod_messages_sendBotRequestedPeer2.peer = cq7.w1(chatActivityEnterView.U).q1(qh7Var.k.peer_id);
                    tLMethod_messages_sendBotRequestedPeer2.flags |= 1;
                    tLMethod_messages_sendBotRequestedPeer2.msg_id = qh7Var.i1();
                    tLMethod_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tLMethod_messages_sendBotRequestedPeer2.requested_peers.add(cq7.r1(user3));
                    ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(tLMethod_messages_sendBotRequestedPeer2, null);
                    long j = user2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user3.id);
                    n12 n12Var = new n12(bundle, user3, user2, j);
                    wx1 wx1Var = chatActivityEnterView.H3;
                    if (wx1Var != null) {
                        wx1Var.presentFragment(n12Var);
                        break;
                    }
                }
                break;
            case 4:
                ((f82) this.b).l0((wx1) this.c, (TLRPC.TL_messageMediaGeo) this.d, (z6c) this.e, (Long) obj);
                break;
            case 5:
                ((f82) this.b).m0((wx1) this.c, (TLRPC.TL_messageMediaVenue) this.d, (z6c) this.e);
                break;
            case 6:
                ta2 ta2Var = (ta2) this.b;
                wx1 wx1Var2 = (wx1) this.c;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                Long l = (Long) obj;
                if (wx1Var2.c8()) {
                    el.J(wx1Var2.getParentActivity(), wx1Var2.a(), new ov((Object) ta2Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    ta2Var.y0.a(tL_messageMediaPoll, ta2Var.g0, ta2Var.C1, arrayList, true, 0, l.longValue());
                    ta2Var.d.V(true);
                    break;
                }
            case 7:
                eq3 eq3Var = (eq3) this.b;
                eq3Var.u5(eq3Var.getMessagesController().O0((Long) this.c), (Runnable) obj, new v33(eq3Var, (jl1) this.d, (e) this.e, b2));
                break;
            case 8:
                n84 n84Var = (n84) this.b;
                String str4 = (String) this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList3 = (ArrayList) obj;
                if (str4.equals(n84Var.w)) {
                    rn.g(n84Var.J.g1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj2 = arrayList3.get(b3);
                        e57 e57Var = new e57();
                        e57Var.a = "animated_" + ((TLRPC.Document) obj2).id;
                        e57Var.b = null;
                        arrayList2.add(e57Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                k55 k55Var = (k55) this.b;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) this.c;
                vwc vwcVar = (vwc) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                k55Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                k55Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                vwcVar.a(tL_StarGiftAuctionState, tL_error);
                break;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
                e eVar = (e) this.c;
                String str5 = (String) this.d;
                j31 j31Var = (j31) this.e;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!atomicBoolean.get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        TLRPC.User j2 = eVar instanceof wx1 ? ((wx1) eVar).j() : null;
                        if (j2 == null || j2.self) {
                            j2 = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = j2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e R = LaunchActivity.R();
                        if (R != null && a29.M2 == null) {
                            a29 a29Var = new a29(R, yuc.w0, user4, new s75(tL_premiumGiftOption), str5, z, R.getResourceProvider());
                            a29Var.show();
                            a29.M2 = a29Var;
                        }
                    } else {
                        eVar.showDialog(new t55(eVar, tL_payments_checkedGiftCode, str5));
                    }
                    if (j31Var != null) {
                        j31Var.b();
                        break;
                    }
                }
                break;
            case 11:
                b95 b95Var = (b95) this.b;
                j31 j31Var2 = (j31) this.c;
                cxc cxcVar = (cxc) this.d;
                o85 o85Var = (o85) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                j31Var2.b();
                if (cxcVar != null) {
                    cxcVar.a(Boolean.FALSE);
                }
                b95Var.dismiss();
                if (tL_error2 != null) {
                    cn.g3(new jn4(o85Var, tL_error2, (byte) 23));
                    break;
                } else {
                    b95Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) this.b;
                ne5 ne5Var = (ne5) this.c;
                String str6 = (String) this.d;
                Runnable runnable2 = (Runnable) this.e;
                ne5Var.c = (byte[]) obj;
                if (cVar.R.get(str6) == ne5Var) {
                    cVar.F0(ne5Var);
                    cVar.Z();
                }
                runnable2.run();
                break;
            case 13:
                ((w18) this.b).h((TLRPC.Message) this.c, (String) this.d, (String) this.e, (String) obj);
                break;
            case 14:
                gl8 gl8Var = (gl8) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                String str7 = (String) this.d;
                Object obj3 = this.e;
                Long l2 = (Long) obj;
                jm8 jm8Var = gl8Var.a;
                epa.B(jm8Var.g2).t0(tL_document, str7, jm8Var.f1, null, null, jm8Var.s1.a, null, null, true, 0, 0, false, obj3, null, l2.longValue(), jm8Var.F1.getSendMonoForumPeerId(), jm8Var.F1.getSendMessageSuggestionParams());
                jm8Var.F1.k(tL_document);
                jm8Var.F1.setFieldText("");
                jm8Var.U(l2.longValue() <= 0);
                break;
            case 15:
                ul8 ul8Var = (ul8) this.b;
                tpb tpbVar = (tpb) this.c;
                nvb nvbVar = (nvb) this.d;
                ab3 ab3Var = (ab3) this.e;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        storyItem.dialogId = tpbVar.b.longValue();
                        nvb createOverlayStoryViewer = R2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(ul8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.r1 = new tl8(nvbVar, (byte) 0);
                        nvbVar.U();
                        break;
                    }
                } else {
                    u51 Q = new b61(ul8Var.C0.G0, ab3Var).Q(R.raw.story_bomb2, 36, uo6.M0(2131744056, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 16:
                em8 em8Var = (em8) this.b;
                HashSet hashSet = (HashSet) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ab3 ab3Var2 = (ab3) this.e;
                oob oobVar = (oob) obj;
                boolean contains = hashSet.contains(Integer.valueOf(oobVar.a));
                jm8 jm8Var2 = em8Var.x;
                uob uobVar = jm8Var2.w1;
                if (contains) {
                    uobVar.b(oobVar.a, jm8Var2.f1, storyItem2);
                    a0 = uo6.a0(null, null, 2131744184, oobVar.b);
                } else {
                    long j3 = jm8Var2.f1;
                    int i2 = oobVar.a;
                    uobVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    uobVar.e0(i2, j3, arrayList4);
                    a0 = uo6.a0(null, null, 2131743944, oobVar.b);
                }
                y50.w(a0, new b61(jm8Var2.G0, ab3Var2), R.raw.contact_check, 36);
                em8 em8Var2 = jm8Var2.X0;
                if (em8Var2 != null) {
                    em8Var2.a();
                    break;
                }
                break;
            case 17:
                Runnable[] runnableArr = (Runnable[]) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                TextView textView = (TextView) this.d;
                TextView textView2 = (TextView) this.e;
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
                valueAnimatorArr[0].setInterpolator(k93.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    cn.h3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                cm9 cm9Var = (cm9) this.b;
                cq7.w1(cm9Var.a).I0().a(-((TLRPC.Chat) this.c).id, new fx0((Object) cm9Var, obj, this.d, this.e, (byte) 19));
                break;
            case 19:
                cm9 cm9Var2 = (cm9) this.b;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                cm9Var2.dismiss();
                v28.f(yuc.w0).k(v28.X2, tL_premium_myBoosts, Integer.valueOf(arrayList5.size()), Integer.valueOf(hashSet2.size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 20:
                xia xiaVar = (xia) this.b;
                String[] strArr = (String[]) this.c;
                String str8 = (String) this.d;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.e;
                Runnable runnable3 = (Runnable) obj;
                int i3 = xiaVar.c0;
                if (ConnectionsManager.getInstance(i3).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    i57.e0(i3).d2(true, strArr.length != 0 ? strArr[0] : "", str8, new z08((Object) xiaVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
                    break;
                }
            case 21:
                xia xiaVar2 = (xia) this.b;
                String str9 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.e;
                Runnable runnable4 = (Runnable) obj;
                int i4 = xiaVar2.c0;
                if (xiaVar2.d0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList7 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = i57.e0(i4).h0;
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
                        i57.e0(i4).X(xia.f2, str9, false, new ov((Object) hashMap2, (Object) hashMap, (Object) arrayList6, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((a1b) this.b).F0((HashSet) this.c, (TL_stories.StoryItem) this.d, (d76) this.e, (oob) obj);
                break;
            case 23:
                ndb ndbVar = (ndb) this.b;
                Runnable runnable5 = (Runnable) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                vwc vwcVar2 = (vwc) this.e;
                if (((Boolean) obj).booleanValue()) {
                    if (!ndbVar.L) {
                        xt9 xt9Var = ndbVar.X2;
                        if (xt9Var != null) {
                            xt9Var.b();
                            ndbVar.X2 = null;
                        }
                        TLMethod_payments_craftStarGift tLMethod_payments_craftStarGift = new TLMethod_payments_craftStarGift();
                        int size3 = arrayList9.size();
                        int i9 = 0;
                        while (i9 < size3) {
                            Object obj4 = arrayList9.get(i9);
                            i9++;
                            TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                            tL_inputSavedStarGiftSlug.slug = ((TL_stars.StarGift) obj4).slug;
                            tLMethod_payments_craftStarGift.stargift.add(tL_inputSavedStarGiftSlug);
                        }
                        ConnectionsManager.getInstance(ndbVar.a).sendRequestTyped(tLMethod_payments_craftStarGift, new oc(b3), new ix0((Object) ndbVar, (Object) vwcVar2, (Object) arrayList9, (Object) runnable5, (byte) 15));
                        break;
                    }
                } else {
                    runnable5.run();
                    break;
                }
                break;
            case 24:
                ef efVar = (ef) this.b;
                dwc dwcVar = (dwc) this.c;
                se5 se5Var = (se5) this.e;
                String str10 = (String) this.d;
                Boolean bool2 = (Boolean) obj;
                efVar.dismiss();
                if (bool2.booleanValue()) {
                    a05 a05Var = dwcVar.c;
                    if (!a05Var.L) {
                        int i10 = dwcVar.b;
                        String str11 = dwcVar.d;
                        c0 c0Var = new c0(a05Var, i10, b4);
                        TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = str11;
                        tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        ConnectionsManager.getInstance(i10).sendRequest(tLMethod_fragment_getCollectibleInfo, new hd5(c0Var, b2));
                    }
                }
                if (bool2.booleanValue() || !se5Var.m) {
                    b61 k = fwc.k();
                    if (!bool2.booleanValue()) {
                        i = R.raw.error;
                    }
                    y50.w(uo6.a0(null, null, bool2.booleanValue() ? 2131750408 : 2131750407, str10), k, i, 36);
                    break;
                } else {
                    fwc.j(fwc.k(), "WALLET_SEND_UNCERTAIN");
                    break;
                }
                break;
            case 25:
                ((hfd) this.b).i0((String) this.d, (c) this.c, (e) this.e, (String) obj);
                break;
            case 26:
                pfd pfdVar = (pfd) this.b;
                c cVar2 = (c) this.c;
                cVar2.B((String) this.d, new fx0((Object) pfdVar, obj, this.e, (Object) cVar2, (byte) 27));
                break;
            default:
                pfd pfdVar2 = (pfd) this.b;
                cxc cxcVar2 = (cxc) this.c;
                lf5 lf5Var = (lf5) this.d;
                c cVar3 = (c) this.e;
                ne5 ne5Var2 = (ne5) obj;
                if (ne5Var2 == null) {
                    cxcVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = ne5Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = lf5Var.n();
                        if (n.length <= 0) {
                            cxcVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (lf5Var.f(bArr)) {
                        lf5.i.execute(new dj2(lf5Var, lf5Var.l(), bArr != null ? lf5.p(bArr) : "", z2, new z08(pfdVar2, cxcVar2, cVar3, lf5Var)));
                        break;
                    } else {
                        cxcVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ fx0(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = obj4;
    }

    public /* synthetic */ fx0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
