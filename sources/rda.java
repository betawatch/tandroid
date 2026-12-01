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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rda implements vu4, kr7, ujb, dg9 {
    public static rda e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public rda(Typeface typeface, kj7 kj7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.d = typeface;
        this.a = kj7Var;
        this.c = new mj7(1024);
        int a = kj7Var.a(6);
        if (a != 0) {
            int i5 = a + kj7Var.a;
            i = kj7Var.b.getInt(kj7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = kj7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + kj7Var.a;
            i2 = kj7Var.b.getInt(kj7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            zy3 zy3Var = new zy3(this, i7);
            jj7 b = zy3Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.b, i7 << 1);
            jj7 b2 = zy3Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (!(i3 > 0)) {
                ue6.j("invalid metadata codepoint length");
                throw null;
            }
            mj7 mj7Var = (mj7) this.c;
            jj7 b3 = zy3Var.b();
            int a5 = b3.a(16);
            if (a5 != 0) {
                int i9 = a5 + b3.a;
                i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            mj7Var.a(zy3Var, 0, i4 - 1);
        }
    }

    public static void D(long j, HashMap hashMap) {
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

    public static synchronized rda t() {
        rda rdaVar;
        synchronized (rda.class) {
            rdaVar = e;
            if (rdaVar == null) {
                rdaVar = new rda((byte) 0);
                e = rdaVar;
            }
        }
        return rdaVar;
    }

    public final boolean A(f9 f9Var, k57 k57Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        rkb o = o(f9Var);
        uqa uqaVar = (uqa) this.d;
        Menu menu = (Menu) uqaVar.get(k57Var);
        if (menu == null) {
            menu = new i67((Context) this.b, k57Var);
            uqaVar.put(k57Var, menu);
        }
        return callback.onCreateActionMode(o, menu);
    }

    @Override // ujb
    public final void B(byte[] bArr, int i, int i2, tjb tjbVar, ru2 ru2Var) {
        s53 s53Var;
        int i3;
        int i4;
        int i5;
        int D;
        nb8 nb8Var = (nb8) this.c;
        int[] iArr = nb8Var.b;
        m28 m28Var = nb8Var.a;
        m28 m28Var2 = (m28) this.b;
        m28 m28Var3 = (m28) this.a;
        m28Var3.L(i + i2, bArr);
        m28Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (jhc.R(m28Var3, m28Var2, inflater)) {
            m28Var3.L(m28Var2.c, m28Var2.a);
        }
        int i6 = 0;
        nb8Var.d = 0;
        nb8Var.e = 0;
        nb8Var.f = 0;
        nb8Var.g = 0;
        nb8Var.h = 0;
        nb8Var.i = 0;
        m28Var.K(0);
        nb8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (m28Var3.a() >= 3) {
            int i7 = m28Var3.c;
            int A = m28Var3.A();
            int H = m28Var3.H();
            int i8 = m28Var3.b + H;
            if (i8 > i7) {
                m28Var3.N(i7);
                i3 = i6;
                s53Var = null;
            } else {
                char c = 128;
                if (A != 128) {
                    switch (A) {
                        case 20:
                            if (H % 5 == 2) {
                                m28Var3.O(2);
                                Arrays.fill(iArr, i6);
                                int i9 = H / 5;
                                int i10 = i6;
                                while (i10 < i9) {
                                    int A2 = m28Var3.A();
                                    char c2 = c;
                                    double A3 = m28Var3.A();
                                    double A4 = m28Var3.A() - 128;
                                    double A5 = m28Var3.A() - 128;
                                    iArr[A2] = (m28Var3.A() << 24) | (jhc.i((int) ((1.402d * A4) + A3), 0, nr7.d4) << 16) | (jhc.i((int) ((A3 - (0.34414d * A5)) - (A4 * 0.71414d)), 0, nr7.d4) << 8) | jhc.i((int) ((A5 * 1.772d) + A3), 0, nr7.d4);
                                    i10++;
                                    c = c2;
                                    nb8Var = nb8Var;
                                }
                                nb8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                m28Var3.O(3);
                                int i11 = H - 4;
                                if (((m28Var3.A() & 128) != 0 ? 1 : i6) != 0) {
                                    if (i11 >= 7 && (D = m28Var3.D()) >= 4) {
                                        nb8Var.h = m28Var3.H();
                                        nb8Var.i = m28Var3.H();
                                        m28Var.K(D - 4);
                                        i11 = H - 11;
                                    }
                                }
                                int i12 = m28Var.b;
                                int i13 = m28Var.c;
                                if (i12 < i13 && i11 > 0) {
                                    int min = Math.min(i11, i13 - i12);
                                    m28Var3.k(i12, min, m28Var.a);
                                    m28Var.N(i12 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                nb8Var.d = m28Var3.H();
                                nb8Var.e = m28Var3.H();
                                m28Var3.O(11);
                                nb8Var.f = m28Var3.H();
                                nb8Var.g = m28Var3.H();
                                break;
                            }
                            break;
                    }
                    s53Var = null;
                    i3 = 0;
                } else {
                    if (nb8Var.d == 0 || nb8Var.e == 0 || nb8Var.h == 0 || nb8Var.i == 0 || (i4 = m28Var.c) == 0 || m28Var.b != i4 || !nb8Var.c) {
                        s53Var = null;
                    } else {
                        m28Var.N(0);
                        int i14 = nb8Var.h * nb8Var.i;
                        int[] iArr2 = new int[i14];
                        int i15 = 0;
                        while (i15 < i14) {
                            int A6 = m28Var.A();
                            if (A6 != 0) {
                                i5 = i15 + 1;
                                iArr2[i15] = iArr[A6];
                            } else {
                                int A7 = m28Var.A();
                                if (A7 != 0) {
                                    i5 = ((A7 & 64) == 0 ? A7 & 63 : ((A7 & 63) << 8) | m28Var.A()) + i15;
                                    Arrays.fill(iArr2, i15, i5, (A7 & 128) == 0 ? iArr[0] : iArr[m28Var.A()]);
                                }
                            }
                            i15 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, nb8Var.h, nb8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = nb8Var.f;
                        float f3 = nb8Var.d;
                        float f4 = f2 / f3;
                        float f5 = nb8Var.g;
                        float f6 = nb8Var.e;
                        s53Var = new s53(null, null, null, createBitmap, f5 / f6, 0, 0, f4, 0, TLObject.FLAG_31, -3.4028235E38f, nb8Var.h / f3, nb8Var.i / f6, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                    }
                    i3 = 0;
                    nb8Var.d = 0;
                    nb8Var.e = 0;
                    nb8Var.f = 0;
                    nb8Var.g = 0;
                    nb8Var.h = 0;
                    nb8Var.i = 0;
                    m28Var.K(0);
                    nb8Var.c = false;
                }
                m28Var3.N(i8);
            }
            if (s53Var != null) {
                arrayList.add(s53Var);
            }
            i6 = i3;
        }
        ru2Var.accept(new v53(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final pq3 C(String str) {
        if (str == null) {
            s5d.j("input must not be null");
            return null;
        }
        uq3 uq3Var = new uq3((ArrayList) this.a, (us5) this.c, (ArrayList) this.b);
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
            uq3Var.i(str.substring(i, i2));
            i = i2 + 1;
            if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                i = i2 + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            uq3Var.i(str.substring(i));
        }
        uq3Var.f(uq3Var.n);
        ts5 f1 = uq3Var.j.f1(new ap4((Object) uq3Var.k, (Object) uq3Var.m, (byte) 5));
        Iterator it = uq3Var.o.iterator();
        while (it.hasNext()) {
            ((y1) it.next()).g(f1);
        }
        pq3 pq3Var = (pq3) uq3Var.l.b;
        Iterator it2 = ((ArrayList) this.d).iterator();
        if (it2.hasNext()) {
            throw sw6.l(it2);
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
    public final Object E(ey2 ey2Var) {
        rw9 rw9Var;
        int i;
        jn7 jn7Var;
        Throwable th;
        jn7 jn7Var2;
        rda rdaVar;
        try {
            if (ey2Var instanceof rw9) {
                rw9Var = (rw9) ey2Var;
                int i2 = rw9Var.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    rw9Var.e = i2 - TLObject.FLAG_31;
                    Object obj = rw9Var.c;
                    i = rw9Var.e;
                    jec jecVar = jec.a;
                    zy2 zy2Var = zy2.a;
                    if (i != 0) {
                        l3f.b(obj);
                        if (!(((yq2) this.b).v() instanceof hs5)) {
                            return jecVar;
                        }
                        jn7Var = (jn7) this.a;
                        rw9Var.a = this;
                        rw9Var.b = jn7Var;
                        rw9Var.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                qmb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            jn7Var2 = rw9Var.b;
                            rdaVar = rw9Var.a;
                            try {
                                l3f.b(obj);
                                ((yq2) rdaVar.b).B(jecVar);
                                jn7Var2.f(null);
                                return jecVar;
                            } catch (Throwable th2) {
                                th = th2;
                                jn7Var2.f(null);
                                throw th;
                            }
                        }
                        jn7 jn7Var3 = rw9Var.b;
                        rda rdaVar2 = rw9Var.a;
                        l3f.b(obj);
                        jn7Var = jn7Var3;
                        this = rdaVar2;
                    }
                    if (((yq2) this.b).v() instanceof hs5) {
                        jn7Var.f(null);
                        return jecVar;
                    }
                    rw9Var.a = this;
                    rw9Var.b = jn7Var;
                    rw9Var.e = 2;
                    if (this.i(rw9Var) != zy2Var) {
                        rdaVar = this;
                        jn7Var2 = jn7Var;
                        ((yq2) rdaVar.b).B(jecVar);
                        jn7Var2.f(null);
                        return jecVar;
                    }
                    return zy2Var;
                }
            }
            if (((yq2) this.b).v() instanceof hs5) {
            }
        } catch (Throwable th3) {
            jn7 jn7Var4 = jn7Var;
            th = th3;
            jn7Var2 = jn7Var4;
            jn7Var2.f(null);
            throw th;
        }
        rw9Var = new rw9(this, ey2Var);
        Object obj2 = rw9Var.c;
        i = rw9Var.e;
        jec jecVar2 = jec.a;
        zy2 zy2Var2 = zy2.a;
        if (i != 0) {
        }
    }

    public final hh0 F(List list) {
        hh0 hh0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList f2 = f(list);
        if (f2.size() < 2) {
            return (hh0) zve.a(f2, null);
        }
        Collections.sort(f2, new sa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((hh0) f2.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= f2.size()) {
                break;
            }
            hh0 hh0Var2 = (hh0) f2.get(i3);
            if (i2 == hh0Var2.c) {
                arrayList.add(new Pair(hh0Var2.b, Integer.valueOf(hh0Var2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (hh0) f2.get(0);
            }
        }
        hh0 hh0Var3 = (hh0) hashMap.get(arrayList);
        if (hh0Var3 != null) {
            return hh0Var3;
        }
        List subList = f2.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((hh0) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.d).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                hh0Var = (hh0) zve.b(subList);
                break;
            }
            hh0Var = (hh0) subList.get(i);
            i6 += hh0Var.d;
            if (nextInt < i6) {
                break;
            }
            i++;
        }
        hashMap.put(arrayList, hh0Var);
        return hh0Var;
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

    public final synchronized void I(xsa xsaVar, Socket socket) {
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
                xsa xsaVar2 = (xsa) obj;
                if (xsaVar2 != xsaVar) {
                    xsaVar2.a(new InterruptedException());
                    xsaVar2.interrupt();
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

    @Override // ujb
    public final int L() {
        return 2;
    }

    @Override // kr7
    public final void a() {
        bn7 bn7Var = (bn7) this.c;
        if (((jr7) this.b) == null) {
            return;
        }
        rda rdaVar = (rda) this.d;
        if (rdaVar != null) {
            rdaVar.a();
            this.d = null;
        }
        int i = bn7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            nr7 nr7Var = (nr7) this.a;
            jr7 jr7Var = (jr7) this.b;
            if (i2 < 0 || i2 >= bn7Var.b) {
                ue6.g(bn7Var.b - 1, mm9.l(i2, "Index ", " must be in 0.."));
                return;
            }
            nr7Var.n(jr7Var, bn7Var.a[i2]);
        }
        bn7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final rda b(int i) {
        if (((jr7) this.b) == null) {
            return this;
        }
        bn7 bn7Var = (bn7) this.c;
        int i2 = bn7Var.b + 1;
        int[] iArr = bn7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            bn7Var.a = iArr;
        }
        int i3 = bn7Var.b;
        iArr[i3] = i;
        bn7Var.b = i3 + 1;
        ((nr7) this.a).a((jr7) this.b, i);
        return this;
    }

    public final void c(gr4 gr4Var) {
        if (((ArrayList) this.a).contains(gr4Var)) {
            kk4.h(gr4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.a)) {
            ((ArrayList) this.a).add(gr4Var);
        }
        gr4Var.w = true;
    }

    public final rda d(int i) {
        if (((jr7) this.b) == null) {
            return this;
        }
        rda rdaVar = (rda) this.d;
        if (rdaVar == null) {
            rdaVar = new rda(nr7.e(), (jr7) this.b);
            this.d = rdaVar;
        }
        rdaVar.b(i);
        return this;
    }

    @Override // dg9
    public final void e() {
        gl.e3(new yf9((e) this.a, (Context) this.b, (ysb) this.c, (iq9) this.d, (byte) 2), 200L);
    }

    public final ArrayList f(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.a;
        D(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.b;
        D(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            hh0 hh0Var = (hh0) list.get(i);
            if (!hashMap.containsKey(hh0Var.b) && !hashMap2.containsKey(Integer.valueOf(hh0Var.c))) {
                arrayList.add(hh0Var);
            }
        }
        return arrayList;
    }

    public final b40 g() {
        z27 z27Var;
        if (!((cxb) this.c).p() && (z27Var = (z27) this.d) != null) {
            x1f.f(((cxb) this.c).b(z27Var.a) != -1);
        }
        return new b40(this);
    }

    @Override // dg9
    public final void h() {
        gl.e3(new f49((e) this.a, (iq9) this.d, (byte) 18), 200L);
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
    public final Object i(ey2 ey2Var) {
        v83 v83Var;
        int i;
        q73 q73Var;
        u93 u93Var = (u93) this.d;
        if (ey2Var instanceof v83) {
            v83Var = (v83) ey2Var;
            int i2 = v83Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                v83Var.d = i2 - TLObject.FLAG_31;
                Object obj = v83Var.b;
                i = v83Var.d;
                if (i != 0) {
                    l3f.b(obj);
                    List list = (List) this.c;
                    zy2 zy2Var = zy2.a;
                    if (list == null || list.isEmpty()) {
                        v83Var.a = this;
                        v83Var.d = 1;
                        obj = u93Var.h(false, v83Var);
                    } else {
                        ou5 c = u93Var.c();
                        y83 y83Var = new y83(u93Var, this, null);
                        v83Var.a = this;
                        v83Var.d = 2;
                        obj = c.c(y83Var, v83Var);
                    }
                    return zy2Var;
                }
                if (i == 1) {
                    this = v83Var.a;
                    l3f.b(obj);
                    q73Var = (q73) obj;
                } else {
                    if (i != 2) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = v83Var.a;
                    l3f.b(obj);
                    q73Var = (q73) obj;
                }
                ((u93) this.d).h.F(q73Var);
                return jec.a;
            }
        }
        v83Var = new v83(this, ey2Var);
        Object obj2 = v83Var.b;
        i = v83Var.d;
        if (i != 0) {
        }
        ((u93) this.d).h.F(q73Var);
        return jec.a;
    }

    public final void j(long[] jArr, long j) {
        if (j - jArr[3] >= 2000) {
            HashSet hashSet = (HashSet) this.b;
            StringBuilder sb = new StringBuilder();
            byte b = 0;
            sb.append(jArr[0]);
            sb.append(":");
            sb.append(jArr[1]);
            if (hashSet.add(sb.toString())) {
                xd xdVar = (xd) this.c;
                long j2 = jArr[0];
                int i = (int) jArr[1];
                long j3 = jArr[3];
                int i2 = xdVar.b;
                TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j2));
                fc4 fc4Var = new fc4(j2, (M0 == null || M0.min) ? 0L : M0.access_hash, i, "list_view", null, "chat_list", null, cc4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                fc4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = cc4.i(i2);
                if (i3 != null) {
                    cc4.e.postRunnable(new vb4(i3, fc4Var, b));
                }
            }
        }
    }

    @Override // vu4
    public final void k(Throwable th) {
        ((w27) this.d).c.remove((b07) this.a);
        k4f.a((hn5) this.c);
    }

    public final gr4 l(String str) {
        ws4 ws4Var = (ws4) ((HashMap) this.b).get(str);
        if (ws4Var != null) {
            return ws4Var.c;
        }
        return null;
    }

    @Override // dg9
    public final void m() {
        e eVar = (e) this.a;
        eVar.showDialog(new np8(eVar, 3, true));
    }

    public final gr4 n(String str) {
        for (ws4 ws4Var : ((HashMap) this.b).values()) {
            if (ws4Var != null) {
                gr4 gr4Var = ws4Var.c;
                if (!str.equals(gr4Var.e)) {
                    gr4Var = gr4Var.M.c.n(str);
                }
                if (gr4Var != null) {
                    return gr4Var;
                }
            }
        }
        return null;
    }

    public final rkb o(f9 f9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rkb rkbVar = (rkb) arrayList.get(i);
            if (rkbVar != null && rkbVar.b == f9Var) {
                return rkbVar;
            }
        }
        rkb rkbVar2 = new rkb((Context) this.b, f9Var);
        arrayList.add(rkbVar2);
        return rkbVar2;
    }

    @Override // vu4
    public final void onSuccess(Object obj) {
        zz6 zz6Var = (zz6) obj;
        hn5 hn5Var = (hn5) this.c;
        c17 c17Var = (c17) this.b;
        w27 w27Var = (w27) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = w27Var.c;
        v07 v07Var = w27Var.b;
        b07 b07Var = (b07) this.a;
        copyOnWriteArraySet.remove(b07Var);
        boolean z = false;
        try {
            if (!c17Var.i()) {
                p27 p27Var = (p27) b07Var.e;
                p27Var.getClass();
                IBinder asBinder = p27Var.a.asBinder();
                zz6Var.getClass();
                if (v07Var.Y(b07Var)) {
                    ald.f("MediaSessionStub", "Controller " + b07Var + " has sent connection request multiple times");
                }
                v07Var.f(asBinder, b07Var, zz6Var.a, zz6Var.b);
                hz0 S = v07Var.S(b07Var);
                if (S == null) {
                    ald.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    c17Var.t();
                    cl8 cl8Var = c17Var.t;
                    yk8 yk8Var = c17Var.s;
                    c17Var.t();
                    nk8 nk8Var = zz6Var.b;
                    yk8 a0 = w27Var.a0(w27Var.b0(yk8Var));
                    if (v07Var.Y(b07Var)) {
                        cxb cxbVar = a0.j;
                        i7c i7cVar = a0.F;
                        v07Var.F0();
                        xt2 xt2Var = (xt2) ((os) v07Var.c).get(b07Var);
                        if (xt2Var != null) {
                            xt2Var.h = cxbVar;
                            xt2Var.i = i7cVar;
                        }
                    }
                    MediaSession.Token token = ((k07) c17Var.h.p.b).c.b;
                    c17Var.t();
                    pr5 pr5Var = zz6Var.c;
                    if (pr5Var == null) {
                        c17Var.t();
                        pr5Var = c17Var.y;
                    }
                    pr5 pr5Var2 = zz6Var.d;
                    if (pr5Var2 == null) {
                        c17Var.t();
                        pr5Var2 = c17Var.z;
                    }
                    c17Var.t();
                    pr5 pr5Var3 = pr5Var;
                    ce9 ce9Var = c17Var.r;
                    pr5 pr5Var4 = pr5Var2;
                    fea feaVar = zz6Var.a;
                    nk8 q = cl8Var.q();
                    Bundle bundle = new Bundle(c17Var.j.a.d);
                    Bundle bundle2 = zz6Var.e;
                    if (bundle2 == null) {
                        c17Var.t();
                        bundle2 = c17Var.A;
                    }
                    au2 au2Var = new au2(w27Var, pr5Var3, pr5Var4, ce9Var, feaVar, nk8Var, q, bundle, bundle2, a0, token);
                    if (!c17Var.i()) {
                        try {
                            ((gn5) hn5Var).a(S.d(), au2Var.a(b07Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (!z) {
                            k4f.a(hn5Var);
                            return;
                        } else {
                            if (c17Var.x && c17.j(b07Var)) {
                                return;
                            }
                            c17Var.e.getClass();
                            return;
                        }
                    }
                }
            }
            k4f.a(hn5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                k4f.a(hn5Var);
            }
            throw th;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = new ArrayList();
        for (ws4 ws4Var : ((HashMap) this.b).values()) {
            if (ws4Var != null) {
                arrayList.add(ws4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (ws4 ws4Var : ((HashMap) this.b).values()) {
            if (ws4Var != null) {
                arrayList.add(ws4Var.c);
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

    @Override // ujb
    public final /* synthetic */ kjb s(int i, int i2, byte[] bArr) {
        return mm9.c(this, bArr, i2);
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

    public final void w(ws4 ws4Var) {
        gr4 gr4Var = ws4Var.c;
        String str = gr4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(gr4Var.e, ws4Var);
        if (js4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + gr4Var);
        }
    }

    public final void x(ws4 ws4Var) {
        HashMap hashMap = (HashMap) this.b;
        gr4 gr4Var = ws4Var.c;
        if (gr4Var.T) {
            ((ms4) this.d).f(gr4Var);
        }
        if (hashMap.get(gr4Var.e) == ws4Var && ((ws4) hashMap.put(gr4Var.e, null)) != null && js4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + gr4Var);
        }
    }

    public final void y() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = ((LinkedHashMap) this.d).values().iterator();
        while (it.hasNext()) {
            j((long[]) it.next(), uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean z(f9 f9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(o(f9Var), new s57((Context) this.b, (wkb) menuItem));
    }

    @Override // ujb
    public final void reset() {
    }

    public /* synthetic */ rda(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public rda(byte b) {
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
                this.a = new m28();
                this.b = new m28();
                this.c = new nb8();
                break;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                break;
        }
    }

    public rda(kq4 kq4Var) {
        this.a = kq4Var;
        this.b = null;
        this.c = cxb.a;
        this.d = null;
    }

    public rda(nr7 nr7Var, jr7 jr7Var) {
        bn7 bn7Var = new bn7();
        bn7Var.a = new int[16];
        this.c = bn7Var;
        this.a = nr7Var;
        this.b = jr7Var;
    }
}
