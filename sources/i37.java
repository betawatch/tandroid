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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class i37 extends Binder implements IInterface {
    public final WeakReference a;
    public final oh2 b;
    public final CopyOnWriteArraySet c;
    public vd9 d;
    public be9 e;
    public int f;
    public nr5 i;
    public nr5 j;
    public int k;
    public zye l;
    public h37 m;
    public g37 n;

    public i37(n17 n17Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(n17Var);
        this.b = new oh2(n17Var);
        this.c = new CopyOnWriteArraySet();
        vd9 vd9Var = vd9.r;
        this.d = vd9Var;
        this.e = be9.h;
        this.i = vd9Var;
        this.j = vd9Var;
        this.k = 0;
    }

    public static void W(n17 n17Var, l07 l07Var, int i, yda ydaVar) {
        try {
            k07 k07Var = l07Var.e;
            k07Var.getClass();
            k07Var.j(i, ydaVar);
            n17Var.c.a(true, true);
        } catch (RemoteException e) {
            log.h("MediaSessionStub", "Failed to send result to controller " + l07Var, e);
        }
    }

    public static q56 X(zt2 zt2Var) {
        return new q56(new q56(zt2Var, (byte) 15), (byte) 14);
    }

    public static ib6 e(n17 n17Var, l07 l07Var, int i, f37 f37Var, zt2 zt2Var) {
        if (n17Var.i()) {
            return lr5.b;
        }
        ib6 ib6Var = (ib6) f37Var.m(n17Var, l07Var, i);
        wea weaVar = new wea();
        ib6Var.b(new h17(n17Var, weaVar, zt2Var, ib6Var, (byte) 4), mq3.a);
        return weaVar;
    }

    public final void P(pn5 pn5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        zca zcaVar;
        Bundle p = pjf.p(bundle2);
        if (pn5Var == null || bundle == null || p == null) {
            return;
        }
        try {
            int i2 = bundle.getInt(zca.h, 0);
            if (i2 != 0) {
                zcaVar = new zca(i2);
            } else {
                String string = bundle.getString(zca.i);
                string.getClass();
                Bundle p2 = pjf.p(bundle.getBundle(zca.j));
                if (p2 == null) {
                    p2 = Bundle.EMPTY;
                }
                zcaVar = new zca(string, p2);
            }
            if (!kn2.i(zcaVar.b)) {
                d(pn5Var, i, zcaVar, 0, new x27(new qf6(z, zcaVar, p), (byte) 1));
                return;
            }
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                n17 n17Var = (n17) this.a.get();
                if (n17Var != null && !n17Var.i()) {
                    R(new rg((Object) this, (Object) pn5Var.asBinder(), (Object) zcaVar, (Object) n17Var, i, (Object) pn5Var, (byte) 7));
                }
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        } catch (RuntimeException e) {
            log.h("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    public final void Q(l07 l07Var, int i) {
        S(l07Var, i, 1, X(new jk6(this, l07Var, (byte) 10)));
    }

    public final void R(Runnable runnable) {
        n17 n17Var = (n17) this.a.get();
        if (n17Var != null) {
            pjf.c0(n17Var.l, runnable);
        }
    }

    public final void S(final l07 l07Var, final int i, int i2, final f37 f37Var) {
        WeakReference weakReference = this.a;
        n17 n17Var = (n17) weakReference.get();
        if (n17Var != null) {
            a7i.q(Looper.myLooper() == n17Var.l.getLooper());
        }
        final n17 n17Var2 = (n17) weakReference.get();
        if (n17Var2 == null || n17Var2.i()) {
            return;
        }
        oh2 oh2Var = this.b;
        if (oh2Var.B(l07Var)) {
            if (!oh2Var.C(l07Var, i2)) {
                W(n17Var2, l07Var, i, new yda(-4));
                return;
            }
            fk7 fk7Var = n17Var2.e;
            n17Var2.q(l07Var);
            fk7Var.getClass();
            if (i2 != 27) {
                oh2Var.g(l07Var, i2, new dt2() { // from class: z27
                    @Override // dt2
                    public final ib6 run() {
                        return (ib6) f37.this.m(n17Var2, l07Var, i);
                    }
                });
            } else {
                f37Var.m(n17Var2, l07Var, i);
                oh2Var.g(l07Var, i2, new y27());
            }
        }
    }

    public final void T() {
        this.a.clear();
        oh2 oh2Var = this.b;
        ((WeakReference) oh2Var.d).clear();
        vr5 t = oh2Var.t();
        int size = t.size();
        int i = 0;
        while (i < size) {
            Object obj = t.get(i);
            i++;
            l07 l07Var = (l07) obj;
            oh2Var.I(l07Var);
            k07 k07Var = l07Var.e;
            if (k07Var != null) {
                k07Var.g();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            k07 k07Var2 = ((l07) it.next()).e;
            if (k07Var2 != null) {
                k07Var2.g();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(ml8 ml8Var, HashMap hashMap) {
        String str;
        Object obj = ml8Var.d;
        if (obj == null || hashMap.containsKey(obj) || (str = (String) this.j.get(obj)) == null) {
            return;
        }
        hashMap.put(obj, str);
    }

    public final void V(ml8 ml8Var, HashMap hashMap) {
        String str;
        Object obj = ml8Var.a;
        if (obj == null || hashMap.containsKey(obj) || (str = (String) this.i.get(obj)) == null) {
            return;
        }
        hashMap.put(obj, str);
    }

    public final void Y(pn5 pn5Var, int i, Bundle bundle, boolean z) {
        if (pn5Var == null || bundle == null) {
            return;
        }
        b(pn5Var, i, 31, new x27(new jk6(new y51(bundle, z, (byte) 9), new u27((byte) 15), (byte) 8), (byte) 1));
    }

    public final void Z(pn5 pn5Var, int i, IBinder iBinder, boolean z) {
        if (pn5Var == null || iBinder == null) {
            return;
        }
        b(pn5Var, i, 20, new x27(new jk6(new y51(iBinder, z, (byte) 11), new u27((byte) 15), (byte) 8), (byte) 1));
    }

    public final ml8 a(ml8 ml8Var) {
        Object obj;
        Object obj2 = ml8Var.a;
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
        int i = ml8Var.b;
        Object obj3 = obj;
        ww6 ww6Var = ml8Var.c;
        Object obj4 = ml8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new ml8(obj2, i, ww6Var, obj3, ml8Var.e, ml8Var.f, ml8Var.g, ml8Var.h, ml8Var.i);
    }

    public final ul8 a0(ul8 ul8Var) {
        h37 h37Var;
        r8f r8fVar;
        boolean z;
        zye zyeVar = ul8Var.j;
        ml8 ml8Var = ul8Var.d;
        ml8 ml8Var2 = ul8Var.e;
        vda vdaVar = ul8Var.c;
        if (zyeVar.p()) {
            return ul8Var;
        }
        if (!Objects.equals(this.l, zyeVar) || (h37Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            yye yyeVar = new yye();
            for (int i = 0; i < zyeVar.o(); i++) {
                zyeVar.n(i, yyeVar);
                Object obj = yyeVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(yyeVar.a);
                    Object obj2 = yyeVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = pjf.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            wye wyeVar = new wye();
            for (int i3 = 0; i3 < zyeVar.h(); i3++) {
                zyeVar.f(i3, wyeVar, true);
                Object obj3 = wyeVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(wyeVar.b);
                    Object obj4 = wyeVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = pjf.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = wyeVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(wyeVar.a);
                    Object obj6 = wyeVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = pjf.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(vdaVar.a, hashMap);
            V(ml8Var, hashMap);
            V(ml8Var2, hashMap);
            U(vdaVar.a, hashMap2);
            U(ml8Var, hashMap2);
            U(ml8Var2, hashMap2);
            this.i = nr5.j(hashMap);
            this.j = nr5.j(hashMap2);
            this.l = zyeVar;
            h37Var = new h37(zyeVar, this.i, this.j);
            this.m = h37Var;
        }
        vda vdaVar2 = new vda(a(vdaVar.a), vdaVar.b, vdaVar.c, vdaVar.d, vdaVar.e, vdaVar.f, vdaVar.g, vdaVar.h, vdaVar.i, vdaVar.j);
        ml8 a = a(ml8Var);
        ml8 a2 = a(ml8Var2);
        n74 n74Var = ul8Var.a;
        int i6 = ul8Var.b;
        int i7 = ul8Var.f;
        xk8 xk8Var = ul8Var.g;
        int i8 = ul8Var.h;
        boolean z2 = ul8Var.i;
        int i9 = ul8Var.k;
        dpf dpfVar = ul8Var.l;
        ex6 ex6Var = ul8Var.m;
        float f = ul8Var.n;
        float f2 = ul8Var.o;
        int i10 = ul8Var.p;
        i10 i10Var = ul8Var.q;
        w43 w43Var = ul8Var.r;
        qg3 qg3Var = ul8Var.s;
        int i11 = ul8Var.t;
        boolean z3 = ul8Var.u;
        boolean z4 = ul8Var.v;
        int i12 = ul8Var.w;
        boolean z5 = ul8Var.x;
        boolean z6 = ul8Var.y;
        int i13 = ul8Var.z;
        int i14 = ul8Var.A;
        ex6 ex6Var2 = ul8Var.B;
        long j = ul8Var.C;
        long j2 = ul8Var.D;
        long j3 = ul8Var.E;
        t8f t8fVar = ul8Var.F;
        r8f r8fVar2 = ul8Var.G;
        if (h37Var.p()) {
            r8fVar = r8fVar2;
        } else {
            r8fVar = r8fVar2;
            if (vdaVar2.a.b >= h37Var.e.o()) {
                z = false;
                a7i.q(z);
                return new ul8(n74Var, i6, vdaVar2, a, a2, i7, xk8Var, i8, z2, dpfVar, h37Var, i9, ex6Var, f, f2, i10Var, i10, w43Var, qg3Var, i11, z3, z4, i12, i13, i14, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
            }
        }
        z = true;
        a7i.q(z);
        return new ul8(n74Var, i6, vdaVar2, a, a2, i7, xk8Var, i8, z2, dpfVar, h37Var, i9, ex6Var, f, f2, i10Var, i10, w43Var, qg3Var, i11, z3, z4, i12, i13, i14, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
    }

    public final void b(pn5 pn5Var, int i, int i2, f37 f37Var) {
        c(pn5Var, i, new w74(this, i2, f37Var));
    }

    public final ul8 b0(ul8 ul8Var) {
        vr5 vr5Var = ul8Var.F.a;
        mr5 mr5Var = new mr5(4, (byte) 6);
        yq yqVar = new yq(4, (byte) 6);
        for (int i = 0; i < vr5Var.size(); i++) {
            i8f i8fVar = ((s8f) vr5Var.get(i)).b;
            String str = i8fVar.b;
            String str2 = (String) this.d.get(i8fVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = pjf.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            mr5Var.J(i8fVar, str2);
            yqVar.y(str, str2);
        }
        this.d = mr5Var.H();
        this.e = yqVar.e(false);
        tr5 p = vr5.p();
        for (int i3 = 0; i3 < vr5Var.size(); i3++) {
            s8f s8fVar = (s8f) vr5Var.get(i3);
            p.c(new s8f(c0(s8fVar.b), s8fVar.c, s8fVar.d, s8fVar.e));
        }
        ul8 a = ul8Var.a(new t8f(p.g()));
        r8f r8fVar = a.G;
        if (r8fVar.H.isEmpty()) {
            return a;
        }
        q8f c = r8fVar.a().c();
        vgf it = r8fVar.H.values().iterator();
        while (it.hasNext()) {
            o8f o8fVar = (o8f) it.next();
            c.a(new o8f(c0(o8fVar.a), o8fVar.b));
        }
        return a.d(c.b());
    }

    public final void c(pn5 pn5Var, int i, e37 e37Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            n17 n17Var = (n17) this.a.get();
            if (n17Var != null && !n17Var.i()) {
                R(new l76((Object) this, (Object) pn5Var.asBinder(), (Object) e37Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final i8f c0(i8f i8fVar) {
        String str = (String) this.d.get(i8fVar);
        if (str == null) {
            str = i8fVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = i8fVar.a;
            qq4[] qq4VarArr = i8fVar.d;
            if (i >= i2) {
                return new i8f(str, qq4VarArr);
            }
            if (qq4VarArr[i].n != null) {
                qq4[] qq4VarArr2 = new qq4[i2];
                for (int i3 = 0; i3 < i8fVar.a; i3++) {
                    qq4 qq4Var = qq4VarArr[i3];
                    String str2 = qq4Var.n;
                    String str3 = str2 != null ? (String) this.e.get(str2) : null;
                    if (str3 != null) {
                        pq4 a = qq4Var.a();
                        a.m = str3;
                        qq4VarArr2[i3] = new qq4(a);
                    } else {
                        qq4VarArr2[i3] = qq4Var;
                    }
                }
                return new i8f(str, qq4VarArr2);
            }
            i++;
        }
    }

    public final void d(pn5 pn5Var, final int i, final zca zcaVar, final int i2, final f37 f37Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final n17 n17Var = (n17) this.a.get();
            if (n17Var != null && !n17Var.i()) {
                final IBinder asBinder = pn5Var.asBinder();
                R(new Runnable() { // from class: w27
                    @Override // java.lang.Runnable
                    public final void run() {
                        oh2 oh2Var = i37.this.b;
                        l07 u = oh2Var.u(asBinder);
                        if (u == null || !oh2Var.B(u)) {
                            return;
                        }
                        zca zcaVar2 = zcaVar;
                        n17 n17Var2 = n17Var;
                        int i3 = i;
                        if (zcaVar2 != null) {
                            if (!oh2Var.E(u, zcaVar2)) {
                                i37.W(n17Var2, u, i3, new yda(-4));
                                return;
                            }
                        } else if (!oh2Var.D(u, i2)) {
                            i37.W(n17Var2, u, i3, new yda(-4));
                            return;
                        }
                        f37Var.m(n17Var2, u, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(l07 l07Var, yl8 yl8Var, int i) {
        if (yl8Var.m0(17)) {
            oh2 oh2Var = this.b;
            if (!oh2Var.C(l07Var, 17) && oh2Var.C(l07Var, 16)) {
                return yl8Var.l0() + i;
            }
        }
        return i;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        pn5 pn5Var;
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
                pn5 a = vs6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new rc(readFloat, (byte) 4)));
                }
                return true;
            case 3003:
                pn5 a2 = vs6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new zf(readInt3, b5)));
                    return true;
                }
                return true;
            case 3004:
                pn5 a3 = vs6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new qf6((byte) 27)));
                    return true;
                }
                return true;
            case 3005:
                pn5 a4 = vs6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new u27((byte) 1)));
                    return true;
                }
                return true;
            case 3006:
                pn5 a5 = vs6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                r11 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new v74((byte) 4, r11)));
                    return true;
                }
                return true;
            case 3007:
                Y(vs6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) pzh.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                pn5 a6 = vs6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new x27(new jk6(new g02(bundle2, readLong, b5), new u27((byte) 15), (byte) 8), b));
                    return true;
                }
                return true;
            case 3009:
                Y(vs6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) pzh.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(vs6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(vs6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                pn5 a7 = vs6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new x27(new jk6(new eh((Object) readStrongBinder, readInt9, readLong2, (byte) 5), new u27((byte) 15), (byte) 8), b));
                    return true;
                }
                return true;
            case 3013:
                pn5 a8 = vs6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new v74((byte) 3, z2)));
                    return true;
                }
                return true;
            case 3014:
                pn5 a9 = vs6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        yda a10 = yda.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            n17 n17Var = (n17) this.a.get();
                            if (n17Var != null && !n17Var.i()) {
                                R(new l76((Object) this, (Object) a9.asBinder(), readInt11, (Object) a10, (byte) 4));
                            }
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        log.h("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                    }
                }
                return true;
            case 3015:
                pn5 a11 = vs6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                n17 n17Var2 = (n17) weakReference.get();
                if (a11 == null || bundle4 == null || n17Var2 == null) {
                    a9i.a(a11);
                } else {
                    try {
                        Context context = n17Var2.f;
                        ft2 a12 = ft2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            log.g("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            a9i.a(a11);
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            h27 h27Var = new h27(str, callingPid, callingUid);
                            boolean j0 = tq9.i0(context).j0(h27Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            l07 l07Var = new l07(h27Var, i3, i4, j0, new b37(a11, i4), a12.e);
                            n17 n17Var3 = (n17) weakReference.get();
                            if (n17Var3 == null || n17Var3.i()) {
                                a9i.a(a11);
                            } else {
                                this.c.add(l07Var);
                                pjf.c0(n17Var3.l, new h17(this, n17Var3, l07Var, a11));
                            }
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        log.h("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                    }
                }
                return true;
            case 3016:
                pn5 a13 = vs6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) pzh.a(parcel, creator), (Bundle) pzh.a(parcel, creator), false);
                return true;
            case 3017:
                pn5 a14 = vs6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new zf(readInt14, b4)));
                    return true;
                }
                return true;
            case 3018:
                pn5 a15 = vs6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new v74(b3, z3)));
                    return true;
                }
                return true;
            case 3019:
                pn5 a16 = vs6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new q56(new q27(this, readInt17, (byte) 4), (byte) 14));
                    return true;
                }
                return true;
            case 3020:
                pn5 a17 = vs6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new q56(new n27(this, readInt19, readInt20), (byte) 14));
                    return true;
                }
                return true;
            case 3021:
                pn5 a18 = vs6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new u27((byte) 10)));
                    return true;
                }
                return true;
            case 3022:
                pn5 a19 = vs6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new fn0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                return true;
            case 3023:
                pn5 a20 = vs6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new zt2() { // from class: t27
                        @Override // zt2
                        public final void accept(Object obj) {
                            ((yl8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                return true;
            case 3024:
                pn5 a21 = vs6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new e37(this) { // from class: r27
                        public final /* synthetic */ i37 b;

                        {
                            this.b = this;
                        }

                        @Override // e37
                        public final void a(l07 l07Var2, int i5) {
                            byte b7 = b;
                            i37 i37Var = this.b;
                            switch (b7) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    break;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    break;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    break;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    break;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    break;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    break;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3025:
                pn5 a22 = vs6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    final byte b7 = 4;
                    c(a22, readInt30, new e37(this) { // from class: r27
                        public final /* synthetic */ i37 b;

                        {
                            this.b = this;
                        }

                        @Override // e37
                        public final void a(l07 l07Var2, int i5) {
                            byte b72 = b7;
                            i37 i37Var = this.b;
                            switch (b72) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    break;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    break;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    break;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    break;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    break;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    break;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3026:
                pn5 a23 = vs6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new u27((byte) 8)));
                    return true;
                }
                return true;
            case 3027:
                pn5 a24 = vs6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new q56(new xk8(bundle5.getFloat(xk8.e, 1.0f), bundle5.getFloat(xk8.f, 1.0f)), (byte) 13)));
                    } catch (RuntimeException e3) {
                        log.h("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                    }
                }
                return true;
            case 3028:
                pn5 a25 = vs6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new rc(readFloat2, (byte) 3)));
                    return true;
                }
                return true;
            case 3029:
                pn5 a26 = vs6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new x27(new jk6(new f37() { // from class: s27
                        @Override // f37
                        public final Object m(n17 n17Var4, l07 l07Var2, int i5) {
                            byte b8 = b6;
                            Bundle bundle7 = bundle6;
                            switch (b8) {
                                case 0:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return hyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return hyh.b(e5);
                                    }
                                case 2:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return hyh.b(e6);
                                    }
                                default:
                                    try {
                                        ex6 b9 = ex6.b(l07Var2.c, bundle7);
                                        n17Var4.t();
                                        n17Var4.t.j0(b9);
                                        return hyh.c(new yda(0));
                                    } catch (RuntimeException e7) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return hyh.b(e7);
                                    }
                            }
                        }
                    }, new u27((byte) 3), b4), b));
                    return true;
                }
                return true;
            case 3030:
                pn5 a27 = vs6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    final byte b8 = r11 ? (byte) 1 : (byte) 0;
                    b(a27, readInt35, 20, new x27(new jk6(new f37() { // from class: s27
                        @Override // f37
                        public final Object m(n17 n17Var4, l07 l07Var2, int i5) {
                            byte b82 = b8;
                            Bundle bundle72 = bundle7;
                            switch (b82) {
                                case 0:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return hyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return hyh.b(e5);
                                    }
                                case 2:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return hyh.b(e6);
                                    }
                                default:
                                    try {
                                        ex6 b9 = ex6.b(l07Var2.c, bundle72);
                                        n17Var4.t();
                                        n17Var4.t.j0(b9);
                                        return hyh.c(new yda(0));
                                    } catch (RuntimeException e7) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return hyh.b(e7);
                                    }
                            }
                        }
                    }, new q27(this, readInt36, (byte) 1), b4), b));
                    return true;
                }
                return true;
            case 3031:
                pn5 a28 = vs6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new x27(new jk6(new f37() { // from class: p27
                        @Override // f37
                        public final Object m(n17 n17Var4, l07 l07Var2, int i5) {
                            byte b9 = b6;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b9) {
                                case 0:
                                    try {
                                        vr5 a29 = l41.a(iBinder);
                                        tr5 p = vr5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(ww6.a(l07Var2.c, bundle8));
                                            i6++;
                                        }
                                        return n17Var4.k(l07Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return hyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        vr5 a30 = l41.a(iBinder);
                                        tr5 p2 = vr5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(ww6.a(l07Var2.c, bundle9));
                                            i6++;
                                        }
                                        return n17Var4.k(l07Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return hyh.b(e5);
                                    }
                                default:
                                    try {
                                        vr5 a31 = l41.a(iBinder);
                                        tr5 p3 = vr5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(ww6.a(l07Var2.c, bundle10));
                                            i6++;
                                        }
                                        return n17Var4.k(l07Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return hyh.b(e6);
                                    }
                            }
                        }
                    }, new u27((byte) 2), b4), b));
                    return true;
                }
                return true;
            case 3032:
                pn5 a29 = vs6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new x27(new jk6(new f37() { // from class: p27
                        @Override // f37
                        public final Object m(n17 n17Var4, l07 l07Var2, int i5) {
                            byte b9 = b;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b9) {
                                case 0:
                                    try {
                                        vr5 a292 = l41.a(iBinder);
                                        tr5 p = vr5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(ww6.a(l07Var2.c, bundle8));
                                            i6++;
                                        }
                                        return n17Var4.k(l07Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return hyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        vr5 a30 = l41.a(iBinder);
                                        tr5 p2 = vr5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(ww6.a(l07Var2.c, bundle9));
                                            i6++;
                                        }
                                        return n17Var4.k(l07Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return hyh.b(e5);
                                    }
                                default:
                                    try {
                                        vr5 a31 = l41.a(iBinder);
                                        tr5 p3 = vr5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(ww6.a(l07Var2.c, bundle10));
                                            i6++;
                                        }
                                        return n17Var4.k(l07Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return hyh.b(e6);
                                    }
                            }
                        }
                    }, new q27(this, readInt39, (byte) 3), b4), b));
                    return true;
                }
                return true;
            case 3033:
                pn5 a30 = vs6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    final byte b9 = 3;
                    b(a30, readInt40, 19, new x27(new f37() { // from class: s27
                        @Override // f37
                        public final Object m(n17 n17Var4, l07 l07Var2, int i5) {
                            byte b82 = b9;
                            Bundle bundle72 = bundle8;
                            switch (b82) {
                                case 0:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return hyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return hyh.b(e5);
                                    }
                                case 2:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return hyh.b(e6);
                                    }
                                default:
                                    try {
                                        ex6 b92 = ex6.b(l07Var2.c, bundle72);
                                        n17Var4.t();
                                        n17Var4.t.j0(b92);
                                        return hyh.c(new yda(0));
                                    } catch (RuntimeException e7) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return hyh.b(e7);
                                    }
                            }
                        }
                    }, b));
                    return true;
                }
                return true;
            case 3034:
                pn5 a31 = vs6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new e37(this) { // from class: r27
                        public final /* synthetic */ i37 b;

                        {
                            this.b = this;
                        }

                        @Override // e37
                        public final void a(l07 l07Var2, int i5) {
                            byte b72 = b6;
                            i37 i37Var = this.b;
                            switch (b72) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    break;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    break;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    break;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    break;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    break;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    break;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3035:
                pn5 a32 = vs6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        n17 n17Var4 = (n17) this.a.get();
                        if (n17Var4 != null && !n17Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            final byte b10 = r11 ? (byte) 1 : (byte) 0;
                            R(new Runnable(this) { // from class: o27
                                public final /* synthetic */ i37 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b11 = b10;
                                    IBinder iBinder = asBinder;
                                    i37 i37Var = this.b;
                                    switch (b11) {
                                        case 0:
                                            oh2 oh2Var = i37Var.b;
                                            oh2Var.O();
                                            l07 u = oh2Var.u(iBinder);
                                            if (u != null) {
                                                oh2Var.I(u);
                                                break;
                                            }
                                            break;
                                        default:
                                            oh2 oh2Var2 = i37Var.b;
                                            l07 u2 = oh2Var2.u(iBinder);
                                            if (u2 != null) {
                                                oh2Var2.q(u2);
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
                pn5 a33 = vs6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new u27((byte) 7)));
                    return true;
                }
                return true;
            case 3037:
                pn5 a34 = vs6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new q56(new q27(this, readInt44, (byte) 0), (byte) 14));
                    return true;
                }
                return true;
            case 3038:
                pn5 a35 = vs6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new e60(b, readLong3)));
                    return true;
                }
                return true;
            case 3039:
                pn5 a36 = vs6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new q56(new eh((Object) this, readInt47, readLong4, (byte) 4), (byte) 14));
                    return true;
                }
                return true;
            case 3040:
                pn5 a37 = vs6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    final byte b11 = r11 ? (byte) 1 : (byte) 0;
                    c(a37, readInt48, new e37(this) { // from class: r27
                        public final /* synthetic */ i37 b;

                        {
                            this.b = this;
                        }

                        @Override // e37
                        public final void a(l07 l07Var2, int i5) {
                            byte b72 = b11;
                            i37 i37Var = this.b;
                            switch (b72) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    break;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    break;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    break;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    break;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    break;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    break;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3041:
                pn5 a38 = vs6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    final byte b12 = 3;
                    c(a38, readInt49, new e37(this) { // from class: r27
                        public final /* synthetic */ i37 b;

                        {
                            this.b = this;
                        }

                        @Override // e37
                        public final void a(l07 l07Var2, int i5) {
                            byte b72 = b12;
                            i37 i37Var = this.b;
                            switch (b72) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    break;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    break;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    break;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    break;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    break;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    break;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3042:
                pn5 a39 = vs6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new qf6((byte) 28)));
                    return true;
                }
                return true;
            case 3043:
                pn5 a40 = vs6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new qf6((byte) 25)));
                    return true;
                }
                return true;
            case 3044:
                pn5 a41 = vs6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) pzh.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new jk6(this, surface, (byte) 7)));
                    return true;
                }
                return true;
            case 3045:
                pn5 a42 = vs6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        n17 n17Var5 = (n17) this.a.get();
                        if (n17Var5 != null && !n17Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) { // from class: o27
                                public final /* synthetic */ i37 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b112 = b;
                                    IBinder iBinder = asBinder2;
                                    i37 i37Var = this.b;
                                    switch (b112) {
                                        case 0:
                                            oh2 oh2Var = i37Var.b;
                                            oh2Var.O();
                                            l07 u = oh2Var.u(iBinder);
                                            if (u != null) {
                                                oh2Var.I(u);
                                                break;
                                            }
                                            break;
                                        default:
                                            oh2 oh2Var2 = i37Var.b;
                                            l07 u2 = oh2Var2.u(iBinder);
                                            if (u2 != null) {
                                                oh2Var2.q(u2);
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
                pn5 a43 = vs6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new e37(this) { // from class: r27
                        public final /* synthetic */ i37 b;

                        {
                            this.b = this;
                        }

                        @Override // e37
                        public final void a(l07 l07Var2, int i5) {
                            byte b72 = b2;
                            i37 i37Var = this.b;
                            switch (b72) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    break;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    break;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    break;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    break;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    break;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    break;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3047:
                pn5 a44 = vs6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new e37(this) { // from class: r27
                        public final /* synthetic */ i37 b;

                        {
                            this.b = this;
                        }

                        @Override // e37
                        public final void a(l07 l07Var2, int i5) {
                            byte b72 = b3;
                            i37 i37Var = this.b;
                            switch (b72) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    break;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    break;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    break;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    break;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    break;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    break;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3048:
                pn5 a45 = vs6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new jk6(this, r8f.b(bundle9), b2)));
                    } catch (RuntimeException e4) {
                        log.h("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                    }
                }
                return true;
            case 3049:
                pn5 a46 = vs6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        log.g("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new x27(new u27(readString, s79.a(bundle10), (byte) 0), b));
                        } catch (RuntimeException e5) {
                            log.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                        }
                    }
                }
                return true;
            case 3050:
                pn5 a47 = vs6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new x27(new u27(s79.a(bundle11), (byte) 19), b));
                    } catch (RuntimeException e6) {
                        log.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                    }
                }
                return true;
            case 3051:
                pn5 a48 = vs6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new fn0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                return true;
            case 3052:
                pn5 a49 = vs6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new zf(readInt62, (byte) 8)));
                    return true;
                }
                return true;
            case 3053:
                pn5 a50 = vs6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new zf(readInt64, (byte) 7)));
                    return true;
                }
                return true;
            case 3054:
                pn5 a51 = vs6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z4 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new zt2() { // from class: v27
                        @Override // zt2
                        public final void accept(Object obj) {
                            ((yl8) obj).G(readInt66, z4);
                        }
                    }));
                    return true;
                }
                return true;
            case 3055:
                pn5 a52 = vs6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new x27(new jk6(new f37() { // from class: s27
                        @Override // f37
                        public final Object m(n17 n17Var42, l07 l07Var2, int i5) {
                            byte b82 = b;
                            Bundle bundle72 = bundle12;
                            switch (b82) {
                                case 0:
                                    try {
                                        return n17Var42.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return hyh.b(e42);
                                    }
                                case 1:
                                    try {
                                        return n17Var42.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return hyh.b(e52);
                                    }
                                case 2:
                                    try {
                                        return n17Var42.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return hyh.b(e62);
                                    }
                                default:
                                    try {
                                        ex6 b92 = ex6.b(l07Var2.c, bundle72);
                                        n17Var42.t();
                                        n17Var42.t.j0(b92);
                                        return hyh.c(new yda(0));
                                    } catch (RuntimeException e7) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return hyh.b(e7);
                                    }
                            }
                        }
                    }, new q27(this, readInt68, (byte) 2), b4), b));
                    return true;
                }
                return true;
            case 3056:
                pn5 a53 = vs6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    final byte b13 = r11 ? (byte) 1 : (byte) 0;
                    b(a53, readInt69, 20, new x27(new jk6(new f37() { // from class: p27
                        @Override // f37
                        public final Object m(n17 n17Var42, l07 l07Var2, int i5) {
                            byte b92 = b13;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b92) {
                                case 0:
                                    try {
                                        vr5 a292 = l41.a(iBinder);
                                        tr5 p = vr5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(ww6.a(l07Var2.c, bundle82));
                                            i6++;
                                        }
                                        return n17Var42.k(l07Var2, p.g());
                                    } catch (RuntimeException e42) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return hyh.b(e42);
                                    }
                                case 1:
                                    try {
                                        vr5 a302 = l41.a(iBinder);
                                        tr5 p2 = vr5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(ww6.a(l07Var2.c, bundle92));
                                            i6++;
                                        }
                                        return n17Var42.k(l07Var2, p2.g());
                                    } catch (RuntimeException e52) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return hyh.b(e52);
                                    }
                                default:
                                    try {
                                        vr5 a312 = l41.a(iBinder);
                                        tr5 p3 = vr5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(ww6.a(l07Var2.c, bundle102));
                                            i6++;
                                        }
                                        return n17Var42.k(l07Var2, p3.g());
                                    } catch (RuntimeException e62) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return hyh.b(e62);
                                    }
                            }
                        }
                    }, new n27(this, readInt70, readInt71), b4), b));
                    return true;
                }
                return true;
            case 3057:
                pn5 a54 = vs6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                boolean z5 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new y51(i10.a(bundle13), z5, b5)));
                    } catch (RuntimeException e7) {
                        log.h("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                    }
                }
                return true;
            case 3058:
                pn5 a55 = vs6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new qf6((byte) 24)));
                    return true;
                }
                return true;
            case 3059:
                pn5 a56 = vs6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new u27((byte) 5)));
                    return true;
                }
                return true;
            case 3060:
                pn5 a57 = vs6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) pzh.a(parcel, creator2);
                Bundle bundle15 = (Bundle) pzh.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    pn5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    pn5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(pn5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                pn5 a58 = vs6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) pzh.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new l01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                return true;
            case 3062:
                pn5 a59 = vs6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new n27(this, readInt80, readInt81)));
                    return true;
                }
                return true;
            default:
                yw6 yw6Var = null;
                switch (i) {
                    case 4001:
                        pn5 a60 = vs6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    yw6Var = yw6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    log.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                }
                            }
                            d(a60, readInt82, null, 50000, new x27(new u27(yw6Var, (byte) 6), r11 ? (byte) 1 : (byte) 0));
                        }
                        return true;
                    case 4002:
                        pn5 a61 = vs6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                log.g("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new x27(new qf6(readString2, (byte) 29), r11 ? (byte) 1 : (byte) 0));
                            return true;
                        }
                        return true;
                    case 4003:
                        pn5 a62 = vs6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                log.g("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                            } else if (readInt85 < 0) {
                                log.g("MediaSessionStub", "getChildren(): Ignoring negative page");
                            } else if (readInt86 < 1) {
                                log.g("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        yw6Var = yw6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                    }
                                }
                                d(a62, readInt84, null, 50003, new x27(new qf6(readString3, readInt85, readInt86, yw6Var), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4004:
                        pn5 a63 = vs6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                log.g("MediaSessionStub", "search(): Ignoring empty query");
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        yw6Var = yw6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                    }
                                }
                                d(a63, readInt87, null, 50005, new x27(new u27(readString4, yw6Var, (byte) 11), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4005:
                        pn5 a64 = vs6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                log.g("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                            } else if (readInt89 < 0) {
                                log.g("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                            } else if (readInt90 < 1) {
                                log.g("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        yw6Var = yw6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                    }
                                }
                                d(a64, readInt88, null, 50006, new x27(new u27(readString5, readInt89, readInt90, yw6Var), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4006:
                        pn5 a65 = vs6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                log.g("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        yw6Var = yw6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                    }
                                }
                                d(a65, readInt91, null, 50001, new x27(new u27(readString6, yw6Var, (byte) 9), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4007:
                        pn5 a66 = vs6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                log.g("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new x27(new qf6(readString7, (byte) 22), r11 ? (byte) 1 : (byte) 0));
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
