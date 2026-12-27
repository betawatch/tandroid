// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import j$.util.Objects;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ta3 implements bqd {
    public final HashSet a = new HashSet();
    public final SparseIntArray b;
    public final Paint c;
    public fqa d;
    public PorterDuffColorFilter e;
    public hg7 f;

    public ta3() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.b = sparseIntArray;
        Paint paint = new Paint();
        this.c = paint;
        sparseIntArray.put(fqd.Hj, -1214008894);
        sparseIntArray.put(fqd.Ij, -1946157057);
        sparseIntArray.put(fqd.Jj, 452984831);
        sparseIntArray.put(fqd.Kj, -665229191);
        sparseIntArray.put(fqd.Lj, -667862461);
        sparseIntArray.put(fqd.Mj, -665229191);
        sparseIntArray.put(fqd.xj, -1);
        sparseIntArray.put(fqd.D5, -1);
        sparseIntArray.put(fqd.k7, -2406842);
        sparseIntArray.put(fqd.B5, -10177041);
        sparseIntArray.put(fqd.bg, fr2.f(0.2f, -16777216, -1));
        int i = fqd.J5;
        sparseIntArray.put(i, fr2.f(0.5f, -16777216, -1));
        sparseIntArray.put(fqd.K5, fr2.f(0.5f, -16777216, -1));
        int i2 = fqd.I5;
        sparseIntArray.put(i2, fr2.p(-1, 17));
        sparseIntArray.put(fqd.y8, -1);
        sparseIntArray.put(fqd.z8, -1);
        sparseIntArray.put(fqd.j7, -1152913);
        sparseIntArray.put(fqd.c6, 385875967);
        int i3 = fqd.C5;
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(fqd.Ef, -1);
        sparseIntArray.put(fqd.Ji, -1711276033);
        sparseIntArray.put(fqd.B6, fr2.f(0.5f, -16777216, -1));
        sparseIntArray.put(fqd.n5, fr2.f(0.5f, -16777216, -1));
        sparseIntArray.put(fqd.rj, fr2.f(0.2f, -16777216, -1));
        sparseIntArray.put(fqd.d5, -592138);
        sparseIntArray.put(fqd.l5, -8553091);
        sparseIntArray.put(fqd.p6, -1);
        sparseIntArray.put(fqd.Ff, 1946157055);
        sparseIntArray.put(fqd.Hf, 1946157055);
        sparseIntArray.put(fqd.gg, -1);
        sparseIntArray.put(fqd.vi, -1);
        sparseIntArray.put(fqd.m8, -1);
        sparseIntArray.put(fqd.ag, -1);
        sparseIntArray.put(fqd.uf, fr2.p(-1, 30));
        sparseIntArray.put(fqd.tf, -14670806);
        sparseIntArray.put(fqd.s8, -1);
        sparseIntArray.put(i, fr2.f(0.5f, -16777216, -1));
        sparseIntArray.put(i2, fr2.p(-1, 17));
        sparseIntArray.put(fqd.s6, fr2.p(-1, q28.K1));
        sparseIntArray.put(fqd.Le, -14606046);
        sparseIntArray.put(fqd.Ke, -1);
        sparseIntArray.put(fqd.Uf, -1221292);
        sparseIntArray.put(fqd.Pf, -1);
        sparseIntArray.put(fqd.Vf, -15033089);
        sparseIntArray.put(fqd.Qf, -1);
        sparseIntArray.put(fqd.Yf, 2030043135);
        sparseIntArray.put(fqd.Xf, -10638868);
        sparseIntArray.put(fqd.He, -1);
        sparseIntArray.put(fqd.Ge, fqd.q1(0.6f, -1));
        sparseIntArray.put(fqd.fg, -1515107571);
        sparseIntArray.put(fqd.Sc, -5316609);
        sparseIntArray.put(fqd.Fe, -1);
        sparseIntArray.put(fqd.Ie, fqd.q1(0.9f, -1));
        sparseIntArray.put(fqd.Fl, fqd.q1(0.8f, -1));
        sparseIntArray.put(fqd.De, -14670806);
        sparseIntArray.put(fqd.b5, -14737633);
        sparseIntArray.put(fqd.c5, -16777216);
        sparseIntArray.put(fqd.G5, -15393241);
        sparseIntArray.put(fqd.X5, -15198183);
        sparseIntArray.put(fqd.Hl, -15198183);
        sparseIntArray.put(fqd.Ll, -1);
        sparseIntArray.put(fqd.A6, -1);
        sparseIntArray.put(fqd.xf, -8553090);
        sparseIntArray.put(fqd.b6, -10177027);
        sparseIntArray.put(fqd.Bf, 181267199);
        sparseIntArray.put(fqd.vf, fr2.p(-1, q28.I1));
        sparseIntArray.put(fqd.yf, -2130706433);
        sparseIntArray.put(fqd.zf, fr2.p(-1, q28.I1));
        sparseIntArray.put(fqd.Af, -1);
        sparseIntArray.put(fqd.Cf, -10177041);
        sparseIntArray.put(fqd.wf, fr2.p(-16777216, 30));
        sparseIntArray.put(fqd.Df, fr2.p(-1, q28.I1));
        int i4 = fqd.X6;
        sparseIntArray.put(i4, -16777216);
        sparseIntArray.put(fqd.ig, -15033089);
        sparseIntArray.put(fqd.O5, -1);
        sparseIntArray.put(fqd.Y6, -14079703);
        sparseIntArray.put(fqd.Z6, -8158332);
        sparseIntArray.put(fqd.U6, -16777216);
        sparseIntArray.put(fqd.F6, -15033089);
        sparseIntArray.put(fqd.f6, -10177041);
        sparseIntArray.put(fqd.e6, -10177041);
        sparseIntArray.put(fqd.u6, fr2.f(0.3f, -1, -16777216));
        sparseIntArray.put(fqd.oj, -14605274);
        sparseIntArray.put(fqd.pj, -7616267);
        sparseIntArray.put(fqd.qj, -1);
        sparseIntArray.put(fqd.B8, -233499371);
        sparseIntArray.put(fqd.Gf, -1);
        sparseIntArray.put(fqd.v6, -8355712);
        sparseIntArray.put(fqd.Wg, -1);
        sparseIntArray.put(fqd.Og, -14538189);
        sparseIntArray.put(fqd.u5, -14538189);
        sparseIntArray.put(fqd.T8, -9316522);
        sparseIntArray.put(fqd.R8, -1446156);
        sparseIntArray.put(fqd.Wc, -2110438831);
        sparseIntArray.put(fqd.G6, -10263709);
        sparseIntArray.put(fqd.H6, -15033089);
        sparseIntArray.put(fqd.v5, -15033089);
        sparseIntArray.put(fqd.y5, -15033089);
        sparseIntArray.put(fqd.h5, -15033089);
        sparseIntArray.put(fqd.fk, -832444);
        sparseIntArray.put(fqd.c7, -12692893);
        int i5 = fqd.d7;
        sparseIntArray.put(i5, -10329502);
        sparseIntArray.put(fqd.w5, -1);
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(fqd.Li, -13816531);
        sparseIntArray.put(fqd.Mi, -1);
        sparseIntArray.put(fqd.Ki, -657931);
        sparseIntArray.put(fqd.D7, -1);
        sparseIntArray.put(fqd.Gi, -8553091);
        sparseIntArray.put(fqd.Hi, -10177041);
        sparseIntArray.put(fqd.A8, -232841441);
        sparseIntArray.put(fqd.n8, 385875967);
        sparseIntArray.put(fqd.g7, -12500671);
        sparseIntArray.put(fqd.f7, -13133079);
        sparseIntArray.put(fqd.h7, -1);
        sparseIntArray.put(fqd.xi, -15033089);
        sparseIntArray.put(fqd.e5, -10177041);
        sparseIntArray.put(fqd.L5, -1);
        sparseIntArray.put(fqd.Rc, -12147733);
        sparseIntArray.put(fqd.k5, -8553091);
        sparseIntArray.put(fqd.dj, -592138);
        sparseIntArray.put(fqd.fj, -14737633);
        sparseIntArray.put(fqd.gj, -12632257);
        sparseIntArray.put(fqd.ej, -8796932);
        sparseIntArray.put(fqd.sj, 1140850687);
        sparseIntArray.put(fqd.lb, fr2.f(0.4f, -16777216, -1));
        sparseIntArray.put(fqd.ob, 0);
        sparseIntArray.put(fqd.pb, 0);
        sparseIntArray.put(fqd.qb, 0);
        sparseIntArray.put(fqd.xe, fr2.p(-1, 75));
        sparseIntArray.put(fqd.b7, -10177041);
        sparseIntArray.put(i5, -12237499);
        sparseIntArray.put(fqd.e7, -1);
        sparseIntArray.put(fqd.E7, -10703370);
        sparseIntArray.put(fqd.F7, -12547121);
        sparseIntArray.put(fqd.El, -1);
        sparseIntArray.put(fqd.Cl, -1207959553);
        sparseIntArray.put(fqd.Dl, 352321535);
        sparseIntArray.put(fqd.Bj, -8553091);
        sparseIntArray.put(fqd.Ej, -11292689);
        sparseIntArray.put(fqd.Cj, -12829636);
        sparseIntArray.put(fqd.Dj, -11184811);
        sparseIntArray.put(fqd.Il, -15198183);
        k();
        paint.setColor(h(i4));
    }

    @Override // bqd
    public final boolean a() {
        return fqd.I.o();
    }

    @Override // bqd
    public final ColorFilter b() {
        PorterDuffColorFilter porterDuffColorFilter = this.e;
        if (porterDuffColorFilter != null) {
            return porterDuffColorFilter;
        }
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(h(fqd.A6), PorterDuff.Mode.SRC_IN);
        this.e = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    @Override // bqd
    public final Paint c(String str) {
        if (str.equals("paintDivider")) {
            return this.c;
        }
        int N0 = fqd.N0(str);
        return N0 != 0 ? d().c(N0) : fqd.W0(str);
    }

    @Override // bqd
    public final fqa d() {
        if (this.d == null) {
            fqa fqaVar = new fqa();
            this.d = fqaVar;
            fqaVar.i(1).c.a(fr2.f(0.1f, -16777216, -1));
            fqa fqaVar2 = this.d;
            fqaVar2.i(2).c.a(fr2.f(0.2f, -16777216, -1));
            this.d.i(3).c.a(TLObject.FLAG_30);
        }
        return this.d;
    }

    @Override // bqd
    public final boolean e() {
        return pwa.B0;
    }

    @Override // bqd
    public final int f(int i) {
        return h(i);
    }

    @Override // bqd
    public final boolean g() {
        return false;
    }

    @Override // bqd
    public final Drawable getDrawable(String str) {
        if (!Objects.equals(str, "drawableMsgOutMedia")) {
            return null;
        }
        hg7 hg7Var = this.f;
        if (hg7Var != null) {
            return hg7Var;
        }
        hg7 hg7Var2 = new hg7(1, true, false, this);
        this.f = hg7Var2;
        return hg7Var2;
    }

    @Override // bqd
    public final int h(int i) {
        SparseIntArray sparseIntArray = this.b;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        Integer valueOf = Integer.valueOf(i);
        HashSet hashSet = this.a;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Integer.valueOf(i));
        }
        return fqd.t0(i);
    }

    @Override // bqd
    public final int j(int i) {
        return h(i);
    }

    public void k() {
    }

    @Override // bqd
    public final void i(int i, int i2) {
    }
}
