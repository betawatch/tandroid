// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class i17 implements ty6 {
    public final am5 a;
    public final int b;

    public i17(am5 am5Var, int i) {
        this.a = am5Var;
        this.b = i;
    }

    @Override // ty6
    public final void a(int i, aca acaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = acaVar.a();
        zl5 zl5Var = (zl5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ase.a(obtain, a);
            ase.a(obtain, bundle);
            zl5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // ty6
    public final void b(int i) {
        zl5 zl5Var = (zl5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            zl5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // ty6
    public final void c(int i, int i2, int i3) {
        zl5 zl5Var = (zl5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            zl5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // ty6
    public final void d(int i, r46 r46Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(r46.d, r46Var.a);
        bundle.putLong(r46.e, r46Var.b);
        bundle.putBundle(r46.g, r46Var.c.a());
        bundle.putInt(r46.f, 4);
        zl5 zl5Var = (zl5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ase.a(obtain, bundle);
            zl5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // ty6
    public final void e() {
        z1f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != i17.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((i17) obj).a.asBinder());
    }

    @Override // ty6
    public final void f(int i, ki8 ki8Var) {
        Bundle b = ki8Var.b();
        zl5 zl5Var = (zl5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ase.a(obtain, b);
            zl5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // ty6
    public final void g(int i, zca zcaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(zca.e, zcaVar.a);
        bundle.putBundle(zca.f, zcaVar.b);
        bundle.putLong(zca.g, zcaVar.c);
        mca mcaVar = zcaVar.d;
        if (mcaVar != null) {
            bundle.putBundle(zca.h, mcaVar.a());
        }
        zl5 zl5Var = (zl5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ase.a(obtain, bundle);
            zl5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // ty6
    public final void h(int i, vi8 vi8Var, ki8 ki8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        kze.p(i2 != 0);
        ?? r3 = (z || !ki8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !ki8Var.a(30);
        am5 am5Var = this.a;
        if (i2 < 2) {
            Bundle f = vi8Var.e(ki8Var, z, true).f(i2);
            zl5 zl5Var = (zl5) am5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                ase.a(obtain, f);
                obtain.writeInt(r3);
                zl5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = vi8Var.e(ki8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(ui8.a, r3);
        bundle.putBoolean(ui8.b, z3);
        zl5 zl5Var2 = (zl5) am5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ase.a(obtain, f2);
            ase.a(obtain, bundle);
            zl5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // ty6
    public final void i(int i, wca wcaVar, boolean z, boolean z2, int i2) {
        Bundle b = wcaVar.a(z, z2).b(i2);
        zl5 zl5Var = (zl5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ase.a(obtain, b);
            zl5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
