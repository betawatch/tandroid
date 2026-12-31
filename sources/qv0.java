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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
    @Override // yjf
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
                ww0 ww0Var = (ww0) this.b;
                uw0 uw0Var = (uw0) this.c;
                String str = (String) this.d;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) this.e;
                s8d s8dVar = (s8d) obj;
                if (s8dVar == null) {
                    ww0Var.u(uw0Var, "requested_chat_failed", ww0.x(str, "req_id"));
                    break;
                } else {
                    ree reeVar = new ree();
                    reeVar.peer = gg7.q1(ww0Var.b0);
                    reeVar.webapp_req_id = str;
                    reeVar.button_id = tL_buttonTypeRequestPeer.button_id;
                    reeVar.requested_peers.add(gg7.q1(s8dVar));
                    ConnectionsManager.getInstance(ww0Var.Q).sendRequestTyped(reeVar, new mc(b4), new tv0((Object) ww0Var, (Object) uw0Var, (Object) str, (Object) s8dVar, (byte) 0));
                    ww0Var.u(uw0Var, "requested_chat_sent", ww0.x(str, "req_id"));
                    break;
                }
            case 1:
                ww0 ww0Var2 = (ww0) this.b;
                uw0 uw0Var2 = (uw0) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                if (((Boolean) obj).booleanValue()) {
                    ww0Var2.p0.b(str2, str3);
                    ww0Var2.u(uw0Var2, "file_download_requested", ww0.x("downloading", "status"));
                    break;
                } else {
                    ww0Var2.u(uw0Var2, "file_download_requested", ww0.x("cancelled", "status"));
                    break;
                }
            case 2:
                ti1 ti1Var = (ti1) this.b;
                ti1Var.getClass();
                pm.h3(new vd7((ss7) ti1Var, this.c, this.d, this.e, (jxb) obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                z77 z77Var = (z77) this.c;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) this.e;
                s8d s8dVar2 = (s8d) this.d;
                s8d s8dVar3 = (s8d) obj;
                float f = ChatActivityEnterView.s9;
                if (s8dVar3 != null) {
                    ree reeVar2 = new ree();
                    reeVar2.peer = gg7.w1(chatActivityEnterView.U).p1(z77Var.k.peer_id);
                    reeVar2.flags |= 1;
                    reeVar2.msg_id = z77Var.j1();
                    reeVar2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    reeVar2.requested_peers.add(gg7.q1(s8dVar3));
                    ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(reeVar2, null);
                    long j = s8dVar2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", s8dVar3.id);
                    my1 my1Var = new my1(bundle, s8dVar3, s8dVar2, j);
                    wu1 wu1Var = chatActivityEnterView.H3;
                    if (wu1Var != null) {
                        wu1Var.presentFragment(my1Var);
                        break;
                    }
                }
                break;
            case 4:
                ((x42) this.b).l0((wu1) this.c, (xfc) this.d, (wue) this.e, (Long) obj);
                break;
            case 5:
                ((x42) this.b).m0((wu1) this.c, (mgc) this.d, (wue) this.e);
                break;
            case 6:
                i72 i72Var = (i72) this.b;
                wu1 wu1Var2 = (wu1) this.c;
                hgc hgcVar = (hgc) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                Long l = (Long) obj;
                if (wu1Var2.f8()) {
                    sk.J(wu1Var2.getParentActivity(), wu1Var2.a(), new zu((Object) i72Var, (Object) hgcVar, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    i72Var.y0.b(hgcVar, i72Var.g0, i72Var.C1, arrayList, true, 0, l.longValue());
                    i72Var.d.V(true);
                    break;
                }
            case 7:
                jl3 jl3Var = (jl3) this.b;
                jl3Var.w5(jl3Var.getMessagesController().O0((Long) this.c), (Runnable) obj, new ov2(jl3Var, (ej1) this.d, (e) this.e, b2));
                break;
            case 8:
                z24 z24Var = (z24) this.b;
                String str4 = (String) this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList3 = (ArrayList) obj;
                if (str4.equals(z24Var.w)) {
                    en.g(z24Var.J.g1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b4 < size) {
                        Object obj2 = arrayList3.get(b4);
                        yv6 yv6Var = new yv6();
                        yv6Var.a = "animated_" + ((TLRPC.Document) obj2).id;
                        yv6Var.b = null;
                        arrayList2.add(yv6Var);
                        b4++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                ry4 ry4Var = (ry4) this.b;
                zqd zqdVar = (zqd) this.c;
                rjf rjfVar = (rjf) this.d;
                jxb jxbVar = (jxb) this.e;
                ry4Var.d(zqdVar.gift.id).c = (ArrayList) obj;
                ry4Var.f(zqdVar.gift.id, zqdVar);
                rjfVar.a(zqdVar, jxbVar);
                break;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
                e eVar = (e) this.c;
                String str5 = (String) this.d;
                t11 t11Var = (t11) this.e;
                bqd bqdVar = (bqd) obj;
                if (!atomicBoolean.get() && eVar.getParentActivity() != null) {
                    if (bqdVar.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = bqdVar.months;
                        s8d h = eVar instanceof wu1 ? ((wu1) eVar).h() : null;
                        if (h == null || h.self) {
                            h = new ead();
                        }
                        s8d s8dVar4 = h;
                        boolean z = bqdVar.used_date != 0;
                        e R = LaunchActivity.R();
                        if (R != null && er8.M2 == null) {
                            er8 er8Var = new er8(R, zhf.w0, s8dVar4, new y05(tL_premiumGiftOption), str5, z, R.getResourceProvider());
                            er8Var.show();
                            er8.M2 = er8Var;
                        }
                    } else {
                        eVar.showDialog(new az4(eVar, bqdVar, str5));
                    }
                    if (t11Var != null) {
                        t11Var.b();
                        break;
                    }
                }
                break;
            case 11:
                d25 d25Var = (d25) this.b;
                t11 t11Var2 = (t11) this.c;
                yjf yjfVar = (yjf) this.d;
                r15 r15Var = (r15) this.e;
                jxb jxbVar2 = (jxb) obj;
                t11Var2.b();
                if (yjfVar != null) {
                    yjfVar.a(Boolean.FALSE);
                }
                d25Var.dismiss();
                if (jxbVar2 != null) {
                    pm.h3(new hh4(r15Var, jxbVar2, (byte) 23));
                    break;
                } else {
                    d25Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) this.b;
                o75 o75Var = (o75) this.c;
                String str6 = (String) this.d;
                Runnable runnable2 = (Runnable) this.e;
                o75Var.c = (byte[]) obj;
                if (cVar.R.get(str6) == o75Var) {
                    cVar.F0(o75Var);
                    cVar.Z();
                }
                runnable2.run();
                break;
            case 13:
                ((xr7) this.b).h((fac) this.c, (String) this.d, (String) this.e, (String) obj);
                break;
            case 14:
                ya8 ya8Var = (ya8) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                String str7 = (String) this.d;
                Object obj3 = this.e;
                Long l2 = (Long) obj;
                xb8 xb8Var = ya8Var.a;
                hba.B(xb8Var.g2).t0(tL_document, str7, xb8Var.f1, null, null, xb8Var.s1.a, null, null, true, 0, 0, false, obj3, null, l2.longValue(), xb8Var.F1.getSendMonoForumPeerId(), xb8Var.F1.getSendMessageSuggestionParams());
                xb8Var.F1.k(tL_document);
                xb8Var.F1.setFieldText("");
                xb8Var.U(l2.longValue() <= 0);
                break;
            case 15:
                ib8 ib8Var = (ib8) this.b;
                q9b q9bVar = (q9b) this.c;
                efb efbVar = (efb) this.d;
                j63 j63Var = (j63) this.e;
                e0d e0dVar = (e0d) obj;
                if (e0dVar != null) {
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        e0dVar.dialogId = q9bVar.b.longValue();
                        efb createOverlayStoryViewer = R2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(ib8Var.getContext(), e0dVar, null);
                        createOverlayStoryViewer.r1 = new hb8(efbVar, (byte) 0);
                        efbVar.U();
                        break;
                    }
                } else {
                    c41 Q = new j41(ib8Var.C0.G0, j63Var).Q(R.raw.story_bomb2, 36, rf6.M0(2131744020, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 16:
                sb8 sb8Var = (sb8) this.b;
                HashSet hashSet = (HashSet) this.c;
                e0d e0dVar2 = (e0d) this.d;
                j63 j63Var2 = (j63) this.e;
                m8b m8bVar = (m8b) obj;
                boolean contains = hashSet.contains(Integer.valueOf(m8bVar.a));
                xb8 xb8Var2 = sb8Var.x;
                t8b t8bVar = xb8Var2.w1;
                if (contains) {
                    t8bVar.b(m8bVar.a, xb8Var2.f1, e0dVar2);
                    a0 = rf6.a0(null, null, 2131744149, m8bVar.b);
                } else {
                    long j2 = xb8Var2.f1;
                    int i2 = m8bVar.a;
                    t8bVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(e0dVar2);
                    t8bVar.e0(i2, j2, arrayList4);
                    a0 = rf6.a0(null, null, 2131743908, m8bVar.b);
                }
                c50.w(a0, new j41(xb8Var2.G0, j63Var2), R.raw.contact_check, 36);
                sb8 sb8Var2 = xb8Var2.X0;
                if (sb8Var2 != null) {
                    sb8Var2.a();
                    break;
                }
                break;
            case 17:
                Runnable[] runnableArr = (Runnable[]) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                TextView textView = (TextView) this.d;
                TextView textView2 = (TextView) this.e;
                Boolean bool = (Boolean) obj;
                pm.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new tl(textView, textView2, (byte) 25));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(t43.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    pm.i3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                z99 z99Var = (z99) this.b;
                gg7.w1(z99Var.a).I0().j(-((iqb) this.c).id, new qv0((Object) z99Var, obj, this.d, this.e, (byte) 19));
                break;
            case 19:
                z99 z99Var2 = (z99) this.b;
                psd psdVar = (psd) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                z99Var2.dismiss();
                ws7.f(zhf.w0).k(ws7.X2, psdVar, Integer.valueOf(arrayList5.size()), Integer.valueOf(hashSet2.size()), (osd) obj);
                break;
            case 20:
                q5a q5aVar = (q5a) this.b;
                String[] strArr = (String[]) this.c;
                String str8 = (String) this.d;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.e;
                Runnable runnable3 = (Runnable) obj;
                int i3 = q5aVar.c0;
                if (ConnectionsManager.getInstance(i3).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    cw6.e0(i3).d2(true, strArr.length != 0 ? strArr[0] : "", str8, new av6((Object) q5aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 11), false);
                    break;
                }
            case 21:
                q5a q5aVar2 = (q5a) this.b;
                String str9 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.e;
                Runnable runnable4 = (Runnable) obj;
                int i4 = q5aVar2.c0;
                if (q5aVar2.d0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList7 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = cw6.e0(i4).h0;
                    if (str9.length() <= 14) {
                        int length = str9.length();
                        int i5 = 0;
                        CharSequence charSequence = str9;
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
                        ArrayList arrayList8 = hashMap2 != null ? (ArrayList) hashMap2.get(charSequence.toString()) : null;
                        if (arrayList8 != null && !arrayList8.isEmpty()) {
                            arrayList7.addAll(arrayList8);
                            int size2 = arrayList8.size();
                            for (int i8 = 0; i8 < size2; i8++) {
                                TLRPC.Document document = (TLRPC.Document) arrayList8.get(i8);
                                longSparseArray.put(document.id, document);
                            }
                            arrayList6.add(arrayList7);
                        }
                    }
                    if (hashMap2 != null && !hashMap2.isEmpty() && str9.length() > 1) {
                        cw6.e0(i4).X(q5a.f2, str9, false, new zu((Object) hashMap2, (Object) hashMap, (Object) arrayList6, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((tla) this.b).G0((HashSet) this.c, (e0d) this.d, (wx5) this.e, (m8b) obj);
                break;
            case 23:
                zxa zxaVar = (zxa) this.b;
                Runnable runnable5 = (Runnable) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                rjf rjfVar2 = (rjf) this.e;
                if (((Boolean) obj).booleanValue()) {
                    if (!zxaVar.L) {
                        sh9 sh9Var = zxaVar.X2;
                        if (sh9Var != null) {
                            sh9Var.b();
                            zxaVar.X2 = null;
                        }
                        yge ygeVar = new yge();
                        ygeVar.stargift = new ArrayList<>();
                        int size3 = arrayList9.size();
                        int i9 = 0;
                        while (i9 < size3) {
                            Object obj4 = arrayList9.get(i9);
                            i9++;
                            a6c a6cVar = new a6c();
                            a6cVar.slug = ((fwc) obj4).slug;
                            ygeVar.stargift.add(a6cVar);
                        }
                        ConnectionsManager.getInstance(zxaVar.a).sendRequestTyped(ygeVar, new mc(b4), new tv0((Object) zxaVar, (Object) rjfVar2, (Object) arrayList9, (Object) runnable5, (byte) 16));
                        break;
                    }
                } else {
                    runnable5.run();
                    break;
                }
                break;
            case 24:
                bf bfVar = (bf) this.b;
                zif zifVar = (zif) this.c;
                t75 t75Var = (t75) this.e;
                String str10 = (String) this.d;
                Boolean bool2 = (Boolean) obj;
                bfVar.dismiss();
                if (bool2.booleanValue()) {
                    jt4 jt4Var = zifVar.c;
                    if (!jt4Var.L) {
                        int i10 = zifVar.b;
                        String str11 = zifVar.d;
                        c0 c0Var = new c0(jt4Var, i10, b5);
                        o6e o6eVar = new o6e();
                        w0c w0cVar = new w0c();
                        w0cVar.username = str11;
                        o6eVar.collectible = w0cVar;
                        ConnectionsManager.getInstance(i10).sendRequest(o6eVar, new h65(c0Var, b3));
                    }
                }
                if (bool2.booleanValue() || !t75Var.m) {
                    j41 k = bjf.k();
                    if (!bool2.booleanValue()) {
                        i = R.raw.error;
                    }
                    c50.w(rf6.a0(null, null, bool2.booleanValue() ? 2131750408 : 2131750407, str10), k, i, 36);
                    break;
                } else {
                    bjf.j(bjf.k(), "WALLET_SEND_UNCERTAIN");
                    break;
                }
                break;
            case 25:
                ((c2g) this.b).i0((String) this.d, (c) this.c, (e) this.e, (String) obj);
                break;
            case 26:
                j2g j2gVar = (j2g) this.b;
                c cVar2 = (c) this.c;
                cVar2.B((String) this.d, new qv0((Object) j2gVar, obj, this.e, (Object) cVar2, (byte) 27));
                break;
            default:
                j2g j2gVar2 = (j2g) this.b;
                yjf yjfVar2 = (yjf) this.c;
                l85 l85Var = (l85) this.d;
                c cVar3 = (c) this.e;
                o75 o75Var2 = (o75) obj;
                if (o75Var2 == null) {
                    yjfVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = o75Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = l85Var.n();
                        if (n.length <= 0) {
                            yjfVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (l85Var.f(bArr)) {
                        l85.i.execute(new ef2(l85Var, l85Var.l(), bArr != null ? l85.p(bArr) : "", z2, new av6(j2gVar2, yjfVar2, cVar3, l85Var)));
                        break;
                    } else {
                        yjfVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ qv0(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = obj4;
    }

    public /* synthetic */ qv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
