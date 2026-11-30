// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class q17 implements bz6 {
    public final jm5 a;
    public final int b;

    public q17(jm5 jm5Var, int i) {
        this.a = jm5Var;
        this.b = i;
    }

    @Override // bz6
    public final void a(int i, ada adaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = adaVar.a();
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            lte.a(obtain, a);
            lte.a(obtain, bundle);
            im5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // bz6
    public final void b(int i) {
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            im5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // bz6
    public final void c(int i, int i2, int i3) {
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            im5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // bz6
    public final void d(int i, z46 z46Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(z46.d, z46Var.a);
        bundle.putLong(z46.e, z46Var.b);
        bundle.putBundle(z46.g, z46Var.c.a());
        bundle.putInt(z46.f, 4);
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            lte.a(obtain, bundle);
            im5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // bz6
    public final void e() {
        h3f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != q17.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((q17) obj).a.asBinder());
    }

    @Override // bz6
    public final void f(int i, jj8 jj8Var) {
        Bundle b = jj8Var.b();
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            lte.a(obtain, b);
            im5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // bz6
    public final void g(int i, zda zdaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(zda.e, zdaVar.a);
        bundle.putBundle(zda.f, zdaVar.b);
        bundle.putLong(zda.g, zdaVar.c);
        mda mdaVar = zdaVar.d;
        if (mdaVar != null) {
            bundle.putBundle(zda.h, mdaVar.a());
        }
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            lte.a(obtain, bundle);
            im5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // bz6
    public final void h(int i, uj8 uj8Var, jj8 jj8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        u0f.p(i2 != 0);
        ?? r3 = (z || !jj8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !jj8Var.a(30);
        jm5 jm5Var = this.a;
        if (i2 < 2) {
            Bundle f = uj8Var.e(jj8Var, z, true).f(i2);
            im5 im5Var = (im5) jm5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                lte.a(obtain, f);
                obtain.writeInt(r3);
                im5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = uj8Var.e(jj8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(tj8.a, r3);
        bundle.putBoolean(tj8.b, z3);
        im5 im5Var2 = (im5) jm5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            lte.a(obtain, f2);
            lte.a(obtain, bundle);
            im5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // bz6
    public final void i(int i, wda wdaVar, boolean z, boolean z2, int i2) {
        Bundle b = wdaVar.a(z, z2).b(i2);
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            lte.a(obtain, b);
            im5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
