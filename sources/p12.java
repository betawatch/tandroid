// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p12 extends k99 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public final /* synthetic */ s12 L;
    public final Context c;
    public int d;
    public int e;
    public int f;
    public final ArrayList h = new ArrayList();
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public p12(s12 s12Var, Context context) {
        this.L = s12Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override // r99
    public final int b() {
        int i = this.K;
        s12 s12Var = this.L;
        return (s12Var.E3 == null && (s12Var.Z1 instanceof cv1) && !s12Var.B1) ? ot6.d0(s12Var.G3).k1.size() + i : i;
    }

    @Override // r99
    public final int d(int i) {
        if (i < this.K) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // r99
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
        s12 s12Var = this.L;
        if (s12Var.B1) {
            this.K = 1;
            this.d = 0;
            int i2 = s12Var.C1;
            if (i2 == 0 || svd.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.L.C1;
            if (i4 == 0 || svd.a(i4, TLObject.FLAG_13)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.L.C1;
            if (i6 == 0 || svd.a(i6, TLObject.FLAG_14)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.L.C1;
            if (i8 == 0 || svd.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.L.C1;
            if (i10 == 0 || svd.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.L.C1;
            if (i12 == 0 || svd.a(i12, 32768)) {
                int i13 = this.K;
                this.K = i13 + 1;
                this.I = i13;
            }
        } else {
            e eVar = s12Var.Z1;
            if (!(eVar instanceof cv1)) {
                this.d = 0;
                this.K = 2;
                this.n = 1;
                if (s12Var.Q1) {
                    this.K = 3;
                    this.s = 2;
                }
            } else if (s12Var.E3 != null) {
                int i14 = s12Var.D3;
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
                TLRPC.User h = ((cv1) eVar).h();
                e eVar2 = this.L.Z1;
                TLRPC.Chat chat = eVar2 instanceof cv1 ? ((cv1) eVar2).e : null;
                boolean z = h != null && ((cv1) eVar2).getMessagesController().M1(h.id) > 0;
                int i16 = this.K;
                this.d = i16;
                this.K = i16 + 2;
                this.n = i16 + 1;
                if (ce7.s1(this.L.G3).l4.v0.f && ((cv1) this.L.Z1).g4 == 0 && s12.c1(h)) {
                    int i17 = this.K;
                    this.K = i17 + 1;
                    this.r = i17;
                }
                s12 s12Var2 = this.L;
                if (s12Var2.N3) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.F = i18;
                    ce7.s1(s12Var2.G3);
                    boolean z2 = g11.a;
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.J = i19;
                }
                s12 s12Var3 = this.L;
                if (s12Var3.L3) {
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.w = i20;
                }
                if (s12Var3.N3) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.y = i21;
                }
                int i22 = this.K;
                int i23 = i22 + 1;
                this.K = i23;
                this.s = i22;
                if (s12Var3.M3) {
                    this.K = i22 + 2;
                    this.x = i23;
                }
                e eVar3 = s12Var3.Z1;
                if ((eVar3 instanceof cv1) && ((cv1) eVar3).g4 == 0 && h != null && !z && !h.bot && !j39.f(s12Var3.G3).b.isEmpty()) {
                    int i24 = this.K;
                    this.K = i24 + 1;
                    this.E = i24;
                }
                s12 s12Var4 = this.L;
                if ((s12Var4.I3 || s12Var4.J3) && !z && (chat == null || !fd2.p0(chat))) {
                    e eVar4 = this.L.Z1;
                    if ((eVar4 instanceof cv1) && !((cv1) eVar4).W7() && !((cv1) this.L.Z1).y()) {
                        cv1 cv1Var = (cv1) this.L.Z1;
                        if (cv1Var.g4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = ot6.d0(this.L.G3).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = cv1Var.e;
                                    if (tLObject == null) {
                                        tLObject = cv1Var.h();
                                    }
                                    if (ot6.v(tL_attachMenuBot2, tLObject)) {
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
        super.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0237, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01f9, code lost:
    
        if (rr.b(r9, android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0235, code lost:
    
        if (rr.b(r9, "android.permission.READ_CONTACTS") == 0) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02f7  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.L.G3;
        int i3 = na9Var.f;
        View view = na9Var.a;
        boolean z4 = false;
        if (i3 != 0) {
            if (i3 == 1) {
                l12 l12Var = (l12) view;
                l12Var.a.getClass();
                int i4 = this.e;
                if (i >= i4 && i < this.f) {
                    int i5 = i - i4;
                    l12Var.setTag(Integer.valueOf(i5));
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.h.get(i5);
                    TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(tL_attachMenuBot.bot_id));
                    if (X1 != null) {
                        r05 r05Var = l12Var.a;
                        r05Var.getClass();
                        r05Var.E = null;
                        r05Var.F = tL_attachMenuBot;
                        r05Var.P = 0;
                        r05Var.Q = 0L;
                        r05Var.a.setText(tL_attachMenuBot.short_name);
                        r05Var.c.setRoundRadius(0);
                        r05Var.c.u(gl.M(24.0f), gl.M(24.0f));
                        r05Var.c.setLayoutParams(que.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                        r05Var.N = true;
                        r05Var.b(false);
                        r05Var.a();
                        r05Var.invalidate();
                        l12Var.b = X1;
                        l12Var.c = tL_attachMenuBot;
                        l12Var.a.f(false, false);
                        l12Var.invalidate();
                        return;
                    }
                    return;
                }
                int i6 = i - this.K;
                l12Var.setTag(Integer.valueOf(i6));
                TLRPC.User X12 = ce7.s1(i2).X1(Long.valueOf(((TLRPC.TL_topPeer) ot6.d0(i2).k1.get(i6)).peer.user_id));
                if (X12 == null) {
                    return;
                }
                r05 r05Var2 = l12Var.a;
                r05Var2.E = null;
                r05Var2.F = null;
                r05Var2.P = 0;
                r05Var2.Q = 0L;
                r05Var2.a.setText(uv2.m(0, X12.first_name, X12.last_name));
                rb0 rb0Var = r05Var2.V;
                if (rb0Var == null) {
                    rb0Var = new rb0((kqb) null);
                    r05Var2.V = rb0Var;
                }
                rb0Var.q(X12);
                r05Var2.c.g(X12, r05Var2.V);
                r05Var2.c.u(-1, -1);
                r05Var2.c.setRoundRadius(gl.M(11.33f));
                r05Var2.c.setLayoutParams(que.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                r05Var2.c.setColorFilter(null);
                r05Var2.N = false;
                r05Var2.invalidate();
                l12Var.b = X12;
                l12Var.c = null;
                l12Var.a.f(false, false);
                l12Var.invalidate();
                return;
            }
            return;
        }
        m12 m12Var = (m12) view;
        m12Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                m12Var.a(17, sc6.M0(2131742837, null), q05.P);
                m12Var.setTag(17);
            } else if (i == this.n) {
                m12Var.a(4, sc6.M0(2131752197, null), q05.y);
                m12Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.F) {
                m12Var.a(6, sc6.M0(2131752177, null), q05.F);
                m12Var.setTag(6);
            } else if (i == this.s) {
                m12Var.a(3, sc6.M0(2131753937, null), q05.J);
                m12Var.setTag(3);
            } else if (i == this.w) {
                m12Var.a(9, sc6.M0(2131746904, null), q05.K);
                m12Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.E) {
                        m12Var.a(11, sc6.M0(2131753927, null), q05.M);
                        m12Var.setTag(11);
                    } else if (i == this.x) {
                        m12Var.a(12, sc6.M0(2131743754, null), q05.w);
                        m12Var.setTag(12);
                    } else if (i == this.G) {
                        m12Var.a(13, sc6.M0(2131752166, null), q05.G);
                        m12Var.setTag(13);
                    } else if (i == this.I) {
                        m12Var.a(15, sc6.M0(2131752183, null), q05.N);
                        m12Var.setTag(15);
                    } else if (i == this.H) {
                        m12Var.a(14, sc6.M0(2131752196, null), q05.H);
                        m12Var.setTag(14);
                    } else if (i == this.J) {
                        m12Var.a(16, sc6.M0(2131753968, null), q05.O);
                        m12Var.setTag(16);
                        z = !ce7.s1(i2).l5();
                        z2 = false;
                        m12Var.a.e(z2 ? "!" : null, z2, false);
                        r05 r05Var3 = m12Var.a;
                        if (z && !pdc.h(i2).p()) {
                            z4 = true;
                        }
                        r05Var3.setPremiumBadge(z4);
                    }
                    z2 = false;
                    z = true;
                    m12Var.a.e(z2 ? "!" : null, z2, false);
                    r05 r05Var32 = m12Var.a;
                    if (z) {
                        z4 = true;
                    }
                    r05Var32.setPremiumBadge(z4);
                }
                m12Var.a(5, sc6.M0(2131753964, null), q05.f);
                m12Var.setTag(5);
            }
            z2 = false;
            z = false;
            m12Var.a.e(z2 ? "!" : null, z2, false);
            r05 r05Var322 = m12Var.a;
            if (z) {
            }
            r05Var322.setPremiumBadge(z4);
        }
        m12Var.a(1, sc6.M0(2131752195, null), q05.E);
        m12Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        m12Var.a.e(z2 ? "!" : null, z2, false);
        r05 r05Var3222 = m12Var.a;
        if (z) {
        }
        r05Var3222.setPremiumBadge(z4);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        s12 s12Var = this.L;
        View l12Var = i != 0 ? new l12(s12Var, context) : new m12(s12Var, context);
        l12Var.setImportantForAccessibility(1);
        l12Var.setFocusable(true);
        l12Var.setLayoutParams(new z99(-2, -1));
        return new v89(l12Var);
    }

    @Override // r99
    public final void y(na9 na9Var) {
    }
}
