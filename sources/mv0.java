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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv0 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
    @Override // xjf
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
                sw0 sw0Var = (sw0) this.b;
                qw0 qw0Var = (qw0) this.c;
                String str = (String) this.d;
                mib mibVar = (mib) this.e;
                w8d w8dVar = (w8d) obj;
                if (w8dVar == null) {
                    sw0Var.u(qw0Var, "requested_chat_failed", sw0.x(str, "req_id"));
                    break;
                } else {
                    xee xeeVar = new xee();
                    xeeVar.peer = rd7.q1(sw0Var.b0);
                    xeeVar.webapp_req_id = str;
                    xeeVar.button_id = mibVar.button_id;
                    xeeVar.requested_peers.add(rd7.q1(w8dVar));
                    ConnectionsManager.getInstance(sw0Var.Q).sendRequestTyped(xeeVar, new mc(b4), new pv0((Object) sw0Var, (Object) qw0Var, (Object) str, (Object) w8dVar, (byte) 0));
                    sw0Var.u(qw0Var, "requested_chat_sent", sw0.x(str, "req_id"));
                    break;
                }
            case 1:
                sw0 sw0Var2 = (sw0) this.b;
                qw0 qw0Var2 = (qw0) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                if (((Boolean) obj).booleanValue()) {
                    sw0Var2.p0.b(str2, str3);
                    sw0Var2.u(qw0Var2, "file_download_requested", sw0.x("downloading", "status"));
                    break;
                } else {
                    sw0Var2.u(qw0Var2, "file_download_requested", sw0.x("cancelled", "status"));
                    break;
                }
            case 2:
                mi1 mi1Var = (mi1) this.b;
                mi1Var.getClass();
                pm.h3(new ib7((fq7) mi1Var, this.c, this.d, this.e, (bvb) obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                n57 n57Var = (n57) this.c;
                mib mibVar2 = (mib) this.e;
                w8d w8dVar2 = (w8d) this.d;
                w8d w8dVar3 = (w8d) obj;
                float f = ChatActivityEnterView.s9;
                if (w8dVar3 != null) {
                    xee xeeVar2 = new xee();
                    xeeVar2.peer = rd7.w1(chatActivityEnterView.U).p1(n57Var.k.peer_id);
                    xeeVar2.flags |= 1;
                    xeeVar2.msg_id = n57Var.j1();
                    xeeVar2.button_id = mibVar2.button_id;
                    xeeVar2.requested_peers.add(rd7.q1(w8dVar3));
                    ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(xeeVar2, null);
                    long j = w8dVar2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", w8dVar3.id);
                    zx1 zx1Var = new zx1(bundle, w8dVar3, w8dVar2, j);
                    ku1 ku1Var = chatActivityEnterView.H3;
                    if (ku1Var != null) {
                        ku1Var.presentFragment(zx1Var);
                        break;
                    }
                }
                break;
            case 4:
                ((k42) this.b).m0((ku1) this.c, (pec) this.d, (ave) this.e, (Long) obj);
                break;
            case 5:
                ((k42) this.b).n0((ku1) this.c, (gfc) this.d, (ave) this.e);
                break;
            case 6:
                s62 s62Var = (s62) this.b;
                ku1 ku1Var2 = (ku1) this.c;
                bfc bfcVar = (bfc) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                Long l = (Long) obj;
                if (ku1Var2.f8()) {
                    sk.J(ku1Var2.getParentActivity(), ku1Var2.a(), new zu((Object) s62Var, (Object) bfcVar, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    s62Var.y0.a(bfcVar, s62Var.g0, s62Var.C1, arrayList, true, 0, l.longValue());
                    s62Var.d.V(true);
                    break;
                }
            case 7:
                dk3 dk3Var = (dk3) this.b;
                dk3Var.w5(dk3Var.getMessagesController().O0((Long) this.c), (Runnable) obj, new qu2(dk3Var, (xi1) this.d, (e) this.e, b2));
                break;
            case 8:
                h14 h14Var = (h14) this.b;
                String str4 = (String) this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList3 = (ArrayList) obj;
                if (str4.equals(h14Var.w)) {
                    en.g(h14Var.J.g1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b4 < size) {
                        Object obj2 = arrayList3.get(b4);
                        qt6 qt6Var = new qt6();
                        qt6Var.a = "animated_" + ((dsb) obj2).id;
                        qt6Var.b = null;
                        arrayList2.add(qt6Var);
                        b4++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                xw4 xw4Var = (xw4) this.b;
                erd erdVar = (erd) this.c;
                qjf qjfVar = (qjf) this.d;
                bvb bvbVar = (bvb) this.e;
                xw4Var.d(erdVar.gift.id).c = (ArrayList) obj;
                xw4Var.f(erdVar.gift.id, erdVar);
                qjfVar.a(erdVar, bvbVar);
                break;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
                e eVar = (e) this.c;
                String str5 = (String) this.d;
                o11 o11Var = (o11) this.e;
                gqd gqdVar = (gqd) obj;
                if (!atomicBoolean.get() && eVar.getParentActivity() != null) {
                    if (gqdVar.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = gqdVar.months;
                        w8d l2 = eVar instanceof ku1 ? ((ku1) eVar).l() : null;
                        if (l2 == null || l2.self) {
                            l2 = new iad();
                        }
                        w8d w8dVar4 = l2;
                        boolean z = gqdVar.used_date != 0;
                        e R = LaunchActivity.R();
                        if (R != null && do8.M2 == null) {
                            do8 do8Var = new do8(R, yhf.w0, w8dVar4, new cz4(tL_premiumGiftOption), str5, z, R.getResourceProvider());
                            do8Var.show();
                            do8.M2 = do8Var;
                        }
                    } else {
                        eVar.showDialog(new fx4(eVar, gqdVar, str5));
                    }
                    if (o11Var != null) {
                        o11Var.b();
                        break;
                    }
                }
                break;
            case 11:
                h05 h05Var = (h05) this.b;
                o11 o11Var2 = (o11) this.c;
                xjf xjfVar = (xjf) this.d;
                vz4 vz4Var = (vz4) this.e;
                bvb bvbVar2 = (bvb) obj;
                o11Var2.b();
                if (xjfVar != null) {
                    xjfVar.a(Boolean.FALSE);
                }
                h05Var.dismiss();
                if (bvbVar2 != null) {
                    pm.h3(new of4(vz4Var, bvbVar2, (byte) 23));
                    break;
                } else {
                    h05Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) this.b;
                s55 s55Var = (s55) this.c;
                String str6 = (String) this.d;
                Runnable runnable2 = (Runnable) this.e;
                s55Var.c = (byte[]) obj;
                if (cVar.R.get(str6) == s55Var) {
                    cVar.F0(s55Var);
                    cVar.Z();
                }
                runnable2.run();
                break;
            case 13:
                ((jp7) this.b).h((a9c) this.c, (String) this.d, (String) this.e, (String) obj);
                break;
            case 14:
                h88 h88Var = (h88) this.b;
                rsb rsbVar = (rsb) this.c;
                String str7 = (String) this.d;
                Object obj3 = this.e;
                Long l3 = (Long) obj;
                f98 f98Var = h88Var.a;
                u6a.B(f98Var.g2).t0(rsbVar, str7, f98Var.f1, null, null, f98Var.s1.a, null, null, true, 0, 0, false, obj3, null, l3.longValue(), f98Var.F1.getSendMonoForumPeerId(), f98Var.F1.getSendMessageSuggestionParams());
                f98Var.F1.j(rsbVar);
                f98Var.F1.setFieldText("");
                f98Var.U(l3.longValue() <= 0);
                break;
            case 15:
                q88 q88Var = (q88) this.b;
                k4b k4bVar = (k4b) this.c;
                v9b v9bVar = (v9b) this.d;
                e53 e53Var = (e53) this.e;
                i0d i0dVar = (i0d) obj;
                if (i0dVar != null) {
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        i0dVar.dialogId = k4bVar.b.longValue();
                        v9b createOverlayStoryViewer = R2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(q88Var.getContext(), i0dVar, null);
                        createOverlayStoryViewer.r1 = new p88(v9bVar, (byte) 0);
                        v9bVar.U();
                        break;
                    }
                } else {
                    w31 Q = new d41(q88Var.C0.G0, e53Var).Q(R.raw.story_bomb2, 36, md6.M0(2131743985, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 16:
                a98 a98Var = (a98) this.b;
                HashSet hashSet = (HashSet) this.c;
                i0d i0dVar2 = (i0d) this.d;
                e53 e53Var2 = (e53) this.e;
                h3b h3bVar = (h3b) obj;
                boolean contains = hashSet.contains(Integer.valueOf(h3bVar.a));
                f98 f98Var2 = a98Var.x;
                o3b o3bVar = f98Var2.w1;
                if (contains) {
                    o3bVar.b(h3bVar.a, f98Var2.f1, i0dVar2);
                    a0 = md6.a0(null, null, 2131744114, h3bVar.b);
                } else {
                    long j2 = f98Var2.f1;
                    int i2 = h3bVar.a;
                    o3bVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(i0dVar2);
                    o3bVar.e0(i2, j2, arrayList4);
                    a0 = md6.a0(null, null, 2131743855, h3bVar.b);
                }
                b50.w(a0, new d41(f98Var2.G0, e53Var2), R.raw.contact_check, 36);
                a98 a98Var2 = f98Var2.X0;
                if (a98Var2 != null) {
                    a98Var2.a();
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
                valueAnimatorArr[0].setInterpolator(q33.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    pm.i3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 18:
                j69 j69Var = (j69) this.b;
                rd7.w1(j69Var.a).I0().B(-((jlb) this.c).id, new mv0((Object) j69Var, obj, this.d, this.e, (byte) 19));
                break;
            case 19:
                j69 j69Var2 = (j69) this.b;
                vsd vsdVar = (vsd) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                j69Var2.dismiss();
                jq7.f(yhf.w0).k(jq7.X2, vsdVar, Integer.valueOf(arrayList5.size()), Integer.valueOf(hashSet2.size()), (usd) obj);
                break;
            case 20:
                d1a d1aVar = (d1a) this.b;
                String[] strArr = (String[]) this.c;
                String str8 = (String) this.d;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.e;
                Runnable runnable3 = (Runnable) obj;
                int i3 = d1aVar.c0;
                if (ConnectionsManager.getInstance(i3).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    ut6.e0(i3).d2(true, strArr.length != 0 ? strArr[0] : "", str8, new rq6((Object) d1aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 11), false);
                    break;
                }
            case 21:
                d1a d1aVar2 = (d1a) this.b;
                String str9 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.e;
                Runnable runnable4 = (Runnable) obj;
                int i4 = d1aVar2.c0;
                if (d1aVar2.d0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList7 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = ut6.e0(i4).h0;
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
                                dsb dsbVar = (dsb) arrayList8.get(i8);
                                longSparseArray.put(dsbVar.id, dsbVar);
                            }
                            arrayList6.add(arrayList7);
                        }
                    }
                    if (hashMap2 != null && !hashMap2.isEmpty() && str9.length() > 1) {
                        ut6.e0(i4).X(d1a.f2, str9, false, new zu((Object) hashMap2, (Object) hashMap, (Object) arrayList6, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 22:
                ((yga) this.b).G0((HashSet) this.c, (i0d) this.d, (uv5) this.e, (h3b) obj);
                break;
            case 23:
                bta btaVar = (bta) this.b;
                Runnable runnable5 = (Runnable) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                qjf qjfVar2 = (qjf) this.e;
                if (((Boolean) obj).booleanValue()) {
                    if (!btaVar.L) {
                        xd9 xd9Var = btaVar.X2;
                        if (xd9Var != null) {
                            xd9Var.b();
                            btaVar.X2 = null;
                        }
                        ghe gheVar = new ghe();
                        gheVar.stargift = new ArrayList<>();
                        int size3 = arrayList9.size();
                        int i9 = 0;
                        while (i9 < size3) {
                            Object obj4 = arrayList9.get(i9);
                            i9++;
                            k4c k4cVar = new k4c();
                            k4cVar.slug = ((cwc) obj4).slug;
                            gheVar.stargift.add(k4cVar);
                        }
                        ConnectionsManager.getInstance(btaVar.a).sendRequestTyped(gheVar, new mc(b4), new pv0((Object) btaVar, (Object) qjfVar2, (Object) arrayList9, (Object) runnable5, (byte) 16));
                        break;
                    }
                } else {
                    runnable5.run();
                    break;
                }
                break;
            case 24:
                bf bfVar = (bf) this.b;
                yif yifVar = (yif) this.c;
                x55 x55Var = (x55) this.e;
                String str10 = (String) this.d;
                Boolean bool2 = (Boolean) obj;
                bfVar.dismiss();
                if (bool2.booleanValue()) {
                    pr4 pr4Var = yifVar.c;
                    if (!pr4Var.L) {
                        int i10 = yifVar.b;
                        String str11 = yifVar.d;
                        c0 c0Var = new c0(pr4Var, i10, b5);
                        t6e t6eVar = new t6e();
                        bzb bzbVar = new bzb();
                        bzbVar.username = str11;
                        t6eVar.collectible = bzbVar;
                        ConnectionsManager.getInstance(i10).sendRequest(t6eVar, new l45(c0Var, b3));
                    }
                }
                if (bool2.booleanValue() || !x55Var.m) {
                    d41 k = ajf.k();
                    if (!bool2.booleanValue()) {
                        i = R.raw.error;
                    }
                    b50.w(md6.a0(null, null, bool2.booleanValue() ? 2131750408 : 2131750407, str10), k, i, 36);
                    break;
                } else {
                    ajf.j(ajf.k(), "WALLET_SEND_UNCERTAIN");
                    break;
                }
                break;
            case 25:
                ((y1g) this.b).h0((String) this.d, (c) this.c, (e) this.e, (String) obj);
                break;
            case 26:
                f2g f2gVar = (f2g) this.b;
                c cVar2 = (c) this.c;
                cVar2.B((String) this.d, new mv0((Object) f2gVar, obj, this.e, (Object) cVar2, (byte) 27));
                break;
            default:
                f2g f2gVar2 = (f2g) this.b;
                xjf xjfVar2 = (xjf) this.c;
                p65 p65Var = (p65) this.d;
                c cVar3 = (c) this.e;
                s55 s55Var2 = (s55) obj;
                if (s55Var2 == null) {
                    xjfVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = s55Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = p65Var.n();
                        if (n.length <= 0) {
                            xjfVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (p65Var.f(bArr)) {
                        p65.i.execute(new je2(p65Var, p65Var.l(), bArr != null ? p65.p(bArr) : "", z2, new rq6(f2gVar2, xjfVar2, cVar3, p65Var)));
                        break;
                    } else {
                        xjfVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ mv0(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = obj4;
    }

    public /* synthetic */ mv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
