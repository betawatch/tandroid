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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class he8 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public ge8 E;
    public final ne8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public wn9 K;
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
    public final me8 a;
    public int a0;
    public final yd8 b;
    public int b0;
    public final jc5 c;
    public int c0;
    public final ae8 d;
    public int d0;
    public final fn4 e;
    public int e0;
    public ke8 f;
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
    public ee8 p0;
    public final /* synthetic */ oe8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final ce8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public he8(oe8 oe8Var, Context context, final int i) {
        super(context);
        tr5 tr5Var;
        k0c k0cVar;
        k0c k0cVar2;
        k0c k0cVar3;
        int i2;
        k0c k0cVar4;
        this.q0 = oe8Var;
        Object[] objArr = 0;
        this.e = new fn4((byte) 15, false);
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
        k0c resourceProvider = oe8Var.getResourceProvider();
        sm0 sm0Var = oe8Var.H;
        yd8 yd8Var = new yd8(this, context2, resourceProvider, i);
        this.b = yd8Var;
        yd8Var.setClipToPadding(false);
        yd8Var.setSections(true);
        ((qe3) yd8Var.getItemAnimator()).m = false;
        getContext();
        jc5 jc5Var = new jc5(3);
        this.c = jc5Var;
        jc5Var.O = new es0(this, (byte) 12);
        yd8Var.i(new ks(this, (byte) 10));
        yd8Var.setLayoutManager(jc5Var);
        ae8 ae8Var = new ae8(this, context, i);
        this.d = ae8Var;
        yd8Var.setAdapter(ae8Var);
        yd8Var.setOnItemClickListener(new ph9() { // from class: wd8
            @Override // ph9
            public final void e(int i3, View view) {
                me8 me8Var;
                he8 he8Var;
                int i4;
                int i5;
                he8 he8Var2 = he8.this;
                oe8 oe8Var2 = he8Var2.q0;
                ArrayList arrayList = he8Var2.m0;
                if (view instanceof ge8) {
                    ge8 ge8Var = (ge8) view;
                    boolean z = he8Var2.n0;
                    if (he8Var2.p0 == null) {
                        om omVar = ge8Var.c;
                        zba[] zbaVarArr = new zba[1];
                        float M = bm.M(330.0f);
                        Point point = bm.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                        if (omVar != null) {
                            omVar.f();
                            ge8Var.c();
                            Rect rect = bm.Q;
                            rect.set(omVar.getBounds());
                            i5 = z ? (bm.M(12.0f) + (-rect.centerY())) - min : (-(ge8Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                            i4 = bm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        de8 de8Var = new de8(he8Var2, oe8Var2, he8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, oe8Var2.getResourceProvider(), z ? 24 : 16, ge8Var.a(), ge8Var, zbaVarArr);
                        de8Var.h1 = true;
                        long j = he8Var2.n;
                        de8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        de8Var.setSaveState(3);
                        de8Var.x(omVar, ge8Var);
                        ee8 ee8Var = new ee8(he8Var2, de8Var);
                        he8Var2.p0 = ee8Var;
                        zbaVarArr[0] = ee8Var;
                        ee8Var.showAsDropDown(ge8Var, 0, i6, (wi6.a0 ? 3 : 5) | 48);
                        zbaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = he8Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    he8Var2.h = -1;
                    he8Var2.n = 0L;
                    he8Var2.r = null;
                    he8Var2.s = null;
                    he8Var2.J = null;
                    he8Var2.i();
                    if (!z2) {
                        oe8Var2.h.i();
                    }
                    ge8 ge8Var2 = he8Var2.E;
                    if (ge8Var2 != null) {
                        ge8Var2.b(true);
                    }
                    he8Var2.j(true);
                    he8Var2.f(true);
                    he8 he8Var3 = oe8Var2.n;
                    if (he8Var3 == null || (me8Var = he8Var3.a) == null || (he8Var = oe8Var2.h) == null) {
                        return;
                    }
                    me8Var.a(he8Var.h);
                    return;
                }
                int i8 = he8Var2.c0;
                if (i3 < i8 || i3 >= he8Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (he8Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        he8Var2.n = 0L;
                        he8Var2.h = -1;
                        he8Var2.J = null;
                        he8Var2.r = null;
                        he8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        he8Var2.n = 0L;
                        he8Var2.h = -1;
                        he8Var2.J = null;
                        he8Var2.r = pk7.p0(tL_starGiftUnique);
                        he8Var2.s = null;
                    }
                    he8Var2.j(true);
                    he8Var2.i();
                    he8Var2.f(true);
                    ge8 ge8Var3 = he8Var2.E;
                    if (ge8Var3 != null) {
                        ge8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (he8Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    he8Var2.n = 0L;
                    he8Var2.h = -1;
                    he8Var2.r = null;
                    he8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    he8Var2.n = 0L;
                    he8Var2.h = -1;
                    he8Var2.r = pk7.p0(tL_starGiftUnique2);
                    he8Var2.s = null;
                }
                he8Var2.J = tL_starGiftUnique2;
                he8Var2.j(true);
                he8Var2.i();
                he8Var2.f(true);
                ge8 ge8Var4 = he8Var2.E;
                if (ge8Var4 != null) {
                    ge8Var4.b(true);
                }
            }
        });
        yd8Var.l(new be8(this, i));
        addView(yd8Var, o6f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new gp2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = wi6.M0(oe8Var.a ? 2131752400 : 2131743232, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = wi6.M0(2131743231, null);
        f(false);
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        yd8Var.setItemAnimator(qe3Var);
        View view = new View(getContext());
        this.x = view;
        ym0 ym0Var = new ym0(sm0Var.c(view, null, false));
        ym0Var.b(-bm.M(24.0f), true);
        ym0Var.H = xw7.w3;
        view.setBackground(ym0Var);
        addView(view, o6f.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) oe8Var).currentAccount;
            k0cVar4 = ((e) oe8Var).resourceProvider;
            this.a = new me8(i2, 0L, k0cVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            ym0 ym0Var2 = new ym0(sm0Var.c(view2, null, false));
            ym0Var2.b(-bm.M(16.0f), false);
            view2.setBackground(ym0Var2);
            addView(view2, o6f.e(-1, 16, 55));
            Context context4 = getContext();
            tr5Var = ((e) oe8Var).parentLayout;
            k0cVar = ((e) oe8Var).resourceProvider;
            ce8 ce8Var = new ce8(context4, tr5Var, 3, 0L, k0cVar);
            this.w = ce8Var;
            ce8Var.setImportantForAccessibility(4);
            ce8Var.y = oe8Var;
            ce8Var.setClipToOutline(true);
            float M = bm.M(16.0f);
            sj sjVar = svc.a;
            ce8Var.setOutlineProvider(new qvc(0, M));
            addView(ce8Var, o6f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        k0cVar2 = ((e) oe8Var).resourceProvider;
        ne8 ne8Var = new ne8(context5, k0cVar2);
        this.F = ne8Var;
        qm0 c = oe8Var.F.c(ne8Var, null, false);
        k0cVar3 = ((e) oe8Var).resourceProvider;
        vm0 vm0Var = new vm0(k0cVar3);
        vm0Var.e = new sz((byte) 20);
        vm0Var.f(0, 0);
        vm0Var.e(0, 0);
        vm0Var.d(0, 0);
        c.q(vm0Var);
        c.s(bm.M(18.0f));
        c.S.e = true;
        ne8Var.I = c;
        ne8Var.H = c;
        ne8Var.G = new xd8(this, objArr == true ? 1 : 0);
        ne8Var.setVisibility(4);
        addView(ne8Var, o6f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, o6f.e(-1, -2, 55));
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
        oe8 oe8Var = this.q0;
        boolean z = oe8Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = oe8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : moc.f(f));
                    ?? r2 = this.n == moc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : moc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : moc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean F0 = oe8.F0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !F0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = oe8Var.getMessagesController().M0(0L);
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
                if (j != r3 || !oe8.F0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        yd8 yd8Var = this.b;
        if (yd8Var != null) {
            for (int i = 0; i < yd8Var.getChildCount(); i++) {
                if (yd8Var.getChildAt(i) instanceof po4) {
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
        oe8 oe8Var = this.q0;
        if (z) {
            TLRPC.User f = oe8Var.getUserConfig().f();
            this.h = moc.f(f);
            this.n = moc.g(f);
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
            TLRPC.User f2 = oe8Var.getUserConfig().f();
            this.h = moc.n(f2);
            this.n = moc.o(f2);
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
        yd8 yd8Var = this.b;
        if (z) {
            yd8Var.I0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        yd8Var.post(new xd8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        oe8 oe8Var = this.q0;
        fn4 fn4Var = this.e;
        if (tL_starGiftUnique != null) {
            ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                fn4Var.b = fbb.u1(fbb.W0(wi6.a0(null, null, 2131745735, tL_starGiftUnique.getResellAmount(jk.b).d()), true), true);
                fn4Var.c = fbb.U0(wi6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                fn4Var.b = fbb.U0(wi6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                fn4Var.c = null;
            }
        } else {
            fn4Var.b = (oe8Var.getUserConfig().p() || oe8Var.a) ? this.r != null ? this.Q : this.P : this.O;
            fn4Var.c = null;
        }
        if (oe8Var.G0() == this) {
            oe8Var.S = this;
            oe8Var.R.i((CharSequence) fn4Var.b, z, true);
            oe8Var.R.g((SpannableStringBuilder) fn4Var.c, z);
        }
    }

    public final void g() {
        l61 l61Var = this.q0.R;
        if (l61Var != null) {
            l61Var.updateColors();
        }
        ce8 ce8Var = this.w;
        if (ce8Var != null) {
            ce8Var.invalidate();
        }
        j(true);
        bm.e0(this.b, new qc7(this, (byte) 11));
        ne8 ne8Var = this.F;
        if (ne8Var != null) {
            l(ne8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        ne8 ne8Var = this.F;
        if (ne8Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (ne8Var != null) {
                ne8Var.setVisibility(4);
                boolean z = this.H;
                if (ne8Var.J != z) {
                    ne8Var.J = z;
                    ne8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        jc5 jc5Var = this.c;
        this.G = jc5Var.m(i);
        yd8 yd8Var = this.b;
        int paddingTop = yd8Var.getPaddingTop() + i2;
        int K0 = jc5Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            ne8Var.setVisibility(0);
            ne8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + yd8Var.getTop()) - ne8Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            ne8Var.setVisibility(0);
            ne8Var.setTranslationY((bm.M(1.0f) + getHeight()) - ne8Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            ne8Var.setVisibility(0);
            ne8Var.setTranslationY((yd8Var.getTop() + paddingTop) - ne8Var.getTop());
        }
        boolean z3 = this.H;
        if (ne8Var.J != z3) {
            ne8Var.J = z3;
            ne8Var.invalidate();
        }
        view.setTranslationY(this.I ? bm.M(36.0f) + i2 : 0.0f);
        yd8Var.invalidate();
        invalidate();
    }

    public final void i() {
        fc7 messageObject;
        ce8 ce8Var = this.w;
        if (ce8Var != null) {
            yd2[] cells = ce8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                yd2 yd2Var = cells[i];
                if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    ke8 ke8Var = this.f;
                    if (ke8Var != null) {
                        messageObject.e1 = ke8Var.getColorId();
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
        oe8 oe8Var;
        rd8 rd8Var;
        int i;
        ke8 ke8Var = this.f;
        if (ke8Var != null) {
            ke8Var.a(this.h, z);
        }
        me8 me8Var = this.a;
        if (me8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                me8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                me8Var.c(fk7.a(this.r), z);
                me8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (qi3.z()) {
                    me8Var.e(0L, false, z);
                } else {
                    TLRPC.User Z1 = pk7.u1(znc.t0).Z1(0L);
                    me8Var.e(Z1 != null ? qi3.f(Z1.emoji_status) : 0L, qi3.z(), z);
                }
                me8Var.b(this.h, z);
                me8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (rd8Var = (oe8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                rd8Var.c(fk7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) oe8Var).currentAccount;
                rd8Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            ae8 ae8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    ae8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                ae8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            yd8 yd8Var = this.b;
            if (i4 >= yd8Var.getChildCount()) {
                return;
            }
            View childAt = yd8Var.getChildAt(i4);
            if (childAt instanceof vd8) {
                vd8 vd8Var = (vd8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                vd8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == vd8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == vd8Var.getGiftId()), true);
            } else if (childAt instanceof u35) {
                u35 u35Var = (u35) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                u35Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == u35Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == u35Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        oe8 oe8Var = this.q0;
        r8b r8bVar = oe8Var.b;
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
        r8b r8bVar2 = z ? oe8Var.c : r8bVar;
        if ((!z || z) && r8bVar2 != null) {
            ArrayList arrayList2 = r8bVar2.l;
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
                if (r8bVar.i || !r8bVar.j) {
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
                    r8bVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) oe8Var).currentAccount;
                long e = znc.h(i2).e();
                for (int i10 = 0; i10 < this.K.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i10);
                    if (qi3.n(tL_starGiftUnique.owner_id) != e && qi3.n(tL_starGiftUnique.host_id) != e) {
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
                wn9 wn9Var = this.K;
                if (wn9Var.z || !wn9Var.A) {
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
        ne8 ne8Var = this.F;
        if (ne8Var != null) {
            ne8Var.post(new xd8(this, b));
        }
    }

    public final void l(ne8 ne8Var) {
        int i = p0c.X5;
        oe8 oe8Var = this.q0;
        int themedColor = oe8Var.getThemedColor(i);
        oe8Var.getThemedColor(p0c.U6);
        int themedColor2 = oe8Var.getThemedColor(p0c.t6);
        int themedColor3 = oe8Var.getThemedColor(p0c.A6);
        ne8Var.w.setColor(themedColor);
        ne8Var.y = p0c.p1(0.06f, themedColor3);
        ne8Var.E = themedColor2;
        ne8Var.F = themedColor3;
        cv cvVar = ne8Var.a;
        for (int i2 = 0; i2 < cvVar.getChildCount(); i2++) {
            View childAt = cvVar.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(U == ne8Var.d ? ne8Var.F : ne8Var.E);
                childAt.invalidate();
            }
        }
        cvVar.invalidate();
        ne8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        yd8 yd8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            ce8 ce8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + ce8Var.getMeasuredHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) ce8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) yd8Var.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            yd8Var.setPadding(yd8Var.getPaddingLeft(), bm.M(16.0f), yd8Var.getPaddingRight(), yd8Var.getPaddingBottom());
        } else {
            this.o0 = bm.M(230.0f) + bm.m;
            ((ViewGroup.MarginLayoutParams) yd8Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
