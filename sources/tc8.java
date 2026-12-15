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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tc8 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public sc8 E;
    public final zc8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public am9 K;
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
    public final yc8 a;
    public int a0;
    public final jc8 b;
    public int b0;
    public final dc5 c;
    public int c0;
    public final mc8 d;
    public int d0;
    public final rq4 e;
    public int e0;
    public wc8 f;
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
    public qc8 p0;
    public final /* synthetic */ ad8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final oc8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public tc8(ad8 ad8Var, Context context, final int i) {
        super(context);
        ir5 ir5Var;
        cyb cybVar;
        cyb cybVar2;
        cyb cybVar3;
        int i2;
        cyb cybVar4;
        this.q0 = ad8Var;
        this.e = new rq4((byte) 14);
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
        byte b = 0;
        this.g0 = 0;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.m0 = new ArrayList();
        this.n0 = i;
        c();
        Context context2 = getContext();
        cyb resourceProvider = ad8Var.getResourceProvider();
        tm0 tm0Var = ad8Var.H;
        jc8 jc8Var = new jc8(this, context2, resourceProvider, i);
        this.b = jc8Var;
        jc8Var.setClipToPadding(false);
        jc8Var.setSections(true);
        ((ve3) jc8Var.getItemAnimator()).m = false;
        getContext();
        dc5 dc5Var = new dc5(3);
        this.c = dc5Var;
        dc5Var.O = new is1(this, (byte) 11);
        jc8Var.i(new ks(this, (byte) 9));
        jc8Var.setLayoutManager(dc5Var);
        mc8 mc8Var = new mc8(this, context, i);
        this.d = mc8Var;
        jc8Var.setAdapter(mc8Var);
        jc8Var.setOnItemClickListener(new uf9() { // from class: hc8
            @Override // uf9
            public final void c(int i3, View view) {
                yc8 yc8Var;
                tc8 tc8Var;
                int i4;
                int i5;
                tc8 tc8Var2 = tc8.this;
                ad8 ad8Var2 = tc8Var2.q0;
                ArrayList arrayList = tc8Var2.m0;
                if (view instanceof sc8) {
                    sc8 sc8Var = (sc8) view;
                    boolean z = tc8Var2.n0;
                    if (tc8Var2.p0 == null) {
                        om omVar = sc8Var.c;
                        eaa[] eaaVarArr = new eaa[1];
                        float M = bm.M(330.0f);
                        Point point = bm.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                        if (omVar != null) {
                            omVar.f();
                            sc8Var.c();
                            Rect rect = bm.Q;
                            rect.set(omVar.getBounds());
                            i5 = z ? (bm.M(12.0f) + (-rect.centerY())) - min : (-(sc8Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                            i4 = bm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        pc8 pc8Var = new pc8(tc8Var2, ad8Var2, tc8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, ad8Var2.getResourceProvider(), z ? 24 : 16, sc8Var.a(), sc8Var, eaaVarArr);
                        pc8Var.h1 = true;
                        long j = tc8Var2.n;
                        pc8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        pc8Var.setSaveState(3);
                        pc8Var.y(omVar, sc8Var);
                        qc8 qc8Var = new qc8(tc8Var2, pc8Var);
                        tc8Var2.p0 = qc8Var;
                        eaaVarArr[0] = qc8Var;
                        qc8Var.showAsDropDown(sc8Var, 0, i6, (ki6.a0 ? 3 : 5) | 48);
                        eaaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = tc8Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    tc8Var2.h = -1;
                    tc8Var2.n = 0L;
                    tc8Var2.r = null;
                    tc8Var2.s = null;
                    tc8Var2.J = null;
                    tc8Var2.i();
                    if (!z2) {
                        ad8Var2.h.i();
                    }
                    sc8 sc8Var2 = tc8Var2.E;
                    if (sc8Var2 != null) {
                        sc8Var2.b(true);
                    }
                    tc8Var2.j(true);
                    tc8Var2.f(true);
                    tc8 tc8Var3 = ad8Var2.n;
                    if (tc8Var3 == null || (yc8Var = tc8Var3.a) == null || (tc8Var = ad8Var2.h) == null) {
                        return;
                    }
                    yc8Var.a(tc8Var.h);
                    return;
                }
                int i8 = tc8Var2.c0;
                if (i3 < i8 || i3 >= tc8Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (tc8Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        tc8Var2.n = 0L;
                        tc8Var2.h = -1;
                        tc8Var2.J = null;
                        tc8Var2.r = null;
                        tc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        tc8Var2.n = 0L;
                        tc8Var2.h = -1;
                        tc8Var2.J = null;
                        tc8Var2.r = oj7.p0(tL_starGiftUnique);
                        tc8Var2.s = null;
                    }
                    tc8Var2.j(true);
                    tc8Var2.i();
                    tc8Var2.f(true);
                    sc8 sc8Var3 = tc8Var2.E;
                    if (sc8Var3 != null) {
                        sc8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (tc8Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    tc8Var2.n = 0L;
                    tc8Var2.h = -1;
                    tc8Var2.r = null;
                    tc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    tc8Var2.n = 0L;
                    tc8Var2.h = -1;
                    tc8Var2.r = oj7.p0(tL_starGiftUnique2);
                    tc8Var2.s = null;
                }
                tc8Var2.J = tL_starGiftUnique2;
                tc8Var2.j(true);
                tc8Var2.i();
                tc8Var2.f(true);
                sc8 sc8Var4 = tc8Var2.E;
                if (sc8Var4 != null) {
                    sc8Var4.b(true);
                }
            }
        });
        jc8Var.k(new nc8(this, i));
        addView(jc8Var, l3f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new ip2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = ki6.M0(ad8Var.a ? 2131752403 : 2131743313, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = ki6.M0(2131743312, null);
        f(false);
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        jc8Var.setItemAnimator(ve3Var);
        View view = new View(getContext());
        this.x = view;
        an0 an0Var = new an0(tm0Var.c(view, null, false));
        an0Var.b(-bm.M(24.0f), true);
        an0Var.H = uv7.w3;
        view.setBackground(an0Var);
        addView(view, l3f.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) ad8Var).currentAccount;
            cybVar4 = ((e) ad8Var).resourceProvider;
            this.a = new yc8(i2, 0L, cybVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            an0 an0Var2 = new an0(tm0Var.c(view2, null, false));
            an0Var2.b(-bm.M(16.0f), false);
            view2.setBackground(an0Var2);
            addView(view2, l3f.e(-1, 16, 55));
            Context context4 = getContext();
            ir5Var = ((e) ad8Var).parentLayout;
            cybVar = ((e) ad8Var).resourceProvider;
            oc8 oc8Var = new oc8(context4, ir5Var, 3, 0L, cybVar);
            this.w = oc8Var;
            oc8Var.setImportantForAccessibility(4);
            oc8Var.y = ad8Var;
            oc8Var.setClipToOutline(true);
            float M = bm.M(16.0f);
            sj sjVar = lsc.a;
            oc8Var.setOutlineProvider(new jsc(0, M));
            addView(oc8Var, l3f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        cybVar2 = ((e) ad8Var).resourceProvider;
        zc8 zc8Var = new zc8(context5, cybVar2);
        this.F = zc8Var;
        rm0 c = ad8Var.F.c(zc8Var, null, false);
        cybVar3 = ((e) ad8Var).resourceProvider;
        xm0 xm0Var = new xm0(cybVar3);
        xm0Var.e = new g10((byte) 19);
        xm0Var.d(0, 0);
        xm0Var.c(0, 0);
        xm0Var.b(0, 0);
        c.q(xm0Var);
        c.s(bm.M(18.0f));
        c.T.e = true;
        zc8Var.I = c;
        zc8Var.H = c;
        zc8Var.G = new ic8(this, b);
        zc8Var.setVisibility(4);
        addView(zc8Var, l3f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, l3f.e(-1, -2, 55));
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
        ad8 ad8Var = this.q0;
        boolean z = ad8Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = ad8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : wlc.f(f));
                    ?? r2 = this.n == wlc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : wlc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : wlc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean F0 = ad8.F0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !F0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = ad8Var.getMessagesController().M0(0L);
        if (M0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == bf2.F(M0) && this.n == bf2.G(M0)) {
                    TLRPC.PeerColor peerColor2 = M0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : bf2.I(M0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = M0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !ad8.F0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        jc8 jc8Var = this.b;
        if (jc8Var != null) {
            for (int i = 0; i < jc8Var.getChildCount(); i++) {
                if (jc8Var.getChildAt(i) instanceof ro4) {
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
        ad8 ad8Var = this.q0;
        if (z) {
            TLRPC.User f = ad8Var.getUserConfig().f();
            this.h = wlc.f(f);
            this.n = wlc.g(f);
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
            TLRPC.User f2 = ad8Var.getUserConfig().f();
            this.h = wlc.n(f2);
            this.n = wlc.o(f2);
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
        jc8 jc8Var = this.b;
        if (z) {
            jc8Var.H0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        jc8Var.post(new ic8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        ad8 ad8Var = this.q0;
        rq4 rq4Var = this.e;
        if (tL_starGiftUnique != null) {
            ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                rq4Var.b = m9b.u1(m9b.W0(ki6.a0(null, null, 2131745785, tL_starGiftUnique.getResellAmount(jk.b).d()), true), true);
                rq4Var.c = m9b.U0(ki6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                rq4Var.b = m9b.U0(ki6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                rq4Var.c = null;
            }
        } else {
            rq4Var.b = (ad8Var.getUserConfig().p() || ad8Var.a) ? this.r != null ? this.Q : this.P : this.O;
            rq4Var.c = null;
        }
        if (ad8Var.G0() == this) {
            ad8Var.S = this;
            ad8Var.R.i((CharSequence) rq4Var.b, z, true);
            ad8Var.R.g((SpannableStringBuilder) rq4Var.c, z);
        }
    }

    public final void g() {
        o61 o61Var = this.q0.R;
        if (o61Var != null) {
            o61Var.updateColors();
        }
        oc8 oc8Var = this.w;
        if (oc8Var != null) {
            oc8Var.invalidate();
        }
        j(true);
        bm.e0(this.b, new ob7(this, (byte) 11));
        zc8 zc8Var = this.F;
        if (zc8Var != null) {
            l(zc8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        zc8 zc8Var = this.F;
        if (zc8Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (zc8Var != null) {
                zc8Var.setVisibility(4);
                boolean z = this.H;
                if (zc8Var.J != z) {
                    zc8Var.J = z;
                    zc8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        dc5 dc5Var = this.c;
        this.G = dc5Var.m(i);
        jc8 jc8Var = this.b;
        int paddingTop = jc8Var.getPaddingTop() + i2;
        int K0 = dc5Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            zc8Var.setVisibility(0);
            zc8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + jc8Var.getTop()) - zc8Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            zc8Var.setVisibility(0);
            zc8Var.setTranslationY((bm.M(1.0f) + getHeight()) - zc8Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            zc8Var.setVisibility(0);
            zc8Var.setTranslationY((jc8Var.getTop() + paddingTop) - zc8Var.getTop());
        }
        boolean z3 = this.H;
        if (zc8Var.J != z3) {
            zc8Var.J = z3;
            zc8Var.invalidate();
        }
        view.setTranslationY(this.I ? bm.M(36.0f) + i2 : 0.0f);
        jc8Var.invalidate();
        invalidate();
    }

    public final void i() {
        db7 messageObject;
        oc8 oc8Var = this.w;
        if (oc8Var != null) {
            yd2[] cells = oc8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                yd2 yd2Var = cells[i];
                if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    wc8 wc8Var = this.f;
                    if (wc8Var != null) {
                        messageObject.e1 = wc8Var.getColorId();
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
        ad8 ad8Var;
        cc8 cc8Var;
        int i;
        wc8 wc8Var = this.f;
        if (wc8Var != null) {
            wc8Var.a(this.h, z);
        }
        yc8 yc8Var = this.a;
        if (yc8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                yc8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                yc8Var.c(dj7.a(this.r), z);
                yc8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (si3.z()) {
                    yc8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = oj7.s1(ilc.t0).X1(0L);
                    yc8Var.e(X1 != null ? si3.f(X1.emoji_status) : 0L, si3.z(), z);
                }
                yc8Var.b(this.h, z);
                yc8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (cc8Var = (ad8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                cc8Var.c(dj7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) ad8Var).currentAccount;
                cc8Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            mc8 mc8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    mc8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                mc8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            jc8 jc8Var = this.b;
            if (i4 >= jc8Var.getChildCount()) {
                return;
            }
            View childAt = jc8Var.getChildAt(i4);
            if (childAt instanceof gc8) {
                gc8 gc8Var = (gc8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                gc8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == gc8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == gc8Var.getGiftId()), true);
            } else if (childAt instanceof m35) {
                m35 m35Var = (m35) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                m35Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == m35Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == m35Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        ad8 ad8Var = this.q0;
        x6b x6bVar = ad8Var.b;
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
        x6b x6bVar2 = z ? ad8Var.c : x6bVar;
        if ((!z || z) && x6bVar2 != null) {
            ArrayList arrayList2 = x6bVar2.l;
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
                if (x6bVar.i || !x6bVar.j) {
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
                    x6bVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) ad8Var).currentAccount;
                long e = ilc.h(i2).e();
                for (int i10 = 0; i10 < this.K.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i10);
                    if (si3.n(tL_starGiftUnique.owner_id) != e && si3.n(tL_starGiftUnique.host_id) != e) {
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
                am9 am9Var = this.K;
                if (am9Var.y || !am9Var.z) {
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
                    this.K.q(false);
                }
            }
            int i15 = this.l0;
            i = i15 + 1;
            this.l0 = i;
            this.h0 = i15;
        }
        this.l0 = i + 1;
        this.V = i;
        zc8 zc8Var = this.F;
        if (zc8Var != null) {
            zc8Var.post(new ic8(this, b));
        }
    }

    public final void l(zc8 zc8Var) {
        int i = gyb.X5;
        ad8 ad8Var = this.q0;
        int themedColor = ad8Var.getThemedColor(i);
        ad8Var.getThemedColor(gyb.U6);
        int themedColor2 = ad8Var.getThemedColor(gyb.t6);
        int themedColor3 = ad8Var.getThemedColor(gyb.A6);
        zc8Var.w.setColor(themedColor);
        zc8Var.y = gyb.p1(0.06f, themedColor3);
        zc8Var.E = themedColor2;
        zc8Var.F = themedColor3;
        cv cvVar = zc8Var.a;
        for (int i2 = 0; i2 < cvVar.getChildCount(); i2++) {
            View childAt = cvVar.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(T == zc8Var.d ? zc8Var.F : zc8Var.E);
                childAt.invalidate();
            }
        }
        cvVar.invalidate();
        zc8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        jc8 jc8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            oc8 oc8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + oc8Var.getMeasuredHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) oc8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) jc8Var.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            jc8Var.setPadding(jc8Var.getPaddingLeft(), bm.M(16.0f), jc8Var.getPaddingRight(), jc8Var.getPaddingBottom());
        } else {
            this.o0 = bm.M(230.0f) + bm.m;
            ((ViewGroup.MarginLayoutParams) jc8Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
