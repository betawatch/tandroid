// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nc7 implements y97 {
    public final iw5 a;
    public final int b;

    public nc7(iw5 iw5Var, int i) {
        this.a = iw5Var;
        this.b = i;
    }

    @Override // y97
    public final void a(int i, vra vraVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = vraVar.a();
        hw5 hw5Var = (hw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            wwg.a(obtain, a);
            wwg.a(obtain, bundle);
            hw5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // y97
    public final void b(int i) {
        hw5 hw5Var = (hw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            hw5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // y97
    public final void c(int i, int i2, int i3) {
        hw5 hw5Var = (hw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            hw5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // y97
    public final void d(int i, rf6 rf6Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(rf6.d, rf6Var.a);
        bundle.putLong(rf6.e, rf6Var.b);
        bundle.putBundle(rf6.g, rf6Var.c.a());
        bundle.putInt(rf6.f, 4);
        hw5 hw5Var = (hw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            wwg.a(obtain, bundle);
            hw5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // y97
    public final void e() {
        t6h.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != nc7.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((nc7) obj).a.asBinder());
    }

    @Override // y97
    public final void f(int i, vw8 vw8Var) {
        Bundle b = vw8Var.b();
        hw5 hw5Var = (hw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            wwg.a(obtain, b);
            hw5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // y97
    public final void h(int i, usa usaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(usa.e, usaVar.a);
        bundle.putBundle(usa.f, usaVar.b);
        bundle.putLong(usa.g, usaVar.c);
        hsa hsaVar = usaVar.d;
        if (hsaVar != null) {
            bundle.putBundle(usa.h, hsaVar.a());
        }
        hw5 hw5Var = (hw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            wwg.a(obtain, bundle);
            hw5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // y97
    public final void i(int i, gx8 gx8Var, vw8 vw8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        i4h.q(i2 != 0);
        ?? r3 = (z || !vw8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !vw8Var.a(30);
        iw5 iw5Var = this.a;
        if (i2 < 2) {
            Bundle f = gx8Var.e(vw8Var, z, true).f(i2);
            hw5 hw5Var = (hw5) iw5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                wwg.a(obtain, f);
                obtain.writeInt(r3);
                hw5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = gx8Var.e(vw8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(fx8.a, r3);
        bundle.putBoolean(fx8.b, z3);
        hw5 hw5Var2 = (hw5) iw5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            wwg.a(obtain, f2);
            wwg.a(obtain, bundle);
            hw5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    @Override // y97
    public final void j(int i, rsa rsaVar, boolean z, boolean z2, int i2) {
        Bundle b = rsaVar.a(z, z2).b(i2);
        hw5 hw5Var = (hw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            wwg.a(obtain, b);
            hw5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
