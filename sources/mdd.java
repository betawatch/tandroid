// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class mdd {
    public static final pdd b;
    public final pdd a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new edd() : i >= 30 ? new ddd() : i >= 29 ? new cdd() : new bdd()).b().a.a().a.b().a.c();
    }

    public mdd(pdd pddVar) {
        this.a = pddVar;
    }

    public pdd a() {
        return this.a;
    }

    public pdd b() {
        return this.a;
    }

    public pdd c() {
        return this.a;
    }

    public cs3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mdd)) {
            return false;
        }
        mdd mddVar = (mdd) obj;
        return o() == mddVar.o() && n() == mddVar.n() && Objects.equals(k(), mddVar.k()) && Objects.equals(i(), mddVar.i()) && Objects.equals(e(), mddVar.e());
    }

    public vw5 f(int i) {
        return vw5.e;
    }

    public vw5 g(int i) {
        if ((i & 8) == 0) {
            return vw5.e;
        }
        hi6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public vw5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public vw5 i() {
        return vw5.e;
    }

    public vw5 j() {
        return k();
    }

    public vw5 k() {
        return vw5.e;
    }

    public vw5 l() {
        return k();
    }

    public pdd m(int i, int i2, int i3, int i4) {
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

    public void q(vw5[] vw5VarArr) {
    }

    public void r(pdd pddVar) {
    }

    public void s(vw5 vw5Var) {
    }

    public void t(int i) {
    }
}
