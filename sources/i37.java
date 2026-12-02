// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class i37 implements t07 {
    public final bo5 a;
    public final int b;

    public i37(bo5 bo5Var, int i) {
        this.a = bo5Var;
        this.b = i;
    }

    @Override // t07
    public final void a(int i, uea ueaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = ueaVar.a();
        ao5 ao5Var = (ao5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            nve.a(obtain, a);
            nve.a(obtain, bundle);
            ao5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // t07
    public final void b(int i) {
        ao5 ao5Var = (ao5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ao5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // t07
    public final void c(int i, int i2, int i3) {
        ao5 ao5Var = (ao5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            ao5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // t07
    public final void d(int i, r66 r66Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(r66.d, r66Var.a);
        bundle.putLong(r66.e, r66Var.b);
        bundle.putBundle(r66.g, r66Var.c.a());
        bundle.putInt(r66.f, 4);
        ao5 ao5Var = (ao5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            nve.a(obtain, bundle);
            ao5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // t07
    public final void e() {
        j5f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != i37.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((i37) obj).a.asBinder());
    }

    @Override // t07
    public final void f(int i, fl8 fl8Var) {
        Bundle b = fl8Var.b();
        ao5 ao5Var = (ao5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            nve.a(obtain, b);
            ao5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // t07
    public final void g(int i, tfa tfaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(tfa.e, tfaVar.a);
        bundle.putBundle(tfa.f, tfaVar.b);
        bundle.putLong(tfa.g, tfaVar.c);
        gfa gfaVar = tfaVar.d;
        if (gfaVar != null) {
            bundle.putBundle(tfa.h, gfaVar.a());
        }
        ao5 ao5Var = (ao5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            nve.a(obtain, bundle);
            ao5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // t07
    public final void h(int i, ql8 ql8Var, fl8 fl8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        w2f.p(i2 != 0);
        ?? r3 = (z || !fl8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !fl8Var.a(30);
        bo5 bo5Var = this.a;
        if (i2 < 2) {
            Bundle f = ql8Var.e(fl8Var, z, true).f(i2);
            ao5 ao5Var = (ao5) bo5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                nve.a(obtain, f);
                obtain.writeInt(r3);
                ao5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = ql8Var.e(fl8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(pl8.a, r3);
        bundle.putBoolean(pl8.b, z3);
        ao5 ao5Var2 = (ao5) bo5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            nve.a(obtain, f2);
            nve.a(obtain, bundle);
            ao5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // t07
    public final void i(int i, qfa qfaVar, boolean z, boolean z2, int i2) {
        Bundle b = qfaVar.a(z, z2).b(i2);
        ao5 ao5Var = (ao5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            nve.a(obtain, b);
            ao5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
