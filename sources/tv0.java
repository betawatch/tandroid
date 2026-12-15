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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv0 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tv0(ChatActivityEnterView chatActivityEnterView, xa7 xa7Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = xa7Var;
        this.e = tL_buttonTypeRequestPeer;
        this.d = user;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0105, code lost:
    
        if (r6.charAt(r11) <= 57343) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x011f, code lost:
    
        if (r6.charAt(r11) != 9794) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // qmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        String a0;
        byte b = this.a;
        byte b2 = 14;
        byte b3 = 0;
        byte b4 = 1;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                zw0 zw0Var = (zw0) obj5;
                ww0 ww0Var = (ww0) obj4;
                String str = (String) obj3;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (user == null) {
                    zw0Var.u(ww0Var, "requested_chat_failed", zw0.x(str, "req_id"));
                    break;
                } else {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer.peer = ij7.n1(zw0Var.V);
                    tL_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tL_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tL_messages_sendBotRequestedPeer.requested_peers.add(ij7.n1(user));
                    ConnectionsManager.getInstance(zw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new tc(b3), new wv0((Object) zw0Var, (Object) ww0Var, (Object) str, (Object) user, (byte) 0));
                    zw0Var.u(ww0Var, "requested_chat_sent", zw0.x(str, "req_id"));
                    break;
                }
            case 1:
                zw0 zw0Var2 = (zw0) obj5;
                ww0 ww0Var2 = (ww0) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    zw0Var2.m0.b(str2, str3);
                    zw0Var2.u(ww0Var2, "file_download_requested", zw0.x("downloading", "status"));
                    break;
                } else {
                    zw0Var2.u(ww0Var2, "file_download_requested", zw0.x("cancelled", "status"));
                    break;
                }
            case 2:
                ij1 ij1Var = (ij1) obj5;
                ij1Var.getClass();
                bm.f3(new sg7((byte) 15, (Object) ij1Var, obj4, obj3, obj2, (TLRPC.TL_error) obj));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                xa7 xa7Var = (xa7) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                int i = ChatActivityEnterView.U7;
                if (user3 != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer2 = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer2.peer = ij7.s1(chatActivityEnterView.R).m1(xa7Var.k.peer_id);
                    tL_messages_sendBotRequestedPeer2.flags |= 1;
                    tL_messages_sendBotRequestedPeer2.msg_id = xa7Var.f1();
                    tL_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tL_messages_sendBotRequestedPeer2.requested_peers.add(ij7.n1(user3));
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
                ((i62) obj5).m0((gw1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (rxb) obj2, (Long) obj);
                break;
            case 5:
                ((i62) obj5).n0((gw1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (rxb) obj2);
                break;
            case 6:
                v82 v82Var = (v82) obj5;
                gw1 gw1Var2 = (gw1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (gw1Var2.T7()) {
                    dk.J(gw1Var2.getParentActivity(), gw1Var2.a(), new mu((Object) v82Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    v82Var.v0.a(tL_messageMediaPoll, v82Var.d0, v82Var.z1, arrayList, true, 0, l.longValue());
                    v82Var.d.W(true);
                    break;
                }
            case 7:
                nm3 nm3Var = (nm3) obj5;
                nm3Var.n5(nm3Var.getMessagesController().M0((Long) obj4), (Runnable) obj, new g33(nm3Var, (sj1) obj3, (e) obj2, b4));
                break;
            case 8:
                m44 m44Var = (m44) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(m44Var.w)) {
                    qm.g(m44Var.G.d1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj6 = arrayList3.get(b3);
                        iy6 iy6Var = new iy6();
                        iy6Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        iy6Var.b = null;
                        arrayList2.add(iy6Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                c05 c05Var = (c05) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                c05Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                c05Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((jmc) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
                break;
            case 10:
                e eVar = (e) obj4;
                String str4 = (String) obj3;
                u11 u11Var = (u11) obj2;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!((AtomicBoolean) obj5).get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        TLRPC.User h = eVar instanceof gw1 ? ((gw1) eVar).h() : null;
                        if (h == null || h.self) {
                            h = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = h;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e Q = LaunchActivity.Q();
                        if (Q != null && pu8.J2 == null) {
                            pu8 pu8Var = new pu8(Q, wkc.t0, user4, new f25(tL_premiumGiftOption), str4, z, Q.getResourceProvider());
                            pu8Var.show();
                            pu8.J2 = pu8Var;
                        }
                    } else {
                        eVar.showDialog(new j05(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (u11Var != null) {
                        u11Var.b();
                        break;
                    }
                }
                break;
            case 11:
                n35 n35Var = (n35) obj5;
                qmc qmcVar = (qmc) obj3;
                b35 b35Var = (b35) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((u11) obj4).b();
                if (qmcVar != null) {
                    qmcVar.a(Boolean.FALSE);
                }
                n35Var.dismiss();
                if (tL_error != null) {
                    bm.f3(new pi4(b35Var, tL_error, b2));
                    break;
                } else {
                    n35Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                p85 p85Var = (p85) obj4;
                Runnable runnable2 = (Runnable) obj2;
                p85Var.c = (byte[]) obj;
                if (cVar.R.get((String) obj3) == p85Var) {
                    cVar.C0(p85Var);
                    cVar.W();
                }
                runnable2.run();
                break;
            case 13:
                ((pu7) obj5).h((TLRPC.Message) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 14:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                bf8 bf8Var = ((xd8) obj5).a;
                nga.B(bf8Var.d2).t0(tL_document, (String) obj3, bf8Var.c1, null, null, bf8Var.p1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), bf8Var.C1.getSendMonoForumPeerId(), bf8Var.C1.getSendMessageSuggestionParams());
                bf8Var.C1.j(tL_document);
                bf8Var.C1.setFieldText("");
                bf8Var.U(l2.longValue() <= 0);
                break;
            case 15:
                le8 le8Var = (le8) obj5;
                wgb wgbVar = (wgb) obj4;
                gmb gmbVar = (gmb) obj3;
                s83 s83Var = (s83) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        storyItem.dialogId = wgbVar.b.longValue();
                        gmb createOverlayStoryViewer = Q2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(le8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.o1 = new ke8(gmbVar, (byte) 0);
                        gmbVar.U();
                        break;
                    }
                } else {
                    e41 Q3 = new m41(le8Var.z0.D0, s83Var).Q(R.raw.story_bomb2, 36, fi6.M0(2131744163, null));
                    Q3.a = 3;
                    Q3.k(true);
                    break;
                }
                break;
            case 16:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                s83 s83Var2 = (s83) obj2;
                sfb sfbVar = (sfb) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(sfbVar.a));
                bf8 bf8Var2 = ((we8) obj5).x;
                yfb yfbVar = bf8Var2.t1;
                if (contains) {
                    yfbVar.b(sfbVar.a, bf8Var2.c1, storyItem2);
                    a0 = fi6.a0(null, null, 2131744291, sfbVar.b);
                } else {
                    long j2 = bf8Var2.c1;
                    int i2 = sfbVar.a;
                    yfbVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    yfbVar.e0(i2, j2, arrayList4);
                    a0 = fi6.a0(null, null, 2131744051, sfbVar.b);
                }
                o40.w(a0, new m41(bf8Var2.D0, s83Var2), R.raw.contact_check, 36);
                we8 we8Var = bf8Var2.U0;
                if (we8Var != null) {
                    we8Var.a();
                    break;
                }
                break;
            case 17:
                Runnable[] runnableArr = (Runnable[]) obj5;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                Boolean bool = (Boolean) obj;
                bm.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new fl(textView, textView2, (byte) 25));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(f73.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    bm.g3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                he9 he9Var = (he9) obj5;
                ij7.s1(he9Var.a).G0().a(-((TLRPC.Chat) obj4).id, new tv0((Object) he9Var, obj, obj3, obj2, (byte) 19));
                break;
            case 19:
                ((he9) obj5).dismiss();
                ov7.f(wkc.t0).k(ov7.X2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 20:
                jaa jaaVar = (jaa) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i3 = jaaVar.W;
                if (ConnectionsManager.getInstance(i3).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    my6.d0(i3).c2(true, strArr.length != 0 ? strArr[0] : "", str5, new ut7((Object) jaaVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
                    break;
                }
            case 21:
                jaa jaaVar2 = (jaa) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i4 = jaaVar2.W;
                if (jaaVar2.a0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = my6.d0(i4).e0;
                    if (str6.length() <= 14) {
                        int length = str6.length();
                        int i5 = 0;
                        CharSequence charSequence = str6;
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
                        ArrayList arrayList7 = hashMap2 != null ? (ArrayList) hashMap2.get(charSequence.toString()) : null;
                        if (arrayList7 != null && !arrayList7.isEmpty()) {
                            arrayList6.addAll(arrayList7);
                            int size2 = arrayList7.size();
                            for (int i8 = 0; i8 < size2; i8++) {
                                TLRPC.Document document = (TLRPC.Document) arrayList7.get(i8);
                                longSparseArray.put(document.id, document);
                            }
                            arrayList5.add(arrayList6);
                        }
                    }
                    if (hashMap2 != null && !hashMap2.isEmpty() && str6.length() > 1) {
                        my6.d0(i4).W(jaa.c2, str6, false, new mu((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((nsa) obj5).D0((HashSet) obj4, (TL_stories.StoryItem) obj3, (q06) obj2, (sfb) obj);
                break;
            case 23:
                ((h3d) obj5).c0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 24:
                c cVar2 = (c) obj4;
                cVar2.z((String) obj3, new tv0(obj5, obj, obj2, (Object) cVar2, (byte) 25));
                break;
            default:
                n3d n3dVar = (n3d) obj5;
                qmc qmcVar2 = (qmc) obj4;
                n95 n95Var = (n95) obj3;
                c cVar3 = (c) obj2;
                p85 p85Var2 = (p85) obj;
                if (p85Var2 == null) {
                    qmcVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = p85Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = n95Var.n();
                        if (n.length <= 0) {
                            qmcVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (n95Var.f(bArr)) {
                        n95.i.execute(new yg2(n95Var, n95Var.l(), bArr != null ? n95.p(bArr) : "", z2, new ut7(n3dVar, qmcVar2, cVar3, n95Var)));
                        break;
                    } else {
                        qmcVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ tv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ tv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
