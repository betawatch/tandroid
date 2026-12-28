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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bw0 implements d8f {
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
    @Override // d8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        String a0;
        byte b = this.a;
        int i = R.raw.contact_check;
        byte b2 = 2;
        byte b3 = 0;
        byte b4 = 1;
        switch (b) {
            case 0:
                hx0 hx0Var = (hx0) this.b;
                ex0 ex0Var = (ex0) this.c;
                String str = (String) this.d;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) this.e;
                qzc qzcVar = (qzc) obj;
                if (qzcVar == null) {
                    hx0Var.u(ex0Var, "requested_chat_failed", hx0.x(str, "req_id"));
                    break;
                } else {
                    t2e t2eVar = new t2e();
                    t2eVar.peer = gj7.q1(hx0Var.b0);
                    t2eVar.webapp_req_id = str;
                    t2eVar.button_id = tL_buttonTypeRequestPeer.button_id;
                    t2eVar.requested_peers.add(gj7.q1(qzcVar));
                    ConnectionsManager.getInstance(hx0Var.Q).sendRequestTyped(t2eVar, new lc(b3), new ew0((Object) hx0Var, (Object) ex0Var, (Object) str, (Object) qzcVar, (byte) 0));
                    hx0Var.u(ex0Var, "requested_chat_sent", hx0.x(str, "req_id"));
                    break;
                }
            case 1:
                hx0 hx0Var2 = (hx0) this.b;
                ex0 ex0Var2 = (ex0) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                if (((Boolean) obj).booleanValue()) {
                    hx0Var2.p0.b(str2, str3);
                    hx0Var2.u(ex0Var2, "file_download_requested", hx0.x("downloading", "status"));
                    break;
                } else {
                    hx0Var2.u(ex0Var2, "file_download_requested", hx0.x("cancelled", "status"));
                    break;
                }
            case 2:
                jj1 jj1Var = (jj1) this.b;
                jj1Var.getClass();
                nm.h3(new sg7((uv7) jj1Var, this.c, this.d, this.e, (TLRPC.TL_error) obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                xa7 xa7Var = (xa7) this.c;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) this.e;
                qzc qzcVar2 = (qzc) this.d;
                qzc qzcVar3 = (qzc) obj;
                float f = ChatActivityEnterView.s9;
                if (qzcVar3 != null) {
                    t2e t2eVar2 = new t2e();
                    t2eVar2.peer = gj7.w1(chatActivityEnterView.U).p1(xa7Var.k.peer_id);
                    t2eVar2.flags |= 1;
                    t2eVar2.msg_id = xa7Var.j1();
                    t2eVar2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    t2eVar2.requested_peers.add(gj7.q1(qzcVar3));
                    ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(t2eVar2, null);
                    long j = qzcVar2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", qzcVar3.id);
                    nz1 nz1Var = new nz1(bundle, qzcVar3, qzcVar2, j);
                    yv1 yv1Var = chatActivityEnterView.H3;
                    if (yv1Var != null) {
                        yv1Var.presentFragment(nz1Var);
                        break;
                    }
                }
                break;
            case 4:
                ((a62) this.b).m0((yv1) this.c, (TLRPC.TL_messageMediaGeo) this.d, (wie) this.e, (Long) obj);
                break;
            case 5:
                ((a62) this.b).n0((yv1) this.c, (TLRPC.TL_messageMediaVenue) this.d, (wie) this.e);
                break;
            case 6:
                o82 o82Var = (o82) this.b;
                yv1 yv1Var2 = (yv1) this.c;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                Long l = (Long) obj;
                if (yv1Var2.f8()) {
                    qk.J(yv1Var2.getParentActivity(), yv1Var2.a(), new yu((Object) o82Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    o82Var.y0.a(tL_messageMediaPoll, o82Var.g0, o82Var.C1, arrayList, true, 0, l.longValue());
                    o82Var.d.V(true);
                    break;
                }
            case 7:
                zm3 zm3Var = (zm3) this.b;
                zm3Var.u5(zm3Var.getMessagesController().O0((Long) this.c), (Runnable) obj, new u03(zm3Var, (uj1) this.d, (e) this.e, b2));
                break;
            case 8:
                u44 u44Var = (u44) this.b;
                String str4 = (String) this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList3 = (ArrayList) obj;
                if (str4.equals(u44Var.w)) {
                    cn.g(u44Var.J.g1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj2 = arrayList3.get(b3);
                        oy6 oy6Var = new oy6();
                        oy6Var.a = "animated_" + ((TLRPC.Document) obj2).id;
                        oy6Var.b = null;
                        arrayList2.add(oy6Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                g15 g15Var = (g15) this.b;
                nfd nfdVar = (nfd) this.c;
                w7f w7fVar = (w7f) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                g15Var.d(nfdVar.gift.id).c = (ArrayList) obj;
                g15Var.f(nfdVar.gift.id, nfdVar);
                w7fVar.a(nfdVar, tL_error);
                break;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
                e eVar = (e) this.c;
                String str5 = (String) this.d;
                d21 d21Var = (d21) this.e;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!atomicBoolean.get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        qzc i2 = eVar instanceof yv1 ? ((yv1) eVar).i() : null;
                        if (i2 == null || i2.self) {
                            i2 = new y0d();
                        }
                        qzc qzcVar4 = i2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e R = LaunchActivity.R();
                        if (R != null && ku8.M2 == null) {
                            ku8 ku8Var = new ku8(R, b6f.w0, qzcVar4, new o35(tL_premiumGiftOption), str5, z, R.getResourceProvider());
                            ku8Var.show();
                            ku8.M2 = ku8Var;
                        }
                    } else {
                        eVar.showDialog(new p15(eVar, tL_payments_checkedGiftCode, str5));
                    }
                    if (d21Var != null) {
                        d21Var.b();
                        break;
                    }
                }
                break;
            case 11:
                w45 w45Var = (w45) this.b;
                d21 d21Var2 = (d21) this.c;
                d8f d8fVar = (d8f) this.d;
                j45 j45Var = (j45) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                d21Var2.b();
                if (d8fVar != null) {
                    d8fVar.a(Boolean.FALSE);
                }
                w45Var.dismiss();
                if (tL_error2 != null) {
                    nm.h3(new mj4(j45Var, tL_error2, (byte) 23));
                    break;
                } else {
                    w45Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) this.b;
                ha5 ha5Var = (ha5) this.c;
                String str6 = (String) this.d;
                Runnable runnable2 = (Runnable) this.e;
                ha5Var.c = (byte[]) obj;
                if (cVar.R.get(str6) == ha5Var) {
                    cVar.F0(ha5Var);
                    cVar.Z();
                }
                runnable2.run();
                break;
            case 13:
                ((zu7) this.b).h((TLRPC.Message) this.c, (String) this.d, (String) this.e, (String) obj);
                break;
            case 14:
                yd8 yd8Var = (yd8) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                String str7 = (String) this.d;
                Object obj3 = this.e;
                Long l2 = (Long) obj;
                bf8 bf8Var = yd8Var.a;
                vfa.B(bf8Var.g2).t0(tL_document, str7, bf8Var.f1, null, null, bf8Var.s1.a, null, null, true, 0, 0, false, obj3, null, l2.longValue(), bf8Var.F1.getSendMonoForumPeerId(), bf8Var.F1.getSendMessageSuggestionParams());
                bf8Var.F1.k(tL_document);
                bf8Var.F1.setFieldText("");
                bf8Var.U(l2.longValue() <= 0);
                break;
            case 15:
                me8 me8Var = (me8) this.b;
                bfb bfbVar = (bfb) this.c;
                qkb qkbVar = (qkb) this.d;
                x73 x73Var = (x73) this.e;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        storyItem.dialogId = bfbVar.b.longValue();
                        qkb createOverlayStoryViewer = R2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(me8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.r1 = new le8(qkbVar, (byte) 0);
                        qkbVar.U();
                        break;
                    }
                } else {
                    n41 Q = new u41(me8Var.C0.G0, x73Var).Q(R.raw.story_bomb2, 36, ki6.M0(2131744056, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 16:
                we8 we8Var = (we8) this.b;
                HashSet hashSet = (HashSet) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                x73 x73Var2 = (x73) this.e;
                xdb xdbVar = (xdb) obj;
                boolean contains = hashSet.contains(Integer.valueOf(xdbVar.a));
                bf8 bf8Var2 = we8Var.x;
                deb debVar = bf8Var2.w1;
                if (contains) {
                    debVar.b(xdbVar.a, bf8Var2.f1, storyItem2);
                    a0 = ki6.a0(null, null, 2131744184, xdbVar.b);
                } else {
                    long j2 = bf8Var2.f1;
                    int i3 = xdbVar.a;
                    debVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    debVar.e0(i3, j2, arrayList4);
                    a0 = ki6.a0(null, null, 2131743944, xdbVar.b);
                }
                h50.w(a0, new u41(bf8Var2.G0, x73Var2), R.raw.contact_check, 36);
                we8 we8Var2 = bf8Var2.X0;
                if (we8Var2 != null) {
                    we8Var2.a();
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
                valueAnimatorArr[0].setInterpolator(h63.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    nm.i3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                sd9 sd9Var = (sd9) this.b;
                gj7.w1(sd9Var.a).I0().a(-((tub) this.c).id, new bw0((Object) sd9Var, obj, this.d, this.e, (byte) 19));
                break;
            case 19:
                sd9 sd9Var2 = (sd9) this.b;
                bhd bhdVar = (bhd) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                sd9Var2.dismiss();
                yv7.f(b6f.w0).k(yv7.X2, bhdVar, Integer.valueOf(arrayList5.size()), Integer.valueOf(hashSet2.size()), (ahd) obj);
                break;
            case 20:
                v9a v9aVar = (v9a) this.b;
                String[] strArr = (String[]) this.c;
                String str8 = (String) this.d;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.e;
                Runnable runnable3 = (Runnable) obj;
                int i4 = v9aVar.c0;
                if (ConnectionsManager.getInstance(i4).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    sy6.e0(i4).d2(true, strArr.length != 0 ? strArr[0] : "", str8, new bg7((Object) v9aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 9), false);
                    break;
                }
            case 21:
                v9a v9aVar2 = (v9a) this.b;
                String str9 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.e;
                Runnable runnable4 = (Runnable) obj;
                int i5 = v9aVar2.c0;
                if (v9aVar2.d0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList7 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = sy6.e0(i5).h0;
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
                        sy6.e0(i5).X(v9a.f2, str9, false, new yu((Object) hashMap2, (Object) hashMap, (Object) arrayList6, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((uqa) this.b).G0((HashSet) this.c, (TL_stories.StoryItem) this.d, (g16) this.e, (xdb) obj);
                break;
            case 23:
                c3b c3bVar = (c3b) this.b;
                Runnable runnable5 = (Runnable) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                w7f w7fVar2 = (w7f) this.e;
                if (((Boolean) obj).booleanValue()) {
                    if (!c3bVar.L) {
                        ml9 ml9Var = c3bVar.X2;
                        if (ml9Var != null) {
                            ml9Var.b();
                            c3bVar.X2 = null;
                        }
                        a5e a5eVar = new a5e();
                        a5eVar.stargift = new ArrayList<>();
                        int size3 = arrayList9.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj4 = arrayList9.get(i10);
                            i10++;
                            h7c h7cVar = new h7c();
                            h7cVar.slug = ((TL_stars.StarGift) obj4).slug;
                            a5eVar.stargift.add(h7cVar);
                        }
                        ConnectionsManager.getInstance(c3bVar.a).sendRequestTyped(a5eVar, new lc(b3), new ew0((Object) c3bVar, (Object) w7fVar2, (Object) arrayList9, (Object) runnable5, (byte) 16));
                        break;
                    }
                } else {
                    runnable5.run();
                    break;
                }
                break;
            case 24:
                ze zeVar = (ze) this.b;
                d7f d7fVar = (d7f) this.c;
                ma5 ma5Var = (ma5) this.e;
                String str10 = (String) this.d;
                Boolean bool2 = (Boolean) obj;
                zeVar.dismiss();
                if (bool2.booleanValue()) {
                    wv4 wv4Var = d7fVar.c;
                    if (!wv4Var.L) {
                        int i11 = d7fVar.b;
                        String str11 = d7fVar.d;
                        c0 c0Var = new c0(wv4Var, i11, b4);
                        rud rudVar = new rud();
                        b3c b3cVar = new b3c();
                        b3cVar.username = str11;
                        rudVar.collectible = b3cVar;
                        ConnectionsManager.getInstance(i11).sendRequest(rudVar, new b95(c0Var, b2));
                    }
                }
                if (bool2.booleanValue() || !ma5Var.m) {
                    u41 k = f7f.k();
                    if (!bool2.booleanValue()) {
                        i = R.raw.error;
                    }
                    h50.w(ki6.a0(null, null, bool2.booleanValue() ? 2131750408 : 2131750407, str10), k, i, 36);
                    break;
                } else {
                    f7f.j(f7f.k(), "WALLET_SEND_UNCERTAIN");
                    break;
                }
                break;
            case 25:
                ((lqf) this.b).j0((String) this.d, (c) this.c, (e) this.e, (String) obj);
                break;
            case 26:
                sqf sqfVar = (sqf) this.b;
                c cVar2 = (c) this.c;
                cVar2.B((String) this.d, new bw0((Object) sqfVar, obj, this.e, (Object) cVar2, (byte) 27));
                break;
            default:
                sqf sqfVar2 = (sqf) this.b;
                d8f d8fVar2 = (d8f) this.c;
                db5 db5Var = (db5) this.d;
                c cVar3 = (c) this.e;
                ha5 ha5Var2 = (ha5) obj;
                if (ha5Var2 == null) {
                    d8fVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = ha5Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = db5Var.n();
                        if (n.length <= 0) {
                            d8fVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (db5Var.f(bArr)) {
                        db5.i.execute(new kg2(db5Var, db5Var.l(), bArr != null ? db5.p(bArr) : "", z2, new bg7(sqfVar2, d8fVar2, cVar3, db5Var)));
                        break;
                    } else {
                        d8fVar2.a("STORAGE_OLD_PUBLIC_KEY");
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
