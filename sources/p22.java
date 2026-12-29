// default package

import android.content.Context;
import android.os.Build;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p22 extends bh9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public m22 P;
    public int Q;
    public int R;
    public int S;
    public final /* synthetic */ w22 T;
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

    public p22(w22 w22Var, Context context) {
        this.T = w22Var;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.S)) {
            return this.Q;
        }
        return this.Q + (i == i2 + (-1) ? this.R : 0);
    }

    @Override // gh9
    public final int b() {
        int i = this.N;
        w22 w22Var = this.T;
        return (w22Var.O2 == null && (w22Var.n1 instanceof yv1) && !w22Var.L0) ? zz6.e0(w22Var.Q2).n1.size() + i : i;
    }

    @Override // gh9
    public final int d(int i) {
        if (i < this.N) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // gh9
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
        w22 w22Var = this.T;
        if (w22Var.L0) {
            this.N = 1;
            this.d = 0;
            int i2 = w22Var.M0;
            if (i2 == 0 || uvg.a(i2, 16)) {
                int i3 = this.N;
                this.N = i3 + 1;
                this.n = i3;
            }
            int i4 = this.T.M0;
            if (i4 == 0 || uvg.a(i4, TLObject.FLAG_13)) {
                int i5 = this.N;
                this.N = i5 + 1;
                this.J = i5;
            }
            int i6 = this.T.M0;
            if (i6 == 0 || uvg.a(i6, TLObject.FLAG_14)) {
                int i7 = this.N;
                this.N = i7 + 1;
                this.K = i7;
            }
            int i8 = this.T.M0;
            if (i8 == 0 || uvg.a(i8, 8)) {
                int i9 = this.N;
                this.N = i9 + 1;
                this.s = i9;
            }
            int i10 = this.T.M0;
            if (i10 == 0 || uvg.a(i10, 64)) {
                int i11 = this.N;
                this.N = i11 + 1;
                this.I = i11;
            }
            int i12 = this.T.M0;
            if (i12 == 0 || uvg.a(i12, 32768)) {
                int i13 = this.N;
                this.N = i13 + 1;
                this.L = i13;
            }
        } else {
            e eVar = w22Var.n1;
            if (!(eVar instanceof yv1)) {
                this.d = 0;
                this.N = 2;
                this.n = 1;
                if (w22Var.a1) {
                    this.N = 3;
                    this.s = 2;
                }
            } else if (w22Var.O2 != null) {
                int i14 = w22Var.N2;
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
                k2d i16 = ((yv1) eVar).i();
                e eVar2 = this.T.n1;
                bxb bxbVar = eVar2 instanceof yv1 ? ((yv1) eVar2).e : null;
                boolean z = i16 != null && ((yv1) eVar2).getMessagesController().Q1(i16.id) > 0;
                int i17 = this.N;
                this.d = i17;
                this.N = i17 + 2;
                this.n = i17 + 1;
                if (mk7.w1(this.T.Q2).r4.D0.f && ((yv1) this.T.n1).k4 == 0 && w22.z0(i16)) {
                    int i18 = this.N;
                    this.N = i18 + 1;
                    this.r = i18;
                }
                w22 w22Var2 = this.T;
                if (w22Var2.X2) {
                    int i19 = this.N;
                    this.N = i19 + 1;
                    this.I = i19;
                    mk7.w1(w22Var2.Q2);
                    boolean z2 = z21.a;
                    int i20 = this.N;
                    this.N = i20 + 1;
                    this.M = i20;
                }
                w22 w22Var3 = this.T;
                if (w22Var3.V2) {
                    int i21 = this.N;
                    this.N = i21 + 1;
                    this.w = i21;
                }
                if (w22Var3.X2) {
                    int i22 = this.N;
                    this.N = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.N;
                int i24 = i23 + 1;
                this.N = i24;
                this.s = i23;
                if (w22Var3.W2) {
                    this.N = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = w22Var3.n1;
                if ((eVar3 instanceof yv1) && ((yv1) eVar3).k4 == 0 && i16 != null && !z && !i16.bot && !jb9.f(w22Var3.Q2).b.isEmpty()) {
                    int i25 = this.N;
                    this.N = i25 + 1;
                    this.H = i25;
                }
                w22 w22Var4 = this.T;
                if ((w22Var4.S2 || w22Var4.T2) && !z && (bxbVar == null || !qe2.p0(bxbVar))) {
                    e eVar4 = this.T.n1;
                    if ((eVar4 instanceof yv1) && !((yv1) eVar4).f8() && !((yv1) this.T.n1).C()) {
                        yv1 yv1Var = (yv1) this.T.n1;
                        if (yv1Var.k4 != 5) {
                            this.e = this.N;
                            this.h.clear();
                            ArrayList<wrb> arrayList = zz6.e0(this.T.Q2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                wrb wrbVar = arrayList.get(i);
                                i++;
                                wrb wrbVar2 = wrbVar;
                                if (wrbVar2.show_in_attach_menu) {
                                    TLObject tLObject = yv1Var.e;
                                    if (tLObject == null) {
                                        tLObject = yv1Var.i();
                                    }
                                    if (zz6.w(wrbVar2, tLObject)) {
                                        this.h.add(wrbVar2);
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
    
        if (pe.b(r13, android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0277, code lost:
    
        if (pe.b(r13, "android.permission.READ_CONTACTS") == 0) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x034c  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.T.Q2;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        SparseIntArray sparseIntArray = this.O;
        if (i3 != 0) {
            if (i3 != 1) {
                return;
            }
            l22 l22Var = (l22) view;
            l22Var.a.getClass();
            int i4 = this.e;
            if (i >= i4 && i < this.f) {
                int i5 = i - i4;
                l22Var.setTag(Integer.valueOf(i5));
                wrb wrbVar = (wrb) this.h.get(i5);
                k2d b2 = mk7.w1(i2).b2(Long.valueOf(wrbVar.bot_id));
                if (b2 != null) {
                    h75 h75Var = l22Var.a;
                    h75Var.getClass();
                    h75Var.H = null;
                    h75Var.I = wrbVar;
                    h75Var.S = 0;
                    h75Var.T = 0L;
                    h75Var.a.setText(wrbVar.short_name);
                    h75Var.c.setRoundRadius(0);
                    h75Var.c.u(nm.M(24.0f), nm.M(24.0f));
                    h75Var.c.setLayoutParams(euh.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    h75Var.Q = true;
                    h75Var.b(false);
                    h75Var.a();
                    h75Var.invalidate();
                    l22Var.b = b2;
                    l22Var.c = wrbVar;
                    l22Var.a.f(false, false);
                    l22Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) l22Var.a.d());
                l22Var.a.setAdditionalWidth(E(i5 + this.e));
                l22Var.a(false);
                return;
            }
            int i6 = i - this.N;
            l22Var.setTag(Integer.valueOf(i6));
            k2d b22 = mk7.w1(i2).b2(Long.valueOf(((mvc) zz6.e0(i2).n1.get(i6)).peer.user_id));
            if (b22 != null) {
                h75 h75Var2 = l22Var.a;
                h75Var2.H = null;
                h75Var2.I = null;
                h75Var2.S = 0;
                h75Var2.T = 0L;
                h75Var2.a.setText(jx2.m(0, b22.first_name, b22.last_name));
                sd0 sd0Var = h75Var2.e0;
                if (sd0Var == null) {
                    sd0Var = new sd0((ule) null);
                    h75Var2.e0 = sd0Var;
                }
                sd0Var.p(b22);
                h75Var2.c.g(b22, h75Var2.e0);
                h75Var2.c.u(-1, -1);
                h75Var2.c.setRoundRadius(nm.M(11.33f));
                h75Var2.c.setLayoutParams(euh.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                h75Var2.c.setColorFilter(null);
                h75Var2.Q = false;
                h75Var2.invalidate();
                l22Var.b = b22;
                l22Var.c = null;
                l22Var.a.f(false, false);
                l22Var.invalidate();
            }
            sparseIntArray.put(this.N + i6, (int) l22Var.a.d());
            l22Var.a.setAdditionalWidth(E(i6 + this.N));
            l22Var.a(false);
            return;
        }
        m22 m22Var = (m22) view;
        m22Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                m22Var.a(17, fj6.M0(2131742603, null), g75.S);
                m22Var.setTag(17);
            } else if (i == this.n) {
                m22Var.a(4, fj6.M0(2131752164, null), g75.y);
                m22Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.I) {
                m22Var.a(6, fj6.M0(2131752144, null), g75.I);
                m22Var.setTag(6);
            } else if (i == this.s) {
                m22Var.a(3, fj6.M0(2131753905, null), g75.M);
                m22Var.setTag(3);
            } else if (i == this.w) {
                m22Var.a(9, fj6.M0(2131746716, null), g75.N);
                m22Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.H) {
                        m22Var.a(11, fj6.M0(2131753895, null), g75.P);
                        m22Var.setTag(11);
                    } else if (i == this.x) {
                        m22Var.a(12, fj6.M0(2131743522, null), g75.w);
                        m22Var.setTag(12);
                    } else if (i == this.J) {
                        m22Var.a(13, fj6.M0(2131752132, null), g75.J);
                        m22Var.setTag(13);
                    } else if (i == this.L) {
                        m22Var.a(15, fj6.M0(2131752150, null), g75.Q);
                        m22Var.setTag(15);
                    } else if (i == this.K) {
                        m22Var.a(14, fj6.M0(2131752163, null), g75.K);
                        m22Var.setTag(14);
                    } else if (i == this.M) {
                        m22Var.a(16, fj6.M0(2131753936, null), g75.R);
                        m22Var.setTag(16);
                        z = !mk7.w1(i2).q5();
                        z2 = false;
                        sparseIntArray.put(i, (int) m22Var.a.d());
                        m22Var.a.setAdditionalWidth(E(i));
                        m22Var.a.e(z2 ? "!" : null, z2, false);
                        m22Var.a.setPremiumBadge((z || t9f.h(i2).p()) ? false : true);
                        m22Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) m22Var.a.d());
                    m22Var.a.setAdditionalWidth(E(i));
                    m22Var.a.e(z2 ? "!" : null, z2, false);
                    m22Var.a.setPremiumBadge((z || t9f.h(i2).p()) ? false : true);
                    m22Var.b(false);
                }
                m22Var.a(5, fj6.M0(2131753932, null), g75.f);
                m22Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) m22Var.a.d());
            m22Var.a.setAdditionalWidth(E(i));
            m22Var.a.e(z2 ? "!" : null, z2, false);
            m22Var.a.setPremiumBadge((z || t9f.h(i2).p()) ? false : true);
            m22Var.b(false);
        }
        m22Var.a(1, fj6.M0(2131752162, null), g75.H);
        m22Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) m22Var.a.d());
        m22Var.a.setAdditionalWidth(E(i));
        m22Var.a.e(z2 ? "!" : null, z2, false);
        m22Var.a.setPremiumBadge((z || t9f.h(i2).p()) ? false : true);
        m22Var.b(false);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        w22 w22Var = this.T;
        View l22Var = i != 0 ? new l22(w22Var, context) : new m22(w22Var, context);
        l22Var.setImportantForAccessibility(1);
        l22Var.setFocusable(true);
        l22Var.setLayoutParams(new oh9(-2, -1));
        return new mg9(l22Var);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
    }
}
