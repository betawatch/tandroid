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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv0 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jv0(ChatActivityEnterView chatActivityEnterView, e97 e97Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = e97Var;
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
    @Override // fkc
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
                    tL_messages_sendBotRequestedPeer.peer = kh7.n1(pw0Var.V);
                    tL_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tL_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tL_messages_sendBotRequestedPeer.requested_peers.add(kh7.n1(user));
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
                xi1 xi1Var = (xi1) obj5;
                xi1Var.getClass();
                pl.e3(new ze7((byte) 15, (Object) xi1Var, obj4, obj3, obj2, (TLRPC.TL_error) obj));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                e97 e97Var = (e97) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                int i = ChatActivityEnterView.Y7;
                if (user3 != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer2 = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer2.peer = kh7.s1(chatActivityEnterView.R).m1(e97Var.k.peer_id);
                    tL_messages_sendBotRequestedPeer2.flags |= 1;
                    tL_messages_sendBotRequestedPeer2.msg_id = e97Var.f1();
                    tL_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tL_messages_sendBotRequestedPeer2.requested_peers.add(kh7.n1(user3));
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
                ((c62) obj5).l0((bw1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (hvb) obj2, (Long) obj);
                break;
            case 5:
                ((c62) obj5).m0((bw1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (hvb) obj2);
                break;
            case 6:
                o82 o82Var = (o82) obj5;
                bw1 bw1Var2 = (bw1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (bw1Var2.W7()) {
                    rj.J(bw1Var2.getParentActivity(), bw1Var2.a(), new bu((Object) o82Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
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
                s34 s34Var = (s34) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(s34Var.w)) {
                    em.g(s34Var.G.d1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj6 = arrayList3.get(b3);
                        ow6 ow6Var = new ow6();
                        ow6Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        ow6Var.b = null;
                        arrayList2.add(ow6Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                gz4 gz4Var = (gz4) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                gz4Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                gz4Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((yjc) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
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
                        TLRPC.User h = eVar instanceof bw1 ? ((bw1) eVar).h() : null;
                        if (h == null || h.self) {
                            h = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = h;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e Q = LaunchActivity.Q();
                        if (Q != null && ms8.J2 == null) {
                            ms8 ms8Var = new ms8(Q, nic.t0, user4, new h05(tL_premiumGiftOption), str4, z, Q.getResourceProvider());
                            ms8Var.show();
                            ms8.J2 = ms8Var;
                        }
                    } else {
                        eVar.showDialog(new lz4(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (k11Var != null) {
                        k11Var.b();
                        break;
                    }
                }
                break;
            case 11:
                q15 q15Var = (q15) obj5;
                fkc fkcVar = (fkc) obj3;
                e15 e15Var = (e15) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((k11) obj4).b();
                if (fkcVar != null) {
                    fkcVar.a(Boolean.FALSE);
                }
                q15Var.dismiss();
                if (tL_error != null) {
                    pl.e3(new vh4(e15Var, tL_error, (byte) 12));
                    break;
                } else {
                    q15Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                o65 o65Var = (o65) obj4;
                Runnable runnable2 = (Runnable) obj2;
                o65Var.c = (byte[]) obj;
                if (cVar.Q.get((String) obj3) == o65Var) {
                    cVar.B0(o65Var);
                    cVar.W();
                }
                runnable2.run();
                break;
            case 13:
                ((ts7) obj5).h((TLRPC.Message) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 14:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                wc8 wc8Var = ((sb8) obj5).a;
                kea.B(wc8Var.w2).t0(tL_document, (String) obj3, wc8Var.v1, null, null, wc8Var.I1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), wc8Var.V1.getSendMonoForumPeerId(), wc8Var.V1.getSendMessageSuggestionParams());
                wc8Var.V1.j(tL_document);
                wc8Var.V1.setFieldText("");
                wc8Var.c0(l2.longValue() <= 0);
                break;
            case 15:
                hc8 hc8Var = (hc8) obj5;
                leb lebVar = (leb) obj4;
                ujb ujbVar = (ujb) obj3;
                w73 w73Var = (w73) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        storyItem.dialogId = lebVar.b.longValue();
                        ujb createOverlayStoryViewer = Q2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(hc8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.o1 = new gc8(ujbVar, (byte) 0);
                        ujbVar.U();
                        break;
                    }
                } else {
                    u31 Q3 = new c41(hc8Var.z0.W0, w73Var).Q(R.raw.story_bomb2, 36, ag6.M0(2131744201, null));
                    Q3.a = 3;
                    Q3.k(true);
                    break;
                }
                break;
            case 16:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                w73 w73Var2 = (w73) obj2;
                gdb gdbVar = (gdb) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(gdbVar.a));
                wc8 wc8Var2 = ((rc8) obj5).x;
                mdb mdbVar = wc8Var2.M1;
                if (contains) {
                    mdbVar.b(gdbVar.a, wc8Var2.v1, storyItem2);
                    a0 = ag6.a0(null, null, 2131744329, gdbVar.b);
                } else {
                    long j2 = wc8Var2.v1;
                    int i2 = gdbVar.a;
                    mdbVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    mdbVar.e0(i2, j2, arrayList4);
                    a0 = ag6.a0(null, null, 2131744089, gdbVar.b);
                }
                a10.v(a0, new c41(wc8Var2.W0, w73Var2), R.raw.contact_check, 36);
                rc8 rc8Var = wc8Var2.n1;
                if (rc8Var != null) {
                    rc8Var.a();
                    break;
                }
                break;
            case 17:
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
                ofFloat.addUpdateListener(new tk(textView, textView2, (byte) 25));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(j63.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    pl.f3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                ac9 ac9Var = (ac9) obj5;
                kh7.s1(ac9Var.a).G0().a(-((TLRPC.Chat) obj4).id, new jv0((Object) ac9Var, obj, obj3, obj2, (byte) 19));
                break;
            case 19:
                ((ac9) obj5).dismiss();
                rt7.f(nic.t0).k(rt7.X2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 20:
                g8a g8aVar = (g8a) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i3 = g8aVar.W;
                if (ConnectionsManager.getInstance(i3).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    sw6.d0(i3).c2(true, strArr.length != 0 ? strArr[0] : "", str5, new xr7((Object) g8aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
                    break;
                }
            case 21:
                g8a g8aVar2 = (g8a) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i4 = g8aVar2.W;
                if (g8aVar2.a0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = sw6.d0(i4).e0;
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
                        sw6.d0(i4).W(g8a.c2, str6, false, new bu((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((bqa) obj5).D0((HashSet) obj4, (TL_stories.StoryItem) obj3, (ny5) obj2, (gdb) obj);
                break;
            case 23:
                ((w0d) obj5).b0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 24:
                c cVar2 = (c) obj4;
                cVar2.z((String) obj3, new jv0(obj5, obj, obj2, (Object) cVar2, (byte) 25));
                break;
            default:
                c1d c1dVar = (c1d) obj5;
                fkc fkcVar2 = (fkc) obj4;
                m75 m75Var = (m75) obj3;
                c cVar3 = (c) obj2;
                o65 o65Var2 = (o65) obj;
                if (o65Var2 == null) {
                    fkcVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = o65Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = m75Var.n();
                        if (n.length <= 0) {
                            fkcVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (m75Var.f(bArr)) {
                        m75.i.execute(new hg2(m75Var, m75Var.l(), bArr != null ? m75.p(bArr) : "", z2, new xr7(c1dVar, fkcVar2, cVar3, m75Var)));
                        break;
                    } else {
                        fkcVar2.a("STORAGE_OLD_PUBLIC_KEY");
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
