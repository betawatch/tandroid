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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ku0 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ku0(ChatActivityEnterView chatActivityEnterView, y57 y57Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = y57Var;
        this.e = tL_buttonTypeRequestPeer;
        this.d = user;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0104, code lost:
    
        if (r10.charAt(r11) <= 57343) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x011e, code lost:
    
        if (r10.charAt(r11) != 9794) goto L51;
     */
    @Override // gfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        String a0;
        byte b = this.a;
        byte b2 = 4;
        int i = 0;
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
                if (user != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer.peer = ce7.n1(rv0Var.V);
                    tL_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tL_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tL_messages_sendBotRequestedPeer.requested_peers.add(ce7.n1(user));
                    ConnectionsManager.getInstance(rv0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new hc((byte) 0), new nu0((Object) rv0Var, (Object) pv0Var, (Object) str, (Object) user, (byte) 0));
                    rv0Var.u(pv0Var, "requested_chat_sent", rv0.x(str, "req_id"));
                    break;
                } else {
                    rv0Var.u(pv0Var, "requested_chat_failed", rv0.x(str, "req_id"));
                    break;
                }
            case 1:
                rv0 rv0Var2 = (rv0) obj5;
                pv0 pv0Var2 = (pv0) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    rv0Var2.u(pv0Var2, "file_download_requested", rv0.x("cancelled", "status"));
                    break;
                } else {
                    rv0Var2.m0.b(str2, str3);
                    rv0Var2.u(pv0Var2, "file_download_requested", rv0.x("downloading", "status"));
                    break;
                }
            case 2:
                yh1 yh1Var = (yh1) obj5;
                yh1Var.getClass();
                gl.d3(new tb7((Object) yh1Var, obj4, obj3, obj2, obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                y57 y57Var = (y57) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                int i2 = ChatActivityEnterView.X7;
                if (user3 != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer2 = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer2.peer = ce7.s1(chatActivityEnterView.R).m1(y57Var.k.peer_id);
                    tL_messages_sendBotRequestedPeer2.flags |= 1;
                    tL_messages_sendBotRequestedPeer2.msg_id = y57Var.e1();
                    tL_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tL_messages_sendBotRequestedPeer2.requested_peers.add(ce7.n1(user3));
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
                ((x42) obj5).W((cv1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (kqb) obj2, (Long) obj);
                break;
            case 5:
                ((x42) obj5).X((cv1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (kqb) obj2);
                break;
            case 6:
                g72 g72Var = (g72) obj5;
                cv1 cv1Var2 = (cv1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (!cv1Var2.W7()) {
                    g72Var.k0.a(tL_messageMediaPoll, g72Var.P, g72Var.n1, arrayList, true, 0, l.longValue());
                    g72Var.b.a(true);
                    break;
                } else {
                    ij.I(cv1Var2.getParentActivity(), cv1Var2.a(), new ot((Object) g72Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                }
            case 7:
                dk3 dk3Var = (dk3) obj5;
                dk3Var.l5(dk3Var.getMessagesController().M0((Long) obj4), (Runnable) obj, new lv2(dk3Var, (ii1) obj3, (e) obj2, b2));
                break;
            case 8:
                x14 x14Var = (x14) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(x14Var.w)) {
                    vl.g(x14Var.G.d1).f(arrayList3);
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        kt6 kt6Var = new kt6();
                        kt6Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        kt6Var.b = null;
                        arrayList2.add(kt6Var);
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                lw4 lw4Var = (lw4) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                lw4Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                lw4Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((zec) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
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
                        TLRPC.User h = eVar instanceof cv1 ? ((cv1) eVar).h() : null;
                        if (h == null || h.self) {
                            h = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = h;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e Q = LaunchActivity.Q();
                        if (Q != null && bo8.N2 == null) {
                            bo8 bo8Var = new bo8(Q, pdc.t0, user4, new mx4(tL_premiumGiftOption), str4, z, Q.getResourceProvider());
                            bo8Var.show();
                            bo8.N2 = bo8Var;
                        }
                    } else {
                        eVar.showDialog(new qw4(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (m01Var != null) {
                        m01Var.b();
                        break;
                    }
                }
                break;
            case 11:
                vy4 vy4Var = (vy4) obj5;
                gfc gfcVar = (gfc) obj3;
                jy4 jy4Var = (jy4) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((m01) obj4).b();
                if (gfcVar != null) {
                    gfcVar.a(Boolean.FALSE);
                }
                vy4Var.dismiss();
                if (tL_error == null) {
                    vy4Var.dismiss();
                    break;
                } else {
                    gl.d3(new pf4(jy4Var, tL_error, (byte) 11));
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                s35 s35Var = (s35) obj4;
                Runnable runnable2 = (Runnable) obj2;
                s35Var.c = (byte[]) obj;
                if (cVar.Q.get((String) obj3) == s35Var) {
                    cVar.y0(s35Var);
                    cVar.T();
                }
                runnable2.run();
                break;
            case 13:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                m88 m88Var = ((i78) obj5).a;
                eaa.B(m88Var.m2).t0(tL_document, (String) obj3, m88Var.l1, null, null, m88Var.y1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), m88Var.L1.getSendMonoForumPeerId(), m88Var.L1.getSendMessageSuggestionParams());
                m88Var.L1.j(tL_document);
                m88Var.L1.setFieldText("");
                m88Var.a0(l2.longValue() <= 0);
                break;
            case 14:
                w78 w78Var = (w78) obj5;
                q9b q9bVar = (q9b) obj4;
                cfb cfbVar = (cfb) obj3;
                g63 g63Var = (g63) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem == null) {
                    w21 Q2 = new e31(w78Var.z0.M0, g63Var).Q(R.raw.story_bomb2, 36, sc6.M0(2131744252, null));
                    Q2.a = 3;
                    Q2.k(true);
                    break;
                } else {
                    e Q3 = LaunchActivity.Q();
                    if (Q3 != null) {
                        storyItem.dialogId = q9bVar.b.longValue();
                        cfb createOverlayStoryViewer = Q3.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(w78Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.o1 = new v78(cfbVar, (byte) 0);
                        cfbVar.U();
                        break;
                    }
                }
                break;
            case 15:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                g63 g63Var2 = (g63) obj2;
                m8b m8bVar = (m8b) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(m8bVar.a));
                m88 m88Var2 = ((h88) obj5).x;
                s8b s8bVar = m88Var2.C1;
                if (contains) {
                    s8bVar.b(m8bVar.a, m88Var2.l1, storyItem2);
                    a0 = sc6.a0(null, null, 2131744380, m8bVar.b);
                } else {
                    long j2 = m88Var2.l1;
                    int i3 = m8bVar.a;
                    s8bVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    s8bVar.e0(i3, j2, arrayList4);
                    a0 = sc6.a0(null, null, 2131744140, m8bVar.b);
                }
                b00.v(a0, new e31(m88Var2.M0, g63Var2), R.raw.contact_check, 36);
                h88 h88Var = m88Var2.d1;
                if (h88Var != null) {
                    h88Var.a();
                    break;
                }
                break;
            case 16:
                Runnable[] runnableArr = (Runnable[]) obj5;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                Boolean bool = (Boolean) obj;
                gl.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new kk(textView, textView2, (byte) 22));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(t43.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    gl.e3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 17:
                r79 r79Var = (r79) obj5;
                ce7.s1(r79Var.a).G0().a(-((TLRPC.Chat) obj4).id, new ku0((Object) r79Var, obj, obj3, obj2, (byte) 18));
                break;
            case 18:
                ((r79) obj5).dismiss();
                ep7.f(pdc.t0).k(ep7.W2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 19:
                y3a y3aVar = (y3a) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i4 = y3aVar.W;
                if (ConnectionsManager.getInstance(i4).getConnectionState() == 3) {
                    ot6.d0(i4).c2(true, strArr.length != 0 ? strArr[0] : "", str5, new uu7((Object) y3aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 7), false);
                    break;
                } else {
                    runnable3.run();
                    break;
                }
            case 20:
                y3a y3aVar2 = (y3a) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i5 = y3aVar2.W;
                if (y3aVar2.a0 == 4) {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = ot6.d0(i5).e0;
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
                            while (i < size2) {
                                TLRPC.Document document = (TLRPC.Document) arrayList7.get(i);
                                longSparseArray.put(document.id, document);
                                i++;
                            }
                            arrayList5.add(arrayList6);
                        }
                    }
                    if (hashMap2 != null && !hashMap2.isEmpty() && str6.length() > 1) {
                        ot6.d0(i5).W(y3a.c2, str6, false, new ot((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                } else {
                    runnable4.run();
                    break;
                }
                break;
            case 21:
                ((sla) obj5).z0((HashSet) obj4, (TL_stories.StoryItem) obj3, (gv5) obj2, (m8b) obj);
                break;
            case 22:
                ((wvc) obj5).Z((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 23:
                c cVar2 = (c) obj4;
                cVar2.y((String) obj3, new ku0(obj5, obj, obj2, (Object) cVar2, (byte) 24));
                break;
            default:
                cwc cwcVar = (cwc) obj5;
                gfc gfcVar2 = (gfc) obj4;
                h45 h45Var = (h45) obj3;
                c cVar3 = (c) obj2;
                s35 s35Var2 = (s35) obj;
                if (s35Var2 != null) {
                    byte[] bArr = s35Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = h45Var.n();
                        if (n.length <= 0) {
                            gfcVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (!h45Var.f(bArr)) {
                        gfcVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    } else {
                        h45.i.execute(new af2(h45Var, h45Var.l(), bArr != null ? h45.p(bArr) : "", z2, new uu7(cwcVar, gfcVar2, cVar3, h45Var)));
                        break;
                    }
                } else {
                    gfcVar2.a("ADDRESS_NO_INFO");
                    break;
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
