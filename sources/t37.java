// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class t37 implements e17 {
    public final jo5 a;
    public final int b;

    public t37(jo5 jo5Var, int i) {
        this.a = jo5Var;
        this.b = i;
    }

    @Override // e17
    public final void a(int i, bga bgaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = bgaVar.a();
        io5 io5Var = (io5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            dxe.a(obtain, a);
            dxe.a(obtain, bundle);
            io5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // e17
    public final void b(int i) {
        io5 io5Var = (io5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            io5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // e17
    public final void c(int i, int i2, int i3) {
        io5 io5Var = (io5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            io5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // e17
    public final void d(int i, b76 b76Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(b76.d, b76Var.a);
        bundle.putLong(b76.e, b76Var.b);
        bundle.putBundle(b76.g, b76Var.c.a());
        bundle.putInt(b76.f, 4);
        io5 io5Var = (io5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            dxe.a(obtain, bundle);
            io5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // e17
    public final void e() {
        d7f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != t37.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((t37) obj).a.asBinder());
    }

    @Override // e17
    public final void f(int i, mm8 mm8Var) {
        Bundle b = mm8Var.b();
        io5 io5Var = (io5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            dxe.a(obtain, b);
            io5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // e17
    public final void g(int i, aha ahaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(aha.e, ahaVar.a);
        bundle.putBundle(aha.f, ahaVar.b);
        bundle.putLong(aha.g, ahaVar.c);
        nga ngaVar = ahaVar.d;
        if (ngaVar != null) {
            bundle.putBundle(aha.h, ngaVar.a());
        }
        io5 io5Var = (io5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            dxe.a(obtain, bundle);
            io5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // e17
    public final void h(int i, xm8 xm8Var, mm8 mm8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        q4f.p(i2 != 0);
        ?? r3 = (z || !mm8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !mm8Var.a(30);
        jo5 jo5Var = this.a;
        if (i2 < 2) {
            Bundle f = xm8Var.e(mm8Var, z, true).f(i2);
            io5 io5Var = (io5) jo5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                dxe.a(obtain, f);
                obtain.writeInt(r3);
                io5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = xm8Var.e(mm8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(wm8.a, r3);
        bundle.putBoolean(wm8.b, z3);
        io5 io5Var2 = (io5) jo5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            dxe.a(obtain, f2);
            dxe.a(obtain, bundle);
            io5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // e17
    public final void i(int i, xga xgaVar, boolean z, boolean z2, int i2) {
        Bundle b = xgaVar.a(z, z2).b(i2);
        io5 io5Var = (io5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            dxe.a(obtain, b);
            io5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
