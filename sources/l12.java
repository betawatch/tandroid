// default package

import android.content.Context;
import android.os.Build;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l12 extends qb9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public i12 P;
    public int Q;
    public int R;
    public int S;
    public final /* synthetic */ s12 T;
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;
    public final ArrayList h = new ArrayList();
    public final SparseIntArray O = new SparseIntArray();

    public l12(s12 s12Var, Context context) {
        this.T = s12Var;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.S)) {
            return this.Q;
        }
        return this.Q + (i == i2 + (-1) ? this.R : 0);
    }

    @Override // vb9
    public final int b() {
        int i = this.N;
        s12 s12Var = this.T;
        return (s12Var.O2 == null && (s12Var.n1 instanceof wu1) && !s12Var.L0) ? cw6.e0(s12Var.Q2).n1.size() + i : i;
    }

    @Override // vb9
    public final int d(int i) {
        if (i < this.N) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // vb9
    public final void f() {
        int i = 0;
        this.N = 0;
        this.d = -1;
        this.n = -1;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        this.L = -1;
        this.M = -1;
        this.K = -1;
        this.e = -1;
        this.f = -1;
        this.r = -1;
        s12 s12Var = this.T;
        if (s12Var.L0) {
            this.N = 1;
            this.d = 0;
            int i2 = s12Var.M0;
            if (i2 == 0 || o3h.a(i2, 16)) {
                int i3 = this.N;
                this.N = i3 + 1;
                this.n = i3;
            }
            int i4 = this.T.M0;
            if (i4 == 0 || o3h.a(i4, TLObject.FLAG_13)) {
                int i5 = this.N;
                this.N = i5 + 1;
                this.J = i5;
            }
            int i6 = this.T.M0;
            if (i6 == 0 || o3h.a(i6, TLObject.FLAG_14)) {
                int i7 = this.N;
                this.N = i7 + 1;
                this.K = i7;
            }
            int i8 = this.T.M0;
            if (i8 == 0 || o3h.a(i8, 8)) {
                int i9 = this.N;
                this.N = i9 + 1;
                this.s = i9;
            }
            int i10 = this.T.M0;
            if (i10 == 0 || o3h.a(i10, 64)) {
                int i11 = this.N;
                this.N = i11 + 1;
                this.I = i11;
            }
            int i12 = this.T.M0;
            if (i12 == 0 || o3h.a(i12, 32768)) {
                int i13 = this.N;
                this.N = i13 + 1;
                this.L = i13;
            }
        } else {
            e eVar = s12Var.n1;
            if (!(eVar instanceof wu1)) {
                this.d = 0;
                this.N = 2;
                this.n = 1;
                if (s12Var.a1) {
                    this.N = 3;
                    this.s = 2;
                }
            } else if (s12Var.O2 != null) {
                int i14 = s12Var.N2;
                if (i14 == -1) {
                    this.d = 0;
                    this.n = 1;
                    this.N = 3;
                    this.s = 2;
                } else {
                    if (i14 == 0) {
                        this.N = 1;
                        this.d = 0;
                        i = 1;
                    }
                    if (i14 == 1) {
                        int i15 = i + 1;
                        this.N = i15;
                        this.n = i;
                        i = i15;
                    }
                    if (i14 == 2) {
                        this.N = i + 1;
                        this.s = i;
                    }
                }
            } else {
                s8d h = ((wu1) eVar).h();
                e eVar2 = this.T.n1;
                iqb iqbVar = eVar2 instanceof wu1 ? ((wu1) eVar2).e : null;
                boolean z = h != null && ((wu1) eVar2).getMessagesController().Q1(h.id) > 0;
                int i16 = this.N;
                this.d = i16;
                this.N = i16 + 2;
                this.n = i16 + 1;
                if (gg7.w1(this.T.Q2).r4.D0.f && ((wu1) this.T.n1).k4 == 0 && s12.y0(h)) {
                    int i17 = this.N;
                    this.N = i17 + 1;
                    this.r = i17;
                }
                s12 s12Var2 = this.T;
                if (s12Var2.X2) {
                    int i18 = this.N;
                    this.N = i18 + 1;
                    this.I = i18;
                    gg7.w1(s12Var2.Q2);
                    boolean z2 = n21.a;
                    int i19 = this.N;
                    this.N = i19 + 1;
                    this.M = i19;
                }
                s12 s12Var3 = this.T;
                if (s12Var3.V2) {
                    int i20 = this.N;
                    this.N = i20 + 1;
                    this.w = i20;
                }
                if (s12Var3.X2) {
                    int i21 = this.N;
                    this.N = i21 + 1;
                    this.y = i21;
                }
                int i22 = this.N;
                int i23 = i22 + 1;
                this.N = i23;
                this.s = i22;
                if (s12Var3.W2) {
                    this.N = i22 + 2;
                    this.x = i23;
                }
                e eVar3 = s12Var3.n1;
                if ((eVar3 instanceof wu1) && ((wu1) eVar3).k4 == 0 && h != null && !z && !h.bot && !c69.f(s12Var3.Q2).b.isEmpty()) {
                    int i24 = this.N;
                    this.N = i24 + 1;
                    this.H = i24;
                }
                s12 s12Var4 = this.T;
                if ((s12Var4.S2 || s12Var4.T2) && !z && (iqbVar == null || !gd2.p0(iqbVar))) {
                    e eVar4 = this.T.n1;
                    if ((eVar4 instanceof wu1) && !((wu1) eVar4).f8() && !((wu1) this.T.n1).B()) {
                        wu1 wu1Var = (wu1) this.T.n1;
                        if (wu1Var.k4 != 5) {
                            this.e = this.N;
                            this.h.clear();
                            ArrayList<mkb> arrayList = cw6.e0(this.T.Q2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                mkb mkbVar = arrayList.get(i);
                                i++;
                                mkb mkbVar2 = mkbVar;
                                if (mkbVar2.show_in_attach_menu) {
                                    TLObject tLObject = wu1Var.e;
                                    if (tLObject == null) {
                                        tLObject = wu1Var.h();
                                    }
                                    if (cw6.w(mkbVar2, tLObject)) {
                                        this.h.add(mkbVar2);
                                    }
                                }
                            }
                            int size2 = this.h.size() + this.N;
                            this.N = size2;
                            this.f = size2;
                        }
                    }
                }
            }
        }
        this.O.clear();
        super.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0279, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x023b, code lost:
    
        if (re.b(r13, android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0277, code lost:
    
        if (re.b(r13, "android.permission.READ_CONTACTS") == 0) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x034c  */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.T.Q2;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        SparseIntArray sparseIntArray = this.O;
        if (i3 != 0) {
            if (i3 != 1) {
                return;
            }
            h12 h12Var = (h12) view;
            h12Var.a.getClass();
            int i4 = this.e;
            if (i >= i4 && i < this.f) {
                int i5 = i - i4;
                h12Var.setTag(Integer.valueOf(i5));
                mkb mkbVar = (mkb) this.h.get(i5);
                s8d b2 = gg7.w1(i2).b2(Long.valueOf(mkbVar.bot_id));
                if (b2 != null) {
                    n45 n45Var = h12Var.a;
                    n45Var.getClass();
                    n45Var.H = null;
                    n45Var.I = mkbVar;
                    n45Var.S = 0;
                    n45Var.T = 0L;
                    n45Var.a.setText(mkbVar.short_name);
                    n45Var.c.setRoundRadius(0);
                    n45Var.c.u(pm.M(24.0f), pm.M(24.0f));
                    n45Var.c.setLayoutParams(g2i.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    n45Var.Q = true;
                    n45Var.b(false);
                    n45Var.a();
                    n45Var.invalidate();
                    h12Var.b = b2;
                    h12Var.c = mkbVar;
                    h12Var.a.f(false, false);
                    h12Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) h12Var.a.d());
                h12Var.a.setAdditionalWidth(E(i5 + this.e));
                h12Var.a(false);
                return;
            }
            int i6 = i - this.N;
            h12Var.setTag(Integer.valueOf(i6));
            s8d b22 = gg7.w1(i2).b2(Long.valueOf(((v1d) cw6.e0(i2).n1.get(i6)).peer.user_id));
            if (b22 != null) {
                n45 n45Var2 = h12Var.a;
                n45Var2.H = null;
                n45Var2.I = null;
                n45Var2.S = 0;
                n45Var2.T = 0L;
                n45Var2.a.setText(uv2.m(0, b22.first_name, b22.last_name));
                nd0 nd0Var = n45Var2.e0;
                if (nd0Var == null) {
                    nd0Var = new nd0((wue) null);
                    n45Var2.e0 = nd0Var;
                }
                nd0Var.p(b22);
                n45Var2.c.g(b22, n45Var2.e0);
                n45Var2.c.u(-1, -1);
                n45Var2.c.setRoundRadius(pm.M(11.33f));
                n45Var2.c.setLayoutParams(g2i.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                n45Var2.c.setColorFilter(null);
                n45Var2.Q = false;
                n45Var2.invalidate();
                h12Var.b = b22;
                h12Var.c = null;
                h12Var.a.f(false, false);
                h12Var.invalidate();
            }
            sparseIntArray.put(this.N + i6, (int) h12Var.a.d());
            h12Var.a.setAdditionalWidth(E(i6 + this.N));
            h12Var.a(false);
            return;
        }
        i12 i12Var = (i12) view;
        i12Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                i12Var.a(17, rf6.M0(2131742601, null), m45.S);
                i12Var.setTag(17);
            } else if (i == this.n) {
                i12Var.a(4, rf6.M0(2131752164, null), m45.y);
                i12Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.I) {
                i12Var.a(6, rf6.M0(2131752144, null), m45.I);
                i12Var.setTag(6);
            } else if (i == this.s) {
                i12Var.a(3, rf6.M0(2131753905, null), m45.M);
                i12Var.setTag(3);
            } else if (i == this.w) {
                i12Var.a(9, rf6.M0(2131746716, null), m45.N);
                i12Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.H) {
                        i12Var.a(11, rf6.M0(2131753895, null), m45.P);
                        i12Var.setTag(11);
                    } else if (i == this.x) {
                        i12Var.a(12, rf6.M0(2131743520, null), m45.w);
                        i12Var.setTag(12);
                    } else if (i == this.J) {
                        i12Var.a(13, rf6.M0(2131752132, null), m45.J);
                        i12Var.setTag(13);
                    } else if (i == this.L) {
                        i12Var.a(15, rf6.M0(2131752150, null), m45.Q);
                        i12Var.setTag(15);
                    } else if (i == this.K) {
                        i12Var.a(14, rf6.M0(2131752163, null), m45.K);
                        i12Var.setTag(14);
                    } else if (i == this.M) {
                        i12Var.a(16, rf6.M0(2131753936, null), m45.R);
                        i12Var.setTag(16);
                        z = !gg7.w1(i2).q5();
                        z2 = false;
                        sparseIntArray.put(i, (int) i12Var.a.d());
                        i12Var.a.setAdditionalWidth(E(i));
                        i12Var.a.e(z2 ? "!" : null, z2, false);
                        i12Var.a.setPremiumBadge((z || zhf.h(i2).p()) ? false : true);
                        i12Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) i12Var.a.d());
                    i12Var.a.setAdditionalWidth(E(i));
                    i12Var.a.e(z2 ? "!" : null, z2, false);
                    i12Var.a.setPremiumBadge((z || zhf.h(i2).p()) ? false : true);
                    i12Var.b(false);
                }
                i12Var.a(5, rf6.M0(2131753932, null), m45.f);
                i12Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) i12Var.a.d());
            i12Var.a.setAdditionalWidth(E(i));
            i12Var.a.e(z2 ? "!" : null, z2, false);
            i12Var.a.setPremiumBadge((z || zhf.h(i2).p()) ? false : true);
            i12Var.b(false);
        }
        i12Var.a(1, rf6.M0(2131752162, null), m45.H);
        i12Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) i12Var.a.d());
        i12Var.a.setAdditionalWidth(E(i));
        i12Var.a.e(z2 ? "!" : null, z2, false);
        i12Var.a.setPremiumBadge((z || zhf.h(i2).p()) ? false : true);
        i12Var.b(false);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        s12 s12Var = this.T;
        View h12Var = i != 0 ? new h12(s12Var, context) : new i12(s12Var, context);
        h12Var.setImportantForAccessibility(1);
        h12Var.setFocusable(true);
        h12Var.setLayoutParams(new dc9(-2, -1));
        return new bb9(h12Var);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
    }
}
