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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ iv0(ChatActivityEnterView chatActivityEnterView, t87 t87Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = t87Var;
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
                    tL_messages_sendBotRequestedPeer.peer = zg7.n1(ow0Var.V);
                    tL_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tL_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tL_messages_sendBotRequestedPeer.requested_peers.add(zg7.n1(user));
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
                ol.d3(new pe7((Object) xi1Var, obj4, obj3, obj2, obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                t87 t87Var = (t87) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                int i = ChatActivityEnterView.Y7;
                if (user3 != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer2 = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer2.peer = zg7.s1(chatActivityEnterView.R).m1(t87Var.k.peer_id);
                    tL_messages_sendBotRequestedPeer2.flags |= 1;
                    tL_messages_sendBotRequestedPeer2.msg_id = t87Var.e1();
                    tL_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tL_messages_sendBotRequestedPeer2.requested_peers.add(zg7.n1(user3));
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
                ((c62) obj5).l0((bw1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (stb) obj2, (Long) obj);
                break;
            case 5:
                ((c62) obj5).m0((bw1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (stb) obj2);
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
                        dw6 dw6Var = new dw6();
                        dw6Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        dw6Var.b = null;
                        arrayList2.add(dw6Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                xy4 xy4Var = (xy4) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                xy4Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                xy4Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((jic) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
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
                        if (Q != null && dr8.J2 == null) {
                            dr8 dr8Var = new dr8(Q, ygc.t0, user4, new yz4(tL_premiumGiftOption), str4, z, Q.getResourceProvider());
                            dr8Var.show();
                            dr8.J2 = dr8Var;
                        }
                    } else {
                        eVar.showDialog(new cz4(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (j11Var != null) {
                        j11Var.b();
                        break;
                    }
                }
                break;
            case 11:
                h15 h15Var = (h15) obj5;
                qic qicVar = (qic) obj3;
                v05 v05Var = (v05) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((j11) obj4).b();
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                h15Var.dismiss();
                if (tL_error != null) {
                    ol.d3(new ji4(v05Var, tL_error, (byte) 10));
                    break;
                } else {
                    h15Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                f65 f65Var = (f65) obj4;
                Runnable runnable2 = (Runnable) obj2;
                f65Var.c = (byte[]) obj;
                if (cVar.Q.get((String) obj3) == f65Var) {
                    cVar.B0(f65Var);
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
                w73 w73Var = (w73) obj2;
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
                    t31 Q3 = new b41(xa8Var.z0.W0, w73Var).Q(R.raw.story_bomb2, 36, pf6.M0(2131744246, null));
                    Q3.a = 3;
                    Q3.k(true);
                    break;
                }
                break;
            case 15:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                w73 w73Var2 = (w73) obj2;
                rbb rbbVar = (rbb) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(rbbVar.a));
                ob8 ob8Var2 = ((ib8) obj5).x;
                xbb xbbVar = ob8Var2.M1;
                if (contains) {
                    xbbVar.b(rbbVar.a, ob8Var2.v1, storyItem2);
                    a0 = pf6.a0(null, null, 2131744374, rbbVar.b);
                } else {
                    long j2 = ob8Var2.v1;
                    int i3 = rbbVar.a;
                    xbbVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    xbbVar.e0(i3, j2, arrayList4);
                    a0 = pf6.a0(null, null, 2131744134, rbbVar.b);
                }
                z00.v(a0, new b41(ob8Var2.W0, w73Var2), R.raw.contact_check, 36);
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
                sa9 sa9Var = (sa9) obj5;
                zg7.s1(sa9Var.a).G0().a(-((TLRPC.Chat) obj4).id, new iv0((Object) sa9Var, obj, obj3, obj2, (byte) 18));
                break;
            case 18:
                ((sa9) obj5).dismiss();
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
                    hw6.d0(i4).c2(true, strArr.length != 0 ? strArr[0] : "", str5, new cr7((Object) y6aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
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
                    HashMap hashMap2 = hw6.d0(i5).e0;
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
                        hw6.d0(i5).W(y6a.c2, str6, false, new au((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 21:
                ((uoa) obj5).z0((HashSet) obj4, (TL_stories.StoryItem) obj3, (cy5) obj2, (rbb) obj);
                break;
            case 22:
                ((hzc) obj5).b0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 23:
                c cVar2 = (c) obj4;
                cVar2.z((String) obj3, new iv0(obj5, obj, obj2, (Object) cVar2, (byte) 24));
                break;
            default:
                nzc nzcVar = (nzc) obj5;
                qic qicVar2 = (qic) obj4;
                d75 d75Var = (d75) obj3;
                c cVar3 = (c) obj2;
                f65 f65Var2 = (f65) obj;
                if (f65Var2 == null) {
                    qicVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = f65Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = d75Var.n();
                        if (n.length <= 0) {
                            qicVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (d75Var.f(bArr)) {
                        d75.i.execute(new hg2(d75Var, d75Var.l(), bArr != null ? d75.p(bArr) : "", z2, new cr7(nzcVar, qicVar2, cVar3, d75Var)));
                        break;
                    } else {
                        qicVar2.a("STORAGE_OLD_PUBLIC_KEY");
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
