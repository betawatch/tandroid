// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bec extends ka {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public pic D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public pic G;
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
    public po2 l;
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

    public bec(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static bec A(int i, CharSequence charSequence) {
        bec becVar = new bec(35);
        becVar.d = i;
        becVar.m = charSequence;
        return becVar;
    }

    public static bec B(String str, CharSequence charSequence, int i) {
        bec becVar = new bec(41);
        becVar.d = i;
        becVar.m = charSequence;
        becVar.p = str;
        return becVar;
    }

    public static bec C(int i, CharSequence charSequence) {
        bec becVar = new bec(7);
        becVar.d = i;
        becVar.m = charSequence;
        return becVar;
    }

    public static bec D(CharSequence charSequence) {
        bec becVar = new bec(7);
        becVar.m = charSequence;
        return becVar;
    }

    public static bec E(int i) {
        bec becVar = new bec(28);
        becVar.A = i;
        return becVar;
    }

    public static bec F(int i, int i2) {
        bec becVar = new bec(28);
        becVar.d = i;
        becVar.A = i2;
        return becVar;
    }

    public static bec G(int i, String str) {
        bec becVar = new bec(39);
        becVar.d = i;
        becVar.m = str;
        becVar.A = 1;
        return becVar;
    }

    public static aec H(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (aec) longSparseArray.get(i);
    }

    public static bec L(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        aec aecVar = (aec) M.get(cls);
        if (aecVar != null) {
            return new bec(aecVar.a);
        }
        jnb.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static bec b(String str) {
        bec becVar = new bec(1);
        becVar.m = str;
        return becVar;
    }

    public static bec c(int i, int i2, String str) {
        bec becVar = new bec(3);
        becVar.d = i;
        becVar.k = i2;
        becVar.m = str;
        return becVar;
    }

    public static bec d(int i, int i2, String str, String str2) {
        bec becVar = new bec(3);
        becVar.d = i;
        becVar.k = i2;
        becVar.m = str;
        becVar.o = str2;
        return becVar;
    }

    public static bec e(int i, String str) {
        bec becVar = new bec(3);
        becVar.d = i;
        becVar.m = str;
        return becVar;
    }

    public static bec f(String str, CharSequence charSequence, int i) {
        bec becVar = new bec(3);
        becVar.d = i;
        becVar.m = str;
        becVar.o = charSequence;
        return becVar;
    }

    public static bec g(CharSequence charSequence) {
        bec becVar = new bec(7);
        becVar.m = charSequence;
        becVar.r = true;
        return becVar;
    }

    public static bec h(int i, int i2, a7b a7bVar) {
        bec becVar = new bec(i + 18);
        becVar.A = i2;
        becVar.H = a7bVar;
        return becVar;
    }

    public static bec i(int i, CharSequence charSequence) {
        bec becVar = new bec(4);
        becVar.d = i;
        becVar.m = charSequence;
        return becVar;
    }

    public static bec j(int i, View view) {
        bec becVar = new bec(-1);
        becVar.d = i;
        becVar.c = view;
        becVar.A = -1;
        return becVar;
    }

    public static bec k(View view) {
        bec becVar = new bec(-1);
        becVar.c = view;
        becVar.A = -1;
        return becVar;
    }

    public static bec l(int i, View view) {
        bec becVar = new bec(-4);
        becVar.d = i;
        becVar.c = view;
        becVar.A = -1;
        return becVar;
    }

    public static bec m(View view) {
        bec becVar = new bec(-4);
        becVar.c = view;
        becVar.A = -1;
        return becVar;
    }

    public static bec n(View view, int i) {
        bec becVar = new bec(-4);
        becVar.c = view;
        becVar.A = i;
        return becVar;
    }

    public static bec o(int i, String str, String str2) {
        bec becVar = new bec(40);
        becVar.d = i;
        becVar.m = str;
        becVar.p = str2;
        return becVar;
    }

    public static bec p(int i) {
        bec becVar = new bec(34);
        becVar.A = i;
        return becVar;
    }

    public static bec q(int i, int i2) {
        bec becVar = new bec(34);
        becVar.d = i;
        becVar.A = i2;
        return becVar;
    }

    public static bec r(View view, boolean z) {
        bec becVar = new bec(-3);
        becVar.c = view;
        becVar.A = 0;
        becVar.z = z ? 1 : 0;
        return becVar;
    }

    public static bec s(String str) {
        bec becVar = new bec(31);
        becVar.m = str;
        return becVar;
    }

    public static bec t(String str, String str2, View.OnClickListener onClickListener) {
        bec becVar = new bec(31);
        becVar.m = str;
        becVar.n = str2;
        becVar.E = onClickListener;
        return becVar;
    }

    public static bec u(int i, String str) {
        bec becVar = new bec(0);
        becVar.d = i;
        becVar.m = str;
        return becVar;
    }

    public static bec v(String str) {
        bec becVar = new bec(0);
        becVar.m = str;
        return becVar;
    }

    public static bec w(gk1 gk1Var) {
        bec becVar = new bec(24);
        becVar.H = gk1Var;
        return becVar;
    }

    public static bec x(TLObject tLObject) {
        bec becVar = new bec(32);
        becVar.H = tLObject;
        return becVar;
    }

    public static bec y(int i, CharSequence charSequence) {
        bec becVar = new bec(10);
        becVar.d = i;
        becVar.m = charSequence;
        return becVar;
    }

    public static bec z(int i, String str, String str2) {
        bec becVar = new bec(44);
        becVar.d = i;
        becVar.m = str;
        becVar.o = str2;
        return becVar;
    }

    public final boolean I(Class cls) {
        HashMap hashMap;
        aec aecVar;
        return this.a >= 10000 && (hashMap = M) != null && (aecVar = (aec) hashMap.get(cls)) != null && aecVar.a == this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if (r4.m == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean J(bec becVar) {
        int i = this.a;
        if (i != becVar.a || this.d != becVar.d || this.g != becVar.g) {
            return false;
        }
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 7) {
                    if (i != 26) {
                        if (i != 34 || this.A != becVar.A) {
                            return false;
                        }
                    }
                } else if (this.m == null) {
                }
            } else if (this.H != becVar.H || !TextUtils.equals(this.m, becVar.m) || !TextUtils.equals(this.o, becVar.o) || this.k != becVar.k || this.r != becVar.r || this.s != becVar.s) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(this.m, becVar.m);
    }

    public final boolean K(bec becVar) {
        return this.d == becVar.d && this.i == becVar.i && this.y == becVar.y && this.k == becVar.k && this.j == becVar.j && this.t == becVar.t && this.s == becVar.s && this.u == becVar.u && this.r == becVar.r && this.c == becVar.c && TextUtils.equals(this.m, becVar.m) && TextUtils.equals(this.n, becVar.n) && TextUtils.equals(this.o, becVar.o) && this.c == becVar.c && this.A == becVar.A && Math.abs(this.B - becVar.B) < 0.01f && this.C == becVar.C && this.l == becVar.l && Objects.equals(this.H, becVar.H) && Objects.equals(this.I, becVar.I);
    }

    public final void M(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override // ka
    public final boolean a(ka kaVar) {
        aec H;
        if (this == kaVar) {
            return true;
        }
        if (bec.class != kaVar.getClass()) {
            return false;
        }
        bec becVar = (bec) kaVar;
        int i = this.a;
        if (i == becVar.a) {
            return i == 31 ? TextUtils.equals(this.m, becVar.m) && TextUtils.equals(this.n, becVar.n) : i == 28 ? this.A == becVar.A : (i == 35 || i == 37) ? this.d == becVar.d && TextUtils.equals(this.m, becVar.m) && this.e == becVar.e : (i < 10000 || (H = H(i)) == null) ? J(becVar) : H.c(this, becVar);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        aec H;
        if (this == obj) {
            return true;
        }
        if (obj == null || bec.class != obj.getClass()) {
            return false;
        }
        bec becVar = (bec) obj;
        int i = this.a;
        if (i == becVar.a) {
            return (i == 36 || i == 35) ? this.d == becVar.d : i == 28 ? this.d == becVar.d : i == 31 ? TextUtils.equals(this.m, becVar.m) : (i < 10000 || (H = H(i)) == null) ? K(becVar) : H.e(this, becVar);
        }
        return false;
    }
}
