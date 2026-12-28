// default package

import android.content.Context;
import android.os.Build;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o22 extends jf9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public l22 P;
    public int Q;
    public int R;
    public int S;
    public final /* synthetic */ v22 T;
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

    public o22(v22 v22Var, Context context) {
        this.T = v22Var;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.S)) {
            return this.Q;
        }
        return this.Q + (i == i2 + (-1) ? this.R : 0);
    }

    @Override // of9
    public final int b() {
        int i = this.N;
        v22 v22Var = this.T;
        return (v22Var.O2 == null && (v22Var.n1 instanceof yv1) && !v22Var.L0) ? sy6.e0(v22Var.Q2).n1.size() + i : i;
    }

    @Override // of9
    public final int d(int i) {
        if (i < this.N) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // of9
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
        v22 v22Var = this.T;
        if (v22Var.L0) {
            this.N = 1;
            this.d = 0;
            int i2 = v22Var.M0;
            if (i2 == 0 || esg.a(i2, 16)) {
                int i3 = this.N;
                this.N = i3 + 1;
                this.n = i3;
            }
            int i4 = this.T.M0;
            if (i4 == 0 || esg.a(i4, TLObject.FLAG_13)) {
                int i5 = this.N;
                this.N = i5 + 1;
                this.J = i5;
            }
            int i6 = this.T.M0;
            if (i6 == 0 || esg.a(i6, TLObject.FLAG_14)) {
                int i7 = this.N;
                this.N = i7 + 1;
                this.K = i7;
            }
            int i8 = this.T.M0;
            if (i8 == 0 || esg.a(i8, 8)) {
                int i9 = this.N;
                this.N = i9 + 1;
                this.s = i9;
            }
            int i10 = this.T.M0;
            if (i10 == 0 || esg.a(i10, 64)) {
                int i11 = this.N;
                this.N = i11 + 1;
                this.I = i11;
            }
            int i12 = this.T.M0;
            if (i12 == 0 || esg.a(i12, 32768)) {
                int i13 = this.N;
                this.N = i13 + 1;
                this.L = i13;
            }
        } else {
            e eVar = v22Var.n1;
            if (!(eVar instanceof yv1)) {
                this.d = 0;
                this.N = 2;
                this.n = 1;
                if (v22Var.a1) {
                    this.N = 3;
                    this.s = 2;
                }
            } else if (v22Var.O2 != null) {
                int i14 = v22Var.N2;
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
                qzc i16 = ((yv1) eVar).i();
                e eVar2 = this.T.n1;
                tub tubVar = eVar2 instanceof yv1 ? ((yv1) eVar2).e : null;
                boolean z = i16 != null && ((yv1) eVar2).getMessagesController().Q1(i16.id) > 0;
                int i17 = this.N;
                this.d = i17;
                this.N = i17 + 2;
                this.n = i17 + 1;
                if (gj7.w1(this.T.Q2).r4.C0.f && ((yv1) this.T.n1).k4 == 0 && v22.z0(i16)) {
                    int i18 = this.N;
                    this.N = i18 + 1;
                    this.r = i18;
                }
                v22 v22Var2 = this.T;
                if (v22Var2.X2) {
                    int i19 = this.N;
                    this.N = i19 + 1;
                    this.I = i19;
                    gj7.w1(v22Var2.Q2);
                    boolean z2 = y21.a;
                    int i20 = this.N;
                    this.N = i20 + 1;
                    this.M = i20;
                }
                v22 v22Var3 = this.T;
                if (v22Var3.V2) {
                    int i21 = this.N;
                    this.N = i21 + 1;
                    this.w = i21;
                }
                if (v22Var3.X2) {
                    int i22 = this.N;
                    this.N = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.N;
                int i24 = i23 + 1;
                this.N = i24;
                this.s = i23;
                if (v22Var3.W2) {
                    this.N = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = v22Var3.n1;
                if ((eVar3 instanceof yv1) && ((yv1) eVar3).k4 == 0 && i16 != null && !z && !i16.bot && !q99.f(v22Var3.Q2).b.isEmpty()) {
                    int i25 = this.N;
                    this.N = i25 + 1;
                    this.H = i25;
                }
                v22 v22Var4 = this.T;
                if ((v22Var4.S2 || v22Var4.T2) && !z && (tubVar == null || !pe2.p0(tubVar))) {
                    e eVar4 = this.T.n1;
                    if ((eVar4 instanceof yv1) && !((yv1) eVar4).f8() && !((yv1) this.T.n1).C()) {
                        yv1 yv1Var = (yv1) this.T.n1;
                        if (yv1Var.k4 != 5) {
                            this.e = this.N;
                            this.h.clear();
                            ArrayList<ppb> arrayList = sy6.e0(this.T.Q2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                ppb ppbVar = arrayList.get(i);
                                i++;
                                ppb ppbVar2 = ppbVar;
                                if (ppbVar2.show_in_attach_menu) {
                                    TLObject tLObject = yv1Var.e;
                                    if (tLObject == null) {
                                        tLObject = yv1Var.i();
                                    }
                                    if (sy6.w(ppbVar2, tLObject)) {
                                        this.h.add(ppbVar2);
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.T.Q2;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        SparseIntArray sparseIntArray = this.O;
        if (i3 != 0) {
            if (i3 != 1) {
                return;
            }
            k22 k22Var = (k22) view;
            k22Var.a.getClass();
            int i4 = this.e;
            if (i >= i4 && i < this.f) {
                int i5 = i - i4;
                k22Var.setTag(Integer.valueOf(i5));
                ppb ppbVar = (ppb) this.h.get(i5);
                qzc b2 = gj7.w1(i2).b2(Long.valueOf(ppbVar.bot_id));
                if (b2 != null) {
                    g75 g75Var = k22Var.a;
                    g75Var.getClass();
                    g75Var.H = null;
                    g75Var.I = ppbVar;
                    g75Var.S = 0;
                    g75Var.T = 0L;
                    g75Var.a.setText(ppbVar.short_name);
                    g75Var.c.setRoundRadius(0);
                    g75Var.c.u(nm.M(24.0f), nm.M(24.0f));
                    g75Var.c.setLayoutParams(nqh.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    g75Var.Q = true;
                    g75Var.b(false);
                    g75Var.a();
                    g75Var.invalidate();
                    k22Var.b = b2;
                    k22Var.c = ppbVar;
                    k22Var.a.f(false, false);
                    k22Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) k22Var.a.d());
                k22Var.a.setAdditionalWidth(E(i5 + this.e));
                k22Var.a(false);
                return;
            }
            int i6 = i - this.N;
            k22Var.setTag(Integer.valueOf(i6));
            qzc b22 = gj7.w1(i2).b2(Long.valueOf(((tsc) sy6.e0(i2).n1.get(i6)).peer.user_id));
            if (b22 != null) {
                g75 g75Var2 = k22Var.a;
                g75Var2.H = null;
                g75Var2.I = null;
                g75Var2.S = 0;
                g75Var2.T = 0L;
                g75Var2.a.setText(hx2.m(0, b22.first_name, b22.last_name));
                sd0 sd0Var = g75Var2.e0;
                if (sd0Var == null) {
                    sd0Var = new sd0((wie) null);
                    g75Var2.e0 = sd0Var;
                }
                sd0Var.p(b22);
                g75Var2.c.g(b22, g75Var2.e0);
                g75Var2.c.u(-1, -1);
                g75Var2.c.setRoundRadius(nm.M(11.33f));
                g75Var2.c.setLayoutParams(nqh.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                g75Var2.c.setColorFilter(null);
                g75Var2.Q = false;
                g75Var2.invalidate();
                k22Var.b = b22;
                k22Var.c = null;
                k22Var.a.f(false, false);
                k22Var.invalidate();
            }
            sparseIntArray.put(this.N + i6, (int) k22Var.a.d());
            k22Var.a.setAdditionalWidth(E(i6 + this.N));
            k22Var.a(false);
            return;
        }
        l22 l22Var = (l22) view;
        l22Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                l22Var.a(17, ki6.M0(2131742638, null), f75.S);
                l22Var.setTag(17);
            } else if (i == this.n) {
                l22Var.a(4, ki6.M0(2131752164, null), f75.y);
                l22Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.I) {
                l22Var.a(6, ki6.M0(2131752144, null), f75.I);
                l22Var.setTag(6);
            } else if (i == this.s) {
                l22Var.a(3, ki6.M0(2131753905, null), f75.M);
                l22Var.setTag(3);
            } else if (i == this.w) {
                l22Var.a(9, ki6.M0(2131746749, null), f75.N);
                l22Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.H) {
                        l22Var.a(11, ki6.M0(2131753895, null), f75.P);
                        l22Var.setTag(11);
                    } else if (i == this.x) {
                        l22Var.a(12, ki6.M0(2131743556, null), f75.w);
                        l22Var.setTag(12);
                    } else if (i == this.J) {
                        l22Var.a(13, ki6.M0(2131752132, null), f75.J);
                        l22Var.setTag(13);
                    } else if (i == this.L) {
                        l22Var.a(15, ki6.M0(2131752150, null), f75.Q);
                        l22Var.setTag(15);
                    } else if (i == this.K) {
                        l22Var.a(14, ki6.M0(2131752163, null), f75.K);
                        l22Var.setTag(14);
                    } else if (i == this.M) {
                        l22Var.a(16, ki6.M0(2131753936, null), f75.R);
                        l22Var.setTag(16);
                        z = !gj7.w1(i2).s5();
                        z2 = false;
                        sparseIntArray.put(i, (int) l22Var.a.d());
                        l22Var.a.setAdditionalWidth(E(i));
                        l22Var.a.e(z2 ? "!" : null, z2, false);
                        l22Var.a.setPremiumBadge((z || b6f.h(i2).p()) ? false : true);
                        l22Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) l22Var.a.d());
                    l22Var.a.setAdditionalWidth(E(i));
                    l22Var.a.e(z2 ? "!" : null, z2, false);
                    l22Var.a.setPremiumBadge((z || b6f.h(i2).p()) ? false : true);
                    l22Var.b(false);
                }
                l22Var.a(5, ki6.M0(2131753932, null), f75.f);
                l22Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) l22Var.a.d());
            l22Var.a.setAdditionalWidth(E(i));
            l22Var.a.e(z2 ? "!" : null, z2, false);
            l22Var.a.setPremiumBadge((z || b6f.h(i2).p()) ? false : true);
            l22Var.b(false);
        }
        l22Var.a(1, ki6.M0(2131752162, null), f75.H);
        l22Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) l22Var.a.d());
        l22Var.a.setAdditionalWidth(E(i));
        l22Var.a.e(z2 ? "!" : null, z2, false);
        l22Var.a.setPremiumBadge((z || b6f.h(i2).p()) ? false : true);
        l22Var.b(false);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        v22 v22Var = this.T;
        View k22Var = i != 0 ? new k22(v22Var, context) : new l22(v22Var, context);
        k22Var.setImportantForAccessibility(1);
        k22Var.setFocusable(true);
        k22Var.setLayoutParams(new wf9(-2, -1));
        return new ue9(k22Var);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
    }
}
