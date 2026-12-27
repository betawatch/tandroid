// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class e8f {
    public static final h8f b;
    public final h8f a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new w7f() : i >= 30 ? new v7f() : i >= 29 ? new u7f() : new t7f()).b().a.a().a.b().a.c();
    }

    public e8f(h8f h8fVar) {
        this.a = h8fVar;
    }

    public h8f a() {
        return this.a;
    }

    public h8f b() {
        return this.a;
    }

    public h8f c() {
        return this.a;
    }

    public rv3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e8f)) {
            return false;
        }
        e8f e8fVar = (e8f) obj;
        return o() == e8fVar.o() && n() == e8fVar.n() && Objects.equals(k(), e8fVar.k()) && Objects.equals(i(), e8fVar.i()) && Objects.equals(e(), e8fVar.e());
    }

    public r26 f(int i) {
        return r26.e;
    }

    public r26 g(int i) {
        if ((i & 8) == 0) {
            return r26.e;
        }
        no6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public r26 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public r26 i() {
        return r26.e;
    }

    public r26 j() {
        return k();
    }

    public r26 k() {
        return r26.e;
    }

    public r26 l() {
        return k();
    }

    public h8f m(int i, int i2, int i3, int i4) {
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

    public void q(r26[] r26VarArr) {
    }

    public void r(h8f h8fVar) {
    }

    public void s(r26 r26Var) {
    }

    public void t(int i) {
    }
}
