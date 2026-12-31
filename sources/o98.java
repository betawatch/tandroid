// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o98 extends FrameLayout {
    public static final /* synthetic */ int u0 = 0;
    public n98 H;
    public final v98 I;
    public View J;
    public boolean K;
    public boolean L;
    public nxc M;
    public kh9 N;
    public fwc O;
    public final ArrayList P;
    public final HashMap Q;
    public final SpannableStringBuilder R;
    public final String S;
    public final String T;
    public int U;
    public int V;
    public int W;
    public final t98 a;
    public final int a0;
    public final m30 b;
    public int b0;
    public final va5 c;
    public int c0;
    public final i98 d;
    public int d0;
    public final nw3 e;
    public int e0;
    public r98 f;
    public int f0;
    public int g0;
    public int h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public long n;
    public int n0;
    public int o0;
    public final ArrayList p0;
    public final boolean q0;
    public twb r;
    public int r0;
    public gnc s;
    public l98 s0;
    public final /* synthetic */ w98 t0;
    public final j98 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o98(w98 w98Var, Context context, final int i) {
        super(context);
        fo5 fo5Var;
        wue wueVar;
        wue wueVar2;
        wue wueVar3;
        int i2;
        wue wueVar4;
        this.t0 = w98Var;
        this.e = new nw3((byte) 26);
        this.h = -1;
        this.n = 0L;
        this.r = null;
        this.s = null;
        this.O = null;
        this.P = new ArrayList();
        this.Q = new HashMap();
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        byte b = 0;
        this.j0 = 0;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.p0 = new ArrayList();
        this.q0 = i;
        c();
        Context context2 = getContext();
        wue resourceProvider = w98Var.getResourceProvider();
        en0 en0Var = w98Var.K;
        m30 m30Var = new m30(this, context2, resourceProvider, i);
        this.b = m30Var;
        m30Var.setClipToPadding(false);
        m30Var.setSections(true);
        ((ad3) m30Var.getItemAnimator()).m = false;
        getContext();
        va5 va5Var = new va5(3);
        this.c = va5Var;
        va5Var.O = new rv(this, (byte) 15);
        m30Var.i(new ys(this, (byte) 13));
        m30Var.setLayoutManager(va5Var);
        i98 i98Var = new i98(this, context, i);
        this.d = i98Var;
        m30Var.setAdapter(i98Var);
        m30Var.setOnItemClickListener(new fb9() { // from class: f98
            @Override // fb9
            public final void f(int i3, View view) {
                t98 t98Var;
                o98 o98Var;
                int i4;
                int i5;
                o98 o98Var2 = o98.this;
                w98 w98Var2 = o98Var2.t0;
                ArrayList arrayList = o98Var2.p0;
                if (view instanceof n98) {
                    n98 n98Var = (n98) view;
                    boolean z = o98Var2.q0;
                    if (o98Var2.s0 == null) {
                        cn cnVar = n98Var.c;
                        h5a[] h5aVarArr = new h5a[1];
                        float M = pm.M(330.0f);
                        Point point = pm.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(pm.M(324.0f), point.x * 0.95f);
                        if (cnVar != null) {
                            cnVar.f();
                            n98Var.c();
                            Rect rect = pm.Q;
                            rect.set(cnVar.getBounds());
                            i5 = z ? (pm.M(12.0f) + (-rect.centerY())) - min : (-(n98Var.getHeight() - rect.centerY())) - pm.M(16.0f);
                            i4 = pm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        k98 k98Var = new k98(o98Var2, w98Var2, o98Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, w98Var2.getResourceProvider(), z ? 24 : 16, n98Var.a(), n98Var, h5aVarArr);
                        k98Var.k1 = true;
                        long j = o98Var2.n;
                        k98Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        k98Var.setSaveState(3);
                        k98Var.x(cnVar, n98Var);
                        l98 l98Var = new l98(o98Var2, k98Var);
                        o98Var2.s0 = l98Var;
                        h5aVarArr[0] = l98Var;
                        l98Var.showAsDropDown(n98Var, 0, i6, (rf6.a0 ? 3 : 5) | 48);
                        h5aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = o98Var2.c0;
                boolean z2 = i;
                if (i3 == i7) {
                    o98Var2.h = -1;
                    o98Var2.n = 0L;
                    o98Var2.r = null;
                    o98Var2.s = null;
                    o98Var2.M = null;
                    o98Var2.i();
                    if (!z2) {
                        w98Var2.h.i();
                    }
                    n98 n98Var2 = o98Var2.H;
                    if (n98Var2 != null) {
                        n98Var2.b(true);
                    }
                    o98Var2.j(true);
                    o98Var2.f(true);
                    o98 o98Var3 = w98Var2.n;
                    if (o98Var3 == null || (t98Var = o98Var3.a) == null || (o98Var = w98Var2.h) == null) {
                        return;
                    }
                    t98Var.a(o98Var.h);
                    return;
                }
                int i8 = o98Var2.f0;
                if (i3 < i8 || i3 >= o98Var2.g0) {
                    return;
                }
                int i9 = i3 - i8;
                if (o98Var2.O == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    nxc nxcVar = (nxc) arrayList.get(i9);
                    if (z2) {
                        dnc dncVar = nxcVar.peer_color;
                        if (!(dncVar instanceof gnc)) {
                            return;
                        }
                        o98Var2.n = 0L;
                        o98Var2.h = -1;
                        o98Var2.M = null;
                        o98Var2.r = null;
                        o98Var2.s = (gnc) dncVar;
                    } else {
                        o98Var2.n = 0L;
                        o98Var2.h = -1;
                        o98Var2.M = null;
                        o98Var2.r = gg7.q0(nxcVar);
                        o98Var2.s = null;
                    }
                    o98Var2.j(true);
                    o98Var2.i();
                    o98Var2.f(true);
                    n98 n98Var3 = o98Var2.H;
                    if (n98Var3 != null) {
                        n98Var3.b(true);
                        return;
                    }
                    return;
                }
                if (o98Var2.N == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                nxc nxcVar2 = (nxc) arrayList.get(i9);
                if (z2) {
                    dnc dncVar2 = nxcVar2.peer_color;
                    if (!(dncVar2 instanceof gnc)) {
                        return;
                    }
                    o98Var2.n = 0L;
                    o98Var2.h = -1;
                    o98Var2.r = null;
                    o98Var2.s = (gnc) dncVar2;
                } else {
                    o98Var2.n = 0L;
                    o98Var2.h = -1;
                    o98Var2.r = gg7.q0(nxcVar2);
                    o98Var2.s = null;
                }
                o98Var2.M = nxcVar2;
                o98Var2.j(true);
                o98Var2.i();
                o98Var2.f(true);
                n98 n98Var4 = o98Var2.H;
                if (n98Var4 != null) {
                    n98Var4.b(true);
                }
            }
        });
        m30Var.l(new da1(this, i));
        addView(m30Var, g2i.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new fn2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = rf6.M0(w98Var.a ? 2131752368 : 2131743168, null);
        this.S = M0;
        this.R = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.T = rf6.M0(2131743167, null);
        f(false);
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        m30Var.setItemAnimator(ad3Var);
        View view = new View(getContext());
        this.x = view;
        ln0 ln0Var = new ln0(en0Var.c(view, null, false));
        ln0Var.b(-pm.M(24.0f), true);
        ln0Var.K = ws7.w3;
        view.setBackground(ln0Var);
        addView(view, g2i.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) w98Var).currentAccount;
            wueVar4 = ((e) w98Var).resourceProvider;
            this.a = new t98(i2, 0L, wueVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            ln0 ln0Var2 = new ln0(en0Var.c(view2, null, false));
            ln0Var2.b(-pm.M(16.0f), false);
            view2.setBackground(ln0Var2);
            addView(view2, g2i.e(-1, 16, 55));
            Context context4 = getContext();
            fo5Var = ((e) w98Var).parentLayout;
            wueVar = ((e) w98Var).resourceProvider;
            j98 j98Var = new j98(context4, fo5Var, 3, 0L, wueVar);
            this.w = j98Var;
            j98Var.setImportantForAccessibility(4);
            j98Var.y = w98Var;
            j98Var.setClipToOutline(true);
            float M = pm.M(16.0f);
            jk jkVar = yqf.a;
            j98Var.setOutlineProvider(new wqf(0, M));
            addView(j98Var, g2i.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        wueVar2 = ((e) w98Var).resourceProvider;
        v98 v98Var = new v98(context5, wueVar2);
        this.I = v98Var;
        cn0 c = w98Var.I.c(v98Var, null, false);
        wueVar3 = ((e) w98Var).resourceProvider;
        hn0 hn0Var = new hn0(wueVar3);
        hn0Var.e = new fz((byte) 22);
        hn0Var.f(0, 0);
        hn0Var.e(0, 0);
        hn0Var.d(0, 0);
        c.q(hn0Var);
        c.s(pm.M(18.0f));
        c.V.e = true;
        v98Var.L = c;
        v98Var.K = c;
        v98Var.J = new g98(this, b);
        v98Var.setVisibility(4);
        addView(v98Var, g2i.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, g2i.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0107 A[RETURN] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        w98 w98Var = this.t0;
        boolean z = w98Var.a;
        boolean z2 = this.q0;
        if (!z) {
            s8d f = w98Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof gnc ? -1 : iif.f(f));
                    ?? r2 = this.n == iif.g(f);
                    dnc dncVar = f.color;
                    gnc gncVar = dncVar instanceof gnc ? (gnc) dncVar : null;
                    gnc gncVar2 = this.s;
                    ?? r11 = gncVar == gncVar2 || (gncVar != null ? !(gncVar2 == null || gncVar.collectible_id != gncVar2.collectible_id) : gncVar2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof twb ? -1 : iif.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof twb ? 0L : iif.m(f));
                    rwb rwbVar = f.emoji_status;
                    boolean M0 = w98.M0(rwbVar instanceof twb ? (twb) rwbVar : null, this.r);
                    if (r12 == false || r22 == false || !M0) {
                    }
                }
            }
            return false;
        }
        iqb O0 = w98Var.getMessagesController().O0(0L);
        if (O0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == gd2.F(O0) && this.n == gd2.G(O0)) {
                    dnc dncVar2 = O0.color;
                    gnc gncVar3 = dncVar2 instanceof gnc ? (gnc) dncVar2 : null;
                    gnc gncVar4 = this.s;
                    if (gncVar3 == gncVar4 || (gncVar3 != null ? !(gncVar4 == null || gncVar3.collectible_id != gncVar4.collectible_id) : gncVar4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (O0.emoji_status instanceof twb ? -1 : gd2.I(O0))) {
                long j = this.n;
                rwb rwbVar2 = O0.emoji_status;
                if (!(rwbVar2 instanceof twb)) {
                    dnc dncVar3 = O0.profile_color;
                    if ((dncVar3 instanceof fnc) && (dncVar3.flags & 2) != 0) {
                        r3 = dncVar3.background_emoji_id;
                    }
                }
                if (j != r3 || !w98.M0(rwbVar2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        m30 m30Var = this.b;
        if (m30Var != null) {
            for (int i = 0; i < m30Var.getChildCount(); i++) {
                if (m30Var.getChildAt(i) instanceof zm4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c() {
        gnc gncVar;
        twb twbVar;
        twb twbVar2 = null;
        boolean z = this.q0;
        w98 w98Var = this.t0;
        if (z) {
            s8d f = w98Var.getUserConfig().f();
            this.h = iif.f(f);
            this.n = iif.g(f);
            this.r = null;
            if (f != null) {
                dnc dncVar = f.color;
                if (dncVar instanceof gnc) {
                    gncVar = (gnc) dncVar;
                    this.s = gncVar;
                }
            }
            gncVar = null;
            this.s = gncVar;
        } else {
            s8d f2 = w98Var.getUserConfig().f();
            this.h = iif.n(f2);
            this.n = iif.o(f2);
            if (f2 != null) {
                rwb rwbVar = f2.emoji_status;
                if (rwbVar instanceof twb) {
                    twbVar = (twb) rwbVar;
                    this.r = twbVar;
                    this.s = null;
                    twb twbVar3 = twbVar;
                    gncVar = null;
                    twbVar2 = twbVar3;
                }
            }
            twbVar = null;
            this.r = twbVar;
            this.s = null;
            twb twbVar32 = twbVar;
            gncVar = null;
            twbVar2 = twbVar32;
        }
        if (twbVar2 == null && gncVar == null) {
            return;
        }
        this.h = -1;
        this.n = 0L;
    }

    public final void d() {
        k();
        this.d.f();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.I || this.L) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public final void e() {
        int i;
        boolean z = this.L;
        m30 m30Var = this.b;
        if (z) {
            m30Var.I0();
        }
        d();
        if (!z || (i = this.l0) < 0) {
            return;
        }
        this.c.g1(i, this.t0.f);
        m30Var.post(new g98(this, (byte) 1));
    }

    public final void f(boolean z) {
        nxc nxcVar = this.M;
        w98 w98Var = this.t0;
        nw3 nw3Var = this.e;
        if (nxcVar != null) {
            wk c = roe.c(nxcVar, xk.a);
            if (nxcVar.resale_ton_only) {
                nw3Var.b = n2b.B1(n2b.e1(rf6.a0(null, null, 2131745674, roe.c(nxcVar, xk.b).d()), true), true);
                nw3Var.c = n2b.c1(rf6.H(',', "ResellGiftBuyEq", (int) c.a()));
            } else {
                nw3Var.b = n2b.c1(rf6.H(',', "ResellGiftBuy", (int) c.a()));
                nw3Var.c = null;
            }
        } else {
            nw3Var.b = (w98Var.getUserConfig().p() || w98Var.a) ? this.r != null ? this.T : this.S : this.R;
            nw3Var.c = null;
        }
        if (w98Var.N0() == this) {
            w98Var.V = this;
            w98Var.U.i((CharSequence) nw3Var.b, z, true);
            w98Var.U.g((SpannableStringBuilder) nw3Var.c, z);
        }
    }

    public final void g() {
        k61 k61Var = this.t0.U;
        if (k61Var != null) {
            k61Var.updateColors();
        }
        j98 j98Var = this.w;
        if (j98Var != null) {
            j98Var.invalidate();
        }
        j(true);
        pm.e0(this.b, new i87(this, (byte) 11));
        v98 v98Var = this.I;
        if (v98Var != null) {
            l(v98Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.t0.f;
        View view = this.x;
        v98 v98Var = this.I;
        if (v98Var == null || (i = this.l0) < 0) {
            this.K = false;
            this.L = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (v98Var != null) {
                v98Var.setVisibility(4);
                boolean z = this.K;
                if (v98Var.M != z) {
                    v98Var.M = z;
                    v98Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        va5 va5Var = this.c;
        this.J = va5Var.m(i);
        m30 m30Var = this.b;
        int paddingTop = m30Var.getPaddingTop() + i2;
        int K0 = va5Var.K0();
        View view2 = this.J;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.L = z2;
            this.K = !z2;
            v98Var.setVisibility(0);
            v98Var.setTranslationY((Math.max(this.J.getTop(), paddingTop) + m30Var.getTop()) - v98Var.getTop());
        } else if (K0 == -1 || K0 <= this.l0) {
            this.L = false;
            this.K = false;
            v98Var.setVisibility(0);
            v98Var.setTranslationY((pm.M(1.0f) + getHeight()) - v98Var.getTop());
        } else {
            this.L = true;
            this.K = false;
            v98Var.setVisibility(0);
            v98Var.setTranslationY((m30Var.getTop() + paddingTop) - v98Var.getTop());
        }
        boolean z3 = this.K;
        if (v98Var.M != z3) {
            v98Var.M = z3;
            v98Var.invalidate();
        }
        view.setTranslationY(this.L ? pm.M(36.0f) + i2 : 0.0f);
        m30Var.invalidate();
        invalidate();
    }

    public final void i() {
        z77 messageObject;
        j98 j98Var = this.w;
        if (j98Var != null) {
            hc2[] cells = j98Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                hc2 hc2Var = cells[i];
                if (hc2Var != null && (messageObject = hc2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    r98 r98Var = this.f;
                    if (r98Var != null) {
                        messageObject.e1 = r98Var.getColorId();
                    }
                    messageObject.f1 = this.n;
                    messageObject.g1 = this.s;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
        }
    }

    public final void j(boolean z) {
        gnc gncVar;
        gnc gncVar2;
        w98 w98Var;
        a98 a98Var;
        int i;
        r98 r98Var = this.f;
        if (r98Var != null) {
            r98Var.a(this.h, z);
        }
        t98 t98Var = this.a;
        if (t98Var != null) {
            twb twbVar = this.r;
            if (twbVar != null) {
                t98Var.e(twbVar.document_id, true, z);
                t98Var.c(wf7.a(this.r), z);
                t98Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (nth.z()) {
                    t98Var.e(0L, false, z);
                } else {
                    s8d b2 = gg7.w1(zhf.w0).b2(0L);
                    t98Var.e(b2 != null ? nth.f(b2.emoji_status) : 0L, nth.z(), z);
                }
                t98Var.b(this.h, z);
                t98Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.q0;
        if (!z2 && (a98Var = (w98Var = this.t0).e) != null) {
            twb twbVar2 = this.r;
            if (twbVar2 != null) {
                a98Var.c(wf7.a(twbVar2), z);
            } else {
                i = ((e) w98Var).currentAccount;
                a98Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.c0;
            k();
            int i3 = this.c0;
            i98 i98Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    i98Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                i98Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            m30 m30Var = this.b;
            if (i4 >= m30Var.getChildCount()) {
                return;
            }
            View childAt = m30Var.getChildAt(i4);
            if (childAt instanceof e98) {
                e98 e98Var = (e98) childAt;
                twb twbVar3 = this.r;
                e98Var.b((twbVar3 != null && twbVar3.collectible_id == e98Var.getGiftId()) || ((gncVar2 = this.s) != null && gncVar2.collectible_id == e98Var.getGiftId()), true);
            } else if (childAt instanceof x15) {
                x15 x15Var = (x15) childAt;
                twb twbVar4 = this.r;
                x15Var.f((twbVar4 != null && twbVar4.collectible_id == x15Var.getGiftId()) || ((gncVar = this.s) != null && gncVar.collectible_id == x15Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        w98 w98Var = this.t0;
        c0b c0bVar = w98Var.b;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.g0 = -1;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.j0 = 0;
        ArrayList arrayList = this.p0;
        arrayList.clear();
        this.U = 0;
        byte b = 1;
        this.W = 1;
        int i3 = 3;
        this.o0 = 3;
        this.V = 2;
        boolean z = this.q0;
        if (z || (this.h < 0 && this.r == null && this.s == null)) {
            i = 3;
        } else {
            this.c0 = 3;
            i = 5;
            this.o0 = 5;
            this.d0 = 4;
        }
        c0b c0bVar2 = z ? w98Var.c : c0bVar;
        if ((!z || z) && c0bVar2 != null) {
            ArrayList arrayList2 = c0bVar2.l;
            this.o0 = i + 1;
            this.l0 = i;
            if (this.O == null) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    fwc fwcVar = ((etc) arrayList2.get(i4)).gift;
                    if (fwcVar instanceof nxc) {
                        arrayList.add((nxc) fwcVar);
                    }
                }
                int i5 = this.o0;
                this.f0 = i5;
                this.o0 = arrayList.size() + i5;
                int size = arrayList.size() + this.j0;
                this.j0 = size;
                int i6 = this.o0;
                this.g0 = i6;
                if (c0bVar.i || !c0bVar.j) {
                    this.h0 = i6;
                    int i7 = 3 - (size % 3);
                    if (size <= 0) {
                        i3 = 9;
                    } else if (i7 > 0) {
                        i3 = i7;
                    }
                    int i8 = i6 + i3;
                    this.o0 = i8;
                    this.j0 = size + i3;
                    this.i0 = i8;
                } else if (arrayList.isEmpty()) {
                    int i9 = this.o0;
                    this.n0 = i9;
                    this.o0 = i9 + 2;
                    this.m0 = i9 + 1;
                }
                if (b()) {
                    c0bVar2.a();
                }
            } else if (this.N != null) {
                i2 = ((e) w98Var).currentAccount;
                long e = zhf.h(i2).e();
                for (int i10 = 0; i10 < this.N.e.size(); i10++) {
                    nxc nxcVar = (nxc) this.N.e.get(i10);
                    if (nth.n(nxcVar.owner_id) != e && nth.n(nxcVar.host_id) != e) {
                        arrayList.add(nxcVar);
                    }
                }
                int i11 = this.o0;
                this.f0 = i11;
                this.o0 = arrayList.size() + i11;
                int size2 = arrayList.size() + this.j0;
                this.j0 = size2;
                int i12 = this.o0;
                this.g0 = i12;
                kh9 kh9Var = this.N;
                if (kh9Var.A || !kh9Var.B) {
                    this.h0 = i12;
                    int i13 = 3 - (size2 % 3);
                    if (size2 <= 0) {
                        i3 = 9;
                    } else if (i13 > 0) {
                        i3 = i13;
                    }
                    int i14 = i12 + i3;
                    this.o0 = i14;
                    this.j0 = size2 + i3;
                    this.i0 = i14;
                }
                if (b()) {
                    this.N.r(false);
                }
            }
            int i15 = this.o0;
            i = i15 + 1;
            this.o0 = i;
            this.k0 = i15;
        }
        this.o0 = i + 1;
        this.b0 = i;
        v98 v98Var = this.I;
        if (v98Var != null) {
            v98Var.post(new g98(this, b));
        }
    }

    public final void l(v98 v98Var) {
        int i = ave.X5;
        w98 w98Var = this.t0;
        int themedColor = w98Var.getThemedColor(i);
        w98Var.getThemedColor(ave.U6);
        int themedColor2 = w98Var.getThemedColor(ave.t6);
        int themedColor3 = w98Var.getThemedColor(ave.A6);
        v98Var.w.setColor(themedColor);
        v98Var.y = ave.q1(0.06f, themedColor3);
        v98Var.H = themedColor2;
        v98Var.I = themedColor3;
        u98 u98Var = v98Var.a;
        for (int i2 = 0; i2 < u98Var.getChildCount(); i2++) {
            View childAt = u98Var.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(U == v98Var.d ? v98Var.I : v98Var.H);
                childAt.invalidate();
            }
        }
        u98Var.invalidate();
        v98Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.q0;
        View view = this.x;
        m30 m30Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            j98 j98Var = this.w;
            this.r0 = a.getCurrentActionBarHeight() + j98Var.getMeasuredHeight() + pm.m;
            ((ViewGroup.MarginLayoutParams) j98Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pm.m;
            ((ViewGroup.MarginLayoutParams) m30Var.getLayoutParams()).topMargin = this.r0 - pm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - pm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.r0 - pm.M(16.0f);
            m30Var.setPadding(m30Var.getPaddingLeft(), pm.M(16.0f), m30Var.getPaddingRight(), m30Var.getPaddingBottom());
        } else {
            this.r0 = pm.M(230.0f) + pm.m;
            ((ViewGroup.MarginLayoutParams) m30Var.getLayoutParams()).topMargin = this.r0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - pm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.r0;
        }
        super.onMeasure(i, i2);
    }
}
