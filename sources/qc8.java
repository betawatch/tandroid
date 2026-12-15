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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qc8 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public pc8 E;
    public final wc8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public xl9 K;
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
    public final vc8 a;
    public int a0;
    public final gc8 b;
    public int b0;
    public final ac5 c;
    public int c0;
    public final jc8 d;
    public int d0;
    public final qq4 e;
    public int e0;
    public tc8 f;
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
    public nc8 p0;
    public final /* synthetic */ xc8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final lc8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public qc8(xc8 xc8Var, Context context, final int i) {
        super(context);
        fr5 fr5Var;
        yxb yxbVar;
        yxb yxbVar2;
        yxb yxbVar3;
        int i2;
        yxb yxbVar4;
        this.q0 = xc8Var;
        this.e = new qq4((byte) 14);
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
        yxb resourceProvider = xc8Var.getResourceProvider();
        tm0 tm0Var = xc8Var.H;
        gc8 gc8Var = new gc8(this, context2, resourceProvider, i);
        this.b = gc8Var;
        gc8Var.setClipToPadding(false);
        gc8Var.setSections(true);
        ((ve3) gc8Var.getItemAnimator()).m = false;
        getContext();
        ac5 ac5Var = new ac5(3);
        this.c = ac5Var;
        ac5Var.O = new is1(this, (byte) 11);
        gc8Var.i(new ks(this, (byte) 9));
        gc8Var.setLayoutManager(ac5Var);
        jc8 jc8Var = new jc8(this, context, i);
        this.d = jc8Var;
        gc8Var.setAdapter(jc8Var);
        gc8Var.setOnItemClickListener(new rf9() { // from class: ec8
            @Override // rf9
            public final void c(int i3, View view) {
                vc8 vc8Var;
                qc8 qc8Var;
                int i4;
                int i5;
                qc8 qc8Var2 = qc8.this;
                xc8 xc8Var2 = qc8Var2.q0;
                ArrayList arrayList = qc8Var2.m0;
                if (view instanceof pc8) {
                    pc8 pc8Var = (pc8) view;
                    boolean z = qc8Var2.n0;
                    if (qc8Var2.p0 == null) {
                        om omVar = pc8Var.c;
                        baa[] baaVarArr = new baa[1];
                        float M = bm.M(330.0f);
                        Point point = bm.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                        if (omVar != null) {
                            omVar.f();
                            pc8Var.c();
                            Rect rect = bm.Q;
                            rect.set(omVar.getBounds());
                            i5 = z ? (bm.M(12.0f) + (-rect.centerY())) - min : (-(pc8Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                            i4 = bm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        mc8 mc8Var = new mc8(qc8Var2, xc8Var2, qc8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, xc8Var2.getResourceProvider(), z ? 24 : 16, pc8Var.a(), pc8Var, baaVarArr);
                        mc8Var.h1 = true;
                        long j = qc8Var2.n;
                        mc8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        mc8Var.setSaveState(3);
                        mc8Var.y(omVar, pc8Var);
                        nc8 nc8Var = new nc8(qc8Var2, mc8Var);
                        qc8Var2.p0 = nc8Var;
                        baaVarArr[0] = nc8Var;
                        nc8Var.showAsDropDown(pc8Var, 0, i6, (hi6.a0 ? 3 : 5) | 48);
                        baaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = qc8Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    qc8Var2.h = -1;
                    qc8Var2.n = 0L;
                    qc8Var2.r = null;
                    qc8Var2.s = null;
                    qc8Var2.J = null;
                    qc8Var2.i();
                    if (!z2) {
                        xc8Var2.h.i();
                    }
                    pc8 pc8Var2 = qc8Var2.E;
                    if (pc8Var2 != null) {
                        pc8Var2.b(true);
                    }
                    qc8Var2.j(true);
                    qc8Var2.f(true);
                    qc8 qc8Var3 = xc8Var2.n;
                    if (qc8Var3 == null || (vc8Var = qc8Var3.a) == null || (qc8Var = xc8Var2.h) == null) {
                        return;
                    }
                    vc8Var.a(qc8Var.h);
                    return;
                }
                int i8 = qc8Var2.c0;
                if (i3 < i8 || i3 >= qc8Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (qc8Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        qc8Var2.n = 0L;
                        qc8Var2.h = -1;
                        qc8Var2.J = null;
                        qc8Var2.r = null;
                        qc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        qc8Var2.n = 0L;
                        qc8Var2.h = -1;
                        qc8Var2.J = null;
                        qc8Var2.r = lj7.p0(tL_starGiftUnique);
                        qc8Var2.s = null;
                    }
                    qc8Var2.j(true);
                    qc8Var2.i();
                    qc8Var2.f(true);
                    pc8 pc8Var3 = qc8Var2.E;
                    if (pc8Var3 != null) {
                        pc8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (qc8Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    qc8Var2.n = 0L;
                    qc8Var2.h = -1;
                    qc8Var2.r = null;
                    qc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    qc8Var2.n = 0L;
                    qc8Var2.h = -1;
                    qc8Var2.r = lj7.p0(tL_starGiftUnique2);
                    qc8Var2.s = null;
                }
                qc8Var2.J = tL_starGiftUnique2;
                qc8Var2.j(true);
                qc8Var2.i();
                qc8Var2.f(true);
                pc8 pc8Var4 = qc8Var2.E;
                if (pc8Var4 != null) {
                    pc8Var4.b(true);
                }
            }
        });
        gc8Var.k(new kc8(this, i));
        addView(gc8Var, h3f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new ip2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = hi6.M0(xc8Var.a ? 2131752403 : 2131743313, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = hi6.M0(2131743312, null);
        f(false);
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        gc8Var.setItemAnimator(ve3Var);
        View view = new View(getContext());
        this.x = view;
        an0 an0Var = new an0(tm0Var.c(view, null, false));
        an0Var.b(-bm.M(24.0f), true);
        an0Var.H = rv7.w3;
        view.setBackground(an0Var);
        addView(view, h3f.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) xc8Var).currentAccount;
            yxbVar4 = ((e) xc8Var).resourceProvider;
            this.a = new vc8(i2, 0L, yxbVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            an0 an0Var2 = new an0(tm0Var.c(view2, null, false));
            an0Var2.b(-bm.M(16.0f), false);
            view2.setBackground(an0Var2);
            addView(view2, h3f.e(-1, 16, 55));
            Context context4 = getContext();
            fr5Var = ((e) xc8Var).parentLayout;
            yxbVar = ((e) xc8Var).resourceProvider;
            lc8 lc8Var = new lc8(context4, fr5Var, 3, 0L, yxbVar);
            this.w = lc8Var;
            lc8Var.setImportantForAccessibility(4);
            lc8Var.y = xc8Var;
            lc8Var.setClipToOutline(true);
            float M = bm.M(16.0f);
            sj sjVar = hsc.a;
            lc8Var.setOutlineProvider(new fsc(0, M));
            addView(lc8Var, h3f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        yxbVar2 = ((e) xc8Var).resourceProvider;
        wc8 wc8Var = new wc8(context5, yxbVar2);
        this.F = wc8Var;
        rm0 c = xc8Var.F.c(wc8Var, null, false);
        yxbVar3 = ((e) xc8Var).resourceProvider;
        xm0 xm0Var = new xm0(yxbVar3);
        xm0Var.e = new g10((byte) 19);
        xm0Var.d(0, 0);
        xm0Var.c(0, 0);
        xm0Var.b(0, 0);
        c.q(xm0Var);
        c.s(bm.M(18.0f));
        c.T.e = true;
        wc8Var.I = c;
        wc8Var.H = c;
        wc8Var.G = new fc8(this, b);
        wc8Var.setVisibility(4);
        addView(wc8Var, h3f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, h3f.e(-1, -2, 55));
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
        xc8 xc8Var = this.q0;
        boolean z = xc8Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = xc8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : rlc.f(f));
                    ?? r2 = this.n == rlc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : rlc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : rlc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean F0 = xc8.F0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !F0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = xc8Var.getMessagesController().M0(0L);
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
                if (j != r3 || !xc8.F0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        gc8 gc8Var = this.b;
        if (gc8Var != null) {
            for (int i = 0; i < gc8Var.getChildCount(); i++) {
                if (gc8Var.getChildAt(i) instanceof qo4) {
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
        xc8 xc8Var = this.q0;
        if (z) {
            TLRPC.User f = xc8Var.getUserConfig().f();
            this.h = rlc.f(f);
            this.n = rlc.g(f);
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
            TLRPC.User f2 = xc8Var.getUserConfig().f();
            this.h = rlc.n(f2);
            this.n = rlc.o(f2);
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
        gc8 gc8Var = this.b;
        if (z) {
            gc8Var.H0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        gc8Var.post(new fc8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        xc8 xc8Var = this.q0;
        qq4 qq4Var = this.e;
        if (tL_starGiftUnique != null) {
            ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                qq4Var.b = j9b.u1(j9b.W0(hi6.a0(null, null, 2131745785, tL_starGiftUnique.getResellAmount(jk.b).d()), true), true);
                qq4Var.c = j9b.U0(hi6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                qq4Var.b = j9b.U0(hi6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                qq4Var.c = null;
            }
        } else {
            qq4Var.b = (xc8Var.getUserConfig().p() || xc8Var.a) ? this.r != null ? this.Q : this.P : this.O;
            qq4Var.c = null;
        }
        if (xc8Var.G0() == this) {
            xc8Var.S = this;
            xc8Var.R.i((CharSequence) qq4Var.b, z, true);
            xc8Var.R.g((SpannableStringBuilder) qq4Var.c, z);
        }
    }

    public final void g() {
        o61 o61Var = this.q0.R;
        if (o61Var != null) {
            o61Var.updateColors();
        }
        lc8 lc8Var = this.w;
        if (lc8Var != null) {
            lc8Var.invalidate();
        }
        j(true);
        bm.e0(this.b, new lb7(this, (byte) 11));
        wc8 wc8Var = this.F;
        if (wc8Var != null) {
            l(wc8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        wc8 wc8Var = this.F;
        if (wc8Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (wc8Var != null) {
                wc8Var.setVisibility(4);
                boolean z = this.H;
                if (wc8Var.J != z) {
                    wc8Var.J = z;
                    wc8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        ac5 ac5Var = this.c;
        this.G = ac5Var.m(i);
        gc8 gc8Var = this.b;
        int paddingTop = gc8Var.getPaddingTop() + i2;
        int K0 = ac5Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            wc8Var.setVisibility(0);
            wc8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + gc8Var.getTop()) - wc8Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            wc8Var.setVisibility(0);
            wc8Var.setTranslationY((bm.M(1.0f) + getHeight()) - wc8Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            wc8Var.setVisibility(0);
            wc8Var.setTranslationY((gc8Var.getTop() + paddingTop) - wc8Var.getTop());
        }
        boolean z3 = this.H;
        if (wc8Var.J != z3) {
            wc8Var.J = z3;
            wc8Var.invalidate();
        }
        view.setTranslationY(this.I ? bm.M(36.0f) + i2 : 0.0f);
        gc8Var.invalidate();
        invalidate();
    }

    public final void i() {
        ab7 messageObject;
        lc8 lc8Var = this.w;
        if (lc8Var != null) {
            yd2[] cells = lc8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                yd2 yd2Var = cells[i];
                if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    tc8 tc8Var = this.f;
                    if (tc8Var != null) {
                        messageObject.e1 = tc8Var.getColorId();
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
        xc8 xc8Var;
        zb8 zb8Var;
        int i;
        tc8 tc8Var = this.f;
        if (tc8Var != null) {
            tc8Var.a(this.h, z);
        }
        vc8 vc8Var = this.a;
        if (vc8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                vc8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                vc8Var.c(aj7.a(this.r), z);
                vc8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (si3.z()) {
                    vc8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = lj7.s1(dlc.t0).X1(0L);
                    vc8Var.e(X1 != null ? si3.f(X1.emoji_status) : 0L, si3.z(), z);
                }
                vc8Var.b(this.h, z);
                vc8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (zb8Var = (xc8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                zb8Var.c(aj7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) xc8Var).currentAccount;
                zb8Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            jc8 jc8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    jc8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                jc8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            gc8 gc8Var = this.b;
            if (i4 >= gc8Var.getChildCount()) {
                return;
            }
            View childAt = gc8Var.getChildAt(i4);
            if (childAt instanceof dc8) {
                dc8 dc8Var = (dc8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                dc8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == dc8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == dc8Var.getGiftId()), true);
            } else if (childAt instanceof j35) {
                j35 j35Var = (j35) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                j35Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == j35Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == j35Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        xc8 xc8Var = this.q0;
        u6b u6bVar = xc8Var.b;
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
        u6b u6bVar2 = z ? xc8Var.c : u6bVar;
        if ((!z || z) && u6bVar2 != null) {
            ArrayList arrayList2 = u6bVar2.l;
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
                if (u6bVar.i || !u6bVar.j) {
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
                    u6bVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) xc8Var).currentAccount;
                long e = dlc.h(i2).e();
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
                xl9 xl9Var = this.K;
                if (xl9Var.y || !xl9Var.z) {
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
        wc8 wc8Var = this.F;
        if (wc8Var != null) {
            wc8Var.post(new fc8(this, b));
        }
    }

    public final void l(wc8 wc8Var) {
        int i = cyb.X5;
        xc8 xc8Var = this.q0;
        int themedColor = xc8Var.getThemedColor(i);
        xc8Var.getThemedColor(cyb.U6);
        int themedColor2 = xc8Var.getThemedColor(cyb.t6);
        int themedColor3 = xc8Var.getThemedColor(cyb.A6);
        wc8Var.w.setColor(themedColor);
        wc8Var.y = cyb.p1(0.06f, themedColor3);
        wc8Var.E = themedColor2;
        wc8Var.F = themedColor3;
        cv cvVar = wc8Var.a;
        for (int i2 = 0; i2 < cvVar.getChildCount(); i2++) {
            View childAt = cvVar.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(T == wc8Var.d ? wc8Var.F : wc8Var.E);
                childAt.invalidate();
            }
        }
        cvVar.invalidate();
        wc8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        gc8 gc8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            lc8 lc8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + lc8Var.getMeasuredHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) lc8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) gc8Var.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            gc8Var.setPadding(gc8Var.getPaddingLeft(), bm.M(16.0f), gc8Var.getPaddingRight(), gc8Var.getPaddingBottom());
        } else {
            this.o0 = bm.M(230.0f) + bm.m;
            ((ViewGroup.MarginLayoutParams) gc8Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
