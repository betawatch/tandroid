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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l42 extends on9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public i42 P;
    public int Q;
    public int R;
    public int S;
    public final /* synthetic */ s42 T;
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

    public l42(s42 s42Var, Context context) {
        this.T = s42Var;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.S)) {
            return this.Q;
        }
        return this.Q + (i == i2 + (-1) ? this.R : 0);
    }

    @Override // un9
    public final int b() {
        int i = this.N;
        s42 s42Var = this.T;
        return (s42Var.O2 == null && (s42Var.n1 instanceof qx1) && !s42Var.L0) ? c57.e0(s42Var.Q2).n1.size() + i : i;
    }

    @Override // un9
    public final int d(int i) {
        if (i < this.N) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // un9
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
        s42 s42Var = this.T;
        if (s42Var.L0) {
            this.N = 1;
            this.d = 0;
            int i2 = s42Var.M0;
            if (i2 == 0 || wzf.a(i2, 16)) {
                int i3 = this.N;
                this.N = i3 + 1;
                this.n = i3;
            }
            int i4 = this.T.M0;
            if (i4 == 0 || wzf.a(i4, TLObject.FLAG_13)) {
                int i5 = this.N;
                this.N = i5 + 1;
                this.J = i5;
            }
            int i6 = this.T.M0;
            if (i6 == 0 || wzf.a(i6, TLObject.FLAG_14)) {
                int i7 = this.N;
                this.N = i7 + 1;
                this.K = i7;
            }
            int i8 = this.T.M0;
            if (i8 == 0 || wzf.a(i8, 8)) {
                int i9 = this.N;
                this.N = i9 + 1;
                this.s = i9;
            }
            int i10 = this.T.M0;
            if (i10 == 0 || wzf.a(i10, 64)) {
                int i11 = this.N;
                this.N = i11 + 1;
                this.I = i11;
            }
            int i12 = this.T.M0;
            if (i12 == 0 || wzf.a(i12, 32768)) {
                int i13 = this.N;
                this.N = i13 + 1;
                this.L = i13;
            }
        } else {
            e eVar = s42Var.n1;
            if (!(eVar instanceof qx1)) {
                this.d = 0;
                this.N = 2;
                this.n = 1;
                if (s42Var.a1) {
                    this.N = 3;
                    this.s = 2;
                }
            } else if (s42Var.O2 != null) {
                int i14 = s42Var.N2;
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
                TLRPC.User j = ((qx1) eVar).j();
                e eVar2 = this.T.n1;
                TLRPC.Chat chat = eVar2 instanceof qx1 ? ((qx1) eVar2).e : null;
                boolean z = j != null && ((qx1) eVar2).getMessagesController().Q1(j.id) > 0;
                int i16 = this.N;
                this.d = i16;
                this.N = i16 + 2;
                this.n = i16 + 1;
                if (wp7.w1(this.T.Q2).r4.C0.f && ((qx1) this.T.n1).k4 == 0 && s42.z0(j)) {
                    int i17 = this.N;
                    this.N = i17 + 1;
                    this.r = i17;
                }
                s42 s42Var2 = this.T;
                if (s42Var2.X2) {
                    int i18 = this.N;
                    this.N = i18 + 1;
                    this.I = i18;
                    wp7.w1(s42Var2.Q2);
                    boolean z2 = z31.a;
                    int i19 = this.N;
                    this.N = i19 + 1;
                    this.M = i19;
                }
                s42 s42Var3 = this.T;
                if (s42Var3.V2) {
                    int i20 = this.N;
                    this.N = i20 + 1;
                    this.w = i20;
                }
                if (s42Var3.X2) {
                    int i21 = this.N;
                    this.N = i21 + 1;
                    this.y = i21;
                }
                int i22 = this.N;
                int i23 = i22 + 1;
                this.N = i23;
                this.s = i22;
                if (s42Var3.W2) {
                    this.N = i22 + 2;
                    this.x = i23;
                }
                e eVar3 = s42Var3.n1;
                if ((eVar3 instanceof qx1) && ((qx1) eVar3).k4 == 0 && j != null && !z && !j.bot && !qh9.f(s42Var3.Q2).b.isEmpty()) {
                    int i24 = this.N;
                    this.N = i24 + 1;
                    this.H = i24;
                }
                s42 s42Var4 = this.T;
                if ((s42Var4.S2 || s42Var4.T2) && !z && (chat == null || !xg2.p0(chat))) {
                    e eVar4 = this.T.n1;
                    if ((eVar4 instanceof qx1) && !((qx1) eVar4).f8() && !((qx1) this.T.n1).B()) {
                        qx1 qx1Var = (qx1) this.T.n1;
                        if (qx1Var.k4 != 5) {
                            this.e = this.N;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = c57.e0(this.T.Q2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = qx1Var.e;
                                    if (tLObject == null) {
                                        tLObject = qx1Var.j();
                                    }
                                    if (c57.w(tL_attachMenuBot2, tLObject)) {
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.T.Q2;
        int i3 = qo9Var.f;
        View view = qo9Var.a;
        SparseIntArray sparseIntArray = this.O;
        if (i3 != 0) {
            if (i3 != 1) {
                return;
            }
            h42 h42Var = (h42) view;
            h42Var.a.getClass();
            int i4 = this.e;
            if (i >= i4 && i < this.f) {
                int i5 = i - i4;
                h42Var.setTag(Integer.valueOf(i5));
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.h.get(i5);
                TLRPC.User b2 = wp7.w1(i2).b2(Long.valueOf(tL_attachMenuBot.bot_id));
                if (b2 != null) {
                    hb5 hb5Var = h42Var.a;
                    hb5Var.getClass();
                    hb5Var.H = null;
                    hb5Var.I = tL_attachMenuBot;
                    hb5Var.S = 0;
                    hb5Var.T = 0L;
                    hb5Var.a.setText(tL_attachMenuBot.short_name);
                    hb5Var.c.setRoundRadius(0);
                    hb5Var.c.u(an.M(24.0f), an.M(24.0f));
                    hb5Var.c.setLayoutParams(hyg.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    hb5Var.Q = true;
                    hb5Var.b(false);
                    hb5Var.a();
                    hb5Var.invalidate();
                    h42Var.b = b2;
                    h42Var.c = tL_attachMenuBot;
                    h42Var.a.f(false, false);
                    h42Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) h42Var.a.d());
                h42Var.a.setAdditionalWidth(E(i5 + this.e));
                h42Var.a(false);
                return;
            }
            int i6 = i - this.N;
            h42Var.setTag(Integer.valueOf(i6));
            TLRPC.User b22 = wp7.w1(i2).b2(Long.valueOf(((l8c) c57.e0(i2).n1.get(i6)).peer.user_id));
            if (b22 != null) {
                hb5 hb5Var2 = h42Var.a;
                hb5Var2.H = null;
                hb5Var2.I = null;
                hb5Var2.S = 0;
                hb5Var2.T = 0L;
                hb5Var2.a.setText(a03.m(0, b22.first_name, b22.last_name));
                je0 je0Var = hb5Var2.e0;
                if (je0Var == null) {
                    je0Var = new je0((bqd) null);
                    hb5Var2.e0 = je0Var;
                }
                je0Var.q(b22);
                hb5Var2.c.g(b22, hb5Var2.e0);
                hb5Var2.c.u(-1, -1);
                hb5Var2.c.setRoundRadius(an.M(11.33f));
                hb5Var2.c.setLayoutParams(hyg.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                hb5Var2.c.setColorFilter(null);
                hb5Var2.Q = false;
                hb5Var2.invalidate();
                h42Var.b = b22;
                h42Var.c = null;
                h42Var.a.f(false, false);
                h42Var.invalidate();
            }
            sparseIntArray.put(this.N + i6, (int) h42Var.a.d());
            h42Var.a.setAdditionalWidth(E(i6 + this.N));
            h42Var.a(false);
            return;
        }
        i42 i42Var = (i42) view;
        i42Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                i42Var.a(17, oo6.M0(2131742638, null), gb5.S);
                i42Var.setTag(17);
            } else if (i == this.n) {
                i42Var.a(4, oo6.M0(2131752164, null), gb5.y);
                i42Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.I) {
                i42Var.a(6, oo6.M0(2131752144, null), gb5.I);
                i42Var.setTag(6);
            } else if (i == this.s) {
                i42Var.a(3, oo6.M0(2131753905, null), gb5.M);
                i42Var.setTag(3);
            } else if (i == this.w) {
                i42Var.a(9, oo6.M0(2131746749, null), gb5.N);
                i42Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.H) {
                        i42Var.a(11, oo6.M0(2131753895, null), gb5.P);
                        i42Var.setTag(11);
                    } else if (i == this.x) {
                        i42Var.a(12, oo6.M0(2131743556, null), gb5.w);
                        i42Var.setTag(12);
                    } else if (i == this.J) {
                        i42Var.a(13, oo6.M0(2131752132, null), gb5.J);
                        i42Var.setTag(13);
                    } else if (i == this.L) {
                        i42Var.a(15, oo6.M0(2131752150, null), gb5.Q);
                        i42Var.setTag(15);
                    } else if (i == this.K) {
                        i42Var.a(14, oo6.M0(2131752163, null), gb5.K);
                        i42Var.setTag(14);
                    } else if (i == this.M) {
                        i42Var.a(16, oo6.M0(2131753936, null), gb5.R);
                        i42Var.setTag(16);
                        z = !wp7.w1(i2).s5();
                        z2 = false;
                        sparseIntArray.put(i, (int) i42Var.a.d());
                        i42Var.a.setAdditionalWidth(E(i));
                        i42Var.a.e(z2 ? "!" : null, z2, false);
                        i42Var.a.setPremiumBadge((z || aee.h(i2).p()) ? false : true);
                        i42Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) i42Var.a.d());
                    i42Var.a.setAdditionalWidth(E(i));
                    i42Var.a.e(z2 ? "!" : null, z2, false);
                    i42Var.a.setPremiumBadge((z || aee.h(i2).p()) ? false : true);
                    i42Var.b(false);
                }
                i42Var.a(5, oo6.M0(2131753932, null), gb5.f);
                i42Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) i42Var.a.d());
            i42Var.a.setAdditionalWidth(E(i));
            i42Var.a.e(z2 ? "!" : null, z2, false);
            i42Var.a.setPremiumBadge((z || aee.h(i2).p()) ? false : true);
            i42Var.b(false);
        }
        i42Var.a(1, oo6.M0(2131752162, null), gb5.H);
        i42Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) i42Var.a.d());
        i42Var.a.setAdditionalWidth(E(i));
        i42Var.a.e(z2 ? "!" : null, z2, false);
        i42Var.a.setPremiumBadge((z || aee.h(i2).p()) ? false : true);
        i42Var.b(false);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        s42 s42Var = this.T;
        View h42Var = i != 0 ? new h42(s42Var, context) : new i42(s42Var, context);
        h42Var.setImportantForAccessibility(1);
        h42Var.setFocusable(true);
        h42Var.setLayoutParams(new co9(-2, -1));
        return new zm9(h42Var);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
    }
}
