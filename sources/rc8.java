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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rc8 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public qc8 E;
    public final xc8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public yl9 K;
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
    public final wc8 a;
    public int a0;
    public final hc8 b;
    public int b0;
    public final bc5 c;
    public int c0;
    public final kc8 d;
    public int d0;
    public final rq4 e;
    public int e0;
    public uc8 f;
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
    public oc8 p0;
    public final /* synthetic */ yc8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final mc8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public rc8(yc8 yc8Var, Context context, final int i) {
        super(context);
        gr5 gr5Var;
        ayb aybVar;
        ayb aybVar2;
        ayb aybVar3;
        int i2;
        ayb aybVar4;
        this.q0 = yc8Var;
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
        ayb resourceProvider = yc8Var.getResourceProvider();
        tm0 tm0Var = yc8Var.H;
        hc8 hc8Var = new hc8(this, context2, resourceProvider, i);
        this.b = hc8Var;
        hc8Var.setClipToPadding(false);
        hc8Var.setSections(true);
        ((ve3) hc8Var.getItemAnimator()).m = false;
        getContext();
        bc5 bc5Var = new bc5(3);
        this.c = bc5Var;
        bc5Var.O = new is1(this, (byte) 11);
        hc8Var.i(new ks(this, (byte) 9));
        hc8Var.setLayoutManager(bc5Var);
        kc8 kc8Var = new kc8(this, context, i);
        this.d = kc8Var;
        hc8Var.setAdapter(kc8Var);
        hc8Var.setOnItemClickListener(new sf9() { // from class: fc8
            @Override // sf9
            public final void c(int i3, View view) {
                wc8 wc8Var;
                rc8 rc8Var;
                int i4;
                int i5;
                rc8 rc8Var2 = rc8.this;
                yc8 yc8Var2 = rc8Var2.q0;
                ArrayList arrayList = rc8Var2.m0;
                if (view instanceof qc8) {
                    qc8 qc8Var = (qc8) view;
                    boolean z = rc8Var2.n0;
                    if (rc8Var2.p0 == null) {
                        om omVar = qc8Var.c;
                        caa[] caaVarArr = new caa[1];
                        float M = bm.M(330.0f);
                        Point point = bm.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                        if (omVar != null) {
                            omVar.f();
                            qc8Var.c();
                            Rect rect = bm.Q;
                            rect.set(omVar.getBounds());
                            i5 = z ? (bm.M(12.0f) + (-rect.centerY())) - min : (-(qc8Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                            i4 = bm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        nc8 nc8Var = new nc8(rc8Var2, yc8Var2, rc8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, yc8Var2.getResourceProvider(), z ? 24 : 16, qc8Var.a(), qc8Var, caaVarArr);
                        nc8Var.h1 = true;
                        long j = rc8Var2.n;
                        nc8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        nc8Var.setSaveState(3);
                        nc8Var.y(omVar, qc8Var);
                        oc8 oc8Var = new oc8(rc8Var2, nc8Var);
                        rc8Var2.p0 = oc8Var;
                        caaVarArr[0] = oc8Var;
                        oc8Var.showAsDropDown(qc8Var, 0, i6, (ii6.a0 ? 3 : 5) | 48);
                        caaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = rc8Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    rc8Var2.h = -1;
                    rc8Var2.n = 0L;
                    rc8Var2.r = null;
                    rc8Var2.s = null;
                    rc8Var2.J = null;
                    rc8Var2.i();
                    if (!z2) {
                        yc8Var2.h.i();
                    }
                    qc8 qc8Var2 = rc8Var2.E;
                    if (qc8Var2 != null) {
                        qc8Var2.b(true);
                    }
                    rc8Var2.j(true);
                    rc8Var2.f(true);
                    rc8 rc8Var3 = yc8Var2.n;
                    if (rc8Var3 == null || (wc8Var = rc8Var3.a) == null || (rc8Var = yc8Var2.h) == null) {
                        return;
                    }
                    wc8Var.a(rc8Var.h);
                    return;
                }
                int i8 = rc8Var2.c0;
                if (i3 < i8 || i3 >= rc8Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (rc8Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        rc8Var2.n = 0L;
                        rc8Var2.h = -1;
                        rc8Var2.J = null;
                        rc8Var2.r = null;
                        rc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        rc8Var2.n = 0L;
                        rc8Var2.h = -1;
                        rc8Var2.J = null;
                        rc8Var2.r = mj7.p0(tL_starGiftUnique);
                        rc8Var2.s = null;
                    }
                    rc8Var2.j(true);
                    rc8Var2.i();
                    rc8Var2.f(true);
                    qc8 qc8Var3 = rc8Var2.E;
                    if (qc8Var3 != null) {
                        qc8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (rc8Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    rc8Var2.n = 0L;
                    rc8Var2.h = -1;
                    rc8Var2.r = null;
                    rc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    rc8Var2.n = 0L;
                    rc8Var2.h = -1;
                    rc8Var2.r = mj7.p0(tL_starGiftUnique2);
                    rc8Var2.s = null;
                }
                rc8Var2.J = tL_starGiftUnique2;
                rc8Var2.j(true);
                rc8Var2.i();
                rc8Var2.f(true);
                qc8 qc8Var4 = rc8Var2.E;
                if (qc8Var4 != null) {
                    qc8Var4.b(true);
                }
            }
        });
        hc8Var.k(new lc8(this, i));
        addView(hc8Var, j3f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new ip2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = ii6.M0(yc8Var.a ? 2131752403 : 2131743313, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = ii6.M0(2131743312, null);
        f(false);
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        hc8Var.setItemAnimator(ve3Var);
        View view = new View(getContext());
        this.x = view;
        an0 an0Var = new an0(tm0Var.c(view, null, false));
        an0Var.b(-bm.M(24.0f), true);
        an0Var.H = sv7.w3;
        view.setBackground(an0Var);
        addView(view, j3f.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) yc8Var).currentAccount;
            aybVar4 = ((e) yc8Var).resourceProvider;
            this.a = new wc8(i2, 0L, aybVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            an0 an0Var2 = new an0(tm0Var.c(view2, null, false));
            an0Var2.b(-bm.M(16.0f), false);
            view2.setBackground(an0Var2);
            addView(view2, j3f.e(-1, 16, 55));
            Context context4 = getContext();
            gr5Var = ((e) yc8Var).parentLayout;
            aybVar = ((e) yc8Var).resourceProvider;
            mc8 mc8Var = new mc8(context4, gr5Var, 3, 0L, aybVar);
            this.w = mc8Var;
            mc8Var.setImportantForAccessibility(4);
            mc8Var.y = yc8Var;
            mc8Var.setClipToOutline(true);
            float M = bm.M(16.0f);
            sj sjVar = jsc.a;
            mc8Var.setOutlineProvider(new hsc(0, M));
            addView(mc8Var, j3f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        aybVar2 = ((e) yc8Var).resourceProvider;
        xc8 xc8Var = new xc8(context5, aybVar2);
        this.F = xc8Var;
        rm0 c = yc8Var.F.c(xc8Var, null, false);
        aybVar3 = ((e) yc8Var).resourceProvider;
        xm0 xm0Var = new xm0(aybVar3);
        xm0Var.e = new g10((byte) 19);
        xm0Var.d(0, 0);
        xm0Var.c(0, 0);
        xm0Var.b(0, 0);
        c.q(xm0Var);
        c.s(bm.M(18.0f));
        c.T.e = true;
        xc8Var.I = c;
        xc8Var.H = c;
        xc8Var.G = new gc8(this, b);
        xc8Var.setVisibility(4);
        addView(xc8Var, j3f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, j3f.e(-1, -2, 55));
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
        yc8 yc8Var = this.q0;
        boolean z = yc8Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = yc8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : tlc.f(f));
                    ?? r2 = this.n == tlc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : tlc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : tlc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean F0 = yc8.F0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !F0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = yc8Var.getMessagesController().M0(0L);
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
                if (j != r3 || !yc8.F0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        hc8 hc8Var = this.b;
        if (hc8Var != null) {
            for (int i = 0; i < hc8Var.getChildCount(); i++) {
                if (hc8Var.getChildAt(i) instanceof ro4) {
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
        yc8 yc8Var = this.q0;
        if (z) {
            TLRPC.User f = yc8Var.getUserConfig().f();
            this.h = tlc.f(f);
            this.n = tlc.g(f);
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
            TLRPC.User f2 = yc8Var.getUserConfig().f();
            this.h = tlc.n(f2);
            this.n = tlc.o(f2);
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
        hc8 hc8Var = this.b;
        if (z) {
            hc8Var.H0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        hc8Var.post(new gc8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        yc8 yc8Var = this.q0;
        rq4 rq4Var = this.e;
        if (tL_starGiftUnique != null) {
            ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                rq4Var.b = k9b.u1(k9b.W0(ii6.a0(null, null, 2131745785, tL_starGiftUnique.getResellAmount(jk.b).d()), true), true);
                rq4Var.c = k9b.U0(ii6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                rq4Var.b = k9b.U0(ii6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                rq4Var.c = null;
            }
        } else {
            rq4Var.b = (yc8Var.getUserConfig().p() || yc8Var.a) ? this.r != null ? this.Q : this.P : this.O;
            rq4Var.c = null;
        }
        if (yc8Var.G0() == this) {
            yc8Var.S = this;
            yc8Var.R.i((CharSequence) rq4Var.b, z, true);
            yc8Var.R.g((SpannableStringBuilder) rq4Var.c, z);
        }
    }

    public final void g() {
        o61 o61Var = this.q0.R;
        if (o61Var != null) {
            o61Var.updateColors();
        }
        mc8 mc8Var = this.w;
        if (mc8Var != null) {
            mc8Var.invalidate();
        }
        j(true);
        bm.e0(this.b, new mb7(this, (byte) 11));
        xc8 xc8Var = this.F;
        if (xc8Var != null) {
            l(xc8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        xc8 xc8Var = this.F;
        if (xc8Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (xc8Var != null) {
                xc8Var.setVisibility(4);
                boolean z = this.H;
                if (xc8Var.J != z) {
                    xc8Var.J = z;
                    xc8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        bc5 bc5Var = this.c;
        this.G = bc5Var.m(i);
        hc8 hc8Var = this.b;
        int paddingTop = hc8Var.getPaddingTop() + i2;
        int K0 = bc5Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            xc8Var.setVisibility(0);
            xc8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + hc8Var.getTop()) - xc8Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            xc8Var.setVisibility(0);
            xc8Var.setTranslationY((bm.M(1.0f) + getHeight()) - xc8Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            xc8Var.setVisibility(0);
            xc8Var.setTranslationY((hc8Var.getTop() + paddingTop) - xc8Var.getTop());
        }
        boolean z3 = this.H;
        if (xc8Var.J != z3) {
            xc8Var.J = z3;
            xc8Var.invalidate();
        }
        view.setTranslationY(this.I ? bm.M(36.0f) + i2 : 0.0f);
        hc8Var.invalidate();
        invalidate();
    }

    public final void i() {
        bb7 messageObject;
        mc8 mc8Var = this.w;
        if (mc8Var != null) {
            yd2[] cells = mc8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                yd2 yd2Var = cells[i];
                if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    uc8 uc8Var = this.f;
                    if (uc8Var != null) {
                        messageObject.e1 = uc8Var.getColorId();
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
        yc8 yc8Var;
        ac8 ac8Var;
        int i;
        uc8 uc8Var = this.f;
        if (uc8Var != null) {
            uc8Var.a(this.h, z);
        }
        wc8 wc8Var = this.a;
        if (wc8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                wc8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                wc8Var.c(bj7.a(this.r), z);
                wc8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (si3.z()) {
                    wc8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = mj7.s1(glc.t0).X1(0L);
                    wc8Var.e(X1 != null ? si3.f(X1.emoji_status) : 0L, si3.z(), z);
                }
                wc8Var.b(this.h, z);
                wc8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (ac8Var = (yc8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                ac8Var.c(bj7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) yc8Var).currentAccount;
                ac8Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            kc8 kc8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    kc8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                kc8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            hc8 hc8Var = this.b;
            if (i4 >= hc8Var.getChildCount()) {
                return;
            }
            View childAt = hc8Var.getChildAt(i4);
            if (childAt instanceof ec8) {
                ec8 ec8Var = (ec8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                ec8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == ec8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == ec8Var.getGiftId()), true);
            } else if (childAt instanceof k35) {
                k35 k35Var = (k35) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                k35Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == k35Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == k35Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        yc8 yc8Var = this.q0;
        v6b v6bVar = yc8Var.b;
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
        v6b v6bVar2 = z ? yc8Var.c : v6bVar;
        if ((!z || z) && v6bVar2 != null) {
            ArrayList arrayList2 = v6bVar2.l;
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
                if (v6bVar.i || !v6bVar.j) {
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
                    v6bVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) yc8Var).currentAccount;
                long e = glc.h(i2).e();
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
                yl9 yl9Var = this.K;
                if (yl9Var.y || !yl9Var.z) {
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
        xc8 xc8Var = this.F;
        if (xc8Var != null) {
            xc8Var.post(new gc8(this, b));
        }
    }

    public final void l(xc8 xc8Var) {
        int i = eyb.X5;
        yc8 yc8Var = this.q0;
        int themedColor = yc8Var.getThemedColor(i);
        yc8Var.getThemedColor(eyb.U6);
        int themedColor2 = yc8Var.getThemedColor(eyb.t6);
        int themedColor3 = yc8Var.getThemedColor(eyb.A6);
        xc8Var.w.setColor(themedColor);
        xc8Var.y = eyb.p1(0.06f, themedColor3);
        xc8Var.E = themedColor2;
        xc8Var.F = themedColor3;
        cv cvVar = xc8Var.a;
        for (int i2 = 0; i2 < cvVar.getChildCount(); i2++) {
            View childAt = cvVar.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(T == xc8Var.d ? xc8Var.F : xc8Var.E);
                childAt.invalidate();
            }
        }
        cvVar.invalidate();
        xc8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        hc8 hc8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            mc8 mc8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + mc8Var.getMeasuredHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) mc8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) hc8Var.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            hc8Var.setPadding(hc8Var.getPaddingLeft(), bm.M(16.0f), hc8Var.getPaddingRight(), hc8Var.getPaddingBottom());
        } else {
            this.o0 = bm.M(230.0f) + bm.m;
            ((ViewGroup.MarginLayoutParams) hc8Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
