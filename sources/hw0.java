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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw0 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hw0(ChatActivityEnterView chatActivityEnterView, ug7 ug7Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = ug7Var;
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
    @Override // yvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        String a0;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                nx0 nx0Var = (nx0) obj5;
                kx0 kx0Var = (kx0) obj4;
                String str = (String) obj3;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (user == null) {
                    nx0Var.u(kx0Var, "requested_chat_failed", nx0.x(str, "req_id"));
                    break;
                } else {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer.peer = ep7.n1(nx0Var.b0);
                    tL_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tL_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tL_messages_sendBotRequestedPeer.requested_peers.add(ep7.n1(user));
                    ConnectionsManager.getInstance(nx0Var.Q).sendRequestTyped(tL_messages_sendBotRequestedPeer, new tc(b2), new kw0((Object) nx0Var, (Object) kx0Var, (Object) str, (Object) user, (byte) 0));
                    nx0Var.u(kx0Var, "requested_chat_sent", nx0.x(str, "req_id"));
                    break;
                }
            case 1:
                nx0 nx0Var2 = (nx0) obj5;
                kx0 kx0Var2 = (kx0) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    nx0Var2.p0.b(str2, str3);
                    nx0Var2.u(kx0Var2, "file_download_requested", nx0.x("downloading", "status"));
                    break;
                } else {
                    nx0Var2.u(kx0Var2, "file_download_requested", nx0.x("cancelled", "status"));
                    break;
                }
            case 2:
                ck1 ck1Var = (ck1) obj5;
                ck1Var.getClass();
                cm.f3(new nm7((byte) 15, (Object) ck1Var, obj4, obj3, obj2, (TLRPC.TL_error) obj));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                ug7 ug7Var = (ug7) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                float f = ChatActivityEnterView.j9;
                if (user3 != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer2 = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer2.peer = ep7.s1(chatActivityEnterView.U).m1(ug7Var.k.peer_id);
                    tL_messages_sendBotRequestedPeer2.flags |= 1;
                    tL_messages_sendBotRequestedPeer2.msg_id = ug7Var.f1();
                    tL_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tL_messages_sendBotRequestedPeer2.requested_peers.add(ep7.n1(user3));
                    ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(tL_messages_sendBotRequestedPeer2, null);
                    long j = user2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user3.id);
                    r02 r02Var = new r02(bundle, user3, user2, j);
                    zw1 zw1Var = chatActivityEnterView.H3;
                    if (zw1Var != null) {
                        zw1Var.presentFragment(r02Var);
                        break;
                    }
                }
                break;
            case 4:
                ((k72) obj5).l0((zw1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (f6c) obj2, (Long) obj);
                break;
            case 5:
                ((k72) obj5).m0((zw1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (f6c) obj2);
                break;
            case 6:
                y92 y92Var = (y92) obj5;
                zw1 zw1Var2 = (zw1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (zw1Var2.a8()) {
                    ek.J(zw1Var2.getParentActivity(), zw1Var2.a(), new ou((Object) y92Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    y92Var.y0.a(tL_messageMediaPoll, y92Var.g0, y92Var.C1, arrayList, true, 0, l.longValue());
                    y92Var.d.V(true);
                    break;
                }
            case 7:
                bp3 bp3Var = (bp3) obj5;
                bp3Var.v5(bp3Var.getMessagesController().M0((Long) obj4), (Runnable) obj, new l43(bp3Var, (mk1) obj3, (e) obj2, b3));
                break;
            case 8:
                i74 i74Var = (i74) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(i74Var.w)) {
                    rm.g(i74Var.J.g1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b2 < size) {
                        Object obj6 = arrayList3.get(b2);
                        h47 h47Var = new h47();
                        h47Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        h47Var.b = null;
                        arrayList2.add(h47Var);
                        b2++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                i45 i45Var = (i45) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                i45Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                i45Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((rvc) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
                break;
            case 10:
                e eVar = (e) obj4;
                String str4 = (String) obj3;
                k21 k21Var = (k21) obj2;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!((AtomicBoolean) obj5).get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        TLRPC.User j2 = eVar instanceof zw1 ? ((zw1) eVar).j() : null;
                        if (j2 == null || j2.self) {
                            j2 = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = j2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e Q = LaunchActivity.Q();
                        if (Q != null && n19.M2 == null) {
                            n19 n19Var = new n19(Q, ztc.w0, user4, new m65(tL_premiumGiftOption), str4, z, Q.getResourceProvider());
                            n19Var.show();
                            n19.M2 = n19Var;
                        }
                    } else {
                        eVar.showDialog(new p45(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (k21Var != null) {
                        k21Var.b();
                        break;
                    }
                }
                break;
            case 11:
                u75 u75Var = (u75) obj5;
                yvc yvcVar = (yvc) obj3;
                i75 i75Var = (i75) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((k21) obj4).b();
                if (yvcVar != null) {
                    yvcVar.a(Boolean.FALSE);
                }
                u75Var.dismiss();
                if (tL_error != null) {
                    cm.f3(new hm4(i75Var, tL_error, (byte) 21));
                    break;
                } else {
                    u75Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                id5 id5Var = (id5) obj4;
                Runnable runnable2 = (Runnable) obj2;
                id5Var.c = (byte[]) obj;
                if (cVar.R.get((String) obj3) == id5Var) {
                    cVar.C0(id5Var);
                    cVar.W();
                }
                runnable2.run();
                break;
            case 13:
                ((v08) obj5).h((TLRPC.Message) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 14:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                xl8 xl8Var = ((uk8) obj5).a;
                noa.B(xl8Var.g2).t0(tL_document, (String) obj3, xl8Var.f1, null, null, xl8Var.s1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), xl8Var.F1.getSendMonoForumPeerId(), xl8Var.F1.getSendMessageSuggestionParams());
                xl8Var.F1.k(tL_document);
                xl8Var.F1.setFieldText("");
                xl8Var.U(l2.longValue() <= 0);
                break;
            case 15:
                il8 il8Var = (il8) obj5;
                uob uobVar = (uob) obj4;
                kub kubVar = (kub) obj3;
                y93 y93Var = (y93) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        storyItem.dialogId = uobVar.b.longValue();
                        kub createOverlayStoryViewer = Q2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(il8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.r1 = new hl8(kubVar, (byte) 0);
                        kubVar.U();
                        break;
                    }
                } else {
                    w41 Q3 = new d51(il8Var.C0.G0, y93Var).Q(R.raw.story_bomb2, 36, on6.M0(2131744127, null));
                    Q3.a = 3;
                    Q3.k(true);
                    break;
                }
                break;
            case 16:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                y93 y93Var2 = (y93) obj2;
                pnb pnbVar = (pnb) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(pnbVar.a));
                xl8 xl8Var2 = ((sl8) obj5).x;
                vnb vnbVar = xl8Var2.w1;
                if (contains) {
                    vnbVar.b(pnbVar.a, xl8Var2.f1, storyItem2);
                    a0 = on6.a0(null, null, 2131744255, pnbVar.b);
                } else {
                    long j3 = xl8Var2.f1;
                    int i = pnbVar.a;
                    vnbVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    vnbVar.e0(i, j3, arrayList4);
                    a0 = on6.a0(null, null, 2131744015, pnbVar.b);
                }
                y40.w(a0, new d51(xl8Var2.G0, y93Var2), R.raw.contact_check, 36);
                sl8 sl8Var = xl8Var2.X0;
                if (sl8Var != null) {
                    sl8Var.a();
                    break;
                }
                break;
            case 17:
                Runnable[] runnableArr = (Runnable[]) obj5;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                Boolean bool = (Boolean) obj;
                cm.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new gl(textView, textView2, (byte) 25));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(i83.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    cm.g3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                il9 il9Var = (il9) obj5;
                ep7.s1(il9Var.a).G0().a(-((TLRPC.Chat) obj4).id, new hw0((Object) il9Var, obj, obj3, obj2, (byte) 19));
                break;
            case 19:
                ((il9) obj5).dismiss();
                v18.f(ztc.w0).k(v18.X2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 20:
                iia iiaVar = (iia) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i2 = iiaVar.c0;
                if (ConnectionsManager.getInstance(i2).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    l47.d0(i2).c2(true, strArr.length != 0 ? strArr[0] : "", str5, new a08((Object) iiaVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
                    break;
                }
            case 21:
                iia iiaVar2 = (iia) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i3 = iiaVar2.c0;
                if (iiaVar2.d0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = l47.d0(i3).h0;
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
                        l47.d0(i3).W(iia.f2, str6, false, new ou((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((m0b) obj5).E0((HashSet) obj4, (TL_stories.StoryItem) obj3, (y56) obj2, (pnb) obj);
                break;
            case 23:
                ((ced) obj5).i0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 24:
                c cVar2 = (c) obj4;
                cVar2.z((String) obj3, new hw0(obj5, obj, obj2, (Object) cVar2, (byte) 25));
                break;
            default:
                jed jedVar = (jed) obj5;
                yvc yvcVar2 = (yvc) obj4;
                ge5 ge5Var = (ge5) obj3;
                c cVar3 = (c) obj2;
                id5 id5Var2 = (id5) obj;
                if (id5Var2 == null) {
                    yvcVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = id5Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = ge5Var.n();
                        if (n.length <= 0) {
                            yvcVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (ge5Var.f(bArr)) {
                        ge5.i.execute(new bi2(ge5Var, ge5Var.l(), bArr != null ? ge5.p(bArr) : "", z2, new a08(jedVar, yvcVar2, cVar3, ge5Var)));
                        break;
                    } else {
                        yvcVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ hw0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ hw0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
