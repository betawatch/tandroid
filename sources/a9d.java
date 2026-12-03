// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class a9d {
    public static final d9d b;
    public final d9d a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new s8d() : i >= 30 ? new r8d() : i >= 29 ? new q8d() : new p8d()).b().a.a().a.b().a.c();
    }

    public a9d(d9d d9dVar) {
        this.a = d9dVar;
    }

    public d9d a() {
        return this.a;
    }

    public d9d b() {
        return this.a;
    }

    public d9d c() {
        return this.a;
    }

    public dr3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a9d)) {
            return false;
        }
        a9d a9dVar = (a9d) obj;
        return o() == a9dVar.o() && n() == a9dVar.n() && Objects.equals(k(), a9dVar.k()) && Objects.equals(i(), a9dVar.i()) && Objects.equals(e(), a9dVar.e());
    }

    public eu5 f(int i) {
        return eu5.e;
    }

    public eu5 g(int i) {
        if ((i & 8) == 0) {
            return eu5.e;
        }
        nf6.i("Unable to query the maximum insets for IME");
        return null;
    }

    public eu5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public eu5 i() {
        return eu5.e;
    }

    public eu5 j() {
        return k();
    }

    public eu5 k() {
        return eu5.e;
    }

    public eu5 l() {
        return k();
    }

    public d9d m(int i, int i2, int i3, int i4) {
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

    public void q(eu5[] eu5VarArr) {
    }

    public void r(d9d d9dVar) {
    }

    public void s(eu5 eu5Var) {
    }

    public void t(int i) {
    }
}
