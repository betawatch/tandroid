// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class c8d {
    public static final f8d b;
    public final f8d a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new u7d() : i >= 30 ? new t7d() : i >= 29 ? new s7d() : new r7d()).b().a.a().a.b().a.c();
    }

    public c8d(f8d f8dVar) {
        this.a = f8dVar;
    }

    public f8d a() {
        return this.a;
    }

    public f8d b() {
        return this.a;
    }

    public f8d c() {
        return this.a;
    }

    public iq3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c8d)) {
            return false;
        }
        c8d c8dVar = (c8d) obj;
        return o() == c8dVar.o() && n() == c8dVar.n() && Objects.equals(k(), c8dVar.k()) && Objects.equals(i(), c8dVar.i()) && Objects.equals(e(), c8dVar.e());
    }

    public kt5 f(int i) {
        return kt5.e;
    }

    public kt5 g(int i) {
        if ((i & 8) == 0) {
            return kt5.e;
        }
        te6.i("Unable to query the maximum insets for IME");
        return null;
    }

    public kt5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public kt5 i() {
        return kt5.e;
    }

    public kt5 j() {
        return k();
    }

    public kt5 k() {
        return kt5.e;
    }

    public kt5 l() {
        return k();
    }

    public f8d m(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int i) {
        return true;
    }

    public void d(View view) {
    }

    public void q(kt5[] kt5VarArr) {
    }

    public void r(f8d f8dVar) {
    }

    public void s(kt5 kt5Var) {
    }

    public void t(int i) {
    }
}
