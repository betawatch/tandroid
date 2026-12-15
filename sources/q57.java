// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class q57 implements a37 {
    public final qq5 a;
    public final int b;

    public q57(qq5 qq5Var, int i) {
        this.a = qq5Var;
        this.b = i;
    }

    @Override // a37
    public final void a(int i, nia niaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = niaVar.a();
        pq5 pq5Var = (pq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            f0f.a(obtain, a);
            f0f.a(obtain, bundle);
            pq5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // a37
    public final void b(int i) {
        pq5 pq5Var = (pq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pq5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // a37
    public final void c(int i, int i2, int i3) {
        pq5 pq5Var = (pq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            pq5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // a37
    public final void d(int i, k96 k96Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(k96.d, k96Var.a);
        bundle.putLong(k96.e, k96Var.b);
        bundle.putBundle(k96.g, k96Var.c.a());
        bundle.putInt(k96.f, 4);
        pq5 pq5Var = (pq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            f0f.a(obtain, bundle);
            pq5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // a37
    public final void e() {
        aaf.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != q57.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((q57) obj).a.asBinder());
    }

    @Override // a37
    public final void f(int i, uo8 uo8Var) {
        Bundle b = uo8Var.b();
        pq5 pq5Var = (pq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            f0f.a(obtain, b);
            pq5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // a37
    public final void g(int i, nja njaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(nja.e, njaVar.a);
        bundle.putBundle(nja.f, njaVar.b);
        bundle.putLong(nja.g, njaVar.c);
        zia ziaVar = njaVar.d;
        if (ziaVar != null) {
            bundle.putBundle(nja.h, ziaVar.a());
        }
        pq5 pq5Var = (pq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            f0f.a(obtain, bundle);
            pq5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // a37
    public final void h(int i, fp8 fp8Var, uo8 uo8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        m7f.p(i2 != 0);
        ?? r3 = (z || !uo8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !uo8Var.a(30);
        qq5 qq5Var = this.a;
        if (i2 < 2) {
            Bundle f = fp8Var.e(uo8Var, z, true).f(i2);
            pq5 pq5Var = (pq5) qq5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                f0f.a(obtain, f);
                obtain.writeInt(r3);
                pq5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = fp8Var.e(uo8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(ep8.a, r3);
        bundle.putBoolean(ep8.b, z3);
        pq5 pq5Var2 = (pq5) qq5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            f0f.a(obtain, f2);
            f0f.a(obtain, bundle);
            pq5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // a37
    public final void i(int i, jja jjaVar, boolean z, boolean z2, int i2) {
        Bundle b = jjaVar.a(z, z2).b(i2);
        pq5 pq5Var = (pq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            f0f.a(obtain, b);
            pq5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
