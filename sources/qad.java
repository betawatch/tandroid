// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class qad {
    public static final tad b;
    public final tad a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new iad() : i >= 30 ? new had() : i >= 29 ? new gad() : new fad()).b().a.a().a.b().a.c();
    }

    public qad(tad tadVar) {
        this.a = tadVar;
    }

    public tad a() {
        return this.a;
    }

    public tad b() {
        return this.a;
    }

    public tad c() {
        return this.a;
    }

    public er3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qad)) {
            return false;
        }
        qad qadVar = (qad) obj;
        return o() == qadVar.o() && n() == qadVar.n() && Objects.equals(k(), qadVar.k()) && Objects.equals(i(), qadVar.i()) && Objects.equals(e(), qadVar.e());
    }

    public nu5 f(int i) {
        return nu5.e;
    }

    public nu5 g(int i) {
        if ((i & 8) == 0) {
            return nu5.e;
        }
        zf6.i("Unable to query the maximum insets for IME");
        return null;
    }

    public nu5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public nu5 i() {
        return nu5.e;
    }

    public nu5 j() {
        return k();
    }

    public nu5 k() {
        return nu5.e;
    }

    public nu5 l() {
        return k();
    }

    public tad m(int i, int i2, int i3, int i4) {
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

    public void q(nu5[] nu5VarArr) {
    }

    public void r(tad tadVar) {
    }

    public void s(nu5 nu5Var) {
    }

    public void t(int i) {
    }
}
