// default package

import android.content.Context;
import android.os.Build;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class p22 extends lc9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public m22 M;
    public int N;
    public int O;
    public int P;
    public final /* synthetic */ w22 Q;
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
    public final SparseIntArray L = new SparseIntArray();

    public p22(w22 w22Var, Context context) {
        this.Q = w22Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.P)) {
            return this.N;
        }
        return this.N + (i == i2 + (-1) ? this.O : 0);
    }

    @Override // sc9
    public final int b() {
        int i = this.K;
        w22 w22Var = this.Q;
        return (w22Var.L2 == null && (w22Var.k1 instanceof bw1) && !w22Var.I0) ? hw6.d0(w22Var.N2).k1.size() + i : i;
    }

    @Override // sc9
    public final int d(int i) {
        if (i < this.K) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // sc9
    public final void f() {
        int i = 0;
        this.K = 0;
        this.d = -1;
        this.n = -1;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.G = -1;
        this.I = -1;
        this.J = -1;
        this.H = -1;
        this.e = -1;
        this.f = -1;
        this.r = -1;
        w22 w22Var = this.Q;
        if (w22Var.I0) {
            this.K = 1;
            this.d = 0;
            int i2 = w22Var.J0;
            if (i2 == 0 || b0e.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.Q.J0;
            if (i4 == 0 || b0e.a(i4, TLObject.FLAG_13)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.Q.J0;
            if (i6 == 0 || b0e.a(i6, TLObject.FLAG_14)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.Q.J0;
            if (i8 == 0 || b0e.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.Q.J0;
            if (i10 == 0 || b0e.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.Q.J0;
            if (i12 == 0 || b0e.a(i12, 32768)) {
                int i13 = this.K;
                this.K = i13 + 1;
                this.I = i13;
            }
        } else {
            e eVar = w22Var.k1;
            if (!(eVar instanceof bw1)) {
                this.d = 0;
                this.K = 2;
                this.n = 1;
                if (w22Var.X0) {
                    this.K = 3;
                    this.s = 2;
                }
            } else if (w22Var.L2 != null) {
                int i14 = w22Var.K2;
                if (i14 == -1) {
                    this.d = 0;
                    this.n = 1;
                    this.K = 3;
                    this.s = 2;
                } else {
                    if (i14 == 0) {
                        this.K = 1;
                        this.d = 0;
                        i = 1;
                    }
                    if (i14 == 1) {
                        int i15 = i + 1;
                        this.K = i15;
                        this.n = i;
                        i = i15;
                    }
                    if (i14 == 2) {
                        this.K = i + 1;
                        this.s = i;
                    }
                }
            } else {
                TLRPC.User i16 = ((bw1) eVar).i();
                e eVar2 = this.Q.k1;
                TLRPC.Chat chat = eVar2 instanceof bw1 ? ((bw1) eVar2).e : null;
                boolean z = i16 != null && ((bw1) eVar2).getMessagesController().M1(i16.id) > 0;
                int i17 = this.K;
                this.d = i17;
                this.K = i17 + 2;
                this.n = i17 + 1;
                if (zg7.s1(this.Q.N2).l4.v0.f && ((bw1) this.Q.k1).g4 == 0 && w22.z0(i16)) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.r = i18;
                }
                w22 w22Var2 = this.Q;
                if (w22Var2.U2) {
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.F = i19;
                    zg7.s1(w22Var2.N2);
                    boolean z2 = d21.a;
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.J = i20;
                }
                w22 w22Var3 = this.Q;
                if (w22Var3.S2) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.w = i21;
                }
                if (w22Var3.U2) {
                    int i22 = this.K;
                    this.K = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.K;
                int i24 = i23 + 1;
                this.K = i24;
                this.s = i23;
                if (w22Var3.T2) {
                    this.K = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = w22Var3.k1;
                if ((eVar3 instanceof bw1) && ((bw1) eVar3).g4 == 0 && i16 != null && !z && !i16.bot && !l69.f(w22Var3.N2).b.isEmpty()) {
                    int i25 = this.K;
                    this.K = i25 + 1;
                    this.E = i25;
                }
                w22 w22Var4 = this.Q;
                if ((w22Var4.P2 || w22Var4.Q2) && !z && (chat == null || !ne2.p0(chat))) {
                    e eVar4 = this.Q.k1;
                    if ((eVar4 instanceof bw1) && !((bw1) eVar4).W7() && !((bw1) this.Q.k1).y()) {
                        bw1 bw1Var = (bw1) this.Q.k1;
                        if (bw1Var.g4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = hw6.d0(this.Q.N2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = bw1Var.e;
                                    if (tLObject == null) {
                                        tLObject = bw1Var.i();
                                    }
                                    if (hw6.v(tL_attachMenuBot2, tLObject)) {
                                        this.h.add(tL_attachMenuBot2);
                                    }
                                }
                            }
                            int size2 = this.h.size() + this.K;
                            this.K = size2;
                            this.f = size2;
                        }
                    }
                }
            }
        }
        this.L.clear();
        super.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0279, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x023b, code lost:
    
        if (ds.b(r13, android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0277, code lost:
    
        if (ds.b(r13, "android.permission.READ_CONTACTS") == 0) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x034c  */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.Q.N2;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        SparseIntArray sparseIntArray = this.L;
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
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.h.get(i5);
                TLRPC.User X1 = zg7.s1(i2).X1(Long.valueOf(tL_attachMenuBot.bot_id));
                if (X1 != null) {
                    e35 e35Var = l22Var.a;
                    e35Var.getClass();
                    e35Var.E = null;
                    e35Var.F = tL_attachMenuBot;
                    e35Var.P = 0;
                    e35Var.Q = 0L;
                    e35Var.a.setText(tL_attachMenuBot.short_name);
                    e35Var.c.setRoundRadius(0);
                    e35Var.c.u(ol.M(24.0f), ol.M(24.0f));
                    e35Var.c.setLayoutParams(tye.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    e35Var.N = true;
                    e35Var.b(false);
                    e35Var.a();
                    e35Var.invalidate();
                    l22Var.b = X1;
                    l22Var.c = tL_attachMenuBot;
                    l22Var.a.f(false, false);
                    l22Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) l22Var.a.d());
                l22Var.a.setAdditionalWidth(E(i5 + this.e));
                l22Var.a(false);
                return;
            }
            int i6 = i - this.K;
            l22Var.setTag(Integer.valueOf(i6));
            TLRPC.User X12 = zg7.s1(i2).X1(Long.valueOf(((TLRPC.TL_topPeer) hw6.d0(i2).k1.get(i6)).peer.user_id));
            if (X12 != null) {
                e35 e35Var2 = l22Var.a;
                e35Var2.E = null;
                e35Var2.F = null;
                e35Var2.P = 0;
                e35Var2.Q = 0L;
                e35Var2.a.setText(ix2.m(0, X12.first_name, X12.last_name));
                oc0 oc0Var = e35Var2.b0;
                if (oc0Var == null) {
                    oc0Var = new oc0((stb) null);
                    e35Var2.b0 = oc0Var;
                }
                oc0Var.q(X12);
                e35Var2.c.g(X12, e35Var2.b0);
                e35Var2.c.u(-1, -1);
                e35Var2.c.setRoundRadius(ol.M(11.33f));
                e35Var2.c.setLayoutParams(tye.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                e35Var2.c.setColorFilter(null);
                e35Var2.N = false;
                e35Var2.invalidate();
                l22Var.b = X12;
                l22Var.c = null;
                l22Var.a.f(false, false);
                l22Var.invalidate();
            }
            sparseIntArray.put(this.K + i6, (int) l22Var.a.d());
            l22Var.a.setAdditionalWidth(E(i6 + this.K));
            l22Var.a(false);
            return;
        }
        m22 m22Var = (m22) view;
        m22Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                m22Var.a(17, pf6.M0(2131742831, null), d35.P);
                m22Var.setTag(17);
            } else if (i == this.n) {
                m22Var.a(4, pf6.M0(2131752197, null), d35.y);
                m22Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.F) {
                m22Var.a(6, pf6.M0(2131752177, null), d35.F);
                m22Var.setTag(6);
            } else if (i == this.s) {
                m22Var.a(3, pf6.M0(2131753937, null), d35.J);
                m22Var.setTag(3);
            } else if (i == this.w) {
                m22Var.a(9, pf6.M0(2131746899, null), d35.K);
                m22Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.E) {
                        m22Var.a(11, pf6.M0(2131753927, null), d35.M);
                        m22Var.setTag(11);
                    } else if (i == this.x) {
                        m22Var.a(12, pf6.M0(2131743748, null), d35.w);
                        m22Var.setTag(12);
                    } else if (i == this.G) {
                        m22Var.a(13, pf6.M0(2131752166, null), d35.G);
                        m22Var.setTag(13);
                    } else if (i == this.I) {
                        m22Var.a(15, pf6.M0(2131752183, null), d35.N);
                        m22Var.setTag(15);
                    } else if (i == this.H) {
                        m22Var.a(14, pf6.M0(2131752196, null), d35.H);
                        m22Var.setTag(14);
                    } else if (i == this.J) {
                        m22Var.a(16, pf6.M0(2131753968, null), d35.O);
                        m22Var.setTag(16);
                        z = !zg7.s1(i2).k5();
                        z2 = false;
                        sparseIntArray.put(i, (int) m22Var.a.d());
                        m22Var.a.setAdditionalWidth(E(i));
                        m22Var.a.e(z2 ? "!" : null, z2, false);
                        m22Var.a.setPremiumBadge((z || ygc.h(i2).p()) ? false : true);
                        m22Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) m22Var.a.d());
                    m22Var.a.setAdditionalWidth(E(i));
                    m22Var.a.e(z2 ? "!" : null, z2, false);
                    m22Var.a.setPremiumBadge((z || ygc.h(i2).p()) ? false : true);
                    m22Var.b(false);
                }
                m22Var.a(5, pf6.M0(2131753964, null), d35.f);
                m22Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) m22Var.a.d());
            m22Var.a.setAdditionalWidth(E(i));
            m22Var.a.e(z2 ? "!" : null, z2, false);
            m22Var.a.setPremiumBadge((z || ygc.h(i2).p()) ? false : true);
            m22Var.b(false);
        }
        m22Var.a(1, pf6.M0(2131752195, null), d35.E);
        m22Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) m22Var.a.d());
        m22Var.a.setAdditionalWidth(E(i));
        m22Var.a.e(z2 ? "!" : null, z2, false);
        m22Var.a.setPremiumBadge((z || ygc.h(i2).p()) ? false : true);
        m22Var.b(false);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        w22 w22Var = this.Q;
        View l22Var = i != 0 ? new l22(w22Var, context) : new m22(w22Var, context);
        l22Var.setImportantForAccessibility(1);
        l22Var.setFocusable(true);
        l22Var.setLayoutParams(new bd9(-2, -1));
        return new wb9(l22Var);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
    }
}
