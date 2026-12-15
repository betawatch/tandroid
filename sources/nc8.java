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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nc8 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public mc8 E;
    public final tc8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public ul9 K;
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
    public final sc8 a;
    public int a0;
    public final dc8 b;
    public int b0;
    public final yb5 c;
    public int c0;
    public final gc8 d;
    public int d0;
    public final oq4 e;
    public int e0;
    public qc8 f;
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
    public kc8 p0;
    public final /* synthetic */ uc8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final ic8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public nc8(uc8 uc8Var, Context context, final int i) {
        super(context);
        dr5 dr5Var;
        rxb rxbVar;
        rxb rxbVar2;
        rxb rxbVar3;
        int i2;
        rxb rxbVar4;
        this.q0 = uc8Var;
        this.e = new oq4((byte) 14);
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
        rxb resourceProvider = uc8Var.getResourceProvider();
        tm0 tm0Var = uc8Var.H;
        dc8 dc8Var = new dc8(this, context2, resourceProvider, i);
        this.b = dc8Var;
        dc8Var.setClipToPadding(false);
        dc8Var.setSections(true);
        ((ve3) dc8Var.getItemAnimator()).m = false;
        getContext();
        yb5 yb5Var = new yb5(3);
        this.c = yb5Var;
        yb5Var.O = new is1(this, (byte) 11);
        dc8Var.i(new ks(this, (byte) 9));
        dc8Var.setLayoutManager(yb5Var);
        gc8 gc8Var = new gc8(this, context, i);
        this.d = gc8Var;
        dc8Var.setAdapter(gc8Var);
        dc8Var.setOnItemClickListener(new of9() { // from class: bc8
            @Override // of9
            public final void c(int i3, View view) {
                sc8 sc8Var;
                nc8 nc8Var;
                int i4;
                int i5;
                nc8 nc8Var2 = nc8.this;
                uc8 uc8Var2 = nc8Var2.q0;
                ArrayList arrayList = nc8Var2.m0;
                if (view instanceof mc8) {
                    mc8 mc8Var = (mc8) view;
                    boolean z = nc8Var2.n0;
                    if (nc8Var2.p0 == null) {
                        om omVar = mc8Var.c;
                        y9a[] y9aVarArr = new y9a[1];
                        float M = bm.M(330.0f);
                        Point point = bm.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                        if (omVar != null) {
                            omVar.f();
                            mc8Var.c();
                            Rect rect = bm.Q;
                            rect.set(omVar.getBounds());
                            i5 = z ? (bm.M(12.0f) + (-rect.centerY())) - min : (-(mc8Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                            i4 = bm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        jc8 jc8Var = new jc8(nc8Var2, uc8Var2, nc8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, uc8Var2.getResourceProvider(), z ? 24 : 16, mc8Var.a(), mc8Var, y9aVarArr);
                        jc8Var.h1 = true;
                        long j = nc8Var2.n;
                        jc8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        jc8Var.setSaveState(3);
                        jc8Var.y(omVar, mc8Var);
                        kc8 kc8Var = new kc8(nc8Var2, jc8Var);
                        nc8Var2.p0 = kc8Var;
                        y9aVarArr[0] = kc8Var;
                        kc8Var.showAsDropDown(mc8Var, 0, i6, (fi6.a0 ? 3 : 5) | 48);
                        y9aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = nc8Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    nc8Var2.h = -1;
                    nc8Var2.n = 0L;
                    nc8Var2.r = null;
                    nc8Var2.s = null;
                    nc8Var2.J = null;
                    nc8Var2.i();
                    if (!z2) {
                        uc8Var2.h.i();
                    }
                    mc8 mc8Var2 = nc8Var2.E;
                    if (mc8Var2 != null) {
                        mc8Var2.b(true);
                    }
                    nc8Var2.j(true);
                    nc8Var2.f(true);
                    nc8 nc8Var3 = uc8Var2.n;
                    if (nc8Var3 == null || (sc8Var = nc8Var3.a) == null || (nc8Var = uc8Var2.h) == null) {
                        return;
                    }
                    sc8Var.a(nc8Var.h);
                    return;
                }
                int i8 = nc8Var2.c0;
                if (i3 < i8 || i3 >= nc8Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (nc8Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        nc8Var2.n = 0L;
                        nc8Var2.h = -1;
                        nc8Var2.J = null;
                        nc8Var2.r = null;
                        nc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        nc8Var2.n = 0L;
                        nc8Var2.h = -1;
                        nc8Var2.J = null;
                        nc8Var2.r = ij7.p0(tL_starGiftUnique);
                        nc8Var2.s = null;
                    }
                    nc8Var2.j(true);
                    nc8Var2.i();
                    nc8Var2.f(true);
                    mc8 mc8Var3 = nc8Var2.E;
                    if (mc8Var3 != null) {
                        mc8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (nc8Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    nc8Var2.n = 0L;
                    nc8Var2.h = -1;
                    nc8Var2.r = null;
                    nc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    nc8Var2.n = 0L;
                    nc8Var2.h = -1;
                    nc8Var2.r = ij7.p0(tL_starGiftUnique2);
                    nc8Var2.s = null;
                }
                nc8Var2.J = tL_starGiftUnique2;
                nc8Var2.j(true);
                nc8Var2.i();
                nc8Var2.f(true);
                mc8 mc8Var4 = nc8Var2.E;
                if (mc8Var4 != null) {
                    mc8Var4.b(true);
                }
            }
        });
        dc8Var.k(new hc8(this, i));
        addView(dc8Var, x2f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new ip2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = fi6.M0(uc8Var.a ? 2131752403 : 2131743313, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = fi6.M0(2131743312, null);
        f(false);
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        dc8Var.setItemAnimator(ve3Var);
        View view = new View(getContext());
        this.x = view;
        an0 an0Var = new an0(tm0Var.c(view, null, false));
        an0Var.b(-bm.M(24.0f), true);
        an0Var.H = ov7.w3;
        view.setBackground(an0Var);
        addView(view, x2f.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) uc8Var).currentAccount;
            rxbVar4 = ((e) uc8Var).resourceProvider;
            this.a = new sc8(i2, 0L, rxbVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            an0 an0Var2 = new an0(tm0Var.c(view2, null, false));
            an0Var2.b(-bm.M(16.0f), false);
            view2.setBackground(an0Var2);
            addView(view2, x2f.e(-1, 16, 55));
            Context context4 = getContext();
            dr5Var = ((e) uc8Var).parentLayout;
            rxbVar = ((e) uc8Var).resourceProvider;
            ic8 ic8Var = new ic8(context4, dr5Var, 3, 0L, rxbVar);
            this.w = ic8Var;
            ic8Var.setImportantForAccessibility(4);
            ic8Var.y = uc8Var;
            ic8Var.setClipToOutline(true);
            float M = bm.M(16.0f);
            sj sjVar = zrc.a;
            ic8Var.setOutlineProvider(new xrc(0, M));
            addView(ic8Var, x2f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        rxbVar2 = ((e) uc8Var).resourceProvider;
        tc8 tc8Var = new tc8(context5, rxbVar2);
        this.F = tc8Var;
        rm0 c = uc8Var.F.c(tc8Var, null, false);
        rxbVar3 = ((e) uc8Var).resourceProvider;
        xm0 xm0Var = new xm0(rxbVar3);
        xm0Var.e = new g10((byte) 19);
        xm0Var.d(0, 0);
        xm0Var.c(0, 0);
        xm0Var.b(0, 0);
        c.q(xm0Var);
        c.s(bm.M(18.0f));
        c.T.e = true;
        tc8Var.I = c;
        tc8Var.H = c;
        tc8Var.G = new cc8(this, b);
        tc8Var.setVisibility(4);
        addView(tc8Var, x2f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, x2f.e(-1, -2, 55));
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
        uc8 uc8Var = this.q0;
        boolean z = uc8Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = uc8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : klc.f(f));
                    ?? r2 = this.n == klc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : klc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : klc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean F0 = uc8.F0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !F0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = uc8Var.getMessagesController().M0(0L);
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
                if (j != r3 || !uc8.F0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        dc8 dc8Var = this.b;
        if (dc8Var != null) {
            for (int i = 0; i < dc8Var.getChildCount(); i++) {
                if (dc8Var.getChildAt(i) instanceof oo4) {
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
        uc8 uc8Var = this.q0;
        if (z) {
            TLRPC.User f = uc8Var.getUserConfig().f();
            this.h = klc.f(f);
            this.n = klc.g(f);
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
            TLRPC.User f2 = uc8Var.getUserConfig().f();
            this.h = klc.n(f2);
            this.n = klc.o(f2);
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
        dc8 dc8Var = this.b;
        if (z) {
            dc8Var.H0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        dc8Var.post(new cc8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        uc8 uc8Var = this.q0;
        oq4 oq4Var = this.e;
        if (tL_starGiftUnique != null) {
            ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                oq4Var.b = g9b.u1(g9b.W0(fi6.a0(null, null, 2131745785, tL_starGiftUnique.getResellAmount(jk.b).d()), true), true);
                oq4Var.c = g9b.U0(fi6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                oq4Var.b = g9b.U0(fi6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                oq4Var.c = null;
            }
        } else {
            oq4Var.b = (uc8Var.getUserConfig().p() || uc8Var.a) ? this.r != null ? this.Q : this.P : this.O;
            oq4Var.c = null;
        }
        if (uc8Var.G0() == this) {
            uc8Var.S = this;
            uc8Var.R.i((CharSequence) oq4Var.b, z, true);
            uc8Var.R.g((SpannableStringBuilder) oq4Var.c, z);
        }
    }

    public final void g() {
        o61 o61Var = this.q0.R;
        if (o61Var != null) {
            o61Var.updateColors();
        }
        ic8 ic8Var = this.w;
        if (ic8Var != null) {
            ic8Var.invalidate();
        }
        j(true);
        bm.e0(this.b, new lc7(this, (byte) 10));
        tc8 tc8Var = this.F;
        if (tc8Var != null) {
            l(tc8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        tc8 tc8Var = this.F;
        if (tc8Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (tc8Var != null) {
                tc8Var.setVisibility(4);
                boolean z = this.H;
                if (tc8Var.J != z) {
                    tc8Var.J = z;
                    tc8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        yb5 yb5Var = this.c;
        this.G = yb5Var.m(i);
        dc8 dc8Var = this.b;
        int paddingTop = dc8Var.getPaddingTop() + i2;
        int K0 = yb5Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            tc8Var.setVisibility(0);
            tc8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + dc8Var.getTop()) - tc8Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            tc8Var.setVisibility(0);
            tc8Var.setTranslationY((bm.M(1.0f) + getHeight()) - tc8Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            tc8Var.setVisibility(0);
            tc8Var.setTranslationY((dc8Var.getTop() + paddingTop) - tc8Var.getTop());
        }
        boolean z3 = this.H;
        if (tc8Var.J != z3) {
            tc8Var.J = z3;
            tc8Var.invalidate();
        }
        view.setTranslationY(this.I ? bm.M(36.0f) + i2 : 0.0f);
        dc8Var.invalidate();
        invalidate();
    }

    public final void i() {
        xa7 messageObject;
        ic8 ic8Var = this.w;
        if (ic8Var != null) {
            yd2[] cells = ic8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                yd2 yd2Var = cells[i];
                if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    qc8 qc8Var = this.f;
                    if (qc8Var != null) {
                        messageObject.e1 = qc8Var.getColorId();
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
        wb8 wb8Var;
        int i;
        qc8 qc8Var = this.f;
        if (qc8Var != null) {
            qc8Var.a(this.h, z);
        }
        sc8 sc8Var = this.a;
        if (sc8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                sc8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                sc8Var.c(xi7.a(this.r), z);
                sc8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (ri3.z()) {
                    sc8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = ij7.s1(wkc.t0).X1(0L);
                    sc8Var.e(X1 != null ? ri3.f(X1.emoji_status) : 0L, ri3.z(), z);
                }
                sc8Var.b(this.h, z);
                sc8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (wb8Var = (uc8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                wb8Var.c(xi7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) uc8Var).currentAccount;
                wb8Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            gc8 gc8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    gc8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                gc8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            dc8 dc8Var = this.b;
            if (i4 >= dc8Var.getChildCount()) {
                return;
            }
            View childAt = dc8Var.getChildAt(i4);
            if (childAt instanceof ac8) {
                ac8 ac8Var = (ac8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                ac8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == ac8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == ac8Var.getGiftId()), true);
            } else if (childAt instanceof h35) {
                h35 h35Var = (h35) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                h35Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == h35Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == h35Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        uc8 uc8Var = this.q0;
        r6b r6bVar = uc8Var.b;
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
        r6b r6bVar2 = z ? uc8Var.c : r6bVar;
        if ((!z || z) && r6bVar2 != null) {
            ArrayList arrayList2 = r6bVar2.l;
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
                if (r6bVar.i || !r6bVar.j) {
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
                    r6bVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) uc8Var).currentAccount;
                long e = wkc.h(i2).e();
                for (int i10 = 0; i10 < this.K.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i10);
                    if (ri3.n(tL_starGiftUnique.owner_id) != e && ri3.n(tL_starGiftUnique.host_id) != e) {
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
                ul9 ul9Var = this.K;
                if (ul9Var.y || !ul9Var.z) {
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
        tc8 tc8Var = this.F;
        if (tc8Var != null) {
            tc8Var.post(new cc8(this, b));
        }
    }

    public final void l(tc8 tc8Var) {
        int i = vxb.X5;
        uc8 uc8Var = this.q0;
        int themedColor = uc8Var.getThemedColor(i);
        uc8Var.getThemedColor(vxb.U6);
        int themedColor2 = uc8Var.getThemedColor(vxb.t6);
        int themedColor3 = uc8Var.getThemedColor(vxb.A6);
        tc8Var.w.setColor(themedColor);
        tc8Var.y = vxb.p1(0.06f, themedColor3);
        tc8Var.E = themedColor2;
        tc8Var.F = themedColor3;
        cv cvVar = tc8Var.a;
        for (int i2 = 0; i2 < cvVar.getChildCount(); i2++) {
            View childAt = cvVar.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(T == tc8Var.d ? tc8Var.F : tc8Var.E);
                childAt.invalidate();
            }
        }
        cvVar.invalidate();
        tc8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        dc8 dc8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            ic8 ic8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + ic8Var.getMeasuredHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) ic8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) dc8Var.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            dc8Var.setPadding(dc8Var.getPaddingLeft(), bm.M(16.0f), dc8Var.getPaddingRight(), dc8Var.getPaddingBottom());
        } else {
            this.o0 = bm.M(230.0f) + bm.m;
            ((ViewGroup.MarginLayoutParams) dc8Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
