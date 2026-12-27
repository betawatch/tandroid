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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m42 extends no9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public j42 P;
    public int Q;
    public int R;
    public int S;
    public final /* synthetic */ t42 T;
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

    public m42(t42 t42Var, Context context) {
        this.T = t42Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.S)) {
            return this.Q;
        }
        return this.Q + (i == i2 + (-1) ? this.R : 0);
    }

    @Override // to9
    public final int b() {
        int i = this.N;
        t42 t42Var = this.T;
        return (t42Var.O2 == null && (t42Var.n1 instanceof rx1) && !t42Var.L0) ? q57.e0(t42Var.Q2).n1.size() + i : i;
    }

    @Override // to9
    public final int d(int i) {
        if (i < this.N) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // to9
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
        t42 t42Var = this.T;
        if (t42Var.L0) {
            this.N = 1;
            this.d = 0;
            int i2 = t42Var.M0;
            if (i2 == 0 || e1g.a(i2, 16)) {
                int i3 = this.N;
                this.N = i3 + 1;
                this.n = i3;
            }
            int i4 = this.T.M0;
            if (i4 == 0 || e1g.a(i4, TLObject.FLAG_13)) {
                int i5 = this.N;
                this.N = i5 + 1;
                this.J = i5;
            }
            int i6 = this.T.M0;
            if (i6 == 0 || e1g.a(i6, TLObject.FLAG_14)) {
                int i7 = this.N;
                this.N = i7 + 1;
                this.K = i7;
            }
            int i8 = this.T.M0;
            if (i8 == 0 || e1g.a(i8, 8)) {
                int i9 = this.N;
                this.N = i9 + 1;
                this.s = i9;
            }
            int i10 = this.T.M0;
            if (i10 == 0 || e1g.a(i10, 64)) {
                int i11 = this.N;
                this.N = i11 + 1;
                this.I = i11;
            }
            int i12 = this.T.M0;
            if (i12 == 0 || e1g.a(i12, 32768)) {
                int i13 = this.N;
                this.N = i13 + 1;
                this.L = i13;
            }
        } else {
            e eVar = t42Var.n1;
            if (!(eVar instanceof rx1)) {
                this.d = 0;
                this.N = 2;
                this.n = 1;
                if (t42Var.a1) {
                    this.N = 3;
                    this.s = 2;
                }
            } else if (t42Var.O2 != null) {
                int i14 = t42Var.N2;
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
                TLRPC.User j = ((rx1) eVar).j();
                e eVar2 = this.T.n1;
                TLRPC.Chat chat = eVar2 instanceof rx1 ? ((rx1) eVar2).e : null;
                boolean z = j != null && ((rx1) eVar2).getMessagesController().Q1(j.id) > 0;
                int i16 = this.N;
                this.d = i16;
                this.N = i16 + 2;
                this.n = i16 + 1;
                if (kq7.w1(this.T.Q2).r4.D0.f && ((rx1) this.T.n1).k4 == 0 && t42.z0(j)) {
                    int i17 = this.N;
                    this.N = i17 + 1;
                    this.r = i17;
                }
                t42 t42Var2 = this.T;
                if (t42Var2.X2) {
                    int i18 = this.N;
                    this.N = i18 + 1;
                    this.I = i18;
                    kq7.w1(t42Var2.Q2);
                    boolean z2 = a41.a;
                    int i19 = this.N;
                    this.N = i19 + 1;
                    this.M = i19;
                }
                t42 t42Var3 = this.T;
                if (t42Var3.V2) {
                    int i20 = this.N;
                    this.N = i20 + 1;
                    this.w = i20;
                }
                if (t42Var3.X2) {
                    int i21 = this.N;
                    this.N = i21 + 1;
                    this.y = i21;
                }
                int i22 = this.N;
                int i23 = i22 + 1;
                this.N = i23;
                this.s = i22;
                if (t42Var3.W2) {
                    this.N = i22 + 2;
                    this.x = i23;
                }
                e eVar3 = t42Var3.n1;
                if ((eVar3 instanceof rx1) && ((rx1) eVar3).k4 == 0 && j != null && !z && !j.bot && !pi9.f(t42Var3.Q2).b.isEmpty()) {
                    int i24 = this.N;
                    this.N = i24 + 1;
                    this.H = i24;
                }
                t42 t42Var4 = this.T;
                if ((t42Var4.S2 || t42Var4.T2) && !z && (chat == null || !yg2.p0(chat))) {
                    e eVar4 = this.T.n1;
                    if ((eVar4 instanceof rx1) && !((rx1) eVar4).f8() && !((rx1) this.T.n1).B()) {
                        rx1 rx1Var = (rx1) this.T.n1;
                        if (rx1Var.k4 != 5) {
                            this.e = this.N;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = q57.e0(this.T.Q2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = rx1Var.e;
                                    if (tLObject == null) {
                                        tLObject = rx1Var.j();
                                    }
                                    if (q57.w(tL_attachMenuBot2, tLObject)) {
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
    
        if (te.b(r13, android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0277, code lost:
    
        if (te.b(r13, "android.permission.READ_CONTACTS") == 0) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x034c  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.T.Q2;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        SparseIntArray sparseIntArray = this.O;
        if (i3 != 0) {
            if (i3 != 1) {
                return;
            }
            i42 i42Var = (i42) view;
            i42Var.a.getClass();
            int i4 = this.e;
            if (i >= i4 && i < this.f) {
                int i5 = i - i4;
                i42Var.setTag(Integer.valueOf(i5));
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.h.get(i5);
                TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(tL_attachMenuBot.bot_id));
                if (b2 != null) {
                    ib5 ib5Var = i42Var.a;
                    ib5Var.getClass();
                    ib5Var.H = null;
                    ib5Var.I = tL_attachMenuBot;
                    ib5Var.S = 0;
                    ib5Var.T = 0L;
                    ib5Var.a.setText(tL_attachMenuBot.short_name);
                    ib5Var.c.setRoundRadius(0);
                    ib5Var.c.u(an.M(24.0f), an.M(24.0f));
                    ib5Var.c.setLayoutParams(tzg.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    ib5Var.Q = true;
                    ib5Var.b(false);
                    ib5Var.a();
                    ib5Var.invalidate();
                    i42Var.b = b2;
                    i42Var.c = tL_attachMenuBot;
                    i42Var.a.f(false, false);
                    i42Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) i42Var.a.d());
                i42Var.a.setAdditionalWidth(E(i5 + this.e));
                i42Var.a(false);
                return;
            }
            int i6 = i - this.N;
            i42Var.setTag(Integer.valueOf(i6));
            TLRPC.User b22 = kq7.w1(i2).b2(Long.valueOf(((t9c) q57.e0(i2).n1.get(i6)).peer.user_id));
            if (b22 != null) {
                ib5 ib5Var2 = i42Var.a;
                ib5Var2.H = null;
                ib5Var2.I = null;
                ib5Var2.S = 0;
                ib5Var2.T = 0L;
                ib5Var2.a.setText(b03.m(0, b22.first_name, b22.last_name));
                je0 je0Var = ib5Var2.e0;
                if (je0Var == null) {
                    je0Var = new je0((krd) null);
                    ib5Var2.e0 = je0Var;
                }
                je0Var.q(b22);
                ib5Var2.c.g(b22, ib5Var2.e0);
                ib5Var2.c.u(-1, -1);
                ib5Var2.c.setRoundRadius(an.M(11.33f));
                ib5Var2.c.setLayoutParams(tzg.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                ib5Var2.c.setColorFilter(null);
                ib5Var2.Q = false;
                ib5Var2.invalidate();
                i42Var.b = b22;
                i42Var.c = null;
                i42Var.a.f(false, false);
                i42Var.invalidate();
            }
            sparseIntArray.put(this.N + i6, (int) i42Var.a.d());
            i42Var.a.setAdditionalWidth(E(i6 + this.N));
            i42Var.a(false);
            return;
        }
        j42 j42Var = (j42) view;
        j42Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                j42Var.a(17, qo6.M0(2131742638, null), hb5.S);
                j42Var.setTag(17);
            } else if (i == this.n) {
                j42Var.a(4, qo6.M0(2131752164, null), hb5.y);
                j42Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.I) {
                j42Var.a(6, qo6.M0(2131752144, null), hb5.I);
                j42Var.setTag(6);
            } else if (i == this.s) {
                j42Var.a(3, qo6.M0(2131753905, null), hb5.M);
                j42Var.setTag(3);
            } else if (i == this.w) {
                j42Var.a(9, qo6.M0(2131746749, null), hb5.N);
                j42Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.H) {
                        j42Var.a(11, qo6.M0(2131753895, null), hb5.P);
                        j42Var.setTag(11);
                    } else if (i == this.x) {
                        j42Var.a(12, qo6.M0(2131743556, null), hb5.w);
                        j42Var.setTag(12);
                    } else if (i == this.J) {
                        j42Var.a(13, qo6.M0(2131752132, null), hb5.J);
                        j42Var.setTag(13);
                    } else if (i == this.L) {
                        j42Var.a(15, qo6.M0(2131752150, null), hb5.Q);
                        j42Var.setTag(15);
                    } else if (i == this.K) {
                        j42Var.a(14, qo6.M0(2131752163, null), hb5.K);
                        j42Var.setTag(14);
                    } else if (i == this.M) {
                        j42Var.a(16, qo6.M0(2131753936, null), hb5.R);
                        j42Var.setTag(16);
                        z = !kq7.w1(i2).s5();
                        z2 = false;
                        sparseIntArray.put(i, (int) j42Var.a.d());
                        j42Var.a.setAdditionalWidth(E(i));
                        j42Var.a.e(z2 ? "!" : null, z2, false);
                        j42Var.a.setPremiumBadge((z || mfe.h(i2).p()) ? false : true);
                        j42Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) j42Var.a.d());
                    j42Var.a.setAdditionalWidth(E(i));
                    j42Var.a.e(z2 ? "!" : null, z2, false);
                    j42Var.a.setPremiumBadge((z || mfe.h(i2).p()) ? false : true);
                    j42Var.b(false);
                }
                j42Var.a(5, qo6.M0(2131753932, null), hb5.f);
                j42Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) j42Var.a.d());
            j42Var.a.setAdditionalWidth(E(i));
            j42Var.a.e(z2 ? "!" : null, z2, false);
            j42Var.a.setPremiumBadge((z || mfe.h(i2).p()) ? false : true);
            j42Var.b(false);
        }
        j42Var.a(1, qo6.M0(2131752162, null), hb5.H);
        j42Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) j42Var.a.d());
        j42Var.a.setAdditionalWidth(E(i));
        j42Var.a.e(z2 ? "!" : null, z2, false);
        j42Var.a.setPremiumBadge((z || mfe.h(i2).p()) ? false : true);
        j42Var.b(false);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        t42 t42Var = this.T;
        View i42Var = i != 0 ? new i42(t42Var, context) : new j42(t42Var, context);
        i42Var.setImportantForAccessibility(1);
        i42Var.setFocusable(true);
        i42Var.setLayoutParams(new bp9(-2, -1));
        return new yn9(i42Var);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
    }
}
