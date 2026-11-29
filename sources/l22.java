// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l22 extends t99 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public final /* synthetic */ o22 L;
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

    public l22(o22 o22Var, Context context) {
        this.L = o22Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override // aa9
    public final int b() {
        int i = this.K;
        o22 o22Var = this.L;
        return (o22Var.E3 == null && (o22Var.Z1 instanceof zv1) && !o22Var.B1) ? iu6.d0(o22Var.G3).k1.size() + i : i;
    }

    @Override // aa9
    public final int d(int i) {
        if (i < this.K) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // aa9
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
        o22 o22Var = this.L;
        if (o22Var.B1) {
            this.K = 1;
            this.d = 0;
            int i2 = o22Var.C1;
            if (i2 == 0 || nwd.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.L.C1;
            if (i4 == 0 || nwd.a(i4, TLObject.FLAG_13)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.L.C1;
            if (i6 == 0 || nwd.a(i6, TLObject.FLAG_14)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.L.C1;
            if (i8 == 0 || nwd.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.L.C1;
            if (i10 == 0 || nwd.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.L.C1;
            if (i12 == 0 || nwd.a(i12, 32768)) {
                int i13 = this.K;
                this.K = i13 + 1;
                this.I = i13;
            }
        } else {
            e eVar = o22Var.Z1;
            if (!(eVar instanceof zv1)) {
                this.d = 0;
                this.K = 2;
                this.n = 1;
                if (o22Var.Q1) {
                    this.K = 3;
                    this.s = 2;
                }
            } else if (o22Var.E3 != null) {
                int i14 = o22Var.D3;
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
                e eVar2 = this.L.Z1;
                TLRPC.Chat chat = eVar2 instanceof zv1 ? ((zv1) eVar2).e : null;
                boolean z = i16 != null && ((zv1) eVar2).getMessagesController().N1(i16.id) > 0;
                int i17 = this.K;
                this.d = i17;
                this.K = i17 + 2;
                this.n = i17 + 1;
                if (ye7.t1(this.L.G3).m4.v0.f && ((zv1) this.L.Z1).g4 == 0 && o22.c1(i16)) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.r = i18;
                }
                o22 o22Var2 = this.L;
                if (o22Var2.N3) {
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.F = i19;
                    ye7.t1(o22Var2.G3);
                    boolean z2 = f21.a;
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.J = i20;
                }
                o22 o22Var3 = this.L;
                if (o22Var3.L3) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.w = i21;
                }
                if (o22Var3.N3) {
                    int i22 = this.K;
                    this.K = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.K;
                int i24 = i23 + 1;
                this.K = i24;
                this.s = i23;
                if (o22Var3.M3) {
                    this.K = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = o22Var3.Z1;
                if ((eVar3 instanceof zv1) && ((zv1) eVar3).g4 == 0 && i16 != null && !z && !i16.bot && !q39.f(o22Var3.G3).b.isEmpty()) {
                    int i25 = this.K;
                    this.K = i25 + 1;
                    this.E = i25;
                }
                o22 o22Var4 = this.L;
                if ((o22Var4.I3 || o22Var4.J3) && !z && (chat == null || !de2.p0(chat))) {
                    e eVar4 = this.L.Z1;
                    if ((eVar4 instanceof zv1) && !((zv1) eVar4).X7() && !((zv1) this.L.Z1).x()) {
                        zv1 zv1Var = (zv1) this.L.Z1;
                        if (zv1Var.g4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = iu6.d0(this.L.G3).b.bots;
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
                                    if (iu6.v(tL_attachMenuBot2, tLObject)) {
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
    
        if (rs.b(r9, android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0235, code lost:
    
        if (rs.b(r9, "android.permission.READ_CONTACTS") == 0) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02f7  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.L.G3;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        boolean z4 = false;
        if (i3 != 0) {
            if (i3 == 1) {
                h22 h22Var = (h22) view;
                h22Var.a.getClass();
                int i4 = this.e;
                if (i >= i4 && i < this.f) {
                    int i5 = i - i4;
                    h22Var.setTag(Integer.valueOf(i5));
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.h.get(i5);
                    TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(tL_attachMenuBot.bot_id));
                    if (Y1 != null) {
                        n15 n15Var = h22Var.a;
                        n15Var.getClass();
                        n15Var.E = null;
                        n15Var.F = tL_attachMenuBot;
                        n15Var.P = 0;
                        n15Var.Q = 0L;
                        n15Var.a.setText(tL_attachMenuBot.short_name);
                        n15Var.c.setRoundRadius(0);
                        n15Var.c.u(hm.L(24.0f), hm.L(24.0f));
                        n15Var.c.setLayoutParams(dve.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                        n15Var.N = true;
                        n15Var.b(false);
                        n15Var.a();
                        n15Var.invalidate();
                        h22Var.b = Y1;
                        h22Var.c = tL_attachMenuBot;
                        h22Var.a.f(false, false);
                        h22Var.invalidate();
                        return;
                    }
                    return;
                }
                int i6 = i - this.K;
                h22Var.setTag(Integer.valueOf(i6));
                TLRPC.User Y12 = ye7.t1(i2).Y1(Long.valueOf(((TLRPC.TL_topPeer) iu6.d0(i2).k1.get(i6)).peer.user_id));
                if (Y12 == null) {
                    return;
                }
                n15 n15Var2 = h22Var.a;
                n15Var2.E = null;
                n15Var2.F = null;
                n15Var2.P = 0;
                n15Var2.Q = 0L;
                n15Var2.a.setText(rw2.m(0, Y12.first_name, Y12.last_name));
                rc0 rc0Var = n15Var2.V;
                if (rc0Var == null) {
                    rc0Var = new rc0((wqb) null);
                    n15Var2.V = rc0Var;
                }
                rc0Var.q(Y12);
                n15Var2.c.g(Y12, n15Var2.V);
                n15Var2.c.u(-1, -1);
                n15Var2.c.setRoundRadius(hm.L(11.33f));
                n15Var2.c.setLayoutParams(dve.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                n15Var2.c.setColorFilter(null);
                n15Var2.N = false;
                n15Var2.invalidate();
                h22Var.b = Y12;
                h22Var.c = null;
                h22Var.a.f(false, false);
                h22Var.invalidate();
                return;
            }
            return;
        }
        i22 i22Var = (i22) view;
        i22Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                i22Var.a(17, nd6.M0(2131742813, null), m15.P);
                i22Var.setTag(17);
            } else if (i == this.n) {
                i22Var.a(4, nd6.M0(2131752173, null), m15.y);
                i22Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.F) {
                i22Var.a(6, nd6.M0(2131752153, null), m15.F);
                i22Var.setTag(6);
            } else if (i == this.s) {
                i22Var.a(3, nd6.M0(2131753913, null), m15.J);
                i22Var.setTag(3);
            } else if (i == this.w) {
                i22Var.a(9, nd6.M0(2131746880, null), m15.K);
                i22Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.E) {
                        i22Var.a(11, nd6.M0(2131753903, null), m15.M);
                        i22Var.setTag(11);
                    } else if (i == this.x) {
                        i22Var.a(12, nd6.M0(2131743730, null), m15.w);
                        i22Var.setTag(12);
                    } else if (i == this.G) {
                        i22Var.a(13, nd6.M0(2131752142, null), m15.G);
                        i22Var.setTag(13);
                    } else if (i == this.I) {
                        i22Var.a(15, nd6.M0(2131752159, null), m15.N);
                        i22Var.setTag(15);
                    } else if (i == this.H) {
                        i22Var.a(14, nd6.M0(2131752172, null), m15.H);
                        i22Var.setTag(14);
                    } else if (i == this.J) {
                        i22Var.a(16, nd6.M0(2131753944, null), m15.O);
                        i22Var.setTag(16);
                        z = !ye7.t1(i2).m5();
                        z2 = false;
                        i22Var.a.e(z2 ? "!" : null, z2, false);
                        n15 n15Var3 = i22Var.a;
                        if (z && !aec.h(i2).p()) {
                            z4 = true;
                        }
                        n15Var3.setPremiumBadge(z4);
                    }
                    z2 = false;
                    z = true;
                    i22Var.a.e(z2 ? "!" : null, z2, false);
                    n15 n15Var32 = i22Var.a;
                    if (z) {
                        z4 = true;
                    }
                    n15Var32.setPremiumBadge(z4);
                }
                i22Var.a(5, nd6.M0(2131753940, null), m15.f);
                i22Var.setTag(5);
            }
            z2 = false;
            z = false;
            i22Var.a.e(z2 ? "!" : null, z2, false);
            n15 n15Var322 = i22Var.a;
            if (z) {
            }
            n15Var322.setPremiumBadge(z4);
        }
        i22Var.a(1, nd6.M0(2131752171, null), m15.E);
        i22Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        i22Var.a.e(z2 ? "!" : null, z2, false);
        n15 n15Var3222 = i22Var.a;
        if (z) {
        }
        n15Var3222.setPremiumBadge(z4);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        o22 o22Var = this.L;
        View h22Var = i != 0 ? new h22(o22Var, context) : new i22(o22Var, context);
        h22Var.setImportantForAccessibility(1);
        h22Var.setFocusable(true);
        h22Var.setLayoutParams(new ja9(-2, -1));
        return new e99(h22Var);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
    }
}
