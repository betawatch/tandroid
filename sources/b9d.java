// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class b9d {
    public static final e9d b;
    public final e9d a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new t8d() : i >= 30 ? new s8d() : i >= 29 ? new r8d() : new q8d()).b().a.a().a.b().a.c();
    }

    public b9d(e9d e9dVar) {
        this.a = e9dVar;
    }

    public e9d a() {
        return this.a;
    }

    public e9d b() {
        return this.a;
    }

    public e9d c() {
        return this.a;
    }

    public dr3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b9d)) {
            return false;
        }
        b9d b9dVar = (b9d) obj;
        return o() == b9dVar.o() && n() == b9dVar.n() && Objects.equals(k(), b9dVar.k()) && Objects.equals(i(), b9dVar.i()) && Objects.equals(e(), b9dVar.e());
    }

    public fu5 f(int i) {
        return fu5.e;
    }

    public fu5 g(int i) {
        if ((i & 8) == 0) {
            return fu5.e;
        }
        of6.i("Unable to query the maximum insets for IME");
        return null;
    }

    public fu5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public fu5 i() {
        return fu5.e;
    }

    public fu5 j() {
        return k();
    }

    public fu5 k() {
        return fu5.e;
    }

    public fu5 l() {
        return k();
    }

    public e9d m(int i, int i2, int i3, int i4) {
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

    public void q(fu5[] fu5VarArr) {
    }

    public void r(e9d e9dVar) {
    }

    public void s(fu5 fu5Var) {
    }

    public void t(int i) {
    }
}
