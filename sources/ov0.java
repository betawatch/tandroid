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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ov0 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ov0(ChatActivityEnterView chatActivityEnterView, k97 k97Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = k97Var;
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
    @Override // mkc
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
                uw0 uw0Var = (uw0) obj5;
                sw0 sw0Var = (sw0) obj4;
                String str = (String) obj3;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (user == null) {
                    uw0Var.u(sw0Var, "requested_chat_failed", uw0.x(str, "req_id"));
                    break;
                } else {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer.peer = qh7.n1(uw0Var.V);
                    tL_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tL_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tL_messages_sendBotRequestedPeer.requested_peers.add(qh7.n1(user));
                    ConnectionsManager.getInstance(uw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new sc(b3), new rv0((Object) uw0Var, (Object) sw0Var, (Object) str, (Object) user, (byte) 0));
                    uw0Var.u(sw0Var, "requested_chat_sent", uw0.x(str, "req_id"));
                    break;
                }
            case 1:
                uw0 uw0Var2 = (uw0) obj5;
                sw0 sw0Var2 = (sw0) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    uw0Var2.m0.b(str2, str3);
                    uw0Var2.u(sw0Var2, "file_download_requested", uw0.x("downloading", "status"));
                    break;
                } else {
                    uw0Var2.u(sw0Var2, "file_download_requested", uw0.x("cancelled", "status"));
                    break;
                }
            case 2:
                dj1 dj1Var = (dj1) obj5;
                dj1Var.getClass();
                ul.e3(new cf7((byte) 15, (Object) dj1Var, obj4, obj3, obj2, (TLRPC.TL_error) obj));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                k97 k97Var = (k97) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                int i = ChatActivityEnterView.W7;
                if (user3 != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer2 = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer2.peer = qh7.s1(chatActivityEnterView.R).m1(k97Var.k.peer_id);
                    tL_messages_sendBotRequestedPeer2.flags |= 1;
                    tL_messages_sendBotRequestedPeer2.msg_id = k97Var.f1();
                    tL_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tL_messages_sendBotRequestedPeer2.requested_peers.add(qh7.n1(user3));
                    ConnectionsManager.getInstance(chatActivityEnterView.R).sendRequest(tL_messages_sendBotRequestedPeer2, null);
                    long j = user2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user3.id);
                    sz1 sz1Var = new sz1(bundle, user3, user2, j);
                    gw1 gw1Var = chatActivityEnterView.E3;
                    if (gw1Var != null) {
                        gw1Var.presentFragment(sz1Var);
                        break;
                    }
                }
                break;
            case 4:
                ((h62) obj5).l0((gw1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (nvb) obj2, (Long) obj);
                break;
            case 5:
                ((h62) obj5).m0((gw1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (nvb) obj2);
                break;
            case 6:
                t82 t82Var = (t82) obj5;
                gw1 gw1Var2 = (gw1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (gw1Var2.W7()) {
                    xj.J(gw1Var2.getParentActivity(), gw1Var2.a(), new gu((Object) t82Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    t82Var.v0.c(tL_messageMediaPoll, t82Var.d0, t82Var.z1, arrayList, true, 0, l.longValue());
                    t82Var.d.W(true);
                    break;
                }
            case 7:
                xl3 xl3Var = (xl3) obj5;
                xl3Var.m5(xl3Var.getMessagesController().M0((Long) obj4), (Runnable) obj, new ix2(xl3Var, (nj1) obj3, (e) obj2, b2));
                break;
            case 8:
                w34 w34Var = (w34) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(w34Var.w)) {
                    jm.g(w34Var.G.d1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj6 = arrayList3.get(b3);
                        uw6 uw6Var = new uw6();
                        uw6Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        uw6Var.b = null;
                        arrayList2.add(uw6Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                mz4 mz4Var = (mz4) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                mz4Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                mz4Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((fkc) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
                break;
            case 10:
                e eVar = (e) obj4;
                String str4 = (String) obj3;
                p11 p11Var = (p11) obj2;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!((AtomicBoolean) obj5).get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        TLRPC.User i2 = eVar instanceof gw1 ? ((gw1) eVar).i() : null;
                        if (i2 == null || i2.self) {
                            i2 = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = i2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e Q = LaunchActivity.Q();
                        if (Q != null && ts8.J2 == null) {
                            ts8 ts8Var = new ts8(Q, uic.t0, user4, new n05(tL_premiumGiftOption), str4, z, Q.getResourceProvider());
                            ts8Var.show();
                            ts8.J2 = ts8Var;
                        }
                    } else {
                        eVar.showDialog(new rz4(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (p11Var != null) {
                        p11Var.b();
                        break;
                    }
                }
                break;
            case 11:
                w15 w15Var = (w15) obj5;
                mkc mkcVar = (mkc) obj3;
                k15 k15Var = (k15) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((p11) obj4).b();
                if (mkcVar != null) {
                    mkcVar.a(Boolean.FALSE);
                }
                w15Var.dismiss();
                if (tL_error != null) {
                    ul.e3(new zh4(k15Var, tL_error, (byte) 12));
                    break;
                } else {
                    w15Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                u65 u65Var = (u65) obj4;
                Runnable runnable2 = (Runnable) obj2;
                u65Var.c = (byte[]) obj;
                if (cVar.Q.get((String) obj3) == u65Var) {
                    cVar.B0(u65Var);
                    cVar.W();
                }
                runnable2.run();
                break;
            case 13:
                ((at7) obj5).h((TLRPC.Message) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 14:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                dd8 dd8Var = ((zb8) obj5).a;
                vea.B(dd8Var.c2).t0(tL_document, (String) obj3, dd8Var.b1, null, null, dd8Var.o1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), dd8Var.B1.getSendMonoForumPeerId(), dd8Var.B1.getSendMessageSuggestionParams());
                dd8Var.B1.j(tL_document);
                dd8Var.B1.setFieldText("");
                dd8Var.U(l2.longValue() <= 0);
                break;
            case 15:
                oc8 oc8Var = (oc8) obj5;
                ueb uebVar = (ueb) obj4;
                dkb dkbVar = (dkb) obj3;
                b83 b83Var = (b83) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        storyItem.dialogId = uebVar.b.longValue();
                        dkb createOverlayStoryViewer = Q2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(oc8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.o1 = new nc8(dkbVar, (byte) 0);
                        dkbVar.U();
                        break;
                    }
                } else {
                    z31 Q3 = new h41(oc8Var.z0.C0, b83Var).Q(R.raw.story_bomb2, 36, fg6.M0(2131744202, null));
                    Q3.a = 3;
                    Q3.k(true);
                    break;
                }
                break;
            case 16:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                b83 b83Var2 = (b83) obj2;
                pdb pdbVar = (pdb) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(pdbVar.a));
                dd8 dd8Var2 = ((yc8) obj5).x;
                vdb vdbVar = dd8Var2.s1;
                if (contains) {
                    vdbVar.b(pdbVar.a, dd8Var2.b1, storyItem2);
                    a0 = fg6.a0(null, null, 2131744330, pdbVar.b);
                } else {
                    long j2 = dd8Var2.b1;
                    int i3 = pdbVar.a;
                    vdbVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    vdbVar.e0(i3, j2, arrayList4);
                    a0 = fg6.a0(null, null, 2131744090, pdbVar.b);
                }
                f10.v(a0, new h41(dd8Var2.C0, b83Var2), R.raw.contact_check, 36);
                yc8 yc8Var = dd8Var2.T0;
                if (yc8Var != null) {
                    yc8Var.a();
                    break;
                }
                break;
            case 17:
                Runnable[] runnableArr = (Runnable[]) obj5;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                Boolean bool = (Boolean) obj;
                ul.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new zk(textView, textView2, (byte) 25));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(n63.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    ul.f3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                jc9 jc9Var = (jc9) obj5;
                qh7.s1(jc9Var.a).G0().a(-((TLRPC.Chat) obj4).id, new ov0((Object) jc9Var, obj, obj3, obj2, (byte) 19));
                break;
            case 19:
                ((jc9) obj5).dismiss();
                yt7.f(uic.t0).k(yt7.X2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 20:
                r8a r8aVar = (r8a) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i4 = r8aVar.W;
                if (ConnectionsManager.getInstance(i4).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    yw6.d0(i4).c2(true, strArr.length != 0 ? strArr[0] : "", str5, new ds7((Object) r8aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
                    break;
                }
            case 21:
                r8a r8aVar2 = (r8a) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i5 = r8aVar2.W;
                if (r8aVar2.a0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = yw6.d0(i5).e0;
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
                        yw6.d0(i5).W(r8a.c2, str6, false, new gu((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((oqa) obj5).D0((HashSet) obj4, (TL_stories.StoryItem) obj3, (sy5) obj2, (pdb) obj);
                break;
            case 23:
                ((d1d) obj5).b0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 24:
                c cVar2 = (c) obj4;
                cVar2.z((String) obj3, new ov0(obj5, obj, obj2, (Object) cVar2, (byte) 25));
                break;
            default:
                j1d j1dVar = (j1d) obj5;
                mkc mkcVar2 = (mkc) obj4;
                s75 s75Var = (s75) obj3;
                c cVar3 = (c) obj2;
                u65 u65Var2 = (u65) obj;
                if (u65Var2 == null) {
                    mkcVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = u65Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = s75Var.n();
                        if (n.length <= 0) {
                            mkcVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (s75Var.f(bArr)) {
                        s75.i.execute(new mg2(s75Var, s75Var.l(), bArr != null ? s75.p(bArr) : "", z2, new ds7(j1dVar, mkcVar2, cVar3, s75Var)));
                        break;
                    } else {
                        mkcVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ ov0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ov0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
