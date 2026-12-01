// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class b8d {
    public static final e8d b;
    public final e8d a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new t7d() : i >= 30 ? new s7d() : i >= 29 ? new r7d() : new q7d()).b().a.a().a.b().a.c();
    }

    public b8d(e8d e8dVar) {
        this.a = e8dVar;
    }

    public e8d a() {
        return this.a;
    }

    public e8d b() {
        return this.a;
    }

    public e8d c() {
        return this.a;
    }

    public jq3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b8d)) {
            return false;
        }
        b8d b8dVar = (b8d) obj;
        return o() == b8dVar.o() && n() == b8dVar.n() && Objects.equals(k(), b8dVar.k()) && Objects.equals(i(), b8dVar.i()) && Objects.equals(e(), b8dVar.e());
    }

    public lt5 f(int i) {
        return lt5.e;
    }

    public lt5 g(int i) {
        if ((i & 8) == 0) {
            return lt5.e;
        }
        ue6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public lt5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public lt5 i() {
        return lt5.e;
    }

    public lt5 j() {
        return k();
    }

    public lt5 k() {
        return lt5.e;
    }

    public lt5 l() {
        return k();
    }

    public e8d m(int i, int i2, int i3, int i4) {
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

    public void q(lt5[] lt5VarArr) {
    }

    public void r(e8d e8dVar) {
    }

    public void s(lt5 lt5Var) {
    }

    public void t(int i) {
    }
}
