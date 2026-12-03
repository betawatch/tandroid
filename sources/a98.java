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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class a98 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public z88 E;
    public final g98 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public pi9 K;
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
    public final f98 a;
    public int a0;
    public final q88 b;
    public int b0;
    public final m95 c;
    public int c0;
    public final t88 d;
    public int d0;
    public final em4 e;
    public int e0;
    public d98 f;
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
    public x88 p0;
    public final /* synthetic */ h98 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final v88 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a98(h98 h98Var, Context context, final int i) {
        super(context);
        ro5 ro5Var;
        stb stbVar;
        stb stbVar2;
        stb stbVar3;
        int i2;
        stb stbVar4;
        this.q0 = h98Var;
        Object[] objArr = 0;
        this.e = new em4((byte) 15, false);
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
        stb resourceProvider = h98Var.getResourceProvider();
        im0 im0Var = h98Var.H;
        q88 q88Var = new q88(this, context2, resourceProvider, i);
        this.b = q88Var;
        q88Var.setClipToPadding(false);
        q88Var.setSections(true);
        ((yd3) q88Var.getItemAnimator()).m = false;
        getContext();
        m95 m95Var = new m95(3);
        this.c = m95Var;
        m95Var.O = new as1(this, (byte) 11);
        q88Var.i(new wr(this, (byte) 8));
        q88Var.setLayoutManager(m95Var);
        t88 t88Var = new t88(this, context, i);
        this.d = t88Var;
        q88Var.setAdapter(t88Var);
        q88Var.setOnItemClickListener(new ac9() { // from class: o88
            @Override // ac9
            public final void c(int i3, View view) {
                f98 f98Var;
                a98 a98Var;
                int i4;
                int i5;
                a98 a98Var2 = a98.this;
                h98 h98Var2 = a98Var2.q0;
                ArrayList arrayList = a98Var2.m0;
                if (view instanceof z88) {
                    z88 z88Var = (z88) view;
                    boolean z = a98Var2.n0;
                    if (a98Var2.p0 == null) {
                        bm bmVar = z88Var.c;
                        o6a[] o6aVarArr = new o6a[1];
                        float M = ol.M(330.0f);
                        Point point = ol.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(ol.M(324.0f), point.x * 0.95f);
                        if (bmVar != null) {
                            bmVar.f();
                            z88Var.c();
                            Rect rect = ol.Q;
                            rect.set(bmVar.getBounds());
                            i5 = z ? (ol.M(12.0f) + (-rect.centerY())) - min : (-(z88Var.getHeight() - rect.centerY())) - ol.M(16.0f);
                            i4 = ol.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        w88 w88Var = new w88(a98Var2, h98Var2, a98Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, h98Var2.getResourceProvider(), z ? 24 : 16, z88Var.a(), z88Var, o6aVarArr);
                        w88Var.h1 = true;
                        long j = a98Var2.n;
                        w88Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        w88Var.setSaveState(3);
                        w88Var.y(bmVar, z88Var);
                        x88 x88Var = new x88(a98Var2, w88Var);
                        a98Var2.p0 = x88Var;
                        o6aVarArr[0] = x88Var;
                        x88Var.showAsDropDown(z88Var, 0, i6, (pf6.a0 ? 3 : 5) | 48);
                        o6aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = a98Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    a98Var2.h = -1;
                    a98Var2.n = 0L;
                    a98Var2.r = null;
                    a98Var2.s = null;
                    a98Var2.J = null;
                    a98Var2.i();
                    if (!z2) {
                        h98Var2.h.i();
                    }
                    z88 z88Var2 = a98Var2.E;
                    if (z88Var2 != null) {
                        z88Var2.b(true);
                    }
                    a98Var2.j(true);
                    a98Var2.f(true);
                    a98 a98Var3 = h98Var2.n;
                    if (a98Var3 == null || (f98Var = a98Var3.a) == null || (a98Var = h98Var2.h) == null) {
                        return;
                    }
                    f98Var.a(a98Var.h);
                    return;
                }
                int i8 = a98Var2.c0;
                if (i3 < i8 || i3 >= a98Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (a98Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        a98Var2.n = 0L;
                        a98Var2.h = -1;
                        a98Var2.J = null;
                        a98Var2.r = null;
                        a98Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        a98Var2.n = 0L;
                        a98Var2.h = -1;
                        a98Var2.J = null;
                        a98Var2.r = zg7.p0(tL_starGiftUnique);
                        a98Var2.s = null;
                    }
                    a98Var2.j(true);
                    a98Var2.i();
                    a98Var2.f(true);
                    z88 z88Var3 = a98Var2.E;
                    if (z88Var3 != null) {
                        z88Var3.b(true);
                        return;
                    }
                    return;
                }
                if (a98Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    a98Var2.n = 0L;
                    a98Var2.h = -1;
                    a98Var2.r = null;
                    a98Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    a98Var2.n = 0L;
                    a98Var2.h = -1;
                    a98Var2.r = zg7.p0(tL_starGiftUnique2);
                    a98Var2.s = null;
                }
                a98Var2.J = tL_starGiftUnique2;
                a98Var2.j(true);
                a98Var2.i();
                a98Var2.f(true);
                z88 z88Var4 = a98Var2.E;
                if (z88Var4 != null) {
                    z88Var4.b(true);
                }
            }
        });
        q88Var.j(new u88(this, i));
        addView(q88Var, tye.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new mo2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = pf6.M0(h98Var.a ? 2131752401 : 2131743396, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = pf6.M0(2131743395, null);
        f(false);
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        q88Var.setItemAnimator(yd3Var);
        View view = new View(getContext());
        this.x = view;
        om0 om0Var = new om0(im0Var.c(view, null, false));
        om0Var.b(-ol.M(24.0f), true);
        om0Var.H = es7.w3;
        view.setBackground(om0Var);
        addView(view, tye.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) h98Var).currentAccount;
            stbVar4 = ((e) h98Var).resourceProvider;
            this.a = new f98(i2, 0L, stbVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            om0 om0Var2 = new om0(im0Var.c(view2, null, false));
            om0Var2.b(-ol.M(16.0f), false);
            view2.setBackground(om0Var2);
            addView(view2, tye.e(-1, 16, 55));
            Context context4 = getContext();
            ro5Var = ((e) h98Var).parentLayout;
            stbVar = ((e) h98Var).resourceProvider;
            v88 v88Var = new v88(context4, ro5Var, 3, 0L, stbVar);
            this.w = v88Var;
            v88Var.setImportantForAccessibility(4);
            v88Var.x = h98Var;
            v88Var.setClipToOutline(true);
            float M = ol.M(16.0f);
            fj fjVar = aoc.a;
            v88Var.setOutlineProvider(new ync(0, M));
            addView(v88Var, tye.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        stbVar2 = ((e) h98Var).resourceProvider;
        g98 g98Var = new g98(context5, stbVar2);
        this.F = g98Var;
        gm0 c = h98Var.F.c(g98Var, null, false);
        stbVar3 = ((e) h98Var).resourceProvider;
        lm0 lm0Var = new lm0(stbVar3);
        lm0Var.e = new v00((byte) 19);
        lm0Var.f(0, 0);
        lm0Var.e(0, 0);
        lm0Var.d(0, 0);
        c.q(lm0Var);
        c.s(ol.M(18.0f));
        c.S.e = true;
        g98Var.I = c;
        g98Var.H = c;
        g98Var.G = new p88(this, objArr == true ? 1 : 0);
        g98Var.setVisibility(4);
        addView(g98Var, tye.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, tye.e(-1, -2, 55));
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
        h98 h98Var = this.q0;
        boolean z = h98Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = h98Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : mhc.f(f));
                    ?? r2 = this.n == mhc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : mhc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : mhc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean E0 = h98.E0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !E0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = h98Var.getMessagesController().M0(0L);
        if (M0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == ne2.F(M0) && this.n == ne2.G(M0)) {
                    TLRPC.PeerColor peerColor2 = M0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : ne2.I(M0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = M0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !h98.E0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        q88 q88Var = this.b;
        if (q88Var != null) {
            for (int i = 0; i < q88Var.getChildCount(); i++) {
                if (q88Var.getChildAt(i) instanceof ln4) {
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
        h98 h98Var = this.q0;
        if (z) {
            TLRPC.User f = h98Var.getUserConfig().f();
            this.h = mhc.f(f);
            this.n = mhc.g(f);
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
            TLRPC.User f2 = h98Var.getUserConfig().f();
            this.h = mhc.n(f2);
            this.n = mhc.o(f2);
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
        q88 q88Var = this.b;
        if (z) {
            q88Var.G0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        q88Var.post(new p88(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        h98 h98Var = this.q0;
        em4 em4Var = this.e;
        if (tL_starGiftUnique != null) {
            vj resellAmount = tL_starGiftUnique.getResellAmount(wj.a);
            if (tL_starGiftUnique.resale_ton_only) {
                em4Var.b = f5b.t1(f5b.V0(pf6.a0(null, null, 2131745860, tL_starGiftUnique.getResellAmount(wj.b).d()), true), true);
                em4Var.c = f5b.T0(pf6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                em4Var.b = f5b.T0(pf6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                em4Var.c = null;
            }
        } else {
            em4Var.b = (h98Var.getUserConfig().p() || h98Var.a) ? this.r != null ? this.Q : this.P : this.O;
            em4Var.c = null;
        }
        if (h98Var.F0() == this) {
            h98Var.S = this;
            h98Var.R.i((CharSequence) em4Var.b, z, true);
            h98Var.R.g((SpannableStringBuilder) em4Var.c, z);
        }
    }

    public final void g() {
        a61 a61Var = this.q0.R;
        if (a61Var != null) {
            a61Var.updateColors();
        }
        v88 v88Var = this.w;
        if (v88Var != null) {
            v88Var.invalidate();
        }
        j(true);
        ol.e0(this.b, new lm7(this, (byte) 10));
        g98 g98Var = this.F;
        if (g98Var != null) {
            l(g98Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        g98 g98Var = this.F;
        if (g98Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (g98Var != null) {
                g98Var.setVisibility(4);
                boolean z = this.H;
                if (g98Var.J != z) {
                    g98Var.J = z;
                    g98Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        m95 m95Var = this.c;
        this.G = m95Var.m(i);
        q88 q88Var = this.b;
        int paddingTop = q88Var.getPaddingTop() + i2;
        int K0 = m95Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            g98Var.setVisibility(0);
            g98Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + q88Var.getTop()) - g98Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            g98Var.setVisibility(0);
            g98Var.setTranslationY((ol.M(1.0f) + getHeight()) - g98Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            g98Var.setVisibility(0);
            g98Var.setTranslationY((q88Var.getTop() + paddingTop) - g98Var.getTop());
        }
        boolean z3 = this.H;
        if (g98Var.J != z3) {
            g98Var.J = z3;
            g98Var.invalidate();
        }
        view.setTranslationY(this.I ? ol.M(36.0f) + i2 : 0.0f);
        q88Var.invalidate();
        invalidate();
    }

    public final void i() {
        t87 messageObject;
        v88 v88Var = this.w;
        if (v88Var != null) {
            ld2[] cells = v88Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                ld2 ld2Var = cells[i];
                if (ld2Var != null && (messageObject = ld2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    d98 d98Var = this.f;
                    if (d98Var != null) {
                        messageObject.e1 = d98Var.getColorId();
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
        h98 h98Var;
        j88 j88Var;
        int i;
        d98 d98Var = this.f;
        if (d98Var != null) {
            d98Var.a(this.h, z);
        }
        f98 f98Var = this.a;
        if (f98Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                f98Var.e(tL_emojiStatusCollectible.document_id, true, z);
                f98Var.c(pg7.a(this.r), z);
                f98Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (uh3.z()) {
                    f98Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = zg7.s1(ygc.t0).X1(0L);
                    f98Var.e(X1 != null ? uh3.f(X1.emoji_status) : 0L, uh3.z(), z);
                }
                f98Var.b(this.h, z);
                f98Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (j88Var = (h98Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                j88Var.c(pg7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) h98Var).currentAccount;
                j88Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            t88 t88Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    t88Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                t88Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            q88 q88Var = this.b;
            if (i4 >= q88Var.getChildCount()) {
                return;
            }
            View childAt = q88Var.getChildAt(i4);
            if (childAt instanceof n88) {
                n88 n88Var = (n88) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                n88Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == n88Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == n88Var.getGiftId()), true);
            } else if (childAt instanceof b15) {
                b15 b15Var = (b15) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                b15Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == b15Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == b15Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        h98 h98Var = this.q0;
        t2b t2bVar = h98Var.b;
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
        t2b t2bVar2 = z ? h98Var.c : t2bVar;
        if ((!z || z) && t2bVar2 != null) {
            ArrayList arrayList2 = t2bVar2.l;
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
                if (t2bVar.i || !t2bVar.j) {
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
                    t2bVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) h98Var).currentAccount;
                long e = ygc.h(i2).e();
                for (int i10 = 0; i10 < this.K.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i10);
                    if (uh3.n(tL_starGiftUnique.owner_id) != e && uh3.n(tL_starGiftUnique.host_id) != e) {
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
                pi9 pi9Var = this.K;
                if (pi9Var.z || !pi9Var.A) {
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
        g98 g98Var = this.F;
        if (g98Var != null) {
            g98Var.post(new p88(this, b));
        }
    }

    public final void l(g98 g98Var) {
        int i = xtb.d6;
        h98 h98Var = this.q0;
        int themedColor = h98Var.getThemedColor(i);
        h98Var.getThemedColor(xtb.a7);
        int themedColor2 = h98Var.getThemedColor(xtb.z6);
        int themedColor3 = h98Var.getThemedColor(xtb.G6);
        g98Var.w.setColor(themedColor);
        g98Var.y = xtb.p1(0.06f, themedColor3);
        g98Var.E = themedColor2;
        g98Var.F = themedColor3;
        ru ruVar = g98Var.a;
        for (int i2 = 0; i2 < ruVar.getChildCount(); i2++) {
            View childAt = ruVar.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(S == g98Var.d ? g98Var.F : g98Var.E);
                childAt.invalidate();
            }
        }
        ruVar.invalidate();
        g98Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        q88 q88Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            v88 v88Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + v88Var.getMeasuredHeight() + ol.m;
            ((ViewGroup.MarginLayoutParams) v88Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + ol.m;
            ((ViewGroup.MarginLayoutParams) q88Var.getLayoutParams()).topMargin = this.o0 - ol.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - ol.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - ol.M(16.0f);
            q88Var.setPadding(q88Var.getPaddingLeft(), ol.M(16.0f), q88Var.getPaddingRight(), q88Var.getPaddingBottom());
        } else {
            this.o0 = ol.M(230.0f) + ol.m;
            ((ViewGroup.MarginLayoutParams) q88Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - ol.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
