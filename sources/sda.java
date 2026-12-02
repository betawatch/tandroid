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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class sda implements uu4, lr7, vjb, eg9 {
    public static sda e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public sda(Typeface typeface, kj7 kj7Var) {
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
            yy3 yy3Var = new yy3(this, i7);
            jj7 b = yy3Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.b, i7 << 1);
            jj7 b2 = yy3Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (!(i3 > 0)) {
                te6.i("invalid metadata codepoint length");
                throw null;
            }
            mj7 mj7Var = (mj7) this.c;
            jj7 b3 = yy3Var.b();
            int a5 = b3.a(16);
            if (a5 != 0) {
                int i9 = a5 + b3.a;
                i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            mj7Var.a(yy3Var, 0, i4 - 1);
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

    public static synchronized sda t() {
        sda sdaVar;
        synchronized (sda.class) {
            sdaVar = e;
            if (sdaVar == null) {
                sdaVar = new sda((byte) 0);
                e = sdaVar;
            }
        }
        return sdaVar;
    }

    public final boolean A(f9 f9Var, j57 j57Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        skb o = o(f9Var);
        vqa vqaVar = (vqa) this.d;
        Menu menu = (Menu) vqaVar.get(j57Var);
        if (menu == null) {
            menu = new h67((Context) this.b, j57Var);
            vqaVar.put(j57Var, menu);
        }
        return callback.onCreateActionMode(o, menu);
    }

    @Override // vjb
    public final void B(byte[] bArr, int i, int i2, ujb ujbVar, ru2 ru2Var) {
        s53 s53Var;
        int i3;
        int i4;
        int i5;
        int D;
        ob8 ob8Var = (ob8) this.c;
        int[] iArr = ob8Var.b;
        n28 n28Var = ob8Var.a;
        n28 n28Var2 = (n28) this.b;
        n28 n28Var3 = (n28) this.a;
        n28Var3.L(i + i2, bArr);
        n28Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (mhc.R(n28Var3, n28Var2, inflater)) {
            n28Var3.L(n28Var2.c, n28Var2.a);
        }
        int i6 = 0;
        ob8Var.d = 0;
        ob8Var.e = 0;
        ob8Var.f = 0;
        ob8Var.g = 0;
        ob8Var.h = 0;
        ob8Var.i = 0;
        n28Var.K(0);
        ob8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (n28Var3.a() >= 3) {
            int i7 = n28Var3.c;
            int A = n28Var3.A();
            int H = n28Var3.H();
            int i8 = n28Var3.b + H;
            if (i8 > i7) {
                n28Var3.N(i7);
                i3 = i6;
                s53Var = null;
            } else {
                char c = 128;
                if (A != 128) {
                    switch (A) {
                        case 20:
                            if (H % 5 == 2) {
                                n28Var3.O(2);
                                Arrays.fill(iArr, i6);
                                int i9 = H / 5;
                                int i10 = i6;
                                while (i10 < i9) {
                                    int A2 = n28Var3.A();
                                    char c2 = c;
                                    double A3 = n28Var3.A();
                                    double A4 = n28Var3.A() - 128;
                                    double A5 = n28Var3.A() - 128;
                                    iArr[A2] = (n28Var3.A() << 24) | (mhc.i((int) ((1.402d * A4) + A3), 0, or7.d4) << 16) | (mhc.i((int) ((A3 - (0.34414d * A5)) - (A4 * 0.71414d)), 0, or7.d4) << 8) | mhc.i((int) ((A5 * 1.772d) + A3), 0, or7.d4);
                                    i10++;
                                    c = c2;
                                    ob8Var = ob8Var;
                                }
                                ob8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                n28Var3.O(3);
                                int i11 = H - 4;
                                if (((n28Var3.A() & 128) != 0 ? 1 : i6) != 0) {
                                    if (i11 >= 7 && (D = n28Var3.D()) >= 4) {
                                        ob8Var.h = n28Var3.H();
                                        ob8Var.i = n28Var3.H();
                                        n28Var.K(D - 4);
                                        i11 = H - 11;
                                    }
                                }
                                int i12 = n28Var.b;
                                int i13 = n28Var.c;
                                if (i12 < i13 && i11 > 0) {
                                    int min = Math.min(i11, i13 - i12);
                                    n28Var3.k(i12, min, n28Var.a);
                                    n28Var.N(i12 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                ob8Var.d = n28Var3.H();
                                ob8Var.e = n28Var3.H();
                                n28Var3.O(11);
                                ob8Var.f = n28Var3.H();
                                ob8Var.g = n28Var3.H();
                                break;
                            }
                            break;
                    }
                    s53Var = null;
                    i3 = 0;
                } else {
                    if (ob8Var.d == 0 || ob8Var.e == 0 || ob8Var.h == 0 || ob8Var.i == 0 || (i4 = n28Var.c) == 0 || n28Var.b != i4 || !ob8Var.c) {
                        s53Var = null;
                    } else {
                        n28Var.N(0);
                        int i14 = ob8Var.h * ob8Var.i;
                        int[] iArr2 = new int[i14];
                        int i15 = 0;
                        while (i15 < i14) {
                            int A6 = n28Var.A();
                            if (A6 != 0) {
                                i5 = i15 + 1;
                                iArr2[i15] = iArr[A6];
                            } else {
                                int A7 = n28Var.A();
                                if (A7 != 0) {
                                    i5 = ((A7 & 64) == 0 ? A7 & 63 : ((A7 & 63) << 8) | n28Var.A()) + i15;
                                    Arrays.fill(iArr2, i15, i5, (A7 & 128) == 0 ? iArr[0] : iArr[n28Var.A()]);
                                }
                            }
                            i15 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, ob8Var.h, ob8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = ob8Var.f;
                        float f3 = ob8Var.d;
                        float f4 = f2 / f3;
                        float f5 = ob8Var.g;
                        float f6 = ob8Var.e;
                        s53Var = new s53(null, null, null, createBitmap, f5 / f6, 0, 0, f4, 0, TLObject.FLAG_31, -3.4028235E38f, ob8Var.h / f3, ob8Var.i / f6, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                    }
                    i3 = 0;
                    ob8Var.d = 0;
                    ob8Var.e = 0;
                    ob8Var.f = 0;
                    ob8Var.g = 0;
                    ob8Var.h = 0;
                    ob8Var.i = 0;
                    n28Var.K(0);
                    ob8Var.c = false;
                }
                n28Var3.N(i8);
            }
            if (s53Var != null) {
                arrayList.add(s53Var);
            }
            i6 = i3;
        }
        ru2Var.accept(new v53(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final oq3 C(String str) {
        if (str == null) {
            u5d.j("input must not be null");
            return null;
        }
        tq3 tq3Var = new tq3((ArrayList) this.a, (ts5) this.c, (ArrayList) this.b);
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
        ss5 f1 = tq3Var.j.f1(new zo4((Object) tq3Var.k, (Object) tq3Var.m, (byte) 5));
        Iterator it = tq3Var.o.iterator();
        while (it.hasNext()) {
            ((y1) it.next()).g(f1);
        }
        oq3 oq3Var = (oq3) tq3Var.l.b;
        Iterator it2 = ((ArrayList) this.d).iterator();
        if (it2.hasNext()) {
            throw rw6.l(it2);
        }
        return oq3Var;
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
        sw9 sw9Var;
        int i;
        jn7 jn7Var;
        Throwable th;
        jn7 jn7Var2;
        sda sdaVar;
        try {
            if (ey2Var instanceof sw9) {
                sw9Var = (sw9) ey2Var;
                int i2 = sw9Var.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    sw9Var.e = i2 - TLObject.FLAG_31;
                    Object obj = sw9Var.c;
                    i = sw9Var.e;
                    lec lecVar = lec.a;
                    zy2 zy2Var = zy2.a;
                    if (i != 0) {
                        m3f.b(obj);
                        if (!(((yq2) this.b).v() instanceof gs5)) {
                            return lecVar;
                        }
                        jn7Var = (jn7) this.a;
                        sw9Var.a = this;
                        sw9Var.b = jn7Var;
                        sw9Var.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                rmb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            jn7Var2 = sw9Var.b;
                            sdaVar = sw9Var.a;
                            try {
                                m3f.b(obj);
                                ((yq2) sdaVar.b).B(lecVar);
                                jn7Var2.f(null);
                                return lecVar;
                            } catch (Throwable th2) {
                                th = th2;
                                jn7Var2.f(null);
                                throw th;
                            }
                        }
                        jn7 jn7Var3 = sw9Var.b;
                        sda sdaVar2 = sw9Var.a;
                        m3f.b(obj);
                        jn7Var = jn7Var3;
                        this = sdaVar2;
                    }
                    if (((yq2) this.b).v() instanceof gs5) {
                        jn7Var.f(null);
                        return lecVar;
                    }
                    sw9Var.a = this;
                    sw9Var.b = jn7Var;
                    sw9Var.e = 2;
                    if (this.i(sw9Var) != zy2Var) {
                        sdaVar = this;
                        jn7Var2 = jn7Var;
                        ((yq2) sdaVar.b).B(lecVar);
                        jn7Var2.f(null);
                        return lecVar;
                    }
                    return zy2Var;
                }
            }
            if (((yq2) this.b).v() instanceof gs5) {
            }
        } catch (Throwable th3) {
            jn7 jn7Var4 = jn7Var;
            th = th3;
            jn7Var2 = jn7Var4;
            jn7Var2.f(null);
            throw th;
        }
        sw9Var = new sw9(this, ey2Var);
        Object obj2 = sw9Var.c;
        i = sw9Var.e;
        lec lecVar2 = lec.a;
        zy2 zy2Var2 = zy2.a;
        if (i != 0) {
        }
    }

    public final hh0 F(List list) {
        hh0 hh0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList f2 = f(list);
        if (f2.size() < 2) {
            return (hh0) awe.a(f2, null);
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
                hh0Var = (hh0) awe.b(subList);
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

    public final synchronized void I(ysa ysaVar, Socket socket) {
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
                ysa ysaVar2 = (ysa) obj;
                if (ysaVar2 != ysaVar) {
                    ysaVar2.a(new InterruptedException());
                    ysaVar2.interrupt();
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

    @Override // vjb
    public final int L() {
        return 2;
    }

    @Override // lr7
    public final void a() {
        bn7 bn7Var = (bn7) this.c;
        if (((kr7) this.b) == null) {
            return;
        }
        sda sdaVar = (sda) this.d;
        if (sdaVar != null) {
            sdaVar.a();
            this.d = null;
        }
        int i = bn7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            or7 or7Var = (or7) this.a;
            kr7 kr7Var = (kr7) this.b;
            if (i2 < 0 || i2 >= bn7Var.b) {
                te6.g(bn7Var.b - 1, nm9.l(i2, "Index ", " must be in 0.."));
                return;
            }
            or7Var.n(kr7Var, bn7Var.a[i2]);
        }
        bn7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final sda b(int i) {
        if (((kr7) this.b) == null) {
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
        ((or7) this.a).a((kr7) this.b, i);
        return this;
    }

    public final void c(fr4 fr4Var) {
        if (((ArrayList) this.a).contains(fr4Var)) {
            kk4.h(fr4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.a)) {
            ((ArrayList) this.a).add(fr4Var);
        }
        fr4Var.w = true;
    }

    public final sda d(int i) {
        if (((kr7) this.b) == null) {
            return this;
        }
        sda sdaVar = (sda) this.d;
        if (sdaVar == null) {
            sdaVar = new sda(or7.e(), (kr7) this.b);
            this.d = sdaVar;
        }
        sdaVar.b(i);
        return this;
    }

    @Override // eg9
    public final void e() {
        gl.e3(new zf9((e) this.a, (Context) this.b, (atb) this.c, (ko9) this.d, (byte) 2), 200L);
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

    @Override // eg9
    public final void g() {
        gl.e3(new b49((e) this.a, (ko9) this.d, (byte) 19), 200L);
    }

    public final b40 h() {
        y27 y27Var;
        if (!((exb) this.c).p() && (y27Var = (y27) this.d) != null) {
            y1f.f(((exb) this.c).b(y27Var.a) != -1);
        }
        return new b40(this);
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
                    m3f.b(obj);
                    List list = (List) this.c;
                    zy2 zy2Var = zy2.a;
                    if (list == null || list.isEmpty()) {
                        v83Var.a = this;
                        v83Var.d = 1;
                        obj = u93Var.h(false, v83Var);
                    } else {
                        nu5 c = u93Var.c();
                        y83 y83Var = new y83(u93Var, this, null);
                        v83Var.a = this;
                        v83Var.d = 2;
                        obj = c.c(y83Var, v83Var);
                    }
                    return zy2Var;
                }
                if (i == 1) {
                    this = v83Var.a;
                    m3f.b(obj);
                    q73Var = (q73) obj;
                } else {
                    if (i != 2) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = v83Var.a;
                    m3f.b(obj);
                    q73Var = (q73) obj;
                }
                ((u93) this.d).h.F(q73Var);
                return lec.a;
            }
        }
        v83Var = new v83(this, ey2Var);
        Object obj2 = v83Var.b;
        i = v83Var.d;
        if (i != 0) {
        }
        ((u93) this.d).h.F(q73Var);
        return lec.a;
    }

    @Override // uu4
    public final void j(Throwable th) {
        ((v27) this.d).c.remove((a07) this.a);
        l4f.a((gn5) this.c);
    }

    public final void k(long[] jArr, long j) {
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
                ec4 ec4Var = new ec4(j2, (M0 == null || M0.min) ? 0L : M0.access_hash, i, "list_view", null, "chat_list", null, bc4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                ec4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = bc4.i(i2);
                if (i3 != null) {
                    bc4.e.postRunnable(new ub4(i3, ec4Var, b));
                }
            }
        }
    }

    public final fr4 l(String str) {
        vs4 vs4Var = (vs4) ((HashMap) this.b).get(str);
        if (vs4Var != null) {
            return vs4Var.c;
        }
        return null;
    }

    @Override // eg9
    public final void m() {
        e eVar = (e) this.a;
        eVar.showDialog(new op8(eVar, 3, true));
    }

    public final fr4 n(String str) {
        for (vs4 vs4Var : ((HashMap) this.b).values()) {
            if (vs4Var != null) {
                fr4 fr4Var = vs4Var.c;
                if (!str.equals(fr4Var.e)) {
                    fr4Var = fr4Var.M.c.n(str);
                }
                if (fr4Var != null) {
                    return fr4Var;
                }
            }
        }
        return null;
    }

    public final skb o(f9 f9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            skb skbVar = (skb) arrayList.get(i);
            if (skbVar != null && skbVar.b == f9Var) {
                return skbVar;
            }
        }
        skb skbVar2 = new skb((Context) this.b, f9Var);
        arrayList.add(skbVar2);
        return skbVar2;
    }

    @Override // uu4
    public final void onSuccess(Object obj) {
        yz6 yz6Var = (yz6) obj;
        gn5 gn5Var = (gn5) this.c;
        b17 b17Var = (b17) this.b;
        v27 v27Var = (v27) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = v27Var.c;
        u07 u07Var = v27Var.b;
        a07 a07Var = (a07) this.a;
        copyOnWriteArraySet.remove(a07Var);
        boolean z = false;
        try {
            if (!b17Var.i()) {
                o27 o27Var = (o27) a07Var.e;
                o27Var.getClass();
                IBinder asBinder = o27Var.a.asBinder();
                yz6Var.getClass();
                if (u07Var.Y(a07Var)) {
                    bld.f("MediaSessionStub", "Controller " + a07Var + " has sent connection request multiple times");
                }
                u07Var.f(asBinder, a07Var, yz6Var.a, yz6Var.b);
                hz0 S = u07Var.S(a07Var);
                if (S == null) {
                    bld.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    b17Var.t();
                    el8 el8Var = b17Var.t;
                    al8 al8Var = b17Var.s;
                    b17Var.t();
                    pk8 pk8Var = yz6Var.b;
                    al8 a0 = v27Var.a0(v27Var.b0(al8Var));
                    if (u07Var.Y(a07Var)) {
                        exb exbVar = a0.j;
                        k7c k7cVar = a0.F;
                        u07Var.F0();
                        xt2 xt2Var = (xt2) ((os) u07Var.c).get(a07Var);
                        if (xt2Var != null) {
                            xt2Var.h = exbVar;
                            xt2Var.i = k7cVar;
                        }
                    }
                    MediaSession.Token token = ((j07) b17Var.h.p.b).c.b;
                    b17Var.t();
                    or5 or5Var = yz6Var.c;
                    if (or5Var == null) {
                        b17Var.t();
                        or5Var = b17Var.y;
                    }
                    or5 or5Var2 = yz6Var.d;
                    if (or5Var2 == null) {
                        b17Var.t();
                        or5Var2 = b17Var.z;
                    }
                    b17Var.t();
                    or5 or5Var3 = or5Var;
                    de9 de9Var = b17Var.r;
                    or5 or5Var4 = or5Var2;
                    gea geaVar = yz6Var.a;
                    pk8 q = el8Var.q();
                    Bundle bundle = new Bundle(b17Var.j.a.d);
                    Bundle bundle2 = yz6Var.e;
                    if (bundle2 == null) {
                        b17Var.t();
                        bundle2 = b17Var.A;
                    }
                    au2 au2Var = new au2(v27Var, or5Var3, or5Var4, de9Var, geaVar, pk8Var, q, bundle, bundle2, a0, token);
                    if (!b17Var.i()) {
                        try {
                            ((fn5) gn5Var).a(S.d(), au2Var.a(a07Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (!z) {
                            l4f.a(gn5Var);
                            return;
                        } else {
                            if (b17Var.x && b17.j(a07Var)) {
                                return;
                            }
                            b17Var.e.getClass();
                            return;
                        }
                    }
                }
            }
            l4f.a(gn5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                l4f.a(gn5Var);
            }
            throw th;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = new ArrayList();
        for (vs4 vs4Var : ((HashMap) this.b).values()) {
            if (vs4Var != null) {
                arrayList.add(vs4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (vs4 vs4Var : ((HashMap) this.b).values()) {
            if (vs4Var != null) {
                arrayList.add(vs4Var.c);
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

    @Override // vjb
    public final /* synthetic */ ljb s(int i, int i2, byte[] bArr) {
        return nm9.c(this, bArr, i2);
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

    public final void w(vs4 vs4Var) {
        fr4 fr4Var = vs4Var.c;
        String str = fr4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(fr4Var.e, vs4Var);
        if (is4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fr4Var);
        }
    }

    public final void x(vs4 vs4Var) {
        HashMap hashMap = (HashMap) this.b;
        fr4 fr4Var = vs4Var.c;
        if (fr4Var.T) {
            ((ls4) this.d).f(fr4Var);
        }
        if (hashMap.get(fr4Var.e) == vs4Var && ((vs4) hashMap.put(fr4Var.e, null)) != null && is4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fr4Var);
        }
    }

    public final void y() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = ((LinkedHashMap) this.d).values().iterator();
        while (it.hasNext()) {
            k((long[]) it.next(), uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean z(f9 f9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(o(f9Var), new r57((Context) this.b, (xkb) menuItem));
    }

    @Override // vjb
    public final void reset() {
    }

    public /* synthetic */ sda(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public sda(byte b) {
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
                this.a = new n28();
                this.b = new n28();
                this.c = new ob8();
                break;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                break;
        }
    }

    public sda(jq4 jq4Var) {
        this.a = jq4Var;
        this.b = null;
        this.c = exb.a;
        this.d = null;
    }

    public sda(or7 or7Var, kr7 kr7Var) {
        bn7 bn7Var = new bn7();
        bn7Var.a = new int[16];
        this.c = bn7Var;
        this.a = or7Var;
        this.b = kr7Var;
    }
}
