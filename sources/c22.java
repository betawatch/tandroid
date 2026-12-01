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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c22 extends sb9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public z12 M;
    public int N;
    public int O;
    public int P;
    public final /* synthetic */ j22 Q;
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

    public c22(j22 j22Var, Context context) {
        this.Q = j22Var;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.P)) {
            return this.N;
        }
        return this.N + (i == i2 + (-1) ? this.O : 0);
    }

    @Override // bc9
    public final int b() {
        int i = this.K;
        j22 j22Var = this.Q;
        return (j22Var.L2 == null && (j22Var.k1 instanceof ov1) && !j22Var.I0) ? ov6.d0(j22Var.N2).k1.size() + i : i;
    }

    @Override // bc9
    public final int d(int i) {
        if (i < this.K) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // bc9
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
        j22 j22Var = this.Q;
        if (j22Var.I0) {
            this.K = 1;
            this.d = 0;
            int i2 = j22Var.J0;
            if (i2 == 0 || azd.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.Q.J0;
            if (i4 == 0 || azd.a(i4, TLObject.FLAG_13)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.Q.J0;
            if (i6 == 0 || azd.a(i6, TLObject.FLAG_14)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.Q.J0;
            if (i8 == 0 || azd.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.Q.J0;
            if (i10 == 0 || azd.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.Q.J0;
            if (i12 == 0 || azd.a(i12, 32768)) {
                int i13 = this.K;
                this.K = i13 + 1;
                this.I = i13;
            }
        } else {
            e eVar = j22Var.k1;
            if (!(eVar instanceof ov1)) {
                this.d = 0;
                this.K = 2;
                this.n = 1;
                if (j22Var.X0) {
                    this.K = 3;
                    this.s = 2;
                }
            } else if (j22Var.L2 != null) {
                int i14 = j22Var.K2;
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
                TLRPC.User i16 = ((ov1) eVar).i();
                e eVar2 = this.Q.k1;
                TLRPC.Chat chat = eVar2 instanceof ov1 ? ((ov1) eVar2).e : null;
                boolean z = i16 != null && ((ov1) eVar2).getMessagesController().M1(i16.id) > 0;
                int i17 = this.K;
                this.d = i17;
                this.K = i17 + 2;
                this.n = i17 + 1;
                if (fg7.s1(this.Q.N2).l4.v0.f && ((ov1) this.Q.k1).g4 == 0 && j22.z0(i16)) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.r = i18;
                }
                j22 j22Var2 = this.Q;
                if (j22Var2.U2) {
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.F = i19;
                    fg7.s1(j22Var2.N2);
                    boolean z2 = r11.a;
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.J = i20;
                }
                j22 j22Var3 = this.Q;
                if (j22Var3.S2) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.w = i21;
                }
                if (j22Var3.U2) {
                    int i22 = this.K;
                    this.K = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.K;
                int i24 = i23 + 1;
                this.K = i24;
                this.s = i23;
                if (j22Var3.T2) {
                    this.K = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = j22Var3.k1;
                if ((eVar3 instanceof ov1) && ((ov1) eVar3).g4 == 0 && i16 != null && !z && !i16.bot && !r59.f(j22Var3.N2).b.isEmpty()) {
                    int i25 = this.K;
                    this.K = i25 + 1;
                    this.E = i25;
                }
                j22 j22Var4 = this.Q;
                if ((j22Var4.P2 || j22Var4.Q2) && !z && (chat == null || !ae2.p0(chat))) {
                    e eVar4 = this.Q.k1;
                    if ((eVar4 instanceof ov1) && !((ov1) eVar4).V7() && !((ov1) this.Q.k1).y()) {
                        ov1 ov1Var = (ov1) this.Q.k1;
                        if (ov1Var.g4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = ov6.d0(this.Q.N2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = ov1Var.e;
                                    if (tLObject == null) {
                                        tLObject = ov1Var.i();
                                    }
                                    if (ov6.v(tL_attachMenuBot2, tLObject)) {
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
    
        if (qr.b(r13, android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0277, code lost:
    
        if (qr.b(r13, "android.permission.READ_CONTACTS") == 0) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x034c  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.Q.N2;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        SparseIntArray sparseIntArray = this.L;
        if (i3 != 0) {
            if (i3 != 1) {
                return;
            }
            y12 y12Var = (y12) view;
            y12Var.a.getClass();
            int i4 = this.e;
            if (i >= i4 && i < this.f) {
                int i5 = i - i4;
                y12Var.setTag(Integer.valueOf(i5));
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.h.get(i5);
                TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(tL_attachMenuBot.bot_id));
                if (X1 != null) {
                    k25 k25Var = y12Var.a;
                    k25Var.getClass();
                    k25Var.E = null;
                    k25Var.F = tL_attachMenuBot;
                    k25Var.P = 0;
                    k25Var.Q = 0L;
                    k25Var.a.setText(tL_attachMenuBot.short_name);
                    k25Var.c.setRoundRadius(0);
                    k25Var.c.u(gl.M(24.0f), gl.M(24.0f));
                    k25Var.c.setLayoutParams(uxe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    k25Var.N = true;
                    k25Var.b(false);
                    k25Var.a();
                    k25Var.invalidate();
                    y12Var.b = X1;
                    y12Var.c = tL_attachMenuBot;
                    y12Var.a.f(false, false);
                    y12Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) y12Var.a.d());
                y12Var.a.setAdditionalWidth(E(i5 + this.e));
                y12Var.a(false);
                return;
            }
            int i6 = i - this.K;
            y12Var.setTag(Integer.valueOf(i6));
            TLRPC.User X12 = fg7.s1(i2).X1(Long.valueOf(((TLRPC.TL_topPeer) ov6.d0(i2).k1.get(i6)).peer.user_id));
            if (X12 != null) {
                k25 k25Var2 = y12Var.a;
                k25Var2.E = null;
                k25Var2.F = null;
                k25Var2.P = 0;
                k25Var2.Q = 0L;
                k25Var2.a.setText(pw2.m(0, X12.first_name, X12.last_name));
                bc0 bc0Var = k25Var2.b0;
                if (bc0Var == null) {
                    bc0Var = new bc0((ysb) null);
                    k25Var2.b0 = bc0Var;
                }
                bc0Var.q(X12);
                k25Var2.c.g(X12, k25Var2.b0);
                k25Var2.c.u(-1, -1);
                k25Var2.c.setRoundRadius(gl.M(11.33f));
                k25Var2.c.setLayoutParams(uxe.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                k25Var2.c.setColorFilter(null);
                k25Var2.N = false;
                k25Var2.invalidate();
                y12Var.b = X12;
                y12Var.c = null;
                y12Var.a.f(false, false);
                y12Var.invalidate();
            }
            sparseIntArray.put(this.K + i6, (int) y12Var.a.d());
            y12Var.a.setAdditionalWidth(E(i6 + this.K));
            y12Var.a(false);
            return;
        }
        z12 z12Var = (z12) view;
        z12Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                z12Var.a(17, ve6.M0(2131742837, null), j25.P);
                z12Var.setTag(17);
            } else if (i == this.n) {
                z12Var.a(4, ve6.M0(2131752197, null), j25.y);
                z12Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.F) {
                z12Var.a(6, ve6.M0(2131752177, null), j25.F);
                z12Var.setTag(6);
            } else if (i == this.s) {
                z12Var.a(3, ve6.M0(2131753937, null), j25.J);
                z12Var.setTag(3);
            } else if (i == this.w) {
                z12Var.a(9, ve6.M0(2131746904, null), j25.K);
                z12Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.E) {
                        z12Var.a(11, ve6.M0(2131753927, null), j25.M);
                        z12Var.setTag(11);
                    } else if (i == this.x) {
                        z12Var.a(12, ve6.M0(2131743754, null), j25.w);
                        z12Var.setTag(12);
                    } else if (i == this.G) {
                        z12Var.a(13, ve6.M0(2131752166, null), j25.G);
                        z12Var.setTag(13);
                    } else if (i == this.I) {
                        z12Var.a(15, ve6.M0(2131752183, null), j25.N);
                        z12Var.setTag(15);
                    } else if (i == this.H) {
                        z12Var.a(14, ve6.M0(2131752196, null), j25.H);
                        z12Var.setTag(14);
                    } else if (i == this.J) {
                        z12Var.a(16, ve6.M0(2131753968, null), j25.O);
                        z12Var.setTag(16);
                        z = !fg7.s1(i2).l5();
                        z2 = false;
                        sparseIntArray.put(i, (int) z12Var.a.d());
                        z12Var.a.setAdditionalWidth(E(i));
                        z12Var.a.e(z2 ? "!" : null, z2, false);
                        z12Var.a.setPremiumBadge((z || bgc.h(i2).p()) ? false : true);
                        z12Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) z12Var.a.d());
                    z12Var.a.setAdditionalWidth(E(i));
                    z12Var.a.e(z2 ? "!" : null, z2, false);
                    z12Var.a.setPremiumBadge((z || bgc.h(i2).p()) ? false : true);
                    z12Var.b(false);
                }
                z12Var.a(5, ve6.M0(2131753964, null), j25.f);
                z12Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) z12Var.a.d());
            z12Var.a.setAdditionalWidth(E(i));
            z12Var.a.e(z2 ? "!" : null, z2, false);
            z12Var.a.setPremiumBadge((z || bgc.h(i2).p()) ? false : true);
            z12Var.b(false);
        }
        z12Var.a(1, ve6.M0(2131752195, null), j25.E);
        z12Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) z12Var.a.d());
        z12Var.a.setAdditionalWidth(E(i));
        z12Var.a.e(z2 ? "!" : null, z2, false);
        z12Var.a.setPremiumBadge((z || bgc.h(i2).p()) ? false : true);
        z12Var.b(false);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        j22 j22Var = this.Q;
        View y12Var = i != 0 ? new y12(j22Var, context) : new z12(j22Var, context);
        y12Var.setImportantForAccessibility(1);
        y12Var.setFocusable(true);
        y12Var.setLayoutParams(new kc9(-2, -1));
        return new db9(y12Var);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
    }
}
