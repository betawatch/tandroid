// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p12 extends qa9 {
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

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override // xa9
    public final int b() {
        int i = this.K;
        s12 s12Var = this.L;
        return (s12Var.E3 == null && (s12Var.Z1 instanceof cv1) && !s12Var.B1) ? qu6.d0(s12Var.G3).k1.size() + i : i;
    }

    @Override // xa9
    public final int d(int i) {
        if (i < this.K) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // xa9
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
            if (i2 == 0 || uxd.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.L.C1;
            if (i4 == 0 || uxd.a(i4, TLObject.FLAG_13)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.L.C1;
            if (i6 == 0 || uxd.a(i6, TLObject.FLAG_14)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.L.C1;
            if (i8 == 0 || uxd.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.L.C1;
            if (i10 == 0 || uxd.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.L.C1;
            if (i12 == 0 || uxd.a(i12, 32768)) {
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
                TLRPC.User i16 = ((cv1) eVar).i();
                e eVar2 = this.L.Z1;
                TLRPC.Chat chat = eVar2 instanceof cv1 ? ((cv1) eVar2).e : null;
                boolean z = i16 != null && ((cv1) eVar2).getMessagesController().M1(i16.id) > 0;
                int i17 = this.K;
                this.d = i17;
                this.K = i17 + 2;
                this.n = i17 + 1;
                if (ef7.s1(this.L.G3).l4.v0.f && ((cv1) this.L.Z1).g4 == 0 && s12.c1(i16)) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.r = i18;
                }
                s12 s12Var2 = this.L;
                if (s12Var2.N3) {
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.F = i19;
                    ef7.s1(s12Var2.G3);
                    boolean z2 = g11.a;
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.J = i20;
                }
                s12 s12Var3 = this.L;
                if (s12Var3.L3) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.w = i21;
                }
                if (s12Var3.N3) {
                    int i22 = this.K;
                    this.K = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.K;
                int i24 = i23 + 1;
                this.K = i24;
                this.s = i23;
                if (s12Var3.M3) {
                    this.K = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = s12Var3.Z1;
                if ((eVar3 instanceof cv1) && ((cv1) eVar3).g4 == 0 && i16 != null && !z && !i16.bot && !p49.f(s12Var3.G3).b.isEmpty()) {
                    int i25 = this.K;
                    this.K = i25 + 1;
                    this.E = i25;
                }
                s12 s12Var4 = this.L;
                if ((s12Var4.I3 || s12Var4.J3) && !z && (chat == null || !gd2.p0(chat))) {
                    e eVar4 = this.L.Z1;
                    if ((eVar4 instanceof cv1) && !((cv1) eVar4).V7() && !((cv1) this.L.Z1).x()) {
                        cv1 cv1Var = (cv1) this.L.Z1;
                        if (cv1Var.g4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = qu6.d0(this.L.G3).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = cv1Var.e;
                                    if (tLObject == null) {
                                        tLObject = cv1Var.i();
                                    }
                                    if (qu6.v(tL_attachMenuBot2, tLObject)) {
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
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.L.G3;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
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
                    TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(tL_attachMenuBot.bot_id));
                    if (X1 != null) {
                        m15 m15Var = l12Var.a;
                        m15Var.getClass();
                        m15Var.E = null;
                        m15Var.F = tL_attachMenuBot;
                        m15Var.P = 0;
                        m15Var.Q = 0L;
                        m15Var.a.setText(tL_attachMenuBot.short_name);
                        m15Var.c.setRoundRadius(0);
                        m15Var.c.u(hl.M(24.0f), hl.M(24.0f));
                        m15Var.c.setLayoutParams(rwe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                        m15Var.N = true;
                        m15Var.b(false);
                        m15Var.a();
                        m15Var.invalidate();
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
                TLRPC.User X12 = ef7.s1(i2).X1(Long.valueOf(((TLRPC.TL_topPeer) qu6.d0(i2).k1.get(i6)).peer.user_id));
                if (X12 == null) {
                    return;
                }
                m15 m15Var2 = l12Var.a;
                m15Var2.E = null;
                m15Var2.F = null;
                m15Var2.P = 0;
                m15Var2.Q = 0L;
                m15Var2.a.setText(wv2.m(0, X12.first_name, X12.last_name));
                rb0 rb0Var = m15Var2.V;
                if (rb0Var == null) {
                    rb0Var = new rb0((trb) null);
                    m15Var2.V = rb0Var;
                }
                rb0Var.q(X12);
                m15Var2.c.g(X12, m15Var2.V);
                m15Var2.c.u(-1, -1);
                m15Var2.c.setRoundRadius(hl.M(11.33f));
                m15Var2.c.setLayoutParams(rwe.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                m15Var2.c.setColorFilter(null);
                m15Var2.N = false;
                m15Var2.invalidate();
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
                m12Var.a(17, xd6.M0(2131742837, null), l15.P);
                m12Var.setTag(17);
            } else if (i == this.n) {
                m12Var.a(4, xd6.M0(2131752197, null), l15.y);
                m12Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.F) {
                m12Var.a(6, xd6.M0(2131752177, null), l15.F);
                m12Var.setTag(6);
            } else if (i == this.s) {
                m12Var.a(3, xd6.M0(2131753937, null), l15.J);
                m12Var.setTag(3);
            } else if (i == this.w) {
                m12Var.a(9, xd6.M0(2131746904, null), l15.K);
                m12Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.E) {
                        m12Var.a(11, xd6.M0(2131753927, null), l15.M);
                        m12Var.setTag(11);
                    } else if (i == this.x) {
                        m12Var.a(12, xd6.M0(2131743754, null), l15.w);
                        m12Var.setTag(12);
                    } else if (i == this.G) {
                        m12Var.a(13, xd6.M0(2131752166, null), l15.G);
                        m12Var.setTag(13);
                    } else if (i == this.I) {
                        m12Var.a(15, xd6.M0(2131752183, null), l15.N);
                        m12Var.setTag(15);
                    } else if (i == this.H) {
                        m12Var.a(14, xd6.M0(2131752196, null), l15.H);
                        m12Var.setTag(14);
                    } else if (i == this.J) {
                        m12Var.a(16, xd6.M0(2131753968, null), l15.O);
                        m12Var.setTag(16);
                        z = !ef7.s1(i2).l5();
                        z2 = false;
                        m12Var.a.e(z2 ? "!" : null, z2, false);
                        m15 m15Var3 = m12Var.a;
                        if (z && !wec.h(i2).p()) {
                            z4 = true;
                        }
                        m15Var3.setPremiumBadge(z4);
                    }
                    z2 = false;
                    z = true;
                    m12Var.a.e(z2 ? "!" : null, z2, false);
                    m15 m15Var32 = m12Var.a;
                    if (z) {
                        z4 = true;
                    }
                    m15Var32.setPremiumBadge(z4);
                }
                m12Var.a(5, xd6.M0(2131753964, null), l15.f);
                m12Var.setTag(5);
            }
            z2 = false;
            z = false;
            m12Var.a.e(z2 ? "!" : null, z2, false);
            m15 m15Var322 = m12Var.a;
            if (z) {
            }
            m15Var322.setPremiumBadge(z4);
        }
        m12Var.a(1, xd6.M0(2131752195, null), l15.E);
        m12Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        m12Var.a.e(z2 ? "!" : null, z2, false);
        m15 m15Var3222 = m12Var.a;
        if (z) {
        }
        m15Var3222.setPremiumBadge(z4);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        s12 s12Var = this.L;
        View l12Var = i != 0 ? new l12(s12Var, context) : new m12(s12Var, context);
        l12Var.setImportantForAccessibility(1);
        l12Var.setFocusable(true);
        l12Var.setLayoutParams(new gb9(-2, -1));
        return new ba9(l12Var);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
    }
}
