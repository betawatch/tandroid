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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_sendBotRequestedPeer;
import org.telegram.tlgen.TLMethod_payments_craftStarGift;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv0 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pv0(ChatActivityEnterView chatActivityEnterView, fc7 fc7Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = fc7Var;
        this.e = tL_buttonTypeRequestPeer;
        this.d = user;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0164, code lost:
    
        if (r10.charAt(r11) <= 57343) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017e, code lost:
    
        if (r10.charAt(r11) != 9794) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // cqc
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
                vw0 vw0Var = (vw0) obj5;
                sw0 sw0Var = (sw0) obj4;
                String str = (String) obj3;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (user == null) {
                    vw0Var.u(sw0Var, "requested_chat_failed", vw0.x(str, "req_id"));
                    break;
                } else {
                    TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer = new TLMethod_messages_sendBotRequestedPeer();
                    tLMethod_messages_sendBotRequestedPeer.peer = pk7.p1(vw0Var.V);
                    tLMethod_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tLMethod_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tLMethod_messages_sendBotRequestedPeer.requested_peers.add(pk7.p1(user));
                    ConnectionsManager.getInstance(vw0Var.N).sendRequestTyped(tLMethod_messages_sendBotRequestedPeer, new tc(b3), new sv0((Object) vw0Var, (Object) sw0Var, (Object) str, (Object) user, (byte) 0));
                    vw0Var.u(sw0Var, "requested_chat_sent", vw0.x(str, "req_id"));
                    break;
                }
            case 1:
                vw0 vw0Var2 = (vw0) obj5;
                sw0 sw0Var2 = (sw0) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    vw0Var2.m0.b(str2, str3);
                    vw0Var2.u(sw0Var2, "file_download_requested", vw0.x("downloading", "status"));
                    break;
                } else {
                    vw0Var2.u(sw0Var2, "file_download_requested", vw0.x("cancelled", "status"));
                    break;
                }
            case 2:
                fj1 fj1Var = (fj1) obj5;
                fj1Var.getClass();
                bm.g3(new di7((Object) fj1Var, obj4, obj3, obj2, obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                fc7 fc7Var = (fc7) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                int i = ChatActivityEnterView.V7;
                if (user3 != null) {
                    TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer2 = new TLMethod_messages_sendBotRequestedPeer();
                    tLMethod_messages_sendBotRequestedPeer2.peer = pk7.u1(chatActivityEnterView.R).o1(fc7Var.k.peer_id);
                    tLMethod_messages_sendBotRequestedPeer2.flags |= 1;
                    tLMethod_messages_sendBotRequestedPeer2.msg_id = fc7Var.i1();
                    tLMethod_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tLMethod_messages_sendBotRequestedPeer2.requested_peers.add(pk7.p1(user3));
                    ConnectionsManager.getInstance(chatActivityEnterView.R).sendRequest(tLMethod_messages_sendBotRequestedPeer2, null);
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
                ((c62) obj5).l0((zv1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (k0c) obj2, (Long) obj);
                break;
            case 5:
                ((c62) obj5).m0((zv1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (k0c) obj2);
                break;
            case 6:
                q82 q82Var = (q82) obj5;
                zv1 zv1Var2 = (zv1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (zv1Var2.U7()) {
                    dk.J(zv1Var2.getParentActivity(), zv1Var2.a(), new mu((Object) q82Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    q82Var.v0.c(tL_messageMediaPoll, q82Var.d0, q82Var.z1, arrayList, true, 0, l.longValue());
                    q82Var.d.V(true);
                    break;
                }
            case 7:
                om3 om3Var = (om3) obj5;
                om3Var.n5(om3Var.getMessagesController().M0((Long) obj4), (Runnable) obj, new n13(om3Var, (pj1) obj3, (e) obj2, b2));
                break;
            case 8:
                n44 n44Var = (n44) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(n44Var.w)) {
                    qm.g(n44Var.G.d1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj6 = arrayList3.get(b3);
                        qz6 qz6Var = new qz6();
                        qz6Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        qz6Var.b = null;
                        arrayList2.add(qz6Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                l05 l05Var = (l05) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                l05Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                l05Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((vpc) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
                break;
            case 10:
                e eVar = (e) obj4;
                String str4 = (String) obj3;
                r11 r11Var = (r11) obj2;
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
                        e R = LaunchActivity.R();
                        if (R != null && mw8.J2 == null) {
                            mw8 mw8Var = new mw8(R, znc.t0, user4, new t25(tL_premiumGiftOption), str4, z, R.getResourceProvider());
                            mw8Var.show();
                            mw8.J2 = mw8Var;
                        }
                    } else {
                        eVar.showDialog(new u05(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (r11Var != null) {
                        r11Var.b();
                        break;
                    }
                }
                break;
            case 11:
                a45 a45Var = (a45) obj5;
                cqc cqcVar = (cqc) obj3;
                o35 o35Var = (o35) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((r11) obj4).b();
                if (cqcVar != null) {
                    cqcVar.a(Boolean.FALSE);
                }
                a45Var.dismiss();
                if (tL_error != null) {
                    bm.g3(new pi4(o35Var, tL_error, (byte) 15));
                    break;
                } else {
                    a45Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                c95 c95Var = (c95) obj4;
                Runnable runnable2 = (Runnable) obj2;
                c95Var.c = (byte[]) obj;
                if (cVar.R.get((String) obj3) == c95Var) {
                    cVar.F0(c95Var);
                    cVar.Z();
                }
                runnable2.run();
                break;
            case 13:
                ((yv7) obj5).h((TLRPC.Message) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 14:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                vg8 vg8Var = ((sf8) obj5).a;
                pia.B(vg8Var.d2).t0(tL_document, (String) obj3, vg8Var.c1, null, null, vg8Var.p1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), vg8Var.C1.getSendMonoForumPeerId(), vg8Var.C1.getSendMessageSuggestionParams());
                vg8Var.C1.j(tL_document);
                vg8Var.C1.setFieldText("");
                vg8Var.U(l2.longValue() <= 0);
                break;
            case 15:
                gg8 gg8Var = (gg8) obj5;
                wib wibVar = (wib) obj4;
                qob qobVar = (qob) obj3;
                n83 n83Var = (n83) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        storyItem.dialogId = wibVar.b.longValue();
                        qob createOverlayStoryViewer = R2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(gg8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.o1 = new fg8(qobVar, (byte) 0);
                        qobVar.U();
                        break;
                    }
                } else {
                    b41 Q = new j41(gg8Var.z0.D0, n83Var).Q(R.raw.story_bomb2, 36, wi6.M0(2131744084, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 16:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                n83 n83Var2 = (n83) obj2;
                shb shbVar = (shb) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(shbVar.a));
                vg8 vg8Var2 = ((qg8) obj5).x;
                yhb yhbVar = vg8Var2.t1;
                if (contains) {
                    yhbVar.b(shbVar.a, vg8Var2.c1, storyItem2);
                    a0 = wi6.a0(null, null, 2131744212, shbVar.b);
                } else {
                    long j2 = vg8Var2.c1;
                    int i3 = shbVar.a;
                    yhbVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    yhbVar.e0(i3, j2, arrayList4);
                    a0 = wi6.a0(null, null, 2131743972, shbVar.b);
                }
                o40.w(a0, new j41(vg8Var2.D0, n83Var2), R.raw.contact_check, 36);
                qg8 qg8Var = vg8Var2.U0;
                if (qg8Var != null) {
                    qg8Var.a();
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
                valueAnimatorArr[0].setInterpolator(a73.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    bm.h3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                ig9 ig9Var = (ig9) obj5;
                pk7.u1(ig9Var.a).G0().a(-((TLRPC.Chat) obj4).id, new pv0((Object) ig9Var, obj, obj3, obj2, (byte) 19));
                break;
            case 19:
                ((ig9) obj5).dismiss();
                xw7.f(znc.t0).k(xw7.X2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 20:
                jca jcaVar = (jca) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i4 = jcaVar.W;
                if (ConnectionsManager.getInstance(i4).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    uz6.e0(i4).d2(true, strArr.length != 0 ? strArr[0] : "", str5, new dv7((Object) jcaVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
                    break;
                }
            case 21:
                jca jcaVar2 = (jca) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i5 = jcaVar2.W;
                if (jcaVar2.a0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = uz6.e0(i5).e0;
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
                        uz6.e0(i5).X(jca.c2, str6, false, new mu((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((kua) obj5).F0((HashSet) obj4, (TL_stories.StoryItem) obj3, (g16) obj2, (shb) obj);
                break;
            case 23:
                o6b o6bVar = (o6b) obj5;
                Runnable runnable5 = (Runnable) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                vpc vpcVar = (vpc) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (!o6bVar.I) {
                        fo9 fo9Var = o6bVar.U2;
                        if (fo9Var != null) {
                            fo9Var.b();
                            o6bVar.U2 = null;
                        }
                        TLMethod_payments_craftStarGift tLMethod_payments_craftStarGift = new TLMethod_payments_craftStarGift();
                        int size3 = arrayList8.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj7 = arrayList8.get(i10);
                            i10++;
                            TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                            tL_inputSavedStarGiftSlug.slug = ((TL_stars.StarGift) obj7).slug;
                            tLMethod_payments_craftStarGift.stargift.add(tL_inputSavedStarGiftSlug);
                        }
                        ConnectionsManager.getInstance(o6bVar.a).sendRequestTyped(tLMethod_payments_craftStarGift, new tc(b3), new sv0((Object) o6bVar, (Object) vpcVar, (Object) arrayList8, (Object) runnable5, (byte) 15));
                        break;
                    }
                } else {
                    runnable5.run();
                    break;
                }
                break;
            case 24:
                ((b7d) obj5).b0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 25:
                c cVar2 = (c) obj4;
                cVar2.B((String) obj3, new pv0(obj5, obj, obj2, (Object) cVar2, (byte) 26));
                break;
            default:
                h7d h7dVar = (h7d) obj5;
                cqc cqcVar2 = (cqc) obj4;
                y95 y95Var = (y95) obj3;
                c cVar3 = (c) obj2;
                c95 c95Var2 = (c95) obj;
                if (c95Var2 == null) {
                    cqcVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = c95Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = y95Var.n();
                        if (n.length <= 0) {
                            cqcVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (y95Var.f(bArr)) {
                        y95.i.execute(new yg2(y95Var, y95Var.l(), bArr != null ? y95.p(bArr) : "", z2, new dv7(h7dVar, cqcVar2, cVar3, y95Var)));
                        break;
                    } else {
                        cqcVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ pv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ pv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
