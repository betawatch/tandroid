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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv0 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tv0(ChatActivityEnterView chatActivityEnterView, ca7 ca7Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = ca7Var;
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
    @Override // xkc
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
                    tL_messages_sendBotRequestedPeer.peer = li7.n1(zw0Var.V);
                    tL_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tL_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tL_messages_sendBotRequestedPeer.requested_peers.add(li7.n1(user));
                    ConnectionsManager.getInstance(zw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new sc(b3), new wv0((Object) zw0Var, (Object) ww0Var, (Object) str, (Object) user, (byte) 0));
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
                fj1 fj1Var = (fj1) obj5;
                fj1Var.getClass();
                am.f3(new vf7((byte) 15, (Object) fj1Var, obj4, obj3, obj2, (TLRPC.TL_error) obj));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                ca7 ca7Var = (ca7) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                int i = ChatActivityEnterView.W7;
                if (user3 != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer2 = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer2.peer = li7.s1(chatActivityEnterView.R).m1(ca7Var.k.peer_id);
                    tL_messages_sendBotRequestedPeer2.flags |= 1;
                    tL_messages_sendBotRequestedPeer2.msg_id = ca7Var.f1();
                    tL_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tL_messages_sendBotRequestedPeer2.requested_peers.add(li7.n1(user3));
                    ConnectionsManager.getInstance(chatActivityEnterView.R).sendRequest(tL_messages_sendBotRequestedPeer2, null);
                    long j = user2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user3.id);
                    sz1 sz1Var = new sz1(bundle, user3, user2, j);
                    hw1 hw1Var = chatActivityEnterView.E3;
                    if (hw1Var != null) {
                        hw1Var.presentFragment(sz1Var);
                        break;
                    }
                }
                break;
            case 4:
                ((i62) obj5).l0((hw1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (ewb) obj2, (Long) obj);
                break;
            case 5:
                ((i62) obj5).m0((hw1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (ewb) obj2);
                break;
            case 6:
                v82 v82Var = (v82) obj5;
                hw1 hw1Var2 = (hw1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (hw1Var2.X7()) {
                    ck.J(hw1Var2.getParentActivity(), hw1Var2.a(), new lu((Object) v82Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    v82Var.v0.c(tL_messageMediaPoll, v82Var.d0, v82Var.z1, arrayList, true, 0, l.longValue());
                    v82Var.d.W(true);
                    break;
                }
            case 7:
                am3 am3Var = (am3) obj5;
                am3Var.n5(am3Var.getMessagesController().M0((Long) obj4), (Runnable) obj, new d13(am3Var, (pj1) obj3, (e) obj2, b2));
                break;
            case 8:
                y34 y34Var = (y34) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(y34Var.w)) {
                    pm.g(y34Var.G.d1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj6 = arrayList3.get(b3);
                        nx6 nx6Var = new nx6();
                        nx6Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        nx6Var.b = null;
                        arrayList2.add(nx6Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                oz4 oz4Var = (oz4) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                oz4Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                oz4Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((qkc) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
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
                        TLRPC.User i2 = eVar instanceof hw1 ? ((hw1) eVar).i() : null;
                        if (i2 == null || i2.self) {
                            i2 = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = i2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e Q = LaunchActivity.Q();
                        if (Q != null && pt8.J2 == null) {
                            pt8 pt8Var = new pt8(Q, djc.t0, user4, new r15(tL_premiumGiftOption), str4, z, Q.getResourceProvider());
                            pt8Var.show();
                            pt8.J2 = pt8Var;
                        }
                    } else {
                        eVar.showDialog(new tz4(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (u11Var != null) {
                        u11Var.b();
                        break;
                    }
                }
                break;
            case 11:
                a35 a35Var = (a35) obj5;
                xkc xkcVar = (xkc) obj3;
                o25 o25Var = (o25) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((u11) obj4).b();
                if (xkcVar != null) {
                    xkcVar.a(Boolean.FALSE);
                }
                a35Var.dismiss();
                if (tL_error != null) {
                    am.f3(new ci4(o25Var, tL_error, (byte) 15));
                    break;
                } else {
                    a35Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                z75 z75Var = (z75) obj4;
                Runnable runnable2 = (Runnable) obj2;
                z75Var.c = (byte[]) obj;
                if (cVar.Q.get((String) obj3) == z75Var) {
                    cVar.B0(z75Var);
                    cVar.W();
                }
                runnable2.run();
                break;
            case 13:
                ((tt7) obj5).h((TLRPC.Message) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 14:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                zd8 zd8Var = ((vc8) obj5).a;
                ifa.B(zd8Var.c2).t0(tL_document, (String) obj3, zd8Var.b1, null, null, zd8Var.o1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), zd8Var.B1.getSendMonoForumPeerId(), zd8Var.B1.getSendMessageSuggestionParams());
                zd8Var.B1.j(tL_document);
                zd8Var.B1.setFieldText("");
                zd8Var.U(l2.longValue() <= 0);
                break;
            case 15:
                jd8 jd8Var = (jd8) obj5;
                kfb kfbVar = (kfb) obj4;
                ukb ukbVar = (ukb) obj3;
                e83 e83Var = (e83) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        storyItem.dialogId = kfbVar.b.longValue();
                        ukb createOverlayStoryViewer = Q2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(jd8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.o1 = new id8(ukbVar, (byte) 0);
                        ukbVar.U();
                        break;
                    }
                } else {
                    e41 Q3 = new m41(jd8Var.z0.C0, e83Var).Q(R.raw.story_bomb2, 36, jh6.M0(2131744179, null));
                    Q3.a = 3;
                    Q3.k(true);
                    break;
                }
                break;
            case 16:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                e83 e83Var2 = (e83) obj2;
                geb gebVar = (geb) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(gebVar.a));
                zd8 zd8Var2 = ((ud8) obj5).x;
                meb mebVar = zd8Var2.s1;
                if (contains) {
                    mebVar.b(gebVar.a, zd8Var2.b1, storyItem2);
                    a0 = jh6.a0(null, null, 2131744307, gebVar.b);
                } else {
                    long j2 = zd8Var2.b1;
                    int i3 = gebVar.a;
                    mebVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    mebVar.e0(i3, j2, arrayList4);
                    a0 = jh6.a0(null, null, 2131744067, gebVar.b);
                }
                j10.v(a0, new m41(zd8Var2.C0, e83Var2), R.raw.contact_check, 36);
                ud8 ud8Var = zd8Var2.T0;
                if (ud8Var != null) {
                    ud8Var.a();
                    break;
                }
                break;
            case 17:
                Runnable[] runnableArr = (Runnable[]) obj5;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                Boolean bool = (Boolean) obj;
                am.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new el(textView, textView2, (byte) 25));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(r63.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    am.g3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                fd9 fd9Var = (fd9) obj5;
                li7.s1(fd9Var.a).G0().a(-((TLRPC.Chat) obj4).id, new tv0((Object) fd9Var, obj, obj3, obj2, (byte) 19));
                break;
            case 19:
                ((fd9) obj5).dismiss();
                ru7.f(djc.t0).k(ru7.X2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 20:
                e9a e9aVar = (e9a) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i4 = e9aVar.W;
                if (ConnectionsManager.getInstance(i4).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    rx6.d0(i4).c2(true, strArr.length != 0 ? strArr[0] : "", str5, new xs7((Object) e9aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
                    break;
                }
            case 21:
                e9a e9aVar2 = (e9a) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i5 = e9aVar2.W;
                if (e9aVar2.a0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = rx6.d0(i5).e0;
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
                        rx6.d0(i5).W(e9a.c2, str6, false, new lu((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((era) obj5).D0((HashSet) obj4, (TL_stories.StoryItem) obj3, (uz5) obj2, (geb) obj);
                break;
            case 23:
                ((n1d) obj5).c0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 24:
                c cVar2 = (c) obj4;
                cVar2.z((String) obj3, new tv0(obj5, obj, obj2, (Object) cVar2, (byte) 25));
                break;
            default:
                t1d t1dVar = (t1d) obj5;
                xkc xkcVar2 = (xkc) obj4;
                w85 w85Var = (w85) obj3;
                c cVar3 = (c) obj2;
                z75 z75Var2 = (z75) obj;
                if (z75Var2 == null) {
                    xkcVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = z75Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = w85Var.n();
                        if (n.length <= 0) {
                            xkcVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (w85Var.f(bArr)) {
                        w85.i.execute(new pg2(w85Var, w85Var.l(), bArr != null ? w85.p(bArr) : "", z2, new xs7(t1dVar, xkcVar2, cVar3, w85Var)));
                        break;
                    } else {
                        xkcVar2.a("STORAGE_OLD_PUBLIC_KEY");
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
