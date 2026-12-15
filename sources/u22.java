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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class u22 extends fg9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public r22 M;
    public int N;
    public int O;
    public int P;
    public final /* synthetic */ b32 Q;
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

    public u22(b32 b32Var, Context context) {
        this.Q = b32Var;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.P)) {
            return this.N;
        }
        return this.N + (i == i2 + (-1) ? this.O : 0);
    }

    @Override // lg9
    public final int b() {
        int i = this.K;
        b32 b32Var = this.Q;
        return (b32Var.L2 == null && (b32Var.k1 instanceof gw1) && !b32Var.I0) ? sy6.d0(b32Var.N2).k1.size() + i : i;
    }

    @Override // lg9
    public final int d(int i) {
        if (i < this.K) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // lg9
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
        b32 b32Var = this.Q;
        if (b32Var.I0) {
            this.K = 1;
            this.d = 0;
            int i2 = b32Var.J0;
            if (i2 == 0 || n4e.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.Q.J0;
            if (i4 == 0 || n4e.a(i4, TLObject.FLAG_13)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.Q.J0;
            if (i6 == 0 || n4e.a(i6, TLObject.FLAG_14)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.Q.J0;
            if (i8 == 0 || n4e.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.Q.J0;
            if (i10 == 0 || n4e.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.Q.J0;
            if (i12 == 0 || n4e.a(i12, 32768)) {
                int i13 = this.K;
                this.K = i13 + 1;
                this.I = i13;
            }
        } else {
            e eVar = b32Var.k1;
            if (!(eVar instanceof gw1)) {
                this.d = 0;
                this.K = 2;
                this.n = 1;
                if (b32Var.X0) {
                    this.K = 3;
                    this.s = 2;
                }
            } else if (b32Var.L2 != null) {
                int i14 = b32Var.K2;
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
                TLRPC.User h = ((gw1) eVar).h();
                e eVar2 = this.Q.k1;
                TLRPC.Chat chat = eVar2 instanceof gw1 ? ((gw1) eVar2).e : null;
                boolean z = h != null && ((gw1) eVar2).getMessagesController().M1(h.id) > 0;
                int i16 = this.K;
                this.d = i16;
                this.K = i16 + 2;
                this.n = i16 + 1;
                if (oj7.s1(this.Q.N2).n4.w0.f && ((gw1) this.Q.k1).g4 == 0 && b32.z0(h)) {
                    int i17 = this.K;
                    this.K = i17 + 1;
                    this.r = i17;
                }
                b32 b32Var2 = this.Q;
                if (b32Var2.U2) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.F = i18;
                    oj7.s1(b32Var2.N2);
                    boolean z2 = o21.a;
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.J = i19;
                }
                b32 b32Var3 = this.Q;
                if (b32Var3.S2) {
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.w = i20;
                }
                if (b32Var3.U2) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.y = i21;
                }
                int i22 = this.K;
                int i23 = i22 + 1;
                this.K = i23;
                this.s = i22;
                if (b32Var3.T2) {
                    this.K = i22 + 2;
                    this.x = i23;
                }
                e eVar3 = b32Var3.k1;
                if ((eVar3 instanceof gw1) && ((gw1) eVar3).g4 == 0 && h != null && !z && !h.bot && !ga9.f(b32Var3.N2).b.isEmpty()) {
                    int i24 = this.K;
                    this.K = i24 + 1;
                    this.E = i24;
                }
                b32 b32Var4 = this.Q;
                if ((b32Var4.P2 || b32Var4.Q2) && !z && (chat == null || !bf2.p0(chat))) {
                    e eVar4 = this.Q.k1;
                    if ((eVar4 instanceof gw1) && !((gw1) eVar4).T7() && !((gw1) this.Q.k1).z()) {
                        gw1 gw1Var = (gw1) this.Q.k1;
                        if (gw1Var.g4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = sy6.d0(this.Q.N2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = gw1Var.e;
                                    if (tLObject == null) {
                                        tLObject = gw1Var.h();
                                    }
                                    if (sy6.v(tL_attachMenuBot2, tLObject)) {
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
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.Q.N2;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        SparseIntArray sparseIntArray = this.L;
        if (i3 != 0) {
            if (i3 != 1) {
                return;
            }
            q22 q22Var = (q22) view;
            q22Var.a.getClass();
            int i4 = this.e;
            if (i >= i4 && i < this.f) {
                int i5 = i - i4;
                q22Var.setTag(Integer.valueOf(i5));
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.h.get(i5);
                TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(tL_attachMenuBot.bot_id));
                if (X1 != null) {
                    s55 s55Var = q22Var.a;
                    s55Var.getClass();
                    s55Var.E = null;
                    s55Var.F = tL_attachMenuBot;
                    s55Var.P = 0;
                    s55Var.Q = 0L;
                    s55Var.a.setText(tL_attachMenuBot.short_name);
                    s55Var.c.setRoundRadius(0);
                    s55Var.c.u(bm.M(24.0f), bm.M(24.0f));
                    s55Var.c.setLayoutParams(l3f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    s55Var.N = true;
                    s55Var.b(false);
                    s55Var.a();
                    s55Var.invalidate();
                    q22Var.b = X1;
                    q22Var.c = tL_attachMenuBot;
                    q22Var.a.f(false, false);
                    q22Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) q22Var.a.d());
                q22Var.a.setAdditionalWidth(E(i5 + this.e));
                q22Var.a(false);
                return;
            }
            int i6 = i - this.K;
            q22Var.setTag(Integer.valueOf(i6));
            TLRPC.User X12 = oj7.s1(i2).X1(Long.valueOf(((TLRPC.TL_topPeer) sy6.d0(i2).k1.get(i6)).peer.user_id));
            if (X12 != null) {
                s55 s55Var2 = q22Var.a;
                s55Var2.E = null;
                s55Var2.F = null;
                s55Var2.P = 0;
                s55Var2.Q = 0L;
                s55Var2.a.setText(by2.m(0, X12.first_name, X12.last_name));
                ad0 ad0Var = s55Var2.b0;
                if (ad0Var == null) {
                    ad0Var = new ad0((cyb) null);
                    s55Var2.b0 = ad0Var;
                }
                ad0Var.q(X12);
                s55Var2.c.g(X12, s55Var2.b0);
                s55Var2.c.u(-1, -1);
                s55Var2.c.setRoundRadius(bm.M(11.33f));
                s55Var2.c.setLayoutParams(l3f.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                s55Var2.c.setColorFilter(null);
                s55Var2.N = false;
                s55Var2.invalidate();
                q22Var.b = X12;
                q22Var.c = null;
                q22Var.a.f(false, false);
                q22Var.invalidate();
            }
            sparseIntArray.put(this.K + i6, (int) q22Var.a.d());
            q22Var.a.setAdditionalWidth(E(i6 + this.K));
            q22Var.a(false);
            return;
        }
        r22 r22Var = (r22) view;
        r22Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                r22Var.a(17, ki6.M0(2131742747, null), r55.P);
                r22Var.setTag(17);
            } else if (i == this.n) {
                r22Var.a(4, ki6.M0(2131752199, null), r55.y);
                r22Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.F) {
                r22Var.a(6, ki6.M0(2131752179, null), r55.F);
                r22Var.setTag(6);
            } else if (i == this.s) {
                r22Var.a(3, ki6.M0(2131753937, null), r55.J);
                r22Var.setTag(3);
            } else if (i == this.w) {
                r22Var.a(9, ki6.M0(2131746827, null), r55.K);
                r22Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.E) {
                        r22Var.a(11, ki6.M0(2131753927, null), r55.M);
                        r22Var.setTag(11);
                    } else if (i == this.x) {
                        r22Var.a(12, ki6.M0(2131743665, null), r55.w);
                        r22Var.setTag(12);
                    } else if (i == this.G) {
                        r22Var.a(13, ki6.M0(2131752168, null), r55.G);
                        r22Var.setTag(13);
                    } else if (i == this.I) {
                        r22Var.a(15, ki6.M0(2131752185, null), r55.N);
                        r22Var.setTag(15);
                    } else if (i == this.H) {
                        r22Var.a(14, ki6.M0(2131752198, null), r55.H);
                        r22Var.setTag(14);
                    } else if (i == this.J) {
                        r22Var.a(16, ki6.M0(2131753968, null), r55.O);
                        r22Var.setTag(16);
                        z = !oj7.s1(i2).m5();
                        z2 = false;
                        sparseIntArray.put(i, (int) r22Var.a.d());
                        r22Var.a.setAdditionalWidth(E(i));
                        r22Var.a.e(z2 ? "!" : null, z2, false);
                        r22Var.a.setPremiumBadge((z || ilc.h(i2).p()) ? false : true);
                        r22Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) r22Var.a.d());
                    r22Var.a.setAdditionalWidth(E(i));
                    r22Var.a.e(z2 ? "!" : null, z2, false);
                    r22Var.a.setPremiumBadge((z || ilc.h(i2).p()) ? false : true);
                    r22Var.b(false);
                }
                r22Var.a(5, ki6.M0(2131753964, null), r55.f);
                r22Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) r22Var.a.d());
            r22Var.a.setAdditionalWidth(E(i));
            r22Var.a.e(z2 ? "!" : null, z2, false);
            r22Var.a.setPremiumBadge((z || ilc.h(i2).p()) ? false : true);
            r22Var.b(false);
        }
        r22Var.a(1, ki6.M0(2131752197, null), r55.E);
        r22Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) r22Var.a.d());
        r22Var.a.setAdditionalWidth(E(i));
        r22Var.a.e(z2 ? "!" : null, z2, false);
        r22Var.a.setPremiumBadge((z || ilc.h(i2).p()) ? false : true);
        r22Var.b(false);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        b32 b32Var = this.Q;
        View q22Var = i != 0 ? new q22(b32Var, context) : new r22(b32Var, context);
        q22Var.setImportantForAccessibility(1);
        q22Var.setFocusable(true);
        q22Var.setLayoutParams(new tg9(-2, -1));
        return new qf9(q22Var);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
    }
}
