// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t07 implements dy6 {
    public final rl5 a;
    public final int b;

    public t07(rl5 rl5Var, int i) {
        this.a = rl5Var;
        this.b = i;
    }

    @Override // dy6
    public final void a(int i, m8a m8aVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = m8aVar.a();
        ql5 ql5Var = (ql5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pzh.a(obtain, a);
            pzh.a(obtain, bundle);
            ql5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // dy6
    public final void b(int i) {
        ql5 ql5Var = (ql5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ql5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // dy6
    public final void c(int i, int i2, int i3) {
        ql5 ql5Var = (ql5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            ql5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // dy6
    public final void d(int i, d46 d46Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(d46.d, d46Var.a);
        bundle.putLong(d46.e, d46Var.b);
        bundle.putBundle(d46.g, d46Var.c.a());
        bundle.putInt(d46.f, 4);
        ql5 ql5Var = (ql5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pzh.a(obtain, bundle);
            ql5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // dy6
    public final void e() {
        oai.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != t07.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((t07) obj).a.asBinder());
    }

    @Override // dy6
    public final void g(int i, pi8 pi8Var) {
        Bundle b = pi8Var.b();
        ql5 ql5Var = (ql5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pzh.a(obtain, b);
            ql5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // dy6
    public final void i(int i, l9a l9aVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(l9a.e, l9aVar.a);
        bundle.putBundle(l9a.f, l9aVar.b);
        bundle.putLong(l9a.g, l9aVar.c);
        y8a y8aVar = l9aVar.d;
        if (y8aVar != null) {
            bundle.putBundle(l9a.h, y8aVar.a());
        }
        ql5 ql5Var = (ql5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pzh.a(obtain, bundle);
            ql5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // dy6
    public final void j(int i, aj8 aj8Var, pi8 pi8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        d7i.q(i2 != 0);
        ?? r3 = (z || !pi8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !pi8Var.a(30);
        rl5 rl5Var = this.a;
        if (i2 < 2) {
            Bundle f = aj8Var.e(pi8Var, z, true).f(i2);
            ql5 ql5Var = (ql5) rl5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                pzh.a(obtain, f);
                obtain.writeInt(r3);
                ql5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = aj8Var.e(pi8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(zi8.a, r3);
        bundle.putBoolean(zi8.b, z3);
        ql5 ql5Var2 = (ql5) rl5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pzh.a(obtain, f2);
            pzh.a(obtain, bundle);
            ql5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    @Override // dy6
    public final void k(int i, i9a i9aVar, boolean z, boolean z2, int i2) {
        Bundle b = i9aVar.a(z, z2).b(i2);
        ql5 ql5Var = (ql5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pzh.a(obtain, b);
            ql5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
