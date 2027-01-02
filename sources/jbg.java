// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class jbg {
    public static final mbg b;
    public final mbg a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new bbg() : i >= 30 ? new abg() : i >= 29 ? new zag() : new yag()).b().a.a().a.b().a.c();
    }

    public jbg(mbg mbgVar) {
        this.a = mbgVar;
    }

    public mbg a() {
        return this.a;
    }

    public mbg b() {
        return this.a;
    }

    public mbg c() {
        return this.a;
    }

    public tp3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jbg)) {
            return false;
        }
        jbg jbgVar = (jbg) obj;
        return o() == jbgVar.o() && n() == jbgVar.n() && Objects.equals(k(), jbgVar.k()) && Objects.equals(i(), jbgVar.i()) && Objects.equals(e(), jbgVar.e());
    }

    public wr5 f(int i) {
        return wr5.e;
    }

    public wr5 g(int i) {
        if ((i & 8) == 0) {
            return wr5.e;
        }
        ld6.l("Unable to query the maximum insets for IME");
        return null;
    }

    public wr5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public wr5 i() {
        return wr5.e;
    }

    public wr5 j() {
        return k();
    }

    public wr5 k() {
        return wr5.e;
    }

    public wr5 l() {
        return k();
    }

    public mbg m(int i, int i2, int i3, int i4) {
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

    public void q(wr5[] wr5VarArr) {
    }

    public void r(mbg mbgVar) {
    }

    public void s(wr5 wr5Var) {
    }

    public void t(int i) {
    }
}
