// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class p57 implements z27 {
    public final pq5 a;
    public final int b;

    public p57(pq5 pq5Var, int i) {
        this.a = pq5Var;
        this.b = i;
    }

    @Override // z27
    public final void a(int i, mia miaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = miaVar.a();
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            d0f.a(obtain, a);
            d0f.a(obtain, bundle);
            oq5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z27
    public final void b(int i) {
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            oq5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z27
    public final void c(int i, int i2, int i3) {
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            oq5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z27
    public final void d(int i, j96 j96Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(j96.d, j96Var.a);
        bundle.putLong(j96.e, j96Var.b);
        bundle.putBundle(j96.g, j96Var.c.a());
        bundle.putInt(j96.f, 4);
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            d0f.a(obtain, bundle);
            oq5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z27
    public final void e() {
        y9f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != p57.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((p57) obj).a.asBinder());
    }

    @Override // z27
    public final void f(int i, to8 to8Var) {
        Bundle b = to8Var.b();
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            d0f.a(obtain, b);
            oq5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z27
    public final void g(int i, mja mjaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(mja.e, mjaVar.a);
        bundle.putBundle(mja.f, mjaVar.b);
        bundle.putLong(mja.g, mjaVar.c);
        yia yiaVar = mjaVar.d;
        if (yiaVar != null) {
            bundle.putBundle(mja.h, yiaVar.a());
        }
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            d0f.a(obtain, bundle);
            oq5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // z27
    public final void h(int i, ep8 ep8Var, to8 to8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        k7f.p(i2 != 0);
        ?? r3 = (z || !to8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !to8Var.a(30);
        pq5 pq5Var = this.a;
        if (i2 < 2) {
            Bundle f = ep8Var.e(to8Var, z, true).f(i2);
            oq5 oq5Var = (oq5) pq5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                d0f.a(obtain, f);
                obtain.writeInt(r3);
                oq5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = ep8Var.e(to8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(dp8.a, r3);
        bundle.putBoolean(dp8.b, z3);
        oq5 oq5Var2 = (oq5) pq5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            d0f.a(obtain, f2);
            d0f.a(obtain, bundle);
            oq5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // z27
    public final void i(int i, ija ijaVar, boolean z, boolean z2, int i2) {
        Bundle b = ijaVar.a(z, z2).b(i2);
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            d0f.a(obtain, b);
            oq5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
