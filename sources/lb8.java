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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lb8 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public kb8 E;
    public final rb8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public sk9 K;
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
    public final qb8 a;
    public int a0;
    public final bb8 b;
    public int b0;
    public final gb5 c;
    public int c0;
    public final eb8 d;
    public int d0;
    public final bq4 e;
    public int e0;
    public ob8 f;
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
    public ib8 p0;
    public final /* synthetic */ sb8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final gb8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public lb8(sb8 sb8Var, Context context, final int i) {
        super(context);
        iq5 iq5Var;
        ewb ewbVar;
        ewb ewbVar2;
        ewb ewbVar3;
        int i2;
        ewb ewbVar4;
        this.q0 = sb8Var;
        this.e = new bq4((byte) 14);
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
        ewb resourceProvider = sb8Var.getResourceProvider();
        tm0 tm0Var = sb8Var.H;
        bb8 bb8Var = new bb8(this, context2, resourceProvider, i);
        this.b = bb8Var;
        bb8Var.setClipToPadding(false);
        bb8Var.setSections(true);
        ((he3) bb8Var.getItemAnimator()).m = false;
        getContext();
        gb5 gb5Var = new gb5(3);
        this.c = gb5Var;
        gb5Var.O = new js1(this, (byte) 11);
        bb8Var.i(new js(this, (byte) 8));
        bb8Var.setLayoutManager(gb5Var);
        eb8 eb8Var = new eb8(this, context, i);
        this.d = eb8Var;
        bb8Var.setAdapter(eb8Var);
        bb8Var.setOnItemClickListener(new me9() { // from class: za8
            @Override // me9
            public final void d(int i3, View view) {
                qb8 qb8Var;
                lb8 lb8Var;
                int i4;
                int i5;
                lb8 lb8Var2 = lb8.this;
                sb8 sb8Var2 = lb8Var2.q0;
                ArrayList arrayList = lb8Var2.m0;
                if (view instanceof kb8) {
                    kb8 kb8Var = (kb8) view;
                    boolean z = lb8Var2.n0;
                    if (lb8Var2.p0 == null) {
                        nm nmVar = kb8Var.c;
                        u8a[] u8aVarArr = new u8a[1];
                        float M = am.M(330.0f);
                        Point point = am.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(am.M(324.0f), point.x * 0.95f);
                        if (nmVar != null) {
                            nmVar.f();
                            kb8Var.c();
                            Rect rect = am.Q;
                            rect.set(nmVar.getBounds());
                            i5 = z ? (am.M(12.0f) + (-rect.centerY())) - min : (-(kb8Var.getHeight() - rect.centerY())) - am.M(16.0f);
                            i4 = am.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        hb8 hb8Var = new hb8(lb8Var2, sb8Var2, lb8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, sb8Var2.getResourceProvider(), z ? 24 : 16, kb8Var.a(), kb8Var, u8aVarArr);
                        hb8Var.h1 = true;
                        long j = lb8Var2.n;
                        hb8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        hb8Var.setSaveState(3);
                        hb8Var.y(nmVar, kb8Var);
                        ib8 ib8Var = new ib8(lb8Var2, hb8Var);
                        lb8Var2.p0 = ib8Var;
                        u8aVarArr[0] = ib8Var;
                        ib8Var.showAsDropDown(kb8Var, 0, i6, (jh6.a0 ? 3 : 5) | 48);
                        u8aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = lb8Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    lb8Var2.h = -1;
                    lb8Var2.n = 0L;
                    lb8Var2.r = null;
                    lb8Var2.s = null;
                    lb8Var2.J = null;
                    lb8Var2.i();
                    if (!z2) {
                        sb8Var2.h.i();
                    }
                    kb8 kb8Var2 = lb8Var2.E;
                    if (kb8Var2 != null) {
                        kb8Var2.b(true);
                    }
                    lb8Var2.j(true);
                    lb8Var2.f(true);
                    lb8 lb8Var3 = sb8Var2.n;
                    if (lb8Var3 == null || (qb8Var = lb8Var3.a) == null || (lb8Var = sb8Var2.h) == null) {
                        return;
                    }
                    qb8Var.a(lb8Var.h);
                    return;
                }
                int i8 = lb8Var2.c0;
                if (i3 < i8 || i3 >= lb8Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (lb8Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        lb8Var2.n = 0L;
                        lb8Var2.h = -1;
                        lb8Var2.J = null;
                        lb8Var2.r = null;
                        lb8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        lb8Var2.n = 0L;
                        lb8Var2.h = -1;
                        lb8Var2.J = null;
                        lb8Var2.r = li7.p0(tL_starGiftUnique);
                        lb8Var2.s = null;
                    }
                    lb8Var2.j(true);
                    lb8Var2.i();
                    lb8Var2.f(true);
                    kb8 kb8Var3 = lb8Var2.E;
                    if (kb8Var3 != null) {
                        kb8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (lb8Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    lb8Var2.n = 0L;
                    lb8Var2.h = -1;
                    lb8Var2.r = null;
                    lb8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    lb8Var2.n = 0L;
                    lb8Var2.h = -1;
                    lb8Var2.r = li7.p0(tL_starGiftUnique2);
                    lb8Var2.s = null;
                }
                lb8Var2.J = tL_starGiftUnique2;
                lb8Var2.j(true);
                lb8Var2.i();
                lb8Var2.f(true);
                kb8 kb8Var4 = lb8Var2.E;
                if (kb8Var4 != null) {
                    kb8Var4.b(true);
                }
            }
        });
        bb8Var.j(new fb8(this, i));
        addView(bb8Var, b1f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new wo2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = jh6.M0(sb8Var.a ? 2131752403 : 2131743329, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = jh6.M0(2131743328, null);
        f(false);
        he3 he3Var = new he3();
        he3Var.n(350L);
        he3Var.o(r63.h);
        he3Var.C = false;
        he3Var.m = false;
        bb8Var.setItemAnimator(he3Var);
        View view = new View(getContext());
        this.x = view;
        an0 an0Var = new an0(tm0Var.c(view, null, false));
        an0Var.b(-am.M(24.0f), true);
        an0Var.H = ru7.w3;
        view.setBackground(an0Var);
        addView(view, b1f.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) sb8Var).currentAccount;
            ewbVar4 = ((e) sb8Var).resourceProvider;
            this.a = new qb8(i2, 0L, ewbVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            an0 an0Var2 = new an0(tm0Var.c(view2, null, false));
            an0Var2.b(-am.M(16.0f), false);
            view2.setBackground(an0Var2);
            addView(view2, b1f.e(-1, 16, 55));
            Context context4 = getContext();
            iq5Var = ((e) sb8Var).parentLayout;
            ewbVar = ((e) sb8Var).resourceProvider;
            gb8 gb8Var = new gb8(context4, iq5Var, 3, 0L, ewbVar);
            this.w = gb8Var;
            gb8Var.setImportantForAccessibility(4);
            gb8Var.x = sb8Var;
            gb8Var.setClipToOutline(true);
            float M = am.M(16.0f);
            rj rjVar = gqc.a;
            gb8Var.setOutlineProvider(new eqc(0, M));
            addView(gb8Var, b1f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        ewbVar2 = ((e) sb8Var).resourceProvider;
        rb8 rb8Var = new rb8(context5, ewbVar2);
        this.F = rb8Var;
        rm0 c = sb8Var.F.c(rb8Var, null, false);
        ewbVar3 = ((e) sb8Var).resourceProvider;
        xm0 xm0Var = new xm0(ewbVar3);
        xm0Var.e = new f10((byte) 19);
        xm0Var.d(0, 0);
        xm0Var.c(0, 0);
        xm0Var.b(0, 0);
        c.q(xm0Var);
        c.s(am.M(18.0f));
        c.T.e = true;
        rb8Var.I = c;
        rb8Var.H = c;
        rb8Var.G = new ab8(this, b);
        rb8Var.setVisibility(4);
        addView(rb8Var, b1f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, b1f.e(-1, -2, 55));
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
        sb8 sb8Var = this.q0;
        boolean z = sb8Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = sb8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : rjc.f(f));
                    ?? r2 = this.n == rjc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : rjc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : rjc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean F0 = sb8.F0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !F0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = sb8Var.getMessagesController().M0(0L);
        if (M0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == ve2.F(M0) && this.n == ve2.G(M0)) {
                    TLRPC.PeerColor peerColor2 = M0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : ve2.I(M0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = M0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !sb8.F0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        bb8 bb8Var = this.b;
        if (bb8Var != null) {
            for (int i = 0; i < bb8Var.getChildCount(); i++) {
                if (bb8Var.getChildAt(i) instanceof ao4) {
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
        sb8 sb8Var = this.q0;
        if (z) {
            TLRPC.User f = sb8Var.getUserConfig().f();
            this.h = rjc.f(f);
            this.n = rjc.g(f);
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
            TLRPC.User f2 = sb8Var.getUserConfig().f();
            this.h = rjc.n(f2);
            this.n = rjc.o(f2);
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
        bb8 bb8Var = this.b;
        if (z) {
            bb8Var.G0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        bb8Var.post(new ab8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        sb8 sb8Var = this.q0;
        bq4 bq4Var = this.e;
        if (tL_starGiftUnique != null) {
            hk resellAmount = tL_starGiftUnique.getResellAmount(ik.a);
            if (tL_starGiftUnique.resale_ton_only) {
                bq4Var.b = t7b.u1(t7b.W0(jh6.a0(null, null, 2131745801, tL_starGiftUnique.getResellAmount(ik.b).d()), true), true);
                bq4Var.c = t7b.U0(jh6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                bq4Var.b = t7b.U0(jh6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                bq4Var.c = null;
            }
        } else {
            bq4Var.b = (sb8Var.getUserConfig().p() || sb8Var.a) ? this.r != null ? this.Q : this.P : this.O;
            bq4Var.c = null;
        }
        if (sb8Var.G0() == this) {
            sb8Var.S = this;
            sb8Var.R.i((CharSequence) bq4Var.b, z, true);
            sb8Var.R.g((SpannableStringBuilder) bq4Var.c, z);
        }
    }

    public final void g() {
        l61 l61Var = this.q0.R;
        if (l61Var != null) {
            l61Var.updateColors();
        }
        gb8 gb8Var = this.w;
        if (gb8Var != null) {
            gb8Var.invalidate();
        }
        j(true);
        am.e0(this.b, new vn7(this, (byte) 9));
        rb8 rb8Var = this.F;
        if (rb8Var != null) {
            l(rb8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        rb8 rb8Var = this.F;
        if (rb8Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (rb8Var != null) {
                rb8Var.setVisibility(4);
                boolean z = this.H;
                if (rb8Var.J != z) {
                    rb8Var.J = z;
                    rb8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        gb5 gb5Var = this.c;
        this.G = gb5Var.m(i);
        bb8 bb8Var = this.b;
        int paddingTop = bb8Var.getPaddingTop() + i2;
        int K0 = gb5Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            rb8Var.setVisibility(0);
            rb8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + bb8Var.getTop()) - rb8Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            rb8Var.setVisibility(0);
            rb8Var.setTranslationY((am.M(1.0f) + getHeight()) - rb8Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            rb8Var.setVisibility(0);
            rb8Var.setTranslationY((bb8Var.getTop() + paddingTop) - rb8Var.getTop());
        }
        boolean z3 = this.H;
        if (rb8Var.J != z3) {
            rb8Var.J = z3;
            rb8Var.invalidate();
        }
        view.setTranslationY(this.I ? am.M(36.0f) + i2 : 0.0f);
        bb8Var.invalidate();
        invalidate();
    }

    public final void i() {
        ca7 messageObject;
        gb8 gb8Var = this.w;
        if (gb8Var != null) {
            td2[] cells = gb8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                td2 td2Var = cells[i];
                if (td2Var != null && (messageObject = td2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    ob8 ob8Var = this.f;
                    if (ob8Var != null) {
                        messageObject.e1 = ob8Var.getColorId();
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
        sb8 sb8Var;
        ua8 ua8Var;
        int i;
        ob8 ob8Var = this.f;
        if (ob8Var != null) {
            ob8Var.a(this.h, z);
        }
        qb8 qb8Var = this.a;
        if (qb8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                qb8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                qb8Var.c(ai7.a(this.r), z);
                qb8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (fi3.z()) {
                    qb8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = li7.s1(djc.t0).X1(0L);
                    qb8Var.e(X1 != null ? fi3.f(X1.emoji_status) : 0L, fi3.z(), z);
                }
                qb8Var.b(this.h, z);
                qb8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (ua8Var = (sb8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                ua8Var.c(ai7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) sb8Var).currentAccount;
                ua8Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            eb8 eb8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    eb8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                eb8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            bb8 bb8Var = this.b;
            if (i4 >= bb8Var.getChildCount()) {
                return;
            }
            View childAt = bb8Var.getChildAt(i4);
            if (childAt instanceof ya8) {
                ya8 ya8Var = (ya8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                ya8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == ya8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == ya8Var.getGiftId()), true);
            } else if (childAt instanceof u25) {
                u25 u25Var = (u25) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                u25Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == u25Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == u25Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        sb8 sb8Var = this.q0;
        f5b f5bVar = sb8Var.b;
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
        f5b f5bVar2 = z ? sb8Var.c : f5bVar;
        if ((!z || z) && f5bVar2 != null) {
            ArrayList arrayList2 = f5bVar2.l;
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
                if (f5bVar.i || !f5bVar.j) {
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
                    f5bVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) sb8Var).currentAccount;
                long e = djc.h(i2).e();
                for (int i10 = 0; i10 < this.K.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i10);
                    if (fi3.n(tL_starGiftUnique.owner_id) != e && fi3.n(tL_starGiftUnique.host_id) != e) {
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
                sk9 sk9Var = this.K;
                if (sk9Var.y || !sk9Var.z) {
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
                    this.K.p(false);
                }
            }
            int i15 = this.l0;
            i = i15 + 1;
            this.l0 = i;
            this.h0 = i15;
        }
        this.l0 = i + 1;
        this.V = i;
        rb8 rb8Var = this.F;
        if (rb8Var != null) {
            rb8Var.post(new ab8(this, b));
        }
    }

    public final void l(rb8 rb8Var) {
        int i = jwb.d6;
        sb8 sb8Var = this.q0;
        int themedColor = sb8Var.getThemedColor(i);
        sb8Var.getThemedColor(jwb.a7);
        int themedColor2 = sb8Var.getThemedColor(jwb.z6);
        int themedColor3 = sb8Var.getThemedColor(jwb.G6);
        rb8Var.w.setColor(themedColor);
        rb8Var.y = jwb.r1(0.06f, themedColor3);
        rb8Var.E = themedColor2;
        rb8Var.F = themedColor3;
        bv bvVar = rb8Var.a;
        for (int i2 = 0; i2 < bvVar.getChildCount(); i2++) {
            View childAt = bvVar.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(S == rb8Var.d ? rb8Var.F : rb8Var.E);
                childAt.invalidate();
            }
        }
        bvVar.invalidate();
        rb8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        bb8 bb8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            gb8 gb8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + gb8Var.getMeasuredHeight() + am.m;
            ((ViewGroup.MarginLayoutParams) gb8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + am.m;
            ((ViewGroup.MarginLayoutParams) bb8Var.getLayoutParams()).topMargin = this.o0 - am.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - am.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - am.M(16.0f);
            bb8Var.setPadding(bb8Var.getPaddingLeft(), am.M(16.0f), bb8Var.getPaddingRight(), bb8Var.getPaddingBottom());
        } else {
            this.o0 = am.M(230.0f) + am.m;
            ((ViewGroup.MarginLayoutParams) bb8Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - am.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
