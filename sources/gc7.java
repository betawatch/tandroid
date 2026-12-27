// default package

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gc7 extends Binder implements IInterface {
    public final WeakReference a;
    public final fa7 b;
    public final CopyOnWriteArraySet c;
    public tp9 d;
    public zp9 e;
    public int f;
    public i06 i;
    public i06 j;
    public int k;
    public nud l;
    public fc7 m;
    public ec7 n;

    public gc7(ma7 ma7Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(ma7Var);
        this.b = new fa7(ma7Var);
        this.c = new CopyOnWriteArraySet();
        tp9 tp9Var = tp9.r;
        this.d = tp9Var;
        this.e = zp9.h;
        this.i = tp9Var;
        this.j = tp9Var;
        this.k = 0;
    }

    public static void W(ma7 ma7Var, l97 l97Var, int i, vra vraVar) {
        try {
            k97 k97Var = l97Var.e;
            k97Var.getClass();
            k97Var.h(i, vraVar);
            ma7Var.c.a(true, true);
        } catch (RemoteException e) {
            flf.h("MediaSessionStub", "Failed to send result to controller " + l97Var, e);
        }
    }

    public static as6 X(ey2 ey2Var) {
        return new as6(new as6(ey2Var, (byte) 11), (byte) 10);
    }

    public static vk6 e(ma7 ma7Var, l97 l97Var, int i, dc7 dc7Var, ey2 ey2Var) {
        if (ma7Var.i()) {
            return g06.b;
        }
        vk6 vk6Var = (vk6) dc7Var.m(ma7Var, l97Var, i);
        wsa wsaVar = new wsa();
        vk6Var.b(new cb7(ma7Var, wsaVar, ey2Var, vk6Var, (byte) 3), bv3.a);
        return wsaVar;
    }

    public final void P(gw5 gw5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        wqa wqaVar;
        Bundle p = ufe.p(bundle2);
        if (gw5Var == null || bundle == null || p == null) {
            return;
        }
        try {
            int i2 = bundle.getInt(wqa.h, 0);
            if (i2 != 0) {
                wqaVar = new wqa(i2);
            } else {
                String string = bundle.getString(wqa.i);
                string.getClass();
                Bundle p2 = ufe.p(bundle.getBundle(wqa.j));
                if (p2 == null) {
                    p2 = Bundle.EMPTY;
                }
                wqaVar = new wqa(string, p2);
            }
            if (!lr2.i(wqaVar.b)) {
                d(gw5Var, i, wqaVar, 0, new vb7(new no6(z, wqaVar, p), (byte) 1));
                return;
            }
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                ma7 ma7Var = (ma7) this.a.get();
                if (ma7Var != null && !ma7Var.i()) {
                    R(new og((Object) this, (Object) gw5Var.asBinder(), (Object) wqaVar, (Object) ma7Var, i, (Object) gw5Var, (byte) 7));
                }
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        } catch (RuntimeException e) {
            flf.h("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    public final void Q(l97 l97Var, int i) {
        S(l97Var, i, 1, X(new rt6(this, l97Var, (byte) 10)));
    }

    public final void R(Runnable runnable) {
        ma7 ma7Var = (ma7) this.a.get();
        if (ma7Var != null) {
            ufe.c0(ma7Var.l, runnable);
        }
    }

    public final void S(final l97 l97Var, final int i, int i2, final dc7 dc7Var) {
        WeakReference weakReference = this.a;
        ma7 ma7Var = (ma7) weakReference.get();
        if (ma7Var != null) {
            v2h.q(Looper.myLooper() == ma7Var.l.getLooper());
        }
        final ma7 ma7Var2 = (ma7) weakReference.get();
        if (ma7Var2 == null || ma7Var2.i()) {
            return;
        }
        fa7 fa7Var = this.b;
        if (fa7Var.a0(l97Var)) {
            if (!fa7Var.c0(l97Var, i2)) {
                W(ma7Var2, l97Var, i, new vra(-4));
                return;
            }
            hoh hohVar = ma7Var2.e;
            ma7Var2.q(l97Var);
            hohVar.getClass();
            if (i2 != 27) {
                fa7Var.i(l97Var, i2, new jx2() { // from class: xb7
                    @Override // jx2
                    public final vk6 run() {
                        return (vk6) dc7.this.m(ma7Var2, l97Var, i);
                    }
                });
            } else {
                dc7Var.m(ma7Var2, l97Var, i);
                fa7Var.i(l97Var, i2, new wb7());
            }
        }
    }

    public final void T() {
        this.a.clear();
        fa7 fa7Var = this.b;
        ((WeakReference) fa7Var.d).clear();
        r06 K = fa7Var.K();
        int size = K.size();
        int i = 0;
        while (i < size) {
            Object obj = K.get(i);
            i++;
            l97 l97Var = (l97) obj;
            fa7Var.k0(l97Var);
            k97 k97Var = l97Var.e;
            if (k97Var != null) {
                k97Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            k97 k97Var2 = ((l97) it.next()).e;
            if (k97Var2 != null) {
                k97Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(yv8 yv8Var, HashMap hashMap) {
        String str;
        Object obj = yv8Var.d;
        if (obj == null || hashMap.containsKey(obj) || (str = (String) this.j.get(obj)) == null) {
            return;
        }
        hashMap.put(obj, str);
    }

    public final void V(yv8 yv8Var, HashMap hashMap) {
        String str;
        Object obj = yv8Var.a;
        if (obj == null || hashMap.containsKey(obj) || (str = (String) this.i.get(obj)) == null) {
            return;
        }
        hashMap.put(obj, str);
    }

    public final void Y(gw5 gw5Var, int i, Bundle bundle, boolean z) {
        if (gw5Var == null || bundle == null) {
            return;
        }
        b(gw5Var, i, 31, new vb7(new rt6(new m71((byte) 9, bundle, z), new sb7((byte) 15), (byte) 8), (byte) 1));
    }

    public final void Z(gw5 gw5Var, int i, IBinder iBinder, boolean z) {
        if (gw5Var == null || iBinder == null) {
            return;
        }
        b(gw5Var, i, 20, new vb7(new rt6(new m71((byte) 11, iBinder, z), new sb7((byte) 15), (byte) 8), (byte) 1));
    }

    public final yv8 a(yv8 yv8Var) {
        Object obj;
        Object obj2 = yv8Var.a;
        if (obj2 == null) {
            obj2 = null;
            obj = null;
        } else {
            String str = (String) this.i.get(obj2);
            if (str != null) {
                obj2 = str;
            }
            obj = null;
        }
        int i = yv8Var.b;
        Object obj3 = obj;
        x57 x57Var = yv8Var.c;
        Object obj4 = yv8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new yv8(obj2, i, x57Var, obj3, yv8Var.e, yv8Var.f, yv8Var.g, yv8Var.h, yv8Var.i);
    }

    public final gw8 a0(gw8 gw8Var) {
        fc7 fc7Var;
        r4e r4eVar;
        boolean z;
        nud nudVar = gw8Var.j;
        yv8 yv8Var = gw8Var.d;
        yv8 yv8Var2 = gw8Var.e;
        sra sraVar = gw8Var.c;
        if (nudVar.p()) {
            return gw8Var;
        }
        if (!Objects.equals(this.l, nudVar) || (fc7Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            mud mudVar = new mud();
            for (int i = 0; i < nudVar.o(); i++) {
                nudVar.n(i, mudVar);
                Object obj = mudVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(mudVar.a);
                    Object obj2 = mudVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = ufe.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            kud kudVar = new kud();
            for (int i3 = 0; i3 < nudVar.h(); i3++) {
                nudVar.f(i3, kudVar, true);
                Object obj3 = kudVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(kudVar.b);
                    Object obj4 = kudVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = ufe.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = kudVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(kudVar.a);
                    Object obj6 = kudVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = ufe.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(sraVar.a, hashMap);
            V(yv8Var, hashMap);
            V(yv8Var2, hashMap);
            U(sraVar.a, hashMap2);
            U(yv8Var, hashMap2);
            U(yv8Var2, hashMap2);
            this.i = i06.j(hashMap);
            this.j = i06.j(hashMap2);
            this.l = nudVar;
            fc7Var = new fc7(nudVar, this.i, this.j);
            this.m = fc7Var;
        }
        sra sraVar2 = new sra(a(sraVar.a), sraVar.b, sraVar.c, sraVar.d, sraVar.e, sraVar.f, sraVar.g, sraVar.h, sraVar.i, sraVar.j);
        yv8 a = a(yv8Var);
        yv8 a2 = a(yv8Var2);
        bd4 bd4Var = gw8Var.a;
        int i6 = gw8Var.b;
        int i7 = gw8Var.f;
        jv8 jv8Var = gw8Var.g;
        int i8 = gw8Var.h;
        boolean z2 = gw8Var.i;
        int i9 = gw8Var.k;
        cle cleVar = gw8Var.l;
        f67 f67Var = gw8Var.m;
        float f = gw8Var.n;
        float f2 = gw8Var.o;
        int i10 = gw8Var.p;
        c20 c20Var = gw8Var.q;
        f93 f93Var = gw8Var.r;
        dl3 dl3Var = gw8Var.s;
        int i11 = gw8Var.t;
        boolean z3 = gw8Var.u;
        boolean z4 = gw8Var.v;
        int i12 = gw8Var.w;
        boolean z5 = gw8Var.x;
        boolean z6 = gw8Var.y;
        int i13 = gw8Var.z;
        int i14 = gw8Var.A;
        f67 f67Var2 = gw8Var.B;
        long j = gw8Var.C;
        long j2 = gw8Var.D;
        long j3 = gw8Var.E;
        u4e u4eVar = gw8Var.F;
        r4e r4eVar2 = gw8Var.G;
        if (fc7Var.p()) {
            r4eVar = r4eVar2;
        } else {
            r4eVar = r4eVar2;
            if (sraVar2.a.b >= fc7Var.e.o()) {
                z = false;
                v2h.q(z);
                return new gw8(bd4Var, i6, sraVar2, a, a2, i7, jv8Var, i8, z2, cleVar, fc7Var, i9, f67Var, f, f2, c20Var, i10, f93Var, dl3Var, i11, z3, z4, i12, i13, i14, z5, z6, f67Var2, j, j2, j3, u4eVar, r4eVar);
            }
        }
        z = true;
        v2h.q(z);
        return new gw8(bd4Var, i6, sraVar2, a, a2, i7, jv8Var, i8, z2, cleVar, fc7Var, i9, f67Var, f, f2, c20Var, i10, f93Var, dl3Var, i11, z3, z4, i12, i13, i14, z5, z6, f67Var2, j, j2, j3, u4eVar, r4eVar);
    }

    public final void b(gw5 gw5Var, int i, int i2, dc7 dc7Var) {
        c(gw5Var, i, new kd4(this, i2, dc7Var));
    }

    public final gw8 b0(gw8 gw8Var) {
        r06 r06Var = gw8Var.F.a;
        h06 h06Var = new h06(4);
        jr jrVar = new jr(4);
        for (int i = 0; i < r06Var.size(); i++) {
            i4e i4eVar = ((t4e) r06Var.get(i)).b;
            String str = i4eVar.b;
            String str2 = (String) this.d.get(i4eVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = ufe.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            h06Var.F(i4eVar, str2);
            jrVar.x(str, str2);
        }
        this.d = h06Var.E();
        this.e = jrVar.e(false);
        p06 p = r06.p();
        for (int i3 = 0; i3 < r06Var.size(); i3++) {
            t4e t4eVar = (t4e) r06Var.get(i3);
            p.c(new t4e(c0(t4eVar.b), t4eVar.c, t4eVar.d, t4eVar.e));
        }
        gw8 a = gw8Var.a(new u4e(p.g()));
        r4e r4eVar = a.G;
        if (r4eVar.H.isEmpty()) {
            return a;
        }
        q4e c = r4eVar.a().c();
        xce it = r4eVar.H.values().iterator();
        while (it.hasNext()) {
            o4e o4eVar = (o4e) it.next();
            c.a(new o4e(c0(o4eVar.a), o4eVar.b));
        }
        return a.d(c.b());
    }

    public final void c(gw5 gw5Var, int i, cc7 cc7Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            ma7 ma7Var = (ma7) this.a.get();
            if (ma7Var != null && !ma7Var.i()) {
                R(new ug6((Object) this, (Object) gw5Var.asBinder(), (Object) cc7Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final i4e c0(i4e i4eVar) {
        String str = (String) this.d.get(i4eVar);
        if (str == null) {
            str = i4eVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = i4eVar.a;
            bx4[] bx4VarArr = i4eVar.d;
            if (i >= i2) {
                return new i4e(str, bx4VarArr);
            }
            if (bx4VarArr[i].n != null) {
                bx4[] bx4VarArr2 = new bx4[i2];
                for (int i3 = 0; i3 < i4eVar.a; i3++) {
                    bx4 bx4Var = bx4VarArr[i3];
                    String str2 = bx4Var.n;
                    String str3 = str2 != null ? (String) this.e.get(str2) : null;
                    if (str3 != null) {
                        ax4 a = bx4Var.a();
                        a.m = str3;
                        bx4VarArr2[i3] = new bx4(a);
                    } else {
                        bx4VarArr2[i3] = bx4Var;
                    }
                }
                return new i4e(str, bx4VarArr2);
            }
            i++;
        }
    }

    public final void d(gw5 gw5Var, final int i, final wqa wqaVar, final int i2, final dc7 dc7Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final ma7 ma7Var = (ma7) this.a.get();
            if (ma7Var != null && !ma7Var.i()) {
                final IBinder asBinder = gw5Var.asBinder();
                R(new Runnable() { // from class: ub7
                    @Override // java.lang.Runnable
                    public final void run() {
                        fa7 fa7Var = gc7.this.b;
                        l97 L = fa7Var.L(asBinder);
                        if (L == null || !fa7Var.a0(L)) {
                            return;
                        }
                        wqa wqaVar2 = wqaVar;
                        ma7 ma7Var2 = ma7Var;
                        int i3 = i;
                        if (wqaVar2 != null) {
                            if (!fa7Var.e0(L, wqaVar2)) {
                                gc7.W(ma7Var2, L, i3, new vra(-4));
                                return;
                            }
                        } else if (!fa7Var.d0(L, i2)) {
                            gc7.W(ma7Var2, L, i3, new vra(-4));
                            return;
                        }
                        dc7Var.m(ma7Var2, L, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(l97 l97Var, kw8 kw8Var, int i) {
        if (kw8Var.m0(17)) {
            fa7 fa7Var = this.b;
            if (!fa7Var.c0(l97Var, 17) && fa7Var.c0(l97Var, 16)) {
                return kw8Var.l0() + i;
            }
        }
        return i;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        gw5 gw5Var;
        Bundle bundle;
        boolean z;
        final byte b = 1;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        final byte b2 = 6;
        final byte b3 = 5;
        byte b4 = 9;
        byte b5 = 10;
        final byte b6 = 2;
        switch (i) {
            case 3002:
                gw5 a = w17.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new tc(readFloat, (byte) 4)));
                }
                return true;
            case 3003:
                gw5 a2 = w17.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new uf(readInt3, b5)));
                    return true;
                }
                return true;
            case 3004:
                gw5 a3 = w17.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new no6((byte) 27)));
                    return true;
                }
                return true;
            case 3005:
                gw5 a4 = w17.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new sb7((byte) 1)));
                    return true;
                }
                return true;
            case 3006:
                gw5 a5 = w17.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                r10 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new jd4((byte) 4, r10)));
                    return true;
                }
                return true;
            case 3007:
                Y(w17.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) mvg.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                gw5 a6 = w17.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new vb7(new rt6(new d32(bundle2, readLong, b4), new sb7((byte) 15), (byte) 8), b));
                    return true;
                }
                return true;
            case 3009:
                Y(w17.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) mvg.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(w17.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(w17.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                gw5 a7 = w17.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new vb7(new rt6(new fh((Object) readStrongBinder, readInt9, readLong2, (byte) 5), new sb7((byte) 15), (byte) 8), b));
                    return true;
                }
                return true;
            case 3013:
                gw5 a8 = w17.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new jd4((byte) 3, z2)));
                    return true;
                }
                return true;
            case 3014:
                gw5 a9 = w17.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        vra a10 = vra.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            ma7 ma7Var = (ma7) this.a.get();
                            if (ma7Var != null && !ma7Var.i()) {
                                R(new ug6((Object) this, (Object) a9.asBinder(), readInt11, (Object) a10, (byte) 4));
                            }
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                    }
                }
                return true;
            case 3015:
                gw5 a11 = w17.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                ma7 ma7Var2 = (ma7) weakReference.get();
                if (a11 == null || bundle4 == null || ma7Var2 == null) {
                    f5h.a(a11);
                } else {
                    try {
                        Context context = ma7Var2.f;
                        lx2 a12 = lx2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            flf.g("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            f5h.a(a11);
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            fb7 fb7Var = new fb7(str, callingPid, callingUid);
                            boolean Q = h3a.M(context).Q(fb7Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            l97 l97Var = new l97(fb7Var, i3, i4, Q, new zb7(a11, i4), a12.e);
                            ma7 ma7Var3 = (ma7) weakReference.get();
                            if (ma7Var3 == null || ma7Var3.i()) {
                                f5h.a(a11);
                            } else {
                                this.c.add(l97Var);
                                ufe.c0(ma7Var3.l, new cb7(this, ma7Var3, l97Var, a11, (byte) 2));
                            }
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                    }
                }
                return true;
            case 3016:
                gw5 a13 = w17.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) mvg.a(parcel, creator), (Bundle) mvg.a(parcel, creator), false);
                return true;
            case 3017:
                gw5 a14 = w17.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new uf(readInt14, b4)));
                    return true;
                }
                return true;
            case 3018:
                gw5 a15 = w17.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new jd4(b3, z3)));
                    return true;
                }
                return true;
            case 3019:
                gw5 a16 = w17.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new as6(new ob7(this, readInt17, (byte) 4), b5));
                    return true;
                }
                return true;
            case 3020:
                gw5 a17 = w17.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new as6(new lb7(this, readInt19, readInt20), b5));
                    return true;
                }
                return true;
            case 3021:
                gw5 a18 = w17.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new sb7((byte) 10)));
                    return true;
                }
                return true;
            case 3022:
                gw5 a19 = w17.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new ho0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                return true;
            case 3023:
                gw5 a20 = w17.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new ey2() { // from class: rb7
                        @Override // ey2
                        public final void accept(Object obj) {
                            ((kw8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                return true;
            case 3024:
                gw5 a21 = w17.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new cc7(this) { // from class: pb7
                        public final /* synthetic */ gc7 b;

                        {
                            this.b = this;
                        }

                        @Override // cc7
                        public final void a(l97 l97Var2, int i5) {
                            byte b7 = b;
                            gc7 gc7Var = this.b;
                            switch (b7) {
                                case 0:
                                    gc7Var.S(l97Var2, i5, 11, gc7.X(new sb7((byte) 13)));
                                    break;
                                case 1:
                                    gc7Var.Q(l97Var2, i5);
                                    break;
                                case 2:
                                    gc7Var.S(l97Var2, i5, 3, gc7.X(new sb7((byte) 18)));
                                    break;
                                case 3:
                                    gc7Var.S(l97Var2, i5, 12, gc7.X(new sb7((byte) 16)));
                                    break;
                                case 4:
                                    gc7Var.S(l97Var2, i5, 1, gc7.X(new sb7((byte) 12)));
                                    break;
                                case 5:
                                    gc7Var.S(l97Var2, i5, 9, gc7.X(new sb7((byte) 17)));
                                    break;
                                default:
                                    gc7Var.S(l97Var2, i5, 7, gc7.X(new sb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3025:
                gw5 a22 = w17.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    final byte b7 = 4;
                    c(a22, readInt30, new cc7(this) { // from class: pb7
                        public final /* synthetic */ gc7 b;

                        {
                            this.b = this;
                        }

                        @Override // cc7
                        public final void a(l97 l97Var2, int i5) {
                            byte b72 = b7;
                            gc7 gc7Var = this.b;
                            switch (b72) {
                                case 0:
                                    gc7Var.S(l97Var2, i5, 11, gc7.X(new sb7((byte) 13)));
                                    break;
                                case 1:
                                    gc7Var.Q(l97Var2, i5);
                                    break;
                                case 2:
                                    gc7Var.S(l97Var2, i5, 3, gc7.X(new sb7((byte) 18)));
                                    break;
                                case 3:
                                    gc7Var.S(l97Var2, i5, 12, gc7.X(new sb7((byte) 16)));
                                    break;
                                case 4:
                                    gc7Var.S(l97Var2, i5, 1, gc7.X(new sb7((byte) 12)));
                                    break;
                                case 5:
                                    gc7Var.S(l97Var2, i5, 9, gc7.X(new sb7((byte) 17)));
                                    break;
                                default:
                                    gc7Var.S(l97Var2, i5, 7, gc7.X(new sb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3026:
                gw5 a23 = w17.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new sb7((byte) 8)));
                    return true;
                }
                return true;
            case 3027:
                gw5 a24 = w17.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new as6(new jv8(bundle5.getFloat(jv8.e, 1.0f), bundle5.getFloat(jv8.f, 1.0f)), b4)));
                    } catch (RuntimeException e3) {
                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                    }
                }
                return true;
            case 3028:
                gw5 a25 = w17.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new tc(readFloat2, (byte) 3)));
                    return true;
                }
                return true;
            case 3029:
                gw5 a26 = w17.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new vb7(new rt6(new dc7() { // from class: qb7
                        @Override // dc7
                        public final Object m(ma7 ma7Var4, l97 l97Var2, int i5) {
                            byte b8 = b6;
                            Bundle bundle7 = bundle6;
                            switch (b8) {
                                case 0:
                                    try {
                                        return ma7Var4.k(l97Var2, r06.u(x57.a(l97Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return wtg.b(e4);
                                    }
                                case 1:
                                    try {
                                        return ma7Var4.k(l97Var2, r06.u(x57.a(l97Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return wtg.b(e5);
                                    }
                                case 2:
                                    try {
                                        return ma7Var4.k(l97Var2, r06.u(x57.a(l97Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return wtg.b(e6);
                                    }
                                default:
                                    try {
                                        f67 b9 = f67.b(l97Var2.c, bundle7);
                                        ma7Var4.t();
                                        ma7Var4.t.j0(b9);
                                        return wtg.c(new vra(0));
                                    } catch (RuntimeException e7) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return wtg.b(e7);
                                    }
                            }
                        }
                    }, new sb7((byte) 3), b4), b));
                    return true;
                }
                return true;
            case 3030:
                gw5 a27 = w17.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    final byte b8 = r10 ? (byte) 1 : (byte) 0;
                    b(a27, readInt35, 20, new vb7(new rt6(new dc7() { // from class: qb7
                        @Override // dc7
                        public final Object m(ma7 ma7Var4, l97 l97Var2, int i5) {
                            byte b82 = b8;
                            Bundle bundle72 = bundle7;
                            switch (b82) {
                                case 0:
                                    try {
                                        return ma7Var4.k(l97Var2, r06.u(x57.a(l97Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return wtg.b(e4);
                                    }
                                case 1:
                                    try {
                                        return ma7Var4.k(l97Var2, r06.u(x57.a(l97Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return wtg.b(e5);
                                    }
                                case 2:
                                    try {
                                        return ma7Var4.k(l97Var2, r06.u(x57.a(l97Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return wtg.b(e6);
                                    }
                                default:
                                    try {
                                        f67 b9 = f67.b(l97Var2.c, bundle72);
                                        ma7Var4.t();
                                        ma7Var4.t.j0(b9);
                                        return wtg.c(new vra(0));
                                    } catch (RuntimeException e7) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return wtg.b(e7);
                                    }
                            }
                        }
                    }, new ob7(this, readInt36, (byte) 1), b4), b));
                    return true;
                }
                return true;
            case 3031:
                gw5 a28 = w17.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new vb7(new rt6(new dc7() { // from class: nb7
                        @Override // dc7
                        public final Object m(ma7 ma7Var4, l97 l97Var2, int i5) {
                            byte b9 = b6;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b9) {
                                case 0:
                                    try {
                                        r06 a29 = y51.a(iBinder);
                                        p06 p = r06.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(x57.a(l97Var2.c, bundle8));
                                            i6++;
                                        }
                                        return ma7Var4.k(l97Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return wtg.b(e4);
                                    }
                                case 1:
                                    try {
                                        r06 a30 = y51.a(iBinder);
                                        p06 p2 = r06.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(x57.a(l97Var2.c, bundle9));
                                            i6++;
                                        }
                                        return ma7Var4.k(l97Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return wtg.b(e5);
                                    }
                                default:
                                    try {
                                        r06 a31 = y51.a(iBinder);
                                        p06 p3 = r06.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(x57.a(l97Var2.c, bundle10));
                                            i6++;
                                        }
                                        return ma7Var4.k(l97Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return wtg.b(e6);
                                    }
                            }
                        }
                    }, new sb7((byte) 2), b4), b));
                    return true;
                }
                return true;
            case 3032:
                gw5 a29 = w17.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new vb7(new rt6(new dc7() { // from class: nb7
                        @Override // dc7
                        public final Object m(ma7 ma7Var4, l97 l97Var2, int i5) {
                            byte b9 = b;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b9) {
                                case 0:
                                    try {
                                        r06 a292 = y51.a(iBinder);
                                        p06 p = r06.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(x57.a(l97Var2.c, bundle8));
                                            i6++;
                                        }
                                        return ma7Var4.k(l97Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return wtg.b(e4);
                                    }
                                case 1:
                                    try {
                                        r06 a30 = y51.a(iBinder);
                                        p06 p2 = r06.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(x57.a(l97Var2.c, bundle9));
                                            i6++;
                                        }
                                        return ma7Var4.k(l97Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return wtg.b(e5);
                                    }
                                default:
                                    try {
                                        r06 a31 = y51.a(iBinder);
                                        p06 p3 = r06.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(x57.a(l97Var2.c, bundle10));
                                            i6++;
                                        }
                                        return ma7Var4.k(l97Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return wtg.b(e6);
                                    }
                            }
                        }
                    }, new ob7(this, readInt39, (byte) 3), b4), b));
                    return true;
                }
                return true;
            case 3033:
                gw5 a30 = w17.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    final byte b9 = 3;
                    b(a30, readInt40, 19, new vb7(new dc7() { // from class: qb7
                        @Override // dc7
                        public final Object m(ma7 ma7Var4, l97 l97Var2, int i5) {
                            byte b82 = b9;
                            Bundle bundle72 = bundle8;
                            switch (b82) {
                                case 0:
                                    try {
                                        return ma7Var4.k(l97Var2, r06.u(x57.a(l97Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return wtg.b(e4);
                                    }
                                case 1:
                                    try {
                                        return ma7Var4.k(l97Var2, r06.u(x57.a(l97Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return wtg.b(e5);
                                    }
                                case 2:
                                    try {
                                        return ma7Var4.k(l97Var2, r06.u(x57.a(l97Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return wtg.b(e6);
                                    }
                                default:
                                    try {
                                        f67 b92 = f67.b(l97Var2.c, bundle72);
                                        ma7Var4.t();
                                        ma7Var4.t.j0(b92);
                                        return wtg.c(new vra(0));
                                    } catch (RuntimeException e7) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return wtg.b(e7);
                                    }
                            }
                        }
                    }, b));
                    return true;
                }
                return true;
            case 3034:
                gw5 a31 = w17.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new cc7(this) { // from class: pb7
                        public final /* synthetic */ gc7 b;

                        {
                            this.b = this;
                        }

                        @Override // cc7
                        public final void a(l97 l97Var2, int i5) {
                            byte b72 = b6;
                            gc7 gc7Var = this.b;
                            switch (b72) {
                                case 0:
                                    gc7Var.S(l97Var2, i5, 11, gc7.X(new sb7((byte) 13)));
                                    break;
                                case 1:
                                    gc7Var.Q(l97Var2, i5);
                                    break;
                                case 2:
                                    gc7Var.S(l97Var2, i5, 3, gc7.X(new sb7((byte) 18)));
                                    break;
                                case 3:
                                    gc7Var.S(l97Var2, i5, 12, gc7.X(new sb7((byte) 16)));
                                    break;
                                case 4:
                                    gc7Var.S(l97Var2, i5, 1, gc7.X(new sb7((byte) 12)));
                                    break;
                                case 5:
                                    gc7Var.S(l97Var2, i5, 9, gc7.X(new sb7((byte) 17)));
                                    break;
                                default:
                                    gc7Var.S(l97Var2, i5, 7, gc7.X(new sb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3035:
                gw5 a32 = w17.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        ma7 ma7Var4 = (ma7) this.a.get();
                        if (ma7Var4 != null && !ma7Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            final byte b10 = r10 ? (byte) 1 : (byte) 0;
                            R(new Runnable(this) { // from class: mb7
                                public final /* synthetic */ gc7 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b11 = b10;
                                    IBinder iBinder = asBinder;
                                    gc7 gc7Var = this.b;
                                    switch (b11) {
                                        case 0:
                                            fa7 fa7Var = gc7Var.b;
                                            fa7Var.L0();
                                            l97 L = fa7Var.L(iBinder);
                                            if (L != null) {
                                                fa7Var.k0(L);
                                                break;
                                            }
                                            break;
                                        default:
                                            fa7 fa7Var2 = gc7Var.b;
                                            l97 L2 = fa7Var2.L(iBinder);
                                            if (L2 != null) {
                                                fa7Var2.E(L2);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        return true;
                    } finally {
                    }
                }
                return true;
            case 3036:
                gw5 a33 = w17.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new sb7((byte) 7)));
                    return true;
                }
                return true;
            case 3037:
                gw5 a34 = w17.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new as6(new ob7(this, readInt44, (byte) 0), b5));
                    return true;
                }
                return true;
            case 3038:
                gw5 a35 = w17.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new y60(b, readLong3)));
                    return true;
                }
                return true;
            case 3039:
                gw5 a36 = w17.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new as6(new fh((Object) this, readInt47, readLong4, (byte) 4), b5));
                    return true;
                }
                return true;
            case 3040:
                gw5 a37 = w17.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    final byte b11 = r10 ? (byte) 1 : (byte) 0;
                    c(a37, readInt48, new cc7(this) { // from class: pb7
                        public final /* synthetic */ gc7 b;

                        {
                            this.b = this;
                        }

                        @Override // cc7
                        public final void a(l97 l97Var2, int i5) {
                            byte b72 = b11;
                            gc7 gc7Var = this.b;
                            switch (b72) {
                                case 0:
                                    gc7Var.S(l97Var2, i5, 11, gc7.X(new sb7((byte) 13)));
                                    break;
                                case 1:
                                    gc7Var.Q(l97Var2, i5);
                                    break;
                                case 2:
                                    gc7Var.S(l97Var2, i5, 3, gc7.X(new sb7((byte) 18)));
                                    break;
                                case 3:
                                    gc7Var.S(l97Var2, i5, 12, gc7.X(new sb7((byte) 16)));
                                    break;
                                case 4:
                                    gc7Var.S(l97Var2, i5, 1, gc7.X(new sb7((byte) 12)));
                                    break;
                                case 5:
                                    gc7Var.S(l97Var2, i5, 9, gc7.X(new sb7((byte) 17)));
                                    break;
                                default:
                                    gc7Var.S(l97Var2, i5, 7, gc7.X(new sb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3041:
                gw5 a38 = w17.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    final byte b12 = 3;
                    c(a38, readInt49, new cc7(this) { // from class: pb7
                        public final /* synthetic */ gc7 b;

                        {
                            this.b = this;
                        }

                        @Override // cc7
                        public final void a(l97 l97Var2, int i5) {
                            byte b72 = b12;
                            gc7 gc7Var = this.b;
                            switch (b72) {
                                case 0:
                                    gc7Var.S(l97Var2, i5, 11, gc7.X(new sb7((byte) 13)));
                                    break;
                                case 1:
                                    gc7Var.Q(l97Var2, i5);
                                    break;
                                case 2:
                                    gc7Var.S(l97Var2, i5, 3, gc7.X(new sb7((byte) 18)));
                                    break;
                                case 3:
                                    gc7Var.S(l97Var2, i5, 12, gc7.X(new sb7((byte) 16)));
                                    break;
                                case 4:
                                    gc7Var.S(l97Var2, i5, 1, gc7.X(new sb7((byte) 12)));
                                    break;
                                case 5:
                                    gc7Var.S(l97Var2, i5, 9, gc7.X(new sb7((byte) 17)));
                                    break;
                                default:
                                    gc7Var.S(l97Var2, i5, 7, gc7.X(new sb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3042:
                gw5 a39 = w17.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new no6((byte) 28)));
                    return true;
                }
                return true;
            case 3043:
                gw5 a40 = w17.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new no6((byte) 25)));
                    return true;
                }
                return true;
            case 3044:
                gw5 a41 = w17.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) mvg.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new rt6(this, surface, (byte) 7)));
                    return true;
                }
                return true;
            case 3045:
                gw5 a42 = w17.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        ma7 ma7Var5 = (ma7) this.a.get();
                        if (ma7Var5 != null && !ma7Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) { // from class: mb7
                                public final /* synthetic */ gc7 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b112 = b;
                                    IBinder iBinder = asBinder2;
                                    gc7 gc7Var = this.b;
                                    switch (b112) {
                                        case 0:
                                            fa7 fa7Var = gc7Var.b;
                                            fa7Var.L0();
                                            l97 L = fa7Var.L(iBinder);
                                            if (L != null) {
                                                fa7Var.k0(L);
                                                break;
                                            }
                                            break;
                                        default:
                                            fa7 fa7Var2 = gc7Var.b;
                                            l97 L2 = fa7Var2.L(iBinder);
                                            if (L2 != null) {
                                                fa7Var2.E(L2);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        return true;
                    } finally {
                    }
                }
                return true;
            case 3046:
                gw5 a43 = w17.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new cc7(this) { // from class: pb7
                        public final /* synthetic */ gc7 b;

                        {
                            this.b = this;
                        }

                        @Override // cc7
                        public final void a(l97 l97Var2, int i5) {
                            byte b72 = b2;
                            gc7 gc7Var = this.b;
                            switch (b72) {
                                case 0:
                                    gc7Var.S(l97Var2, i5, 11, gc7.X(new sb7((byte) 13)));
                                    break;
                                case 1:
                                    gc7Var.Q(l97Var2, i5);
                                    break;
                                case 2:
                                    gc7Var.S(l97Var2, i5, 3, gc7.X(new sb7((byte) 18)));
                                    break;
                                case 3:
                                    gc7Var.S(l97Var2, i5, 12, gc7.X(new sb7((byte) 16)));
                                    break;
                                case 4:
                                    gc7Var.S(l97Var2, i5, 1, gc7.X(new sb7((byte) 12)));
                                    break;
                                case 5:
                                    gc7Var.S(l97Var2, i5, 9, gc7.X(new sb7((byte) 17)));
                                    break;
                                default:
                                    gc7Var.S(l97Var2, i5, 7, gc7.X(new sb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3047:
                gw5 a44 = w17.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new cc7(this) { // from class: pb7
                        public final /* synthetic */ gc7 b;

                        {
                            this.b = this;
                        }

                        @Override // cc7
                        public final void a(l97 l97Var2, int i5) {
                            byte b72 = b3;
                            gc7 gc7Var = this.b;
                            switch (b72) {
                                case 0:
                                    gc7Var.S(l97Var2, i5, 11, gc7.X(new sb7((byte) 13)));
                                    break;
                                case 1:
                                    gc7Var.Q(l97Var2, i5);
                                    break;
                                case 2:
                                    gc7Var.S(l97Var2, i5, 3, gc7.X(new sb7((byte) 18)));
                                    break;
                                case 3:
                                    gc7Var.S(l97Var2, i5, 12, gc7.X(new sb7((byte) 16)));
                                    break;
                                case 4:
                                    gc7Var.S(l97Var2, i5, 1, gc7.X(new sb7((byte) 12)));
                                    break;
                                case 5:
                                    gc7Var.S(l97Var2, i5, 9, gc7.X(new sb7((byte) 17)));
                                    break;
                                default:
                                    gc7Var.S(l97Var2, i5, 7, gc7.X(new sb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3048:
                gw5 a45 = w17.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new rt6(this, r4e.b(bundle9), b2)));
                    } catch (RuntimeException e4) {
                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                    }
                }
                return true;
            case 3049:
                gw5 a46 = w17.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        flf.g("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new vb7(new sb7((byte) 0, ij9.a(bundle10), readString), b));
                        } catch (RuntimeException e5) {
                            flf.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                        }
                    }
                }
                return true;
            case 3050:
                gw5 a47 = w17.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new vb7(new sb7(ij9.a(bundle11), (byte) 19), b));
                    } catch (RuntimeException e6) {
                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                    }
                }
                return true;
            case 3051:
                gw5 a48 = w17.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new ho0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                return true;
            case 3052:
                gw5 a49 = w17.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new uf(readInt62, (byte) 8)));
                    return true;
                }
                return true;
            case 3053:
                gw5 a50 = w17.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new uf(readInt64, (byte) 7)));
                    return true;
                }
                return true;
            case 3054:
                gw5 a51 = w17.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z4 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new ey2() { // from class: tb7
                        @Override // ey2
                        public final void accept(Object obj) {
                            ((kw8) obj).G(readInt66, z4);
                        }
                    }));
                    return true;
                }
                return true;
            case 3055:
                gw5 a52 = w17.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new vb7(new rt6(new dc7() { // from class: qb7
                        @Override // dc7
                        public final Object m(ma7 ma7Var42, l97 l97Var2, int i5) {
                            byte b82 = b;
                            Bundle bundle72 = bundle12;
                            switch (b82) {
                                case 0:
                                    try {
                                        return ma7Var42.k(l97Var2, r06.u(x57.a(l97Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return wtg.b(e42);
                                    }
                                case 1:
                                    try {
                                        return ma7Var42.k(l97Var2, r06.u(x57.a(l97Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return wtg.b(e52);
                                    }
                                case 2:
                                    try {
                                        return ma7Var42.k(l97Var2, r06.u(x57.a(l97Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return wtg.b(e62);
                                    }
                                default:
                                    try {
                                        f67 b92 = f67.b(l97Var2.c, bundle72);
                                        ma7Var42.t();
                                        ma7Var42.t.j0(b92);
                                        return wtg.c(new vra(0));
                                    } catch (RuntimeException e7) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return wtg.b(e7);
                                    }
                            }
                        }
                    }, new ob7(this, readInt68, (byte) 2), b4), b));
                    return true;
                }
                return true;
            case 3056:
                gw5 a53 = w17.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    final byte b13 = r10 ? (byte) 1 : (byte) 0;
                    b(a53, readInt69, 20, new vb7(new rt6(new dc7() { // from class: nb7
                        @Override // dc7
                        public final Object m(ma7 ma7Var42, l97 l97Var2, int i5) {
                            byte b92 = b13;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b92) {
                                case 0:
                                    try {
                                        r06 a292 = y51.a(iBinder);
                                        p06 p = r06.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(x57.a(l97Var2.c, bundle82));
                                            i6++;
                                        }
                                        return ma7Var42.k(l97Var2, p.g());
                                    } catch (RuntimeException e42) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return wtg.b(e42);
                                    }
                                case 1:
                                    try {
                                        r06 a302 = y51.a(iBinder);
                                        p06 p2 = r06.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(x57.a(l97Var2.c, bundle92));
                                            i6++;
                                        }
                                        return ma7Var42.k(l97Var2, p2.g());
                                    } catch (RuntimeException e52) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return wtg.b(e52);
                                    }
                                default:
                                    try {
                                        r06 a312 = y51.a(iBinder);
                                        p06 p3 = r06.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(x57.a(l97Var2.c, bundle102));
                                            i6++;
                                        }
                                        return ma7Var42.k(l97Var2, p3.g());
                                    } catch (RuntimeException e62) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return wtg.b(e62);
                                    }
                            }
                        }
                    }, new lb7(this, readInt70, readInt71), b4), b));
                    return true;
                }
                return true;
            case 3057:
                gw5 a54 = w17.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                boolean z5 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new m71(b5, c20.a(bundle13), z5)));
                    } catch (RuntimeException e7) {
                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                    }
                }
                return true;
            case 3058:
                gw5 a55 = w17.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new no6((byte) 24)));
                    return true;
                }
                return true;
            case 3059:
                gw5 a56 = w17.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new sb7((byte) 5)));
                    return true;
                }
                return true;
            case 3060:
                gw5 a57 = w17.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) mvg.a(parcel, creator2);
                Bundle bundle15 = (Bundle) mvg.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    gw5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    gw5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(gw5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                gw5 a58 = w17.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) mvg.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new w11(this, surface2, readInt77, readInt78)));
                    return true;
                }
                return true;
            case 3062:
                gw5 a59 = w17.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new lb7(this, readInt80, readInt81)));
                    return true;
                }
                return true;
            default:
                z57 z57Var = null;
                switch (i) {
                    case 4001:
                        gw5 a60 = w17.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    z57Var = z57.a(bundle16);
                                } catch (RuntimeException e8) {
                                    flf.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                }
                            }
                            d(a60, readInt82, null, 50000, new vb7(new sb7(z57Var, (byte) 6), r10 ? (byte) 1 : (byte) 0));
                        }
                        return true;
                    case 4002:
                        gw5 a61 = w17.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                flf.g("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new vb7(new no6(readString2, (byte) 29), r10 ? (byte) 1 : (byte) 0));
                            return true;
                        }
                        return true;
                    case 4003:
                        gw5 a62 = w17.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                flf.g("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                            } else if (readInt85 < 0) {
                                flf.g("MediaSessionStub", "getChildren(): Ignoring negative page");
                            } else if (readInt86 < 1) {
                                flf.g("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        z57Var = z57.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                    }
                                }
                                d(a62, readInt84, null, 50003, new vb7(new no6(readString3, readInt85, readInt86, z57Var), r10 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4004:
                        gw5 a63 = w17.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                flf.g("MediaSessionStub", "search(): Ignoring empty query");
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        z57Var = z57.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                    }
                                }
                                d(a63, readInt87, null, 50005, new vb7(new sb7((byte) 11, z57Var, readString4), r10 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4005:
                        gw5 a64 = w17.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                flf.g("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                            } else if (readInt89 < 0) {
                                flf.g("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                            } else if (readInt90 < 1) {
                                flf.g("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        z57Var = z57.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                    }
                                }
                                d(a64, readInt88, null, 50006, new vb7(new sb7(readString5, readInt89, readInt90, z57Var), r10 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4006:
                        gw5 a65 = w17.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) mvg.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                flf.g("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        z57Var = z57.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        flf.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                    }
                                }
                                d(a65, readInt91, null, 50001, new vb7(new sb7((byte) 9, z57Var, readString6), r10 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4007:
                        gw5 a66 = w17.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                flf.g("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new vb7(new no6(readString7, (byte) 22), r10 ? (byte) 1 : (byte) 0));
                            return true;
                        }
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
