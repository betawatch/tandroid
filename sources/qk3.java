// default package

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qk3(int i, String str, boolean z, mbd mbdVar, h62 h62Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = mbdVar;
        this.e = h62Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x028a, code lost:
    
        if (r2.isEmpty() != false) goto L122;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList<w8d> arrayList;
        String str;
        dsb dsbVar;
        byte b = this.a;
        int i2 = 2;
        char c = 2;
        char c2 = 1;
        final byte b2 = 0;
        final boolean z = this.d;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.f;
        final int i3 = this.b;
        switch (b) {
            case 0:
                vk3 vk3Var = (vk3) obj3;
                uee ueeVar = (uee) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = vk3Var.Z;
                int i4 = vk3Var.T;
                if (i3 == vk3Var.j0 && TextUtils.equals(ueeVar.q, vk3Var.k0)) {
                    vk3Var.f0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof und) {
                        und undVar = (und) tLObject;
                        hg7.c0(i4).s1(undVar.users, undVar.chats, true, true);
                        rd7.w1(i4).o4(undVar.users, false);
                        rd7.w1(i4).h4(undVar.chats, false);
                        ArrayList<a9c> arrayList3 = undVar.messages;
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            a9c a9cVar = arrayList3.get(i5);
                            i5++;
                            n57 n57Var = new n57(i4, a9cVar, false, true);
                            n57Var.a6(vk3Var.k0, true);
                            arrayList2.add(n57Var);
                        }
                        vk3Var.h0 = undVar instanceof ynd;
                        arrayList2.size();
                        vk3Var.i0 = undVar.next_rate;
                    }
                    vk3Var.O(true);
                    break;
                }
                break;
            case 1:
                ww9 ww9Var = (ww9) obj3;
                uee ueeVar2 = (uee) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = ww9Var.V;
                int i6 = ww9Var.T;
                if (i3 == ww9Var.g0 && TextUtils.equals(ueeVar2.q, ww9Var.h0)) {
                    ww9Var.c0 = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof und) {
                        und undVar2 = (und) tLObject2;
                        hg7.c0(i6).s1(undVar2.users, undVar2.chats, true, true);
                        rd7.w1(i6).o4(undVar2.users, false);
                        rd7.w1(i6).h4(undVar2.chats, false);
                        ArrayList<a9c> arrayList5 = undVar2.messages;
                        int size2 = arrayList5.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            a9c a9cVar2 = arrayList5.get(i7);
                            i7++;
                            n57 n57Var2 = new n57(i6, a9cVar2, false, true);
                            n57Var2.a6(ww9Var.h0, true);
                            arrayList4.add(n57Var2);
                        }
                        ww9Var.e0 = undVar2 instanceof ynd;
                        arrayList4.size();
                        ww9Var.f0 = undVar2.next_rate;
                    }
                    ww9Var.O(true);
                    break;
                }
                break;
            case 2:
                final yz6 yz6Var = (yz6) obj3;
                final xz6 xz6Var = (xz6) obj;
                yz6Var.j0((zz6) obj2, new xz6() { // from class: qz6
                    @Override // xz6
                    public final void a(ey6 ey6Var) {
                        xz6 xz6Var2 = xz6Var;
                        yz6 yz6Var2 = yz6.this;
                        gz6 gz6Var = yz6Var2.j;
                        qg2 qg2Var = yz6Var2.g;
                        int i8 = i3;
                        if (!qg2Var.B(ey6Var, i8)) {
                            if (i8 == 1) {
                                gz6Var.t();
                                if (gz6Var.t.s()) {
                                    return;
                                }
                                dog.g("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        qh7 qh7Var = gz6Var.e;
                        gz6Var.q(ey6Var);
                        qh7Var.getClass();
                        try {
                            xz6Var2.a(ey6Var);
                        } catch (RemoteException e) {
                            dog.h("MediaSessionLegacyStub", "Exception in " + ey6Var, e);
                        }
                        if (z) {
                            oi8 oi8Var = new oi8();
                            oi8Var.a.c(i8);
                            oi8Var.b();
                            gz6Var.n(ey6Var);
                        }
                    }
                });
                break;
            case 3:
                rd7 rd7Var = (rd7) obj3;
                jlb jlbVar = (jlb) obj2;
                final bn1 bn1Var = (bn1) obj;
                LongSparseIntArray longSparseIntArray = rd7Var.x0;
                xj6 xj6Var = rd7Var.w0;
                ArrayList arrayList6 = (ArrayList) xj6Var.f(jlbVar.id);
                xj6 xj6Var2 = rd7Var.y0;
                ArrayList arrayList7 = (ArrayList) xj6Var2.f(jlbVar.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i3));
                        break;
                    }
                    xj6Var.e(jlbVar.id);
                    if (jlbVar.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i3));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        xj6Var2.e(jlbVar.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        xj6Var.k(jlbVar.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i3))) {
                        arrayList6.add(Integer.valueOf(i3));
                    }
                    if (rd7Var.v0.indexOfKey(jlbVar.id) < 0) {
                        if (bn1Var != null) {
                            pm.h3(new Runnable() { // from class: w87
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    bn1 bn1Var2 = bn1Var;
                                    switch (b3) {
                                        case 0:
                                            bn1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            bn1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        rd7Var.L0(jlbVar.id, 3, 0L, null);
                    } else if (bn1Var != null) {
                        final char c3 = c2 == true ? 1 : 0;
                        pm.h3(new Runnable() { // from class: w87
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c3;
                                bn1 bn1Var2 = bn1Var;
                                switch (b3) {
                                    case 0:
                                        bn1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        bn1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (jlbVar.megagroup && !jlbVar.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            xj6Var2.k(jlbVar.id, arrayList7);
                        }
                        if (!arrayList7.contains(Integer.valueOf(i3))) {
                            arrayList7.add(Integer.valueOf(i3));
                        }
                        if (longSparseIntArray.indexOfKey(jlbVar.id) < 0) {
                            longSparseIntArray.put(jlbVar.id, 0);
                            break;
                        }
                    }
                }
                break;
            case 4:
                a18 a18Var = (a18) obj3;
                ir5 ir5Var = (ir5) obj;
                a18Var.d((p48) obj2, i3, z ? a18Var.h : null);
                if (z) {
                    a18Var.h = null;
                }
                if (ir5Var != null) {
                    ir5Var.run();
                    break;
                }
                break;
            case 5:
                u6a u6aVar = (u6a) obj3;
                TLObject tLObject3 = (TLObject) obj;
                k6a k6aVar = (k6a) obj2;
                if (tLObject3 instanceof kec) {
                    kec kecVar = (kec) tLObject3;
                    x1c x1cVar = new x1c();
                    x1cVar.live_photo = true;
                    x1cVar.file = k6aVar.j;
                    x1cVar.spoiler = z;
                    if (i3 != 0) {
                        x1cVar.ttl_seconds = i3;
                        x1cVar.flags |= 2;
                    }
                    izb izbVar = new izb((byte) 0);
                    x1cVar.video = izbVar;
                    dsb dsbVar2 = kecVar.document;
                    izbVar.id = dsbVar2.id;
                    izbVar.access_hash = dsbVar2.access_hash;
                    izbVar.file_reference = dsbVar2.file_reference;
                    TLMethod tLMethod = k6aVar.c;
                    if (tLMethod instanceof cfe) {
                        ((cfe) tLMethod).media = x1cVar;
                    } else if (tLMethod instanceof d6e) {
                        ((d6e) tLMethod).media = x1cVar;
                    } else if (tLMethod instanceof p7e) {
                        ((p7e) tLMethod).answer.input_media = x1cVar;
                    } else {
                        ((d9e) tLMethod).media = x1cVar;
                    }
                    u6aVar.M(tLMethod, k6aVar.m, k6aVar.f, k6aVar, k6aVar.K, null, k6aVar.H);
                    break;
                } else {
                    k6aVar.c();
                    break;
                }
            case 6:
                eva evaVar = (eva) obj3;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = evaVar.l;
                int i8 = evaVar.a;
                if (((int[]) obj2)[0] == evaVar.m) {
                    evaVar.i = false;
                    evaVar.m = -1;
                    if (tLObject4 instanceof zqd) {
                        zqd zqdVar = (zqd) tLObject4;
                        rd7 w1 = rd7.w1(i8);
                        ArrayList<w8d> arrayList9 = zqdVar.users;
                        if (arrayList9 == null || (i3 != -1 && i3 == w1.E4)) {
                            i = 2;
                        } else {
                            long e = w1.getUserConfig().e();
                            int i9 = 0;
                            while (true) {
                                if (i9 < arrayList9.size()) {
                                    w8d w8dVar = arrayList9.get(i9);
                                    i = i2;
                                    if (w8dVar == null || w8dVar.id != e) {
                                        i9++;
                                        i2 = i;
                                    } else {
                                        arrayList = new ArrayList<>(arrayList9);
                                        arrayList.remove(i9);
                                    }
                                } else {
                                    i = i2;
                                    arrayList = null;
                                }
                            }
                            if (arrayList != null) {
                                arrayList9 = arrayList;
                            }
                        }
                        w1.o4(arrayList9, false);
                        rd7.w1(i8).h4(zqdVar.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(zqdVar.gifts);
                        evaVar.k = zqdVar.next_offset;
                        evaVar.n = zqdVar.count;
                        evaVar.h = (zqdVar.flags & i) != 0 ? Boolean.valueOf(zqdVar.chat_notifications_enabled) : null;
                        evaVar.j = arrayList8.size() > evaVar.n || evaVar.k == null;
                    } else {
                        i = 2;
                        evaVar.j = true;
                    }
                    jq7 f = jq7.f(i8);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(evaVar.b);
                    objArr[1] = evaVar;
                    f.k(jq7.M3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = yhf.h(i3).g0;
                    if (str == null) {
                        ut6.e0(i3).F();
                        break;
                    }
                } else {
                    str = yhf.h(i3).f0;
                    if (str == null) {
                        ut6.e0(i3).C();
                        break;
                    }
                }
                jpd r0 = ut6.e0(i3).r0(str);
                if (r0 == null) {
                    r0 = ut6.e0(i3).p0(str);
                }
                if (r0 != null) {
                    int i10 = 0;
                    while (true) {
                        if (i10 < r0.packs.size()) {
                            tzc tzcVar = r0.packs.get(i10);
                            if (!TextUtils.equals(tzcVar.emoticon, str2) || tzcVar.documents.isEmpty()) {
                                i10++;
                            } else {
                                long longValue = tzcVar.documents.get(0).longValue();
                                for (int i11 = 0; i11 < r0.documents.size(); i11++) {
                                    dsbVar = r0.documents.get(i11);
                                    if (dsbVar == null || dsbVar.id != longValue) {
                                    }
                                }
                            }
                        }
                    }
                    dsbVar = null;
                    if (dsbVar == null && !r0.documents.isEmpty()) {
                        dsbVar = r0.documents.get(0);
                    }
                } else {
                    dsbVar = null;
                }
                if (dsbVar != null) {
                    imageReceiver.y0 = true;
                    imageReceiver.k1 = new cla(zArr, c);
                    aeb e2 = iuh.e(dsbVar, eve.U6, 0.3f, null);
                    qnc y = sc4.y(dsbVar.thumbs, jq7.p2, true, null, true);
                    imageReceiver.L(0);
                    imageReceiver.X(vo5.b(dsbVar), "160_160_nr", vo5.c(y, dsbVar), "160_160", e2, dsbVar.size, "tgs", r0, 1);
                    break;
                } else {
                    ut6.e0(i3).f1(str, false, r0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                mbd mbdVar = (mbd) obj2;
                h62 h62Var = (h62) obj;
                n4g[] n4gVarArr = n4g.f;
                n4g n4gVar = n4gVarArr[i3];
                if (n4gVar == null) {
                    n4gVar = new n4g(i3);
                    n4gVarArr[i3] = n4gVar;
                }
                n4gVar.d(str3, this.d, mbdVar.document, mbdVar, h62Var);
                break;
        }
    }

    public /* synthetic */ qk3(yz6 yz6Var, zz6 zz6Var, int i, xz6 xz6Var, boolean z) {
        this.a = (byte) 2;
        this.f = yz6Var;
        this.c = zz6Var;
        this.b = i;
        this.e = xz6Var;
        this.d = z;
    }

    public /* synthetic */ qk3(rd7 rd7Var, jlb jlbVar, boolean z, int i, bn1 bn1Var) {
        this.a = (byte) 3;
        this.f = rd7Var;
        this.c = jlbVar;
        this.d = z;
        this.b = i;
        this.e = bn1Var;
    }

    public /* synthetic */ qk3(a18 a18Var, p48 p48Var, int i, boolean z, ir5 ir5Var) {
        this.a = (byte) 4;
        this.f = a18Var;
        this.c = p48Var;
        this.b = i;
        this.d = z;
        this.e = ir5Var;
    }

    public /* synthetic */ qk3(u6a u6aVar, TLObject tLObject, k6a k6aVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = u6aVar;
        this.e = tLObject;
        this.c = k6aVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ qk3(eva evaVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = evaVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ qk3(jgf jgfVar, int i, uee ueeVar, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = jgfVar;
        this.b = i;
        this.c = ueeVar;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ qk3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
