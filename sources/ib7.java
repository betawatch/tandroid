// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ib7 implements u87 {
    public final kv5 a;
    public final int b;

    public ib7(kv5 kv5Var, int i) {
        this.a = kv5Var;
        this.b = i;
    }

    @Override // u87
    public final void a(int i, mqa mqaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = mqaVar.a();
        jv5 jv5Var = (jv5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            cbf.a(obtain, a);
            cbf.a(obtain, bundle);
            jv5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // u87
    public final void b(int i) {
        jv5 jv5Var = (jv5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            jv5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // u87
    public final void c(int i, int i2, int i3) {
        jv5 jv5Var = (jv5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            jv5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // u87
    public final void d(int i, qe6 qe6Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(qe6.d, qe6Var.a);
        bundle.putLong(qe6.e, qe6Var.b);
        bundle.putBundle(qe6.g, qe6Var.c.a());
        bundle.putInt(qe6.f, 4);
        jv5 jv5Var = (jv5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            cbf.a(obtain, bundle);
            jv5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // u87
    public final void e() {
        tkf.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != ib7.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((ib7) obj).a.asBinder());
    }

    @Override // u87
    public final void f(int i, nv8 nv8Var) {
        Bundle b = nv8Var.b();
        jv5 jv5Var = (jv5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            cbf.a(obtain, b);
            jv5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // u87
    public final void h(int i, lra lraVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(lra.e, lraVar.a);
        bundle.putBundle(lra.f, lraVar.b);
        bundle.putLong(lra.g, lraVar.c);
        yqa yqaVar = lraVar.d;
        if (yqaVar != null) {
            bundle.putBundle(lra.h, yqaVar.a());
        }
        jv5 jv5Var = (jv5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            cbf.a(obtain, bundle);
            jv5Var.a.transact(3002, obtain, null, 1);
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
    @Override // u87
    public final void i(int i, yv8 yv8Var, nv8 nv8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        nif.q(i2 != 0);
        ?? r3 = (z || !nv8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !nv8Var.a(30);
        kv5 kv5Var = this.a;
        if (i2 < 2) {
            Bundle f = yv8Var.e(nv8Var, z, true).f(i2);
            jv5 jv5Var = (jv5) kv5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                cbf.a(obtain, f);
                obtain.writeInt(r3);
                jv5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = yv8Var.e(nv8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(xv8.a, r3);
        bundle.putBoolean(xv8.b, z3);
        jv5 jv5Var2 = (jv5) kv5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            cbf.a(obtain, f2);
            cbf.a(obtain, bundle);
            jv5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    @Override // u87
    public final void j(int i, ira iraVar, boolean z, boolean z2, int i2) {
        Bundle b = iraVar.a(z, z2).b(i2);
        jv5 jv5Var = (jv5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            cbf.a(obtain, b);
            jv5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
