// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.zip.Inflater;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class hea implements pv4, bs7, okb, ug9 {
    public static hea e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public hea(Typeface typeface, ek7 ek7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.d = typeface;
        this.a = ek7Var;
        this.c = new gk7(1024);
        int a = ek7Var.a(6);
        if (a != 0) {
            int i5 = a + ek7Var.a;
            i = ek7Var.b.getInt(ek7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = ek7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + ek7Var.a;
            i2 = ek7Var.b.getInt(ek7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            uz3 uz3Var = new uz3(this, i7);
            dk7 b = uz3Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.b, i7 << 1);
            dk7 b2 = uz3Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (!(i3 > 0)) {
                pf6.i("invalid metadata codepoint length");
                throw null;
            }
            gk7 gk7Var = (gk7) this.c;
            dk7 b3 = uz3Var.b();
            int a5 = b3.a(16);
            if (a5 != 0) {
                int i9 = a5 + b3.a;
                i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            gk7Var.a(uz3Var, 0, i4 - 1);
        }
    }

    public static void C(long j, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hashMap.remove(arrayList.get(i));
        }
    }

    public static synchronized hea t() {
        hea heaVar;
        synchronized (hea.class) {
            heaVar = e;
            if (heaVar == null) {
                heaVar = new hea((byte) 0);
                e = heaVar;
            }
        }
        return heaVar;
    }

    public final boolean A(f9 f9Var, e67 e67Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        llb o = o(f9Var);
        lra lraVar = (lra) this.d;
        Menu menu = (Menu) lraVar.get(e67Var);
        if (menu == null) {
            menu = new c77((Context) this.b, e67Var);
            lraVar.put(e67Var, menu);
        }
        return callback.onCreateActionMode(o, menu);
    }

    public final kr3 B(String str) {
        if (str == null) {
            h7d.j("input must not be null");
            return null;
        }
        or3 or3Var = new or3((ArrayList) this.a, (pt5) this.c, (ArrayList) this.b);
        int i = 0;
        while (true) {
            int length = str.length();
            int i2 = i;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                char charAt = str.charAt(i2);
                if (charAt == '\n' || charAt == '\r') {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                break;
            }
            or3Var.i(str.substring(i, i2));
            i = i2 + 1;
            if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                i = i2 + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            or3Var.i(str.substring(i));
        }
        or3Var.f(or3Var.n);
        ot5 g1 = or3Var.j.g1(new up4((Object) or3Var.k, (Object) or3Var.m, (byte) 5));
        Iterator it = or3Var.o.iterator();
        while (it.hasNext()) {
            ((y1) it.next()).g(g1);
        }
        kr3 kr3Var = (kr3) or3Var.l.b;
        Iterator it2 = ((ArrayList) this.d).iterator();
        if (it2.hasNext()) {
            throw x07.l(it2);
        }
        return kr3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005f, code lost:
    
        if (r9.d(r0) != r6) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[Catch: all -> 0x008d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x008d, blocks: (B:25:0x0061, B:29:0x0071), top: B:24:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(yy2 yy2Var) {
        ix9 ix9Var;
        int i;
        zn7 zn7Var;
        Throwable th;
        zn7 zn7Var2;
        hea heaVar;
        try {
            if (yy2Var instanceof ix9) {
                ix9Var = (ix9) yy2Var;
                int i2 = ix9Var.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ix9Var.e = i2 - TLObject.FLAG_31;
                    Object obj = ix9Var.c;
                    i = ix9Var.e;
                    gfc gfcVar = gfc.a;
                    tz2 tz2Var = tz2.a;
                    if (i != 0) {
                        j4f.b(obj);
                        if (!(((mr2) this.b).v() instanceof ct5)) {
                            return gfcVar;
                        }
                        zn7Var = (zn7) this.a;
                        ix9Var.a = this;
                        ix9Var.b = zn7Var;
                        ix9Var.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                knb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            zn7Var2 = ix9Var.b;
                            heaVar = ix9Var.a;
                            try {
                                j4f.b(obj);
                                ((mr2) heaVar.b).B(gfcVar);
                                zn7Var2.f(null);
                                return gfcVar;
                            } catch (Throwable th2) {
                                th = th2;
                                zn7Var2.f(null);
                                throw th;
                            }
                        }
                        zn7 zn7Var3 = ix9Var.b;
                        hea heaVar2 = ix9Var.a;
                        j4f.b(obj);
                        zn7Var = zn7Var3;
                        this = heaVar2;
                    }
                    if (((mr2) this.b).v() instanceof ct5) {
                        zn7Var.f(null);
                        return gfcVar;
                    }
                    ix9Var.a = this;
                    ix9Var.b = zn7Var;
                    ix9Var.e = 2;
                    if (this.i(ix9Var) != tz2Var) {
                        heaVar = this;
                        zn7Var2 = zn7Var;
                        ((mr2) heaVar.b).B(gfcVar);
                        zn7Var2.f(null);
                        return gfcVar;
                    }
                    return tz2Var;
                }
            }
            if (((mr2) this.b).v() instanceof ct5) {
            }
        } catch (Throwable th3) {
            zn7 zn7Var4 = zn7Var;
            th = th3;
            zn7Var2 = zn7Var4;
            zn7Var2.f(null);
            throw th;
        }
        ix9Var = new ix9(this, yy2Var);
        Object obj2 = ix9Var.c;
        i = ix9Var.e;
        gfc gfcVar2 = gfc.a;
        tz2 tz2Var2 = tz2.a;
        if (i != 0) {
        }
    }

    @Override // okb
    public final void E(byte[] bArr, int i, int i2, nkb nkbVar, lv2 lv2Var) {
        m63 m63Var;
        int i3;
        int i4;
        int i5;
        int D;
        ec8 ec8Var = (ec8) this.c;
        int[] iArr = ec8Var.b;
        d38 d38Var = ec8Var.a;
        d38 d38Var2 = (d38) this.b;
        d38 d38Var3 = (d38) this.a;
        d38Var3.L(i + i2, bArr);
        d38Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (hic.R(d38Var3, d38Var2, inflater)) {
            d38Var3.L(d38Var2.c, d38Var2.a);
        }
        int i6 = 0;
        ec8Var.d = 0;
        ec8Var.e = 0;
        ec8Var.f = 0;
        ec8Var.g = 0;
        ec8Var.h = 0;
        ec8Var.i = 0;
        d38Var.K(0);
        ec8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (d38Var3.a() >= 3) {
            int i7 = d38Var3.c;
            int A = d38Var3.A();
            int H = d38Var3.H();
            int i8 = d38Var3.b + H;
            if (i8 > i7) {
                d38Var3.N(i7);
                i3 = i6;
                m63Var = null;
            } else {
                char c = 128;
                if (A != 128) {
                    switch (A) {
                        case 20:
                            if (H % 5 == 2) {
                                d38Var3.O(2);
                                Arrays.fill(iArr, i6);
                                int i9 = H / 5;
                                int i10 = i6;
                                while (i10 < i9) {
                                    int A2 = d38Var3.A();
                                    char c2 = c;
                                    double A3 = d38Var3.A();
                                    double A4 = d38Var3.A() - 128;
                                    double A5 = d38Var3.A() - 128;
                                    iArr[A2] = (d38Var3.A() << 24) | (hic.i((int) ((1.402d * A4) + A3), 0, es7.d4) << 16) | (hic.i((int) ((A3 - (0.34414d * A5)) - (A4 * 0.71414d)), 0, es7.d4) << 8) | hic.i((int) ((A5 * 1.772d) + A3), 0, es7.d4);
                                    i10++;
                                    c = c2;
                                    ec8Var = ec8Var;
                                }
                                ec8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                d38Var3.O(3);
                                int i11 = H - 4;
                                if (((d38Var3.A() & 128) != 0 ? 1 : i6) != 0) {
                                    if (i11 >= 7 && (D = d38Var3.D()) >= 4) {
                                        ec8Var.h = d38Var3.H();
                                        ec8Var.i = d38Var3.H();
                                        d38Var.K(D - 4);
                                        i11 = H - 11;
                                    }
                                }
                                int i12 = d38Var.b;
                                int i13 = d38Var.c;
                                if (i12 < i13 && i11 > 0) {
                                    int min = Math.min(i11, i13 - i12);
                                    d38Var3.k(i12, min, d38Var.a);
                                    d38Var.N(i12 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                ec8Var.d = d38Var3.H();
                                ec8Var.e = d38Var3.H();
                                d38Var3.O(11);
                                ec8Var.f = d38Var3.H();
                                ec8Var.g = d38Var3.H();
                                break;
                            }
                            break;
                    }
                    m63Var = null;
                    i3 = 0;
                } else {
                    if (ec8Var.d == 0 || ec8Var.e == 0 || ec8Var.h == 0 || ec8Var.i == 0 || (i4 = d38Var.c) == 0 || d38Var.b != i4 || !ec8Var.c) {
                        m63Var = null;
                    } else {
                        d38Var.N(0);
                        int i14 = ec8Var.h * ec8Var.i;
                        int[] iArr2 = new int[i14];
                        int i15 = 0;
                        while (i15 < i14) {
                            int A6 = d38Var.A();
                            if (A6 != 0) {
                                i5 = i15 + 1;
                                iArr2[i15] = iArr[A6];
                            } else {
                                int A7 = d38Var.A();
                                if (A7 != 0) {
                                    i5 = ((A7 & 64) == 0 ? A7 & 63 : ((A7 & 63) << 8) | d38Var.A()) + i15;
                                    Arrays.fill(iArr2, i15, i5, (A7 & 128) == 0 ? iArr[0] : iArr[d38Var.A()]);
                                }
                            }
                            i15 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, ec8Var.h, ec8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = ec8Var.f;
                        float f3 = ec8Var.d;
                        float f4 = f2 / f3;
                        float f5 = ec8Var.g;
                        float f6 = ec8Var.e;
                        m63Var = new m63(null, null, null, createBitmap, f5 / f6, 0, 0, f4, 0, TLObject.FLAG_31, -3.4028235E38f, ec8Var.h / f3, ec8Var.i / f6, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                    }
                    i3 = 0;
                    ec8Var.d = 0;
                    ec8Var.e = 0;
                    ec8Var.f = 0;
                    ec8Var.g = 0;
                    ec8Var.h = 0;
                    ec8Var.i = 0;
                    d38Var.K(0);
                    ec8Var.c = false;
                }
                d38Var3.N(i8);
            }
            if (m63Var != null) {
                arrayList.add(m63Var);
            }
            i6 = i3;
        }
        lv2Var.accept(new p63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final vh0 F(List list) {
        vh0 vh0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList f2 = f(list);
        if (f2.size() < 2) {
            return (vh0) xwe.a(f2, null);
        }
        Collections.sort(f2, new ta((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((vh0) f2.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= f2.size()) {
                break;
            }
            vh0 vh0Var2 = (vh0) f2.get(i3);
            if (i2 == vh0Var2.c) {
                arrayList.add(new Pair(vh0Var2.b, Integer.valueOf(vh0Var2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (vh0) f2.get(0);
            }
        }
        vh0 vh0Var3 = (vh0) hashMap.get(arrayList);
        if (vh0Var3 != null) {
            return vh0Var3;
        }
        List subList = f2.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((vh0) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.d).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                vh0Var = (vh0) xwe.b(subList);
                break;
            }
            vh0Var = (vh0) subList.get(i);
            i6 += vh0Var.d;
            if (nextInt < i6) {
                break;
            }
            i++;
        }
        hashMap.put(arrayList, vh0Var);
        return vh0Var;
    }

    public final synchronized void G(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.a;
        if (countDownLatch == null || ((ArrayList) this.b) == null) {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
        if (((Exception) this.d) == null) {
            this.d = exc;
        }
        countDownLatch.countDown();
    }

    public final Bundle H(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.c;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    public final synchronized void I(rta rtaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) == null || (arrayList = (ArrayList) this.b) == null) {
            throw new IllegalStateException("Cannot set socket before awaiting!");
        }
        if (((Socket) this.c) == null) {
            this.c = socket;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                rta rtaVar2 = (rta) obj;
                if (rtaVar2 != rtaVar) {
                    rtaVar2.a(new InterruptedException());
                    rtaVar2.interrupt();
                }
            }
        } else {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
        ((CountDownLatch) this.a).countDown();
    }

    @Override // okb
    public final int K() {
        return 2;
    }

    @Override // bs7
    public final void a() {
        rn7 rn7Var = (rn7) this.c;
        if (((as7) this.b) == null) {
            return;
        }
        hea heaVar = (hea) this.d;
        if (heaVar != null) {
            heaVar.a();
            this.d = null;
        }
        int i = rn7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            es7 es7Var = (es7) this.a;
            as7 as7Var = (as7) this.b;
            if (i2 < 0 || i2 >= rn7Var.b) {
                pf6.g(rn7Var.b - 1, ep9.l(i2, "Index ", " must be in 0.."));
                return;
            }
            es7Var.n(as7Var, rn7Var.a[i2]);
        }
        rn7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final hea b(int i) {
        if (((as7) this.b) == null) {
            return this;
        }
        rn7 rn7Var = (rn7) this.c;
        int i2 = rn7Var.b + 1;
        int[] iArr = rn7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            rn7Var.a = iArr;
        }
        int i3 = rn7Var.b;
        iArr[i3] = i;
        rn7Var.b = i3 + 1;
        ((es7) this.a).a((as7) this.b, i);
        return this;
    }

    public final void c(as4 as4Var) {
        if (((ArrayList) this.a).contains(as4Var)) {
            el4.h(as4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.a)) {
            ((ArrayList) this.a).add(as4Var);
        }
        as4Var.w = true;
    }

    public final hea d(int i) {
        if (((as7) this.b) == null) {
            return this;
        }
        hea heaVar = (hea) this.d;
        if (heaVar == null) {
            heaVar = new hea(es7.e(), (as7) this.b);
            this.d = heaVar;
        }
        heaVar.b(i);
        return this;
    }

    @Override // ug9
    public final void e() {
        pl.f3(new pg9((e) this.a, (Context) this.b, (stb) this.c, (zo9) this.d, (byte) 2), 200L);
    }

    public final ArrayList f(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.a;
        C(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.b;
        C(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            vh0 vh0Var = (vh0) list.get(i);
            if (!hashMap.containsKey(vh0Var.b) && !hashMap2.containsKey(Integer.valueOf(vh0Var.c))) {
                arrayList.add(vh0Var);
            }
        }
        return arrayList;
    }

    @Override // ug9
    public final void g() {
        pl.f3(new s49((e) this.a, (zo9) this.d, (byte) 19), 200L);
    }

    public final p40 h() {
        t37 t37Var;
        if (!((wxb) this.c).p() && (t37Var = (t37) this.d) != null) {
            v2f.f(((wxb) this.c).b(t37Var.a) != -1);
        }
        return new p40(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r7 != r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r7 == r2) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(yy2 yy2Var) {
        p93 p93Var;
        int i;
        k83 k83Var;
        oa3 oa3Var = (oa3) this.d;
        if (yy2Var instanceof p93) {
            p93Var = (p93) yy2Var;
            int i2 = p93Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                p93Var.d = i2 - TLObject.FLAG_31;
                Object obj = p93Var.b;
                i = p93Var.d;
                if (i != 0) {
                    j4f.b(obj);
                    List list = (List) this.c;
                    tz2 tz2Var = tz2.a;
                    if (list == null || list.isEmpty()) {
                        p93Var.a = this;
                        p93Var.d = 1;
                        obj = oa3Var.h(false, p93Var);
                    } else {
                        jv5 c = oa3Var.c();
                        s93 s93Var = new s93(oa3Var, this, null);
                        p93Var.a = this;
                        p93Var.d = 2;
                        obj = c.c(s93Var, p93Var);
                    }
                    return tz2Var;
                }
                if (i == 1) {
                    this = p93Var.a;
                    j4f.b(obj);
                    k83Var = (k83) obj;
                } else {
                    if (i != 2) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = p93Var.a;
                    j4f.b(obj);
                    k83Var = (k83) obj;
                }
                ((oa3) this.d).h.J(k83Var);
                return gfc.a;
            }
        }
        p93Var = new p93(this, yy2Var);
        Object obj2 = p93Var.b;
        i = p93Var.d;
        if (i != 0) {
        }
        ((oa3) this.d).h.J(k83Var);
        return gfc.a;
    }

    @Override // ug9
    public final void j() {
        e eVar = (e) this.a;
        eVar.showDialog(new dq8(eVar, 3, true));
    }

    @Override // pv4
    public final void k(Throwable th) {
        ((q37) this.d).c.remove((u07) this.a);
        i5f.a((co5) this.c);
    }

    public final void l(long[] jArr, long j) {
        if (j - jArr[3] >= 2000) {
            HashSet hashSet = (HashSet) this.b;
            StringBuilder sb = new StringBuilder();
            byte b = 0;
            sb.append(jArr[0]);
            sb.append(":");
            sb.append(jArr[1]);
            if (hashSet.add(sb.toString())) {
                ge geVar = (ge) this.c;
                long j2 = jArr[0];
                int i = (int) jArr[1];
                long j3 = jArr[3];
                int i2 = geVar.b;
                TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-j2));
                zc4 zc4Var = new zc4(j2, (M0 == null || M0.min) ? 0L : M0.access_hash, i, "list_view", null, "chat_list", null, wc4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                zc4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = wc4.i(i2);
                if (i3 != null) {
                    wc4.e.postRunnable(new pc4(i3, zc4Var, b));
                }
            }
        }
    }

    public final as4 m(String str) {
        qt4 qt4Var = (qt4) ((HashMap) this.b).get(str);
        if (qt4Var != null) {
            return qt4Var.c;
        }
        return null;
    }

    public final as4 n(String str) {
        for (qt4 qt4Var : ((HashMap) this.b).values()) {
            if (qt4Var != null) {
                as4 as4Var = qt4Var.c;
                if (!str.equals(as4Var.e)) {
                    as4Var = as4Var.M.c.n(str);
                }
                if (as4Var != null) {
                    return as4Var;
                }
            }
        }
        return null;
    }

    public final llb o(f9 f9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            llb llbVar = (llb) arrayList.get(i);
            if (llbVar != null && llbVar.b == f9Var) {
                return llbVar;
            }
        }
        llb llbVar2 = new llb((Context) this.b, f9Var);
        arrayList.add(llbVar2);
        return llbVar2;
    }

    @Override // pv4
    public final void onSuccess(Object obj) {
        s07 s07Var = (s07) obj;
        co5 co5Var = (co5) this.c;
        w17 w17Var = (w17) this.b;
        q37 q37Var = (q37) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = q37Var.c;
        p17 p17Var = q37Var.b;
        u07 u07Var = (u07) this.a;
        copyOnWriteArraySet.remove(u07Var);
        boolean z = false;
        try {
            if (!w17Var.i()) {
                j37 j37Var = (j37) u07Var.e;
                j37Var.getClass();
                IBinder asBinder = j37Var.a.asBinder();
                s07Var.getClass();
                if (p17Var.Y(u07Var)) {
                    amd.f("MediaSessionStub", "Controller " + u07Var + " has sent connection request multiple times");
                }
                p17Var.a(asBinder, u07Var, s07Var.a, s07Var.b);
                uz0 S = p17Var.S(u07Var);
                if (S == null) {
                    amd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    w17Var.t();
                    ul8 ul8Var = w17Var.t;
                    ql8 ql8Var = w17Var.s;
                    w17Var.t();
                    fl8 fl8Var = s07Var.b;
                    ql8 a0 = q37Var.a0(q37Var.b0(ql8Var));
                    if (p17Var.Y(u07Var)) {
                        wxb wxbVar = a0.j;
                        d8c d8cVar = a0.F;
                        p17Var.F0();
                        qu2 qu2Var = (qu2) ((ct) p17Var.c).get(u07Var);
                        if (qu2Var != null) {
                            qu2Var.h = wxbVar;
                            qu2Var.i = d8cVar;
                        }
                    }
                    MediaSession.Token token = ((e17) w17Var.h.p.b).c.b;
                    w17Var.t();
                    ks5 ks5Var = s07Var.c;
                    if (ks5Var == null) {
                        w17Var.t();
                        ks5Var = w17Var.y;
                    }
                    ks5 ks5Var2 = s07Var.d;
                    if (ks5Var2 == null) {
                        w17Var.t();
                        ks5Var2 = w17Var.z;
                    }
                    w17Var.t();
                    ks5 ks5Var3 = ks5Var;
                    te9 te9Var = w17Var.r;
                    ks5 ks5Var4 = ks5Var2;
                    vea veaVar = s07Var.a;
                    fl8 q = ul8Var.q();
                    Bundle bundle = new Bundle(w17Var.j.a.d);
                    Bundle bundle2 = s07Var.e;
                    if (bundle2 == null) {
                        w17Var.t();
                        bundle2 = w17Var.A;
                    }
                    tu2 tu2Var = new tu2(q37Var, ks5Var3, ks5Var4, te9Var, veaVar, fl8Var, q, bundle, bundle2, a0, token);
                    if (!w17Var.i()) {
                        try {
                            ((bo5) co5Var).a(S.d(), tu2Var.a(u07Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (!z) {
                            i5f.a(co5Var);
                            return;
                        } else {
                            if (w17Var.x && w17.j(u07Var)) {
                                return;
                            }
                            w17Var.e.getClass();
                            return;
                        }
                    }
                }
            }
            i5f.a(co5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                i5f.a(co5Var);
            }
            throw th;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = new ArrayList();
        for (qt4 qt4Var : ((HashMap) this.b).values()) {
            if (qt4Var != null) {
                arrayList.add(qt4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (qt4 qt4Var : ((HashMap) this.b).values()) {
            if (qt4Var != null) {
                arrayList.add(qt4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List r() {
        ArrayList arrayList;
        if (((ArrayList) this.a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.a)) {
            arrayList = new ArrayList((ArrayList) this.a);
        }
        return arrayList;
    }

    @Override // okb
    public final /* synthetic */ ekb s(int i, int i2, byte[] bArr) {
        return ep9.c(this, bArr, i2);
    }

    public final boolean u(Context context) {
        if (((Boolean) this.c) == null) {
            this.c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.b).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final boolean v(Context context) {
        Boolean bool = (Boolean) this.b;
        if (bool == null) {
            bool = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
            this.b = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.b).booleanValue();
    }

    public final void w(qt4 qt4Var) {
        as4 as4Var = qt4Var.c;
        String str = as4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(as4Var.e, qt4Var);
        if (dt4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + as4Var);
        }
    }

    public final void x(qt4 qt4Var) {
        HashMap hashMap = (HashMap) this.b;
        as4 as4Var = qt4Var.c;
        if (as4Var.T) {
            ((gt4) this.d).f(as4Var);
        }
        if (hashMap.get(as4Var.e) == qt4Var && ((qt4) hashMap.put(as4Var.e, null)) != null && dt4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + as4Var);
        }
    }

    public final void y() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = ((LinkedHashMap) this.d).values().iterator();
        while (it.hasNext()) {
            l((long[]) it.next(), uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean z(f9 f9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(o(f9Var), new m67((Context) this.b, (qlb) menuItem));
    }

    @Override // okb
    public final void reset() {
    }

    public /* synthetic */ hea(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public hea(byte b) {
        switch (b) {
            case 3:
                Random random = new Random();
                this.c = new HashMap();
                this.d = random;
                this.a = new HashMap();
                this.b = new HashMap();
                break;
            case 6:
                this.a = new ArrayList();
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 12:
                this.a = new d38();
                this.b = new d38();
                this.c = new ec8();
                break;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                break;
        }
    }

    public hea(er4 er4Var) {
        this.a = er4Var;
        this.b = null;
        this.c = wxb.a;
        this.d = null;
    }

    public hea(es7 es7Var, as7 as7Var) {
        rn7 rn7Var = new rn7();
        rn7Var.a = new int[16];
        this.c = rn7Var;
        this.a = es7Var;
        this.b = as7Var;
    }
}
