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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hba implements tt4, bp7, ihb, sd9 {
    public static hba e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public hba(Typeface typeface, gh7 gh7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.d = typeface;
        this.a = gh7Var;
        this.c = new ih7(1024);
        int a = gh7Var.a(6);
        if (a != 0) {
            int i5 = a + gh7Var.a;
            i = gh7Var.b.getInt(gh7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = gh7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + gh7Var.a;
            i2 = gh7Var.b.getInt(gh7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            yx3 yx3Var = new yx3(this, i7);
            fh7 b = yx3Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.b, i7 << 1);
            fh7 b2 = yx3Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (!(i3 > 0)) {
                kr5.i("invalid metadata codepoint length");
                throw null;
            }
            ih7 ih7Var = (ih7) this.c;
            fh7 b3 = yx3Var.b();
            int a5 = b3.a(16);
            if (a5 != 0) {
                int i9 = a5 + b3.a;
                i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            ih7Var.a(yx3Var, 0, i4 - 1);
        }
    }

    public static void E(long j, HashMap hashMap) {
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

    public static synchronized hba v() {
        hba hbaVar;
        synchronized (hba.class) {
            hbaVar = e;
            if (hbaVar == null) {
                hbaVar = new hba((byte) 0);
                e = hbaVar;
            }
        }
        return hbaVar;
    }

    public final void A() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = ((LinkedHashMap) this.d).values().iterator();
        while (it.hasNext()) {
            n((long[]) it.next(), uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean B(f9 f9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(q(f9Var), new r37((Context) this.b, (kib) menuItem));
    }

    public final boolean C(f9 f9Var, j37 j37Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        fib q = q(f9Var);
        goa goaVar = (goa) this.d;
        Menu menu = (Menu) goaVar.get(j37Var);
        if (menu == null) {
            menu = new h47((Context) this.b, j37Var);
            goaVar.put(j37Var, menu);
        }
        return callback.onCreateActionMode(q, menu);
    }

    public final sp3 D(String str) {
        if (str == null) {
            m6d.h("input must not be null");
            return null;
        }
        wp3 wp3Var = new wp3((ArrayList) this.a, (tq5) this.c, (ArrayList) this.b);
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
            wp3Var.i(str.substring(i, i2));
            i = i2 + 1;
            if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                i = i2 + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            wp3Var.i(str.substring(i));
        }
        wp3Var.f(wp3Var.n);
        sq5 q = wp3Var.j.q(new rn4((Object) wp3Var.k, (Object) wp3Var.m, (byte) 6));
        Iterator it = wp3Var.o.iterator();
        while (it.hasNext()) {
            ((y1) it.next()).g(q);
        }
        sp3 sp3Var = (sp3) wp3Var.l.b;
        Iterator it2 = ((ArrayList) this.d).iterator();
        if (it2.hasNext()) {
            throw uv6.l(it2);
        }
        return sp3Var;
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
    public final Object F(jx2 jx2Var) {
        hu9 hu9Var;
        int i;
        hl7 hl7Var;
        Throwable th;
        hl7 hl7Var2;
        hba hbaVar;
        try {
            if (jx2Var instanceof hu9) {
                hu9Var = (hu9) jx2Var;
                int i2 = hu9Var.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    hu9Var.e = i2 - TLObject.FLAG_31;
                    Object obj = hu9Var.c;
                    i = hu9Var.e;
                    xbc xbcVar = xbc.a;
                    ey2 ey2Var = ey2.a;
                    if (i != 0) {
                        k0f.b(obj);
                        if (!(((eq2) this.b).v() instanceof gq5)) {
                            return xbcVar;
                        }
                        hl7Var = (hl7) this.a;
                        hu9Var.a = this;
                        hu9Var.b = hl7Var;
                        hu9Var.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                wtb.i("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            hl7Var2 = hu9Var.b;
                            hbaVar = hu9Var.a;
                            try {
                                k0f.b(obj);
                                ((eq2) hbaVar.b).B(xbcVar);
                                hl7Var2.f(null);
                                return xbcVar;
                            } catch (Throwable th2) {
                                th = th2;
                                hl7Var2.f(null);
                                throw th;
                            }
                        }
                        hl7 hl7Var3 = hu9Var.b;
                        hba hbaVar2 = hu9Var.a;
                        k0f.b(obj);
                        hl7Var = hl7Var3;
                        this = hbaVar2;
                    }
                    if (((eq2) this.b).v() instanceof gq5) {
                        hl7Var.f(null);
                        return xbcVar;
                    }
                    hu9Var.a = this;
                    hu9Var.b = hl7Var;
                    hu9Var.e = 2;
                    if (this.m(hu9Var) != ey2Var) {
                        hbaVar = this;
                        hl7Var2 = hl7Var;
                        ((eq2) hbaVar.b).B(xbcVar);
                        hl7Var2.f(null);
                        return xbcVar;
                    }
                    return ey2Var;
                }
            }
            if (((eq2) this.b).v() instanceof gq5) {
            }
        } catch (Throwable th3) {
            hl7 hl7Var4 = hl7Var;
            th = th3;
            hl7Var2 = hl7Var4;
            hl7Var2.f(null);
            throw th;
        }
        hu9Var = new hu9(this, jx2Var);
        Object obj2 = hu9Var.c;
        i = hu9Var.e;
        xbc xbcVar2 = xbc.a;
        ey2 ey2Var2 = ey2.a;
        if (i != 0) {
        }
    }

    public final xg0 G(List list) {
        xg0 xg0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList g = g(list);
        if (g.size() < 2) {
            return (xg0) ate.a(g, null);
        }
        Collections.sort(g, new sa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((xg0) g.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= g.size()) {
                break;
            }
            xg0 xg0Var2 = (xg0) g.get(i3);
            if (i2 == xg0Var2.c) {
                arrayList.add(new Pair(xg0Var2.b, Integer.valueOf(xg0Var2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (xg0) g.get(0);
            }
        }
        xg0 xg0Var3 = (xg0) hashMap.get(arrayList);
        if (xg0Var3 != null) {
            return xg0Var3;
        }
        List subList = g.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((xg0) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.d).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                xg0Var = (xg0) ate.b(subList);
                break;
            }
            xg0Var = (xg0) subList.get(i);
            i6 += xg0Var.d;
            if (nextInt < i6) {
                break;
            }
            i++;
        }
        hashMap.put(arrayList, xg0Var);
        return xg0Var;
    }

    public final synchronized void H(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.a;
        if (countDownLatch == null || ((ArrayList) this.b) == null) {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
        if (((Exception) this.d) == null) {
            this.d = exc;
        }
        countDownLatch.countDown();
    }

    public final Bundle I(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.c;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    public final synchronized void J(lqa lqaVar, Socket socket) {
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
                lqa lqaVar2 = (lqa) obj;
                if (lqaVar2 != lqaVar) {
                    lqaVar2.a(new InterruptedException());
                    lqaVar2.interrupt();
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

    @Override // bp7
    public final void a() {
        zk7 zk7Var = (zk7) this.c;
        if (((ap7) this.b) == null) {
            return;
        }
        hba hbaVar = (hba) this.d;
        if (hbaVar != null) {
            hbaVar.a();
            this.d = null;
        }
        int i = zk7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            ep7 ep7Var = (ep7) this.a;
            ap7 ap7Var = (ap7) this.b;
            if (i2 < 0 || i2 >= zk7Var.b) {
                kr5.g(zk7Var.b - 1, ck9.m(i2, "Index ", " must be in 0.."));
                return;
            }
            ep7Var.n(ap7Var, zk7Var.a[i2]);
        }
        zk7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final hba b(int i) {
        if (((ap7) this.b) == null) {
            return this;
        }
        zk7 zk7Var = (zk7) this.c;
        int i2 = zk7Var.b + 1;
        int[] iArr = zk7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            zk7Var.a = iArr;
        }
        int i3 = zk7Var.b;
        iArr[i3] = i;
        zk7Var.b = i3 + 1;
        ((ep7) this.a).a((ap7) this.b, i);
        return this;
    }

    public final void c(eq4 eq4Var) {
        if (((ArrayList) this.a).contains(eq4Var)) {
            uj4.k(eq4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.a)) {
            ((ArrayList) this.a).add(eq4Var);
        }
        eq4Var.w = true;
    }

    @Override // sd9
    public final void d() {
        gl.e3(new nd9((e) this.a, (Context) this.b, (kqb) this.c, (ep9) this.d, (byte) 2), 200L);
    }

    public final hba e(int i) {
        if (((ap7) this.b) == null) {
            return this;
        }
        hba hbaVar = (hba) this.d;
        if (hbaVar == null) {
            hbaVar = new hba(ep7.e(), (ap7) this.b);
            this.d = hbaVar;
        }
        hbaVar.b(i);
        return this;
    }

    @Override // sd9
    public final void f() {
        gl.e3(new v19((e) this.a, (ep9) this.d, (byte) 17), 200L);
    }

    public final ArrayList g(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.a;
        E(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.b;
        E(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            xg0 xg0Var = (xg0) list.get(i);
            if (!hashMap.containsKey(xg0Var.b) && !hashMap2.containsKey(Integer.valueOf(xg0Var.c))) {
                arrayList.add(xg0Var);
            }
        }
        return arrayList;
    }

    public final r30 h() {
        z07 z07Var;
        if (!((qub) this.c).p() && (z07Var = (z07) this.d) != null) {
            yye.f(((qub) this.c).b(z07Var.a) != -1);
        }
        return new r30(this);
    }

    @Override // sd9
    public final void i() {
        e eVar = (e) this.a;
        eVar.showDialog(new an8(eVar, 3, true));
    }

    @Override // ihb
    public final /* synthetic */ ygb j(int i, int i2, byte[] bArr) {
        return ck9.c(this, bArr, i2);
    }

    @Override // tt4
    public final void k(Throwable th) {
        ((w07) this.d).c.remove((by6) this.a);
        n1f.a((fl5) this.c);
    }

    @Override // ihb
    public final void l(byte[] bArr, int i, int i2, hhb hhbVar, xt2 xt2Var) {
        v43 v43Var;
        int i3;
        int i4;
        int i5;
        int D;
        c98 c98Var = (c98) this.c;
        int[] iArr = c98Var.b;
        b08 b08Var = c98Var.a;
        b08 b08Var2 = (b08) this.b;
        b08 b08Var3 = (b08) this.a;
        b08Var3.L(i + i2, bArr);
        b08Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (xec.R(b08Var3, b08Var2, inflater)) {
            b08Var3.L(b08Var2.c, b08Var2.a);
        }
        int i6 = 0;
        c98Var.d = 0;
        c98Var.e = 0;
        c98Var.f = 0;
        c98Var.g = 0;
        c98Var.h = 0;
        c98Var.i = 0;
        b08Var.K(0);
        c98Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (b08Var3.a() >= 3) {
            int i7 = b08Var3.c;
            int A = b08Var3.A();
            int H = b08Var3.H();
            int i8 = b08Var3.b + H;
            if (i8 > i7) {
                b08Var3.N(i7);
                i3 = i6;
                v43Var = null;
            } else {
                char c = 128;
                if (A != 128) {
                    switch (A) {
                        case 20:
                            if (H % 5 == 2) {
                                b08Var3.O(2);
                                Arrays.fill(iArr, i6);
                                int i9 = H / 5;
                                int i10 = i6;
                                while (i10 < i9) {
                                    int A2 = b08Var3.A();
                                    char c2 = c;
                                    double A3 = b08Var3.A();
                                    double A4 = b08Var3.A() - 128;
                                    double A5 = b08Var3.A() - 128;
                                    iArr[A2] = (b08Var3.A() << 24) | (xec.i((int) ((1.402d * A4) + A3), 0, ep7.d4) << 16) | (xec.i((int) ((A3 - (0.34414d * A5)) - (A4 * 0.71414d)), 0, ep7.d4) << 8) | xec.i((int) ((A5 * 1.772d) + A3), 0, ep7.d4);
                                    i10++;
                                    c = c2;
                                    c98Var = c98Var;
                                }
                                c98Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                b08Var3.O(3);
                                int i11 = H - 4;
                                if (((b08Var3.A() & 128) != 0 ? 1 : i6) != 0) {
                                    if (i11 >= 7 && (D = b08Var3.D()) >= 4) {
                                        c98Var.h = b08Var3.H();
                                        c98Var.i = b08Var3.H();
                                        b08Var.K(D - 4);
                                        i11 = H - 11;
                                    }
                                }
                                int i12 = b08Var.b;
                                int i13 = b08Var.c;
                                if (i12 < i13 && i11 > 0) {
                                    int min = Math.min(i11, i13 - i12);
                                    b08Var3.k(i12, min, b08Var.a);
                                    b08Var.N(i12 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                c98Var.d = b08Var3.H();
                                c98Var.e = b08Var3.H();
                                b08Var3.O(11);
                                c98Var.f = b08Var3.H();
                                c98Var.g = b08Var3.H();
                                break;
                            }
                            break;
                    }
                    v43Var = null;
                    i3 = 0;
                } else {
                    if (c98Var.d == 0 || c98Var.e == 0 || c98Var.h == 0 || c98Var.i == 0 || (i4 = b08Var.c) == 0 || b08Var.b != i4 || !c98Var.c) {
                        v43Var = null;
                    } else {
                        b08Var.N(0);
                        int i14 = c98Var.h * c98Var.i;
                        int[] iArr2 = new int[i14];
                        int i15 = 0;
                        while (i15 < i14) {
                            int A6 = b08Var.A();
                            if (A6 != 0) {
                                i5 = i15 + 1;
                                iArr2[i15] = iArr[A6];
                            } else {
                                int A7 = b08Var.A();
                                if (A7 != 0) {
                                    i5 = ((A7 & 64) == 0 ? A7 & 63 : ((A7 & 63) << 8) | b08Var.A()) + i15;
                                    Arrays.fill(iArr2, i15, i5, (A7 & 128) == 0 ? iArr[0] : iArr[b08Var.A()]);
                                }
                            }
                            i15 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, c98Var.h, c98Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = c98Var.f;
                        float f3 = c98Var.d;
                        float f4 = f2 / f3;
                        float f5 = c98Var.g;
                        float f6 = c98Var.e;
                        v43Var = new v43(null, null, null, createBitmap, f5 / f6, 0, 0, f4, 0, TLObject.FLAG_31, -3.4028235E38f, c98Var.h / f3, c98Var.i / f6, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                    }
                    i3 = 0;
                    c98Var.d = 0;
                    c98Var.e = 0;
                    c98Var.f = 0;
                    c98Var.g = 0;
                    c98Var.h = 0;
                    c98Var.i = 0;
                    b08Var.K(0);
                    c98Var.c = false;
                }
                b08Var3.N(i8);
            }
            if (v43Var != null) {
                arrayList.add(v43Var);
            }
            i6 = i3;
        }
        xt2Var.accept(new y43(-9223372036854775807L, -9223372036854775807L, arrayList));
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
    public final Object m(jx2 jx2Var) {
        y73 y73Var;
        int i;
        t63 t63Var;
        x83 x83Var = (x83) this.d;
        if (jx2Var instanceof y73) {
            y73Var = (y73) jx2Var;
            int i2 = y73Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                y73Var.d = i2 - TLObject.FLAG_31;
                Object obj = y73Var.b;
                i = y73Var.d;
                if (i != 0) {
                    k0f.b(obj);
                    List list = (List) this.c;
                    ey2 ey2Var = ey2.a;
                    if (list == null || list.isEmpty()) {
                        y73Var.a = this;
                        y73Var.d = 1;
                        obj = x83Var.h(false, y73Var);
                    } else {
                        ns5 c = x83Var.c();
                        b83 b83Var = new b83(x83Var, this, null);
                        y73Var.a = this;
                        y73Var.d = 2;
                        obj = c.c(b83Var, y73Var);
                    }
                    return ey2Var;
                }
                if (i == 1) {
                    this = y73Var.a;
                    k0f.b(obj);
                    t63Var = (t63) obj;
                } else {
                    if (i != 2) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = y73Var.a;
                    k0f.b(obj);
                    t63Var = (t63) obj;
                }
                ((x83) this.d).h.H(t63Var);
                return xbc.a;
            }
        }
        y73Var = new y73(this, jx2Var);
        Object obj2 = y73Var.b;
        i = y73Var.d;
        if (i != 0) {
        }
        ((x83) this.d).h.H(t63Var);
        return xbc.a;
    }

    public final void n(long[] jArr, long j) {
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
                TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-j2));
                db4 db4Var = new db4(j2, (M0 == null || M0.min) ? 0L : M0.access_hash, i, "list_view", null, "chat_list", null, ab4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                db4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = ab4.i(i2);
                if (i3 != null) {
                    ab4.e.postRunnable(new ta4(i3, db4Var, b));
                }
            }
        }
    }

    public final eq4 o(String str) {
        ur4 ur4Var = (ur4) ((HashMap) this.b).get(str);
        if (ur4Var != null) {
            return ur4Var.c;
        }
        return null;
    }

    @Override // tt4
    public final void onSuccess(Object obj) {
        zx6 zx6Var = (zx6) obj;
        fl5 fl5Var = (fl5) this.c;
        cz6 cz6Var = (cz6) this.b;
        w07 w07Var = (w07) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = w07Var.c;
        vy6 vy6Var = w07Var.b;
        by6 by6Var = (by6) this.a;
        copyOnWriteArraySet.remove(by6Var);
        boolean z = false;
        try {
            if (!cz6Var.i()) {
                p07 p07Var = (p07) by6Var.e;
                p07Var.getClass();
                IBinder asBinder = p07Var.a.asBinder();
                zx6Var.getClass();
                if (vy6Var.Y(by6Var)) {
                    bid.f("MediaSessionStub", "Controller " + by6Var + " has sent connection request multiple times");
                }
                vy6Var.i(asBinder, by6Var, zx6Var.a, zx6Var.b);
                wy0 Q = vy6Var.Q(by6Var);
                if (Q == null) {
                    bid.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    cz6Var.t();
                    qi8 qi8Var = cz6Var.t;
                    mi8 mi8Var = cz6Var.s;
                    cz6Var.t();
                    bi8 bi8Var = zx6Var.b;
                    mi8 a0 = w07Var.a0(w07Var.b0(mi8Var));
                    if (vy6Var.Y(by6Var)) {
                        qub qubVar = a0.j;
                        w4c w4cVar = a0.F;
                        vy6Var.D0();
                        dt2 dt2Var = (dt2) ((ps) vy6Var.c).get(by6Var);
                        if (dt2Var != null) {
                            dt2Var.h = qubVar;
                            dt2Var.i = w4cVar;
                        }
                    }
                    MediaSession.Token token = ((ky6) cz6Var.h.p.b).c.b;
                    cz6Var.t();
                    op5 op5Var = zx6Var.c;
                    if (op5Var == null) {
                        cz6Var.t();
                        op5Var = cz6Var.y;
                    }
                    op5 op5Var2 = zx6Var.d;
                    if (op5Var2 == null) {
                        cz6Var.t();
                        op5Var2 = cz6Var.z;
                    }
                    cz6Var.t();
                    op5 op5Var3 = op5Var;
                    rb9 rb9Var = cz6Var.r;
                    op5 op5Var4 = op5Var2;
                    vba vbaVar = zx6Var.a;
                    bi8 q = qi8Var.q();
                    Bundle bundle = new Bundle(cz6Var.j.a.d);
                    Bundle bundle2 = zx6Var.e;
                    if (bundle2 == null) {
                        cz6Var.t();
                        bundle2 = cz6Var.A;
                    }
                    gt2 gt2Var = new gt2(w07Var, op5Var3, op5Var4, rb9Var, vbaVar, bi8Var, q, bundle, bundle2, a0, token);
                    if (!cz6Var.i()) {
                        try {
                            ((el5) fl5Var).a(Q.d(), gt2Var.a(by6Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (!z) {
                            n1f.a(fl5Var);
                            return;
                        } else {
                            if (cz6Var.x && cz6.j(by6Var)) {
                                return;
                            }
                            cz6Var.e.getClass();
                            return;
                        }
                    }
                }
            }
            n1f.a(fl5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                n1f.a(fl5Var);
            }
            throw th;
        }
    }

    public final eq4 p(String str) {
        for (ur4 ur4Var : ((HashMap) this.b).values()) {
            if (ur4Var != null) {
                eq4 eq4Var = ur4Var.c;
                if (!str.equals(eq4Var.e)) {
                    eq4Var = eq4Var.M.c.p(str);
                }
                if (eq4Var != null) {
                    return eq4Var;
                }
            }
        }
        return null;
    }

    public final fib q(f9 f9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            fib fibVar = (fib) arrayList.get(i);
            if (fibVar != null && fibVar.b == f9Var) {
                return fibVar;
            }
        }
        fib fibVar2 = new fib((Context) this.b, f9Var);
        arrayList.add(fibVar2);
        return fibVar2;
    }

    public final ArrayList r() {
        ArrayList arrayList = new ArrayList();
        for (ur4 ur4Var : ((HashMap) this.b).values()) {
            if (ur4Var != null) {
                arrayList.add(ur4Var);
            }
        }
        return arrayList;
    }

    @Override // ihb
    public final int s() {
        return 2;
    }

    public final ArrayList t() {
        ArrayList arrayList = new ArrayList();
        for (ur4 ur4Var : ((HashMap) this.b).values()) {
            if (ur4Var != null) {
                arrayList.add(ur4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List u() {
        ArrayList arrayList;
        if (((ArrayList) this.a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.a)) {
            arrayList = new ArrayList((ArrayList) this.a);
        }
        return arrayList;
    }

    public final boolean w(Context context) {
        if (((Boolean) this.c) == null) {
            this.c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.b).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final boolean x(Context context) {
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

    public final void y(ur4 ur4Var) {
        eq4 eq4Var = ur4Var.c;
        String str = eq4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(eq4Var.e, ur4Var);
        if (hr4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + eq4Var);
        }
    }

    public final void z(ur4 ur4Var) {
        HashMap hashMap = (HashMap) this.b;
        eq4 eq4Var = ur4Var.c;
        if (eq4Var.T) {
            ((kr4) this.d).f(eq4Var);
        }
        if (hashMap.get(eq4Var.e) == ur4Var && ((ur4) hashMap.put(eq4Var.e, null)) != null && hr4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + eq4Var);
        }
    }

    @Override // ihb
    public final void reset() {
    }

    public /* synthetic */ hba(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public hba(byte b) {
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
                this.a = new b08();
                this.b = new b08();
                this.c = new c98();
                break;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                break;
        }
    }

    public hba(ip4 ip4Var) {
        this.a = ip4Var;
        this.b = null;
        this.c = qub.a;
        this.d = null;
    }

    public hba(ep7 ep7Var, ap7 ap7Var) {
        zk7 zk7Var = new zk7();
        zk7Var.a = new int[16];
        this.c = zk7Var;
        this.a = ep7Var;
        this.b = ap7Var;
    }
}
