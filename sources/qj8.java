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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qj8 extends FrameLayout {
    public static final /* synthetic */ int u0 = 0;
    public pj8 H;
    public final wj8 I;
    public View J;
    public boolean K;
    public boolean L;
    public TL_stars.TL_starGiftUnique M;
    public kt9 N;
    public TL_stars.StarGift O;
    public final ArrayList P;
    public final HashMap Q;
    public final SpannableStringBuilder R;
    public final String S;
    public final String T;
    public int U;
    public int V;
    public int W;
    public final vj8 a;
    public final int a0;
    public final gj8 b;
    public int b0;
    public final ph5 c;
    public int c0;
    public final jj8 d;
    public int d0;
    public final si4 e;
    public int e0;
    public tj8 f;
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
    public nj8 s0;
    public final /* synthetic */ xj8 t0;
    public final lj8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public qj8(xj8 xj8Var, Context context, final int i) {
        super(context);
        ww5 ww5Var;
        bqd bqdVar;
        bqd bqdVar2;
        bqd bqdVar3;
        int i2;
        bqd bqdVar4;
        this.t0 = xj8Var;
        Object[] objArr = 0;
        this.e = new si4((byte) 18, false);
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
        this.j0 = 0;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.p0 = new ArrayList();
        this.q0 = i;
        c();
        Context context2 = getContext();
        bqd resourceProvider = xj8Var.getResourceProvider();
        go0 go0Var = xj8Var.K;
        gj8 gj8Var = new gj8(this, context2, resourceProvider, i);
        this.b = gj8Var;
        gj8Var.setClipToPadding(false);
        gj8Var.setSections(true);
        ((kh3) gj8Var.getItemAnimator()).m = false;
        getContext();
        ph5 ph5Var = new ph5(3);
        this.c = ph5Var;
        byte b = 12;
        ph5Var.O = new rt0(this, b);
        gj8Var.i(new kt(this, b));
        gj8Var.setLayoutManager(ph5Var);
        jj8 jj8Var = new jj8(this, context, i);
        this.d = jj8Var;
        gj8Var.setAdapter(jj8Var);
        gj8Var.setOnItemClickListener(new dn9() { // from class: ej8
            @Override // dn9
            public final void e(int i3, View view) {
                vj8 vj8Var;
                qj8 qj8Var;
                int i4;
                int i5;
                qj8 qj8Var2 = qj8.this;
                xj8 xj8Var2 = qj8Var2.t0;
                ArrayList arrayList = qj8Var2.p0;
                if (view instanceof pj8) {
                    pj8 pj8Var = (pj8) view;
                    boolean z = qj8Var2.q0;
                    if (qj8Var2.s0 == null) {
                        nn nnVar = pj8Var.c;
                        gia[] giaVarArr = new gia[1];
                        float M = an.M(330.0f);
                        Point point = an.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(an.M(324.0f), point.x * 0.95f);
                        if (nnVar != null) {
                            nnVar.f();
                            pj8Var.c();
                            Rect rect = an.Q;
                            rect.set(nnVar.getBounds());
                            i5 = z ? (an.M(12.0f) + (-rect.centerY())) - min : (-(pj8Var.getHeight() - rect.centerY())) - an.M(16.0f);
                            i4 = an.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        mj8 mj8Var = new mj8(qj8Var2, xj8Var2, qj8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, xj8Var2.getResourceProvider(), z ? 24 : 16, pj8Var.a(), pj8Var, giaVarArr);
                        mj8Var.k1 = true;
                        long j = qj8Var2.n;
                        mj8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        mj8Var.setSaveState(3);
                        mj8Var.x(nnVar, pj8Var);
                        nj8 nj8Var = new nj8(qj8Var2, mj8Var);
                        qj8Var2.s0 = nj8Var;
                        giaVarArr[0] = nj8Var;
                        nj8Var.showAsDropDown(pj8Var, 0, i6, (oo6.a0 ? 3 : 5) | 48);
                        giaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = qj8Var2.c0;
                boolean z2 = i;
                if (i3 == i7) {
                    qj8Var2.h = -1;
                    qj8Var2.n = 0L;
                    qj8Var2.r = null;
                    qj8Var2.s = null;
                    qj8Var2.M = null;
                    qj8Var2.i();
                    if (!z2) {
                        xj8Var2.h.i();
                    }
                    pj8 pj8Var2 = qj8Var2.H;
                    if (pj8Var2 != null) {
                        pj8Var2.b(true);
                    }
                    qj8Var2.j(true);
                    qj8Var2.f(true);
                    qj8 qj8Var3 = xj8Var2.n;
                    if (qj8Var3 == null || (vj8Var = qj8Var3.a) == null || (qj8Var = xj8Var2.h) == null) {
                        return;
                    }
                    vj8Var.a(qj8Var.h);
                    return;
                }
                int i8 = qj8Var2.f0;
                if (i3 < i8 || i3 >= qj8Var2.g0) {
                    return;
                }
                int i9 = i3 - i8;
                if (qj8Var2.O == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        qj8Var2.n = 0L;
                        qj8Var2.h = -1;
                        qj8Var2.M = null;
                        qj8Var2.r = null;
                        qj8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        qj8Var2.n = 0L;
                        qj8Var2.h = -1;
                        qj8Var2.M = null;
                        qj8Var2.r = wp7.q0(tL_starGiftUnique);
                        qj8Var2.s = null;
                    }
                    qj8Var2.j(true);
                    qj8Var2.i();
                    qj8Var2.f(true);
                    pj8 pj8Var3 = qj8Var2.H;
                    if (pj8Var3 != null) {
                        pj8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (qj8Var2.N == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    qj8Var2.n = 0L;
                    qj8Var2.h = -1;
                    qj8Var2.r = null;
                    qj8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    qj8Var2.n = 0L;
                    qj8Var2.h = -1;
                    qj8Var2.r = wp7.q0(tL_starGiftUnique2);
                    qj8Var2.s = null;
                }
                qj8Var2.M = tL_starGiftUnique2;
                qj8Var2.j(true);
                qj8Var2.i();
                qj8Var2.f(true);
                pj8 pj8Var4 = qj8Var2.H;
                if (pj8Var4 != null) {
                    pj8Var4.b(true);
                }
            }
        });
        gj8Var.l(new kj8(this, i));
        addView(gj8Var, hyg.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new gr2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = oo6.M0(xj8Var.a ? 2131752368 : 2131743204, null);
        this.S = M0;
        this.R = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.T = oo6.M0(2131743203, null);
        f(false);
        kh3 kh3Var = new kh3();
        kh3Var.n(350L);
        kh3Var.o(c93.h);
        kh3Var.C = false;
        kh3Var.m = false;
        gj8Var.setItemAnimator(kh3Var);
        View view = new View(getContext());
        this.x = view;
        no0 no0Var = new no0(go0Var.c(view, null, false));
        no0Var.b(-an.M(24.0f), true);
        no0Var.K = q28.w3;
        view.setBackground(no0Var);
        addView(view, hyg.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) xj8Var).currentAccount;
            bqdVar4 = ((e) xj8Var).resourceProvider;
            this.a = new vj8(i2, 0L, bqdVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            no0 no0Var2 = new no0(go0Var.c(view2, null, false));
            no0Var2.b(-an.M(16.0f), false);
            view2.setBackground(no0Var2);
            addView(view2, hyg.e(-1, 16, 55));
            Context context4 = getContext();
            ww5Var = ((e) xj8Var).parentLayout;
            bqdVar = ((e) xj8Var).resourceProvider;
            lj8 lj8Var = new lj8(context4, ww5Var, 3, 0L, bqdVar);
            this.w = lj8Var;
            lj8Var.setImportantForAccessibility(4);
            lj8Var.y = xj8Var;
            lj8Var.setClipToOutline(true);
            float M = an.M(16.0f);
            sk skVar = ume.a;
            lj8Var.setOutlineProvider(new sme(0, M));
            addView(lj8Var, hyg.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        bqdVar2 = ((e) xj8Var).resourceProvider;
        wj8 wj8Var = new wj8(context5, bqdVar2);
        this.I = wj8Var;
        eo0 c = xj8Var.I.c(wj8Var, null, false);
        bqdVar3 = ((e) xj8Var).resourceProvider;
        jo0 jo0Var = new jo0(bqdVar3);
        jo0Var.e = new yz((byte) 22);
        jo0Var.f(0, 0);
        jo0Var.e(0, 0);
        jo0Var.d(0, 0);
        c.q(jo0Var);
        c.s(an.M(18.0f));
        c.V.e = true;
        wj8Var.L = c;
        wj8Var.K = c;
        wj8Var.J = new fj8(this, objArr == true ? 1 : 0);
        wj8Var.setVisibility(4);
        addView(wj8Var, hyg.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, hyg.e(-1, -2, 55));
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
        xj8 xj8Var = this.t0;
        boolean z = xj8Var.a;
        boolean z2 = this.q0;
        if (!z) {
            TLRPC.User f = xj8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : nee.f(f));
                    ?? r2 = this.n == nee.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : nee.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : nee.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean M0 = xj8.M0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !M0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat O0 = xj8Var.getMessagesController().O0(0L);
        if (O0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == xg2.F(O0) && this.n == xg2.G(O0)) {
                    TLRPC.PeerColor peerColor2 = O0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (O0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : xg2.I(O0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = O0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !xj8.M0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        gj8 gj8Var = this.b;
        if (gj8Var != null) {
            for (int i = 0; i < gj8Var.getChildCount(); i++) {
                if (gj8Var.getChildAt(i) instanceof ht4) {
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
        xj8 xj8Var = this.t0;
        if (z) {
            TLRPC.User f = xj8Var.getUserConfig().f();
            this.h = nee.f(f);
            this.n = nee.g(f);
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
            TLRPC.User f2 = xj8Var.getUserConfig().f();
            this.h = nee.n(f2);
            this.n = nee.o(f2);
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
        gj8 gj8Var = this.b;
        if (z) {
            gj8Var.I0();
        }
        d();
        if (!z || (i = this.l0) < 0) {
            return;
        }
        this.c.g1(i, this.t0.f);
        gj8Var.post(new fj8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.M;
        xj8 xj8Var = this.t0;
        si4 si4Var = this.e;
        if (tL_starGiftUnique != null) {
            hl resellAmount = tL_starGiftUnique.getResellAmount(il.a);
            if (tL_starGiftUnique.resale_ton_only) {
                si4Var.b = xhb.B1(xhb.d1(oo6.a0(null, null, 2131745707, tL_starGiftUnique.getResellAmount(il.b).d()), true), true);
                si4Var.c = xhb.b1(oo6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                si4Var.b = xhb.b1(oo6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                si4Var.c = null;
            }
        } else {
            si4Var.b = (xj8Var.getUserConfig().p() || xj8Var.a) ? this.r != null ? this.T : this.S : this.R;
            si4Var.c = null;
        }
        if (xj8Var.N0() == this) {
            xj8Var.V = this;
            xj8Var.U.i((CharSequence) si4Var.b, z, true);
            xj8Var.U.g((SpannableStringBuilder) si4Var.c, z);
        }
    }

    public final void g() {
        y71 y71Var = this.t0.U;
        if (y71Var != null) {
            y71Var.updateColors();
        }
        lj8 lj8Var = this.w;
        if (lj8Var != null) {
            lj8Var.invalidate();
        }
        j(true);
        an.e0(this.b, new sh7(this, (byte) 11));
        wj8 wj8Var = this.I;
        if (wj8Var != null) {
            l(wj8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.t0.f;
        View view = this.x;
        wj8 wj8Var = this.I;
        if (wj8Var == null || (i = this.l0) < 0) {
            this.K = false;
            this.L = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (wj8Var != null) {
                wj8Var.setVisibility(4);
                boolean z = this.K;
                if (wj8Var.M != z) {
                    wj8Var.M = z;
                    wj8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        ph5 ph5Var = this.c;
        this.J = ph5Var.m(i);
        gj8 gj8Var = this.b;
        int paddingTop = gj8Var.getPaddingTop() + i2;
        int K0 = ph5Var.K0();
        View view2 = this.J;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.L = z2;
            this.K = !z2;
            wj8Var.setVisibility(0);
            wj8Var.setTranslationY((Math.max(this.J.getTop(), paddingTop) + gj8Var.getTop()) - wj8Var.getTop());
        } else if (K0 == -1 || K0 <= this.l0) {
            this.L = false;
            this.K = false;
            wj8Var.setVisibility(0);
            wj8Var.setTranslationY((an.M(1.0f) + getHeight()) - wj8Var.getTop());
        } else {
            this.L = true;
            this.K = false;
            wj8Var.setVisibility(0);
            wj8Var.setTranslationY((gj8Var.getTop() + paddingTop) - wj8Var.getTop());
        }
        boolean z3 = this.K;
        if (wj8Var.M != z3) {
            wj8Var.M = z3;
            wj8Var.invalidate();
        }
        view.setTranslationY(this.L ? an.M(36.0f) + i2 : 0.0f);
        gj8Var.invalidate();
        invalidate();
    }

    public final void i() {
        hh7 messageObject;
        lj8 lj8Var = this.w;
        if (lj8Var != null) {
            vf2[] cells = lj8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                vf2 vf2Var = cells[i];
                if (vf2Var != null && (messageObject = vf2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    tj8 tj8Var = this.f;
                    if (tj8Var != null) {
                        messageObject.e1 = tj8Var.getColorId();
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
        xj8 xj8Var;
        zi8 zi8Var;
        int i;
        tj8 tj8Var = this.f;
        if (tj8Var != null) {
            tj8Var.a(this.h, z);
        }
        vj8 vj8Var = this.a;
        if (vj8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                vj8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                vj8Var.c(mp7.a(this.r), z);
                vj8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (cm3.z()) {
                    vj8Var.e(0L, false, z);
                } else {
                    TLRPC.User b2 = wp7.w1(aee.w0).b2(0L);
                    vj8Var.e(b2 != null ? cm3.f(b2.emoji_status) : 0L, cm3.z(), z);
                }
                vj8Var.b(this.h, z);
                vj8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.q0;
        if (!z2 && (zi8Var = (xj8Var = this.t0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                zi8Var.c(mp7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) xj8Var).currentAccount;
                zi8Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.c0;
            k();
            int i3 = this.c0;
            jj8 jj8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    jj8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                jj8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            gj8 gj8Var = this.b;
            if (i4 >= gj8Var.getChildCount()) {
                return;
            }
            View childAt = gj8Var.getChildAt(i4);
            if (childAt instanceof dj8) {
                dj8 dj8Var = (dj8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                dj8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == dj8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == dj8Var.getGiftId()), true);
            } else if (childAt instanceof q85) {
                q85 q85Var = (q85) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                q85Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == q85Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == q85Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        xj8 xj8Var = this.t0;
        kfb kfbVar = xj8Var.b;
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
        kfb kfbVar2 = z ? xj8Var.c : kfbVar;
        if ((!z || z) && kfbVar2 != null) {
            ArrayList arrayList2 = kfbVar2.l;
            this.o0 = i + 1;
            this.l0 = i;
            if (this.O == null) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) arrayList2.get(i4)).gift;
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
                if (kfbVar.i || !kfbVar.j) {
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
                    kfbVar2.a();
                }
            } else if (this.N != null) {
                i2 = ((e) xj8Var).currentAccount;
                long e = aee.h(i2).e();
                for (int i10 = 0; i10 < this.N.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.N.e.get(i10);
                    if (cm3.n(tL_starGiftUnique.owner_id) != e && cm3.n(tL_starGiftUnique.host_id) != e) {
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
                kt9 kt9Var = this.N;
                if (kt9Var.z || !kt9Var.A) {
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
        wj8 wj8Var = this.I;
        if (wj8Var != null) {
            wj8Var.post(new fj8(this, b));
        }
    }

    public final void l(wj8 wj8Var) {
        int i = fqd.X5;
        xj8 xj8Var = this.t0;
        int themedColor = xj8Var.getThemedColor(i);
        xj8Var.getThemedColor(fqd.U6);
        int themedColor2 = xj8Var.getThemedColor(fqd.t6);
        int themedColor3 = xj8Var.getThemedColor(fqd.A6);
        wj8Var.w.setColor(themedColor);
        wj8Var.y = fqd.q1(0.06f, themedColor3);
        wj8Var.H = themedColor2;
        wj8Var.I = themedColor3;
        cw cwVar = wj8Var.a;
        for (int i2 = 0; i2 < cwVar.getChildCount(); i2++) {
            View childAt = cwVar.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(U == wj8Var.d ? wj8Var.I : wj8Var.H);
                childAt.invalidate();
            }
        }
        cwVar.invalidate();
        wj8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.q0;
        View view = this.x;
        gj8 gj8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            lj8 lj8Var = this.w;
            this.r0 = a.getCurrentActionBarHeight() + lj8Var.getMeasuredHeight() + an.m;
            ((ViewGroup.MarginLayoutParams) lj8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + an.m;
            ((ViewGroup.MarginLayoutParams) gj8Var.getLayoutParams()).topMargin = this.r0 - an.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - an.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.r0 - an.M(16.0f);
            gj8Var.setPadding(gj8Var.getPaddingLeft(), an.M(16.0f), gj8Var.getPaddingRight(), gj8Var.getPaddingBottom());
        } else {
            this.r0 = an.M(230.0f) + an.m;
            ((ViewGroup.MarginLayoutParams) gj8Var.getLayoutParams()).topMargin = this.r0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - an.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.r0;
        }
        super.onMeasure(i, i2);
    }
}
