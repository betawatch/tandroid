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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g78 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public f78 E;
    public final m78 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public vg9 K;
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
    public final l78 a;
    public int a0;
    public final w68 b;
    public int b0;
    public final u75 c;
    public int c0;
    public final z68 d;
    public int d0;
    public final ao4 e;
    public int e0;
    public j78 f;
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
    public d78 p0;
    public final /* synthetic */ n78 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final b78 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g78(n78 n78Var, Context context, final int i) {
        super(context);
        zm5 zm5Var;
        trb trbVar;
        trb trbVar2;
        trb trbVar3;
        int i2;
        trb trbVar4;
        this.q0 = n78Var;
        Object[] objArr = 0;
        this.e = new ao4((byte) 13, false);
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
        trb resourceProvider = n78Var.getResourceProvider();
        ll0 ll0Var = n78Var.H;
        w68 w68Var = new w68(this, context2, resourceProvider, i);
        this.b = w68Var;
        w68Var.setClipToPadding(false);
        w68Var.setSections(true);
        ((lc3) w68Var.getItemAnimator()).m = false;
        getContext();
        u75 u75Var = new u75(3);
        this.c = u75Var;
        u75Var.O = new cr1(this, (byte) 11);
        w68Var.i(new kr(this, (byte) 8));
        w68Var.setLayoutManager(u75Var);
        z68 z68Var = new z68(this, context, i);
        this.d = z68Var;
        w68Var.setAdapter(z68Var);
        w68Var.setOnItemClickListener(new fa9() { // from class: u68
            @Override // fa9
            public final void d(int i3, View view) {
                l78 l78Var;
                g78 g78Var;
                int i4;
                int i5;
                g78 g78Var2 = g78.this;
                n78 n78Var2 = g78Var2.q0;
                ArrayList arrayList = g78Var2.m0;
                if (view instanceof f78) {
                    f78 f78Var = (f78) view;
                    boolean z = g78Var2.n0;
                    if (g78Var2.p0 == null) {
                        ul ulVar = f78Var.c;
                        v4a[] v4aVarArr = new v4a[1];
                        float M = hl.M(330.0f);
                        Point point = hl.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(hl.M(324.0f), point.x * 0.95f);
                        if (ulVar != null) {
                            ulVar.f();
                            f78Var.c();
                            Rect rect = hl.Q;
                            rect.set(ulVar.getBounds());
                            i5 = z ? (hl.M(12.0f) + (-rect.centerY())) - min : (-(f78Var.getHeight() - rect.centerY())) - hl.M(16.0f);
                            i4 = hl.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        c78 c78Var = new c78(g78Var2, n78Var2, g78Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, n78Var2.getResourceProvider(), z ? 24 : 16, f78Var.a(), f78Var, v4aVarArr);
                        c78Var.h1 = true;
                        long j = g78Var2.n;
                        c78Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        c78Var.setSaveState(3);
                        c78Var.y(ulVar, f78Var);
                        d78 d78Var = new d78(g78Var2, c78Var);
                        g78Var2.p0 = d78Var;
                        v4aVarArr[0] = d78Var;
                        d78Var.showAsDropDown(f78Var, 0, i6, (xd6.a0 ? 3 : 5) | 48);
                        v4aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = g78Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    g78Var2.h = -1;
                    g78Var2.n = 0L;
                    g78Var2.r = null;
                    g78Var2.s = null;
                    g78Var2.J = null;
                    g78Var2.i();
                    if (!z2) {
                        n78Var2.h.i();
                    }
                    f78 f78Var2 = g78Var2.E;
                    if (f78Var2 != null) {
                        f78Var2.b(true);
                    }
                    g78Var2.j(true);
                    g78Var2.f(true);
                    g78 g78Var3 = n78Var2.n;
                    if (g78Var3 == null || (l78Var = g78Var3.a) == null || (g78Var = n78Var2.h) == null) {
                        return;
                    }
                    l78Var.a(g78Var.h);
                    return;
                }
                int i8 = g78Var2.c0;
                if (i3 < i8 || i3 >= g78Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (g78Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        g78Var2.n = 0L;
                        g78Var2.h = -1;
                        g78Var2.J = null;
                        g78Var2.r = null;
                        g78Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        g78Var2.n = 0L;
                        g78Var2.h = -1;
                        g78Var2.J = null;
                        g78Var2.r = ef7.p0(tL_starGiftUnique);
                        g78Var2.s = null;
                    }
                    g78Var2.j(true);
                    g78Var2.i();
                    g78Var2.f(true);
                    f78 f78Var3 = g78Var2.E;
                    if (f78Var3 != null) {
                        f78Var3.b(true);
                        return;
                    }
                    return;
                }
                if (g78Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    g78Var2.n = 0L;
                    g78Var2.h = -1;
                    g78Var2.r = null;
                    g78Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    g78Var2.n = 0L;
                    g78Var2.h = -1;
                    g78Var2.r = ef7.p0(tL_starGiftUnique2);
                    g78Var2.s = null;
                }
                g78Var2.J = tL_starGiftUnique2;
                g78Var2.j(true);
                g78Var2.i();
                g78Var2.f(true);
                f78 f78Var4 = g78Var2.E;
                if (f78Var4 != null) {
                    f78Var4.b(true);
                }
            }
        });
        w68Var.j(new a78(this, i));
        addView(w68Var, rwe.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new gn2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = xd6.M0(n78Var.a ? 2131752401 : 2131743402, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = xd6.M0(2131743401, null);
        f(false);
        lc3 lc3Var = new lc3();
        lc3Var.n(350L);
        lc3Var.o(v43.h);
        lc3Var.C = false;
        lc3Var.m = false;
        w68Var.setItemAnimator(lc3Var);
        View view = new View(getContext());
        this.x = view;
        rl0 rl0Var = new rl0(ll0Var.c(view, null, false));
        rl0Var.b(-hl.M(24.0f), true);
        rl0Var.H = lq7.w3;
        view.setBackground(rl0Var);
        addView(view, rwe.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) n78Var).currentAccount;
            trbVar4 = ((e) n78Var).resourceProvider;
            this.a = new l78(i2, 0L, trbVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            rl0 rl0Var2 = new rl0(ll0Var.c(view2, null, false));
            rl0Var2.b(-hl.M(16.0f), false);
            view2.setBackground(rl0Var2);
            addView(view2, rwe.e(-1, 16, 55));
            Context context4 = getContext();
            zm5Var = ((e) n78Var).parentLayout;
            trbVar = ((e) n78Var).resourceProvider;
            b78 b78Var = new b78(context4, zm5Var, 3, 0L, trbVar);
            this.w = b78Var;
            b78Var.setImportantForAccessibility(4);
            b78Var.x = n78Var;
            b78Var.setClipToOutline(true);
            float M = hl.M(16.0f);
            yi yiVar = xlc.a;
            b78Var.setOutlineProvider(new vlc(0, M));
            addView(b78Var, rwe.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        trbVar2 = ((e) n78Var).resourceProvider;
        m78 m78Var = new m78(context5, trbVar2);
        this.F = m78Var;
        jl0 c = n78Var.F.c(m78Var, null, false);
        trbVar3 = ((e) n78Var).resourceProvider;
        ol0 ol0Var = new ol0(trbVar3);
        ol0Var.e = new wz((byte) 19);
        ol0Var.f(0, 0);
        ol0Var.e(0, 0);
        ol0Var.d(0, 0);
        c.q(ol0Var);
        c.s(hl.M(18.0f));
        c.S.e = true;
        m78Var.I = c;
        m78Var.H = c;
        m78Var.G = new v68(this, objArr == true ? 1 : 0);
        m78Var.setVisibility(4);
        addView(m78Var, rwe.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, rwe.e(-1, -2, 55));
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
        n78 n78Var = this.q0;
        boolean z = n78Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = n78Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : jfc.f(f));
                    ?? r2 = this.n == jfc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : jfc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : jfc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean D0 = n78.D0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !D0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = n78Var.getMessagesController().M0(0L);
        if (M0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == gd2.F(M0) && this.n == gd2.G(M0)) {
                    TLRPC.PeerColor peerColor2 = M0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : gd2.I(M0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = M0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !n78.D0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        w68 w68Var = this.b;
        if (w68Var != null) {
            for (int i = 0; i < w68Var.getChildCount(); i++) {
                if (w68Var.getChildAt(i) instanceof ul4) {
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
        n78 n78Var = this.q0;
        if (z) {
            TLRPC.User f = n78Var.getUserConfig().f();
            this.h = jfc.f(f);
            this.n = jfc.g(f);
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
            TLRPC.User f2 = n78Var.getUserConfig().f();
            this.h = jfc.n(f2);
            this.n = jfc.o(f2);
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
        w68 w68Var = this.b;
        if (z) {
            w68Var.F0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        w68Var.post(new v68(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        n78 n78Var = this.q0;
        ao4 ao4Var = this.e;
        if (tL_starGiftUnique != null) {
            oj resellAmount = tL_starGiftUnique.getResellAmount(pj.a);
            if (tL_starGiftUnique.resale_ton_only) {
                ao4Var.b = h3b.s1(h3b.U0(xd6.a0(null, null, 2131745865, tL_starGiftUnique.getResellAmount(pj.b).d()), true), true);
                ao4Var.c = h3b.S0(xd6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                ao4Var.b = h3b.S0(xd6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                ao4Var.c = null;
            }
        } else {
            ao4Var.b = (n78Var.getUserConfig().p() || n78Var.a) ? this.r != null ? this.Q : this.P : this.O;
            ao4Var.c = null;
        }
        if (n78Var.E0() == this) {
            n78Var.S = this;
            n78Var.R.i((CharSequence) ao4Var.b, z, true);
            n78Var.R.g((SpannableStringBuilder) ao4Var.c, z);
        }
    }

    public final void g() {
        d51 d51Var = this.q0.R;
        if (d51Var != null) {
            d51Var.updateColors();
        }
        b78 b78Var = this.w;
        if (b78Var != null) {
            b78Var.invalidate();
        }
        j(true);
        hl.e0(this.b, new uk7(this, (byte) 10));
        m78 m78Var = this.F;
        if (m78Var != null) {
            l(m78Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        m78 m78Var = this.F;
        if (m78Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (m78Var != null) {
                m78Var.setVisibility(4);
                boolean z = this.H;
                if (m78Var.J != z) {
                    m78Var.J = z;
                    m78Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        u75 u75Var = this.c;
        this.G = u75Var.m(i);
        w68 w68Var = this.b;
        int paddingTop = w68Var.getPaddingTop() + i2;
        int K0 = u75Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            m78Var.setVisibility(0);
            m78Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + w68Var.getTop()) - m78Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            m78Var.setVisibility(0);
            m78Var.setTranslationY((hl.M(1.0f) + getHeight()) - m78Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            m78Var.setVisibility(0);
            m78Var.setTranslationY((w68Var.getTop() + paddingTop) - m78Var.getTop());
        }
        boolean z3 = this.H;
        if (m78Var.J != z3) {
            m78Var.J = z3;
            m78Var.invalidate();
        }
        view.setTranslationY(this.I ? hl.M(36.0f) + i2 : 0.0f);
        w68Var.invalidate();
        invalidate();
    }

    public final void i() {
        a77 messageObject;
        b78 b78Var = this.w;
        if (b78Var != null) {
            fc2[] cells = b78Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                fc2 fc2Var = cells[i];
                if (fc2Var != null && (messageObject = fc2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    j78 j78Var = this.f;
                    if (j78Var != null) {
                        messageObject.e1 = j78Var.getColorId();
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
        n78 n78Var;
        p68 p68Var;
        int i;
        j78 j78Var = this.f;
        if (j78Var != null) {
            j78Var.a(this.h, z);
        }
        l78 l78Var = this.a;
        if (l78Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                l78Var.e(tL_emojiStatusCollectible.document_id, true, z);
                l78Var.c(ue7.a(this.r), z);
                l78Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (ig3.z()) {
                    l78Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = ef7.s1(wec.t0).X1(0L);
                    l78Var.e(X1 != null ? ig3.f(X1.emoji_status) : 0L, ig3.z(), z);
                }
                l78Var.b(this.h, z);
                l78Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (p68Var = (n78Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                p68Var.c(ue7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) n78Var).currentAccount;
                p68Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            z68 z68Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    z68Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                z68Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            w68 w68Var = this.b;
            if (i4 >= w68Var.getChildCount()) {
                return;
            }
            View childAt = w68Var.getChildAt(i4);
            if (childAt instanceof t68) {
                t68 t68Var = (t68) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                t68Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == t68Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == t68Var.getGiftId()), true);
            } else if (childAt instanceof kz4) {
                kz4 kz4Var = (kz4) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                kz4Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == kz4Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == kz4Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        n78 n78Var = this.q0;
        v0b v0bVar = n78Var.b;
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
        v0b v0bVar2 = z ? n78Var.c : v0bVar;
        if ((!z || z) && v0bVar2 != null) {
            ArrayList arrayList2 = v0bVar2.l;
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
                if (v0bVar.i || !v0bVar.j) {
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
                    v0bVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) n78Var).currentAccount;
                long e = wec.h(i2).e();
                for (int i10 = 0; i10 < this.K.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i10);
                    if (ig3.n(tL_starGiftUnique.owner_id) != e && ig3.n(tL_starGiftUnique.host_id) != e) {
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
                vg9 vg9Var = this.K;
                if (vg9Var.z || !vg9Var.A) {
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
        m78 m78Var = this.F;
        if (m78Var != null) {
            m78Var.post(new v68(this, b));
        }
    }

    public final void l(m78 m78Var) {
        int i = xrb.d6;
        n78 n78Var = this.q0;
        int themedColor = n78Var.getThemedColor(i);
        n78Var.getThemedColor(xrb.a7);
        int themedColor2 = n78Var.getThemedColor(xrb.z6);
        int themedColor3 = n78Var.getThemedColor(xrb.G6);
        m78Var.w.setColor(themedColor);
        m78Var.y = xrb.p1(0.06f, themedColor3);
        m78Var.E = themedColor2;
        m78Var.F = themedColor3;
        fu fuVar = m78Var.a;
        for (int i2 = 0; i2 < fuVar.getChildCount(); i2++) {
            View childAt = fuVar.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(S == m78Var.d ? m78Var.F : m78Var.E);
                childAt.invalidate();
            }
        }
        fuVar.invalidate();
        m78Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        w68 w68Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            b78 b78Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + b78Var.getMeasuredHeight() + hl.m;
            ((ViewGroup.MarginLayoutParams) b78Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + hl.m;
            ((ViewGroup.MarginLayoutParams) w68Var.getLayoutParams()).topMargin = this.o0 - hl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - hl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - hl.M(16.0f);
            w68Var.setPadding(w68Var.getPaddingLeft(), hl.M(16.0f), w68Var.getPaddingRight(), w68Var.getPaddingBottom());
        } else {
            this.o0 = hl.M(230.0f) + hl.m;
            ((ViewGroup.MarginLayoutParams) w68Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - hl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
