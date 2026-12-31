// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class aff extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public yjf D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public yjf G;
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
    public in2 l;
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

    public aff(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static aff A(int i, CharSequence charSequence) {
        aff affVar = new aff(35);
        affVar.d = i;
        affVar.m = charSequence;
        return affVar;
    }

    public static aff B(String str, CharSequence charSequence, int i) {
        aff affVar = new aff(41);
        affVar.d = i;
        affVar.m = charSequence;
        affVar.p = str;
        return affVar;
    }

    public static aff C(int i, int i2, String str, String str2) {
        aff affVar = new aff(43);
        affVar.d = i;
        affVar.k = i2;
        affVar.m = str;
        affVar.n = str2;
        return affVar;
    }

    public static aff D(int i, CharSequence charSequence) {
        aff affVar = new aff(7);
        affVar.d = i;
        affVar.m = charSequence;
        return affVar;
    }

    public static aff E(CharSequence charSequence) {
        aff affVar = new aff(7);
        affVar.m = charSequence;
        return affVar;
    }

    public static aff F(int i) {
        aff affVar = new aff(28);
        affVar.A = i;
        return affVar;
    }

    public static aff G(int i, int i2) {
        aff affVar = new aff(28);
        affVar.d = i;
        affVar.A = i2;
        return affVar;
    }

    public static aff H(int i, String str) {
        aff affVar = new aff(39);
        affVar.d = i;
        affVar.m = str;
        affVar.A = 1;
        return affVar;
    }

    public static zef I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (zef) longSparseArray.get(i);
    }

    public static aff M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        zef zefVar = (zef) M.get(cls);
        if (zefVar != null) {
            return new aff(zefVar.a);
        }
        v8f.g(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static aff b(String str) {
        aff affVar = new aff(1);
        affVar.m = str;
        return affVar;
    }

    public static aff c(int i, int i2, String str) {
        aff affVar = new aff(3);
        affVar.d = i;
        affVar.k = i2;
        affVar.m = str;
        return affVar;
    }

    public static aff d(int i, int i2, String str, String str2) {
        aff affVar = new aff(3);
        affVar.d = i;
        affVar.k = i2;
        affVar.m = str;
        affVar.o = str2;
        return affVar;
    }

    public static aff e(int i, String str) {
        aff affVar = new aff(3);
        affVar.d = i;
        affVar.m = str;
        return affVar;
    }

    public static aff f(String str, CharSequence charSequence, int i) {
        aff affVar = new aff(3);
        affVar.d = i;
        affVar.m = str;
        affVar.o = charSequence;
        return affVar;
    }

    public static aff g(CharSequence charSequence) {
        aff affVar = new aff(7);
        affVar.m = charSequence;
        affVar.r = true;
        return affVar;
    }

    public static aff h(int i, int i2, g4b g4bVar) {
        aff affVar = new aff(i + 18);
        affVar.A = i2;
        affVar.H = g4bVar;
        return affVar;
    }

    public static aff i(int i, CharSequence charSequence) {
        aff affVar = new aff(4);
        affVar.d = i;
        affVar.m = charSequence;
        return affVar;
    }

    public static aff j(int i, View view) {
        aff affVar = new aff(-1);
        affVar.d = i;
        affVar.c = view;
        affVar.A = -1;
        return affVar;
    }

    public static aff k(View view) {
        aff affVar = new aff(-1);
        affVar.c = view;
        affVar.A = -1;
        return affVar;
    }

    public static aff l(int i, View view) {
        aff affVar = new aff(-4);
        affVar.d = i;
        affVar.c = view;
        affVar.A = -1;
        return affVar;
    }

    public static aff m(View view) {
        aff affVar = new aff(-4);
        affVar.c = view;
        affVar.A = -1;
        return affVar;
    }

    public static aff n(View view, int i) {
        aff affVar = new aff(-4);
        affVar.c = view;
        affVar.A = i;
        return affVar;
    }

    public static aff o(int i, String str, String str2) {
        aff affVar = new aff(40);
        affVar.d = i;
        affVar.m = str;
        affVar.p = str2;
        return affVar;
    }

    public static aff p(int i) {
        aff affVar = new aff(34);
        affVar.A = i;
        return affVar;
    }

    public static aff q(int i, int i2) {
        aff affVar = new aff(34);
        affVar.d = i;
        affVar.A = i2;
        return affVar;
    }

    public static aff r(View view, boolean z) {
        aff affVar = new aff(-3);
        affVar.c = view;
        affVar.A = 0;
        affVar.z = z ? 1 : 0;
        return affVar;
    }

    public static aff s(String str) {
        aff affVar = new aff(31);
        affVar.m = str;
        return affVar;
    }

    public static aff t(String str, String str2, View.OnClickListener onClickListener) {
        aff affVar = new aff(31);
        affVar.m = str;
        affVar.n = str2;
        affVar.E = onClickListener;
        return affVar;
    }

    public static aff u(int i, String str) {
        aff affVar = new aff(0);
        affVar.d = i;
        affVar.m = str;
        return affVar;
    }

    public static aff v(String str) {
        aff affVar = new aff(0);
        affVar.m = str;
        return affVar;
    }

    public static aff w(ek1 ek1Var) {
        aff affVar = new aff(24);
        affVar.H = ek1Var;
        return affVar;
    }

    public static aff x(TLObject tLObject) {
        aff affVar = new aff(32);
        affVar.H = tLObject;
        return affVar;
    }

    public static aff y(int i, CharSequence charSequence) {
        aff affVar = new aff(10);
        affVar.d = i;
        affVar.m = charSequence;
        return affVar;
    }

    public static aff z(int i, String str, String str2) {
        aff affVar = new aff(44);
        affVar.d = i;
        affVar.m = str;
        affVar.o = str2;
        return affVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        zef zefVar;
        return this.a >= 10000 && (hashMap = M) != null && (zefVar = (zef) hashMap.get(cls)) != null && zefVar.a == this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if (r4.m == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K(aff affVar) {
        int i = this.a;
        if (i != affVar.a || this.d != affVar.d || this.g != affVar.g) {
            return false;
        }
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 7) {
                    if (i != 26) {
                        if (i != 34 || this.A != affVar.A) {
                            return false;
                        }
                    }
                } else if (this.m == null) {
                }
            } else if (this.H != affVar.H || !TextUtils.equals(this.m, affVar.m) || !TextUtils.equals(this.o, affVar.o) || this.k != affVar.k || this.r != affVar.r || this.s != affVar.s) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(this.m, affVar.m);
    }

    public final boolean L(aff affVar) {
        return this.d == affVar.d && this.i == affVar.i && this.y == affVar.y && this.k == affVar.k && this.j == affVar.j && this.t == affVar.t && this.s == affVar.s && this.u == affVar.u && this.r == affVar.r && this.c == affVar.c && TextUtils.equals(this.m, affVar.m) && TextUtils.equals(this.n, affVar.n) && TextUtils.equals(this.o, affVar.o) && this.c == affVar.c && this.A == affVar.A && Math.abs(this.B - affVar.B) < 0.01f && this.C == affVar.C && this.l == affVar.l && Objects.equals(this.H, affVar.H) && Objects.equals(this.I, affVar.I);
    }

    public final void N(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override // na
    public final boolean a(na naVar) {
        zef I;
        if (this == naVar) {
            return true;
        }
        if (aff.class != naVar.getClass()) {
            return false;
        }
        aff affVar = (aff) naVar;
        int i = this.a;
        if (i == affVar.a) {
            return i == 31 ? TextUtils.equals(this.m, affVar.m) && TextUtils.equals(this.n, affVar.n) : i == 28 ? this.A == affVar.A : (i == 35 || i == 37) ? this.d == affVar.d && TextUtils.equals(this.m, affVar.m) && this.e == affVar.e : (i < 10000 || (I = I(i)) == null) ? K(affVar) : I.c(this, affVar);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        zef I;
        if (this == obj) {
            return true;
        }
        if (obj == null || aff.class != obj.getClass()) {
            return false;
        }
        aff affVar = (aff) obj;
        int i = this.a;
        if (i == affVar.a) {
            return (i == 36 || i == 35) ? this.d == affVar.d : i == 28 ? this.d == affVar.d : i == 31 ? TextUtils.equals(this.m, affVar.m) : (i < 10000 || (I = I(i)) == null) ? L(affVar) : I.e(this, affVar);
        }
        return false;
    }
}
