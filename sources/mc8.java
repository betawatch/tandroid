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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mc8 extends FrameLayout {
    public static final /* synthetic */ int u0 = 0;
    public lc8 H;
    public final tc8 I;
    public View J;
    public boolean K;
    public boolean L;
    public TL_stars.TL_starGiftUnique M;
    public dl9 N;
    public TL_stars.StarGift O;
    public final ArrayList P;
    public final HashMap Q;
    public final SpannableStringBuilder R;
    public final String S;
    public final String T;
    public int U;
    public int V;
    public int W;
    public final rc8 a;
    public final int a0;
    public final cc8 b;
    public int b0;
    public final nd5 c;
    public int c0;
    public final fc8 d;
    public int d0;
    public final jf4 e;
    public int e0;
    public pc8 f;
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
    public TLRPC.TL_emojiStatusCollectible r;
    public int r0;
    public TLRPC.TL_peerColorCollectible s;
    public jc8 s0;
    public final /* synthetic */ uc8 t0;
    public final hc8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public mc8(uc8 uc8Var, Context context, final int i) {
        super(context);
        jr5 jr5Var;
        wie wieVar;
        wie wieVar2;
        wie wieVar3;
        int i2;
        wie wieVar4;
        this.t0 = uc8Var;
        this.e = new jf4((byte) 23);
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
        wie resourceProvider = uc8Var.getResourceProvider();
        kn0 kn0Var = uc8Var.K;
        cc8 cc8Var = new cc8(this, context2, resourceProvider, i);
        this.b = cc8Var;
        cc8Var.setClipToPadding(false);
        cc8Var.setSections(true);
        ((qe3) cc8Var.getItemAnimator()).m = false;
        getContext();
        nd5 nd5Var = new nd5(3);
        this.c = nd5Var;
        nd5Var.O = new ts0(this, (byte) 13);
        cc8Var.i(new ws(this, (byte) 12));
        cc8Var.setLayoutManager(nd5Var);
        fc8 fc8Var = new fc8(this, context, i);
        this.d = fc8Var;
        cc8Var.setAdapter(fc8Var);
        cc8Var.setOnItemClickListener(new ye9() { // from class: ac8
            @Override // ye9
            public final void f(int i3, View view) {
                rc8 rc8Var;
                mc8 mc8Var;
                int i4;
                int i5;
                mc8 mc8Var2 = mc8.this;
                uc8 uc8Var2 = mc8Var2.t0;
                ArrayList arrayList = mc8Var2.p0;
                if (view instanceof lc8) {
                    lc8 lc8Var = (lc8) view;
                    boolean z = mc8Var2.q0;
                    if (mc8Var2.s0 == null) {
                        an anVar = lc8Var.c;
                        m9a[] m9aVarArr = new m9a[1];
                        float M = nm.M(330.0f);
                        Point point = nm.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(nm.M(324.0f), point.x * 0.95f);
                        if (anVar != null) {
                            anVar.f();
                            lc8Var.c();
                            Rect rect = nm.Q;
                            rect.set(anVar.getBounds());
                            i5 = z ? (nm.M(12.0f) + (-rect.centerY())) - min : (-(lc8Var.getHeight() - rect.centerY())) - nm.M(16.0f);
                            i4 = nm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        ic8 ic8Var = new ic8(mc8Var2, uc8Var2, mc8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, uc8Var2.getResourceProvider(), z ? 24 : 16, lc8Var.a(), lc8Var, m9aVarArr);
                        ic8Var.k1 = true;
                        long j = mc8Var2.n;
                        ic8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        ic8Var.setSaveState(3);
                        ic8Var.x(anVar, lc8Var);
                        jc8 jc8Var = new jc8(mc8Var2, ic8Var);
                        mc8Var2.s0 = jc8Var;
                        m9aVarArr[0] = jc8Var;
                        jc8Var.showAsDropDown(lc8Var, 0, i6, (ki6.a0 ? 3 : 5) | 48);
                        m9aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = mc8Var2.c0;
                boolean z2 = i;
                if (i3 == i7) {
                    mc8Var2.h = -1;
                    mc8Var2.n = 0L;
                    mc8Var2.r = null;
                    mc8Var2.s = null;
                    mc8Var2.M = null;
                    mc8Var2.i();
                    if (!z2) {
                        uc8Var2.h.i();
                    }
                    lc8 lc8Var2 = mc8Var2.H;
                    if (lc8Var2 != null) {
                        lc8Var2.b(true);
                    }
                    mc8Var2.j(true);
                    mc8Var2.f(true);
                    mc8 mc8Var3 = uc8Var2.n;
                    if (mc8Var3 == null || (rc8Var = mc8Var3.a) == null || (mc8Var = uc8Var2.h) == null) {
                        return;
                    }
                    rc8Var.a(mc8Var.h);
                    return;
                }
                int i8 = mc8Var2.f0;
                if (i3 < i8 || i3 >= mc8Var2.g0) {
                    return;
                }
                int i9 = i3 - i8;
                if (mc8Var2.O == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        mc8Var2.n = 0L;
                        mc8Var2.h = -1;
                        mc8Var2.M = null;
                        mc8Var2.r = null;
                        mc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        mc8Var2.n = 0L;
                        mc8Var2.h = -1;
                        mc8Var2.M = null;
                        mc8Var2.r = gj7.q0(tL_starGiftUnique);
                        mc8Var2.s = null;
                    }
                    mc8Var2.j(true);
                    mc8Var2.i();
                    mc8Var2.f(true);
                    lc8 lc8Var3 = mc8Var2.H;
                    if (lc8Var3 != null) {
                        lc8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (mc8Var2.N == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    mc8Var2.n = 0L;
                    mc8Var2.h = -1;
                    mc8Var2.r = null;
                    mc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    mc8Var2.n = 0L;
                    mc8Var2.h = -1;
                    mc8Var2.r = gj7.q0(tL_starGiftUnique2);
                    mc8Var2.s = null;
                }
                mc8Var2.M = tL_starGiftUnique2;
                mc8Var2.j(true);
                mc8Var2.i();
                mc8Var2.f(true);
                lc8 lc8Var4 = mc8Var2.H;
                if (lc8Var4 != null) {
                    lc8Var4.b(true);
                }
            }
        });
        cc8Var.l(new gc8(this, i));
        addView(cc8Var, nqh.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new so2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = ki6.M0(uc8Var.a ? 2131752368 : 2131743204, null);
        this.S = M0;
        this.R = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.T = ki6.M0(2131743203, null);
        f(false);
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        cc8Var.setItemAnimator(qe3Var);
        View view = new View(getContext());
        this.x = view;
        rn0 rn0Var = new rn0(kn0Var.c(view, null, false));
        rn0Var.b(-nm.M(24.0f), true);
        rn0Var.K = yv7.w3;
        view.setBackground(rn0Var);
        addView(view, nqh.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) uc8Var).currentAccount;
            wieVar4 = ((e) uc8Var).resourceProvider;
            this.a = new rc8(i2, 0L, wieVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            rn0 rn0Var2 = new rn0(kn0Var.c(view2, null, false));
            rn0Var2.b(-nm.M(16.0f), false);
            view2.setBackground(rn0Var2);
            addView(view2, nqh.e(-1, 16, 55));
            Context context4 = getContext();
            jr5Var = ((e) uc8Var).parentLayout;
            wieVar = ((e) uc8Var).resourceProvider;
            hc8 hc8Var = new hc8(context4, jr5Var, 3, 0L, wieVar);
            this.w = hc8Var;
            hc8Var.setImportantForAccessibility(4);
            hc8Var.y = uc8Var;
            hc8Var.setClipToOutline(true);
            float M = nm.M(16.0f);
            hk hkVar = xef.a;
            hc8Var.setOutlineProvider(new vef(0, M));
            addView(hc8Var, nqh.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        wieVar2 = ((e) uc8Var).resourceProvider;
        tc8 tc8Var = new tc8(context5, wieVar2);
        this.I = tc8Var;
        in0 c = uc8Var.I.c(tc8Var, null, false);
        wieVar3 = ((e) uc8Var).resourceProvider;
        nn0 nn0Var = new nn0(wieVar3);
        nn0Var.e = new jz((byte) 22);
        nn0Var.f(0, 0);
        nn0Var.e(0, 0);
        nn0Var.d(0, 0);
        c.q(nn0Var);
        c.s(nm.M(18.0f));
        c.V.e = true;
        tc8Var.L = c;
        tc8Var.K = c;
        tc8Var.J = new bc8(this, b);
        tc8Var.setVisibility(4);
        addView(tc8Var, nqh.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, nqh.e(-1, -2, 55));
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
        uc8 uc8Var = this.t0;
        boolean z = uc8Var.a;
        boolean z2 = this.q0;
        if (!z) {
            qzc f = uc8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : n6f.f(f));
                    ?? r2 = this.n == n6f.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : n6f.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : n6f.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean M0 = uc8.M0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !M0) {
                    }
                }
            }
            return false;
        }
        tub O0 = uc8Var.getMessagesController().O0(0L);
        if (O0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == pe2.F(O0) && this.n == pe2.G(O0)) {
                    TLRPC.PeerColor peerColor2 = O0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (O0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : pe2.I(O0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = O0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !uc8.M0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        cc8 cc8Var = this.b;
        if (cc8Var != null) {
            for (int i = 0; i < cc8Var.getChildCount(); i++) {
                if (cc8Var.getChildAt(i) instanceof kp4) {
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
        boolean z = this.q0;
        uc8 uc8Var = this.t0;
        if (z) {
            qzc f = uc8Var.getUserConfig().f();
            this.h = n6f.f(f);
            this.n = n6f.g(f);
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
            qzc f2 = uc8Var.getUserConfig().f();
            this.h = n6f.n(f2);
            this.n = n6f.o(f2);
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
        if (view != this.I || this.L) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public final void e() {
        int i;
        boolean z = this.L;
        cc8 cc8Var = this.b;
        if (z) {
            cc8Var.I0();
        }
        d();
        if (!z || (i = this.l0) < 0) {
            return;
        }
        this.c.g1(i, this.t0.f);
        cc8Var.post(new bc8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.M;
        uc8 uc8Var = this.t0;
        jf4 jf4Var = this.e;
        if (tL_starGiftUnique != null) {
            uk resellAmount = tL_starGiftUnique.getResellAmount(vk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                jf4Var.b = s7b.B1(s7b.d1(ki6.a0(null, null, 2131745707, tL_starGiftUnique.getResellAmount(vk.b).d()), true), true);
                jf4Var.c = s7b.b1(ki6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                jf4Var.b = s7b.b1(ki6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                jf4Var.c = null;
            }
        } else {
            jf4Var.b = (uc8Var.getUserConfig().p() || uc8Var.a) ? this.r != null ? this.T : this.S : this.R;
            jf4Var.c = null;
        }
        if (uc8Var.N0() == this) {
            uc8Var.V = this;
            uc8Var.U.i((CharSequence) jf4Var.b, z, true);
            uc8Var.U.g((SpannableStringBuilder) jf4Var.c, z);
        }
    }

    public final void g() {
        v61 v61Var = this.t0.U;
        if (v61Var != null) {
            v61Var.updateColors();
        }
        hc8 hc8Var = this.w;
        if (hc8Var != null) {
            hc8Var.invalidate();
        }
        j(true);
        nm.e0(this.b, new gb7(this, (byte) 11));
        tc8 tc8Var = this.I;
        if (tc8Var != null) {
            l(tc8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.t0.f;
        View view = this.x;
        tc8 tc8Var = this.I;
        if (tc8Var == null || (i = this.l0) < 0) {
            this.K = false;
            this.L = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (tc8Var != null) {
                tc8Var.setVisibility(4);
                boolean z = this.K;
                if (tc8Var.M != z) {
                    tc8Var.M = z;
                    tc8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        nd5 nd5Var = this.c;
        this.J = nd5Var.m(i);
        cc8 cc8Var = this.b;
        int paddingTop = cc8Var.getPaddingTop() + i2;
        int K0 = nd5Var.K0();
        View view2 = this.J;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.L = z2;
            this.K = !z2;
            tc8Var.setVisibility(0);
            tc8Var.setTranslationY((Math.max(this.J.getTop(), paddingTop) + cc8Var.getTop()) - tc8Var.getTop());
        } else if (K0 == -1 || K0 <= this.l0) {
            this.L = false;
            this.K = false;
            tc8Var.setVisibility(0);
            tc8Var.setTranslationY((nm.M(1.0f) + getHeight()) - tc8Var.getTop());
        } else {
            this.L = true;
            this.K = false;
            tc8Var.setVisibility(0);
            tc8Var.setTranslationY((cc8Var.getTop() + paddingTop) - tc8Var.getTop());
        }
        boolean z3 = this.K;
        if (tc8Var.M != z3) {
            tc8Var.M = z3;
            tc8Var.invalidate();
        }
        view.setTranslationY(this.L ? nm.M(36.0f) + i2 : 0.0f);
        cc8Var.invalidate();
        invalidate();
    }

    public final void i() {
        xa7 messageObject;
        hc8 hc8Var = this.w;
        if (hc8Var != null) {
            od2[] cells = hc8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                od2 od2Var = cells[i];
                if (od2Var != null && (messageObject = od2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    pc8 pc8Var = this.f;
                    if (pc8Var != null) {
                        messageObject.e1 = pc8Var.getColorId();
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
        uc8 uc8Var;
        vb8 vb8Var;
        int i;
        pc8 pc8Var = this.f;
        if (pc8Var != null) {
            pc8Var.a(this.h, z);
        }
        rc8 rc8Var = this.a;
        if (rc8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                rc8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                rc8Var.c(xi7.a(this.r), z);
                rc8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (fj3.z()) {
                    rc8Var.e(0L, false, z);
                } else {
                    qzc b2 = gj7.w1(b6f.w0).b2(0L);
                    rc8Var.e(b2 != null ? fj3.f(b2.emoji_status) : 0L, fj3.z(), z);
                }
                rc8Var.b(this.h, z);
                rc8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.q0;
        if (!z2 && (vb8Var = (uc8Var = this.t0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                vb8Var.c(xi7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) uc8Var).currentAccount;
                vb8Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.c0;
            k();
            int i3 = this.c0;
            fc8 fc8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    fc8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                fc8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            cc8 cc8Var = this.b;
            if (i4 >= cc8Var.getChildCount()) {
                return;
            }
            View childAt = cc8Var.getChildAt(i4);
            if (childAt instanceof zb8) {
                zb8 zb8Var = (zb8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                zb8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == zb8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == zb8Var.getGiftId()), true);
            } else if (childAt instanceof p45) {
                p45 p45Var = (p45) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                p45Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == p45Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == p45Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        uc8 uc8Var = this.t0;
        f5b f5bVar = uc8Var.b;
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
        f5b f5bVar2 = z ? uc8Var.c : f5bVar;
        if ((!z || z) && f5bVar2 != null) {
            ArrayList arrayList2 = f5bVar2.l;
            this.o0 = i + 1;
            this.l0 = i;
            if (this.O == null) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    TL_stars.StarGift starGift = ((dmc) arrayList2.get(i4)).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        arrayList.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                int i5 = this.o0;
                this.f0 = i5;
                this.o0 = arrayList.size() + i5;
                int size = arrayList.size() + this.j0;
                this.j0 = size;
                int i6 = this.o0;
                this.g0 = i6;
                if (f5bVar.i || !f5bVar.j) {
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
                    f5bVar2.a();
                }
            } else if (this.N != null) {
                i2 = ((e) uc8Var).currentAccount;
                long e = b6f.h(i2).e();
                for (int i10 = 0; i10 < this.N.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.N.e.get(i10);
                    if (fj3.n(tL_starGiftUnique.owner_id) != e && fj3.n(tL_starGiftUnique.host_id) != e) {
                        arrayList.add(tL_starGiftUnique);
                    }
                }
                int i11 = this.o0;
                this.f0 = i11;
                this.o0 = arrayList.size() + i11;
                int size2 = arrayList.size() + this.j0;
                this.j0 = size2;
                int i12 = this.o0;
                this.g0 = i12;
                dl9 dl9Var = this.N;
                if (dl9Var.z || !dl9Var.A) {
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
                    this.N.q(false);
                }
            }
            int i15 = this.o0;
            i = i15 + 1;
            this.o0 = i;
            this.k0 = i15;
        }
        this.o0 = i + 1;
        this.b0 = i;
        tc8 tc8Var = this.I;
        if (tc8Var != null) {
            tc8Var.post(new bc8(this, b));
        }
    }

    public final void l(tc8 tc8Var) {
        int i = aje.X5;
        uc8 uc8Var = this.t0;
        int themedColor = uc8Var.getThemedColor(i);
        uc8Var.getThemedColor(aje.U6);
        int themedColor2 = uc8Var.getThemedColor(aje.t6);
        int themedColor3 = uc8Var.getThemedColor(aje.A6);
        tc8Var.w.setColor(themedColor);
        tc8Var.y = aje.q1(0.06f, themedColor3);
        tc8Var.H = themedColor2;
        tc8Var.I = themedColor3;
        sc8 sc8Var = tc8Var.a;
        for (int i2 = 0; i2 < sc8Var.getChildCount(); i2++) {
            View childAt = sc8Var.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(U == tc8Var.d ? tc8Var.I : tc8Var.H);
                childAt.invalidate();
            }
        }
        sc8Var.invalidate();
        tc8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.q0;
        View view = this.x;
        cc8 cc8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            hc8 hc8Var = this.w;
            this.r0 = a.getCurrentActionBarHeight() + hc8Var.getMeasuredHeight() + nm.m;
            ((ViewGroup.MarginLayoutParams) hc8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + nm.m;
            ((ViewGroup.MarginLayoutParams) cc8Var.getLayoutParams()).topMargin = this.r0 - nm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - nm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.r0 - nm.M(16.0f);
            cc8Var.setPadding(cc8Var.getPaddingLeft(), nm.M(16.0f), cc8Var.getPaddingRight(), cc8Var.getPaddingBottom());
        } else {
            this.r0 = nm.M(230.0f) + nm.m;
            ((ViewGroup.MarginLayoutParams) cc8Var.getLayoutParams()).topMargin = this.r0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - nm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.r0;
        }
        super.onMeasure(i, i2);
    }
}
