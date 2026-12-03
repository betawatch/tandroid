// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class h37 implements s07 {
    public final ao5 a;
    public final int b;

    public h37(ao5 ao5Var, int i) {
        this.a = ao5Var;
        this.b = i;
    }

    @Override // s07
    public final void a(int i, tea teaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = teaVar.a();
        zn5 zn5Var = (zn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mve.a(obtain, a);
            mve.a(obtain, bundle);
            zn5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // s07
    public final void b(int i) {
        zn5 zn5Var = (zn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            zn5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // s07
    public final void c(int i, int i2, int i3) {
        zn5 zn5Var = (zn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            zn5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // s07
    public final void d(int i, q66 q66Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(q66.d, q66Var.a);
        bundle.putLong(q66.e, q66Var.b);
        bundle.putBundle(q66.g, q66Var.c.a());
        bundle.putInt(q66.f, 4);
        zn5 zn5Var = (zn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mve.a(obtain, bundle);
            zn5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // s07
    public final void e() {
        i5f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != h37.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((h37) obj).a.asBinder());
    }

    @Override // s07
    public final void f(int i, el8 el8Var) {
        Bundle b = el8Var.b();
        zn5 zn5Var = (zn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mve.a(obtain, b);
            zn5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // s07
    public final void g(int i, sfa sfaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(sfa.e, sfaVar.a);
        bundle.putBundle(sfa.f, sfaVar.b);
        bundle.putLong(sfa.g, sfaVar.c);
        ffa ffaVar = sfaVar.d;
        if (ffaVar != null) {
            bundle.putBundle(sfa.h, ffaVar.a());
        }
        zn5 zn5Var = (zn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mve.a(obtain, bundle);
            zn5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // s07
    public final void h(int i, pl8 pl8Var, el8 el8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        v2f.p(i2 != 0);
        ?? r3 = (z || !el8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !el8Var.a(30);
        ao5 ao5Var = this.a;
        if (i2 < 2) {
            Bundle f = pl8Var.e(el8Var, z, true).f(i2);
            zn5 zn5Var = (zn5) ao5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                mve.a(obtain, f);
                obtain.writeInt(r3);
                zn5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = pl8Var.e(el8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(ol8.a, r3);
        bundle.putBoolean(ol8.b, z3);
        zn5 zn5Var2 = (zn5) ao5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mve.a(obtain, f2);
            mve.a(obtain, bundle);
            zn5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // s07
    public final void i(int i, pfa pfaVar, boolean z, boolean z2, int i2) {
        Bundle b = pfaVar.a(z, z2).b(i2);
        zn5 zn5Var = (zn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mve.a(obtain, b);
            zn5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
