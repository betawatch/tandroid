// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class j37 implements t07 {
    public final co5 a;
    public final int b;

    public j37(co5 co5Var, int i) {
        this.a = co5Var;
        this.b = i;
    }

    @Override // t07
    public final void a(int i, uea ueaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = ueaVar.a();
        bo5 bo5Var = (bo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mve.a(obtain, a);
            mve.a(obtain, bundle);
            bo5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // t07
    public final void b(int i) {
        bo5 bo5Var = (bo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            bo5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // t07
    public final void c(int i, int i2, int i3) {
        bo5 bo5Var = (bo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            bo5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // t07
    public final void d(int i, s66 s66Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(s66.d, s66Var.a);
        bundle.putLong(s66.e, s66Var.b);
        bundle.putBundle(s66.g, s66Var.c.a());
        bundle.putInt(s66.f, 4);
        bo5 bo5Var = (bo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mve.a(obtain, bundle);
            bo5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // t07
    public final void e() {
        i5f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != j37.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((j37) obj).a.asBinder());
    }

    @Override // t07
    public final void f(int i, fl8 fl8Var) {
        Bundle b = fl8Var.b();
        bo5 bo5Var = (bo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mve.a(obtain, b);
            bo5Var.a.transact(3009, obtain, null, 1);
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
        bo5 bo5Var = (bo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mve.a(obtain, bundle);
            bo5Var.a.transact(3002, obtain, null, 1);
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
        v2f.p(i2 != 0);
        ?? r3 = (z || !fl8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !fl8Var.a(30);
        co5 co5Var = this.a;
        if (i2 < 2) {
            Bundle f = ql8Var.e(fl8Var, z, true).f(i2);
            bo5 bo5Var = (bo5) co5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                mve.a(obtain, f);
                obtain.writeInt(r3);
                bo5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = ql8Var.e(fl8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(pl8.a, r3);
        bundle.putBoolean(pl8.b, z3);
        bo5 bo5Var2 = (bo5) co5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mve.a(obtain, f2);
            mve.a(obtain, bundle);
            bo5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // t07
    public final void i(int i, qfa qfaVar, boolean z, boolean z2, int i2) {
        Bundle b = qfaVar.a(z, z2).b(i2);
        bo5 bo5Var = (bo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mve.a(obtain, b);
            bo5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
