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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class u22 extends xe9 {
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

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.P)) {
            return this.N;
        }
        return this.N + (i == i2 + (-1) ? this.O : 0);
    }

    @Override // df9
    public final int b() {
        int i = this.K;
        b32 b32Var = this.Q;
        return (b32Var.L2 == null && (b32Var.k1 instanceof hw1) && !b32Var.I0) ? rx6.d0(b32Var.N2).k1.size() + i : i;
    }

    @Override // df9
    public final int d(int i) {
        if (i < this.K) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // df9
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
            if (i2 == 0 || h2e.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.Q.J0;
            if (i4 == 0 || h2e.a(i4, TLObject.FLAG_13)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.Q.J0;
            if (i6 == 0 || h2e.a(i6, TLObject.FLAG_14)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.Q.J0;
            if (i8 == 0 || h2e.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.Q.J0;
            if (i10 == 0 || h2e.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.Q.J0;
            if (i12 == 0 || h2e.a(i12, 32768)) {
                int i13 = this.K;
                this.K = i13 + 1;
                this.I = i13;
            }
        } else {
            e eVar = b32Var.k1;
            if (!(eVar instanceof hw1)) {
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
                TLRPC.User i16 = ((hw1) eVar).i();
                e eVar2 = this.Q.k1;
                TLRPC.Chat chat = eVar2 instanceof hw1 ? ((hw1) eVar2).e : null;
                boolean z = i16 != null && ((hw1) eVar2).getMessagesController().M1(i16.id) > 0;
                int i17 = this.K;
                this.d = i17;
                this.K = i17 + 2;
                this.n = i17 + 1;
                if (li7.s1(this.Q.N2).n4.w0.f && ((hw1) this.Q.k1).g4 == 0 && b32.z0(i16)) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.r = i18;
                }
                b32 b32Var2 = this.Q;
                if (b32Var2.U2) {
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.F = i19;
                    li7.s1(b32Var2.N2);
                    boolean z2 = o21.a;
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.J = i20;
                }
                b32 b32Var3 = this.Q;
                if (b32Var3.S2) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.w = i21;
                }
                if (b32Var3.U2) {
                    int i22 = this.K;
                    this.K = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.K;
                int i24 = i23 + 1;
                this.K = i24;
                this.s = i23;
                if (b32Var3.T2) {
                    this.K = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = b32Var3.k1;
                if ((eVar3 instanceof hw1) && ((hw1) eVar3).g4 == 0 && i16 != null && !z && !i16.bot && !z89.f(b32Var3.N2).b.isEmpty()) {
                    int i25 = this.K;
                    this.K = i25 + 1;
                    this.E = i25;
                }
                b32 b32Var4 = this.Q;
                if ((b32Var4.P2 || b32Var4.Q2) && !z && (chat == null || !ve2.p0(chat))) {
                    e eVar4 = this.Q.k1;
                    if ((eVar4 instanceof hw1) && !((hw1) eVar4).X7() && !((hw1) this.Q.k1).z()) {
                        hw1 hw1Var = (hw1) this.Q.k1;
                        if (hw1Var.g4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = rx6.d0(this.Q.N2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = hw1Var.e;
                                    if (tLObject == null) {
                                        tLObject = hw1Var.i();
                                    }
                                    if (rx6.v(tL_attachMenuBot2, tLObject)) {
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
    
        if (sd.b(r13, android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0277, code lost:
    
        if (sd.b(r13, "android.permission.READ_CONTACTS") == 0) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x034c  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.Q.N2;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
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
                TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(tL_attachMenuBot.bot_id));
                if (X1 != null) {
                    y45 y45Var = q22Var.a;
                    y45Var.getClass();
                    y45Var.E = null;
                    y45Var.F = tL_attachMenuBot;
                    y45Var.P = 0;
                    y45Var.Q = 0L;
                    y45Var.a.setText(tL_attachMenuBot.short_name);
                    y45Var.c.setRoundRadius(0);
                    y45Var.c.u(am.M(24.0f), am.M(24.0f));
                    y45Var.c.setLayoutParams(b1f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    y45Var.N = true;
                    y45Var.b(false);
                    y45Var.a();
                    y45Var.invalidate();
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
            TLRPC.User X12 = li7.s1(i2).X1(Long.valueOf(((TLRPC.TL_topPeer) rx6.d0(i2).k1.get(i6)).peer.user_id));
            if (X12 != null) {
                y45 y45Var2 = q22Var.a;
                y45Var2.E = null;
                y45Var2.F = null;
                y45Var2.P = 0;
                y45Var2.Q = 0L;
                y45Var2.a.setText(px2.m(0, X12.first_name, X12.last_name));
                zc0 zc0Var = y45Var2.b0;
                if (zc0Var == null) {
                    zc0Var = new zc0((ewb) null);
                    y45Var2.b0 = zc0Var;
                }
                zc0Var.q(X12);
                y45Var2.c.g(X12, y45Var2.b0);
                y45Var2.c.u(-1, -1);
                y45Var2.c.setRoundRadius(am.M(11.33f));
                y45Var2.c.setLayoutParams(b1f.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                y45Var2.c.setColorFilter(null);
                y45Var2.N = false;
                y45Var2.invalidate();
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
                r22Var.a(17, jh6.M0(2131742764, null), x45.P);
                r22Var.setTag(17);
            } else if (i == this.n) {
                r22Var.a(4, jh6.M0(2131752199, null), x45.y);
                r22Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.F) {
                r22Var.a(6, jh6.M0(2131752179, null), x45.F);
                r22Var.setTag(6);
            } else if (i == this.s) {
                r22Var.a(3, jh6.M0(2131753937, null), x45.J);
                r22Var.setTag(3);
            } else if (i == this.w) {
                r22Var.a(9, jh6.M0(2131746843, null), x45.K);
                r22Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.E) {
                        r22Var.a(11, jh6.M0(2131753927, null), x45.M);
                        r22Var.setTag(11);
                    } else if (i == this.x) {
                        r22Var.a(12, jh6.M0(2131743681, null), x45.w);
                        r22Var.setTag(12);
                    } else if (i == this.G) {
                        r22Var.a(13, jh6.M0(2131752168, null), x45.G);
                        r22Var.setTag(13);
                    } else if (i == this.I) {
                        r22Var.a(15, jh6.M0(2131752185, null), x45.N);
                        r22Var.setTag(15);
                    } else if (i == this.H) {
                        r22Var.a(14, jh6.M0(2131752198, null), x45.H);
                        r22Var.setTag(14);
                    } else if (i == this.J) {
                        r22Var.a(16, jh6.M0(2131753968, null), x45.O);
                        r22Var.setTag(16);
                        z = !li7.s1(i2).m5();
                        z2 = false;
                        sparseIntArray.put(i, (int) r22Var.a.d());
                        r22Var.a.setAdditionalWidth(E(i));
                        r22Var.a.e(z2 ? "!" : null, z2, false);
                        r22Var.a.setPremiumBadge((z || djc.h(i2).p()) ? false : true);
                        r22Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) r22Var.a.d());
                    r22Var.a.setAdditionalWidth(E(i));
                    r22Var.a.e(z2 ? "!" : null, z2, false);
                    r22Var.a.setPremiumBadge((z || djc.h(i2).p()) ? false : true);
                    r22Var.b(false);
                }
                r22Var.a(5, jh6.M0(2131753964, null), x45.f);
                r22Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) r22Var.a.d());
            r22Var.a.setAdditionalWidth(E(i));
            r22Var.a.e(z2 ? "!" : null, z2, false);
            r22Var.a.setPremiumBadge((z || djc.h(i2).p()) ? false : true);
            r22Var.b(false);
        }
        r22Var.a(1, jh6.M0(2131752197, null), x45.E);
        r22Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) r22Var.a.d());
        r22Var.a.setAdditionalWidth(E(i));
        r22Var.a.e(z2 ? "!" : null, z2, false);
        r22Var.a.setPremiumBadge((z || djc.h(i2).p()) ? false : true);
        r22Var.b(false);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        b32 b32Var = this.Q;
        View q22Var = i != 0 ? new q22(b32Var, context) : new r22(b32Var, context);
        q22Var.setImportantForAccessibility(1);
        q22Var.setFocusable(true);
        q22Var.setLayoutParams(new lf9(-2, -1));
        return new ie9(q22Var);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
    }
}
