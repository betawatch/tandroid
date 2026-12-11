// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class hbd {
    public static final kbd b;
    public final kbd a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new zad() : i >= 30 ? new yad() : i >= 29 ? new xad() : new wad()).b().a.a().a.b().a.c();
    }

    public hbd(kbd kbdVar) {
        this.a = kbdVar;
    }

    public kbd a() {
        return this.a;
    }

    public kbd b() {
        return this.a;
    }

    public kbd c() {
        return this.a;
    }

    public lr3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hbd)) {
            return false;
        }
        hbd hbdVar = (hbd) obj;
        return o() == hbdVar.o() && n() == hbdVar.n() && Objects.equals(k(), hbdVar.k()) && Objects.equals(i(), hbdVar.i()) && Objects.equals(e(), hbdVar.e());
    }

    public xv5 f(int i) {
        return xv5.e;
    }

    public xv5 g(int i) {
        if ((i & 8) == 0) {
            return xv5.e;
        }
        ih6.i("Unable to query the maximum insets for IME");
        return null;
    }

    public xv5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public xv5 i() {
        return xv5.e;
    }

    public xv5 j() {
        return k();
    }

    public xv5 k() {
        return xv5.e;
    }

    public xv5 l() {
        return k();
    }

    public kbd m(int i, int i2, int i3, int i4) {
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

    public void q(xv5[] xv5VarArr) {
    }

    public void r(kbd kbdVar) {
    }

    public void s(xv5 xv5Var) {
    }

    public void t(int i) {
    }
}
