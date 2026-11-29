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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv0 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kv0(ChatActivityEnterView chatActivityEnterView, s67 s67Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = s67Var;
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
    @Override // rfc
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
                qw0 qw0Var = (qw0) obj5;
                ow0 ow0Var = (ow0) obj4;
                String str = (String) obj3;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (user == null) {
                    qw0Var.u(ow0Var, "requested_chat_failed", qw0.x(str, "req_id"));
                    break;
                } else {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer.peer = ye7.o1(qw0Var.V);
                    tL_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tL_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tL_messages_sendBotRequestedPeer.requested_peers.add(ye7.o1(user));
                    ConnectionsManager.getInstance(qw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new lc(b3), new nv0((Object) qw0Var, (Object) ow0Var, (Object) str, (Object) user, (byte) 0));
                    qw0Var.u(ow0Var, "requested_chat_sent", qw0.x(str, "req_id"));
                    break;
                }
            case 1:
                qw0 qw0Var2 = (qw0) obj5;
                ow0 ow0Var2 = (ow0) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    qw0Var2.m0.b(str2, str3);
                    qw0Var2.u(ow0Var2, "file_download_requested", qw0.x("downloading", "status"));
                    break;
                } else {
                    qw0Var2.u(ow0Var2, "file_download_requested", qw0.x("cancelled", "status"));
                    break;
                }
            case 2:
                wi1 wi1Var = (wi1) obj5;
                wi1Var.getClass();
                hm.c3(new pc7((Object) wi1Var, obj4, obj3, obj2, obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                s67 s67Var = (s67) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                int i = ChatActivityEnterView.f8;
                if (user3 != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer2 = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer2.peer = ye7.t1(chatActivityEnterView.R).n1(s67Var.k.peer_id);
                    tL_messages_sendBotRequestedPeer2.flags |= 1;
                    tL_messages_sendBotRequestedPeer2.msg_id = s67Var.e1();
                    tL_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tL_messages_sendBotRequestedPeer2.requested_peers.add(ye7.o1(user3));
                    ConnectionsManager.getInstance(chatActivityEnterView.R).sendRequest(tL_messages_sendBotRequestedPeer2, null);
                    long j = user2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user3.id);
                    lz1 lz1Var = new lz1(bundle, user3, user2, j);
                    zv1 zv1Var = chatActivityEnterView.E3;
                    if (zv1Var != null) {
                        zv1Var.presentFragment(lz1Var);
                        break;
                    }
                }
                break;
            case 4:
                ((t52) obj5).W((zv1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (wqb) obj2, (Long) obj);
                break;
            case 5:
                ((t52) obj5).Y((zv1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (wqb) obj2);
                break;
            case 6:
                d82 d82Var = (d82) obj5;
                zv1 zv1Var2 = (zv1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (zv1Var2.X7()) {
                    jk.I(zv1Var2.getParentActivity(), zv1Var2.a(), new ou((Object) d82Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    d82Var.k0.a(tL_messageMediaPoll, d82Var.P, d82Var.n1, arrayList, true, 0, l.longValue());
                    d82Var.b.a(true);
                    break;
                }
            case 7:
                bl3 bl3Var = (bl3) obj5;
                bl3Var.m5(bl3Var.getMessagesController().N0((Long) obj4), (Runnable) obj, new iw2(bl3Var, (gj1) obj3, (e) obj2, b2));
                break;
            case 8:
                t24 t24Var = (t24) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(t24Var.w)) {
                    wm.g(t24Var.G.d1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj6 = arrayList3.get(b3);
                        eu6 eu6Var = new eu6();
                        eu6Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        eu6Var.b = null;
                        arrayList2.add(eu6Var);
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
                ((kfc) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
                break;
            case 10:
                e eVar = (e) obj4;
                String str4 = (String) obj3;
                l11 l11Var = (l11) obj2;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!((AtomicBoolean) obj5).get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        TLRPC.User i2 = eVar instanceof zv1 ? ((zv1) eVar).i() : null;
                        if (i2 == null || i2.self) {
                            i2 = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = i2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e Q = LaunchActivity.Q();
                        if (Q != null && jo8.N2 == null) {
                            jo8 jo8Var = new jo8(Q, aec.t0, user4, new iy4(tL_premiumGiftOption), str4, z, Q.getResourceProvider());
                            jo8Var.show();
                            jo8.N2 = jo8Var;
                        }
                    } else {
                        eVar.showDialog(new lx4(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (l11Var != null) {
                        l11Var.b();
                        break;
                    }
                }
                break;
            case 11:
                rz4 rz4Var = (rz4) obj5;
                rfc rfcVar = (rfc) obj3;
                fz4 fz4Var = (fz4) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((l11) obj4).b();
                if (rfcVar != null) {
                    rfcVar.a(Boolean.FALSE);
                }
                rz4Var.dismiss();
                if (tL_error != null) {
                    hm.c3(new vf4(fz4Var, tL_error, (byte) 12));
                    break;
                } else {
                    rz4Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                o45 o45Var = (o45) obj4;
                Runnable runnable2 = (Runnable) obj2;
                o45Var.c = (byte[]) obj;
                if (cVar.Q.get((String) obj3) == o45Var) {
                    cVar.y0(o45Var);
                    cVar.T();
                }
                runnable2.run();
                break;
            case 13:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                x88 x88Var = ((s78) obj5).a;
                jaa.B(x88Var.s2).t0(tL_document, (String) obj3, x88Var.r1, null, null, x88Var.E1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), x88Var.R1.getSendMonoForumPeerId(), x88Var.R1.getSendMessageSuggestionParams());
                x88Var.R1.j(tL_document);
                x88Var.R1.setFieldText("");
                x88Var.a0(l2.longValue() <= 0);
                break;
            case 14:
                h88 h88Var = (h88) obj5;
                y9b y9bVar = (y9b) obj4;
                lfb lfbVar = (lfb) obj3;
                f73 f73Var = (f73) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        storyItem.dialogId = y9bVar.b.longValue();
                        lfb createOverlayStoryViewer = Q2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(h88Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.o1 = new g88(lfbVar, (byte) 0);
                        lfbVar.U();
                        break;
                    }
                } else {
                    v31 Q3 = new d41(h88Var.z0.S0, f73Var).Q(R.raw.story_bomb2, 36, nd6.M0(2131744228, null));
                    Q3.a = 3;
                    Q3.k(true);
                    break;
                }
                break;
            case 15:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                f73 f73Var2 = (f73) obj2;
                t8b t8bVar = (t8b) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(t8bVar.a));
                x88 x88Var2 = ((r88) obj5).x;
                z8b z8bVar = x88Var2.I1;
                if (contains) {
                    z8bVar.b(t8bVar.a, x88Var2.r1, storyItem2);
                    a0 = nd6.a0(null, null, 2131744356, t8bVar.b);
                } else {
                    long j2 = x88Var2.r1;
                    int i3 = t8bVar.a;
                    z8bVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    z8bVar.e0(i3, j2, arrayList4);
                    a0 = nd6.a0(null, null, 2131744116, t8bVar.b);
                }
                b10.v(a0, new d41(x88Var2.S0, f73Var2), R.raw.contact_check, 36);
                r88 r88Var = x88Var2.j1;
                if (r88Var != null) {
                    r88Var.a();
                    break;
                }
                break;
            case 16:
                Runnable[] runnableArr = (Runnable[]) obj5;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                Boolean bool = (Boolean) obj;
                hm.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new ll(textView, textView2, (byte) 22));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(r53.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    hm.d3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 17:
                y79 y79Var = (y79) obj5;
                ye7.t1(y79Var.a).H0().a(-((TLRPC.Chat) obj4).id, new kv0((Object) y79Var, obj, obj3, obj2, (byte) 18));
                break;
            case 18:
                ((y79) obj5).dismiss();
                op7.f(aec.t0).k(op7.V2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 19:
                g4a g4aVar = (g4a) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i4 = g4aVar.W;
                if (ConnectionsManager.getInstance(i4).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    iu6.d0(i4).c2(true, strArr.length != 0 ? strArr[0] : "", str5, new e88((Object) g4aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 6), false);
                    break;
                }
            case 20:
                g4a g4aVar2 = (g4a) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i5 = g4aVar2.W;
                if (g4aVar2.a0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = iu6.d0(i5).e0;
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
                        iu6.d0(i5).W(g4a.c2, str6, false, new ou((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 21:
                ((zla) obj5).z0((HashSet) obj4, (TL_stories.StoryItem) obj3, (bw5) obj2, (t8b) obj);
                break;
            case 22:
                ((gwc) obj5).b0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 23:
                c cVar2 = (c) obj4;
                cVar2.y((String) obj3, new kv0(obj5, obj, obj2, (Object) cVar2, (byte) 24));
                break;
            default:
                mwc mwcVar = (mwc) obj5;
                rfc rfcVar2 = (rfc) obj4;
                d55 d55Var = (d55) obj3;
                c cVar3 = (c) obj2;
                o45 o45Var2 = (o45) obj;
                if (o45Var2 == null) {
                    rfcVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = o45Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = d55Var.n();
                        if (n.length <= 0) {
                            rfcVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (d55Var.f(bArr)) {
                        d55.i.execute(new xf2(d55Var, d55Var.l(), bArr != null ? d55.p(bArr) : "", z2, new e88(mwcVar, rfcVar2, cVar3, d55Var)));
                        break;
                    } else {
                        rfcVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ kv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ kv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
