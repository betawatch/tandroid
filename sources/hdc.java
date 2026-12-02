// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hdc extends ja {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public vhc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public vhc G;
    public Object H;
    public Object I;
    public boolean J;
    public View c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public boolean j;
    public int k;
    public co2 l;
    public CharSequence m;
    public CharSequence n;
    public CharSequence o;
    public CharSequence p;
    public String[] q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public boolean x;
    public long y;
    public int z;

    public hdc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static hdc A(int i, CharSequence charSequence) {
        hdc hdcVar = new hdc(35);
        hdcVar.d = i;
        hdcVar.m = charSequence;
        return hdcVar;
    }

    public static hdc B(String str, CharSequence charSequence, int i) {
        hdc hdcVar = new hdc(41);
        hdcVar.d = i;
        hdcVar.m = charSequence;
        hdcVar.p = str;
        return hdcVar;
    }

    public static hdc C(int i, CharSequence charSequence) {
        hdc hdcVar = new hdc(7);
        hdcVar.d = i;
        hdcVar.m = charSequence;
        return hdcVar;
    }

    public static hdc D(CharSequence charSequence) {
        hdc hdcVar = new hdc(7);
        hdcVar.m = charSequence;
        return hdcVar;
    }

    public static hdc E(int i) {
        hdc hdcVar = new hdc(28);
        hdcVar.A = i;
        return hdcVar;
    }

    public static hdc F(int i, int i2) {
        hdc hdcVar = new hdc(28);
        hdcVar.d = i;
        hdcVar.A = i2;
        return hdcVar;
    }

    public static hdc G(int i, String str) {
        hdc hdcVar = new hdc(39);
        hdcVar.d = i;
        hdcVar.m = str;
        hdcVar.A = 1;
        return hdcVar;
    }

    public static gdc H(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (gdc) longSparseArray.get(i);
    }

    public static hdc L(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        gdc gdcVar = (gdc) M.get(cls);
        if (gdcVar != null) {
            return new hdc(gdcVar.a);
        }
        rmb.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static hdc b(String str) {
        hdc hdcVar = new hdc(1);
        hdcVar.m = str;
        return hdcVar;
    }

    public static hdc c(int i, int i2, String str) {
        hdc hdcVar = new hdc(3);
        hdcVar.d = i;
        hdcVar.k = i2;
        hdcVar.m = str;
        return hdcVar;
    }

    public static hdc d(int i, int i2, String str, String str2) {
        hdc hdcVar = new hdc(3);
        hdcVar.d = i;
        hdcVar.k = i2;
        hdcVar.m = str;
        hdcVar.o = str2;
        return hdcVar;
    }

    public static hdc e(int i, String str) {
        hdc hdcVar = new hdc(3);
        hdcVar.d = i;
        hdcVar.m = str;
        return hdcVar;
    }

    public static hdc f(String str, CharSequence charSequence, int i) {
        hdc hdcVar = new hdc(3);
        hdcVar.d = i;
        hdcVar.m = str;
        hdcVar.o = charSequence;
        return hdcVar;
    }

    public static hdc g(CharSequence charSequence) {
        hdc hdcVar = new hdc(7);
        hdcVar.m = charSequence;
        hdcVar.r = true;
        return hdcVar;
    }

    public static hdc h(int i, int i2, i6b i6bVar) {
        hdc hdcVar = new hdc(i + 18);
        hdcVar.A = i2;
        hdcVar.H = i6bVar;
        return hdcVar;
    }

    public static hdc i(int i, CharSequence charSequence) {
        hdc hdcVar = new hdc(4);
        hdcVar.d = i;
        hdcVar.m = charSequence;
        return hdcVar;
    }

    public static hdc j(int i, View view) {
        hdc hdcVar = new hdc(-1);
        hdcVar.d = i;
        hdcVar.c = view;
        hdcVar.A = -1;
        return hdcVar;
    }

    public static hdc k(View view) {
        hdc hdcVar = new hdc(-1);
        hdcVar.c = view;
        hdcVar.A = -1;
        return hdcVar;
    }

    public static hdc l(int i, View view) {
        hdc hdcVar = new hdc(-4);
        hdcVar.d = i;
        hdcVar.c = view;
        hdcVar.A = -1;
        return hdcVar;
    }

    public static hdc m(View view) {
        hdc hdcVar = new hdc(-4);
        hdcVar.c = view;
        hdcVar.A = -1;
        return hdcVar;
    }

    public static hdc n(View view, int i) {
        hdc hdcVar = new hdc(-4);
        hdcVar.c = view;
        hdcVar.A = i;
        return hdcVar;
    }

    public static hdc o(int i, String str, String str2) {
        hdc hdcVar = new hdc(40);
        hdcVar.d = i;
        hdcVar.m = str;
        hdcVar.p = str2;
        return hdcVar;
    }

    public static hdc p(int i) {
        hdc hdcVar = new hdc(34);
        hdcVar.A = i;
        return hdcVar;
    }

    public static hdc q(int i, int i2) {
        hdc hdcVar = new hdc(34);
        hdcVar.d = i;
        hdcVar.A = i2;
        return hdcVar;
    }

    public static hdc r(View view, boolean z) {
        hdc hdcVar = new hdc(-3);
        hdcVar.c = view;
        hdcVar.A = 0;
        hdcVar.z = z ? 1 : 0;
        return hdcVar;
    }

    public static hdc s(String str) {
        hdc hdcVar = new hdc(31);
        hdcVar.m = str;
        return hdcVar;
    }

    public static hdc t(String str, String str2, View.OnClickListener onClickListener) {
        hdc hdcVar = new hdc(31);
        hdcVar.m = str;
        hdcVar.n = str2;
        hdcVar.E = onClickListener;
        return hdcVar;
    }

    public static hdc u(int i, String str) {
        hdc hdcVar = new hdc(0);
        hdcVar.d = i;
        hdcVar.m = str;
        return hdcVar;
    }

    public static hdc v(String str) {
        hdc hdcVar = new hdc(0);
        hdcVar.m = str;
        return hdcVar;
    }

    public static hdc w(tj1 tj1Var) {
        hdc hdcVar = new hdc(24);
        hdcVar.H = tj1Var;
        return hdcVar;
    }

    public static hdc x(TLObject tLObject) {
        hdc hdcVar = new hdc(32);
        hdcVar.H = tLObject;
        return hdcVar;
    }

    public static hdc y(int i, CharSequence charSequence) {
        hdc hdcVar = new hdc(10);
        hdcVar.d = i;
        hdcVar.m = charSequence;
        return hdcVar;
    }

    public static hdc z(int i, String str, String str2) {
        hdc hdcVar = new hdc(44);
        hdcVar.d = i;
        hdcVar.m = str;
        hdcVar.o = str2;
        return hdcVar;
    }

    public final boolean I(Class cls) {
        HashMap hashMap;
        gdc gdcVar;
        return this.a >= 10000 && (hashMap = M) != null && (gdcVar = (gdc) hashMap.get(cls)) != null && gdcVar.a == this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if (r4.m == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean J(hdc hdcVar) {
        int i = this.a;
        if (i != hdcVar.a || this.d != hdcVar.d || this.g != hdcVar.g) {
            return false;
        }
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 7) {
                    if (i != 26) {
                        if (i != 34 || this.A != hdcVar.A) {
                            return false;
                        }
                    }
                } else if (this.m == null) {
                }
            } else if (this.H != hdcVar.H || !TextUtils.equals(this.m, hdcVar.m) || !TextUtils.equals(this.o, hdcVar.o) || this.k != hdcVar.k || this.r != hdcVar.r || this.s != hdcVar.s) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(this.m, hdcVar.m);
    }

    public final boolean K(hdc hdcVar) {
        return this.d == hdcVar.d && this.i == hdcVar.i && this.y == hdcVar.y && this.k == hdcVar.k && this.j == hdcVar.j && this.t == hdcVar.t && this.s == hdcVar.s && this.u == hdcVar.u && this.r == hdcVar.r && this.c == hdcVar.c && TextUtils.equals(this.m, hdcVar.m) && TextUtils.equals(this.n, hdcVar.n) && TextUtils.equals(this.o, hdcVar.o) && this.c == hdcVar.c && this.A == hdcVar.A && Math.abs(this.B - hdcVar.B) < 0.01f && this.C == hdcVar.C && this.l == hdcVar.l && Objects.equals(this.H, hdcVar.H) && Objects.equals(this.I, hdcVar.I);
    }

    public final void M(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override // ja
    public final boolean a(ja jaVar) {
        gdc H;
        if (this == jaVar) {
            return true;
        }
        if (hdc.class != jaVar.getClass()) {
            return false;
        }
        hdc hdcVar = (hdc) jaVar;
        int i = this.a;
        if (i == hdcVar.a) {
            return i == 31 ? TextUtils.equals(this.m, hdcVar.m) && TextUtils.equals(this.n, hdcVar.n) : i == 28 ? this.A == hdcVar.A : (i == 35 || i == 37) ? this.d == hdcVar.d && TextUtils.equals(this.m, hdcVar.m) && this.e == hdcVar.e : (i < 10000 || (H = H(i)) == null) ? J(hdcVar) : H.c(this, hdcVar);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        gdc H;
        if (this == obj) {
            return true;
        }
        if (obj == null || hdc.class != obj.getClass()) {
            return false;
        }
        hdc hdcVar = (hdc) obj;
        int i = this.a;
        if (i == hdcVar.a) {
            return (i == 36 || i == 35) ? this.d == hdcVar.d : i == 28 ? this.d == hdcVar.d : i == 31 ? TextUtils.equals(this.m, hdcVar.m) : (i < 10000 || (H = H(i)) == null) ? K(hdcVar) : H.e(this, hdcVar);
        }
        return false;
    }
}
