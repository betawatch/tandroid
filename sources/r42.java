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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class r42 extends tn9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public o42 P;
    public int Q;
    public int R;
    public int S;
    public final /* synthetic */ y42 T;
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

    public r42(y42 y42Var, Context context) {
        this.T = y42Var;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.S)) {
            return this.Q;
        }
        return this.Q + (i == i2 + (-1) ? this.R : 0);
    }

    @Override // zn9
    public final int b() {
        int i = this.N;
        y42 y42Var = this.T;
        return (y42Var.O2 == null && (y42Var.n1 instanceof wx1) && !y42Var.L0) ? i57.e0(y42Var.Q2).n1.size() + i : i;
    }

    @Override // zn9
    public final int d(int i) {
        if (i < this.N) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // zn9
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
        y42 y42Var = this.T;
        if (y42Var.L0) {
            this.N = 1;
            this.d = 0;
            int i2 = y42Var.M0;
            if (i2 == 0 || pge.a(i2, 16)) {
                int i3 = this.N;
                this.N = i3 + 1;
                this.n = i3;
            }
            int i4 = this.T.M0;
            if (i4 == 0 || pge.a(i4, TLObject.FLAG_13)) {
                int i5 = this.N;
                this.N = i5 + 1;
                this.J = i5;
            }
            int i6 = this.T.M0;
            if (i6 == 0 || pge.a(i6, TLObject.FLAG_14)) {
                int i7 = this.N;
                this.N = i7 + 1;
                this.K = i7;
            }
            int i8 = this.T.M0;
            if (i8 == 0 || pge.a(i8, 8)) {
                int i9 = this.N;
                this.N = i9 + 1;
                this.s = i9;
            }
            int i10 = this.T.M0;
            if (i10 == 0 || pge.a(i10, 64)) {
                int i11 = this.N;
                this.N = i11 + 1;
                this.I = i11;
            }
            int i12 = this.T.M0;
            if (i12 == 0 || pge.a(i12, 32768)) {
                int i13 = this.N;
                this.N = i13 + 1;
                this.L = i13;
            }
        } else {
            e eVar = y42Var.n1;
            if (!(eVar instanceof wx1)) {
                this.d = 0;
                this.N = 2;
                this.n = 1;
                if (y42Var.a1) {
                    this.N = 3;
                    this.s = 2;
                }
            } else if (y42Var.O2 != null) {
                int i14 = y42Var.N2;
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
                TLRPC.User j = ((wx1) eVar).j();
                e eVar2 = this.T.n1;
                TLRPC.Chat chat = eVar2 instanceof wx1 ? ((wx1) eVar2).e : null;
                boolean z = j != null && ((wx1) eVar2).getMessagesController().Q1(j.id) > 0;
                int i16 = this.N;
                this.d = i16;
                this.N = i16 + 2;
                this.n = i16 + 1;
                if (cq7.w1(this.T.Q2).r4.B0.f && ((wx1) this.T.n1).k4 == 0 && y42.z0(j)) {
                    int i17 = this.N;
                    this.N = i17 + 1;
                    this.r = i17;
                }
                y42 y42Var2 = this.T;
                if (y42Var2.X2) {
                    int i18 = this.N;
                    this.N = i18 + 1;
                    this.I = i18;
                    cq7.w1(y42Var2.Q2);
                    boolean z2 = e41.a;
                    int i19 = this.N;
                    this.N = i19 + 1;
                    this.M = i19;
                }
                y42 y42Var3 = this.T;
                if (y42Var3.V2) {
                    int i20 = this.N;
                    this.N = i20 + 1;
                    this.w = i20;
                }
                if (y42Var3.X2) {
                    int i21 = this.N;
                    this.N = i21 + 1;
                    this.y = i21;
                }
                int i22 = this.N;
                int i23 = i22 + 1;
                this.N = i23;
                this.s = i22;
                if (y42Var3.W2) {
                    this.N = i22 + 2;
                    this.x = i23;
                }
                e eVar3 = y42Var3.n1;
                if ((eVar3 instanceof wx1) && ((wx1) eVar3).k4 == 0 && j != null && !z && !j.bot && !vh9.f(y42Var3.Q2).b.isEmpty()) {
                    int i24 = this.N;
                    this.N = i24 + 1;
                    this.H = i24;
                }
                y42 y42Var4 = this.T;
                if ((y42Var4.S2 || y42Var4.T2) && !z && (chat == null || !fh2.p0(chat))) {
                    e eVar4 = this.T.n1;
                    if ((eVar4 instanceof wx1) && !((wx1) eVar4).c8() && !((wx1) this.T.n1).B()) {
                        wx1 wx1Var = (wx1) this.T.n1;
                        if (wx1Var.k4 != 5) {
                            this.e = this.N;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = i57.e0(this.T.Q2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = wx1Var.e;
                                    if (tLObject == null) {
                                        tLObject = wx1Var.j();
                                    }
                                    if (i57.w(tL_attachMenuBot2, tLObject)) {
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.T.Q2;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        SparseIntArray sparseIntArray = this.O;
        if (i3 != 0) {
            if (i3 != 1) {
                return;
            }
            n42 n42Var = (n42) view;
            n42Var.a.getClass();
            int i4 = this.e;
            if (i >= i4 && i < this.f) {
                int i5 = i - i4;
                n42Var.setTag(Integer.valueOf(i5));
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.h.get(i5);
                TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(tL_attachMenuBot.bot_id));
                if (b2 != null) {
                    mb5 mb5Var = n42Var.a;
                    mb5Var.getClass();
                    mb5Var.H = null;
                    mb5Var.I = tL_attachMenuBot;
                    mb5Var.S = 0;
                    mb5Var.T = 0L;
                    mb5Var.a.setText(tL_attachMenuBot.short_name);
                    mb5Var.c.setRoundRadius(0);
                    mb5Var.c.u(cn.M(24.0f), cn.M(24.0f));
                    mb5Var.c.setLayoutParams(eff.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    mb5Var.Q = true;
                    mb5Var.b(false);
                    mb5Var.a();
                    mb5Var.invalidate();
                    n42Var.b = b2;
                    n42Var.c = tL_attachMenuBot;
                    n42Var.a.f(false, false);
                    n42Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) n42Var.a.d());
                n42Var.a.setAdditionalWidth(E(i5 + this.e));
                n42Var.a(false);
                return;
            }
            int i6 = i - this.N;
            n42Var.setTag(Integer.valueOf(i6));
            TLRPC.User b22 = cq7.w1(i2).b2(Long.valueOf(((TLRPC.TL_topPeer) i57.e0(i2).n1.get(i6)).peer.user_id));
            if (b22 != null) {
                mb5 mb5Var2 = n42Var.a;
                mb5Var2.H = null;
                mb5Var2.I = null;
                mb5Var2.S = 0;
                mb5Var2.T = 0L;
                mb5Var2.a.setText(h03.m(0, b22.first_name, b22.last_name));
                le0 le0Var = mb5Var2.e0;
                if (le0Var == null) {
                    le0Var = new le0((z6c) null);
                    mb5Var2.e0 = le0Var;
                }
                le0Var.q(b22);
                mb5Var2.c.g(b22, mb5Var2.e0);
                mb5Var2.c.u(-1, -1);
                mb5Var2.c.setRoundRadius(cn.M(11.33f));
                mb5Var2.c.setLayoutParams(eff.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                mb5Var2.c.setColorFilter(null);
                mb5Var2.Q = false;
                mb5Var2.invalidate();
                n42Var.b = b22;
                n42Var.c = null;
                n42Var.a.f(false, false);
                n42Var.invalidate();
            }
            sparseIntArray.put(this.N + i6, (int) n42Var.a.d());
            n42Var.a.setAdditionalWidth(E(i6 + this.N));
            n42Var.a(false);
            return;
        }
        o42 o42Var = (o42) view;
        o42Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                o42Var.a(17, uo6.M0(2131742638, null), lb5.S);
                o42Var.setTag(17);
            } else if (i == this.n) {
                o42Var.a(4, uo6.M0(2131752164, null), lb5.y);
                o42Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.I) {
                o42Var.a(6, uo6.M0(2131752144, null), lb5.I);
                o42Var.setTag(6);
            } else if (i == this.s) {
                o42Var.a(3, uo6.M0(2131753905, null), lb5.M);
                o42Var.setTag(3);
            } else if (i == this.w) {
                o42Var.a(9, uo6.M0(2131746749, null), lb5.N);
                o42Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.H) {
                        o42Var.a(11, uo6.M0(2131753895, null), lb5.P);
                        o42Var.setTag(11);
                    } else if (i == this.x) {
                        o42Var.a(12, uo6.M0(2131743556, null), lb5.w);
                        o42Var.setTag(12);
                    } else if (i == this.J) {
                        o42Var.a(13, uo6.M0(2131752132, null), lb5.J);
                        o42Var.setTag(13);
                    } else if (i == this.L) {
                        o42Var.a(15, uo6.M0(2131752150, null), lb5.Q);
                        o42Var.setTag(15);
                    } else if (i == this.K) {
                        o42Var.a(14, uo6.M0(2131752163, null), lb5.K);
                        o42Var.setTag(14);
                    } else if (i == this.M) {
                        o42Var.a(16, uo6.M0(2131753936, null), lb5.R);
                        o42Var.setTag(16);
                        z = !cq7.w1(i2).r5();
                        z2 = false;
                        sparseIntArray.put(i, (int) o42Var.a.d());
                        o42Var.a.setAdditionalWidth(E(i));
                        o42Var.a.e(z2 ? "!" : null, z2, false);
                        o42Var.a.setPremiumBadge((z || yuc.h(i2).p()) ? false : true);
                        o42Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) o42Var.a.d());
                    o42Var.a.setAdditionalWidth(E(i));
                    o42Var.a.e(z2 ? "!" : null, z2, false);
                    o42Var.a.setPremiumBadge((z || yuc.h(i2).p()) ? false : true);
                    o42Var.b(false);
                }
                o42Var.a(5, uo6.M0(2131753932, null), lb5.f);
                o42Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) o42Var.a.d());
            o42Var.a.setAdditionalWidth(E(i));
            o42Var.a.e(z2 ? "!" : null, z2, false);
            o42Var.a.setPremiumBadge((z || yuc.h(i2).p()) ? false : true);
            o42Var.b(false);
        }
        o42Var.a(1, uo6.M0(2131752162, null), lb5.H);
        o42Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) o42Var.a.d());
        o42Var.a.setAdditionalWidth(E(i));
        o42Var.a.e(z2 ? "!" : null, z2, false);
        o42Var.a.setPremiumBadge((z || yuc.h(i2).p()) ? false : true);
        o42Var.b(false);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        y42 y42Var = this.T;
        View n42Var = i != 0 ? new n42(y42Var, context) : new o42(y42Var, context);
        n42Var.setImportantForAccessibility(1);
        n42Var.setFocusable(true);
        n42Var.setLayoutParams(new ho9(-2, -1));
        return new en9(n42Var);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
    }
}
