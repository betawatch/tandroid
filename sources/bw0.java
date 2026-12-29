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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bw0 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bw0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0210, code lost:
    
        if (r6.charAt(r11) <= 57343) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x022a, code lost:
    
        if (r6.charAt(r11) != 9794) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        String a0;
        byte b = this.a;
        int i = R.raw.contact_check;
        byte b2 = 3;
        byte b3 = 2;
        byte b4 = 0;
        byte b5 = 1;
        switch (b) {
            case 0:
                hx0 hx0Var = (hx0) this.b;
                fx0 fx0Var = (fx0) this.c;
                String str = (String) this.d;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) this.e;
                k2d k2dVar = (k2d) obj;
                if (k2dVar == null) {
                    hx0Var.u(fx0Var, "requested_chat_failed", hx0.x(str, "req_id"));
                    break;
                } else {
                    q5e q5eVar = new q5e();
                    q5eVar.peer = mk7.q1(hx0Var.b0);
                    q5eVar.webapp_req_id = str;
                    q5eVar.button_id = tL_buttonTypeRequestPeer.button_id;
                    q5eVar.requested_peers.add(mk7.q1(k2dVar));
                    ConnectionsManager.getInstance(hx0Var.Q).sendRequestTyped(q5eVar, new lc(b4), new ew0((Object) hx0Var, (Object) fx0Var, (Object) str, (Object) k2dVar, (byte) 0));
                    hx0Var.u(fx0Var, "requested_chat_sent", hx0.x(str, "req_id"));
                    break;
                }
            case 1:
                hx0 hx0Var2 = (hx0) this.b;
                fx0 fx0Var2 = (fx0) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                if (((Boolean) obj).booleanValue()) {
                    hx0Var2.p0.b(str2, str3);
                    hx0Var2.u(fx0Var2, "file_download_requested", hx0.x("downloading", "status"));
                    break;
                } else {
                    hx0Var2.u(fx0Var2, "file_download_requested", hx0.x("cancelled", "status"));
                    break;
                }
            case 2:
                kj1 kj1Var = (kj1) this.b;
                kj1Var.getClass();
                nm.h3(new yh7((ax7) kj1Var, this.c, this.d, this.e, (TLRPC.TL_error) obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                dc7 dc7Var = (dc7) this.c;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) this.e;
                k2d k2dVar2 = (k2d) this.d;
                k2d k2dVar3 = (k2d) obj;
                float f = ChatActivityEnterView.s9;
                if (k2dVar3 != null) {
                    q5e q5eVar2 = new q5e();
                    q5eVar2.peer = mk7.w1(chatActivityEnterView.U).p1(dc7Var.k.peer_id);
                    q5eVar2.flags |= 1;
                    q5eVar2.msg_id = dc7Var.j1();
                    q5eVar2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    q5eVar2.requested_peers.add(mk7.q1(k2dVar3));
                    ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(q5eVar2, null);
                    long j = k2dVar2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", k2dVar3.id);
                    oz1 oz1Var = new oz1(bundle, k2dVar3, k2dVar2, j);
                    yv1 yv1Var = chatActivityEnterView.H3;
                    if (yv1Var != null) {
                        yv1Var.presentFragment(oz1Var);
                        break;
                    }
                }
                break;
            case 4:
                ((b62) this.b).m0((yv1) this.c, (TLRPC.TL_messageMediaGeo) this.d, (ule) this.e, (Long) obj);
                break;
            case 5:
                ((b62) this.b).n0((yv1) this.c, (TLRPC.TL_messageMediaVenue) this.d, (ule) this.e);
                break;
            case 6:
                p82 p82Var = (p82) this.b;
                yv1 yv1Var2 = (yv1) this.c;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                Long l = (Long) obj;
                if (yv1Var2.f8()) {
                    qk.J(yv1Var2.getParentActivity(), yv1Var2.a(), new yu((Object) p82Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    p82Var.y0.a(tL_messageMediaPoll, p82Var.g0, p82Var.C1, arrayList, true, 0, l.longValue());
                    p82Var.d.W(true);
                    break;
                }
            case 7:
                an3 an3Var = (an3) this.b;
                an3Var.u5(an3Var.getMessagesController().O0((Long) this.c), (Runnable) obj, new ex2(an3Var, (vj1) this.d, (e) this.e, b2));
                break;
            case 8:
                v44 v44Var = (v44) this.b;
                String str4 = (String) this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList3 = (ArrayList) obj;
                if (str4.equals(v44Var.w)) {
                    cn.g(v44Var.J.g1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b4 < size) {
                        Object obj2 = arrayList3.get(b4);
                        vz6 vz6Var = new vz6();
                        vz6Var.a = "animated_" + ((TLRPC.Document) obj2).id;
                        vz6Var.b = null;
                        arrayList2.add(vz6Var);
                        b4++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                h15 h15Var = (h15) this.b;
                hid hidVar = (hid) this.c;
                nbf nbfVar = (nbf) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                h15Var.d(hidVar.gift.id).c = (ArrayList) obj;
                h15Var.f(hidVar.gift.id, hidVar);
                nbfVar.a(hidVar, tL_error);
                break;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
                e eVar = (e) this.c;
                String str5 = (String) this.d;
                e21 e21Var = (e21) this.e;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!atomicBoolean.get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        k2d i2 = eVar instanceof yv1 ? ((yv1) eVar).i() : null;
                        if (i2 == null || i2.self) {
                            i2 = new s3d();
                        }
                        k2d k2dVar4 = i2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e R = LaunchActivity.R();
                        if (R != null && dw8.M2 == null) {
                            dw8 dw8Var = new dw8(R, t9f.w0, k2dVar4, new p35(tL_premiumGiftOption), str5, z, R.getResourceProvider());
                            dw8Var.show();
                            dw8.M2 = dw8Var;
                        }
                    } else {
                        eVar.showDialog(new q15(eVar, tL_payments_checkedGiftCode, str5));
                    }
                    if (e21Var != null) {
                        e21Var.b();
                        break;
                    }
                }
                break;
            case 11:
                x45 x45Var = (x45) this.b;
                e21 e21Var2 = (e21) this.c;
                ubf ubfVar = (ubf) this.d;
                k45 k45Var = (k45) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                e21Var2.b();
                if (ubfVar != null) {
                    ubfVar.a(Boolean.FALSE);
                }
                x45Var.dismiss();
                if (tL_error2 != null) {
                    nm.h3(new nj4(k45Var, tL_error2, (byte) 23));
                    break;
                } else {
                    x45Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) this.b;
                ia5 ia5Var = (ia5) this.c;
                String str6 = (String) this.d;
                Runnable runnable2 = (Runnable) this.e;
                ia5Var.c = (byte[]) obj;
                if (cVar.R.get(str6) == ia5Var) {
                    cVar.F0(ia5Var);
                    cVar.Z();
                }
                runnable2.run();
                break;
            case 13:
                ((fw7) this.b).h((TLRPC.Message) this.c, (String) this.d, (String) this.e, (String) obj);
                break;
            case 14:
                qf8 qf8Var = (qf8) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                String str7 = (String) this.d;
                Object obj3 = this.e;
                Long l2 = (Long) obj;
                tg8 tg8Var = qf8Var.a;
                oha.B(tg8Var.g2).t0(tL_document, str7, tg8Var.f1, null, null, tg8Var.s1.a, null, null, true, 0, 0, false, obj3, null, l2.longValue(), tg8Var.F1.getSendMonoForumPeerId(), tg8Var.F1.getSendMessageSuggestionParams());
                tg8Var.F1.k(tL_document);
                tg8Var.F1.setFieldText("");
                tg8Var.U(l2.longValue() <= 0);
                break;
            case 15:
                eg8 eg8Var = (eg8) this.b;
                ugb ugbVar = (ugb) this.c;
                lmb lmbVar = (lmb) this.d;
                y73 y73Var = (y73) this.e;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        storyItem.dialogId = ugbVar.b.longValue();
                        lmb createOverlayStoryViewer = R2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(eg8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.r1 = new dg8(lmbVar, (byte) 0);
                        lmbVar.U();
                        break;
                    }
                } else {
                    o41 Q = new v41(eg8Var.C0.G0, y73Var).Q(R.raw.story_bomb2, 36, fj6.M0(2131744022, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 16:
                og8 og8Var = (og8) this.b;
                HashSet hashSet = (HashSet) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                y73 y73Var2 = (y73) this.e;
                qfb qfbVar = (qfb) obj;
                boolean contains = hashSet.contains(Integer.valueOf(qfbVar.a));
                tg8 tg8Var2 = og8Var.x;
                xfb xfbVar = tg8Var2.w1;
                if (contains) {
                    xfbVar.b(qfbVar.a, tg8Var2.f1, storyItem2);
                    a0 = fj6.a0(null, null, 2131744151, qfbVar.b);
                } else {
                    long j2 = tg8Var2.f1;
                    int i3 = qfbVar.a;
                    xfbVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    xfbVar.e0(i3, j2, arrayList4);
                    a0 = fj6.a0(null, null, 2131743910, qfbVar.b);
                }
                h50.w(a0, new v41(tg8Var2.G0, y73Var2), R.raw.contact_check, 36);
                og8 og8Var2 = tg8Var2.X0;
                if (og8Var2 != null) {
                    og8Var2.a();
                    break;
                }
                break;
            case 17:
                Runnable[] runnableArr = (Runnable[]) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                TextView textView = (TextView) this.d;
                TextView textView2 = (TextView) this.e;
                Boolean bool = (Boolean) obj;
                nm.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new rl(textView, textView2, (byte) 25));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(i63.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    nm.i3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                kf9 kf9Var = (kf9) this.b;
                mk7.w1(kf9Var.a).I0().a(-((bxb) this.c).id, new bw0((Object) kf9Var, obj, this.d, this.e, (byte) 19));
                break;
            case 19:
                kf9 kf9Var2 = (kf9) this.b;
                vjd vjdVar = (vjd) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                kf9Var2.dismiss();
                ex7.f(t9f.w0).k(ex7.X2, vjdVar, Integer.valueOf(arrayList5.size()), Integer.valueOf(hashSet2.size()), (ujd) obj);
                break;
            case 20:
                qba qbaVar = (qba) this.b;
                String[] strArr = (String[]) this.c;
                String str8 = (String) this.d;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.e;
                Runnable runnable3 = (Runnable) obj;
                int i4 = qbaVar.c0;
                if (ConnectionsManager.getInstance(i4).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    zz6.e0(i4).d2(true, strArr.length != 0 ? strArr[0] : "", str8, new wy6((Object) qbaVar, (Object) linkedHashSet, (Object) runnable3, (byte) 11), false);
                    break;
                }
            case 21:
                qba qbaVar2 = (qba) this.b;
                String str9 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.e;
                Runnable runnable4 = (Runnable) obj;
                int i5 = qbaVar2.c0;
                if (qbaVar2.d0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList7 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = zz6.e0(i5).h0;
                    if (str9.length() <= 14) {
                        int length = str9.length();
                        int i6 = 0;
                        CharSequence charSequence = str9;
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
                        ArrayList arrayList8 = hashMap2 != null ? (ArrayList) hashMap2.get(charSequence.toString()) : null;
                        if (arrayList8 != null && !arrayList8.isEmpty()) {
                            arrayList7.addAll(arrayList8);
                            int size2 = arrayList8.size();
                            for (int i9 = 0; i9 < size2; i9++) {
                                TLRPC.Document document = (TLRPC.Document) arrayList8.get(i9);
                                longSparseArray.put(document.id, document);
                            }
                            arrayList6.add(arrayList7);
                        }
                    }
                    if (hashMap2 != null && !hashMap2.isEmpty() && str9.length() > 1) {
                        zz6.e0(i5).X(qba.f2, str9, false, new yu((Object) hashMap2, (Object) hashMap, (Object) arrayList6, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((nsa) this.b).G0((HashSet) this.c, (TL_stories.StoryItem) this.d, (h16) this.e, (qfb) obj);
                break;
            case 23:
                v4b v4bVar = (v4b) this.b;
                Runnable runnable5 = (Runnable) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                nbf nbfVar2 = (nbf) this.e;
                if (((Boolean) obj).booleanValue()) {
                    if (!v4bVar.L) {
                        fn9 fn9Var = v4bVar.X2;
                        if (fn9Var != null) {
                            fn9Var.b();
                            v4bVar.X2 = null;
                        }
                        x7e x7eVar = new x7e();
                        x7eVar.stargift = new ArrayList<>();
                        int size3 = arrayList9.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj4 = arrayList9.get(i10);
                            i10++;
                            y9c y9cVar = new y9c();
                            y9cVar.slug = ((TL_stars.StarGift) obj4).slug;
                            x7eVar.stargift.add(y9cVar);
                        }
                        ConnectionsManager.getInstance(v4bVar.a).sendRequestTyped(x7eVar, new lc(b4), new ew0((Object) v4bVar, (Object) nbfVar2, (Object) arrayList9, (Object) runnable5, (byte) 16));
                        break;
                    }
                } else {
                    runnable5.run();
                    break;
                }
                break;
            case 24:
                ze zeVar = (ze) this.b;
                waf wafVar = (waf) this.c;
                na5 na5Var = (na5) this.e;
                String str10 = (String) this.d;
                Boolean bool2 = (Boolean) obj;
                zeVar.dismiss();
                if (bool2.booleanValue()) {
                    xv4 xv4Var = wafVar.c;
                    if (!xv4Var.L) {
                        int i11 = wafVar.b;
                        String str11 = wafVar.d;
                        c0 c0Var = new c0(xv4Var, i11, b5);
                        mxd mxdVar = new mxd();
                        s5c s5cVar = new s5c();
                        s5cVar.username = str11;
                        mxdVar.collectible = s5cVar;
                        ConnectionsManager.getInstance(i11).sendRequest(mxdVar, new c95(c0Var, b3));
                    }
                }
                if (bool2.booleanValue() || !na5Var.m) {
                    v41 k = yaf.k();
                    if (!bool2.booleanValue()) {
                        i = R.raw.error;
                    }
                    h50.w(fj6.a0(null, null, bool2.booleanValue() ? 2131750408 : 2131750407, str10), k, i, 36);
                    break;
                } else {
                    yaf.j(yaf.k(), "WALLET_SEND_UNCERTAIN");
                    break;
                }
                break;
            case 25:
                ((euf) this.b).j0((String) this.d, (c) this.c, (e) this.e, (String) obj);
                break;
            case 26:
                luf lufVar = (luf) this.b;
                c cVar2 = (c) this.c;
                cVar2.B((String) this.d, new bw0((Object) lufVar, obj, this.e, (Object) cVar2, (byte) 27));
                break;
            default:
                luf lufVar2 = (luf) this.b;
                ubf ubfVar2 = (ubf) this.c;
                fb5 fb5Var = (fb5) this.d;
                c cVar3 = (c) this.e;
                ia5 ia5Var2 = (ia5) obj;
                if (ia5Var2 == null) {
                    ubfVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = ia5Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = fb5Var.n();
                        if (n.length <= 0) {
                            ubfVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (fb5Var.f(bArr)) {
                        fb5.i.execute(new lg2(fb5Var, fb5Var.l(), bArr != null ? fb5.p(bArr) : "", z2, new wy6(lufVar2, ubfVar2, cVar3, fb5Var)));
                        break;
                    } else {
                        ubfVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ bw0(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = obj4;
    }

    public /* synthetic */ bw0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
