// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sgc extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public glc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public glc G;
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
    public zo2 l;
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

    public sgc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static sgc A(int i, CharSequence charSequence) {
        sgc sgcVar = new sgc(35);
        sgcVar.d = i;
        sgcVar.m = charSequence;
        return sgcVar;
    }

    public static sgc B(String str, CharSequence charSequence, int i) {
        sgc sgcVar = new sgc(41);
        sgcVar.d = i;
        sgcVar.m = charSequence;
        sgcVar.p = str;
        return sgcVar;
    }

    public static sgc C(int i, CharSequence charSequence) {
        sgc sgcVar = new sgc(7);
        sgcVar.d = i;
        sgcVar.m = charSequence;
        return sgcVar;
    }

    public static sgc D(CharSequence charSequence) {
        sgc sgcVar = new sgc(7);
        sgcVar.m = charSequence;
        return sgcVar;
    }

    public static sgc E(int i) {
        sgc sgcVar = new sgc(28);
        sgcVar.A = i;
        return sgcVar;
    }

    public static sgc F(int i, int i2) {
        sgc sgcVar = new sgc(28);
        sgcVar.d = i;
        sgcVar.A = i2;
        return sgcVar;
    }

    public static sgc G(int i, String str) {
        sgc sgcVar = new sgc(39);
        sgcVar.d = i;
        sgcVar.m = str;
        sgcVar.A = 1;
        return sgcVar;
    }

    public static rgc H(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (rgc) longSparseArray.get(i);
    }

    public static sgc L(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        rgc rgcVar = (rgc) M.get(cls);
        if (rgcVar != null) {
            return new sgc(rgcVar.a);
        }
        ffc.e(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static sgc b(String str) {
        sgc sgcVar = new sgc(1);
        sgcVar.m = str;
        return sgcVar;
    }

    public static sgc c(int i, int i2, String str) {
        sgc sgcVar = new sgc(3);
        sgcVar.d = i;
        sgcVar.k = i2;
        sgcVar.m = str;
        return sgcVar;
    }

    public static sgc d(int i, int i2, String str, String str2) {
        sgc sgcVar = new sgc(3);
        sgcVar.d = i;
        sgcVar.k = i2;
        sgcVar.m = str;
        sgcVar.o = str2;
        return sgcVar;
    }

    public static sgc e(int i, String str) {
        sgc sgcVar = new sgc(3);
        sgcVar.d = i;
        sgcVar.m = str;
        return sgcVar;
    }

    public static sgc f(String str, CharSequence charSequence, int i) {
        sgc sgcVar = new sgc(3);
        sgcVar.d = i;
        sgcVar.m = str;
        sgcVar.o = charSequence;
        return sgcVar;
    }

    public static sgc g(CharSequence charSequence) {
        sgc sgcVar = new sgc(7);
        sgcVar.m = charSequence;
        sgcVar.r = true;
        return sgcVar;
    }

    public static sgc h(int i, int i2, t9b t9bVar) {
        sgc sgcVar = new sgc(i + 18);
        sgcVar.A = i2;
        sgcVar.H = t9bVar;
        return sgcVar;
    }

    public static sgc i(int i, CharSequence charSequence) {
        sgc sgcVar = new sgc(4);
        sgcVar.d = i;
        sgcVar.m = charSequence;
        return sgcVar;
    }

    public static sgc j(int i, View view) {
        sgc sgcVar = new sgc(-1);
        sgcVar.d = i;
        sgcVar.c = view;
        sgcVar.A = -1;
        return sgcVar;
    }

    public static sgc k(View view) {
        sgc sgcVar = new sgc(-1);
        sgcVar.c = view;
        sgcVar.A = -1;
        return sgcVar;
    }

    public static sgc l(int i, View view) {
        sgc sgcVar = new sgc(-4);
        sgcVar.d = i;
        sgcVar.c = view;
        sgcVar.A = -1;
        return sgcVar;
    }

    public static sgc m(View view) {
        sgc sgcVar = new sgc(-4);
        sgcVar.c = view;
        sgcVar.A = -1;
        return sgcVar;
    }

    public static sgc n(View view, int i) {
        sgc sgcVar = new sgc(-4);
        sgcVar.c = view;
        sgcVar.A = i;
        return sgcVar;
    }

    public static sgc o(int i, String str, String str2) {
        sgc sgcVar = new sgc(40);
        sgcVar.d = i;
        sgcVar.m = str;
        sgcVar.p = str2;
        return sgcVar;
    }

    public static sgc p(int i) {
        sgc sgcVar = new sgc(34);
        sgcVar.A = i;
        return sgcVar;
    }

    public static sgc q(int i, int i2) {
        sgc sgcVar = new sgc(34);
        sgcVar.d = i;
        sgcVar.A = i2;
        return sgcVar;
    }

    public static sgc r(View view, boolean z) {
        sgc sgcVar = new sgc(-3);
        sgcVar.c = view;
        sgcVar.A = 0;
        sgcVar.z = z ? 1 : 0;
        return sgcVar;
    }

    public static sgc s(String str) {
        sgc sgcVar = new sgc(31);
        sgcVar.m = str;
        return sgcVar;
    }

    public static sgc t(String str, String str2, View.OnClickListener onClickListener) {
        sgc sgcVar = new sgc(31);
        sgcVar.m = str;
        sgcVar.n = str2;
        sgcVar.E = onClickListener;
        return sgcVar;
    }

    public static sgc u(int i, String str) {
        sgc sgcVar = new sgc(0);
        sgcVar.d = i;
        sgcVar.m = str;
        return sgcVar;
    }

    public static sgc v(String str) {
        sgc sgcVar = new sgc(0);
        sgcVar.m = str;
        return sgcVar;
    }

    public static sgc w(sk1 sk1Var) {
        sgc sgcVar = new sgc(24);
        sgcVar.H = sk1Var;
        return sgcVar;
    }

    public static sgc x(TLObject tLObject) {
        sgc sgcVar = new sgc(32);
        sgcVar.H = tLObject;
        return sgcVar;
    }

    public static sgc y(int i, CharSequence charSequence) {
        sgc sgcVar = new sgc(10);
        sgcVar.d = i;
        sgcVar.m = charSequence;
        return sgcVar;
    }

    public static sgc z(int i, String str, String str2) {
        sgc sgcVar = new sgc(44);
        sgcVar.d = i;
        sgcVar.m = str;
        sgcVar.o = str2;
        return sgcVar;
    }

    public final boolean I(Class cls) {
        HashMap hashMap;
        rgc rgcVar;
        return this.a >= 10000 && (hashMap = M) != null && (rgcVar = (rgc) hashMap.get(cls)) != null && rgcVar.a == this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if (r4.m == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean J(sgc sgcVar) {
        int i = this.a;
        if (i != sgcVar.a || this.d != sgcVar.d || this.g != sgcVar.g) {
            return false;
        }
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 7) {
                    if (i != 26) {
                        if (i != 34 || this.A != sgcVar.A) {
                            return false;
                        }
                    }
                } else if (this.m == null) {
                }
            } else if (this.H != sgcVar.H || !TextUtils.equals(this.m, sgcVar.m) || !TextUtils.equals(this.o, sgcVar.o) || this.k != sgcVar.k || this.r != sgcVar.r || this.s != sgcVar.s) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(this.m, sgcVar.m);
    }

    public final boolean K(sgc sgcVar) {
        return this.d == sgcVar.d && this.i == sgcVar.i && this.y == sgcVar.y && this.k == sgcVar.k && this.j == sgcVar.j && this.t == sgcVar.t && this.s == sgcVar.s && this.u == sgcVar.u && this.r == sgcVar.r && this.c == sgcVar.c && TextUtils.equals(this.m, sgcVar.m) && TextUtils.equals(this.n, sgcVar.n) && TextUtils.equals(this.o, sgcVar.o) && this.c == sgcVar.c && this.A == sgcVar.A && Math.abs(this.B - sgcVar.B) < 0.01f && this.C == sgcVar.C && this.l == sgcVar.l && Objects.equals(this.H, sgcVar.H) && Objects.equals(this.I, sgcVar.I);
    }

    public final void M(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override // na
    public final boolean a(na naVar) {
        rgc H;
        if (this == naVar) {
            return true;
        }
        if (sgc.class != naVar.getClass()) {
            return false;
        }
        sgc sgcVar = (sgc) naVar;
        int i = this.a;
        if (i == sgcVar.a) {
            return i == 31 ? TextUtils.equals(this.m, sgcVar.m) && TextUtils.equals(this.n, sgcVar.n) : i == 28 ? this.A == sgcVar.A : (i == 35 || i == 37) ? this.d == sgcVar.d && TextUtils.equals(this.m, sgcVar.m) && this.e == sgcVar.e : (i < 10000 || (H = H(i)) == null) ? J(sgcVar) : H.c(this, sgcVar);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        rgc H;
        if (this == obj) {
            return true;
        }
        if (obj == null || sgc.class != obj.getClass()) {
            return false;
        }
        sgc sgcVar = (sgc) obj;
        int i = this.a;
        if (i == sgcVar.a) {
            return (i == 36 || i == 35) ? this.d == sgcVar.d : i == 28 ? this.d == sgcVar.d : i == 31 ? TextUtils.equals(this.m, sgcVar.m) : (i < 10000 || (H = H(i)) == null) ? K(sgcVar) : H.e(this, sgcVar);
        }
        return false;
    }
}
