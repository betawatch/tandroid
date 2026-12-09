// default package

import android.content.Context;
import android.graphics.Canvas;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kt4 implements ri9, f59, s0c, q45, xj0, v89, e59, hl0 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public kt4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 2;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static kt4 A(int i, boolean z, byte[] bArr, byte[] bArr2) {
        kt4 kt4Var = new kt4((byte) 9, false);
        if (bArr == null || bArr.length == 0) {
            kt4Var.c = null;
            kt4Var.b = null;
            return kt4Var;
        }
        int i2 = z ? 8 : 0;
        if (i != 1) {
            if (i != 2) {
                return kt4Var;
            }
            SerializedData serializedData = new SerializedData();
            serializedData.writeBytes(bArr2, 0, 16);
            serializedData.writeBytes(bArr, i2, 36);
            byte[] byteArray = serializedData.toByteArray();
            Pattern pattern = Utilities.a;
            byte[] o = Utilities.o(byteArray.length, byteArray);
            serializedData.cleanup();
            SerializedData serializedData2 = new SerializedData();
            serializedData2.writeBytes(bArr, i2 + 40, 36);
            serializedData2.writeBytes(bArr2, 0, 16);
            byte[] o2 = Utilities.o(r9.length, serializedData2.toByteArray());
            serializedData2.cleanup();
            SerializedData serializedData3 = new SerializedData();
            serializedData3.writeBytes(o, 0, 8);
            serializedData3.writeBytes(o2, 8, 16);
            serializedData3.writeBytes(o, 24, 8);
            kt4Var.b = serializedData3.toByteArray();
            serializedData3.cleanup();
            SerializedData serializedData4 = new SerializedData();
            serializedData4.writeBytes(o2, 0, 8);
            serializedData4.writeBytes(o, 8, 16);
            serializedData4.writeBytes(o2, 24, 8);
            kt4Var.c = serializedData4.toByteArray();
            serializedData4.cleanup();
            return kt4Var;
        }
        SerializedData serializedData5 = new SerializedData();
        serializedData5.writeBytes(bArr2);
        serializedData5.writeBytes(bArr, i2, 32);
        byte[] n = Utilities.n(serializedData5.toByteArray());
        serializedData5.cleanup();
        SerializedData serializedData6 = new SerializedData();
        serializedData6.writeBytes(bArr, i2 + 32, 16);
        serializedData6.writeBytes(bArr2);
        serializedData6.writeBytes(bArr, i2 + 48, 16);
        byte[] n2 = Utilities.n(serializedData6.toByteArray());
        serializedData6.cleanup();
        SerializedData serializedData7 = new SerializedData();
        serializedData7.writeBytes(bArr, i2 + 64, 32);
        serializedData7.writeBytes(bArr2);
        byte[] n3 = Utilities.n(serializedData7.toByteArray());
        serializedData7.cleanup();
        SerializedData serializedData8 = new SerializedData();
        serializedData8.writeBytes(bArr2);
        serializedData8.writeBytes(bArr, i2 + 96, 32);
        byte[] n4 = Utilities.n(serializedData8.toByteArray());
        serializedData8.cleanup();
        SerializedData serializedData9 = new SerializedData();
        serializedData9.writeBytes(n, 0, 8);
        serializedData9.writeBytes(n2, 8, 12);
        serializedData9.writeBytes(n3, 4, 12);
        kt4Var.b = serializedData9.toByteArray();
        serializedData9.cleanup();
        SerializedData serializedData10 = new SerializedData();
        serializedData10.writeBytes(n, 8, 12);
        serializedData10.writeBytes(n2, 0, 8);
        serializedData10.writeBytes(n3, 16, 4);
        serializedData10.writeBytes(n4, 0, 8);
        kt4Var.c = serializedData10.toByteArray();
        serializedData10.cleanup();
        return kt4Var;
    }

    public final synchronized Map C() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final vu6 D() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        return i >= 29 ? new xu6(transportControls) : i >= 24 ? new wu6(transportControls) : new vu6(transportControls);
    }

    public final boolean E(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            ug9 ug9Var = (ug9) ((HashMap) this.c).get(l);
            z = (ug9Var == null || ug9Var.isEmpty()) ? false : true;
        }
        return z;
    }

    @Override // hl0
    public final qd6 F(gz6 gz6Var) {
        qd6 F = ((qd) this.b).F(gz6Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new nu4(this, (byte) 2));
    }

    public final void G(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        w88 w88Var = ((h88) this.c).a;
        if (equals) {
            w88Var.R1(true, str2, (o28) this.b, this, w88Var.C1);
        } else {
            w88Var.Q1(true, false);
        }
    }

    public final void H(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        de8 de8Var = (de8) this.c;
        zkb zkbVar = de8Var.e;
        zkb.B1 = f;
        ykb ykbVar = zkbVar.A0;
        if (ykbVar != null) {
            ykbVar.setSpeed(f);
        }
        ie8 ie8Var = de8Var.x;
        int i = ie8.E3;
        ie8Var.a1(z);
        if (!z2 || actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() == null) {
            return;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
    }

    public final void I(int i) {
        a11[] a11VarArr = (a11[]) this.b;
        a11 a11Var = a11VarArr[i];
        Integer num = (Integer) a11Var.e;
        if (num != null) {
            int i2 = i << 1;
            g(a11VarArr[i2], num.intValue());
            g(a11VarArr[i2 + 1], ((Integer) a11Var.e).intValue());
            a11Var.e = null;
        }
    }

    @Override // q45
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        a19 a19Var = (a19) this.c;
        float f5 = a19Var.l != null ? a19Var.o : 0.0f;
        if (f5 < 1.0f) {
            ((y09) this.b).J(f, f2, f3, f4, canvas);
        }
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            a19Var.l.J(f, f2, f3, f4, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
            }
        }
    }

    public final long K(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return L(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MIN_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 > j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    public final long L(int i, int i2, int i3) {
        a11 a11Var = ((a11[]) this.b)[i];
        if (((Integer) a11Var.e) != null) {
            int i4 = a11Var.c;
            int i5 = a11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = a11Var.c;
        int i7 = a11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return a11Var.a;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 0L;
        }
        I(i);
        int i8 = i << 1;
        return Math.max(L(i8, i2, i3), L(i8 + 1, i2, i3));
    }

    public final long M(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return N(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MAX_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 < j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    public final long N(int i, int i2, int i3) {
        a11 a11Var = ((a11[]) this.b)[i];
        if (((Integer) a11Var.e) != null) {
            int i4 = a11Var.c;
            int i5 = a11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = a11Var.c;
        int i7 = a11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return a11Var.b;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 2147483647L;
        }
        I(i);
        int i8 = i << 1;
        return Math.min(N(i8, i2, i3), N(i8 + 1, i2, i3));
    }

    public final void O(r07 r07Var) {
        if (r07Var == null) {
            jh6.j("callback must not be null");
            return;
        }
        if (!((Set) this.c).add(r07Var)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        Handler handler = new Handler();
        r07Var.f(handler);
        a aVar = (a) this.b;
        aVar.a.registerCallback(r07Var.a, handler);
        synchronized (aVar.b) {
            if (aVar.e.a() != null) {
                qu6 qu6Var = new qu6(r07Var);
                aVar.d.put(r07Var, qu6Var);
                r07Var.c = qu6Var;
                try {
                    aVar.e.a().F(qu6Var);
                    r07Var.e(13, null, null);
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            } else {
                r07Var.c = null;
                aVar.c.add(r07Var);
            }
        }
    }

    public final void P(int i) {
        try {
            wje wjeVar = (wje) this.b;
            Parcel R = wjeVar.R();
            R.writeInt(i);
            wjeVar.V(R, 16);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    @Override // hl0
    public final qd6 Q(byte[] bArr) {
        return e4.o(((qd) this.b).Q(bArr), new nu4(this, (byte) 2));
    }

    @Override // ri9
    public final void R() {
        ek8 ek8Var = (ek8) this.c;
        ek8Var.f0.a.h();
        ek8Var.L0.setViewHidden(false);
    }

    public final void S(r07 r07Var) {
        if (r07Var == null) {
            jh6.j("callback must not be null");
        } else {
            if (!((Set) this.c).remove(r07Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(r07Var);
            } finally {
                r07Var.f(null);
            }
        }
    }

    @Override // s0c
    public final void W(boolean z, float f) {
        mk8 mk8Var = (mk8) this.b;
        kl8 kl8Var = (kl8) this.c;
        doc docVar = kl8Var.d;
        if (docVar != null) {
            float max = 2.8f / Math.max(60L, r1);
            long U = (long) ((((f / (1.0f - max)) * max) + f) * docVar.U());
            kl8Var.e = U;
            kl8Var.d.p0(U, !z);
            if (z) {
                return;
            }
            bm.r(mk8Var);
            bm.g3(mk8Var, 120L);
        }
    }

    @Override // ri9
    public final void X() {
        ek8 ek8Var = (ek8) this.c;
        if (ek8Var.s0 != null) {
            ek8Var.n0(null, true);
        }
        ek8Var.L0.setViewHidden(true);
    }

    @Override // v89
    public final void a(u89 u89Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            u89Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            u89Var.close();
        }
    }

    @Override // xj0
    public final wj0 b(md3 md3Var, long j) {
        long j2 = md3Var.d;
        int min = (int) Math.min(20000L, md3Var.c - j2);
        z58 z58Var = (z58) this.c;
        z58Var.K(min);
        md3Var.d(z58Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (z58Var.a() >= 4) {
            if (ln4.b(z58Var.b, z58Var.a) != 442) {
                z58Var.O(1);
            } else {
                z58Var.O(4);
                long c = a69.c(z58Var);
                if (c != -9223372036854775807L) {
                    long b = ((i1c) this.b).b(c);
                    if (b > j) {
                        return j3 == -9223372036854775807L ? new wj0(b, -1, j2) : new wj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    long j4 = b + 100000;
                    int i3 = z58Var.b;
                    if (j4 > j) {
                        return new wj0(-9223372036854775807L, 0, j2 + i3);
                    }
                    i2 = i3;
                    j3 = b;
                }
                int i4 = z58Var.c;
                if (z58Var.a() >= 10) {
                    z58Var.O(9);
                    int A = z58Var.A() & 7;
                    if (z58Var.a() >= A) {
                        z58Var.O(A);
                        if (z58Var.a() >= 4) {
                            if (ln4.b(z58Var.b, z58Var.a) == 443) {
                                z58Var.O(4);
                                int H = z58Var.H();
                                if (z58Var.a() < H) {
                                    z58Var.N(i4);
                                } else {
                                    z58Var.O(H);
                                }
                            }
                            while (true) {
                                if (z58Var.a() < 4) {
                                    break;
                                }
                                int b2 = ln4.b(z58Var.b, z58Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                z58Var.O(4);
                                if (z58Var.a() < 2) {
                                    z58Var.N(i4);
                                    break;
                                }
                                z58Var.N(Math.min(z58Var.c, z58Var.b + z58Var.H()));
                            }
                        } else {
                            z58Var.N(i4);
                        }
                    } else {
                        z58Var.N(i4);
                    }
                } else {
                    z58Var.N(i4);
                }
                i = z58Var.b;
            }
        }
        return j3 != -9223372036854775807L ? new wj0(j3, -2, j2 + i) : wj0.d;
    }

    @Override // xj0
    public final void c() {
        z58 z58Var = (z58) this.c;
        byte[] bArr = wkc.b;
        z58Var.L(bArr.length, bArr);
    }

    public final void d(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(j07.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final void f(int i, int i2, int i3) {
        a11[] a11VarArr = (a11[]) this.b;
        a11 a11Var = new a11();
        a11Var.e = null;
        a11VarArr[i] = a11Var;
        a11Var.c = i2;
        a11Var.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            a11Var.a = j;
            a11Var.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        f(i4, i2, i5);
        int i6 = i4 + 1;
        f(i6, i2 + i5, i3 - i5);
        a11 a11Var2 = a11VarArr[i];
        a11 a11Var3 = a11VarArr[i4];
        a11Var3.getClass();
        a11 a11Var4 = a11VarArr[i6];
        a11Var4.getClass();
        a11Var2.getClass();
        a11Var2.a = Math.max(a11Var3.a, a11Var4.a);
        a11VarArr[i].b = Math.min(a11VarArr[i4].b, a11VarArr[i6].b);
    }

    public final void g(a11 a11Var, int i) {
        a11Var.e = Integer.valueOf(i);
        int i2 = a11Var.c;
        long j = i;
        a11Var.a = j;
        a11Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    @Override // f59
    public final Object get() {
        switch (this.a) {
            case 10:
                return new yl7((Context) ((u9) this.b).a, (j37) ((j43) this.c).get());
            case 24:
                return new fi9((qs) ((e59) this.b).get(), (tz2) ((bw5) this.c).a);
            case 26:
                yje yjeVar = new yje();
                egf egfVar = new egf((byte) 28);
                Object obj = ((dk9) this.b).get();
                f59 f59Var = (f59) this.c;
                return new a0a(yjeVar, egfVar, ab0.f, (e2a) obj, f59Var);
            default:
                return new bja((aka) ((e59) this.b).get(), (aka) ((e59) this.c).get());
        }
    }

    public final void h(qs4 qs4Var, boolean z) {
        qs4 qs4Var2 = ((ut4) this.b).y;
        if (qs4Var2 != null) {
            qs4Var2.p().o.h(qs4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ffc.d();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void i(qs4 qs4Var, boolean z) {
        ut4 ut4Var = (ut4) this.b;
        Context context = ut4Var.w.b;
        qs4 qs4Var2 = ut4Var.y;
        if (qs4Var2 != null) {
            qs4Var2.p().o.i(qs4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ffc.d();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void j(qs4 qs4Var, boolean z) {
        qs4 qs4Var2 = ((ut4) this.b).y;
        if (qs4Var2 != null) {
            qs4Var2.p().o.j(qs4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ffc.d();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void k(qs4 qs4Var, boolean z) {
        qs4 qs4Var2 = ((ut4) this.b).y;
        if (qs4Var2 != null) {
            qs4Var2.p().o.k(qs4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ffc.d();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void l(qs4 qs4Var, boolean z) {
        qs4 qs4Var2 = ((ut4) this.b).y;
        if (qs4Var2 != null) {
            qs4Var2.p().o.l(qs4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ffc.d();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // ri9
    public final void m() {
        ((th8) this.b).run();
    }

    public final void n(qs4 qs4Var, boolean z) {
        qs4 qs4Var2 = ((ut4) this.b).y;
        if (qs4Var2 != null) {
            qs4Var2.p().o.n(qs4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ffc.d();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void o(qs4 qs4Var, boolean z) {
        ut4 ut4Var = (ut4) this.b;
        Context context = ut4Var.w.b;
        qs4 qs4Var2 = ut4Var.y;
        if (qs4Var2 != null) {
            qs4Var2.p().o.o(qs4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ffc.d();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void p(qs4 qs4Var, boolean z) {
        qs4 qs4Var2 = ((ut4) this.b).y;
        if (qs4Var2 != null) {
            qs4Var2.p().o.p(qs4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ffc.d();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void q(qs4 qs4Var, boolean z) {
        qs4 qs4Var2 = ((ut4) this.b).y;
        if (qs4Var2 != null) {
            qs4Var2.p().o.q(qs4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ffc.d();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void r(qs4 qs4Var, Bundle bundle, boolean z) {
        qs4 qs4Var2 = ((ut4) this.b).y;
        if (qs4Var2 != null) {
            qs4Var2.p().o.r(qs4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ffc.d();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // ri9
    public final void t() {
        wb wbVar = ((ek8) this.c).x0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 13:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // ri9
    public final void u() {
        ek8 ek8Var = (ek8) this.c;
        if (ek8Var.K0) {
            ek8Var.K0 = false;
        } else {
            ek8Var.T0.b(1);
            ek8Var.s((e21) e21.a.get(0));
        }
    }

    public final void v(qs4 qs4Var, boolean z) {
        qs4 qs4Var2 = ((ut4) this.b).y;
        if (qs4Var2 != null) {
            qs4Var2.p().o.v(qs4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ffc.d();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void w(qs4 qs4Var, boolean z) {
        qs4 qs4Var2 = ((ut4) this.b).y;
        if (qs4Var2 != null) {
            qs4Var2.p().o.w(qs4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ffc.d();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // ri9
    public final boolean y() {
        ek8 ek8Var = (ek8) this.c;
        boolean z = ek8Var.s0 == null;
        if (!z) {
            ek8Var.n0(null, true);
        }
        return z;
    }

    public final void z(qs4 qs4Var, boolean z) {
        qs4 qs4Var2 = ((ut4) this.b).y;
        if (qs4Var2 != null) {
            qs4Var2.p().o.z(qs4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ffc.d();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // s0c
    public final void T1() {
    }

    @Override // s0c
    public final void U() {
    }

    @Override // s0c
    public final void F1(float f) {
    }

    @Override // s0c
    public final void I0(float f) {
    }

    @Override // s0c
    public final void Q1(float f) {
    }

    @Override // s0c
    public final void a2(float f) {
    }

    @Override // s0c
    public final void b1(long j) {
    }

    @Override // s0c
    public final void e(int i) {
    }

    @Override // s0c
    public final void f1(boolean z) {
    }

    @Override // s0c
    public final void h2(long j) {
    }

    @Override // s0c
    public final void m0(float f) {
    }

    @Override // s0c
    public final void r1(float f) {
    }

    @Override // s0c
    public final void s(float f) {
    }

    @Override // s0c
    public final void v0(boolean z) {
    }

    @Override // s0c
    public final void x(float f) {
    }

    @Override // s0c
    public final void B(long j, boolean z) {
    }

    @Override // s0c
    public final void C0(float f, int i) {
    }

    @Override // s0c
    public final void P1(float f, int i) {
    }

    @Override // s0c
    public final void c2(int i, long j) {
    }

    @Override // s0c
    public final void q1(float f, int i) {
    }

    public /* synthetic */ kt4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ kt4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ kt4(Object obj) {
        this.a = (byte) 13;
        this.c = obj;
        this.b = new ArrayList();
    }

    public kt4(wje wjeVar) {
        this.a = (byte) 1;
        o5f.h(wjeVar);
        this.b = wjeVar;
    }

    public kt4(long[] jArr) {
        this.a = (byte) 27;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new a11[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            f(1, 0, jArr.length);
        }
    }

    public kt4(ut4 ut4Var) {
        this.a = (byte) 0;
        this.b = ut4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public kt4(ExecutorService executorService) {
        this.a = (byte) 25;
        this.c = new ot(0);
        this.b = executorService;
    }

    public kt4(i1c i1cVar) {
        this.a = (byte) 20;
        this.b = i1cVar;
        this.c = new z58();
    }

    public kt4(m38 m38Var) {
        this.a = (byte) 14;
        this.b = m38Var;
    }

    public kt4(kl8 kl8Var) {
        this.a = (byte) 17;
        this.c = kl8Var;
        this.b = new mk8(this, (byte) 5);
    }

    public kt4(byte b) {
        this.a = b;
        switch (b) {
            case 23:
                this.c = new HashMap();
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    public /* synthetic */ kt4(byte b, boolean z) {
        this.a = b;
    }

    public kt4(int i, int i2) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public kt4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 7;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new tu6(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        jh6.j("sessionToken must not be null");
        throw null;
    }

    public kt4(int i, int i2, int i3) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public kt4(mh9 mh9Var, int[] iArr) {
        this.a = (byte) 12;
        this.b = cu5.q(mh9Var);
        this.c = iArr;
    }
}
