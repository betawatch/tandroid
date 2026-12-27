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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rk8 extends FrameLayout {
    public static final /* synthetic */ int u0 = 0;
    public qk8 H;
    public final xk8 I;
    public View J;
    public boolean K;
    public boolean L;
    public TL_stars.TL_starGiftUnique M;
    public ju9 N;
    public TL_stars.StarGift O;
    public final ArrayList P;
    public final HashMap Q;
    public final SpannableStringBuilder R;
    public final String S;
    public final String T;
    public int U;
    public int V;
    public int W;
    public final wk8 a;
    public final int a0;
    public final ik8 b;
    public int b0;
    public final rh5 c;
    public int c0;
    public final kk8 d;
    public int d0;
    public final ti4 e;
    public int e0;
    public uk8 f;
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
    public ok8 s0;
    public final /* synthetic */ yk8 t0;
    public final mk8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public rk8(yk8 yk8Var, Context context, final int i) {
        super(context);
        yw5 yw5Var;
        krd krdVar;
        krd krdVar2;
        krd krdVar3;
        int i2;
        krd krdVar4;
        this.t0 = yk8Var;
        Object[] objArr = 0;
        this.e = new ti4((byte) 18, false);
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
        krd resourceProvider = yk8Var.getResourceProvider();
        go0 go0Var = yk8Var.K;
        ik8 ik8Var = new ik8(this, context2, resourceProvider, i);
        this.b = ik8Var;
        ik8Var.setClipToPadding(false);
        ik8Var.setSections(true);
        ((lh3) ik8Var.getItemAnimator()).m = false;
        getContext();
        rh5 rh5Var = new rh5(3);
        this.c = rh5Var;
        byte b = 12;
        rh5Var.O = new rt0(this, b);
        ik8Var.i(new kt(this, b));
        ik8Var.setLayoutManager(rh5Var);
        kk8 kk8Var = new kk8(this, context, i);
        this.d = kk8Var;
        ik8Var.setAdapter(kk8Var);
        ik8Var.setOnItemClickListener(new co9() { // from class: gk8
            @Override // co9
            public final void e(int i3, View view) {
                wk8 wk8Var;
                rk8 rk8Var;
                int i4;
                int i5;
                rk8 rk8Var2 = rk8.this;
                yk8 yk8Var2 = rk8Var2.t0;
                ArrayList arrayList = rk8Var2.p0;
                if (view instanceof qk8) {
                    qk8 qk8Var = (qk8) view;
                    boolean z = rk8Var2.q0;
                    if (rk8Var2.s0 == null) {
                        nn nnVar = qk8Var.c;
                        gja[] gjaVarArr = new gja[1];
                        float M = an.M(330.0f);
                        Point point = an.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(an.M(324.0f), point.x * 0.95f);
                        if (nnVar != null) {
                            nnVar.f();
                            qk8Var.c();
                            Rect rect = an.Q;
                            rect.set(nnVar.getBounds());
                            i5 = z ? (an.M(12.0f) + (-rect.centerY())) - min : (-(qk8Var.getHeight() - rect.centerY())) - an.M(16.0f);
                            i4 = an.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        nk8 nk8Var = new nk8(rk8Var2, yk8Var2, rk8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, yk8Var2.getResourceProvider(), z ? 24 : 16, qk8Var.a(), qk8Var, gjaVarArr);
                        nk8Var.k1 = true;
                        long j = rk8Var2.n;
                        nk8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        nk8Var.setSaveState(3);
                        nk8Var.x(nnVar, qk8Var);
                        ok8 ok8Var = new ok8(rk8Var2, nk8Var);
                        rk8Var2.s0 = ok8Var;
                        gjaVarArr[0] = ok8Var;
                        ok8Var.showAsDropDown(qk8Var, 0, i6, (qo6.a0 ? 3 : 5) | 48);
                        gjaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = rk8Var2.c0;
                boolean z2 = i;
                if (i3 == i7) {
                    rk8Var2.h = -1;
                    rk8Var2.n = 0L;
                    rk8Var2.r = null;
                    rk8Var2.s = null;
                    rk8Var2.M = null;
                    rk8Var2.i();
                    if (!z2) {
                        yk8Var2.h.i();
                    }
                    qk8 qk8Var2 = rk8Var2.H;
                    if (qk8Var2 != null) {
                        qk8Var2.b(true);
                    }
                    rk8Var2.j(true);
                    rk8Var2.f(true);
                    rk8 rk8Var3 = yk8Var2.n;
                    if (rk8Var3 == null || (wk8Var = rk8Var3.a) == null || (rk8Var = yk8Var2.h) == null) {
                        return;
                    }
                    wk8Var.a(rk8Var.h);
                    return;
                }
                int i8 = rk8Var2.f0;
                if (i3 < i8 || i3 >= rk8Var2.g0) {
                    return;
                }
                int i9 = i3 - i8;
                if (rk8Var2.O == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        rk8Var2.n = 0L;
                        rk8Var2.h = -1;
                        rk8Var2.M = null;
                        rk8Var2.r = null;
                        rk8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        rk8Var2.n = 0L;
                        rk8Var2.h = -1;
                        rk8Var2.M = null;
                        rk8Var2.r = kq7.q0(tL_starGiftUnique);
                        rk8Var2.s = null;
                    }
                    rk8Var2.j(true);
                    rk8Var2.i();
                    rk8Var2.f(true);
                    qk8 qk8Var3 = rk8Var2.H;
                    if (qk8Var3 != null) {
                        qk8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (rk8Var2.N == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    rk8Var2.n = 0L;
                    rk8Var2.h = -1;
                    rk8Var2.r = null;
                    rk8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    rk8Var2.n = 0L;
                    rk8Var2.h = -1;
                    rk8Var2.r = kq7.q0(tL_starGiftUnique2);
                    rk8Var2.s = null;
                }
                rk8Var2.M = tL_starGiftUnique2;
                rk8Var2.j(true);
                rk8Var2.i();
                rk8Var2.f(true);
                qk8 qk8Var4 = rk8Var2.H;
                if (qk8Var4 != null) {
                    qk8Var4.b(true);
                }
            }
        });
        ik8Var.l(new lk8(this, i));
        addView(ik8Var, tzg.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new hr2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = qo6.M0(yk8Var.a ? 2131752368 : 2131743204, null);
        this.S = M0;
        this.R = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.T = qo6.M0(2131743203, null);
        f(false);
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        ik8Var.setItemAnimator(lh3Var);
        View view = new View(getContext());
        this.x = view;
        no0 no0Var = new no0(go0Var.c(view, null, false));
        no0Var.b(-an.M(24.0f), true);
        no0Var.K = e38.w3;
        view.setBackground(no0Var);
        addView(view, tzg.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) yk8Var).currentAccount;
            krdVar4 = ((e) yk8Var).resourceProvider;
            this.a = new wk8(i2, 0L, krdVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            no0 no0Var2 = new no0(go0Var.c(view2, null, false));
            no0Var2.b(-an.M(16.0f), false);
            view2.setBackground(no0Var2);
            addView(view2, tzg.e(-1, 16, 55));
            Context context4 = getContext();
            yw5Var = ((e) yk8Var).parentLayout;
            krdVar = ((e) yk8Var).resourceProvider;
            mk8 mk8Var = new mk8(context4, yw5Var, 3, 0L, krdVar);
            this.w = mk8Var;
            mk8Var.setImportantForAccessibility(4);
            mk8Var.y = yk8Var;
            mk8Var.setClipToOutline(true);
            float M = an.M(16.0f);
            sk skVar = joe.a;
            mk8Var.setOutlineProvider(new hoe(0, M));
            addView(mk8Var, tzg.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        krdVar2 = ((e) yk8Var).resourceProvider;
        xk8 xk8Var = new xk8(context5, krdVar2);
        this.I = xk8Var;
        eo0 c = yk8Var.I.c(xk8Var, null, false);
        krdVar3 = ((e) yk8Var).resourceProvider;
        jo0 jo0Var = new jo0(krdVar3);
        jo0Var.e = new yz((byte) 22);
        jo0Var.f(0, 0);
        jo0Var.e(0, 0);
        jo0Var.d(0, 0);
        c.q(jo0Var);
        c.s(an.M(18.0f));
        c.V.e = true;
        xk8Var.L = c;
        xk8Var.K = c;
        xk8Var.J = new hk8(this, objArr == true ? 1 : 0);
        xk8Var.setVisibility(4);
        addView(xk8Var, tzg.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, tzg.e(-1, -2, 55));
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
        yk8 yk8Var = this.t0;
        boolean z = yk8Var.a;
        boolean z2 = this.q0;
        if (!z) {
            TLRPC.User f = yk8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : zfe.f(f));
                    ?? r2 = this.n == zfe.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : zfe.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : zfe.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean M0 = yk8.M0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !M0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat O0 = yk8Var.getMessagesController().O0(0L);
        if (O0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == yg2.F(O0) && this.n == yg2.G(O0)) {
                    TLRPC.PeerColor peerColor2 = O0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (O0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : yg2.I(O0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = O0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !yk8.M0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        ik8 ik8Var = this.b;
        if (ik8Var != null) {
            for (int i = 0; i < ik8Var.getChildCount(); i++) {
                if (ik8Var.getChildAt(i) instanceof it4) {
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
        yk8 yk8Var = this.t0;
        if (z) {
            TLRPC.User f = yk8Var.getUserConfig().f();
            this.h = zfe.f(f);
            this.n = zfe.g(f);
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
            TLRPC.User f2 = yk8Var.getUserConfig().f();
            this.h = zfe.n(f2);
            this.n = zfe.o(f2);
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
        ik8 ik8Var = this.b;
        if (z) {
            ik8Var.I0();
        }
        d();
        if (!z || (i = this.l0) < 0) {
            return;
        }
        this.c.g1(i, this.t0.f);
        ik8Var.post(new hk8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.M;
        yk8 yk8Var = this.t0;
        ti4 ti4Var = this.e;
        if (tL_starGiftUnique != null) {
            hl resellAmount = tL_starGiftUnique.getResellAmount(il.a);
            if (tL_starGiftUnique.resale_ton_only) {
                ti4Var.b = wib.B1(wib.d1(qo6.a0(null, null, 2131745707, tL_starGiftUnique.getResellAmount(il.b).d()), true), true);
                ti4Var.c = wib.b1(qo6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                ti4Var.b = wib.b1(qo6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                ti4Var.c = null;
            }
        } else {
            ti4Var.b = (yk8Var.getUserConfig().p() || yk8Var.a) ? this.r != null ? this.T : this.S : this.R;
            ti4Var.c = null;
        }
        if (yk8Var.N0() == this) {
            yk8Var.V = this;
            yk8Var.U.i((CharSequence) ti4Var.b, z, true);
            yk8Var.U.g((SpannableStringBuilder) ti4Var.c, z);
        }
    }

    public final void g() {
        z71 z71Var = this.t0.U;
        if (z71Var != null) {
            z71Var.updateColors();
        }
        mk8 mk8Var = this.w;
        if (mk8Var != null) {
            mk8Var.invalidate();
        }
        j(true);
        an.e0(this.b, new gi7(this, (byte) 11));
        xk8 xk8Var = this.I;
        if (xk8Var != null) {
            l(xk8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.t0.f;
        View view = this.x;
        xk8 xk8Var = this.I;
        if (xk8Var == null || (i = this.l0) < 0) {
            this.K = false;
            this.L = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (xk8Var != null) {
                xk8Var.setVisibility(4);
                boolean z = this.K;
                if (xk8Var.M != z) {
                    xk8Var.M = z;
                    xk8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        rh5 rh5Var = this.c;
        this.J = rh5Var.m(i);
        ik8 ik8Var = this.b;
        int paddingTop = ik8Var.getPaddingTop() + i2;
        int K0 = rh5Var.K0();
        View view2 = this.J;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.L = z2;
            this.K = !z2;
            xk8Var.setVisibility(0);
            xk8Var.setTranslationY((Math.max(this.J.getTop(), paddingTop) + ik8Var.getTop()) - xk8Var.getTop());
        } else if (K0 == -1 || K0 <= this.l0) {
            this.L = false;
            this.K = false;
            xk8Var.setVisibility(0);
            xk8Var.setTranslationY((an.M(1.0f) + getHeight()) - xk8Var.getTop());
        } else {
            this.L = true;
            this.K = false;
            xk8Var.setVisibility(0);
            xk8Var.setTranslationY((ik8Var.getTop() + paddingTop) - xk8Var.getTop());
        }
        boolean z3 = this.K;
        if (xk8Var.M != z3) {
            xk8Var.M = z3;
            xk8Var.invalidate();
        }
        view.setTranslationY(this.L ? an.M(36.0f) + i2 : 0.0f);
        ik8Var.invalidate();
        invalidate();
    }

    public final void i() {
        vh7 messageObject;
        mk8 mk8Var = this.w;
        if (mk8Var != null) {
            wf2[] cells = mk8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                wf2 wf2Var = cells[i];
                if (wf2Var != null && (messageObject = wf2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    uk8 uk8Var = this.f;
                    if (uk8Var != null) {
                        messageObject.e1 = uk8Var.getColorId();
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
        yk8 yk8Var;
        bk8 bk8Var;
        int i;
        uk8 uk8Var = this.f;
        if (uk8Var != null) {
            uk8Var.a(this.h, z);
        }
        wk8 wk8Var = this.a;
        if (wk8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                wk8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                wk8Var.c(aq7.a(this.r), z);
                wk8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (dm3.z()) {
                    wk8Var.e(0L, false, z);
                } else {
                    TLRPC.User b2 = kq7.w1(mfe.w0).b2(0L);
                    wk8Var.e(b2 != null ? dm3.f(b2.emoji_status) : 0L, dm3.z(), z);
                }
                wk8Var.b(this.h, z);
                wk8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.q0;
        if (!z2 && (bk8Var = (yk8Var = this.t0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                bk8Var.c(aq7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) yk8Var).currentAccount;
                bk8Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.c0;
            k();
            int i3 = this.c0;
            kk8 kk8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    kk8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                kk8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            ik8 ik8Var = this.b;
            if (i4 >= ik8Var.getChildCount()) {
                return;
            }
            View childAt = ik8Var.getChildAt(i4);
            if (childAt instanceof fk8) {
                fk8 fk8Var = (fk8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                fk8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == fk8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == fk8Var.getGiftId()), true);
            } else if (childAt instanceof r85) {
                r85 r85Var = (r85) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                r85Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == r85Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == r85Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        yk8 yk8Var = this.t0;
        jgb jgbVar = yk8Var.b;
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
        jgb jgbVar2 = z ? yk8Var.c : jgbVar;
        if ((!z || z) && jgbVar2 != null) {
            ArrayList arrayList2 = jgbVar2.l;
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
                if (jgbVar.i || !jgbVar.j) {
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
                    jgbVar2.a();
                }
            } else if (this.N != null) {
                i2 = ((e) yk8Var).currentAccount;
                long e = mfe.h(i2).e();
                for (int i10 = 0; i10 < this.N.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.N.e.get(i10);
                    if (dm3.n(tL_starGiftUnique.owner_id) != e && dm3.n(tL_starGiftUnique.host_id) != e) {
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
                ju9 ju9Var = this.N;
                if (ju9Var.z || !ju9Var.A) {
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
        xk8 xk8Var = this.I;
        if (xk8Var != null) {
            xk8Var.post(new hk8(this, b));
        }
    }

    public final void l(xk8 xk8Var) {
        int i = ord.X5;
        yk8 yk8Var = this.t0;
        int themedColor = yk8Var.getThemedColor(i);
        yk8Var.getThemedColor(ord.U6);
        int themedColor2 = yk8Var.getThemedColor(ord.t6);
        int themedColor3 = yk8Var.getThemedColor(ord.A6);
        xk8Var.w.setColor(themedColor);
        xk8Var.y = ord.q1(0.06f, themedColor3);
        xk8Var.H = themedColor2;
        xk8Var.I = themedColor3;
        cw cwVar = xk8Var.a;
        for (int i2 = 0; i2 < cwVar.getChildCount(); i2++) {
            View childAt = cwVar.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(U == xk8Var.d ? xk8Var.I : xk8Var.H);
                childAt.invalidate();
            }
        }
        cwVar.invalidate();
        xk8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.q0;
        View view = this.x;
        ik8 ik8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            mk8 mk8Var = this.w;
            this.r0 = a.getCurrentActionBarHeight() + mk8Var.getMeasuredHeight() + an.m;
            ((ViewGroup.MarginLayoutParams) mk8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + an.m;
            ((ViewGroup.MarginLayoutParams) ik8Var.getLayoutParams()).topMargin = this.r0 - an.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - an.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.r0 - an.M(16.0f);
            ik8Var.setPadding(ik8Var.getPaddingLeft(), an.M(16.0f), ik8Var.getPaddingRight(), ik8Var.getPaddingBottom());
        } else {
            this.r0 = an.M(230.0f) + an.m;
            ((ViewGroup.MarginLayoutParams) ik8Var.getLayoutParams()).topMargin = this.r0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - an.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.r0;
        }
        super.onMeasure(i, i2);
    }
}
