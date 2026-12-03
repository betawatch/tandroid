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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv0 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ iv0(ChatActivityEnterView chatActivityEnterView, s87 s87Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = s87Var;
        this.e = tL_buttonTypeRequestPeer;
        this.d = user;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0104, code lost:
    
        if (r10.charAt(r11) <= 57343) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x011e, code lost:
    
        if (r10.charAt(r11) != 9794) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // pic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        String a0;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 0;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                ow0 ow0Var = (ow0) obj5;
                mw0 mw0Var = (mw0) obj4;
                String str = (String) obj3;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (user == null) {
                    ow0Var.u(mw0Var, "requested_chat_failed", ow0.x(str, "req_id"));
                    break;
                } else {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer.peer = yg7.n1(ow0Var.V);
                    tL_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tL_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tL_messages_sendBotRequestedPeer.requested_peers.add(yg7.n1(user));
                    ConnectionsManager.getInstance(ow0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new pc(b3), new lv0((Object) ow0Var, (Object) mw0Var, (Object) str, (Object) user, (byte) 0));
                    ow0Var.u(mw0Var, "requested_chat_sent", ow0.x(str, "req_id"));
                    break;
                }
            case 1:
                ow0 ow0Var2 = (ow0) obj5;
                mw0 mw0Var2 = (mw0) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    ow0Var2.m0.b(str2, str3);
                    ow0Var2.u(mw0Var2, "file_download_requested", ow0.x("downloading", "status"));
                    break;
                } else {
                    ow0Var2.u(mw0Var2, "file_download_requested", ow0.x("cancelled", "status"));
                    break;
                }
            case 2:
                xi1 xi1Var = (xi1) obj5;
                xi1Var.getClass();
                ol.d3(new oe7((Object) xi1Var, obj4, obj3, obj2, obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                s87 s87Var = (s87) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                int i = ChatActivityEnterView.Y7;
                if (user3 != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer2 = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer2.peer = yg7.s1(chatActivityEnterView.R).m1(s87Var.k.peer_id);
                    tL_messages_sendBotRequestedPeer2.flags |= 1;
                    tL_messages_sendBotRequestedPeer2.msg_id = s87Var.e1();
                    tL_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tL_messages_sendBotRequestedPeer2.requested_peers.add(yg7.n1(user3));
                    ConnectionsManager.getInstance(chatActivityEnterView.R).sendRequest(tL_messages_sendBotRequestedPeer2, null);
                    long j = user2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user3.id);
                    nz1 nz1Var = new nz1(bundle, user3, user2, j);
                    bw1 bw1Var = chatActivityEnterView.E3;
                    if (bw1Var != null) {
                        bw1Var.presentFragment(nz1Var);
                        break;
                    }
                }
                break;
            case 4:
                ((c62) obj5).l0((bw1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (rtb) obj2, (Long) obj);
                break;
            case 5:
                ((c62) obj5).m0((bw1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (rtb) obj2);
                break;
            case 6:
                o82 o82Var = (o82) obj5;
                bw1 bw1Var2 = (bw1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (bw1Var2.W7()) {
                    qj.J(bw1Var2.getParentActivity(), bw1Var2.a(), new au((Object) o82Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    o82Var.v0.a(tL_messageMediaPoll, o82Var.d0, o82Var.z1, arrayList, true, 0, l.longValue());
                    o82Var.d.W(true);
                    break;
                }
            case 7:
                rl3 rl3Var = (rl3) obj5;
                rl3Var.m5(rl3Var.getMessagesController().M0((Long) obj4), (Runnable) obj, new dx2(rl3Var, (hj1) obj3, (e) obj2, b2));
                break;
            case 8:
                r34 r34Var = (r34) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(r34Var.w)) {
                    dm.g(r34Var.G.d1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj6 = arrayList3.get(b3);
                        cw6 cw6Var = new cw6();
                        cw6Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        cw6Var.b = null;
                        arrayList2.add(cw6Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                wy4 wy4Var = (wy4) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                wy4Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                wy4Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((iic) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
                break;
            case 10:
                e eVar = (e) obj4;
                String str4 = (String) obj3;
                j11 j11Var = (j11) obj2;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!((AtomicBoolean) obj5).get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        TLRPC.User i2 = eVar instanceof bw1 ? ((bw1) eVar).i() : null;
                        if (i2 == null || i2.self) {
                            i2 = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = i2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e Q = LaunchActivity.Q();
                        if (Q != null && cr8.J2 == null) {
                            cr8 cr8Var = new cr8(Q, xgc.t0, user4, new xz4(tL_premiumGiftOption), str4, z, Q.getResourceProvider());
                            cr8Var.show();
                            cr8.J2 = cr8Var;
                        }
                    } else {
                        eVar.showDialog(new bz4(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (j11Var != null) {
                        j11Var.b();
                        break;
                    }
                }
                break;
            case 11:
                g15 g15Var = (g15) obj5;
                pic picVar = (pic) obj3;
                u05 u05Var = (u05) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((j11) obj4).b();
                if (picVar != null) {
                    picVar.a(Boolean.FALSE);
                }
                g15Var.dismiss();
                if (tL_error != null) {
                    ol.d3(new ii4(u05Var, tL_error, (byte) 10));
                    break;
                } else {
                    g15Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                e65 e65Var = (e65) obj4;
                Runnable runnable2 = (Runnable) obj2;
                e65Var.c = (byte[]) obj;
                if (cVar.Q.get((String) obj3) == e65Var) {
                    cVar.B0(e65Var);
                    cVar.W();
                }
                runnable2.run();
                break;
            case 13:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                nb8 nb8Var = ((ia8) obj5).a;
                cda.B(nb8Var.w2).t0(tL_document, (String) obj3, nb8Var.v1, null, null, nb8Var.I1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), nb8Var.V1.getSendMonoForumPeerId(), nb8Var.V1.getSendMessageSuggestionParams());
                nb8Var.V1.j(tL_document);
                nb8Var.V1.setFieldText("");
                nb8Var.c0(l2.longValue() <= 0);
                break;
            case 14:
                wa8 wa8Var = (wa8) obj5;
                vcb vcbVar = (vcb) obj4;
                gib gibVar = (gib) obj3;
                w73 w73Var = (w73) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        storyItem.dialogId = vcbVar.b.longValue();
                        gib createOverlayStoryViewer = Q2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(wa8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.o1 = new va8(gibVar, (byte) 0);
                        gibVar.U();
                        break;
                    }
                } else {
                    t31 Q3 = new b41(wa8Var.z0.W0, w73Var).Q(R.raw.story_bomb2, 36, of6.M0(2131744246, null));
                    Q3.a = 3;
                    Q3.k(true);
                    break;
                }
                break;
            case 15:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                w73 w73Var2 = (w73) obj2;
                qbb qbbVar = (qbb) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(qbbVar.a));
                nb8 nb8Var2 = ((hb8) obj5).x;
                wbb wbbVar = nb8Var2.M1;
                if (contains) {
                    wbbVar.b(qbbVar.a, nb8Var2.v1, storyItem2);
                    a0 = of6.a0(null, null, 2131744374, qbbVar.b);
                } else {
                    long j2 = nb8Var2.v1;
                    int i3 = qbbVar.a;
                    wbbVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    wbbVar.e0(i3, j2, arrayList4);
                    a0 = of6.a0(null, null, 2131744134, qbbVar.b);
                }
                z00.v(a0, new b41(nb8Var2.W0, w73Var2), R.raw.contact_check, 36);
                hb8 hb8Var = nb8Var2.n1;
                if (hb8Var != null) {
                    hb8Var.a();
                    break;
                }
                break;
            case 16:
                Runnable[] runnableArr = (Runnable[]) obj5;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                Boolean bool = (Boolean) obj;
                ol.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new sk(textView, textView2, (byte) 23));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(j63.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    ol.e3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 17:
                ra9 ra9Var = (ra9) obj5;
                yg7.s1(ra9Var.a).G0().a(-((TLRPC.Chat) obj4).id, new iv0((Object) ra9Var, obj, obj3, obj2, (byte) 18));
                break;
            case 18:
                ((ra9) obj5).dismiss();
                ds7.f(xgc.t0).k(ds7.V2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 19:
                x6a x6aVar = (x6a) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i4 = x6aVar.W;
                if (ConnectionsManager.getInstance(i4).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    gw6.d0(i4).c2(true, strArr.length != 0 ? strArr[0] : "", str5, new br7((Object) x6aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
                    break;
                }
            case 20:
                x6a x6aVar2 = (x6a) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i5 = x6aVar2.W;
                if (x6aVar2.a0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = gw6.d0(i5).e0;
                    if (str6.length() <= 14) {
                        int length = str6.length();
                        int i6 = 0;
                        CharSequence charSequence = str6;
                        while (i6 < length) {
                            if (i6 < length - 1) {
                                if (charSequence.charAt(i6) == 55356) {
                                    int i7 = i6 + 1;
                                    if (charSequence.charAt(i7) >= 57339) {
                                        break;
                                    }
                                }
                                if (charSequence.charAt(i6) == 8205) {
                                    int i8 = i6 + 1;
                                    if (charSequence.charAt(i8) != 9792) {
                                        break;
                                    }
                                    charSequence = TextUtils.concat(charSequence.subSequence(0, i6), charSequence.subSequence(i6 + 2, charSequence.length()));
                                    length -= 2;
                                    i6--;
                                    i6++;
                                }
                            }
                            if (charSequence.charAt(i6) == 65039) {
                                charSequence = TextUtils.concat(charSequence.subSequence(0, i6), charSequence.subSequence(i6 + 1, charSequence.length()));
                                length--;
                                i6--;
                                i6++;
                            } else {
                                i6++;
                            }
                        }
                        ArrayList arrayList7 = hashMap2 != null ? (ArrayList) hashMap2.get(charSequence.toString()) : null;
                        if (arrayList7 != null && !arrayList7.isEmpty()) {
                            arrayList6.addAll(arrayList7);
                            int size2 = arrayList7.size();
                            for (int i9 = 0; i9 < size2; i9++) {
                                TLRPC.Document document = (TLRPC.Document) arrayList7.get(i9);
                                longSparseArray.put(document.id, document);
                            }
                            arrayList5.add(arrayList6);
                        }
                    }
                    if (hashMap2 != null && !hashMap2.isEmpty() && str6.length() > 1) {
                        gw6.d0(i5).W(x6a.c2, str6, false, new au((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 21:
                ((toa) obj5).z0((HashSet) obj4, (TL_stories.StoryItem) obj3, (by5) obj2, (qbb) obj);
                break;
            case 22:
                ((gzc) obj5).b0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 23:
                c cVar2 = (c) obj4;
                cVar2.z((String) obj3, new iv0(obj5, obj, obj2, (Object) cVar2, (byte) 24));
                break;
            default:
                mzc mzcVar = (mzc) obj5;
                pic picVar2 = (pic) obj4;
                c75 c75Var = (c75) obj3;
                c cVar3 = (c) obj2;
                e65 e65Var2 = (e65) obj;
                if (e65Var2 == null) {
                    picVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = e65Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = c75Var.n();
                        if (n.length <= 0) {
                            picVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (c75Var.f(bArr)) {
                        c75.i.execute(new hg2(c75Var, c75Var.l(), bArr != null ? c75.p(bArr) : "", z2, new br7(mzcVar, picVar2, cVar3, c75Var)));
                        break;
                    } else {
                        picVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ iv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ iv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
