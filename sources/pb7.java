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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pb7 extends Binder implements IInterface {
    public final WeakReference a;
    public final p97 b;
    public final CopyOnWriteArraySet c;
    public gp9 d;
    public mp9 e;
    public int f;
    public lz5 i;
    public lz5 j;
    public int k;
    public uac l;
    public ob7 m;
    public nb7 n;

    public pb7(w97 w97Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(w97Var);
        this.b = new p97(w97Var);
        this.c = new CopyOnWriteArraySet();
        gp9 gp9Var = gp9.r;
        this.d = gp9Var;
        this.e = mp9.h;
        this.i = gp9Var;
        this.j = gp9Var;
        this.k = 0;
    }

    public static void W(w97 w97Var, v87 v87Var, int i, lra lraVar) {
        try {
            u87 u87Var = v87Var.e;
            u87Var.getClass();
            u87Var.h(i, lraVar);
            w97Var.c.a(true, true);
        } catch (RemoteException e) {
            v0e.h("MediaSessionStub", "Failed to send result to controller " + v87Var, e);
        }
    }

    public static vw6 X(kx2 kx2Var) {
        return new vw6(new vw6(kx2Var, (byte) 8), (byte) 7);
    }

    public static uj6 e(w97 w97Var, v87 v87Var, int i, mb7 mb7Var, kx2 kx2Var) {
        if (w97Var.i()) {
            return jz5.b;
        }
        uj6 uj6Var = (uj6) mb7Var.i(w97Var, v87Var, i);
        msa msaVar = new msa();
        uj6Var.b(new j37((Object) w97Var, (Object) msaVar, (Object) kx2Var, (Object) uj6Var, (byte) 5), bu3.a);
        return msaVar;
    }

    public final void P(kv5 kv5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        mqa mqaVar;
        Bundle p = ovc.p(bundle2);
        if (kv5Var == null || bundle == null || p == null) {
            return;
        }
        try {
            int i2 = bundle.getInt(mqa.h, 0);
            if (i2 != 0) {
                mqaVar = new mqa(i2);
            } else {
                String string = bundle.getString(mqa.i);
                string.getClass();
                Bundle p2 = ovc.p(bundle.getBundle(mqa.j));
                if (p2 == null) {
                    p2 = Bundle.EMPTY;
                }
                mqaVar = new mqa(string, p2);
            }
            if (!rq2.i(mqaVar.b)) {
                d(kv5Var, i, mqaVar, 0, new eb7(new nn6(z, mqaVar, p), (byte) 1));
                return;
            }
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                w97 w97Var = (w97) this.a.get();
                if (w97Var != null && !w97Var.i()) {
                    R(new pf((Object) this, (Object) kv5Var.asBinder(), (Object) mqaVar, (Object) w97Var, i, (Object) kv5Var, (byte) 6));
                }
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        } catch (RuntimeException e) {
            v0e.h("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    public final void Q(v87 v87Var, int i) {
        S(v87Var, i, 1, X(new mt6(this, v87Var, (byte) 8)));
    }

    public final void R(Runnable runnable) {
        w97 w97Var = (w97) this.a.get();
        if (w97Var != null) {
            ovc.c0(w97Var.l, runnable);
        }
    }

    public final void S(final v87 v87Var, final int i, int i2, final mb7 mb7Var) {
        WeakReference weakReference = this.a;
        w97 w97Var = (w97) weakReference.get();
        if (w97Var != null) {
            nif.q(Looper.myLooper() == w97Var.l.getLooper());
        }
        final w97 w97Var2 = (w97) weakReference.get();
        if (w97Var2 == null || w97Var2.i()) {
            return;
        }
        p97 p97Var = this.b;
        if (p97Var.b0(v87Var)) {
            if (!p97Var.d0(v87Var, i2)) {
                W(w97Var2, v87Var, i, new lra(-4));
                return;
            }
            e4g e4gVar = w97Var2.e;
            w97Var2.q(v87Var);
            e4gVar.getClass();
            if (i2 != 27) {
                p97Var.i(v87Var, i2, new pw2() { // from class: gb7
                    @Override // pw2
                    public final uj6 run() {
                        return (uj6) mb7.this.i(w97Var2, v87Var, i);
                    }
                });
            } else {
                mb7Var.i(w97Var2, v87Var, i);
                p97Var.i(v87Var, i2, new fb7());
            }
        }
    }

    public final void T() {
        this.a.clear();
        p97 p97Var = this.b;
        ((WeakReference) p97Var.d).clear();
        uz5 P = p97Var.P();
        int size = P.size();
        int i = 0;
        while (i < size) {
            Object obj = P.get(i);
            i++;
            v87 v87Var = (v87) obj;
            p97Var.k0(v87Var);
            u87 u87Var = v87Var.e;
            if (u87Var != null) {
                u87Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            u87 u87Var2 = ((v87) it.next()).e;
            if (u87Var2 != null) {
                u87Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(qv8 qv8Var, HashMap hashMap) {
        String str;
        Object obj = qv8Var.d;
        if (obj == null || hashMap.containsKey(obj) || (str = (String) this.j.get(obj)) == null) {
            return;
        }
        hashMap.put(obj, str);
    }

    public final void V(qv8 qv8Var, HashMap hashMap) {
        String str;
        Object obj = qv8Var.a;
        if (obj == null || hashMap.containsKey(obj) || (str = (String) this.i.get(obj)) == null) {
            return;
        }
        hashMap.put(obj, str);
    }

    public final void Y(kv5 kv5Var, int i, Bundle bundle, boolean z) {
        if (kv5Var == null || bundle == null) {
            return;
        }
        b(kv5Var, i, 31, new eb7(new mt6(new t61((byte) 9, bundle, z), new bb7((byte) 15), (byte) 6), (byte) 1));
    }

    public final void Z(kv5 kv5Var, int i, IBinder iBinder, boolean z) {
        if (kv5Var == null || iBinder == null) {
            return;
        }
        b(kv5Var, i, 20, new eb7(new mt6(new t61((byte) 11, iBinder, z), new bb7((byte) 15), (byte) 6), (byte) 1));
    }

    public final qv8 a(qv8 qv8Var) {
        Object obj;
        Object obj2 = qv8Var.a;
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
        int i = qv8Var.b;
        Object obj3 = obj;
        g57 g57Var = qv8Var.c;
        Object obj4 = qv8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new qv8(obj2, i, g57Var, obj3, qv8Var.e, qv8Var.f, qv8Var.g, qv8Var.h, qv8Var.i);
    }

    public final yv8 a0(yv8 yv8Var) {
        ob7 ob7Var;
        wkc wkcVar;
        boolean z;
        uac uacVar = yv8Var.j;
        qv8 qv8Var = yv8Var.d;
        qv8 qv8Var2 = yv8Var.e;
        ira iraVar = yv8Var.c;
        if (uacVar.p()) {
            return yv8Var;
        }
        if (!Objects.equals(this.l, uacVar) || (ob7Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            tac tacVar = new tac();
            for (int i = 0; i < uacVar.o(); i++) {
                uacVar.n(i, tacVar);
                Object obj = tacVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(tacVar.a);
                    Object obj2 = tacVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = ovc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            rac racVar = new rac();
            for (int i3 = 0; i3 < uacVar.h(); i3++) {
                uacVar.f(i3, racVar, true);
                Object obj3 = racVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(racVar.b);
                    Object obj4 = racVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = ovc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = racVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(racVar.a);
                    Object obj6 = racVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = ovc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(iraVar.a, hashMap);
            V(qv8Var, hashMap);
            V(qv8Var2, hashMap);
            U(iraVar.a, hashMap2);
            U(qv8Var, hashMap2);
            U(qv8Var2, hashMap2);
            this.i = lz5.j(hashMap);
            this.j = lz5.j(hashMap2);
            this.l = uacVar;
            ob7Var = new ob7(uacVar, this.i, this.j);
            this.m = ob7Var;
        }
        ira iraVar2 = new ira(a(iraVar.a), iraVar.b, iraVar.c, iraVar.d, iraVar.e, iraVar.f, iraVar.g, iraVar.h, iraVar.i, iraVar.j);
        qv8 a = a(qv8Var);
        qv8 a2 = a(qv8Var2);
        dc4 dc4Var = yv8Var.a;
        int i6 = yv8Var.b;
        int i7 = yv8Var.f;
        bv8 bv8Var = yv8Var.g;
        int i8 = yv8Var.h;
        boolean z2 = yv8Var.i;
        int i9 = yv8Var.k;
        b1d b1dVar = yv8Var.l;
        o57 o57Var = yv8Var.m;
        float f = yv8Var.n;
        float f2 = yv8Var.o;
        int i10 = yv8Var.p;
        e10 e10Var = yv8Var.q;
        l83 l83Var = yv8Var.r;
        gk3 gk3Var = yv8Var.s;
        int i11 = yv8Var.t;
        boolean z3 = yv8Var.u;
        boolean z4 = yv8Var.v;
        int i12 = yv8Var.w;
        boolean z5 = yv8Var.x;
        boolean z6 = yv8Var.y;
        int i13 = yv8Var.z;
        int i14 = yv8Var.A;
        o57 o57Var2 = yv8Var.B;
        long j = yv8Var.C;
        long j2 = yv8Var.D;
        long j3 = yv8Var.E;
        ykc ykcVar = yv8Var.F;
        wkc wkcVar2 = yv8Var.G;
        if (ob7Var.p()) {
            wkcVar = wkcVar2;
        } else {
            wkcVar = wkcVar2;
            if (iraVar2.a.b >= ob7Var.e.o()) {
                z = false;
                nif.q(z);
                return new yv8(dc4Var, i6, iraVar2, a, a2, i7, bv8Var, i8, z2, b1dVar, ob7Var, i9, o57Var, f, f2, e10Var, i10, l83Var, gk3Var, i11, z3, z4, i12, i13, i14, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
            }
        }
        z = true;
        nif.q(z);
        return new yv8(dc4Var, i6, iraVar2, a, a2, i7, bv8Var, i8, z2, b1dVar, ob7Var, i9, o57Var, f, f2, e10Var, i10, l83Var, gk3Var, i11, z3, z4, i12, i13, i14, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
    }

    public final void b(kv5 kv5Var, int i, int i2, mb7 mb7Var) {
        c(kv5Var, i, new nc4(this, i2, mb7Var));
    }

    public final yv8 b0(yv8 yv8Var) {
        uz5 uz5Var = yv8Var.F.a;
        kz5 kz5Var = new kz5(4);
        lq lqVar = new lq(4);
        for (int i = 0; i < uz5Var.size(); i++) {
            nkc nkcVar = ((xkc) uz5Var.get(i)).b;
            String str = nkcVar.b;
            String str2 = (String) this.d.get(nkcVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = ovc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            kz5Var.E(nkcVar, str2);
            lqVar.x(str, str2);
        }
        this.d = kz5Var.D();
        this.e = lqVar.d(false);
        sz5 p = uz5.p();
        for (int i3 = 0; i3 < uz5Var.size(); i3++) {
            xkc xkcVar = (xkc) uz5Var.get(i3);
            p.c(new xkc(c0(xkcVar.b), xkcVar.c, xkcVar.d, xkcVar.e));
        }
        yv8 a = yv8Var.a(new ykc(p.g()));
        wkc wkcVar = a.G;
        if (wkcVar.H.isEmpty()) {
            return a;
        }
        vkc c = wkcVar.a().c();
        xsc it = wkcVar.H.values().iterator();
        while (it.hasNext()) {
            tkc tkcVar = (tkc) it.next();
            c.a(new tkc(c0(tkcVar.a), tkcVar.b));
        }
        return a.d(c.b());
    }

    public final void c(kv5 kv5Var, int i, lb7 lb7Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            w97 w97Var = (w97) this.a.get();
            if (w97Var != null && !w97Var.i()) {
                R(new uf6((Object) this, (Object) kv5Var.asBinder(), (Object) lb7Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final nkc c0(nkc nkcVar) {
        String str = (String) this.d.get(nkcVar);
        if (str == null) {
            str = nkcVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = nkcVar.a;
            ew4[] ew4VarArr = nkcVar.d;
            if (i >= i2) {
                return new nkc(str, ew4VarArr);
            }
            if (ew4VarArr[i].n != null) {
                ew4[] ew4VarArr2 = new ew4[i2];
                for (int i3 = 0; i3 < nkcVar.a; i3++) {
                    ew4 ew4Var = ew4VarArr[i3];
                    String str2 = ew4Var.n;
                    String str3 = str2 != null ? (String) this.e.get(str2) : null;
                    if (str3 != null) {
                        dw4 a = ew4Var.a();
                        a.m = str3;
                        ew4VarArr2[i3] = new ew4(a);
                    } else {
                        ew4VarArr2[i3] = ew4Var;
                    }
                }
                return new nkc(str, ew4VarArr2);
            }
            i++;
        }
    }

    public final void d(kv5 kv5Var, final int i, final mqa mqaVar, final int i2, final mb7 mb7Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final w97 w97Var = (w97) this.a.get();
            if (w97Var != null && !w97Var.i()) {
                final IBinder asBinder = kv5Var.asBinder();
                R(new Runnable() { // from class: db7
                    @Override // java.lang.Runnable
                    public final void run() {
                        p97 p97Var = pb7.this.b;
                        v87 Q = p97Var.Q(asBinder);
                        if (Q == null || !p97Var.b0(Q)) {
                            return;
                        }
                        mqa mqaVar2 = mqaVar;
                        w97 w97Var2 = w97Var;
                        int i3 = i;
                        if (mqaVar2 != null) {
                            if (!p97Var.f0(Q, mqaVar2)) {
                                pb7.W(w97Var2, Q, i3, new lra(-4));
                                return;
                            }
                        } else if (!p97Var.e0(Q, i2)) {
                            pb7.W(w97Var2, Q, i3, new lra(-4));
                            return;
                        }
                        mb7Var.i(w97Var2, Q, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(v87 v87Var, cw8 cw8Var, int i) {
        if (cw8Var.m0(17)) {
            p97 p97Var = this.b;
            if (!p97Var.d0(v87Var, 17) && p97Var.d0(v87Var, 16)) {
                return cw8Var.l0() + i;
            }
        }
        return i;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        kv5 kv5Var;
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
        byte b2 = 9;
        final byte b3 = 5;
        final byte b4 = 6;
        byte b5 = 7;
        byte b6 = 10;
        switch (i) {
            case 3002:
                kv5 a = g17.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new kc4(readFloat, (byte) 2)));
                }
                return true;
            case 3003:
                kv5 a2 = g17.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new ue(readInt3, b2)));
                    return true;
                }
                return true;
            case 3004:
                kv5 a3 = g17.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new nn6((byte) 27)));
                    return true;
                }
                return true;
            case 3005:
                kv5 a4 = g17.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new bb7(b)));
                    return true;
                }
                return true;
            case 3006:
                kv5 a5 = g17.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                r11 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new mc4((byte) 4, r11)));
                    return true;
                }
                return true;
            case 3007:
                Y(g17.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) ebf.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                kv5 a6 = g17.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new eb7(new mt6(new o22(bundle2, readLong, b6), new bb7((byte) 15), b4), b));
                    return true;
                }
                return true;
            case 3009:
                Y(g17.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) ebf.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(g17.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(g17.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                kv5 a7 = g17.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new eb7(new mt6(new gg((Object) readStrongBinder, readInt9, readLong2, (byte) 5), new bb7((byte) 15), b4), b));
                    return true;
                }
                return true;
            case 3013:
                kv5 a8 = g17.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new mc4((byte) 3, z2)));
                    return true;
                }
                return true;
            case 3014:
                kv5 a9 = g17.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        lra a10 = lra.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            w97 w97Var = (w97) this.a.get();
                            if (w97Var != null && !w97Var.i()) {
                                R(new uf6((Object) this, (Object) a9.asBinder(), readInt11, (Object) a10, (byte) 4));
                            }
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                    }
                }
                return true;
            case 3015:
                kv5 a11 = g17.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                w97 w97Var2 = (w97) weakReference.get();
                if (a11 == null || bundle4 == null || w97Var2 == null) {
                    tkf.a(a11);
                } else {
                    try {
                        Context context = w97Var2.f;
                        rw2 a12 = rw2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            v0e.g("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            tkf.a(a11);
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            oa7 oa7Var = new oa7(str, callingPid, callingUid);
                            boolean X = y2a.W(context).X(oa7Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            v87 v87Var = new v87(oa7Var, i3, i4, X, new ib7(a11, i4), a12.e);
                            w97 w97Var3 = (w97) weakReference.get();
                            if (w97Var3 == null || w97Var3.i()) {
                                tkf.a(a11);
                            } else {
                                this.c.add(v87Var);
                                ovc.c0(w97Var3.l, new j37((Object) this, (Object) w97Var3, (Object) v87Var, (Object) a11, (byte) 4));
                            }
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                    }
                }
                return true;
            case 3016:
                kv5 a13 = g17.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) ebf.a(parcel, creator), (Bundle) ebf.a(parcel, creator), false);
                return true;
            case 3017:
                kv5 a14 = g17.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new ue(readInt14, (byte) 8)));
                    return true;
                }
                return true;
            case 3018:
                kv5 a15 = g17.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new mc4(b3, z3)));
                    return true;
                }
                return true;
            case 3019:
                kv5 a16 = g17.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new vw6(new xa7(this, readInt17, (byte) 4), b5));
                    return true;
                }
                return true;
            case 3020:
                kv5 a17 = g17.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new vw6(new ua7(this, readInt19, readInt20), b5));
                    return true;
                }
                return true;
            case 3021:
                kv5 a18 = g17.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new bb7(b6)));
                    return true;
                }
                return true;
            case 3022:
                kv5 a19 = g17.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new ln0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                return true;
            case 3023:
                kv5 a20 = g17.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new kx2() { // from class: ab7
                        @Override // kx2
                        public final void accept(Object obj) {
                            ((cw8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                return true;
            case 3024:
                kv5 a21 = g17.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new lb7(this) { // from class: ya7
                        public final /* synthetic */ pb7 b;

                        {
                            this.b = this;
                        }

                        @Override // lb7
                        public final void a(v87 v87Var2, int i5) {
                            byte b7 = b;
                            pb7 pb7Var = this.b;
                            switch (b7) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    break;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    break;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    break;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    break;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    break;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    break;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3025:
                kv5 a22 = g17.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    final byte b7 = 4;
                    c(a22, readInt30, new lb7(this) { // from class: ya7
                        public final /* synthetic */ pb7 b;

                        {
                            this.b = this;
                        }

                        @Override // lb7
                        public final void a(v87 v87Var2, int i5) {
                            byte b72 = b7;
                            pb7 pb7Var = this.b;
                            switch (b72) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    break;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    break;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    break;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    break;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    break;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    break;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3026:
                kv5 a23 = g17.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new bb7((byte) 8)));
                    return true;
                }
                return true;
            case 3027:
                kv5 a24 = g17.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new vw6(new bv8(bundle5.getFloat(bv8.e, 1.0f), bundle5.getFloat(bv8.f, 1.0f)), b4)));
                    } catch (RuntimeException e3) {
                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                    }
                }
                return true;
            case 3028:
                kv5 a25 = g17.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new kc4(readFloat2, (byte) 1)));
                    return true;
                }
                return true;
            case 3029:
                kv5 a26 = g17.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    final byte b8 = 2;
                    b(a26, readInt34, 20, new eb7(new mt6(new mb7() { // from class: za7
                        @Override // mb7
                        public final Object i(w97 w97Var4, v87 v87Var2, int i5) {
                            byte b9 = b8;
                            Bundle bundle7 = bundle6;
                            switch (b9) {
                                case 0:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return l9f.b(e4);
                                    }
                                case 1:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return l9f.b(e5);
                                    }
                                case 2:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return l9f.b(e6);
                                    }
                                default:
                                    try {
                                        o57 b10 = o57.b(v87Var2.c, bundle7);
                                        w97Var4.t();
                                        w97Var4.t.j0(b10);
                                        return l9f.c(new lra(0));
                                    } catch (RuntimeException e7) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return l9f.b(e7);
                                    }
                            }
                        }
                    }, new bb7((byte) 3), b5), b));
                    return true;
                }
                return true;
            case 3030:
                kv5 a27 = g17.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    final byte b9 = r11 ? (byte) 1 : (byte) 0;
                    b(a27, readInt35, 20, new eb7(new mt6(new mb7() { // from class: za7
                        @Override // mb7
                        public final Object i(w97 w97Var4, v87 v87Var2, int i5) {
                            byte b92 = b9;
                            Bundle bundle72 = bundle7;
                            switch (b92) {
                                case 0:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return l9f.b(e4);
                                    }
                                case 1:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return l9f.b(e5);
                                    }
                                case 2:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return l9f.b(e6);
                                    }
                                default:
                                    try {
                                        o57 b10 = o57.b(v87Var2.c, bundle72);
                                        w97Var4.t();
                                        w97Var4.t.j0(b10);
                                        return l9f.c(new lra(0));
                                    } catch (RuntimeException e7) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return l9f.b(e7);
                                    }
                            }
                        }
                    }, new xa7(this, readInt36, (byte) 1), b5), b));
                    return true;
                }
                return true;
            case 3031:
                kv5 a28 = g17.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    final byte b10 = 2;
                    b(a28, readInt37, 20, new eb7(new mt6(new mb7() { // from class: wa7
                        @Override // mb7
                        public final Object i(w97 w97Var4, v87 v87Var2, int i5) {
                            byte b11 = b10;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b11) {
                                case 0:
                                    try {
                                        uz5 a29 = f51.a(iBinder);
                                        sz5 p = uz5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(g57.a(v87Var2.c, bundle8));
                                            i6++;
                                        }
                                        return w97Var4.k(v87Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return l9f.b(e4);
                                    }
                                case 1:
                                    try {
                                        uz5 a30 = f51.a(iBinder);
                                        sz5 p2 = uz5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(g57.a(v87Var2.c, bundle9));
                                            i6++;
                                        }
                                        return w97Var4.k(v87Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return l9f.b(e5);
                                    }
                                default:
                                    try {
                                        uz5 a31 = f51.a(iBinder);
                                        sz5 p3 = uz5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(g57.a(v87Var2.c, bundle10));
                                            i6++;
                                        }
                                        return w97Var4.k(v87Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return l9f.b(e6);
                                    }
                            }
                        }
                    }, new bb7(b10), b5), b));
                    return true;
                }
                return true;
            case 3032:
                kv5 a29 = g17.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new eb7(new mt6(new mb7() { // from class: wa7
                        @Override // mb7
                        public final Object i(w97 w97Var4, v87 v87Var2, int i5) {
                            byte b11 = b;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b11) {
                                case 0:
                                    try {
                                        uz5 a292 = f51.a(iBinder);
                                        sz5 p = uz5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(g57.a(v87Var2.c, bundle8));
                                            i6++;
                                        }
                                        return w97Var4.k(v87Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return l9f.b(e4);
                                    }
                                case 1:
                                    try {
                                        uz5 a30 = f51.a(iBinder);
                                        sz5 p2 = uz5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(g57.a(v87Var2.c, bundle9));
                                            i6++;
                                        }
                                        return w97Var4.k(v87Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return l9f.b(e5);
                                    }
                                default:
                                    try {
                                        uz5 a31 = f51.a(iBinder);
                                        sz5 p3 = uz5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(g57.a(v87Var2.c, bundle10));
                                            i6++;
                                        }
                                        return w97Var4.k(v87Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return l9f.b(e6);
                                    }
                            }
                        }
                    }, new xa7(this, readInt39, (byte) 3), b5), b));
                    return true;
                }
                return true;
            case 3033:
                kv5 a30 = g17.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    final byte b11 = 3;
                    b(a30, readInt40, 19, new eb7(new mb7() { // from class: za7
                        @Override // mb7
                        public final Object i(w97 w97Var4, v87 v87Var2, int i5) {
                            byte b92 = b11;
                            Bundle bundle72 = bundle8;
                            switch (b92) {
                                case 0:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return l9f.b(e4);
                                    }
                                case 1:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return l9f.b(e5);
                                    }
                                case 2:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return l9f.b(e6);
                                    }
                                default:
                                    try {
                                        o57 b102 = o57.b(v87Var2.c, bundle72);
                                        w97Var4.t();
                                        w97Var4.t.j0(b102);
                                        return l9f.c(new lra(0));
                                    } catch (RuntimeException e7) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return l9f.b(e7);
                                    }
                            }
                        }
                    }, b));
                    return true;
                }
                return true;
            case 3034:
                kv5 a31 = g17.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    final byte b12 = 2;
                    c(a31, readInt41, new lb7(this) { // from class: ya7
                        public final /* synthetic */ pb7 b;

                        {
                            this.b = this;
                        }

                        @Override // lb7
                        public final void a(v87 v87Var2, int i5) {
                            byte b72 = b12;
                            pb7 pb7Var = this.b;
                            switch (b72) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    break;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    break;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    break;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    break;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    break;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    break;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3035:
                kv5 a32 = g17.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        w97 w97Var4 = (w97) this.a.get();
                        if (w97Var4 != null && !w97Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            final byte b13 = r11 ? (byte) 1 : (byte) 0;
                            R(new Runnable(this) { // from class: va7
                                public final /* synthetic */ pb7 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b14 = b13;
                                    IBinder iBinder = asBinder;
                                    pb7 pb7Var = this.b;
                                    switch (b14) {
                                        case 0:
                                            p97 p97Var = pb7Var.b;
                                            p97Var.H0();
                                            v87 Q = p97Var.Q(iBinder);
                                            if (Q != null) {
                                                p97Var.k0(Q);
                                                break;
                                            }
                                            break;
                                        default:
                                            p97 p97Var2 = pb7Var.b;
                                            v87 Q2 = p97Var2.Q(iBinder);
                                            if (Q2 != null) {
                                                p97Var2.D(Q2);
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
                kv5 a33 = g17.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new bb7(b5)));
                    return true;
                }
                return true;
            case 3037:
                kv5 a34 = g17.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new vw6(new xa7(this, readInt44, (byte) 0), b5));
                    return true;
                }
                return true;
            case 3038:
                kv5 a35 = g17.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new a60(b, readLong3)));
                    return true;
                }
                return true;
            case 3039:
                kv5 a36 = g17.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new vw6(new gg((Object) this, readInt47, readLong4, (byte) 4), b5));
                    return true;
                }
                return true;
            case 3040:
                kv5 a37 = g17.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    final byte b14 = r11 ? (byte) 1 : (byte) 0;
                    c(a37, readInt48, new lb7(this) { // from class: ya7
                        public final /* synthetic */ pb7 b;

                        {
                            this.b = this;
                        }

                        @Override // lb7
                        public final void a(v87 v87Var2, int i5) {
                            byte b72 = b14;
                            pb7 pb7Var = this.b;
                            switch (b72) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    break;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    break;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    break;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    break;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    break;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    break;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3041:
                kv5 a38 = g17.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    final byte b15 = 3;
                    c(a38, readInt49, new lb7(this) { // from class: ya7
                        public final /* synthetic */ pb7 b;

                        {
                            this.b = this;
                        }

                        @Override // lb7
                        public final void a(v87 v87Var2, int i5) {
                            byte b72 = b15;
                            pb7 pb7Var = this.b;
                            switch (b72) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    break;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    break;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    break;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    break;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    break;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    break;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3042:
                kv5 a39 = g17.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new nn6((byte) 28)));
                    return true;
                }
                return true;
            case 3043:
                kv5 a40 = g17.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new nn6((byte) 25)));
                    return true;
                }
                return true;
            case 3044:
                kv5 a41 = g17.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) ebf.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new mt6(this, surface, b3)));
                    return true;
                }
                return true;
            case 3045:
                kv5 a42 = g17.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        w97 w97Var5 = (w97) this.a.get();
                        if (w97Var5 != null && !w97Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) { // from class: va7
                                public final /* synthetic */ pb7 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b142 = b;
                                    IBinder iBinder = asBinder2;
                                    pb7 pb7Var = this.b;
                                    switch (b142) {
                                        case 0:
                                            p97 p97Var = pb7Var.b;
                                            p97Var.H0();
                                            v87 Q = p97Var.Q(iBinder);
                                            if (Q != null) {
                                                p97Var.k0(Q);
                                                break;
                                            }
                                            break;
                                        default:
                                            p97 p97Var2 = pb7Var.b;
                                            v87 Q2 = p97Var2.Q(iBinder);
                                            if (Q2 != null) {
                                                p97Var2.D(Q2);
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
                kv5 a43 = g17.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new lb7(this) { // from class: ya7
                        public final /* synthetic */ pb7 b;

                        {
                            this.b = this;
                        }

                        @Override // lb7
                        public final void a(v87 v87Var2, int i5) {
                            byte b72 = b4;
                            pb7 pb7Var = this.b;
                            switch (b72) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    break;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    break;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    break;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    break;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    break;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    break;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3047:
                kv5 a44 = g17.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new lb7(this) { // from class: ya7
                        public final /* synthetic */ pb7 b;

                        {
                            this.b = this;
                        }

                        @Override // lb7
                        public final void a(v87 v87Var2, int i5) {
                            byte b72 = b3;
                            pb7 pb7Var = this.b;
                            switch (b72) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    break;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    break;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    break;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    break;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    break;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    break;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3048:
                kv5 a45 = g17.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new mt6(this, wkc.b(bundle9), (byte) 4)));
                    } catch (RuntimeException e4) {
                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                    }
                }
                return true;
            case 3049:
                kv5 a46 = g17.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        v0e.g("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new eb7(new bb7(r11 ? (byte) 1 : (byte) 0, ti9.a(bundle10), readString), b));
                        } catch (RuntimeException e5) {
                            v0e.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                        }
                    }
                }
                return true;
            case 3050:
                kv5 a47 = g17.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new eb7(new bb7(ti9.a(bundle11), (byte) 19), b));
                    } catch (RuntimeException e6) {
                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                    }
                }
                return true;
            case 3051:
                kv5 a48 = g17.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new ln0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                return true;
            case 3052:
                kv5 a49 = g17.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new ue(readInt62, b5)));
                    return true;
                }
                return true;
            case 3053:
                kv5 a50 = g17.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new ue(readInt64, b4)));
                    return true;
                }
                return true;
            case 3054:
                kv5 a51 = g17.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z4 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new kx2() { // from class: cb7
                        @Override // kx2
                        public final void accept(Object obj) {
                            ((cw8) obj).G(readInt66, z4);
                        }
                    }));
                    return true;
                }
                return true;
            case 3055:
                kv5 a52 = g17.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new eb7(new mt6(new mb7() { // from class: za7
                        @Override // mb7
                        public final Object i(w97 w97Var42, v87 v87Var2, int i5) {
                            byte b92 = b;
                            Bundle bundle72 = bundle12;
                            switch (b92) {
                                case 0:
                                    try {
                                        return w97Var42.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return l9f.b(e42);
                                    }
                                case 1:
                                    try {
                                        return w97Var42.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return l9f.b(e52);
                                    }
                                case 2:
                                    try {
                                        return w97Var42.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return l9f.b(e62);
                                    }
                                default:
                                    try {
                                        o57 b102 = o57.b(v87Var2.c, bundle72);
                                        w97Var42.t();
                                        w97Var42.t.j0(b102);
                                        return l9f.c(new lra(0));
                                    } catch (RuntimeException e7) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return l9f.b(e7);
                                    }
                            }
                        }
                    }, new xa7(this, readInt68, (byte) 2), b5), b));
                    return true;
                }
                return true;
            case 3056:
                kv5 a53 = g17.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    final byte b16 = r11 ? (byte) 1 : (byte) 0;
                    b(a53, readInt69, 20, new eb7(new mt6(new mb7() { // from class: wa7
                        @Override // mb7
                        public final Object i(w97 w97Var42, v87 v87Var2, int i5) {
                            byte b112 = b16;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b112) {
                                case 0:
                                    try {
                                        uz5 a292 = f51.a(iBinder);
                                        sz5 p = uz5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(g57.a(v87Var2.c, bundle82));
                                            i6++;
                                        }
                                        return w97Var42.k(v87Var2, p.g());
                                    } catch (RuntimeException e42) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return l9f.b(e42);
                                    }
                                case 1:
                                    try {
                                        uz5 a302 = f51.a(iBinder);
                                        sz5 p2 = uz5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(g57.a(v87Var2.c, bundle92));
                                            i6++;
                                        }
                                        return w97Var42.k(v87Var2, p2.g());
                                    } catch (RuntimeException e52) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return l9f.b(e52);
                                    }
                                default:
                                    try {
                                        uz5 a312 = f51.a(iBinder);
                                        sz5 p3 = uz5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(g57.a(v87Var2.c, bundle102));
                                            i6++;
                                        }
                                        return w97Var42.k(v87Var2, p3.g());
                                    } catch (RuntimeException e62) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return l9f.b(e62);
                                    }
                            }
                        }
                    }, new ua7(this, readInt70, readInt71), b5), b));
                    return true;
                }
                return true;
            case 3057:
                kv5 a54 = g17.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                boolean z5 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new t61(b6, e10.a(bundle13), z5)));
                    } catch (RuntimeException e7) {
                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                    }
                }
                return true;
            case 3058:
                kv5 a55 = g17.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new nn6((byte) 24)));
                    return true;
                }
                return true;
            case 3059:
                kv5 a56 = g17.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new bb7(b3)));
                    return true;
                }
                return true;
            case 3060:
                kv5 a57 = g17.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) ebf.a(parcel, creator2);
                Bundle bundle15 = (Bundle) ebf.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    kv5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    kv5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(kv5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                kv5 a58 = g17.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) ebf.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new d11(this, surface2, readInt77, readInt78)));
                    return true;
                }
                return true;
            case 3062:
                kv5 a59 = g17.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new ua7(this, readInt80, readInt81)));
                    return true;
                }
                return true;
            default:
                i57 i57Var = null;
                switch (i) {
                    case 4001:
                        kv5 a60 = g17.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    i57Var = i57.a(bundle16);
                                } catch (RuntimeException e8) {
                                    v0e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                }
                            }
                            d(a60, readInt82, null, 50000, new eb7(new bb7(i57Var, b4), r11 ? (byte) 1 : (byte) 0));
                        }
                        return true;
                    case 4002:
                        kv5 a61 = g17.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                v0e.g("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new eb7(new nn6(readString2, (byte) 29), r11 ? (byte) 1 : (byte) 0));
                            return true;
                        }
                        return true;
                    case 4003:
                        kv5 a62 = g17.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                v0e.g("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                            } else if (readInt85 < 0) {
                                v0e.g("MediaSessionStub", "getChildren(): Ignoring negative page");
                            } else if (readInt86 < 1) {
                                v0e.g("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        i57Var = i57.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                    }
                                }
                                d(a62, readInt84, null, 50003, new eb7(new nn6(readString3, readInt85, readInt86, i57Var), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4004:
                        kv5 a63 = g17.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                v0e.g("MediaSessionStub", "search(): Ignoring empty query");
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        i57Var = i57.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                    }
                                }
                                d(a63, readInt87, null, 50005, new eb7(new bb7((byte) 11, i57Var, readString4), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4005:
                        kv5 a64 = g17.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                v0e.g("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                            } else if (readInt89 < 0) {
                                v0e.g("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                            } else if (readInt90 < 1) {
                                v0e.g("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        i57Var = i57.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                    }
                                }
                                d(a64, readInt88, null, 50006, new eb7(new bb7(readString5, readInt89, readInt90, i57Var), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4006:
                        kv5 a65 = g17.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                v0e.g("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        i57Var = i57.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                    }
                                }
                                d(a65, readInt91, null, 50001, new eb7(new bb7(b2, i57Var, readString6), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4007:
                        kv5 a66 = g17.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                v0e.g("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new eb7(new nn6(readString7, (byte) 22), r11 ? (byte) 1 : (byte) 0));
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
