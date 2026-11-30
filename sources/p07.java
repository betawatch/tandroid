// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class p07 implements ay6 {
    public final fl5 a;
    public final int b;

    public p07(fl5 fl5Var, int i) {
        this.a = fl5Var;
        this.b = i;
    }

    @Override // ay6
    public final void a(int i, uba ubaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = ubaVar.a();
        el5 el5Var = (el5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            nre.a(obtain, a);
            nre.a(obtain, bundle);
            el5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // ay6
    public final void b(int i) {
        el5 el5Var = (el5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            el5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // ay6
    public final void c(int i, int i2, int i3) {
        el5 el5Var = (el5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            el5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // ay6
    public final void d(int i, w36 w36Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(w36.d, w36Var.a);
        bundle.putLong(w36.e, w36Var.b);
        bundle.putBundle(w36.g, w36Var.c.a());
        bundle.putInt(w36.f, 4);
        el5 el5Var = (el5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            nre.a(obtain, bundle);
            el5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // ay6
    public final void e() {
        n1f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != p07.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((p07) obj).a.asBinder());
    }

    @Override // ay6
    public final void f(int i, bi8 bi8Var) {
        Bundle b = bi8Var.b();
        el5 el5Var = (el5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            nre.a(obtain, b);
            el5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // ay6
    public final void g(int i, tca tcaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(tca.e, tcaVar.a);
        bundle.putBundle(tca.f, tcaVar.b);
        bundle.putLong(tca.g, tcaVar.c);
        gca gcaVar = tcaVar.d;
        if (gcaVar != null) {
            bundle.putBundle(tca.h, gcaVar.a());
        }
        el5 el5Var = (el5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            nre.a(obtain, bundle);
            el5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // ay6
    public final void h(int i, mi8 mi8Var, bi8 bi8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        yye.p(i2 != 0);
        ?? r3 = (z || !bi8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !bi8Var.a(30);
        fl5 fl5Var = this.a;
        if (i2 < 2) {
            Bundle f = mi8Var.e(bi8Var, z, true).f(i2);
            el5 el5Var = (el5) fl5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                nre.a(obtain, f);
                obtain.writeInt(r3);
                el5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = mi8Var.e(bi8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(li8.a, r3);
        bundle.putBoolean(li8.b, z3);
        el5 el5Var2 = (el5) fl5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            nre.a(obtain, f2);
            nre.a(obtain, bundle);
            el5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // ay6
    public final void i(int i, qca qcaVar, boolean z, boolean z2, int i2) {
        Bundle b = qcaVar.a(z, z2).b(i2);
        el5 el5Var = (el5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            nre.a(obtain, b);
            el5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
