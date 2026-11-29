// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ebc extends ka {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public rfc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public rfc G;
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
    public go2 l;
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

    public ebc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static ebc A(String str, CharSequence charSequence, int i) {
        ebc ebcVar = new ebc(41);
        ebcVar.d = i;
        ebcVar.m = charSequence;
        ebcVar.p = str;
        return ebcVar;
    }

    public static ebc B(int i, CharSequence charSequence) {
        ebc ebcVar = new ebc(7);
        ebcVar.d = i;
        ebcVar.m = charSequence;
        return ebcVar;
    }

    public static ebc C(CharSequence charSequence) {
        ebc ebcVar = new ebc(7);
        ebcVar.m = charSequence;
        return ebcVar;
    }

    public static ebc D(int i) {
        ebc ebcVar = new ebc(28);
        ebcVar.A = i;
        return ebcVar;
    }

    public static ebc E(int i, int i2) {
        ebc ebcVar = new ebc(28);
        ebcVar.d = i;
        ebcVar.A = i2;
        return ebcVar;
    }

    public static ebc F(int i, String str) {
        ebc ebcVar = new ebc(39);
        ebcVar.d = i;
        ebcVar.m = str;
        ebcVar.A = 1;
        return ebcVar;
    }

    public static dbc G(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (dbc) longSparseArray.get(i);
    }

    public static ebc K(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        dbc dbcVar = (dbc) M.get(cls);
        if (dbcVar != null) {
            return new ebc(dbcVar.a);
        }
        okb.e(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static ebc b(String str) {
        ebc ebcVar = new ebc(1);
        ebcVar.m = str;
        return ebcVar;
    }

    public static ebc c(int i, int i2, String str) {
        ebc ebcVar = new ebc(3);
        ebcVar.d = i;
        ebcVar.k = i2;
        ebcVar.m = str;
        return ebcVar;
    }

    public static ebc d(int i, int i2, String str, String str2) {
        ebc ebcVar = new ebc(3);
        ebcVar.d = i;
        ebcVar.k = i2;
        ebcVar.m = str;
        ebcVar.o = str2;
        return ebcVar;
    }

    public static ebc e(int i, String str) {
        ebc ebcVar = new ebc(3);
        ebcVar.d = i;
        ebcVar.m = str;
        return ebcVar;
    }

    public static ebc f(String str, CharSequence charSequence, int i) {
        ebc ebcVar = new ebc(3);
        ebcVar.d = i;
        ebcVar.m = str;
        ebcVar.o = charSequence;
        return ebcVar;
    }

    public static ebc g(CharSequence charSequence) {
        ebc ebcVar = new ebc(7);
        ebcVar.m = charSequence;
        ebcVar.r = true;
        return ebcVar;
    }

    public static ebc h(int i, int i2, c4b c4bVar) {
        ebc ebcVar = new ebc(i + 18);
        ebcVar.A = i2;
        ebcVar.H = c4bVar;
        return ebcVar;
    }

    public static ebc i(int i, CharSequence charSequence) {
        ebc ebcVar = new ebc(4);
        ebcVar.d = i;
        ebcVar.m = charSequence;
        return ebcVar;
    }

    public static ebc j(int i, View view) {
        ebc ebcVar = new ebc(-1);
        ebcVar.d = i;
        ebcVar.c = view;
        ebcVar.A = -1;
        return ebcVar;
    }

    public static ebc k(View view) {
        ebc ebcVar = new ebc(-1);
        ebcVar.c = view;
        ebcVar.A = -1;
        return ebcVar;
    }

    public static ebc l(int i, View view) {
        ebc ebcVar = new ebc(-4);
        ebcVar.d = i;
        ebcVar.c = view;
        ebcVar.A = -1;
        return ebcVar;
    }

    public static ebc m(View view) {
        ebc ebcVar = new ebc(-4);
        ebcVar.c = view;
        ebcVar.A = -1;
        return ebcVar;
    }

    public static ebc n(View view, int i) {
        ebc ebcVar = new ebc(-4);
        ebcVar.c = view;
        ebcVar.A = i;
        return ebcVar;
    }

    public static ebc o(int i, String str, String str2) {
        ebc ebcVar = new ebc(40);
        ebcVar.d = i;
        ebcVar.m = str;
        ebcVar.p = str2;
        return ebcVar;
    }

    public static ebc p(int i) {
        ebc ebcVar = new ebc(34);
        ebcVar.A = i;
        return ebcVar;
    }

    public static ebc q(int i, int i2) {
        ebc ebcVar = new ebc(34);
        ebcVar.d = i;
        ebcVar.A = i2;
        return ebcVar;
    }

    public static ebc r(String str) {
        ebc ebcVar = new ebc(31);
        ebcVar.m = str;
        return ebcVar;
    }

    public static ebc s(String str, String str2, View.OnClickListener onClickListener) {
        ebc ebcVar = new ebc(31);
        ebcVar.m = str;
        ebcVar.n = str2;
        ebcVar.E = onClickListener;
        return ebcVar;
    }

    public static ebc t(int i, String str) {
        ebc ebcVar = new ebc(0);
        ebcVar.d = i;
        ebcVar.m = str;
        return ebcVar;
    }

    public static ebc u(String str) {
        ebc ebcVar = new ebc(0);
        ebcVar.m = str;
        return ebcVar;
    }

    public static ebc v(gk1 gk1Var) {
        ebc ebcVar = new ebc(24);
        ebcVar.H = gk1Var;
        return ebcVar;
    }

    public static ebc w(TLObject tLObject) {
        ebc ebcVar = new ebc(32);
        ebcVar.H = tLObject;
        return ebcVar;
    }

    public static ebc x(int i, CharSequence charSequence) {
        ebc ebcVar = new ebc(10);
        ebcVar.d = i;
        ebcVar.m = charSequence;
        return ebcVar;
    }

    public static ebc y(int i, String str, String str2) {
        ebc ebcVar = new ebc(44);
        ebcVar.d = i;
        ebcVar.m = str;
        ebcVar.o = str2;
        return ebcVar;
    }

    public static ebc z(int i, CharSequence charSequence) {
        ebc ebcVar = new ebc(35);
        ebcVar.d = i;
        ebcVar.m = charSequence;
        return ebcVar;
    }

    public final boolean H(Class cls) {
        HashMap hashMap;
        dbc dbcVar;
        return this.a >= 10000 && (hashMap = M) != null && (dbcVar = (dbc) hashMap.get(cls)) != null && dbcVar.a == this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if (r4.m == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean I(ebc ebcVar) {
        int i = this.a;
        if (i != ebcVar.a || this.d != ebcVar.d || this.g != ebcVar.g) {
            return false;
        }
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 7) {
                    if (i != 26) {
                        if (i != 34 || this.A != ebcVar.A) {
                            return false;
                        }
                    }
                } else if (this.m == null) {
                }
            } else if (this.H != ebcVar.H || !TextUtils.equals(this.m, ebcVar.m) || !TextUtils.equals(this.o, ebcVar.o) || this.k != ebcVar.k || this.r != ebcVar.r || this.s != ebcVar.s) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(this.m, ebcVar.m);
    }

    public final boolean J(ebc ebcVar) {
        return this.d == ebcVar.d && this.i == ebcVar.i && this.y == ebcVar.y && this.k == ebcVar.k && this.j == ebcVar.j && this.t == ebcVar.t && this.s == ebcVar.s && this.u == ebcVar.u && this.r == ebcVar.r && this.c == ebcVar.c && TextUtils.equals(this.m, ebcVar.m) && TextUtils.equals(this.n, ebcVar.n) && TextUtils.equals(this.o, ebcVar.o) && this.c == ebcVar.c && this.A == ebcVar.A && Math.abs(this.B - ebcVar.B) < 0.01f && this.C == ebcVar.C && this.l == ebcVar.l && Objects.equals(this.H, ebcVar.H) && Objects.equals(this.I, ebcVar.I);
    }

    public final void L(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override // ka
    public final boolean a(ka kaVar) {
        dbc G;
        if (this == kaVar) {
            return true;
        }
        if (ebc.class != kaVar.getClass()) {
            return false;
        }
        ebc ebcVar = (ebc) kaVar;
        int i = this.a;
        if (i == ebcVar.a) {
            return i == 31 ? TextUtils.equals(this.m, ebcVar.m) && TextUtils.equals(this.n, ebcVar.n) : i == 28 ? this.A == ebcVar.A : (i == 35 || i == 37) ? this.d == ebcVar.d && TextUtils.equals(this.m, ebcVar.m) && this.e == ebcVar.e : (i < 10000 || (G = G(i)) == null) ? I(ebcVar) : G.c(this, ebcVar);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        dbc G;
        if (this == obj) {
            return true;
        }
        if (obj == null || ebc.class != obj.getClass()) {
            return false;
        }
        ebc ebcVar = (ebc) obj;
        int i = this.a;
        if (i == ebcVar.a) {
            return (i == 36 || i == 35) ? this.d == ebcVar.d : i == 28 ? this.d == ebcVar.d : i == 31 ? TextUtils.equals(this.m, ebcVar.m) : (i < 10000 || (G = G(i)) == null) ? J(ebcVar) : G.e(this, ebcVar);
        }
        return false;
    }
}
