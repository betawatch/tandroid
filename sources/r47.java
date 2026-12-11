// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class r47 implements c27 {
    public final sp5 a;
    public final int b;

    public r47(sp5 sp5Var, int i) {
        this.a = sp5Var;
        this.b = i;
    }

    @Override // c27
    public final void a(int i, zga zgaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = zgaVar.a();
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            txe.a(obtain, a);
            txe.a(obtain, bundle);
            rp5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // c27
    public final void b(int i) {
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            rp5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // c27
    public final void c(int i, int i2, int i3) {
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            rp5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // c27
    public final void d(int i, l86 l86Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(l86.d, l86Var.a);
        bundle.putLong(l86.e, l86Var.b);
        bundle.putBundle(l86.g, l86Var.c.a());
        bundle.putInt(l86.f, 4);
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            txe.a(obtain, bundle);
            rp5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // c27
    public final void e() {
        u7f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != r47.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((r47) obj).a.asBinder());
    }

    @Override // c27
    public final void f(int i, qn8 qn8Var) {
        Bundle b = qn8Var.b();
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            txe.a(obtain, b);
            rp5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // c27
    public final void g(int i, yha yhaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(yha.e, yhaVar.a);
        bundle.putBundle(yha.f, yhaVar.b);
        bundle.putLong(yha.g, yhaVar.c);
        lha lhaVar = yhaVar.d;
        if (lhaVar != null) {
            bundle.putBundle(yha.h, lhaVar.a());
        }
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            txe.a(obtain, bundle);
            rp5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // c27
    public final void h(int i, bo8 bo8Var, qn8 qn8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        g5f.p(i2 != 0);
        ?? r3 = (z || !qn8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !qn8Var.a(30);
        sp5 sp5Var = this.a;
        if (i2 < 2) {
            Bundle f = bo8Var.e(qn8Var, z, true).f(i2);
            rp5 rp5Var = (rp5) sp5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                txe.a(obtain, f);
                obtain.writeInt(r3);
                rp5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = bo8Var.e(qn8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(ao8.a, r3);
        bundle.putBoolean(ao8.b, z3);
        rp5 rp5Var2 = (rp5) sp5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            txe.a(obtain, f2);
            txe.a(obtain, bundle);
            rp5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // c27
    public final void i(int i, vha vhaVar, boolean z, boolean z2, int i2) {
        Bundle b = vhaVar.a(z, z2).b(i2);
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            txe.a(obtain, b);
            rp5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
