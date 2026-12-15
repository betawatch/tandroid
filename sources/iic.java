// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class iic extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public zmc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public zmc G;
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
    public lp2 l;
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

    public iic(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static iic A(int i, CharSequence charSequence) {
        iic iicVar = new iic(35);
        iicVar.d = i;
        iicVar.m = charSequence;
        return iicVar;
    }

    public static iic B(String str, CharSequence charSequence, int i) {
        iic iicVar = new iic(41);
        iicVar.d = i;
        iicVar.m = charSequence;
        iicVar.p = str;
        return iicVar;
    }

    public static iic C(int i, int i2, String str, String str2) {
        iic iicVar = new iic(43);
        iicVar.d = i;
        iicVar.k = i2;
        iicVar.m = str;
        iicVar.n = str2;
        return iicVar;
    }

    public static iic D(int i, CharSequence charSequence) {
        iic iicVar = new iic(7);
        iicVar.d = i;
        iicVar.m = charSequence;
        return iicVar;
    }

    public static iic E(CharSequence charSequence) {
        iic iicVar = new iic(7);
        iicVar.m = charSequence;
        return iicVar;
    }

    public static iic F(int i) {
        iic iicVar = new iic(28);
        iicVar.A = i;
        return iicVar;
    }

    public static iic G(int i, int i2) {
        iic iicVar = new iic(28);
        iicVar.d = i;
        iicVar.A = i2;
        return iicVar;
    }

    public static iic H(int i, String str) {
        iic iicVar = new iic(39);
        iicVar.d = i;
        iicVar.m = str;
        iicVar.A = 1;
        return iicVar;
    }

    public static hic I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (hic) longSparseArray.get(i);
    }

    public static iic M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        hic hicVar = (hic) M.get(cls);
        if (hicVar != null) {
            return new iic(hicVar.a);
        }
        pfc.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static iic b(String str) {
        iic iicVar = new iic(1);
        iicVar.m = str;
        return iicVar;
    }

    public static iic c(int i, int i2, String str) {
        iic iicVar = new iic(3);
        iicVar.d = i;
        iicVar.k = i2;
        iicVar.m = str;
        return iicVar;
    }

    public static iic d(int i, int i2, String str, String str2) {
        iic iicVar = new iic(3);
        iicVar.d = i;
        iicVar.k = i2;
        iicVar.m = str;
        iicVar.o = str2;
        return iicVar;
    }

    public static iic e(int i, String str) {
        iic iicVar = new iic(3);
        iicVar.d = i;
        iicVar.m = str;
        return iicVar;
    }

    public static iic f(String str, CharSequence charSequence, int i) {
        iic iicVar = new iic(3);
        iicVar.d = i;
        iicVar.m = str;
        iicVar.o = charSequence;
        return iicVar;
    }

    public static iic g(CharSequence charSequence) {
        iic iicVar = new iic(7);
        iicVar.m = charSequence;
        iicVar.r = true;
        return iicVar;
    }

    public static iic h(int i, int i2, fbb fbbVar) {
        iic iicVar = new iic(i + 18);
        iicVar.A = i2;
        iicVar.H = fbbVar;
        return iicVar;
    }

    public static iic i(int i, CharSequence charSequence) {
        iic iicVar = new iic(4);
        iicVar.d = i;
        iicVar.m = charSequence;
        return iicVar;
    }

    public static iic j(int i, View view) {
        iic iicVar = new iic(-1);
        iicVar.d = i;
        iicVar.c = view;
        iicVar.A = -1;
        return iicVar;
    }

    public static iic k(View view) {
        iic iicVar = new iic(-1);
        iicVar.c = view;
        iicVar.A = -1;
        return iicVar;
    }

    public static iic l(int i, View view) {
        iic iicVar = new iic(-4);
        iicVar.d = i;
        iicVar.c = view;
        iicVar.A = -1;
        return iicVar;
    }

    public static iic m(View view) {
        iic iicVar = new iic(-4);
        iicVar.c = view;
        iicVar.A = -1;
        return iicVar;
    }

    public static iic n(View view, int i) {
        iic iicVar = new iic(-4);
        iicVar.c = view;
        iicVar.A = i;
        return iicVar;
    }

    public static iic o(int i, String str, String str2) {
        iic iicVar = new iic(40);
        iicVar.d = i;
        iicVar.m = str;
        iicVar.p = str2;
        return iicVar;
    }

    public static iic p(int i) {
        iic iicVar = new iic(34);
        iicVar.A = i;
        return iicVar;
    }

    public static iic q(int i, int i2) {
        iic iicVar = new iic(34);
        iicVar.d = i;
        iicVar.A = i2;
        return iicVar;
    }

    public static iic r(View view, boolean z) {
        iic iicVar = new iic(-3);
        iicVar.c = view;
        iicVar.A = 0;
        iicVar.z = z ? 1 : 0;
        return iicVar;
    }

    public static iic s(String str) {
        iic iicVar = new iic(31);
        iicVar.m = str;
        return iicVar;
    }

    public static iic t(String str, String str2, View.OnClickListener onClickListener) {
        iic iicVar = new iic(31);
        iicVar.m = str;
        iicVar.n = str2;
        iicVar.E = onClickListener;
        return iicVar;
    }

    public static iic u(int i, String str) {
        iic iicVar = new iic(0);
        iicVar.d = i;
        iicVar.m = str;
        return iicVar;
    }

    public static iic v(String str) {
        iic iicVar = new iic(0);
        iicVar.m = str;
        return iicVar;
    }

    public static iic w(sk1 sk1Var) {
        iic iicVar = new iic(24);
        iicVar.H = sk1Var;
        return iicVar;
    }

    public static iic x(TLObject tLObject) {
        iic iicVar = new iic(32);
        iicVar.H = tLObject;
        return iicVar;
    }

    public static iic y(int i, CharSequence charSequence) {
        iic iicVar = new iic(10);
        iicVar.d = i;
        iicVar.m = charSequence;
        return iicVar;
    }

    public static iic z(int i, String str, String str2) {
        iic iicVar = new iic(44);
        iicVar.d = i;
        iicVar.m = str;
        iicVar.o = str2;
        return iicVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        hic hicVar;
        return this.a >= 10000 && (hashMap = M) != null && (hicVar = (hic) hashMap.get(cls)) != null && hicVar.a == this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if (r4.m == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K(iic iicVar) {
        int i = this.a;
        if (i != iicVar.a || this.d != iicVar.d || this.g != iicVar.g) {
            return false;
        }
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 7) {
                    if (i != 26) {
                        if (i != 34 || this.A != iicVar.A) {
                            return false;
                        }
                    }
                } else if (this.m == null) {
                }
            } else if (this.H != iicVar.H || !TextUtils.equals(this.m, iicVar.m) || !TextUtils.equals(this.o, iicVar.o) || this.k != iicVar.k || this.r != iicVar.r || this.s != iicVar.s) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(this.m, iicVar.m);
    }

    public final boolean L(iic iicVar) {
        return this.d == iicVar.d && this.i == iicVar.i && this.y == iicVar.y && this.k == iicVar.k && this.j == iicVar.j && this.t == iicVar.t && this.s == iicVar.s && this.u == iicVar.u && this.r == iicVar.r && this.c == iicVar.c && TextUtils.equals(this.m, iicVar.m) && TextUtils.equals(this.n, iicVar.n) && TextUtils.equals(this.o, iicVar.o) && this.c == iicVar.c && this.A == iicVar.A && Math.abs(this.B - iicVar.B) < 0.01f && this.C == iicVar.C && this.l == iicVar.l && Objects.equals(this.H, iicVar.H) && Objects.equals(this.I, iicVar.I);
    }

    public final void N(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override // na
    public final boolean a(na naVar) {
        hic I;
        if (this == naVar) {
            return true;
        }
        if (iic.class != naVar.getClass()) {
            return false;
        }
        iic iicVar = (iic) naVar;
        int i = this.a;
        if (i == iicVar.a) {
            return i == 31 ? TextUtils.equals(this.m, iicVar.m) && TextUtils.equals(this.n, iicVar.n) : i == 28 ? this.A == iicVar.A : (i == 35 || i == 37) ? this.d == iicVar.d && TextUtils.equals(this.m, iicVar.m) && this.e == iicVar.e : (i < 10000 || (I = I(i)) == null) ? K(iicVar) : I.c(this, iicVar);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        hic I;
        if (this == obj) {
            return true;
        }
        if (obj == null || iic.class != obj.getClass()) {
            return false;
        }
        iic iicVar = (iic) obj;
        int i = this.a;
        if (i == iicVar.a) {
            return (i == 36 || i == 35) ? this.d == iicVar.d : i == 28 ? this.d == iicVar.d : i == 31 ? TextUtils.equals(this.m, iicVar.m) : (i < 10000 || (I = I(i)) == null) ? L(iicVar) : I.e(this, iicVar);
        }
        return false;
    }
}
