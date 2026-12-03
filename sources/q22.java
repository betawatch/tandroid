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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class q22 extends lc9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public n22 M;
    public int N;
    public int O;
    public int P;
    public final /* synthetic */ x22 Q;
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

    public q22(x22 x22Var, Context context) {
        this.Q = x22Var;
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
        x22 x22Var = this.Q;
        return (x22Var.L2 == null && (x22Var.k1 instanceof cw1) && !x22Var.I0) ? iw6.d0(x22Var.N2).k1.size() + i : i;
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
        x22 x22Var = this.Q;
        if (x22Var.I0) {
            this.K = 1;
            this.d = 0;
            int i2 = x22Var.J0;
            if (i2 == 0 || a0e.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.Q.J0;
            if (i4 == 0 || a0e.a(i4, TLObject.FLAG_13)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.Q.J0;
            if (i6 == 0 || a0e.a(i6, TLObject.FLAG_14)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.Q.J0;
            if (i8 == 0 || a0e.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.Q.J0;
            if (i10 == 0 || a0e.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.Q.J0;
            if (i12 == 0 || a0e.a(i12, 32768)) {
                int i13 = this.K;
                this.K = i13 + 1;
                this.I = i13;
            }
        } else {
            e eVar = x22Var.k1;
            if (!(eVar instanceof cw1)) {
                this.d = 0;
                this.K = 2;
                this.n = 1;
                if (x22Var.X0) {
                    this.K = 3;
                    this.s = 2;
                }
            } else if (x22Var.L2 != null) {
                int i14 = x22Var.K2;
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
                TLRPC.User i16 = ((cw1) eVar).i();
                e eVar2 = this.Q.k1;
                TLRPC.Chat chat = eVar2 instanceof cw1 ? ((cw1) eVar2).e : null;
                boolean z = i16 != null && ((cw1) eVar2).getMessagesController().M1(i16.id) > 0;
                int i17 = this.K;
                this.d = i17;
                this.K = i17 + 2;
                this.n = i17 + 1;
                if (ah7.s1(this.Q.N2).n4.w0.f && ((cw1) this.Q.k1).g4 == 0 && x22.z0(i16)) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.r = i18;
                }
                x22 x22Var2 = this.Q;
                if (x22Var2.U2) {
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.F = i19;
                    ah7.s1(x22Var2.N2);
                    boolean z2 = e21.a;
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.J = i20;
                }
                x22 x22Var3 = this.Q;
                if (x22Var3.S2) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.w = i21;
                }
                if (x22Var3.U2) {
                    int i22 = this.K;
                    this.K = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.K;
                int i24 = i23 + 1;
                this.K = i24;
                this.s = i23;
                if (x22Var3.T2) {
                    this.K = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = x22Var3.k1;
                if ((eVar3 instanceof cw1) && ((cw1) eVar3).g4 == 0 && i16 != null && !z && !i16.bot && !l69.f(x22Var3.N2).b.isEmpty()) {
                    int i25 = this.K;
                    this.K = i25 + 1;
                    this.E = i25;
                }
                x22 x22Var4 = this.Q;
                if ((x22Var4.P2 || x22Var4.Q2) && !z && (chat == null || !oe2.p0(chat))) {
                    e eVar4 = this.Q.k1;
                    if ((eVar4 instanceof cw1) && !((cw1) eVar4).W7() && !((cw1) this.Q.k1).y()) {
                        cw1 cw1Var = (cw1) this.Q.k1;
                        if (cw1Var.g4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = iw6.d0(this.Q.N2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = cw1Var.e;
                                    if (tLObject == null) {
                                        tLObject = cw1Var.i();
                                    }
                                    if (iw6.v(tL_attachMenuBot2, tLObject)) {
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
    
        if (es.b(r13, android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0277, code lost:
    
        if (es.b(r13, "android.permission.READ_CONTACTS") == 0) goto L70;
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
            m22 m22Var = (m22) view;
            m22Var.a.getClass();
            int i4 = this.e;
            if (i >= i4 && i < this.f) {
                int i5 = i - i4;
                m22Var.setTag(Integer.valueOf(i5));
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.h.get(i5);
                TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(tL_attachMenuBot.bot_id));
                if (X1 != null) {
                    f35 f35Var = m22Var.a;
                    f35Var.getClass();
                    f35Var.E = null;
                    f35Var.F = tL_attachMenuBot;
                    f35Var.P = 0;
                    f35Var.Q = 0L;
                    f35Var.a.setText(tL_attachMenuBot.short_name);
                    f35Var.c.setRoundRadius(0);
                    f35Var.c.u(pl.M(24.0f), pl.M(24.0f));
                    f35Var.c.setLayoutParams(sye.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    f35Var.N = true;
                    f35Var.b(false);
                    f35Var.a();
                    f35Var.invalidate();
                    m22Var.b = X1;
                    m22Var.c = tL_attachMenuBot;
                    m22Var.a.f(false, false);
                    m22Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) m22Var.a.d());
                m22Var.a.setAdditionalWidth(E(i5 + this.e));
                m22Var.a(false);
                return;
            }
            int i6 = i - this.K;
            m22Var.setTag(Integer.valueOf(i6));
            TLRPC.User X12 = ah7.s1(i2).X1(Long.valueOf(((TLRPC.TL_topPeer) iw6.d0(i2).k1.get(i6)).peer.user_id));
            if (X12 != null) {
                f35 f35Var2 = m22Var.a;
                f35Var2.E = null;
                f35Var2.F = null;
                f35Var2.P = 0;
                f35Var2.Q = 0L;
                f35Var2.a.setText(jx2.m(0, X12.first_name, X12.last_name));
                pc0 pc0Var = f35Var2.b0;
                if (pc0Var == null) {
                    pc0Var = new pc0((stb) null);
                    f35Var2.b0 = pc0Var;
                }
                pc0Var.q(X12);
                f35Var2.c.g(X12, f35Var2.b0);
                f35Var2.c.u(-1, -1);
                f35Var2.c.setRoundRadius(pl.M(11.33f));
                f35Var2.c.setLayoutParams(sye.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                f35Var2.c.setColorFilter(null);
                f35Var2.N = false;
                f35Var2.invalidate();
                m22Var.b = X12;
                m22Var.c = null;
                m22Var.a.f(false, false);
                m22Var.invalidate();
            }
            sparseIntArray.put(this.K + i6, (int) m22Var.a.d());
            m22Var.a.setAdditionalWidth(E(i6 + this.K));
            m22Var.a(false);
            return;
        }
        n22 n22Var = (n22) view;
        n22Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                n22Var.a(17, qf6.M0(2131742829, null), e35.P);
                n22Var.setTag(17);
            } else if (i == this.n) {
                n22Var.a(4, qf6.M0(2131752197, null), e35.y);
                n22Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.F) {
                n22Var.a(6, qf6.M0(2131752177, null), e35.F);
                n22Var.setTag(6);
            } else if (i == this.s) {
                n22Var.a(3, qf6.M0(2131753937, null), e35.J);
                n22Var.setTag(3);
            } else if (i == this.w) {
                n22Var.a(9, qf6.M0(2131746899, null), e35.K);
                n22Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.E) {
                        n22Var.a(11, qf6.M0(2131753927, null), e35.M);
                        n22Var.setTag(11);
                    } else if (i == this.x) {
                        n22Var.a(12, qf6.M0(2131743746, null), e35.w);
                        n22Var.setTag(12);
                    } else if (i == this.G) {
                        n22Var.a(13, qf6.M0(2131752166, null), e35.G);
                        n22Var.setTag(13);
                    } else if (i == this.I) {
                        n22Var.a(15, qf6.M0(2131752183, null), e35.N);
                        n22Var.setTag(15);
                    } else if (i == this.H) {
                        n22Var.a(14, qf6.M0(2131752196, null), e35.H);
                        n22Var.setTag(14);
                    } else if (i == this.J) {
                        n22Var.a(16, qf6.M0(2131753968, null), e35.O);
                        n22Var.setTag(16);
                        z = !ah7.s1(i2).m5();
                        z2 = false;
                        sparseIntArray.put(i, (int) n22Var.a.d());
                        n22Var.a.setAdditionalWidth(E(i));
                        n22Var.a.e(z2 ? "!" : null, z2, false);
                        n22Var.a.setPremiumBadge((z || ygc.h(i2).p()) ? false : true);
                        n22Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) n22Var.a.d());
                    n22Var.a.setAdditionalWidth(E(i));
                    n22Var.a.e(z2 ? "!" : null, z2, false);
                    n22Var.a.setPremiumBadge((z || ygc.h(i2).p()) ? false : true);
                    n22Var.b(false);
                }
                n22Var.a(5, qf6.M0(2131753964, null), e35.f);
                n22Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) n22Var.a.d());
            n22Var.a.setAdditionalWidth(E(i));
            n22Var.a.e(z2 ? "!" : null, z2, false);
            n22Var.a.setPremiumBadge((z || ygc.h(i2).p()) ? false : true);
            n22Var.b(false);
        }
        n22Var.a(1, qf6.M0(2131752195, null), e35.E);
        n22Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) n22Var.a.d());
        n22Var.a.setAdditionalWidth(E(i));
        n22Var.a.e(z2 ? "!" : null, z2, false);
        n22Var.a.setPremiumBadge((z || ygc.h(i2).p()) ? false : true);
        n22Var.b(false);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        x22 x22Var = this.Q;
        View m22Var = i != 0 ? new m22(x22Var, context) : new n22(x22Var, context);
        m22Var.setImportantForAccessibility(1);
        m22Var.setFocusable(true);
        m22Var.setLayoutParams(new bd9(-2, -1));
        return new wb9(m22Var);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
    }
}
