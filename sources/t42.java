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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t42 extends to9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public q42 P;
    public int Q;
    public int R;
    public int S;
    public final /* synthetic */ a52 T;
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

    public t42(a52 a52Var, Context context) {
        this.T = a52Var;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.S)) {
            return this.Q;
        }
        return this.Q + (i == i2 + (-1) ? this.R : 0);
    }

    @Override // zo9
    public final int b() {
        int i = this.N;
        a52 a52Var = this.T;
        return (a52Var.O2 == null && (a52Var.n1 instanceof yx1) && !a52Var.L0) ? x57.e0(a52Var.Q2).n1.size() + i : i;
    }

    @Override // zo9
    public final int d(int i) {
        if (i < this.N) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // zo9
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
        a52 a52Var = this.T;
        if (a52Var.L0) {
            this.N = 1;
            this.d = 0;
            int i2 = a52Var.M0;
            if (i2 == 0 || the.a(i2, 16)) {
                int i3 = this.N;
                this.N = i3 + 1;
                this.n = i3;
            }
            int i4 = this.T.M0;
            if (i4 == 0 || the.a(i4, TLObject.FLAG_13)) {
                int i5 = this.N;
                this.N = i5 + 1;
                this.J = i5;
            }
            int i6 = this.T.M0;
            if (i6 == 0 || the.a(i6, TLObject.FLAG_14)) {
                int i7 = this.N;
                this.N = i7 + 1;
                this.K = i7;
            }
            int i8 = this.T.M0;
            if (i8 == 0 || the.a(i8, 8)) {
                int i9 = this.N;
                this.N = i9 + 1;
                this.s = i9;
            }
            int i10 = this.T.M0;
            if (i10 == 0 || the.a(i10, 64)) {
                int i11 = this.N;
                this.N = i11 + 1;
                this.I = i11;
            }
            int i12 = this.T.M0;
            if (i12 == 0 || the.a(i12, 32768)) {
                int i13 = this.N;
                this.N = i13 + 1;
                this.L = i13;
            }
        } else {
            e eVar = a52Var.n1;
            if (!(eVar instanceof yx1)) {
                this.d = 0;
                this.N = 2;
                this.n = 1;
                if (a52Var.a1) {
                    this.N = 3;
                    this.s = 2;
                }
            } else if (a52Var.O2 != null) {
                int i14 = a52Var.N2;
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
                TLRPC.User j = ((yx1) eVar).j();
                e eVar2 = this.T.n1;
                TLRPC.Chat chat = eVar2 instanceof yx1 ? ((yx1) eVar2).e : null;
                boolean z = j != null && ((yx1) eVar2).getMessagesController().P1(j.id) > 0;
                int i16 = this.N;
                this.d = i16;
                this.N = i16 + 2;
                this.n = i16 + 1;
                if (pq7.v1(this.T.Q2).r4.B0.f && ((yx1) this.T.n1).k4 == 0 && a52.z0(j)) {
                    int i17 = this.N;
                    this.N = i17 + 1;
                    this.r = i17;
                }
                a52 a52Var2 = this.T;
                if (a52Var2.X2) {
                    int i18 = this.N;
                    this.N = i18 + 1;
                    this.I = i18;
                    pq7.v1(a52Var2.Q2);
                    boolean z2 = g41.a;
                    int i19 = this.N;
                    this.N = i19 + 1;
                    this.M = i19;
                }
                a52 a52Var3 = this.T;
                if (a52Var3.V2) {
                    int i20 = this.N;
                    this.N = i20 + 1;
                    this.w = i20;
                }
                if (a52Var3.X2) {
                    int i21 = this.N;
                    this.N = i21 + 1;
                    this.y = i21;
                }
                int i22 = this.N;
                int i23 = i22 + 1;
                this.N = i23;
                this.s = i22;
                if (a52Var3.W2) {
                    this.N = i22 + 2;
                    this.x = i23;
                }
                e eVar3 = a52Var3.n1;
                if ((eVar3 instanceof yx1) && ((yx1) eVar3).k4 == 0 && j != null && !z && !j.bot && !vi9.f(a52Var3.Q2).b.isEmpty()) {
                    int i24 = this.N;
                    this.N = i24 + 1;
                    this.H = i24;
                }
                a52 a52Var4 = this.T;
                if ((a52Var4.S2 || a52Var4.T2) && !z && (chat == null || !hh2.p0(chat))) {
                    e eVar4 = this.T.n1;
                    if ((eVar4 instanceof yx1) && !((yx1) eVar4).b8() && !((yx1) this.T.n1).B()) {
                        yx1 yx1Var = (yx1) this.T.n1;
                        if (yx1Var.k4 != 5) {
                            this.e = this.N;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = x57.e0(this.T.Q2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = yx1Var.e;
                                    if (tLObject == null) {
                                        tLObject = yx1Var.j();
                                    }
                                    if (x57.w(tL_attachMenuBot2, tLObject)) {
                                        this.h.add(tL_attachMenuBot2);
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
    
        if (ue.b(r13, android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0277, code lost:
    
        if (ue.b(r13, "android.permission.READ_CONTACTS") == 0) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x034c  */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.T.Q2;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        SparseIntArray sparseIntArray = this.O;
        if (i3 != 0) {
            if (i3 != 1) {
                return;
            }
            p42 p42Var = (p42) view;
            p42Var.a.getClass();
            int i4 = this.e;
            if (i >= i4 && i < this.f) {
                int i5 = i - i4;
                p42Var.setTag(Integer.valueOf(i5));
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.h.get(i5);
                TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(tL_attachMenuBot.bot_id));
                if (a2 != null) {
                    ob5 ob5Var = p42Var.a;
                    ob5Var.getClass();
                    ob5Var.H = null;
                    ob5Var.I = tL_attachMenuBot;
                    ob5Var.S = 0;
                    ob5Var.T = 0L;
                    ob5Var.a.setText(tL_attachMenuBot.short_name);
                    ob5Var.c.setRoundRadius(0);
                    ob5Var.c.u(cn.M(24.0f), cn.M(24.0f));
                    ob5Var.c.setLayoutParams(mgf.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    ob5Var.Q = true;
                    ob5Var.b(false);
                    ob5Var.a();
                    ob5Var.invalidate();
                    p42Var.b = a2;
                    p42Var.c = tL_attachMenuBot;
                    p42Var.a.f(false, false);
                    p42Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) p42Var.a.d());
                p42Var.a.setAdditionalWidth(E(i5 + this.e));
                p42Var.a(false);
                return;
            }
            int i6 = i - this.N;
            p42Var.setTag(Integer.valueOf(i6));
            TLRPC.User a22 = pq7.v1(i2).a2(Long.valueOf(((TLRPC.TL_topPeer) x57.e0(i2).n1.get(i6)).peer.user_id));
            if (a22 != null) {
                ob5 ob5Var2 = p42Var.a;
                ob5Var2.H = null;
                ob5Var2.I = null;
                ob5Var2.S = 0;
                ob5Var2.T = 0L;
                ob5Var2.a.setText(j03.m(0, a22.first_name, a22.last_name));
                le0 le0Var = ob5Var2.e0;
                if (le0Var == null) {
                    le0Var = new le0((h8c) null);
                    ob5Var2.e0 = le0Var;
                }
                le0Var.q(a22);
                ob5Var2.c.g(a22, ob5Var2.e0);
                ob5Var2.c.u(-1, -1);
                ob5Var2.c.setRoundRadius(cn.M(11.33f));
                ob5Var2.c.setLayoutParams(mgf.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                ob5Var2.c.setColorFilter(null);
                ob5Var2.Q = false;
                ob5Var2.invalidate();
                p42Var.b = a22;
                p42Var.c = null;
                p42Var.a.f(false, false);
                p42Var.invalidate();
            }
            sparseIntArray.put(this.N + i6, (int) p42Var.a.d());
            p42Var.a.setAdditionalWidth(E(i6 + this.N));
            p42Var.a(false);
            return;
        }
        q42 q42Var = (q42) view;
        q42Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                q42Var.a(17, xo6.M0(2131742635, null), nb5.S);
                q42Var.setTag(17);
            } else if (i == this.n) {
                q42Var.a(4, xo6.M0(2131752164, null), nb5.y);
                q42Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.I) {
                q42Var.a(6, xo6.M0(2131752144, null), nb5.I);
                q42Var.setTag(6);
            } else if (i == this.s) {
                q42Var.a(3, xo6.M0(2131753905, null), nb5.M);
                q42Var.setTag(3);
            } else if (i == this.w) {
                q42Var.a(9, xo6.M0(2131746746, null), nb5.N);
                q42Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.H) {
                        q42Var.a(11, xo6.M0(2131753895, null), nb5.P);
                        q42Var.setTag(11);
                    } else if (i == this.x) {
                        q42Var.a(12, xo6.M0(2131743553, null), nb5.w);
                        q42Var.setTag(12);
                    } else if (i == this.J) {
                        q42Var.a(13, xo6.M0(2131752132, null), nb5.J);
                        q42Var.setTag(13);
                    } else if (i == this.L) {
                        q42Var.a(15, xo6.M0(2131752150, null), nb5.Q);
                        q42Var.setTag(15);
                    } else if (i == this.K) {
                        q42Var.a(14, xo6.M0(2131752163, null), nb5.K);
                        q42Var.setTag(14);
                    } else if (i == this.M) {
                        q42Var.a(16, xo6.M0(2131753936, null), nb5.R);
                        q42Var.setTag(16);
                        z = !pq7.v1(i2).q5();
                        z2 = false;
                        sparseIntArray.put(i, (int) q42Var.a.d());
                        q42Var.a.setAdditionalWidth(E(i));
                        q42Var.a.e(z2 ? "!" : null, z2, false);
                        q42Var.a.setPremiumBadge((z || hwc.h(i2).p()) ? false : true);
                        q42Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) q42Var.a.d());
                    q42Var.a.setAdditionalWidth(E(i));
                    q42Var.a.e(z2 ? "!" : null, z2, false);
                    q42Var.a.setPremiumBadge((z || hwc.h(i2).p()) ? false : true);
                    q42Var.b(false);
                }
                q42Var.a(5, xo6.M0(2131753932, null), nb5.f);
                q42Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) q42Var.a.d());
            q42Var.a.setAdditionalWidth(E(i));
            q42Var.a.e(z2 ? "!" : null, z2, false);
            q42Var.a.setPremiumBadge((z || hwc.h(i2).p()) ? false : true);
            q42Var.b(false);
        }
        q42Var.a(1, xo6.M0(2131752162, null), nb5.H);
        q42Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) q42Var.a.d());
        q42Var.a.setAdditionalWidth(E(i));
        q42Var.a.e(z2 ? "!" : null, z2, false);
        q42Var.a.setPremiumBadge((z || hwc.h(i2).p()) ? false : true);
        q42Var.b(false);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        a52 a52Var = this.T;
        View p42Var = i != 0 ? new p42(a52Var, context) : new q42(a52Var, context);
        p42Var.setImportantForAccessibility(1);
        p42Var.setFocusable(true);
        p42Var.setLayoutParams(new hp9(-2, -1));
        return new eo9(p42Var);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
    }
}
