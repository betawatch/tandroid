// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class q5d {
    public static final t5d b;
    public final t5d a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new i5d() : i >= 30 ? new h5d() : i >= 29 ? new g5d() : new f5d()).b().a.a().a.b().a.c();
    }

    public q5d(t5d t5dVar) {
        this.a = t5dVar;
    }

    public t5d a() {
        return this.a;
    }

    public t5d b() {
        return this.a;
    }

    public t5d c() {
        return this.a;
    }

    public jq3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q5d)) {
            return false;
        }
        q5d q5dVar = (q5d) obj;
        return o() == q5dVar.o() && n() == q5dVar.n() && Objects.equals(k(), q5dVar.k()) && Objects.equals(i(), q5dVar.i()) && Objects.equals(e(), q5dVar.e());
    }

    public gs5 f(int i) {
        return gs5.e;
    }

    public gs5 g(int i) {
        if ((i & 8) == 0) {
            return gs5.e;
        }
        no5.i("Unable to query the maximum insets for IME");
        return null;
    }

    public gs5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public gs5 i() {
        return gs5.e;
    }

    public gs5 j() {
        return k();
    }

    public gs5 k() {
        return gs5.e;
    }

    public gs5 l() {
        return k();
    }

    public t5d m(int i, int i2, int i3, int i4) {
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

    public void q(gs5[] gs5VarArr) {
    }

    public void r(t5d t5dVar) {
    }

    public void s(gs5 gs5Var) {
    }

    public void t(int i) {
    }
}
