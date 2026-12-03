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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jv0(ChatActivityEnterView chatActivityEnterView, u87 u87Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = u87Var;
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
    @Override // qic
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
                pw0 pw0Var = (pw0) obj5;
                nw0 nw0Var = (nw0) obj4;
                String str = (String) obj3;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (user == null) {
                    pw0Var.u(nw0Var, "requested_chat_failed", pw0.x(str, "req_id"));
                    break;
                } else {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer.peer = ah7.n1(pw0Var.V);
                    tL_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tL_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tL_messages_sendBotRequestedPeer.requested_peers.add(ah7.n1(user));
                    ConnectionsManager.getInstance(pw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new qc(b3), new mv0((Object) pw0Var, (Object) nw0Var, (Object) str, (Object) user, (byte) 0));
                    pw0Var.u(nw0Var, "requested_chat_sent", pw0.x(str, "req_id"));
                    break;
                }
            case 1:
                pw0 pw0Var2 = (pw0) obj5;
                nw0 nw0Var2 = (nw0) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    pw0Var2.m0.b(str2, str3);
                    pw0Var2.u(nw0Var2, "file_download_requested", pw0.x("downloading", "status"));
                    break;
                } else {
                    pw0Var2.u(nw0Var2, "file_download_requested", pw0.x("cancelled", "status"));
                    break;
                }
            case 2:
                yi1 yi1Var = (yi1) obj5;
                yi1Var.getClass();
                pl.e3(new pe7((byte) 15, (Object) yi1Var, obj4, obj3, obj2, (TLRPC.TL_error) obj));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                u87 u87Var = (u87) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                int i = ChatActivityEnterView.Y7;
                if (user3 != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer2 = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer2.peer = ah7.s1(chatActivityEnterView.R).m1(u87Var.k.peer_id);
                    tL_messages_sendBotRequestedPeer2.flags |= 1;
                    tL_messages_sendBotRequestedPeer2.msg_id = u87Var.f1();
                    tL_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tL_messages_sendBotRequestedPeer2.requested_peers.add(ah7.n1(user3));
                    ConnectionsManager.getInstance(chatActivityEnterView.R).sendRequest(tL_messages_sendBotRequestedPeer2, null);
                    long j = user2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user3.id);
                    oz1 oz1Var = new oz1(bundle, user3, user2, j);
                    cw1 cw1Var = chatActivityEnterView.E3;
                    if (cw1Var != null) {
                        cw1Var.presentFragment(oz1Var);
                        break;
                    }
                }
                break;
            case 4:
                ((d62) obj5).l0((cw1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (stb) obj2, (Long) obj);
                break;
            case 5:
                ((d62) obj5).m0((cw1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (stb) obj2);
                break;
            case 6:
                p82 p82Var = (p82) obj5;
                cw1 cw1Var2 = (cw1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (cw1Var2.W7()) {
                    rj.J(cw1Var2.getParentActivity(), cw1Var2.a(), new bu((Object) p82Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    p82Var.v0.a(tL_messageMediaPoll, p82Var.d0, p82Var.z1, arrayList, true, 0, l.longValue());
                    p82Var.d.W(true);
                    break;
                }
            case 7:
                sl3 sl3Var = (sl3) obj5;
                sl3Var.m5(sl3Var.getMessagesController().M0((Long) obj4), (Runnable) obj, new ex2(sl3Var, (ij1) obj3, (e) obj2, b2));
                break;
            case 8:
                s34 s34Var = (s34) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(s34Var.w)) {
                    em.g(s34Var.G.d1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj6 = arrayList3.get(b3);
                        ew6 ew6Var = new ew6();
                        ew6Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        ew6Var.b = null;
                        arrayList2.add(ew6Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                yy4 yy4Var = (yy4) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                yy4Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                yy4Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((jic) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
                break;
            case 10:
                e eVar = (e) obj4;
                String str4 = (String) obj3;
                k11 k11Var = (k11) obj2;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!((AtomicBoolean) obj5).get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        TLRPC.User i2 = eVar instanceof cw1 ? ((cw1) eVar).i() : null;
                        if (i2 == null || i2.self) {
                            i2 = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = i2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e Q = LaunchActivity.Q();
                        if (Q != null && dr8.J2 == null) {
                            dr8 dr8Var = new dr8(Q, ygc.t0, user4, new zz4(tL_premiumGiftOption), str4, z, Q.getResourceProvider());
                            dr8Var.show();
                            dr8.J2 = dr8Var;
                        }
                    } else {
                        eVar.showDialog(new dz4(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (k11Var != null) {
                        k11Var.b();
                        break;
                    }
                }
                break;
            case 11:
                i15 i15Var = (i15) obj5;
                qic qicVar = (qic) obj3;
                w05 w05Var = (w05) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((k11) obj4).b();
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                i15Var.dismiss();
                if (tL_error != null) {
                    pl.e3(new ji4(w05Var, tL_error, (byte) 10));
                    break;
                } else {
                    i15Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                g65 g65Var = (g65) obj4;
                Runnable runnable2 = (Runnable) obj2;
                g65Var.c = (byte[]) obj;
                if (cVar.Q.get((String) obj3) == g65Var) {
                    cVar.B0(g65Var);
                    cVar.W();
                }
                runnable2.run();
                break;
            case 13:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                ob8 ob8Var = ((ja8) obj5).a;
                dda.B(ob8Var.w2).t0(tL_document, (String) obj3, ob8Var.v1, null, null, ob8Var.I1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), ob8Var.V1.getSendMonoForumPeerId(), ob8Var.V1.getSendMessageSuggestionParams());
                ob8Var.V1.j(tL_document);
                ob8Var.V1.setFieldText("");
                ob8Var.c0(l2.longValue() <= 0);
                break;
            case 14:
                xa8 xa8Var = (xa8) obj5;
                wcb wcbVar = (wcb) obj4;
                hib hibVar = (hib) obj3;
                x73 x73Var = (x73) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        storyItem.dialogId = wcbVar.b.longValue();
                        hib createOverlayStoryViewer = Q2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(xa8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.o1 = new wa8(hibVar, (byte) 0);
                        hibVar.U();
                        break;
                    }
                } else {
                    u31 Q3 = new c41(xa8Var.z0.W0, x73Var).Q(R.raw.story_bomb2, 36, qf6.M0(2131744244, null));
                    Q3.a = 3;
                    Q3.k(true);
                    break;
                }
                break;
            case 15:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                x73 x73Var2 = (x73) obj2;
                rbb rbbVar = (rbb) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(rbbVar.a));
                ob8 ob8Var2 = ((ib8) obj5).x;
                xbb xbbVar = ob8Var2.M1;
                if (contains) {
                    xbbVar.b(rbbVar.a, ob8Var2.v1, storyItem2);
                    a0 = qf6.a0(null, null, 2131744372, rbbVar.b);
                } else {
                    long j2 = ob8Var2.v1;
                    int i3 = rbbVar.a;
                    xbbVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    xbbVar.e0(i3, j2, arrayList4);
                    a0 = qf6.a0(null, null, 2131744132, rbbVar.b);
                }
                a10.v(a0, new c41(ob8Var2.W0, x73Var2), R.raw.contact_check, 36);
                ib8 ib8Var = ob8Var2.n1;
                if (ib8Var != null) {
                    ib8Var.a();
                    break;
                }
                break;
            case 16:
                Runnable[] runnableArr = (Runnable[]) obj5;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                Boolean bool = (Boolean) obj;
                pl.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new tk(textView, textView2, (byte) 23));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(k63.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    pl.f3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 17:
                ta9 ta9Var = (ta9) obj5;
                ah7.s1(ta9Var.a).G0().a(-((TLRPC.Chat) obj4).id, new jv0((Object) ta9Var, obj, obj3, obj2, (byte) 18));
                break;
            case 18:
                ((ta9) obj5).dismiss();
                es7.f(ygc.t0).k(es7.V2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 19:
                y6a y6aVar = (y6a) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i4 = y6aVar.W;
                if (ConnectionsManager.getInstance(i4).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    iw6.d0(i4).c2(true, strArr.length != 0 ? strArr[0] : "", str5, new cr7((Object) y6aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
                    break;
                }
            case 20:
                y6a y6aVar2 = (y6a) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i5 = y6aVar2.W;
                if (y6aVar2.a0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = iw6.d0(i5).e0;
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
                        iw6.d0(i5).W(y6a.c2, str6, false, new bu((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 21:
                ((uoa) obj5).D0((HashSet) obj4, (TL_stories.StoryItem) obj3, (dy5) obj2, (rbb) obj);
                break;
            case 22:
                ((hzc) obj5).b0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 23:
                c cVar2 = (c) obj4;
                cVar2.z((String) obj3, new jv0(obj5, obj, obj2, (Object) cVar2, (byte) 24));
                break;
            default:
                nzc nzcVar = (nzc) obj5;
                qic qicVar2 = (qic) obj4;
                e75 e75Var = (e75) obj3;
                c cVar3 = (c) obj2;
                g65 g65Var2 = (g65) obj;
                if (g65Var2 == null) {
                    qicVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = g65Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = e75Var.n();
                        if (n.length <= 0) {
                            qicVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (e75Var.f(bArr)) {
                        e75.i.execute(new ig2(e75Var, e75Var.l(), bArr != null ? e75.p(bArr) : "", z2, new cr7(nzcVar, qicVar2, cVar3, e75Var)));
                        break;
                    } else {
                        qicVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ jv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ jv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
