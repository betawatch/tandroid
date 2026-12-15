// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class m57 implements w27 {
    public final nq5 a;
    public final int b;

    public m57(nq5 nq5Var, int i) {
        this.a = nq5Var;
        this.b = i;
    }

    @Override // w27
    public final void a(int i, jia jiaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = jiaVar.a();
        mq5 mq5Var = (mq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            tze.a(obtain, a);
            tze.a(obtain, bundle);
            mq5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // w27
    public final void b(int i) {
        mq5 mq5Var = (mq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mq5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // w27
    public final void c(int i, int i2, int i3) {
        mq5 mq5Var = (mq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            mq5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // w27
    public final void d(int i, h96 h96Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(h96.d, h96Var.a);
        bundle.putLong(h96.e, h96Var.b);
        bundle.putBundle(h96.g, h96Var.c.a());
        bundle.putInt(h96.f, 4);
        mq5 mq5Var = (mq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            tze.a(obtain, bundle);
            mq5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // w27
    public final void e() {
        o9f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != m57.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((m57) obj).a.asBinder());
    }

    @Override // w27
    public final void f(int i, qo8 qo8Var) {
        Bundle b = qo8Var.b();
        mq5 mq5Var = (mq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            tze.a(obtain, b);
            mq5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // w27
    public final void g(int i, jja jjaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(jja.e, jjaVar.a);
        bundle.putBundle(jja.f, jjaVar.b);
        bundle.putLong(jja.g, jjaVar.c);
        via viaVar = jjaVar.d;
        if (viaVar != null) {
            bundle.putBundle(jja.h, viaVar.a());
        }
        mq5 mq5Var = (mq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            tze.a(obtain, bundle);
            mq5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // w27
    public final void h(int i, bp8 bp8Var, qo8 qo8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        a7f.p(i2 != 0);
        ?? r3 = (z || !qo8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !qo8Var.a(30);
        nq5 nq5Var = this.a;
        if (i2 < 2) {
            Bundle f = bp8Var.e(qo8Var, z, true).f(i2);
            mq5 mq5Var = (mq5) nq5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                tze.a(obtain, f);
                obtain.writeInt(r3);
                mq5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = bp8Var.e(qo8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(ap8.a, r3);
        bundle.putBoolean(ap8.b, z3);
        mq5 mq5Var2 = (mq5) nq5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            tze.a(obtain, f2);
            tze.a(obtain, bundle);
            mq5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // w27
    public final void i(int i, fja fjaVar, boolean z, boolean z2, int i2) {
        Bundle b = fjaVar.a(z, z2).b(i2);
        mq5 mq5Var = (mq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            tze.a(obtain, b);
            mq5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
