// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b37 implements k07 {
    public final pn5 a;
    public final int b;

    public b37(pn5 pn5Var, int i) {
        this.a = pn5Var;
        this.b = i;
    }

    @Override // k07
    public final void a(int i, zca zcaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = zcaVar.a();
        on5 on5Var = (on5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            jzh.a(obtain, a);
            jzh.a(obtain, bundle);
            on5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // k07
    public final void b(int i) {
        on5 on5Var = (on5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            on5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // k07
    public final void d(int i, int i2, int i3) {
        on5 on5Var = (on5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            on5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != b37.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((b37) obj).a.asBinder());
    }

    @Override // k07
    public final void f(int i, i66 i66Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(i66.d, i66Var.a);
        bundle.putLong(i66.e, i66Var.b);
        bundle.putBundle(i66.g, i66Var.c.a());
        bundle.putInt(i66.f, 4);
        on5 on5Var = (on5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            jzh.a(obtain, bundle);
            on5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // k07
    public final void g() {
        a9i.a(this.a);
    }

    @Override // k07
    public final void h(int i, jl8 jl8Var) {
        Bundle b = jl8Var.b();
        on5 on5Var = (on5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            jzh.a(obtain, b);
            on5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // k07
    public final void j(int i, yda ydaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(yda.e, ydaVar.a);
        bundle.putBundle(yda.f, ydaVar.b);
        bundle.putLong(yda.g, ydaVar.c);
        lda ldaVar = ydaVar.d;
        if (ldaVar != null) {
            bundle.putBundle(yda.h, ldaVar.a());
        }
        on5 on5Var = (on5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            jzh.a(obtain, bundle);
            on5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // k07
    public final void m(int i, ul8 ul8Var, jl8 jl8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        a7i.q(i2 != 0);
        ?? r3 = (z || !jl8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !jl8Var.a(30);
        pn5 pn5Var = this.a;
        if (i2 < 2) {
            Bundle f = ul8Var.e(jl8Var, z, true).f(i2);
            on5 on5Var = (on5) pn5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                jzh.a(obtain, f);
                obtain.writeInt(r3);
                on5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = ul8Var.e(jl8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(tl8.a, r3);
        bundle.putBoolean(tl8.b, z3);
        on5 on5Var2 = (on5) pn5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            jzh.a(obtain, f2);
            jzh.a(obtain, bundle);
            on5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    @Override // k07
    public final void n(int i, vda vdaVar, boolean z, boolean z2, int i2) {
        Bundle b = vdaVar.a(z, z2).b(i2);
        on5 on5Var = (on5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            jzh.a(obtain, b);
            on5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
