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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nba implements yt4, lp7, shb, de9 {
    public static nba e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public nba(Typeface typeface, ci7 ci7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.d = typeface;
        this.a = ci7Var;
        this.c = new ei7(1024);
        int a = ci7Var.a(6);
        if (a != 0) {
            int i5 = a + ci7Var.a;
            i = ci7Var.b.getInt(ci7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = ci7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + ci7Var.a;
            i2 = ci7Var.b.getInt(ci7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            vy3 vy3Var = new vy3(this, i7);
            bi7 b = vy3Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.b, i7 << 1);
            bi7 b2 = vy3Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (!(i3 > 0)) {
                no5.i("invalid metadata codepoint length");
                throw null;
            }
            ei7 ei7Var = (ei7) this.c;
            bi7 b3 = vy3Var.b();
            int a5 = b3.a(16);
            if (a5 != 0) {
                int i9 = a5 + b3.a;
                i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            ei7Var.a(vy3Var, 0, i4 - 1);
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

    public static synchronized nba t() {
        nba nbaVar;
        synchronized (nba.class) {
            nbaVar = e;
            if (nbaVar == null) {
                nbaVar = new nba((byte) 0);
                e = nbaVar;
            }
        }
        return nbaVar;
    }

    public final boolean A(f9 f9Var, d47 d47Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        pib p = p(f9Var);
        poa poaVar = (poa) this.d;
        Menu menu = (Menu) poaVar.get(d47Var);
        if (menu == null) {
            menu = new b57((Context) this.b, d47Var);
            poaVar.put(d47Var, menu);
        }
        return callback.onCreateActionMode(p, menu);
    }

    public final pq3 B(String str) {
        if (str == null) {
            w3d.j("input must not be null");
            return null;
        }
        tq3 tq3Var = new tq3((ArrayList) this.a, (pr5) this.c, (ArrayList) this.b);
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
            tq3Var.i(str.substring(i, i2));
            i = i2 + 1;
            if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                i = i2 + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            tq3Var.i(str.substring(i));
        }
        tq3Var.f(tq3Var.n);
        or5 g1 = tq3Var.j.g1(new do4((Object) tq3Var.k, (Object) tq3Var.m, (byte) 5));
        Iterator it = tq3Var.o.iterator();
        while (it.hasNext()) {
            ((y1) it.next()).g(g1);
        }
        pq3 pq3Var = (pq3) tq3Var.l.b;
        Iterator it2 = ((ArrayList) this.d).iterator();
        if (it2.hasNext()) {
            throw ow6.l(it2);
        }
        return pq3Var;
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
    public final Object D(gy2 gy2Var) {
        ru9 ru9Var;
        int i;
        cm7 cm7Var;
        Throwable th;
        cm7 cm7Var2;
        nba nbaVar;
        try {
            if (gy2Var instanceof ru9) {
                ru9Var = (ru9) gy2Var;
                int i2 = ru9Var.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ru9Var.e = i2 - TLObject.FLAG_31;
                    Object obj = ru9Var.c;
                    i = ru9Var.e;
                    icc iccVar = icc.a;
                    bz2 bz2Var = bz2.a;
                    if (i != 0) {
                        w0f.b(obj);
                        if (!(((br2) this.b).v() instanceof cr5)) {
                            return iccVar;
                        }
                        cm7Var = (cm7) this.a;
                        ru9Var.a = this;
                        ru9Var.b = cm7Var;
                        ru9Var.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                okb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            cm7Var2 = ru9Var.b;
                            nbaVar = ru9Var.a;
                            try {
                                w0f.b(obj);
                                ((br2) nbaVar.b).B(iccVar);
                                cm7Var2.f(null);
                                return iccVar;
                            } catch (Throwable th2) {
                                th = th2;
                                cm7Var2.f(null);
                                throw th;
                            }
                        }
                        cm7 cm7Var3 = ru9Var.b;
                        nba nbaVar2 = ru9Var.a;
                        w0f.b(obj);
                        cm7Var = cm7Var3;
                        this = nbaVar2;
                    }
                    if (((br2) this.b).v() instanceof cr5) {
                        cm7Var.f(null);
                        return iccVar;
                    }
                    ru9Var.a = this;
                    ru9Var.b = cm7Var;
                    ru9Var.e = 2;
                    if (this.k(ru9Var) != bz2Var) {
                        nbaVar = this;
                        cm7Var2 = cm7Var;
                        ((br2) nbaVar.b).B(iccVar);
                        cm7Var2.f(null);
                        return iccVar;
                    }
                    return bz2Var;
                }
            }
            if (((br2) this.b).v() instanceof cr5) {
            }
        } catch (Throwable th3) {
            cm7 cm7Var4 = cm7Var;
            th = th3;
            cm7Var2 = cm7Var4;
            cm7Var2.f(null);
            throw th;
        }
        ru9Var = new ru9(this, gy2Var);
        Object obj2 = ru9Var.c;
        i = ru9Var.e;
        icc iccVar2 = icc.a;
        bz2 bz2Var2 = bz2.a;
        if (i != 0) {
        }
    }

    public final xh0 E(List list) {
        xh0 xh0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList g = g(list);
        if (g.size() < 2) {
            return (xh0) nte.a(g, null);
        }
        Collections.sort(g, new ta((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((xh0) g.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= g.size()) {
                break;
            }
            xh0 xh0Var2 = (xh0) g.get(i3);
            if (i2 == xh0Var2.c) {
                arrayList.add(new Pair(xh0Var2.b, Integer.valueOf(xh0Var2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (xh0) g.get(0);
            }
        }
        xh0 xh0Var3 = (xh0) hashMap.get(arrayList);
        if (xh0Var3 != null) {
            return xh0Var3;
        }
        List subList = g.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((xh0) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.d).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                xh0Var = (xh0) nte.b(subList);
                break;
            }
            xh0Var = (xh0) subList.get(i);
            i6 += xh0Var.d;
            if (nextInt < i6) {
                break;
            }
            i++;
        }
        hashMap.put(arrayList, xh0Var);
        return xh0Var;
    }

    public final synchronized void F(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.a;
        if (countDownLatch == null || ((ArrayList) this.b) == null) {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
        if (((Exception) this.d) == null) {
            this.d = exc;
        }
        countDownLatch.countDown();
    }

    public final Bundle G(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.c;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    public final synchronized void H(uqa uqaVar, Socket socket) {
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
                uqa uqaVar2 = (uqa) obj;
                if (uqaVar2 != uqaVar) {
                    uqaVar2.a(new InterruptedException());
                    uqaVar2.interrupt();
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

    @Override // shb
    public final void J(byte[] bArr, int i, int i2, rhb rhbVar, tu2 tu2Var) {
        t53 t53Var;
        int i3;
        int i4;
        int i5;
        int D;
        n98 n98Var = (n98) this.c;
        int[] iArr = n98Var.b;
        n08 n08Var = n98Var.a;
        n08 n08Var2 = (n08) this.b;
        n08 n08Var3 = (n08) this.a;
        n08Var3.L(i + i2, bArr);
        n08Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (ifc.R(n08Var3, n08Var2, inflater)) {
            n08Var3.L(n08Var2.c, n08Var2.a);
        }
        int i6 = 0;
        n98Var.d = 0;
        n98Var.e = 0;
        n98Var.f = 0;
        n98Var.g = 0;
        n98Var.h = 0;
        n98Var.i = 0;
        n08Var.K(0);
        n98Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (n08Var3.a() >= 3) {
            int i7 = n08Var3.c;
            int A = n08Var3.A();
            int H = n08Var3.H();
            int i8 = n08Var3.b + H;
            if (i8 > i7) {
                n08Var3.N(i7);
                i3 = i6;
                t53Var = null;
            } else {
                char c = 128;
                if (A != 128) {
                    switch (A) {
                        case 20:
                            if (H % 5 == 2) {
                                n08Var3.O(2);
                                Arrays.fill(iArr, i6);
                                int i9 = H / 5;
                                int i10 = i6;
                                while (i10 < i9) {
                                    int A2 = n08Var3.A();
                                    char c2 = c;
                                    double A3 = n08Var3.A();
                                    double A4 = n08Var3.A() - 128;
                                    double A5 = n08Var3.A() - 128;
                                    iArr[A2] = (n08Var3.A() << 24) | (ifc.i((int) ((1.402d * A4) + A3), 0, op7.d4) << 16) | (ifc.i((int) ((A3 - (0.34414d * A5)) - (A4 * 0.71414d)), 0, op7.d4) << 8) | ifc.i((int) ((A5 * 1.772d) + A3), 0, op7.d4);
                                    i10++;
                                    c = c2;
                                    n98Var = n98Var;
                                }
                                n98Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                n08Var3.O(3);
                                int i11 = H - 4;
                                if (((n08Var3.A() & 128) != 0 ? 1 : i6) != 0) {
                                    if (i11 >= 7 && (D = n08Var3.D()) >= 4) {
                                        n98Var.h = n08Var3.H();
                                        n98Var.i = n08Var3.H();
                                        n08Var.K(D - 4);
                                        i11 = H - 11;
                                    }
                                }
                                int i12 = n08Var.b;
                                int i13 = n08Var.c;
                                if (i12 < i13 && i11 > 0) {
                                    int min = Math.min(i11, i13 - i12);
                                    n08Var3.k(i12, min, n08Var.a);
                                    n08Var.N(i12 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                n98Var.d = n08Var3.H();
                                n98Var.e = n08Var3.H();
                                n08Var3.O(11);
                                n98Var.f = n08Var3.H();
                                n98Var.g = n08Var3.H();
                                break;
                            }
                            break;
                    }
                    t53Var = null;
                    i3 = 0;
                } else {
                    if (n98Var.d == 0 || n98Var.e == 0 || n98Var.h == 0 || n98Var.i == 0 || (i4 = n08Var.c) == 0 || n08Var.b != i4 || !n98Var.c) {
                        t53Var = null;
                    } else {
                        n08Var.N(0);
                        int i14 = n98Var.h * n98Var.i;
                        int[] iArr2 = new int[i14];
                        int i15 = 0;
                        while (i15 < i14) {
                            int A6 = n08Var.A();
                            if (A6 != 0) {
                                i5 = i15 + 1;
                                iArr2[i15] = iArr[A6];
                            } else {
                                int A7 = n08Var.A();
                                if (A7 != 0) {
                                    i5 = ((A7 & 64) == 0 ? A7 & 63 : ((A7 & 63) << 8) | n08Var.A()) + i15;
                                    Arrays.fill(iArr2, i15, i5, (A7 & 128) == 0 ? iArr[0] : iArr[n08Var.A()]);
                                }
                            }
                            i15 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, n98Var.h, n98Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = n98Var.f;
                        float f3 = n98Var.d;
                        float f4 = f2 / f3;
                        float f5 = n98Var.g;
                        float f6 = n98Var.e;
                        t53Var = new t53(null, null, null, createBitmap, f5 / f6, 0, 0, f4, 0, TLObject.FLAG_31, -3.4028235E38f, n98Var.h / f3, n98Var.i / f6, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                    }
                    i3 = 0;
                    n98Var.d = 0;
                    n98Var.e = 0;
                    n98Var.f = 0;
                    n98Var.g = 0;
                    n98Var.h = 0;
                    n98Var.i = 0;
                    n08Var.K(0);
                    n98Var.c = false;
                }
                n08Var3.N(i8);
            }
            if (t53Var != null) {
                arrayList.add(t53Var);
            }
            i6 = i3;
        }
        tu2Var.accept(new w53(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // shb
    public final int V() {
        return 2;
    }

    @Override // lp7
    public final void a() {
        ul7 ul7Var = (ul7) this.c;
        if (((kp7) this.b) == null) {
            return;
        }
        nba nbaVar = (nba) this.d;
        if (nbaVar != null) {
            nbaVar.a();
            this.d = null;
        }
        int i = ul7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            op7 op7Var = (op7) this.a;
            kp7 kp7Var = (kp7) this.b;
            if (i2 < 0 || i2 >= ul7Var.b) {
                no5.g(ul7Var.b - 1, mk9.m(i2, "Index ", " must be in 0.."));
                return;
            }
            op7Var.n(kp7Var, ul7Var.a[i2]);
        }
        ul7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final nba b(int i) {
        if (((kp7) this.b) == null) {
            return this;
        }
        ul7 ul7Var = (ul7) this.c;
        int i2 = ul7Var.b + 1;
        int[] iArr = ul7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            ul7Var.a = iArr;
        }
        int i3 = ul7Var.b;
        iArr[i3] = i;
        ul7Var.b = i3 + 1;
        ((op7) this.a).a((kp7) this.b, i);
        return this;
    }

    public final void c(jq4 jq4Var) {
        if (((ArrayList) this.a).contains(jq4Var)) {
            qj4.i(jq4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.a)) {
            ((ArrayList) this.a).add(jq4Var);
        }
        jq4Var.w = true;
    }

    @Override // de9
    public final void d() {
        hm.d3(new yd9((e) this.a, (Context) this.b, (wqb) this.c, (op9) this.d, (byte) 2), 200L);
    }

    public final nba e(int i) {
        if (((kp7) this.b) == null) {
            return this;
        }
        nba nbaVar = (nba) this.d;
        if (nbaVar == null) {
            nbaVar = new nba(op7.e(), (kp7) this.b);
            this.d = nbaVar;
        }
        nbaVar.b(i);
        return this;
    }

    @Override // de9
    public final void f() {
        hm.d3(new d29((e) this.a, (op9) this.d, (byte) 15), 200L);
    }

    public final ArrayList g(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.a;
        C(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.b;
        C(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            xh0 xh0Var = (xh0) list.get(i);
            if (!hashMap.containsKey(xh0Var.b) && !hashMap2.containsKey(Integer.valueOf(xh0Var.c))) {
                arrayList.add(xh0Var);
            }
        }
        return arrayList;
    }

    public final r40 h() {
        s17 s17Var;
        if (!((cvb) this.c).p() && (s17Var = (s17) this.d) != null) {
            kze.f(((cvb) this.c).b(s17Var.a) != -1);
        }
        return new r40(this);
    }

    @Override // de9
    public final void i() {
        e eVar = (e) this.a;
        eVar.showDialog(new jn8(eVar, 3, true));
    }

    @Override // yt4
    public final void j(Throwable th) {
        ((p17) this.d).c.remove((uy6) this.a);
        z1f.a((am5) this.c);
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
    public final Object k(gy2 gy2Var) {
        x83 x83Var;
        int i;
        s73 s73Var;
        w93 w93Var = (w93) this.d;
        if (gy2Var instanceof x83) {
            x83Var = (x83) gy2Var;
            int i2 = x83Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                x83Var.d = i2 - TLObject.FLAG_31;
                Object obj = x83Var.b;
                i = x83Var.d;
                if (i != 0) {
                    w0f.b(obj);
                    List list = (List) this.c;
                    bz2 bz2Var = bz2.a;
                    if (list == null || list.isEmpty()) {
                        x83Var.a = this;
                        x83Var.d = 1;
                        obj = w93Var.h(false, x83Var);
                    } else {
                        it5 c = w93Var.c();
                        a93 a93Var = new a93(w93Var, this, null);
                        x83Var.a = this;
                        x83Var.d = 2;
                        obj = c.c(a93Var, x83Var);
                    }
                    return bz2Var;
                }
                if (i == 1) {
                    this = x83Var.a;
                    w0f.b(obj);
                    s73Var = (s73) obj;
                } else {
                    if (i != 2) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = x83Var.a;
                    w0f.b(obj);
                    s73Var = (s73) obj;
                }
                ((w93) this.d).h.G(s73Var);
                return icc.a;
            }
        }
        x83Var = new x83(this, gy2Var);
        Object obj2 = x83Var.b;
        i = x83Var.d;
        if (i != 0) {
        }
        ((w93) this.d).h.G(s73Var);
        return icc.a;
    }

    @Override // shb
    public final /* synthetic */ ihb l(int i, int i2, byte[] bArr) {
        return mk9.c(this, bArr, i2);
    }

    public final void m(long[] jArr, long j) {
        if (j - jArr[3] >= 2000) {
            HashSet hashSet = (HashSet) this.b;
            StringBuilder sb = new StringBuilder();
            byte b = 0;
            sb.append(jArr[0]);
            sb.append(":");
            sb.append(jArr[1]);
            if (hashSet.add(sb.toString())) {
                ye yeVar = (ye) this.c;
                long j2 = jArr[0];
                int i = (int) jArr[1];
                long j3 = jArr[3];
                int i2 = yeVar.b;
                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-j2));
                kb4 kb4Var = new kb4(j2, (N0 == null || N0.min) ? 0L : N0.access_hash, i, "list_view", null, "chat_list", null, hb4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                kb4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = hb4.i(i2);
                if (i3 != null) {
                    hb4.e.postRunnable(new ab4(i3, kb4Var, b));
                }
            }
        }
    }

    public final jq4 n(String str) {
        zr4 zr4Var = (zr4) ((HashMap) this.b).get(str);
        if (zr4Var != null) {
            return zr4Var.c;
        }
        return null;
    }

    public final jq4 o(String str) {
        for (zr4 zr4Var : ((HashMap) this.b).values()) {
            if (zr4Var != null) {
                jq4 jq4Var = zr4Var.c;
                if (!str.equals(jq4Var.e)) {
                    jq4Var = jq4Var.M.c.o(str);
                }
                if (jq4Var != null) {
                    return jq4Var;
                }
            }
        }
        return null;
    }

    @Override // yt4
    public final void onSuccess(Object obj) {
        sy6 sy6Var = (sy6) obj;
        am5 am5Var = (am5) this.c;
        vz6 vz6Var = (vz6) this.b;
        p17 p17Var = (p17) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = p17Var.c;
        oz6 oz6Var = p17Var.b;
        uy6 uy6Var = (uy6) this.a;
        copyOnWriteArraySet.remove(uy6Var);
        boolean z = false;
        try {
            if (!vz6Var.i()) {
                i17 i17Var = (i17) uy6Var.e;
                i17Var.getClass();
                IBinder asBinder = i17Var.a.asBinder();
                sy6Var.getClass();
                if (oz6Var.W(uy6Var)) {
                    rid.f("MediaSessionStub", "Controller " + uy6Var + " has sent connection request multiple times");
                }
                oz6Var.i(asBinder, uy6Var, sy6Var.a, sy6Var.b);
                vz0 Q = oz6Var.Q(uy6Var);
                if (Q == null) {
                    rid.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    vz6Var.t();
                    zi8 zi8Var = vz6Var.t;
                    vi8 vi8Var = vz6Var.s;
                    vz6Var.t();
                    ki8 ki8Var = sy6Var.b;
                    vi8 a0 = p17Var.a0(p17Var.b0(vi8Var));
                    if (oz6Var.W(uy6Var)) {
                        cvb cvbVar = a0.j;
                        g5c g5cVar = a0.F;
                        oz6Var.B0();
                        au2 au2Var = (au2) ((qt) oz6Var.c).get(uy6Var);
                        if (au2Var != null) {
                            au2Var.h = cvbVar;
                            au2Var.i = g5cVar;
                        }
                    }
                    MediaSession.Token token = ((dz6) vz6Var.h.p.b).c.b;
                    vz6Var.t();
                    kq5 kq5Var = sy6Var.c;
                    if (kq5Var == null) {
                        vz6Var.t();
                        kq5Var = vz6Var.y;
                    }
                    kq5 kq5Var2 = sy6Var.d;
                    if (kq5Var2 == null) {
                        vz6Var.t();
                        kq5Var2 = vz6Var.z;
                    }
                    vz6Var.t();
                    kq5 kq5Var3 = kq5Var;
                    bc9 bc9Var = vz6Var.r;
                    kq5 kq5Var4 = kq5Var2;
                    bca bcaVar = sy6Var.a;
                    ki8 q = zi8Var.q();
                    Bundle bundle = new Bundle(vz6Var.j.a.d);
                    Bundle bundle2 = sy6Var.e;
                    if (bundle2 == null) {
                        vz6Var.t();
                        bundle2 = vz6Var.A;
                    }
                    du2 du2Var = new du2(p17Var, kq5Var3, kq5Var4, bc9Var, bcaVar, ki8Var, q, bundle, bundle2, a0, token);
                    if (!vz6Var.i()) {
                        try {
                            ((zl5) am5Var).a(Q.d(), du2Var.a(uy6Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (!z) {
                            z1f.a(am5Var);
                            return;
                        } else {
                            if (vz6Var.x && vz6.j(uy6Var)) {
                                return;
                            }
                            vz6Var.e.getClass();
                            return;
                        }
                    }
                }
            }
            z1f.a(am5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                z1f.a(am5Var);
            }
            throw th;
        }
    }

    public final pib p(f9 f9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            pib pibVar = (pib) arrayList.get(i);
            if (pibVar != null && pibVar.b == f9Var) {
                return pibVar;
            }
        }
        pib pibVar2 = new pib((Context) this.b, f9Var);
        arrayList.add(pibVar2);
        return pibVar2;
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (zr4 zr4Var : ((HashMap) this.b).values()) {
            if (zr4Var != null) {
                arrayList.add(zr4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList r() {
        ArrayList arrayList = new ArrayList();
        for (zr4 zr4Var : ((HashMap) this.b).values()) {
            if (zr4Var != null) {
                arrayList.add(zr4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List s() {
        ArrayList arrayList;
        if (((ArrayList) this.a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.a)) {
            arrayList = new ArrayList((ArrayList) this.a);
        }
        return arrayList;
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

    public final void w(zr4 zr4Var) {
        jq4 jq4Var = zr4Var.c;
        String str = jq4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(jq4Var.e, zr4Var);
        if (mr4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + jq4Var);
        }
    }

    public final void x(zr4 zr4Var) {
        HashMap hashMap = (HashMap) this.b;
        jq4 jq4Var = zr4Var.c;
        if (jq4Var.T) {
            ((pr4) this.d).f(jq4Var);
        }
        if (hashMap.get(jq4Var.e) == zr4Var && ((zr4) hashMap.put(jq4Var.e, null)) != null && mr4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + jq4Var);
        }
    }

    public final void y() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = ((LinkedHashMap) this.d).values().iterator();
        while (it.hasNext()) {
            m((long[]) it.next(), uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean z(f9 f9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(p(f9Var), new l47((Context) this.b, (uib) menuItem));
    }

    @Override // shb
    public final void reset() {
    }

    public /* synthetic */ nba(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public nba(byte b) {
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
                this.a = new n08();
                this.b = new n08();
                this.c = new n98();
                break;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                break;
        }
    }

    public nba(np4 np4Var) {
        this.a = np4Var;
        this.b = null;
        this.c = cvb.a;
        this.d = null;
    }

    public nba(op7 op7Var, kp7 kp7Var) {
        ul7 ul7Var = new ul7();
        ul7Var.a = new int[16];
        this.c = ul7Var;
        this.a = op7Var;
        this.b = kp7Var;
    }
}
