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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class k88 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public j88 E;
    public final q88 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public zh9 K;
    public TL_stars.StarGift L;
    public final ArrayList M;
    public final HashMap N;
    public final SpannableStringBuilder O;
    public final String P;
    public final String Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public int V;
    public int W;
    public final p88 a;
    public int a0;
    public final a88 b;
    public int b0;
    public final r85 c;
    public int c0;
    public final d88 d;
    public int d0;
    public final jl4 e;
    public int e0;
    public n88 f;
    public int f0;
    public int g0;
    public int h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public final ArrayList m0;
    public long n;
    public final boolean n0;
    public int o0;
    public h88 p0;
    public final /* synthetic */ r88 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final f88 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k88(r88 r88Var, Context context, final int i) {
        super(context);
        wn5 wn5Var;
        atb atbVar;
        atb atbVar2;
        atb atbVar3;
        int i2;
        atb atbVar4;
        this.q0 = r88Var;
        Object[] objArr = 0;
        this.e = new jl4((byte) 15, false);
        this.h = -1;
        this.n = 0L;
        this.r = null;
        this.s = null;
        this.L = null;
        this.M = new ArrayList();
        this.N = new HashMap();
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = 0;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.m0 = new ArrayList();
        this.n0 = i;
        c();
        Context context2 = getContext();
        atb resourceProvider = r88Var.getResourceProvider();
        wl0 wl0Var = r88Var.H;
        a88 a88Var = new a88(this, context2, resourceProvider, i);
        this.b = a88Var;
        a88Var.setClipToPadding(false);
        a88Var.setSections(true);
        ((fd3) a88Var.getItemAnimator()).m = false;
        getContext();
        r85 r85Var = new r85(3);
        this.c = r85Var;
        r85Var.O = new nr1(this, (byte) 11);
        a88Var.i(new jr(this, (byte) 8));
        a88Var.setLayoutManager(r85Var);
        d88 d88Var = new d88(this, context, i);
        this.d = d88Var;
        a88Var.setAdapter(d88Var);
        a88Var.setOnItemClickListener(new ib9() { // from class: y78
            @Override // ib9
            public final void c(int i3, View view) {
                p88 p88Var;
                k88 k88Var;
                int i4;
                int i5;
                k88 k88Var2 = k88.this;
                r88 r88Var2 = k88Var2.q0;
                ArrayList arrayList = k88Var2.m0;
                if (view instanceof j88) {
                    j88 j88Var = (j88) view;
                    boolean z = k88Var2.n0;
                    if (k88Var2.p0 == null) {
                        tl tlVar = j88Var.c;
                        y5a[] y5aVarArr = new y5a[1];
                        float M = gl.M(330.0f);
                        Point point = gl.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(gl.M(324.0f), point.x * 0.95f);
                        if (tlVar != null) {
                            tlVar.f();
                            j88Var.c();
                            Rect rect = gl.Q;
                            rect.set(tlVar.getBounds());
                            i5 = z ? (gl.M(12.0f) + (-rect.centerY())) - min : (-(j88Var.getHeight() - rect.centerY())) - gl.M(16.0f);
                            i4 = gl.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        g88 g88Var = new g88(k88Var2, r88Var2, k88Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, r88Var2.getResourceProvider(), z ? 24 : 16, j88Var.a(), j88Var, y5aVarArr);
                        g88Var.h1 = true;
                        long j = k88Var2.n;
                        g88Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        g88Var.setSaveState(3);
                        g88Var.y(tlVar, j88Var);
                        h88 h88Var = new h88(k88Var2, g88Var);
                        k88Var2.p0 = h88Var;
                        y5aVarArr[0] = h88Var;
                        h88Var.showAsDropDown(j88Var, 0, i6, (ue6.a0 ? 3 : 5) | 48);
                        y5aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = k88Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    k88Var2.h = -1;
                    k88Var2.n = 0L;
                    k88Var2.r = null;
                    k88Var2.s = null;
                    k88Var2.J = null;
                    k88Var2.i();
                    if (!z2) {
                        r88Var2.h.i();
                    }
                    j88 j88Var2 = k88Var2.E;
                    if (j88Var2 != null) {
                        j88Var2.b(true);
                    }
                    k88Var2.j(true);
                    k88Var2.f(true);
                    k88 k88Var3 = r88Var2.n;
                    if (k88Var3 == null || (p88Var = k88Var3.a) == null || (k88Var = r88Var2.h) == null) {
                        return;
                    }
                    p88Var.a(k88Var.h);
                    return;
                }
                int i8 = k88Var2.c0;
                if (i3 < i8 || i3 >= k88Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (k88Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        k88Var2.n = 0L;
                        k88Var2.h = -1;
                        k88Var2.J = null;
                        k88Var2.r = null;
                        k88Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        k88Var2.n = 0L;
                        k88Var2.h = -1;
                        k88Var2.J = null;
                        k88Var2.r = fg7.p0(tL_starGiftUnique);
                        k88Var2.s = null;
                    }
                    k88Var2.j(true);
                    k88Var2.i();
                    k88Var2.f(true);
                    j88 j88Var3 = k88Var2.E;
                    if (j88Var3 != null) {
                        j88Var3.b(true);
                        return;
                    }
                    return;
                }
                if (k88Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    k88Var2.n = 0L;
                    k88Var2.h = -1;
                    k88Var2.r = null;
                    k88Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    k88Var2.n = 0L;
                    k88Var2.h = -1;
                    k88Var2.r = fg7.p0(tL_starGiftUnique2);
                    k88Var2.s = null;
                }
                k88Var2.J = tL_starGiftUnique2;
                k88Var2.j(true);
                k88Var2.i();
                k88Var2.f(true);
                j88 j88Var4 = k88Var2.E;
                if (j88Var4 != null) {
                    j88Var4.b(true);
                }
            }
        });
        a88Var.j(new e88(this, i));
        addView(a88Var, vxe.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new zn2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = ue6.M0(r88Var.a ? 2131752401 : 2131743400, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = ue6.M0(2131743399, null);
        f(false);
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        a88Var.setItemAnimator(fd3Var);
        View view = new View(getContext());
        this.x = view;
        cm0 cm0Var = new cm0(wl0Var.c(view, null, false));
        cm0Var.b(-gl.M(24.0f), true);
        cm0Var.H = or7.w3;
        view.setBackground(cm0Var);
        addView(view, vxe.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) r88Var).currentAccount;
            atbVar4 = ((e) r88Var).resourceProvider;
            this.a = new p88(i2, 0L, atbVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            cm0 cm0Var2 = new cm0(wl0Var.c(view2, null, false));
            cm0Var2.b(-gl.M(16.0f), false);
            view2.setBackground(cm0Var2);
            addView(view2, vxe.e(-1, 16, 55));
            Context context4 = getContext();
            wn5Var = ((e) r88Var).parentLayout;
            atbVar = ((e) r88Var).resourceProvider;
            f88 f88Var = new f88(context4, wn5Var, 3, 0L, atbVar);
            this.w = f88Var;
            f88Var.setImportantForAccessibility(4);
            f88Var.x = r88Var;
            f88Var.setClipToOutline(true);
            float M = gl.M(16.0f);
            xi xiVar = fnc.a;
            f88Var.setOutlineProvider(new dnc(0, M));
            addView(f88Var, vxe.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        atbVar2 = ((e) r88Var).resourceProvider;
        q88 q88Var = new q88(context5, atbVar2);
        this.F = q88Var;
        ul0 c = r88Var.F.c(q88Var, null, false);
        atbVar3 = ((e) r88Var).resourceProvider;
        zl0 zl0Var = new zl0(atbVar3);
        zl0Var.e = new i00((byte) 19);
        zl0Var.f(0, 0);
        zl0Var.e(0, 0);
        zl0Var.d(0, 0);
        c.q(zl0Var);
        c.s(gl.M(18.0f));
        c.S.e = true;
        q88Var.I = c;
        q88Var.H = c;
        q88Var.G = new z78(this, objArr == true ? 1 : 0);
        q88Var.setVisibility(4);
        addView(q88Var, vxe.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, vxe.e(-1, -2, 55));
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
        r88 r88Var = this.q0;
        boolean z = r88Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = r88Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : rgc.f(f));
                    ?? r2 = this.n == rgc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : rgc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : rgc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean E0 = r88.E0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !E0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = r88Var.getMessagesController().M0(0L);
        if (M0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == ae2.F(M0) && this.n == ae2.G(M0)) {
                    TLRPC.PeerColor peerColor2 = M0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : ae2.I(M0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = M0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !r88.E0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        a88 a88Var = this.b;
        if (a88Var != null) {
            for (int i = 0; i < a88Var.getChildCount(); i++) {
                if (a88Var.getChildAt(i) instanceof rm4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c() {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible;
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = null;
        boolean z = this.n0;
        r88 r88Var = this.q0;
        if (z) {
            TLRPC.User f = r88Var.getUserConfig().f();
            this.h = rgc.f(f);
            this.n = rgc.g(f);
            this.r = null;
            if (f != null) {
                TLRPC.PeerColor peerColor = f.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    this.s = tL_peerColorCollectible;
                }
            }
            tL_peerColorCollectible = null;
            this.s = tL_peerColorCollectible;
        } else {
            TLRPC.User f2 = r88Var.getUserConfig().f();
            this.h = rgc.n(f2);
            this.n = rgc.o(f2);
            if (f2 != null) {
                TLRPC.EmojiStatus emojiStatus = f2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    this.r = tL_emojiStatusCollectible;
                    this.s = null;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = tL_emojiStatusCollectible;
                    tL_peerColorCollectible = null;
                    tL_emojiStatusCollectible2 = tL_emojiStatusCollectible3;
                }
            }
            tL_emojiStatusCollectible = null;
            this.r = tL_emojiStatusCollectible;
            this.s = null;
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible32 = tL_emojiStatusCollectible;
            tL_peerColorCollectible = null;
            tL_emojiStatusCollectible2 = tL_emojiStatusCollectible32;
        }
        if (tL_emojiStatusCollectible2 == null && tL_peerColorCollectible == null) {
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
        if (view != this.F || this.I) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public final void e() {
        int i;
        boolean z = this.I;
        a88 a88Var = this.b;
        if (z) {
            a88Var.G0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        a88Var.post(new z78(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        r88 r88Var = this.q0;
        jl4 jl4Var = this.e;
        if (tL_starGiftUnique != null) {
            nj resellAmount = tL_starGiftUnique.getResellAmount(oj.a);
            if (tL_starGiftUnique.resale_ton_only) {
                jl4Var.b = m4b.t1(m4b.V0(ue6.a0(null, null, 2131745863, tL_starGiftUnique.getResellAmount(oj.b).d()), true), true);
                jl4Var.c = m4b.T0(ue6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                jl4Var.b = m4b.T0(ue6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                jl4Var.c = null;
            }
        } else {
            jl4Var.b = (r88Var.getUserConfig().p() || r88Var.a) ? this.r != null ? this.Q : this.P : this.O;
            jl4Var.c = null;
        }
        if (r88Var.F0() == this) {
            r88Var.S = this;
            r88Var.R.i((CharSequence) jl4Var.b, z, true);
            r88Var.R.g((SpannableStringBuilder) jl4Var.c, z);
        }
    }

    public final void g() {
        o51 o51Var = this.q0.R;
        if (o51Var != null) {
            o51Var.updateColors();
        }
        f88 f88Var = this.w;
        if (f88Var != null) {
            f88Var.invalidate();
        }
        j(true);
        gl.e0(this.b, new vl7(this, (byte) 10));
        q88 q88Var = this.F;
        if (q88Var != null) {
            l(q88Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        q88 q88Var = this.F;
        if (q88Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (q88Var != null) {
                q88Var.setVisibility(4);
                boolean z = this.H;
                if (q88Var.J != z) {
                    q88Var.J = z;
                    q88Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        r85 r85Var = this.c;
        this.G = r85Var.m(i);
        a88 a88Var = this.b;
        int paddingTop = a88Var.getPaddingTop() + i2;
        int K0 = r85Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            q88Var.setVisibility(0);
            q88Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + a88Var.getTop()) - q88Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            q88Var.setVisibility(0);
            q88Var.setTranslationY((gl.M(1.0f) + getHeight()) - q88Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            q88Var.setVisibility(0);
            q88Var.setTranslationY((a88Var.getTop() + paddingTop) - q88Var.getTop());
        }
        boolean z3 = this.H;
        if (q88Var.J != z3) {
            q88Var.J = z3;
            q88Var.invalidate();
        }
        view.setTranslationY(this.I ? gl.M(36.0f) + i2 : 0.0f);
        a88Var.invalidate();
        invalidate();
    }

    public final void i() {
        z77 messageObject;
        f88 f88Var = this.w;
        if (f88Var != null) {
            yc2[] cells = f88Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                yc2 yc2Var = cells[i];
                if (yc2Var != null && (messageObject = yc2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    n88 n88Var = this.f;
                    if (n88Var != null) {
                        messageObject.e1 = n88Var.getColorId();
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
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        r88 r88Var;
        t78 t78Var;
        int i;
        n88 n88Var = this.f;
        if (n88Var != null) {
            n88Var.a(this.h, z);
        }
        p88 p88Var = this.a;
        if (p88Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                p88Var.e(tL_emojiStatusCollectible.document_id, true, z);
                p88Var.c(vf7.a(this.r), z);
                p88Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (bh3.z()) {
                    p88Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = fg7.s1(dgc.t0).X1(0L);
                    p88Var.e(X1 != null ? bh3.f(X1.emoji_status) : 0L, bh3.z(), z);
                }
                p88Var.b(this.h, z);
                p88Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (t78Var = (r88Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                t78Var.c(vf7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) r88Var).currentAccount;
                t78Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            d88 d88Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    d88Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                d88Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            a88 a88Var = this.b;
            if (i4 >= a88Var.getChildCount()) {
                return;
            }
            View childAt = a88Var.getChildAt(i4);
            if (childAt instanceof x78) {
                x78 x78Var = (x78) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                x78Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == x78Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == x78Var.getGiftId()), true);
            } else if (childAt instanceof g05) {
                g05 g05Var = (g05) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                g05Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == g05Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == g05Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        r88 r88Var = this.q0;
        a2b a2bVar = r88Var.b;
        this.W = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.d0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.g0 = 0;
        ArrayList arrayList = this.m0;
        arrayList.clear();
        this.R = 0;
        byte b = 1;
        this.T = 1;
        int i3 = 3;
        this.l0 = 3;
        this.S = 2;
        boolean z = this.n0;
        if (z || (this.h < 0 && this.r == null && this.s == null)) {
            i = 3;
        } else {
            this.W = 3;
            i = 5;
            this.l0 = 5;
            this.a0 = 4;
        }
        a2b a2bVar2 = z ? r88Var.c : a2bVar;
        if ((!z || z) && a2bVar2 != null) {
            ArrayList arrayList2 = a2bVar2.l;
            this.l0 = i + 1;
            this.i0 = i;
            if (this.L == null) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) arrayList2.get(i4)).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        arrayList.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                int i5 = this.l0;
                this.c0 = i5;
                this.l0 = arrayList.size() + i5;
                int size = arrayList.size() + this.g0;
                this.g0 = size;
                int i6 = this.l0;
                this.d0 = i6;
                if (a2bVar.i || !a2bVar.j) {
                    this.e0 = i6;
                    int i7 = 3 - (size % 3);
                    if (size <= 0) {
                        i3 = 9;
                    } else if (i7 > 0) {
                        i3 = i7;
                    }
                    int i8 = i6 + i3;
                    this.l0 = i8;
                    this.g0 = size + i3;
                    this.f0 = i8;
                } else if (arrayList.isEmpty()) {
                    int i9 = this.l0;
                    this.k0 = i9;
                    this.l0 = i9 + 2;
                    this.j0 = i9 + 1;
                }
                if (b()) {
                    a2bVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) r88Var).currentAccount;
                long e = dgc.h(i2).e();
                for (int i10 = 0; i10 < this.K.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i10);
                    if (bh3.n(tL_starGiftUnique.owner_id) != e && bh3.n(tL_starGiftUnique.host_id) != e) {
                        arrayList.add(tL_starGiftUnique);
                    }
                }
                int i11 = this.l0;
                this.c0 = i11;
                this.l0 = arrayList.size() + i11;
                int size2 = arrayList.size() + this.g0;
                this.g0 = size2;
                int i12 = this.l0;
                this.d0 = i12;
                zh9 zh9Var = this.K;
                if (zh9Var.z || !zh9Var.A) {
                    this.e0 = i12;
                    int i13 = 3 - (size2 % 3);
                    if (size2 <= 0) {
                        i3 = 9;
                    } else if (i13 > 0) {
                        i3 = i13;
                    }
                    int i14 = i12 + i3;
                    this.l0 = i14;
                    this.g0 = size2 + i3;
                    this.f0 = i14;
                }
                if (b()) {
                    this.K.o(false);
                }
            }
            int i15 = this.l0;
            i = i15 + 1;
            this.l0 = i;
            this.h0 = i15;
        }
        this.l0 = i + 1;
        this.V = i;
        q88 q88Var = this.F;
        if (q88Var != null) {
            q88Var.post(new z78(this, b));
        }
    }

    public final void l(q88 q88Var) {
        int i = etb.d6;
        r88 r88Var = this.q0;
        int themedColor = r88Var.getThemedColor(i);
        r88Var.getThemedColor(etb.a7);
        int themedColor2 = r88Var.getThemedColor(etb.z6);
        int themedColor3 = r88Var.getThemedColor(etb.G6);
        q88Var.w.setColor(themedColor);
        q88Var.y = etb.p1(0.06f, themedColor3);
        q88Var.E = themedColor2;
        q88Var.F = themedColor3;
        eu euVar = q88Var.a;
        for (int i2 = 0; i2 < euVar.getChildCount(); i2++) {
            View childAt = euVar.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(S == q88Var.d ? q88Var.F : q88Var.E);
                childAt.invalidate();
            }
        }
        euVar.invalidate();
        q88Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        a88 a88Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            f88 f88Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + f88Var.getMeasuredHeight() + gl.m;
            ((ViewGroup.MarginLayoutParams) f88Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + gl.m;
            ((ViewGroup.MarginLayoutParams) a88Var.getLayoutParams()).topMargin = this.o0 - gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - gl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - gl.M(16.0f);
            a88Var.setPadding(a88Var.getPaddingLeft(), gl.M(16.0f), a88Var.getPaddingRight(), a88Var.getPaddingBottom());
        } else {
            this.o0 = gl.M(230.0f) + gl.m;
            ((ViewGroup.MarginLayoutParams) a88Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - gl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
