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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class s83 implements ayb {
    public final HashSet a = new HashSet();
    public final SparseIntArray b;
    public final Paint c;
    public wha d;
    public PorterDuffColorFilter e;
    public aa7 f;

    public s83() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.b = sparseIntArray;
        Paint paint = new Paint();
        this.c = paint;
        sparseIntArray.put(eyb.Hj, -1214008894);
        sparseIntArray.put(eyb.Ij, -1946157057);
        sparseIntArray.put(eyb.Jj, 452984831);
        sparseIntArray.put(eyb.Kj, -665229191);
        sparseIntArray.put(eyb.Lj, -667862461);
        sparseIntArray.put(eyb.Mj, -665229191);
        sparseIntArray.put(eyb.xj, -1);
        sparseIntArray.put(eyb.D5, -1);
        sparseIntArray.put(eyb.k7, -2406842);
        sparseIntArray.put(eyb.B5, -10177041);
        sparseIntArray.put(eyb.bg, hp2.f(0.2f, -16777216, -1));
        int i = eyb.J5;
        sparseIntArray.put(i, hp2.f(0.5f, -16777216, -1));
        sparseIntArray.put(eyb.K5, hp2.f(0.5f, -16777216, -1));
        int i2 = eyb.I5;
        sparseIntArray.put(i2, hp2.o(-1, 17));
        sparseIntArray.put(eyb.y8, -1);
        sparseIntArray.put(eyb.z8, -1);
        sparseIntArray.put(eyb.j7, -1152913);
        sparseIntArray.put(eyb.c6, 385875967);
        int i3 = eyb.C5;
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(eyb.Ef, -1);
        sparseIntArray.put(eyb.Ji, -1711276033);
        sparseIntArray.put(eyb.B6, hp2.f(0.5f, -16777216, -1));
        sparseIntArray.put(eyb.n5, hp2.f(0.5f, -16777216, -1));
        sparseIntArray.put(eyb.rj, hp2.f(0.2f, -16777216, -1));
        sparseIntArray.put(eyb.d5, -592138);
        sparseIntArray.put(eyb.l5, -8553091);
        sparseIntArray.put(eyb.p6, -1);
        sparseIntArray.put(eyb.Ff, 1946157055);
        sparseIntArray.put(eyb.Hf, 1946157055);
        sparseIntArray.put(eyb.gg, -1);
        sparseIntArray.put(eyb.vi, -1);
        sparseIntArray.put(eyb.m8, -1);
        sparseIntArray.put(eyb.ag, -1);
        sparseIntArray.put(eyb.uf, hp2.o(-1, 30));
        sparseIntArray.put(eyb.tf, -14670806);
        sparseIntArray.put(eyb.s8, -1);
        sparseIntArray.put(i, hp2.f(0.5f, -16777216, -1));
        sparseIntArray.put(i2, hp2.o(-1, 17));
        sparseIntArray.put(eyb.s6, hp2.o(-1, sv7.K1));
        sparseIntArray.put(eyb.Le, -14606046);
        sparseIntArray.put(eyb.Ke, -1);
        sparseIntArray.put(eyb.Uf, -1221292);
        sparseIntArray.put(eyb.Pf, -1);
        sparseIntArray.put(eyb.Vf, -15033089);
        sparseIntArray.put(eyb.Qf, -1);
        sparseIntArray.put(eyb.Yf, 2030043135);
        sparseIntArray.put(eyb.Xf, -10638868);
        sparseIntArray.put(eyb.He, -1);
        sparseIntArray.put(eyb.Ge, eyb.p1(0.6f, -1));
        sparseIntArray.put(eyb.fg, -1515107571);
        sparseIntArray.put(eyb.Sc, -5316609);
        sparseIntArray.put(eyb.Fe, -1);
        sparseIntArray.put(eyb.Ie, eyb.p1(0.9f, -1));
        sparseIntArray.put(eyb.Fl, eyb.p1(0.8f, -1));
        sparseIntArray.put(eyb.De, -14670806);
        sparseIntArray.put(eyb.b5, -14737633);
        sparseIntArray.put(eyb.c5, -16777216);
        sparseIntArray.put(eyb.G5, -15393241);
        sparseIntArray.put(eyb.X5, -15198183);
        sparseIntArray.put(eyb.Hl, -15198183);
        sparseIntArray.put(eyb.Ll, -1);
        sparseIntArray.put(eyb.A6, -1);
        sparseIntArray.put(eyb.xf, -8553090);
        sparseIntArray.put(eyb.b6, -10177027);
        sparseIntArray.put(eyb.Bf, 181267199);
        sparseIntArray.put(eyb.vf, hp2.o(-1, sv7.I1));
        sparseIntArray.put(eyb.yf, -2130706433);
        sparseIntArray.put(eyb.zf, hp2.o(-1, sv7.I1));
        sparseIntArray.put(eyb.Af, -1);
        sparseIntArray.put(eyb.Cf, -10177041);
        sparseIntArray.put(eyb.wf, hp2.o(-16777216, 30));
        sparseIntArray.put(eyb.Df, hp2.o(-1, sv7.I1));
        int i4 = eyb.X6;
        sparseIntArray.put(i4, -16777216);
        sparseIntArray.put(eyb.ig, -15033089);
        sparseIntArray.put(eyb.O5, -1);
        sparseIntArray.put(eyb.Y6, -14079703);
        sparseIntArray.put(eyb.Z6, -8158332);
        sparseIntArray.put(eyb.U6, -16777216);
        sparseIntArray.put(eyb.F6, -15033089);
        sparseIntArray.put(eyb.f6, -10177041);
        sparseIntArray.put(eyb.e6, -10177041);
        sparseIntArray.put(eyb.u6, hp2.f(0.3f, -1, -16777216));
        sparseIntArray.put(eyb.oj, -14605274);
        sparseIntArray.put(eyb.pj, -7616267);
        sparseIntArray.put(eyb.qj, -1);
        sparseIntArray.put(eyb.B8, -233499371);
        sparseIntArray.put(eyb.Gf, -1);
        sparseIntArray.put(eyb.v6, -8355712);
        sparseIntArray.put(eyb.Wg, -1);
        sparseIntArray.put(eyb.Og, -14538189);
        sparseIntArray.put(eyb.u5, -14538189);
        sparseIntArray.put(eyb.T8, -9316522);
        sparseIntArray.put(eyb.R8, -1446156);
        sparseIntArray.put(eyb.Wc, -2110438831);
        sparseIntArray.put(eyb.G6, -10263709);
        sparseIntArray.put(eyb.H6, -15033089);
        sparseIntArray.put(eyb.v5, -15033089);
        sparseIntArray.put(eyb.y5, -15033089);
        sparseIntArray.put(eyb.h5, -15033089);
        sparseIntArray.put(eyb.fk, -832444);
        sparseIntArray.put(eyb.c7, -12692893);
        int i5 = eyb.d7;
        sparseIntArray.put(i5, -10329502);
        sparseIntArray.put(eyb.w5, -1);
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(eyb.Li, -13816531);
        sparseIntArray.put(eyb.Mi, -1);
        sparseIntArray.put(eyb.Ki, -657931);
        sparseIntArray.put(eyb.D7, -1);
        sparseIntArray.put(eyb.Gi, -8553091);
        sparseIntArray.put(eyb.Hi, -10177041);
        sparseIntArray.put(eyb.A8, -232841441);
        sparseIntArray.put(eyb.n8, 385875967);
        sparseIntArray.put(eyb.g7, -12500671);
        sparseIntArray.put(eyb.f7, -13133079);
        sparseIntArray.put(eyb.h7, -1);
        sparseIntArray.put(eyb.xi, -15033089);
        sparseIntArray.put(eyb.e5, -10177041);
        sparseIntArray.put(eyb.L5, -1);
        sparseIntArray.put(eyb.Rc, -12147733);
        sparseIntArray.put(eyb.k5, -8553091);
        sparseIntArray.put(eyb.dj, -592138);
        sparseIntArray.put(eyb.fj, -14737633);
        sparseIntArray.put(eyb.gj, -12632257);
        sparseIntArray.put(eyb.ej, -8796932);
        sparseIntArray.put(eyb.sj, 1140850687);
        sparseIntArray.put(eyb.lb, hp2.f(0.4f, -16777216, -1));
        sparseIntArray.put(eyb.ob, 0);
        sparseIntArray.put(eyb.pb, 0);
        sparseIntArray.put(eyb.qb, 0);
        sparseIntArray.put(eyb.xe, hp2.o(-1, 75));
        sparseIntArray.put(eyb.b7, -10177041);
        sparseIntArray.put(i5, -12237499);
        sparseIntArray.put(eyb.e7, -1);
        sparseIntArray.put(eyb.E7, -10703370);
        sparseIntArray.put(eyb.F7, -12547121);
        sparseIntArray.put(eyb.El, -1);
        sparseIntArray.put(eyb.Cl, -1207959553);
        sparseIntArray.put(eyb.Dl, 352321535);
        sparseIntArray.put(eyb.Bj, -8553091);
        sparseIntArray.put(eyb.Ej, -11292689);
        sparseIntArray.put(eyb.Cj, -12829636);
        sparseIntArray.put(eyb.Dj, -11184811);
        sparseIntArray.put(eyb.Il, -15198183);
        l();
        paint.setColor(i(i4));
    }

    @Override // ayb
    public final boolean a() {
        return eyb.I.o();
    }

    @Override // ayb
    public final ColorFilter b() {
        PorterDuffColorFilter porterDuffColorFilter = this.e;
        if (porterDuffColorFilter != null) {
            return porterDuffColorFilter;
        }
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i(eyb.A6), PorterDuff.Mode.SRC_IN);
        this.e = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    @Override // ayb
    public final Paint c(String str) {
        int i;
        if (str.equals("paintDivider")) {
            return this.c;
        }
        int i2 = eyb.a;
        i = 2;
        switch (str) {
            case "paintChatMessageBackgroundSelected":
                i = 3;
                break;
            case "paintChatActionBackground":
                i = 1;
                break;
            case "paintChatActionBackgroundSelected":
                break;
            default:
                i = 0;
                break;
        }
        return i != 0 ? d().c(i) : eyb.U0(str);
    }

    @Override // ayb
    public final wha d() {
        if (this.d == null) {
            wha whaVar = new wha();
            this.d = whaVar;
            whaVar.i(1).c.a(hp2.f(0.1f, -16777216, -1));
            wha whaVar2 = this.d;
            whaVar2.i(2).c.a(hp2.f(0.2f, -16777216, -1));
            this.d.i(3).c.a(TLObject.FLAG_30);
        }
        return this.d;
    }

    @Override // ayb
    public final boolean e() {
        return hoa.C0;
    }

    @Override // ayb
    public final int f(int i) {
        return i(i);
    }

    @Override // ayb
    public final boolean g() {
        return false;
    }

    @Override // ayb
    public final Drawable getDrawable(String str) {
        if (!Objects.equals(str, "drawableMsgOutMedia")) {
            return null;
        }
        aa7 aa7Var = this.f;
        if (aa7Var != null) {
            return aa7Var;
        }
        aa7 aa7Var2 = new aa7(1, true, false, this);
        this.f = aa7Var2;
        return aa7Var2;
    }

    @Override // ayb
    public final int i(int i) {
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
        return eyb.t0(i);
    }

    @Override // ayb
    public final int k(int i) {
        return i(i);
    }

    @Override // ayb
    public final ayb h() {
        return this;
    }

    public void l() {
    }

    @Override // ayb
    public final void j(int i, int i2) {
    }
}
