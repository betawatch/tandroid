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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a17 extends Binder implements IInterface {
    public final WeakReference a;
    public final qg2 b;
    public final CopyOnWriteArraySet c;
    public ca9 d;
    public ia9 e;
    public int f;
    public pp5 i;
    public pp5 j;
    public int k;
    public dze l;
    public z07 m;
    public y07 n;

    public a17(gz6 gz6Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(gz6Var);
        this.b = new qg2(gz6Var);
        this.c = new CopyOnWriteArraySet();
        ca9 ca9Var = ca9.r;
        this.d = ca9Var;
        this.e = ia9.h;
        this.i = ca9Var;
        this.j = ca9Var;
        this.k = 0;
    }

    public static void W(gz6 gz6Var, ey6 ey6Var, int i, l9a l9aVar) {
        try {
            dy6 dy6Var = ey6Var.e;
            dy6Var.getClass();
            dy6Var.i(i, l9aVar);
            gz6Var.c.a(true, true);
        } catch (RemoteException e) {
            dog.h("MediaSessionStub", "Failed to send result to controller " + ey6Var, e);
        }
    }

    public static l36 X(ct2 ct2Var) {
        return new l36(new l36(ct2Var, (byte) 15), (byte) 14);
    }

    public static f96 e(gz6 gz6Var, ey6 ey6Var, int i, x07 x07Var, ct2 ct2Var) {
        if (gz6Var.i()) {
            return np5.b;
        }
        f96 f96Var = (f96) x07Var.k(gz6Var, ey6Var, i);
        kaa kaaVar = new kaa();
        f96Var.b(new az6(gz6Var, kaaVar, ct2Var, f96Var, (byte) 4), dp3.a);
        return kaaVar;
    }

    public final void P(rl5 rl5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        m8a m8aVar;
        Bundle p = ojf.p(bundle2);
        if (rl5Var == null || bundle == null || p == null) {
            return;
        }
        try {
            int i2 = bundle.getInt(m8a.h, 0);
            if (i2 != 0) {
                m8aVar = new m8a(i2);
            } else {
                String string = bundle.getString(m8a.i);
                string.getClass();
                Bundle p2 = ojf.p(bundle.getBundle(m8a.j));
                if (p2 == null) {
                    p2 = Bundle.EMPTY;
                }
                m8aVar = new m8a(string, p2);
            }
            if (!om2.i(m8aVar.b)) {
                d(rl5Var, i, m8aVar, 0, new p07(new ld6(z, m8aVar, p), (byte) 1));
                return;
            }
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                gz6 gz6Var = (gz6) this.a.get();
                if (gz6Var != null && !gz6Var.i()) {
                    R(new ug((Object) this, (Object) rl5Var.asBinder(), (Object) m8aVar, (Object) gz6Var, i, (Object) rl5Var, (byte) 7));
                }
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        } catch (RuntimeException e) {
            dog.h("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    public final void Q(ey6 ey6Var, int i) {
        S(ey6Var, i, 1, X(new fi6(this, ey6Var, (byte) 10)));
    }

    public final void R(Runnable runnable) {
        gz6 gz6Var = (gz6) this.a.get();
        if (gz6Var != null) {
            ojf.c0(gz6Var.l, runnable);
        }
    }

    public final void S(final ey6 ey6Var, final int i, int i2, final x07 x07Var) {
        WeakReference weakReference = this.a;
        gz6 gz6Var = (gz6) weakReference.get();
        if (gz6Var != null) {
            d7i.q(Looper.myLooper() == gz6Var.l.getLooper());
        }
        final gz6 gz6Var2 = (gz6) weakReference.get();
        if (gz6Var2 == null || gz6Var2.i()) {
            return;
        }
        qg2 qg2Var = this.b;
        if (qg2Var.A(ey6Var)) {
            if (!qg2Var.B(ey6Var, i2)) {
                W(gz6Var2, ey6Var, i, new l9a(-4));
                return;
            }
            qh7 qh7Var = gz6Var2.e;
            gz6Var2.q(ey6Var);
            qh7Var.getClass();
            if (i2 != 27) {
                qg2Var.g(ey6Var, i2, new hs2() { // from class: r07
                    @Override // hs2
                    public final f96 run() {
                        return (f96) x07.this.k(gz6Var2, ey6Var, i);
                    }
                });
            } else {
                x07Var.k(gz6Var2, ey6Var, i);
                qg2Var.g(ey6Var, i2, new q07());
            }
        }
    }

    public final void T() {
        this.a.clear();
        qg2 qg2Var = this.b;
        ((WeakReference) qg2Var.d).clear();
        xp5 s = qg2Var.s();
        int size = s.size();
        int i = 0;
        while (i < size) {
            Object obj = s.get(i);
            i++;
            ey6 ey6Var = (ey6) obj;
            qg2Var.I(ey6Var);
            dy6 dy6Var = ey6Var.e;
            if (dy6Var != null) {
                dy6Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            dy6 dy6Var2 = ((ey6) it.next()).e;
            if (dy6Var2 != null) {
                dy6Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(si8 si8Var, HashMap hashMap) {
        String str;
        Object obj = si8Var.d;
        if (obj == null || hashMap.containsKey(obj) || (str = (String) this.j.get(obj)) == null) {
            return;
        }
        hashMap.put(obj, str);
    }

    public final void V(si8 si8Var, HashMap hashMap) {
        String str;
        Object obj = si8Var.a;
        if (obj == null || hashMap.containsKey(obj) || (str = (String) this.i.get(obj)) == null) {
            return;
        }
        hashMap.put(obj, str);
    }

    public final void Y(rl5 rl5Var, int i, Bundle bundle, boolean z) {
        if (rl5Var == null || bundle == null) {
            return;
        }
        b(rl5Var, i, 31, new p07(new fi6(new s51(bundle, z, (byte) 9), new m07((byte) 15), (byte) 8), (byte) 1));
    }

    public final void Z(rl5 rl5Var, int i, IBinder iBinder, boolean z) {
        if (rl5Var == null || iBinder == null) {
            return;
        }
        b(rl5Var, i, 20, new p07(new fi6(new s51(iBinder, z, (byte) 11), new m07((byte) 15), (byte) 8), (byte) 1));
    }

    public final si8 a(si8 si8Var) {
        Object obj;
        Object obj2 = si8Var.a;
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
        int i = si8Var.b;
        Object obj3 = obj;
        pu6 pu6Var = si8Var.c;
        Object obj4 = si8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new si8(obj2, i, pu6Var, obj3, si8Var.e, si8Var.f, si8Var.g, si8Var.h, si8Var.i);
    }

    public final aj8 a0(aj8 aj8Var) {
        z07 z07Var;
        u8f u8fVar;
        boolean z;
        dze dzeVar = aj8Var.j;
        si8 si8Var = aj8Var.d;
        si8 si8Var2 = aj8Var.e;
        i9a i9aVar = aj8Var.c;
        if (dzeVar.p()) {
            return aj8Var;
        }
        if (!Objects.equals(this.l, dzeVar) || (z07Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            cze czeVar = new cze();
            for (int i = 0; i < dzeVar.o(); i++) {
                dzeVar.n(i, czeVar);
                Object obj = czeVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(czeVar.a);
                    Object obj2 = czeVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = ojf.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            aze azeVar = new aze();
            for (int i3 = 0; i3 < dzeVar.h(); i3++) {
                dzeVar.f(i3, azeVar, true);
                Object obj3 = azeVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(azeVar.b);
                    Object obj4 = azeVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = ojf.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = azeVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(azeVar.a);
                    Object obj6 = azeVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = ojf.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(i9aVar.a, hashMap);
            V(si8Var, hashMap);
            V(si8Var2, hashMap);
            U(i9aVar.a, hashMap2);
            U(si8Var, hashMap2);
            U(si8Var2, hashMap2);
            this.i = pp5.j(hashMap);
            this.j = pp5.j(hashMap2);
            this.l = dzeVar;
            z07Var = new z07(dzeVar, this.i, this.j);
            this.m = z07Var;
        }
        i9a i9aVar2 = new i9a(a(i9aVar.a), i9aVar.b, i9aVar.c, i9aVar.d, i9aVar.e, i9aVar.f, i9aVar.g, i9aVar.h, i9aVar.i, i9aVar.j);
        si8 a = a(si8Var);
        si8 a2 = a(si8Var2);
        v54 v54Var = aj8Var.a;
        int i6 = aj8Var.b;
        int i7 = aj8Var.f;
        di8 di8Var = aj8Var.g;
        int i8 = aj8Var.h;
        boolean z2 = aj8Var.i;
        int i9 = aj8Var.k;
        bpf bpfVar = aj8Var.l;
        xu6 xu6Var = aj8Var.m;
        float f = aj8Var.n;
        float f2 = aj8Var.o;
        int i10 = aj8Var.p;
        h10 h10Var = aj8Var.q;
        t33 t33Var = aj8Var.r;
        of3 of3Var = aj8Var.s;
        int i11 = aj8Var.t;
        boolean z3 = aj8Var.u;
        boolean z4 = aj8Var.v;
        int i12 = aj8Var.w;
        boolean z5 = aj8Var.x;
        boolean z6 = aj8Var.y;
        int i13 = aj8Var.z;
        int i14 = aj8Var.A;
        xu6 xu6Var2 = aj8Var.B;
        long j = aj8Var.C;
        long j2 = aj8Var.D;
        long j3 = aj8Var.E;
        w8f w8fVar = aj8Var.F;
        u8f u8fVar2 = aj8Var.G;
        if (z07Var.p()) {
            u8fVar = u8fVar2;
        } else {
            u8fVar = u8fVar2;
            if (i9aVar2.a.b >= z07Var.e.o()) {
                z = false;
                d7i.q(z);
                return new aj8(v54Var, i6, i9aVar2, a, a2, i7, di8Var, i8, z2, bpfVar, z07Var, i9, xu6Var, f, f2, h10Var, i10, t33Var, of3Var, i11, z3, z4, i12, i13, i14, z5, z6, xu6Var2, j, j2, j3, w8fVar, u8fVar);
            }
        }
        z = true;
        d7i.q(z);
        return new aj8(v54Var, i6, i9aVar2, a, a2, i7, di8Var, i8, z2, bpfVar, z07Var, i9, xu6Var, f, f2, h10Var, i10, t33Var, of3Var, i11, z3, z4, i12, i13, i14, z5, z6, xu6Var2, j, j2, j3, w8fVar, u8fVar);
    }

    public final void b(rl5 rl5Var, int i, int i2, x07 x07Var) {
        c(rl5Var, i, new e64(this, i2, x07Var));
    }

    public final aj8 b0(aj8 aj8Var) {
        xp5 xp5Var = aj8Var.F.a;
        op5 op5Var = new op5(4, (byte) 6);
        yq yqVar = new yq(4, (byte) 6);
        for (int i = 0; i < xp5Var.size(); i++) {
            l8f l8fVar = ((v8f) xp5Var.get(i)).b;
            String str = l8fVar.b;
            String str2 = (String) this.d.get(l8fVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = ojf.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            op5Var.a0(l8fVar, str2);
            yqVar.N(str, str2);
        }
        this.d = op5Var.Y();
        this.e = yqVar.g(false);
        vp5 p = xp5.p();
        for (int i3 = 0; i3 < xp5Var.size(); i3++) {
            v8f v8fVar = (v8f) xp5Var.get(i3);
            p.c(new v8f(c0(v8fVar.b), v8fVar.c, v8fVar.d, v8fVar.e));
        }
        aj8 a = aj8Var.a(new w8f(p.g()));
        u8f u8fVar = a.G;
        if (u8fVar.H.isEmpty()) {
            return a;
        }
        t8f c = u8fVar.a().c();
        ugf it = u8fVar.H.values().iterator();
        while (it.hasNext()) {
            r8f r8fVar = (r8f) it.next();
            c.a(new r8f(c0(r8fVar.a), r8fVar.b));
        }
        return a.d(c.b());
    }

    public final void c(rl5 rl5Var, int i, w07 w07Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            gz6 gz6Var = (gz6) this.a.get();
            if (gz6Var != null && !gz6Var.i()) {
                R(new g56((Object) this, (Object) rl5Var.asBinder(), (Object) w07Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final l8f c0(l8f l8fVar) {
        String str = (String) this.d.get(l8fVar);
        if (str == null) {
            str = l8fVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = l8fVar.a;
            wo4[] wo4VarArr = l8fVar.d;
            if (i >= i2) {
                return new l8f(str, wo4VarArr);
            }
            if (wo4VarArr[i].n != null) {
                wo4[] wo4VarArr2 = new wo4[i2];
                for (int i3 = 0; i3 < l8fVar.a; i3++) {
                    wo4 wo4Var = wo4VarArr[i3];
                    String str2 = wo4Var.n;
                    String str3 = str2 != null ? (String) this.e.get(str2) : null;
                    if (str3 != null) {
                        vo4 a = wo4Var.a();
                        a.m = str3;
                        wo4VarArr2[i3] = new wo4(a);
                    } else {
                        wo4VarArr2[i3] = wo4Var;
                    }
                }
                return new l8f(str, wo4VarArr2);
            }
            i++;
        }
    }

    public final void d(rl5 rl5Var, final int i, final m8a m8aVar, final int i2, final x07 x07Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final gz6 gz6Var = (gz6) this.a.get();
            if (gz6Var != null && !gz6Var.i()) {
                final IBinder asBinder = rl5Var.asBinder();
                R(new Runnable() { // from class: o07
                    @Override // java.lang.Runnable
                    public final void run() {
                        qg2 qg2Var = a17.this.b;
                        ey6 t = qg2Var.t(asBinder);
                        if (t == null || !qg2Var.A(t)) {
                            return;
                        }
                        m8a m8aVar2 = m8aVar;
                        gz6 gz6Var2 = gz6Var;
                        int i3 = i;
                        if (m8aVar2 != null) {
                            if (!qg2Var.D(t, m8aVar2)) {
                                a17.W(gz6Var2, t, i3, new l9a(-4));
                                return;
                            }
                        } else if (!qg2Var.C(t, i2)) {
                            a17.W(gz6Var2, t, i3, new l9a(-4));
                            return;
                        }
                        x07Var.k(gz6Var2, t, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(ey6 ey6Var, ej8 ej8Var, int i) {
        if (ej8Var.m0(17)) {
            qg2 qg2Var = this.b;
            if (!qg2Var.B(ey6Var, 17) && qg2Var.B(ey6Var, 16)) {
                return ej8Var.l0() + i;
            }
        }
        return i;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        rl5 rl5Var;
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
                rl5 a = nq6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new rc(readFloat, (byte) 4)));
                }
                return true;
            case 3003:
                rl5 a2 = nq6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new zf(readInt3, b5)));
                    return true;
                }
                return true;
            case 3004:
                rl5 a3 = nq6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new ld6((byte) 27)));
                    return true;
                }
                return true;
            case 3005:
                rl5 a4 = nq6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new m07((byte) 1)));
                    return true;
                }
                return true;
            case 3006:
                rl5 a5 = nq6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                r11 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new d64((byte) 4, r11)));
                    return true;
                }
                return true;
            case 3007:
                Y(nq6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) f0i.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                rl5 a6 = nq6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new p07(new fi6(new tz1(bundle2, readLong, b5), new m07((byte) 15), (byte) 8), b));
                    return true;
                }
                return true;
            case 3009:
                Y(nq6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) f0i.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(nq6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(nq6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                rl5 a7 = nq6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new p07(new fi6(new gh((Object) readStrongBinder, readInt9, readLong2, (byte) 5), new m07((byte) 15), (byte) 8), b));
                    return true;
                }
                return true;
            case 3013:
                rl5 a8 = nq6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new d64((byte) 3, z2)));
                    return true;
                }
                return true;
            case 3014:
                rl5 a9 = nq6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        l9a a10 = l9a.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            gz6 gz6Var = (gz6) this.a.get();
                            if (gz6Var != null && !gz6Var.i()) {
                                R(new g56((Object) this, (Object) a9.asBinder(), readInt11, (Object) a10, (byte) 4));
                            }
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                    }
                }
                return true;
            case 3015:
                rl5 a11 = nq6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                gz6 gz6Var2 = (gz6) weakReference.get();
                if (a11 == null || bundle4 == null || gz6Var2 == null) {
                    oai.a(a11);
                } else {
                    try {
                        Context context = gz6Var2.f;
                        js2 a12 = js2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            dog.g("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            oai.a(a11);
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            zz6 zz6Var = new zz6(str, callingPid, callingUid);
                            boolean H1 = mm9.G1(context).H1(zz6Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            ey6 ey6Var = new ey6(zz6Var, i3, i4, H1, new t07(a11, i4), a12.e);
                            gz6 gz6Var3 = (gz6) weakReference.get();
                            if (gz6Var3 == null || gz6Var3.i()) {
                                oai.a(a11);
                            } else {
                                this.c.add(ey6Var);
                                ojf.c0(gz6Var3.l, new az6(this, gz6Var3, ey6Var, a11));
                            }
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                    }
                }
                return true;
            case 3016:
                rl5 a13 = nq6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) f0i.a(parcel, creator), (Bundle) f0i.a(parcel, creator), false);
                return true;
            case 3017:
                rl5 a14 = nq6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new zf(readInt14, b4)));
                    return true;
                }
                return true;
            case 3018:
                rl5 a15 = nq6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new d64(b3, z3)));
                    return true;
                }
                return true;
            case 3019:
                rl5 a16 = nq6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new l36(new i07(this, readInt17, (byte) 4), (byte) 14));
                    return true;
                }
                return true;
            case 3020:
                rl5 a17 = nq6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new l36(new f07(this, readInt19, readInt20), (byte) 14));
                    return true;
                }
                return true;
            case 3021:
                rl5 a18 = nq6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new m07((byte) 10)));
                    return true;
                }
                return true;
            case 3022:
                rl5 a19 = nq6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new cn0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                return true;
            case 3023:
                rl5 a20 = nq6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new ct2() { // from class: l07
                        @Override // ct2
                        public final void accept(Object obj) {
                            ((ej8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                return true;
            case 3024:
                rl5 a21 = nq6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new w07(this) { // from class: j07
                        public final /* synthetic */ a17 b;

                        {
                            this.b = this;
                        }

                        @Override // w07
                        public final void a(ey6 ey6Var2, int i5) {
                            byte b7 = b;
                            a17 a17Var = this.b;
                            switch (b7) {
                                case 0:
                                    a17Var.S(ey6Var2, i5, 11, a17.X(new m07((byte) 13)));
                                    break;
                                case 1:
                                    a17Var.Q(ey6Var2, i5);
                                    break;
                                case 2:
                                    a17Var.S(ey6Var2, i5, 3, a17.X(new m07((byte) 18)));
                                    break;
                                case 3:
                                    a17Var.S(ey6Var2, i5, 12, a17.X(new m07((byte) 16)));
                                    break;
                                case 4:
                                    a17Var.S(ey6Var2, i5, 1, a17.X(new m07((byte) 12)));
                                    break;
                                case 5:
                                    a17Var.S(ey6Var2, i5, 9, a17.X(new m07((byte) 17)));
                                    break;
                                default:
                                    a17Var.S(ey6Var2, i5, 7, a17.X(new m07((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3025:
                rl5 a22 = nq6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    final byte b7 = 4;
                    c(a22, readInt30, new w07(this) { // from class: j07
                        public final /* synthetic */ a17 b;

                        {
                            this.b = this;
                        }

                        @Override // w07
                        public final void a(ey6 ey6Var2, int i5) {
                            byte b72 = b7;
                            a17 a17Var = this.b;
                            switch (b72) {
                                case 0:
                                    a17Var.S(ey6Var2, i5, 11, a17.X(new m07((byte) 13)));
                                    break;
                                case 1:
                                    a17Var.Q(ey6Var2, i5);
                                    break;
                                case 2:
                                    a17Var.S(ey6Var2, i5, 3, a17.X(new m07((byte) 18)));
                                    break;
                                case 3:
                                    a17Var.S(ey6Var2, i5, 12, a17.X(new m07((byte) 16)));
                                    break;
                                case 4:
                                    a17Var.S(ey6Var2, i5, 1, a17.X(new m07((byte) 12)));
                                    break;
                                case 5:
                                    a17Var.S(ey6Var2, i5, 9, a17.X(new m07((byte) 17)));
                                    break;
                                default:
                                    a17Var.S(ey6Var2, i5, 7, a17.X(new m07((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3026:
                rl5 a23 = nq6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new m07((byte) 8)));
                    return true;
                }
                return true;
            case 3027:
                rl5 a24 = nq6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new l36(new di8(bundle5.getFloat(di8.e, 1.0f), bundle5.getFloat(di8.f, 1.0f)), (byte) 13)));
                    } catch (RuntimeException e3) {
                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                    }
                }
                return true;
            case 3028:
                rl5 a25 = nq6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new rc(readFloat2, (byte) 3)));
                    return true;
                }
                return true;
            case 3029:
                rl5 a26 = nq6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new p07(new fi6(new x07() { // from class: k07
                        @Override // x07
                        public final Object k(gz6 gz6Var4, ey6 ey6Var2, int i5) {
                            byte b8 = b6;
                            Bundle bundle7 = bundle6;
                            switch (b8) {
                                case 0:
                                    try {
                                        return gz6Var4.k(ey6Var2, xp5.u(pu6.a(ey6Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return fyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        return gz6Var4.k(ey6Var2, xp5.u(pu6.a(ey6Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return fyh.b(e5);
                                    }
                                case 2:
                                    try {
                                        return gz6Var4.k(ey6Var2, xp5.u(pu6.a(ey6Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return fyh.b(e6);
                                    }
                                default:
                                    try {
                                        xu6 b9 = xu6.b(ey6Var2.c, bundle7);
                                        gz6Var4.t();
                                        gz6Var4.t.j0(b9);
                                        return fyh.c(new l9a(0));
                                    } catch (RuntimeException e7) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return fyh.b(e7);
                                    }
                            }
                        }
                    }, new m07((byte) 3), b4), b));
                    return true;
                }
                return true;
            case 3030:
                rl5 a27 = nq6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    final byte b8 = r11 ? (byte) 1 : (byte) 0;
                    b(a27, readInt35, 20, new p07(new fi6(new x07() { // from class: k07
                        @Override // x07
                        public final Object k(gz6 gz6Var4, ey6 ey6Var2, int i5) {
                            byte b82 = b8;
                            Bundle bundle72 = bundle7;
                            switch (b82) {
                                case 0:
                                    try {
                                        return gz6Var4.k(ey6Var2, xp5.u(pu6.a(ey6Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return fyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        return gz6Var4.k(ey6Var2, xp5.u(pu6.a(ey6Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return fyh.b(e5);
                                    }
                                case 2:
                                    try {
                                        return gz6Var4.k(ey6Var2, xp5.u(pu6.a(ey6Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return fyh.b(e6);
                                    }
                                default:
                                    try {
                                        xu6 b9 = xu6.b(ey6Var2.c, bundle72);
                                        gz6Var4.t();
                                        gz6Var4.t.j0(b9);
                                        return fyh.c(new l9a(0));
                                    } catch (RuntimeException e7) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return fyh.b(e7);
                                    }
                            }
                        }
                    }, new i07(this, readInt36, (byte) 1), b4), b));
                    return true;
                }
                return true;
            case 3031:
                rl5 a28 = nq6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new p07(new fi6(new x07() { // from class: h07
                        @Override // x07
                        public final Object k(gz6 gz6Var4, ey6 ey6Var2, int i5) {
                            byte b9 = b6;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b9) {
                                case 0:
                                    try {
                                        xp5 a29 = f41.a(iBinder);
                                        vp5 p = xp5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(pu6.a(ey6Var2.c, bundle8));
                                            i6++;
                                        }
                                        return gz6Var4.k(ey6Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return fyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        xp5 a30 = f41.a(iBinder);
                                        vp5 p2 = xp5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(pu6.a(ey6Var2.c, bundle9));
                                            i6++;
                                        }
                                        return gz6Var4.k(ey6Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return fyh.b(e5);
                                    }
                                default:
                                    try {
                                        xp5 a31 = f41.a(iBinder);
                                        vp5 p3 = xp5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(pu6.a(ey6Var2.c, bundle10));
                                            i6++;
                                        }
                                        return gz6Var4.k(ey6Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return fyh.b(e6);
                                    }
                            }
                        }
                    }, new m07((byte) 2), b4), b));
                    return true;
                }
                return true;
            case 3032:
                rl5 a29 = nq6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new p07(new fi6(new x07() { // from class: h07
                        @Override // x07
                        public final Object k(gz6 gz6Var4, ey6 ey6Var2, int i5) {
                            byte b9 = b;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b9) {
                                case 0:
                                    try {
                                        xp5 a292 = f41.a(iBinder);
                                        vp5 p = xp5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(pu6.a(ey6Var2.c, bundle8));
                                            i6++;
                                        }
                                        return gz6Var4.k(ey6Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return fyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        xp5 a30 = f41.a(iBinder);
                                        vp5 p2 = xp5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(pu6.a(ey6Var2.c, bundle9));
                                            i6++;
                                        }
                                        return gz6Var4.k(ey6Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return fyh.b(e5);
                                    }
                                default:
                                    try {
                                        xp5 a31 = f41.a(iBinder);
                                        vp5 p3 = xp5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(pu6.a(ey6Var2.c, bundle10));
                                            i6++;
                                        }
                                        return gz6Var4.k(ey6Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return fyh.b(e6);
                                    }
                            }
                        }
                    }, new i07(this, readInt39, (byte) 3), b4), b));
                    return true;
                }
                return true;
            case 3033:
                rl5 a30 = nq6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    final byte b9 = 3;
                    b(a30, readInt40, 19, new p07(new x07() { // from class: k07
                        @Override // x07
                        public final Object k(gz6 gz6Var4, ey6 ey6Var2, int i5) {
                            byte b82 = b9;
                            Bundle bundle72 = bundle8;
                            switch (b82) {
                                case 0:
                                    try {
                                        return gz6Var4.k(ey6Var2, xp5.u(pu6.a(ey6Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return fyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        return gz6Var4.k(ey6Var2, xp5.u(pu6.a(ey6Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return fyh.b(e5);
                                    }
                                case 2:
                                    try {
                                        return gz6Var4.k(ey6Var2, xp5.u(pu6.a(ey6Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return fyh.b(e6);
                                    }
                                default:
                                    try {
                                        xu6 b92 = xu6.b(ey6Var2.c, bundle72);
                                        gz6Var4.t();
                                        gz6Var4.t.j0(b92);
                                        return fyh.c(new l9a(0));
                                    } catch (RuntimeException e7) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return fyh.b(e7);
                                    }
                            }
                        }
                    }, b));
                    return true;
                }
                return true;
            case 3034:
                rl5 a31 = nq6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new w07(this) { // from class: j07
                        public final /* synthetic */ a17 b;

                        {
                            this.b = this;
                        }

                        @Override // w07
                        public final void a(ey6 ey6Var2, int i5) {
                            byte b72 = b6;
                            a17 a17Var = this.b;
                            switch (b72) {
                                case 0:
                                    a17Var.S(ey6Var2, i5, 11, a17.X(new m07((byte) 13)));
                                    break;
                                case 1:
                                    a17Var.Q(ey6Var2, i5);
                                    break;
                                case 2:
                                    a17Var.S(ey6Var2, i5, 3, a17.X(new m07((byte) 18)));
                                    break;
                                case 3:
                                    a17Var.S(ey6Var2, i5, 12, a17.X(new m07((byte) 16)));
                                    break;
                                case 4:
                                    a17Var.S(ey6Var2, i5, 1, a17.X(new m07((byte) 12)));
                                    break;
                                case 5:
                                    a17Var.S(ey6Var2, i5, 9, a17.X(new m07((byte) 17)));
                                    break;
                                default:
                                    a17Var.S(ey6Var2, i5, 7, a17.X(new m07((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3035:
                rl5 a32 = nq6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        gz6 gz6Var4 = (gz6) this.a.get();
                        if (gz6Var4 != null && !gz6Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            final byte b10 = r11 ? (byte) 1 : (byte) 0;
                            R(new Runnable(this) { // from class: g07
                                public final /* synthetic */ a17 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b11 = b10;
                                    IBinder iBinder = asBinder;
                                    a17 a17Var = this.b;
                                    switch (b11) {
                                        case 0:
                                            qg2 qg2Var = a17Var.b;
                                            qg2Var.P();
                                            ey6 t = qg2Var.t(iBinder);
                                            if (t != null) {
                                                qg2Var.I(t);
                                                break;
                                            }
                                            break;
                                        default:
                                            qg2 qg2Var2 = a17Var.b;
                                            ey6 t2 = qg2Var2.t(iBinder);
                                            if (t2 != null) {
                                                qg2Var2.p(t2);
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
                rl5 a33 = nq6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new m07((byte) 7)));
                    return true;
                }
                return true;
            case 3037:
                rl5 a34 = nq6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new l36(new i07(this, readInt44, (byte) 0), (byte) 14));
                    return true;
                }
                return true;
            case 3038:
                rl5 a35 = nq6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new d60(b, readLong3)));
                    return true;
                }
                return true;
            case 3039:
                rl5 a36 = nq6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new l36(new gh((Object) this, readInt47, readLong4, (byte) 4), (byte) 14));
                    return true;
                }
                return true;
            case 3040:
                rl5 a37 = nq6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    final byte b11 = r11 ? (byte) 1 : (byte) 0;
                    c(a37, readInt48, new w07(this) { // from class: j07
                        public final /* synthetic */ a17 b;

                        {
                            this.b = this;
                        }

                        @Override // w07
                        public final void a(ey6 ey6Var2, int i5) {
                            byte b72 = b11;
                            a17 a17Var = this.b;
                            switch (b72) {
                                case 0:
                                    a17Var.S(ey6Var2, i5, 11, a17.X(new m07((byte) 13)));
                                    break;
                                case 1:
                                    a17Var.Q(ey6Var2, i5);
                                    break;
                                case 2:
                                    a17Var.S(ey6Var2, i5, 3, a17.X(new m07((byte) 18)));
                                    break;
                                case 3:
                                    a17Var.S(ey6Var2, i5, 12, a17.X(new m07((byte) 16)));
                                    break;
                                case 4:
                                    a17Var.S(ey6Var2, i5, 1, a17.X(new m07((byte) 12)));
                                    break;
                                case 5:
                                    a17Var.S(ey6Var2, i5, 9, a17.X(new m07((byte) 17)));
                                    break;
                                default:
                                    a17Var.S(ey6Var2, i5, 7, a17.X(new m07((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3041:
                rl5 a38 = nq6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    final byte b12 = 3;
                    c(a38, readInt49, new w07(this) { // from class: j07
                        public final /* synthetic */ a17 b;

                        {
                            this.b = this;
                        }

                        @Override // w07
                        public final void a(ey6 ey6Var2, int i5) {
                            byte b72 = b12;
                            a17 a17Var = this.b;
                            switch (b72) {
                                case 0:
                                    a17Var.S(ey6Var2, i5, 11, a17.X(new m07((byte) 13)));
                                    break;
                                case 1:
                                    a17Var.Q(ey6Var2, i5);
                                    break;
                                case 2:
                                    a17Var.S(ey6Var2, i5, 3, a17.X(new m07((byte) 18)));
                                    break;
                                case 3:
                                    a17Var.S(ey6Var2, i5, 12, a17.X(new m07((byte) 16)));
                                    break;
                                case 4:
                                    a17Var.S(ey6Var2, i5, 1, a17.X(new m07((byte) 12)));
                                    break;
                                case 5:
                                    a17Var.S(ey6Var2, i5, 9, a17.X(new m07((byte) 17)));
                                    break;
                                default:
                                    a17Var.S(ey6Var2, i5, 7, a17.X(new m07((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3042:
                rl5 a39 = nq6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new ld6((byte) 28)));
                    return true;
                }
                return true;
            case 3043:
                rl5 a40 = nq6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new ld6((byte) 25)));
                    return true;
                }
                return true;
            case 3044:
                rl5 a41 = nq6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) f0i.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new fi6(this, surface, (byte) 7)));
                    return true;
                }
                return true;
            case 3045:
                rl5 a42 = nq6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        gz6 gz6Var5 = (gz6) this.a.get();
                        if (gz6Var5 != null && !gz6Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) { // from class: g07
                                public final /* synthetic */ a17 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b112 = b;
                                    IBinder iBinder = asBinder2;
                                    a17 a17Var = this.b;
                                    switch (b112) {
                                        case 0:
                                            qg2 qg2Var = a17Var.b;
                                            qg2Var.P();
                                            ey6 t = qg2Var.t(iBinder);
                                            if (t != null) {
                                                qg2Var.I(t);
                                                break;
                                            }
                                            break;
                                        default:
                                            qg2 qg2Var2 = a17Var.b;
                                            ey6 t2 = qg2Var2.t(iBinder);
                                            if (t2 != null) {
                                                qg2Var2.p(t2);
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
                rl5 a43 = nq6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new w07(this) { // from class: j07
                        public final /* synthetic */ a17 b;

                        {
                            this.b = this;
                        }

                        @Override // w07
                        public final void a(ey6 ey6Var2, int i5) {
                            byte b72 = b2;
                            a17 a17Var = this.b;
                            switch (b72) {
                                case 0:
                                    a17Var.S(ey6Var2, i5, 11, a17.X(new m07((byte) 13)));
                                    break;
                                case 1:
                                    a17Var.Q(ey6Var2, i5);
                                    break;
                                case 2:
                                    a17Var.S(ey6Var2, i5, 3, a17.X(new m07((byte) 18)));
                                    break;
                                case 3:
                                    a17Var.S(ey6Var2, i5, 12, a17.X(new m07((byte) 16)));
                                    break;
                                case 4:
                                    a17Var.S(ey6Var2, i5, 1, a17.X(new m07((byte) 12)));
                                    break;
                                case 5:
                                    a17Var.S(ey6Var2, i5, 9, a17.X(new m07((byte) 17)));
                                    break;
                                default:
                                    a17Var.S(ey6Var2, i5, 7, a17.X(new m07((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3047:
                rl5 a44 = nq6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new w07(this) { // from class: j07
                        public final /* synthetic */ a17 b;

                        {
                            this.b = this;
                        }

                        @Override // w07
                        public final void a(ey6 ey6Var2, int i5) {
                            byte b72 = b3;
                            a17 a17Var = this.b;
                            switch (b72) {
                                case 0:
                                    a17Var.S(ey6Var2, i5, 11, a17.X(new m07((byte) 13)));
                                    break;
                                case 1:
                                    a17Var.Q(ey6Var2, i5);
                                    break;
                                case 2:
                                    a17Var.S(ey6Var2, i5, 3, a17.X(new m07((byte) 18)));
                                    break;
                                case 3:
                                    a17Var.S(ey6Var2, i5, 12, a17.X(new m07((byte) 16)));
                                    break;
                                case 4:
                                    a17Var.S(ey6Var2, i5, 1, a17.X(new m07((byte) 12)));
                                    break;
                                case 5:
                                    a17Var.S(ey6Var2, i5, 9, a17.X(new m07((byte) 17)));
                                    break;
                                default:
                                    a17Var.S(ey6Var2, i5, 7, a17.X(new m07((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3048:
                rl5 a45 = nq6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new fi6(this, u8f.b(bundle9), b2)));
                    } catch (RuntimeException e4) {
                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                    }
                }
                return true;
            case 3049:
                rl5 a46 = nq6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        dog.g("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new p07(new m07(readString, e49.a(bundle10), (byte) 0), b));
                        } catch (RuntimeException e5) {
                            dog.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                        }
                    }
                }
                return true;
            case 3050:
                rl5 a47 = nq6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new p07(new m07(e49.a(bundle11), (byte) 19), b));
                    } catch (RuntimeException e6) {
                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                    }
                }
                return true;
            case 3051:
                rl5 a48 = nq6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new cn0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                return true;
            case 3052:
                rl5 a49 = nq6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new zf(readInt62, (byte) 8)));
                    return true;
                }
                return true;
            case 3053:
                rl5 a50 = nq6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new zf(readInt64, (byte) 7)));
                    return true;
                }
                return true;
            case 3054:
                rl5 a51 = nq6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z4 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new ct2() { // from class: n07
                        @Override // ct2
                        public final void accept(Object obj) {
                            ((ej8) obj).G(readInt66, z4);
                        }
                    }));
                    return true;
                }
                return true;
            case 3055:
                rl5 a52 = nq6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new p07(new fi6(new x07() { // from class: k07
                        @Override // x07
                        public final Object k(gz6 gz6Var42, ey6 ey6Var2, int i5) {
                            byte b82 = b;
                            Bundle bundle72 = bundle12;
                            switch (b82) {
                                case 0:
                                    try {
                                        return gz6Var42.k(ey6Var2, xp5.u(pu6.a(ey6Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return fyh.b(e42);
                                    }
                                case 1:
                                    try {
                                        return gz6Var42.k(ey6Var2, xp5.u(pu6.a(ey6Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return fyh.b(e52);
                                    }
                                case 2:
                                    try {
                                        return gz6Var42.k(ey6Var2, xp5.u(pu6.a(ey6Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return fyh.b(e62);
                                    }
                                default:
                                    try {
                                        xu6 b92 = xu6.b(ey6Var2.c, bundle72);
                                        gz6Var42.t();
                                        gz6Var42.t.j0(b92);
                                        return fyh.c(new l9a(0));
                                    } catch (RuntimeException e7) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return fyh.b(e7);
                                    }
                            }
                        }
                    }, new i07(this, readInt68, (byte) 2), b4), b));
                    return true;
                }
                return true;
            case 3056:
                rl5 a53 = nq6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    final byte b13 = r11 ? (byte) 1 : (byte) 0;
                    b(a53, readInt69, 20, new p07(new fi6(new x07() { // from class: h07
                        @Override // x07
                        public final Object k(gz6 gz6Var42, ey6 ey6Var2, int i5) {
                            byte b92 = b13;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b92) {
                                case 0:
                                    try {
                                        xp5 a292 = f41.a(iBinder);
                                        vp5 p = xp5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(pu6.a(ey6Var2.c, bundle82));
                                            i6++;
                                        }
                                        return gz6Var42.k(ey6Var2, p.g());
                                    } catch (RuntimeException e42) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return fyh.b(e42);
                                    }
                                case 1:
                                    try {
                                        xp5 a302 = f41.a(iBinder);
                                        vp5 p2 = xp5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(pu6.a(ey6Var2.c, bundle92));
                                            i6++;
                                        }
                                        return gz6Var42.k(ey6Var2, p2.g());
                                    } catch (RuntimeException e52) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return fyh.b(e52);
                                    }
                                default:
                                    try {
                                        xp5 a312 = f41.a(iBinder);
                                        vp5 p3 = xp5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(pu6.a(ey6Var2.c, bundle102));
                                            i6++;
                                        }
                                        return gz6Var42.k(ey6Var2, p3.g());
                                    } catch (RuntimeException e62) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return fyh.b(e62);
                                    }
                            }
                        }
                    }, new f07(this, readInt70, readInt71), b4), b));
                    return true;
                }
                return true;
            case 3057:
                rl5 a54 = nq6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                boolean z5 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new s51(h10.a(bundle13), z5, b5)));
                    } catch (RuntimeException e7) {
                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                    }
                }
                return true;
            case 3058:
                rl5 a55 = nq6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new ld6((byte) 24)));
                    return true;
                }
                return true;
            case 3059:
                rl5 a56 = nq6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new m07((byte) 5)));
                    return true;
                }
                return true;
            case 3060:
                rl5 a57 = nq6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) f0i.a(parcel, creator2);
                Bundle bundle15 = (Bundle) f0i.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    rl5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    rl5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(rl5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                rl5 a58 = nq6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) f0i.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new g01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                return true;
            case 3062:
                rl5 a59 = nq6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new f07(this, readInt80, readInt81)));
                    return true;
                }
                return true;
            default:
                ru6 ru6Var = null;
                switch (i) {
                    case 4001:
                        rl5 a60 = nq6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    ru6Var = ru6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    dog.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                }
                            }
                            d(a60, readInt82, null, 50000, new p07(new m07(ru6Var, (byte) 6), r11 ? (byte) 1 : (byte) 0));
                        }
                        return true;
                    case 4002:
                        rl5 a61 = nq6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                dog.g("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new p07(new ld6(readString2, (byte) 29), r11 ? (byte) 1 : (byte) 0));
                            return true;
                        }
                        return true;
                    case 4003:
                        rl5 a62 = nq6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                dog.g("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                            } else if (readInt85 < 0) {
                                dog.g("MediaSessionStub", "getChildren(): Ignoring negative page");
                            } else if (readInt86 < 1) {
                                dog.g("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        ru6Var = ru6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                    }
                                }
                                d(a62, readInt84, null, 50003, new p07(new ld6(readString3, readInt85, readInt86, ru6Var), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4004:
                        rl5 a63 = nq6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                dog.g("MediaSessionStub", "search(): Ignoring empty query");
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        ru6Var = ru6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                    }
                                }
                                d(a63, readInt87, null, 50005, new p07(new m07(readString4, ru6Var, (byte) 11), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4005:
                        rl5 a64 = nq6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                dog.g("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                            } else if (readInt89 < 0) {
                                dog.g("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                            } else if (readInt90 < 1) {
                                dog.g("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        ru6Var = ru6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                    }
                                }
                                d(a64, readInt88, null, 50006, new p07(new m07(readString5, readInt89, readInt90, ru6Var), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4006:
                        rl5 a65 = nq6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) f0i.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                dog.g("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        ru6Var = ru6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        dog.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                    }
                                }
                                d(a65, readInt91, null, 50001, new p07(new m07(readString6, ru6Var, (byte) 9), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4007:
                        rl5 a66 = nq6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                dog.g("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new p07(new ld6(readString7, (byte) 22), r11 ? (byte) 1 : (byte) 0));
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
