// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class p27 implements a07 {
    public final hn5 a;
    public final int b;

    public p27(hn5 hn5Var, int i) {
        this.a = hn5Var;
        this.b = i;
    }

    @Override // a07
    public final void a(int i, eea eeaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = eeaVar.a();
        gn5 gn5Var = (gn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            oue.a(obtain, a);
            oue.a(obtain, bundle);
            gn5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // a07
    public final void b(int i) {
        gn5 gn5Var = (gn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            gn5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // a07
    public final void c(int i, int i2, int i3) {
        gn5 gn5Var = (gn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            gn5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // a07
    public final void d(int i, x56 x56Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(x56.d, x56Var.a);
        bundle.putLong(x56.e, x56Var.b);
        bundle.putBundle(x56.g, x56Var.c.a());
        bundle.putInt(x56.f, 4);
        gn5 gn5Var = (gn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            oue.a(obtain, bundle);
            gn5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // a07
    public final void e() {
        k4f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != p27.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((p27) obj).a.asBinder());
    }

    @Override // a07
    public final void f(int i, nk8 nk8Var) {
        Bundle b = nk8Var.b();
        gn5 gn5Var = (gn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            oue.a(obtain, b);
            gn5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // a07
    public final void g(int i, dfa dfaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(dfa.e, dfaVar.a);
        bundle.putBundle(dfa.f, dfaVar.b);
        bundle.putLong(dfa.g, dfaVar.c);
        qea qeaVar = dfaVar.d;
        if (qeaVar != null) {
            bundle.putBundle(dfa.h, qeaVar.a());
        }
        gn5 gn5Var = (gn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            oue.a(obtain, bundle);
            gn5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // a07
    public final void h(int i, yk8 yk8Var, nk8 nk8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        x1f.p(i2 != 0);
        ?? r3 = (z || !nk8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !nk8Var.a(30);
        hn5 hn5Var = this.a;
        if (i2 < 2) {
            Bundle f = yk8Var.e(nk8Var, z, true).f(i2);
            gn5 gn5Var = (gn5) hn5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                oue.a(obtain, f);
                obtain.writeInt(r3);
                gn5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = yk8Var.e(nk8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(xk8.a, r3);
        bundle.putBoolean(xk8.b, z3);
        gn5 gn5Var2 = (gn5) hn5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            oue.a(obtain, f2);
            oue.a(obtain, bundle);
            gn5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // a07
    public final void i(int i, afa afaVar, boolean z, boolean z2, int i2) {
        Bundle b = afaVar.a(z, z2).b(i2);
        gn5 gn5Var = (gn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            oue.a(obtain, b);
            gn5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
