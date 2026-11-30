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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ku0 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ku0(ChatActivityEnterView chatActivityEnterView, a77 a77Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = a77Var;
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
    @Override // ngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        String a0;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 0;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                rv0 rv0Var = (rv0) obj5;
                pv0 pv0Var = (pv0) obj4;
                String str = (String) obj3;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (user == null) {
                    rv0Var.u(pv0Var, "requested_chat_failed", rv0.x(str, "req_id"));
                    break;
                } else {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer.peer = ef7.n1(rv0Var.V);
                    tL_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tL_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tL_messages_sendBotRequestedPeer.requested_peers.add(ef7.n1(user));
                    ConnectionsManager.getInstance(rv0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new ic(b3), new nu0((Object) rv0Var, (Object) pv0Var, (Object) str, (Object) user, (byte) 0));
                    rv0Var.u(pv0Var, "requested_chat_sent", rv0.x(str, "req_id"));
                    break;
                }
            case 1:
                rv0 rv0Var2 = (rv0) obj5;
                pv0 pv0Var2 = (pv0) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    rv0Var2.m0.b(str2, str3);
                    rv0Var2.u(pv0Var2, "file_download_requested", rv0.x("downloading", "status"));
                    break;
                } else {
                    rv0Var2.u(pv0Var2, "file_download_requested", rv0.x("cancelled", "status"));
                    break;
                }
            case 2:
                yh1 yh1Var = (yh1) obj5;
                yh1Var.getClass();
                hl.d3(new vc7((Object) yh1Var, obj4, obj3, obj2, obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                a77 a77Var = (a77) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                int i = ChatActivityEnterView.X7;
                if (user3 != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer2 = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer2.peer = ef7.s1(chatActivityEnterView.R).m1(a77Var.k.peer_id);
                    tL_messages_sendBotRequestedPeer2.flags |= 1;
                    tL_messages_sendBotRequestedPeer2.msg_id = a77Var.e1();
                    tL_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tL_messages_sendBotRequestedPeer2.requested_peers.add(ef7.n1(user3));
                    ConnectionsManager.getInstance(chatActivityEnterView.R).sendRequest(tL_messages_sendBotRequestedPeer2, null);
                    long j = user2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user3.id);
                    oy1 oy1Var = new oy1(bundle, user3, user2, j);
                    cv1 cv1Var = chatActivityEnterView.E3;
                    if (cv1Var != null) {
                        cv1Var.presentFragment(oy1Var);
                        break;
                    }
                }
                break;
            case 4:
                ((x42) obj5).W((cv1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (trb) obj2, (Long) obj);
                break;
            case 5:
                ((x42) obj5).Y((cv1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (trb) obj2);
                break;
            case 6:
                h72 h72Var = (h72) obj5;
                cv1 cv1Var2 = (cv1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (cv1Var2.V7()) {
                    jj.I(cv1Var2.getParentActivity(), cv1Var2.a(), new ot((Object) h72Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    h72Var.k0.a(tL_messageMediaPoll, h72Var.P, h72Var.n1, arrayList, true, 0, l.longValue());
                    h72Var.b.a(true);
                    break;
                }
            case 7:
                gk3 gk3Var = (gk3) obj5;
                gk3Var.l5(gk3Var.getMessagesController().M0((Long) obj4), (Runnable) obj, new nv2(gk3Var, (ii1) obj3, (e) obj2, b2));
                break;
            case 8:
                a24 a24Var = (a24) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(a24Var.w)) {
                    wl.g(a24Var.G.d1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj6 = arrayList3.get(b3);
                        mu6 mu6Var = new mu6();
                        mu6Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        mu6Var.b = null;
                        arrayList2.add(mu6Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                gx4 gx4Var = (gx4) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                gx4Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                gx4Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((ggc) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
                break;
            case 10:
                e eVar = (e) obj4;
                String str4 = (String) obj3;
                m01 m01Var = (m01) obj2;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!((AtomicBoolean) obj5).get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        TLRPC.User i2 = eVar instanceof cv1 ? ((cv1) eVar).i() : null;
                        if (i2 == null || i2.self) {
                            i2 = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = i2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e Q = LaunchActivity.Q();
                        if (Q != null && jp8.N2 == null) {
                            jp8 jp8Var = new jp8(Q, wec.t0, user4, new hy4(tL_premiumGiftOption), str4, z, Q.getResourceProvider());
                            jp8Var.show();
                            jp8.N2 = jp8Var;
                        }
                    } else {
                        eVar.showDialog(new lx4(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (m01Var != null) {
                        m01Var.b();
                        break;
                    }
                }
                break;
            case 11:
                qz4 qz4Var = (qz4) obj5;
                ngc ngcVar = (ngc) obj3;
                ez4 ez4Var = (ez4) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((m01) obj4).b();
                if (ngcVar != null) {
                    ngcVar.a(Boolean.FALSE);
                }
                qz4Var.dismiss();
                if (tL_error != null) {
                    hl.d3(new vf4(ez4Var, tL_error, (byte) 11));
                    break;
                } else {
                    qz4Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                n45 n45Var = (n45) obj4;
                Runnable runnable2 = (Runnable) obj2;
                n45Var.c = (byte[]) obj;
                if (cVar.Q.get((String) obj3) == n45Var) {
                    cVar.B0(n45Var);
                    cVar.W();
                }
                runnable2.run();
                break;
            case 13:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                t98 t98Var = ((p88) obj5).a;
                kba.B(t98Var.s2).t0(tL_document, (String) obj3, t98Var.r1, null, null, t98Var.E1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), t98Var.R1.getSendMonoForumPeerId(), t98Var.R1.getSendMessageSuggestionParams());
                t98Var.R1.j(tL_document);
                t98Var.R1.setFieldText("");
                t98Var.a0(l2.longValue() <= 0);
                break;
            case 14:
                d98 d98Var = (d98) obj5;
                xab xabVar = (xab) obj4;
                jgb jgbVar = (jgb) obj3;
                j63 j63Var = (j63) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        storyItem.dialogId = xabVar.b.longValue();
                        jgb createOverlayStoryViewer = Q2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(d98Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.o1 = new c98(jgbVar, (byte) 0);
                        jgbVar.U();
                        break;
                    }
                } else {
                    w21 Q3 = new e31(d98Var.z0.S0, j63Var).Q(R.raw.story_bomb2, 36, xd6.M0(2131744252, null));
                    Q3.a = 3;
                    Q3.k(true);
                    break;
                }
                break;
            case 15:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                j63 j63Var2 = (j63) obj2;
                t9b t9bVar = (t9b) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(t9bVar.a));
                t98 t98Var2 = ((o98) obj5).x;
                z9b z9bVar = t98Var2.I1;
                if (contains) {
                    z9bVar.b(t9bVar.a, t98Var2.r1, storyItem2);
                    a0 = xd6.a0(null, null, 2131744380, t9bVar.b);
                } else {
                    long j2 = t98Var2.r1;
                    int i3 = t9bVar.a;
                    z9bVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    z9bVar.e0(i3, j2, arrayList4);
                    a0 = xd6.a0(null, null, 2131744140, t9bVar.b);
                }
                b00.v(a0, new e31(t98Var2.S0, j63Var2), R.raw.contact_check, 36);
                o98 o98Var = t98Var2.j1;
                if (o98Var != null) {
                    o98Var.a();
                    break;
                }
                break;
            case 16:
                Runnable[] runnableArr = (Runnable[]) obj5;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                Boolean bool = (Boolean) obj;
                hl.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new lk(textView, textView2, (byte) 22));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(v43.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    hl.e3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 17:
                x89 x89Var = (x89) obj5;
                ef7.s1(x89Var.a).G0().a(-((TLRPC.Chat) obj4).id, new ku0((Object) x89Var, obj, obj3, obj2, (byte) 18));
                break;
            case 18:
                ((x89) obj5).dismiss();
                lq7.f(wec.t0).k(lq7.V2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 19:
                f5a f5aVar = (f5a) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i4 = f5aVar.W;
                if (ConnectionsManager.getInstance(i4).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    qu6.d0(i4).c2(true, strArr.length != 0 ? strArr[0] : "", str5, new jp7((Object) f5aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
                    break;
                }
            case 20:
                f5a f5aVar2 = (f5a) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i5 = f5aVar2.W;
                if (f5aVar2.a0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = qu6.d0(i5).e0;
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
                        qu6.d0(i5).W(f5a.c2, str6, false, new ot((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 21:
                ((yma) obj5).z0((HashSet) obj4, (TL_stories.StoryItem) obj3, (jw5) obj2, (t9b) obj);
                break;
            case 22:
                ((hxc) obj5).a0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 23:
                c cVar2 = (c) obj4;
                cVar2.z((String) obj3, new ku0(obj5, obj, obj2, (Object) cVar2, (byte) 24));
                break;
            default:
                nxc nxcVar = (nxc) obj5;
                ngc ngcVar2 = (ngc) obj4;
                l55 l55Var = (l55) obj3;
                c cVar3 = (c) obj2;
                n45 n45Var2 = (n45) obj;
                if (n45Var2 == null) {
                    ngcVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = n45Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = l55Var.n();
                        if (n.length <= 0) {
                            ngcVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (l55Var.f(bArr)) {
                        l55.i.execute(new bf2(l55Var, l55Var.l(), bArr != null ? l55.p(bArr) : "", z2, new jp7(nxcVar, ngcVar2, cVar3, l55Var)));
                        break;
                    } else {
                        ngcVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ ku0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ku0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
