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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class n22 extends ai9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public k22 M;
    public int N;
    public int O;
    public int P;
    public final /* synthetic */ u22 Q;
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

    public n22(u22 u22Var, Context context) {
        this.Q = u22Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.P)) {
            return this.N;
        }
        return this.N + (i == i2 + (-1) ? this.O : 0);
    }

    @Override // gi9
    public final int b() {
        int i = this.K;
        u22 u22Var = this.Q;
        return (u22Var.L2 == null && (u22Var.k1 instanceof zv1) && !u22Var.I0) ? uz6.e0(u22Var.N2).k1.size() + i : i;
    }

    @Override // gi9
    public final int d(int i) {
        if (i < this.K) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // gi9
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
        u22 u22Var = this.Q;
        if (u22Var.I0) {
            this.K = 1;
            this.d = 0;
            int i2 = u22Var.J0;
            if (i2 == 0 || q7e.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.Q.J0;
            if (i4 == 0 || q7e.a(i4, TLObject.FLAG_13)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.Q.J0;
            if (i6 == 0 || q7e.a(i6, TLObject.FLAG_14)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.Q.J0;
            if (i8 == 0 || q7e.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.Q.J0;
            if (i10 == 0 || q7e.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.Q.J0;
            if (i12 == 0 || q7e.a(i12, 32768)) {
                int i13 = this.K;
                this.K = i13 + 1;
                this.I = i13;
            }
        } else {
            e eVar = u22Var.k1;
            if (!(eVar instanceof zv1)) {
                this.d = 0;
                this.K = 2;
                this.n = 1;
                if (u22Var.X0) {
                    this.K = 3;
                    this.s = 2;
                }
            } else if (u22Var.L2 != null) {
                int i14 = u22Var.K2;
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
                TLRPC.User i16 = ((zv1) eVar).i();
                e eVar2 = this.Q.k1;
                TLRPC.Chat chat = eVar2 instanceof zv1 ? ((zv1) eVar2).e : null;
                boolean z = i16 != null && ((zv1) eVar2).getMessagesController().O1(i16.id) > 0;
                int i17 = this.K;
                this.d = i17;
                this.K = i17 + 2;
                this.n = i17 + 1;
                if (pk7.u1(this.Q.N2).n4.B0.f && ((zv1) this.Q.k1).h4 == 0 && u22.z0(i16)) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.r = i18;
                }
                u22 u22Var2 = this.Q;
                if (u22Var2.U2) {
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.F = i19;
                    pk7.u1(u22Var2.N2);
                    boolean z2 = l21.a;
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.J = i20;
                }
                u22 u22Var3 = this.Q;
                if (u22Var3.S2) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.w = i21;
                }
                if (u22Var3.U2) {
                    int i22 = this.K;
                    this.K = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.K;
                int i24 = i23 + 1;
                this.K = i24;
                this.s = i23;
                if (u22Var3.T2) {
                    this.K = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = u22Var3.k1;
                if ((eVar3 instanceof zv1) && ((zv1) eVar3).h4 == 0 && i16 != null && !z && !i16.bot && !bc9.f(u22Var3.N2).b.isEmpty()) {
                    int i25 = this.K;
                    this.K = i25 + 1;
                    this.E = i25;
                }
                u22 u22Var4 = this.Q;
                if ((u22Var4.P2 || u22Var4.Q2) && !z && (chat == null || !bf2.p0(chat))) {
                    e eVar4 = this.Q.k1;
                    if ((eVar4 instanceof zv1) && !((zv1) eVar4).U7() && !((zv1) this.Q.k1).z()) {
                        zv1 zv1Var = (zv1) this.Q.k1;
                        if (zv1Var.h4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = uz6.e0(this.Q.N2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = zv1Var.e;
                                    if (tLObject == null) {
                                        tLObject = zv1Var.i();
                                    }
                                    if (uz6.w(tL_attachMenuBot2, tLObject)) {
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
    
        if (td.b(r13, android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0277, code lost:
    
        if (td.b(r13, "android.permission.READ_CONTACTS") == 0) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x034c  */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.Q.N2;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        SparseIntArray sparseIntArray = this.L;
        if (i3 != 0) {
            if (i3 != 1) {
                return;
            }
            j22 j22Var = (j22) view;
            j22Var.a.getClass();
            int i4 = this.e;
            if (i >= i4 && i < this.f) {
                int i5 = i - i4;
                j22Var.setTag(Integer.valueOf(i5));
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.h.get(i5);
                TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(tL_attachMenuBot.bot_id));
                if (Z1 != null) {
                    b65 b65Var = j22Var.a;
                    b65Var.getClass();
                    b65Var.E = null;
                    b65Var.F = tL_attachMenuBot;
                    b65Var.P = 0;
                    b65Var.Q = 0L;
                    b65Var.a.setText(tL_attachMenuBot.short_name);
                    b65Var.c.setRoundRadius(0);
                    b65Var.c.u(bm.M(24.0f), bm.M(24.0f));
                    b65Var.c.setLayoutParams(o6f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    b65Var.N = true;
                    b65Var.b(false);
                    b65Var.a();
                    b65Var.invalidate();
                    j22Var.b = Z1;
                    j22Var.c = tL_attachMenuBot;
                    j22Var.a.f(false, false);
                    j22Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) j22Var.a.d());
                j22Var.a.setAdditionalWidth(E(i5 + this.e));
                j22Var.a(false);
                return;
            }
            int i6 = i - this.K;
            j22Var.setTag(Integer.valueOf(i6));
            TLRPC.User Z12 = pk7.u1(i2).Z1(Long.valueOf(((TLRPC.TL_topPeer) uz6.e0(i2).k1.get(i6)).peer.user_id));
            if (Z12 != null) {
                b65 b65Var2 = j22Var.a;
                b65Var2.E = null;
                b65Var2.F = null;
                b65Var2.P = 0;
                b65Var2.Q = 0L;
                b65Var2.a.setText(yx2.m(0, Z12.first_name, Z12.last_name));
                ad0 ad0Var = b65Var2.b0;
                if (ad0Var == null) {
                    ad0Var = new ad0((k0c) null);
                    b65Var2.b0 = ad0Var;
                }
                ad0Var.q(Z12);
                b65Var2.c.g(Z12, b65Var2.b0);
                b65Var2.c.u(-1, -1);
                b65Var2.c.setRoundRadius(bm.M(11.33f));
                b65Var2.c.setLayoutParams(o6f.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                b65Var2.c.setColorFilter(null);
                b65Var2.N = false;
                b65Var2.invalidate();
                j22Var.b = Z12;
                j22Var.c = null;
                j22Var.a.f(false, false);
                j22Var.invalidate();
            }
            sparseIntArray.put(this.K + i6, (int) j22Var.a.d());
            j22Var.a.setAdditionalWidth(E(i6 + this.K));
            j22Var.a(false);
            return;
        }
        k22 k22Var = (k22) view;
        k22Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                k22Var.a(17, wi6.M0(2131742666, null), a65.P);
                k22Var.setTag(17);
            } else if (i == this.n) {
                k22Var.a(4, wi6.M0(2131752196, null), a65.y);
                k22Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.F) {
                k22Var.a(6, wi6.M0(2131752176, null), a65.F);
                k22Var.setTag(6);
            } else if (i == this.s) {
                k22Var.a(3, wi6.M0(2131753937, null), a65.J);
                k22Var.setTag(3);
            } else if (i == this.w) {
                k22Var.a(9, wi6.M0(2131746777, null), a65.K);
                k22Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.E) {
                        k22Var.a(11, wi6.M0(2131753927, null), a65.M);
                        k22Var.setTag(11);
                    } else if (i == this.x) {
                        k22Var.a(12, wi6.M0(2131743584, null), a65.w);
                        k22Var.setTag(12);
                    } else if (i == this.G) {
                        k22Var.a(13, wi6.M0(2131752165, null), a65.G);
                        k22Var.setTag(13);
                    } else if (i == this.I) {
                        k22Var.a(15, wi6.M0(2131752182, null), a65.N);
                        k22Var.setTag(15);
                    } else if (i == this.H) {
                        k22Var.a(14, wi6.M0(2131752195, null), a65.H);
                        k22Var.setTag(14);
                    } else if (i == this.J) {
                        k22Var.a(16, wi6.M0(2131753968, null), a65.O);
                        k22Var.setTag(16);
                        z = !pk7.u1(i2).o5();
                        z2 = false;
                        sparseIntArray.put(i, (int) k22Var.a.d());
                        k22Var.a.setAdditionalWidth(E(i));
                        k22Var.a.e(z2 ? "!" : null, z2, false);
                        k22Var.a.setPremiumBadge((z || znc.h(i2).p()) ? false : true);
                        k22Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) k22Var.a.d());
                    k22Var.a.setAdditionalWidth(E(i));
                    k22Var.a.e(z2 ? "!" : null, z2, false);
                    k22Var.a.setPremiumBadge((z || znc.h(i2).p()) ? false : true);
                    k22Var.b(false);
                }
                k22Var.a(5, wi6.M0(2131753964, null), a65.f);
                k22Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) k22Var.a.d());
            k22Var.a.setAdditionalWidth(E(i));
            k22Var.a.e(z2 ? "!" : null, z2, false);
            k22Var.a.setPremiumBadge((z || znc.h(i2).p()) ? false : true);
            k22Var.b(false);
        }
        k22Var.a(1, wi6.M0(2131752194, null), a65.E);
        k22Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) k22Var.a.d());
        k22Var.a.setAdditionalWidth(E(i));
        k22Var.a.e(z2 ? "!" : null, z2, false);
        k22Var.a.setPremiumBadge((z || znc.h(i2).p()) ? false : true);
        k22Var.b(false);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        u22 u22Var = this.Q;
        View j22Var = i != 0 ? new j22(u22Var, context) : new k22(u22Var, context);
        j22Var.setImportantForAccessibility(1);
        j22Var.setFocusable(true);
        j22Var.setLayoutParams(new oi9(-2, -1));
        return new lh9(j22Var);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
    }
}
