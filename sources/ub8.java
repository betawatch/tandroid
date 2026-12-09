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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ub8 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public tb8 E;
    public final ac8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public al9 K;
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
    public final zb8 a;
    public int a0;
    public final kb8 b;
    public int b0;
    public final gb5 c;
    public int c0;
    public final nb8 d;
    public int d0;
    public final dq4 e;
    public int e0;
    public xb8 f;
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
    public rb8 p0;
    public final /* synthetic */ bc8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final pb8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ub8(bc8 bc8Var, Context context, final int i) {
        super(context);
        jq5 jq5Var;
        iwb iwbVar;
        iwb iwbVar2;
        iwb iwbVar3;
        int i2;
        iwb iwbVar4;
        this.q0 = bc8Var;
        this.e = new dq4((byte) 14);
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
        iwb resourceProvider = bc8Var.getResourceProvider();
        sm0 sm0Var = bc8Var.H;
        kb8 kb8Var = new kb8(this, context2, resourceProvider, i);
        this.b = kb8Var;
        kb8Var.setClipToPadding(false);
        kb8Var.setSections(true);
        ((je3) kb8Var.getItemAnimator()).m = false;
        getContext();
        gb5 gb5Var = new gb5(3);
        this.c = gb5Var;
        gb5Var.O = new ls1(this, (byte) 11);
        kb8Var.i(new js(this, (byte) 8));
        kb8Var.setLayoutManager(gb5Var);
        nb8 nb8Var = new nb8(this, context, i);
        this.d = nb8Var;
        kb8Var.setAdapter(nb8Var);
        kb8Var.setOnItemClickListener(new ve9() { // from class: ib8
            @Override // ve9
            public final void d(int i3, View view) {
                zb8 zb8Var;
                ub8 ub8Var;
                int i4;
                int i5;
                ub8 ub8Var2 = ub8.this;
                bc8 bc8Var2 = ub8Var2.q0;
                ArrayList arrayList = ub8Var2.m0;
                if (view instanceof tb8) {
                    tb8 tb8Var = (tb8) view;
                    boolean z = ub8Var2.n0;
                    if (ub8Var2.p0 == null) {
                        om omVar = tb8Var.c;
                        c9a[] c9aVarArr = new c9a[1];
                        float M = bm.M(330.0f);
                        Point point = bm.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                        if (omVar != null) {
                            omVar.f();
                            tb8Var.c();
                            Rect rect = bm.Q;
                            rect.set(omVar.getBounds());
                            i5 = z ? (bm.M(12.0f) + (-rect.centerY())) - min : (-(tb8Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                            i4 = bm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        qb8 qb8Var = new qb8(ub8Var2, bc8Var2, ub8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, bc8Var2.getResourceProvider(), z ? 24 : 16, tb8Var.a(), tb8Var, c9aVarArr);
                        qb8Var.h1 = true;
                        long j = ub8Var2.n;
                        qb8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        qb8Var.setSaveState(3);
                        qb8Var.y(omVar, tb8Var);
                        rb8 rb8Var = new rb8(ub8Var2, qb8Var);
                        ub8Var2.p0 = rb8Var;
                        c9aVarArr[0] = rb8Var;
                        rb8Var.showAsDropDown(tb8Var, 0, i6, (kh6.a0 ? 3 : 5) | 48);
                        c9aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = ub8Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    ub8Var2.h = -1;
                    ub8Var2.n = 0L;
                    ub8Var2.r = null;
                    ub8Var2.s = null;
                    ub8Var2.J = null;
                    ub8Var2.i();
                    if (!z2) {
                        bc8Var2.h.i();
                    }
                    tb8 tb8Var2 = ub8Var2.E;
                    if (tb8Var2 != null) {
                        tb8Var2.b(true);
                    }
                    ub8Var2.j(true);
                    ub8Var2.f(true);
                    ub8 ub8Var3 = bc8Var2.n;
                    if (ub8Var3 == null || (zb8Var = ub8Var3.a) == null || (ub8Var = bc8Var2.h) == null) {
                        return;
                    }
                    zb8Var.a(ub8Var.h);
                    return;
                }
                int i8 = ub8Var2.c0;
                if (i3 < i8 || i3 >= ub8Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (ub8Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        ub8Var2.n = 0L;
                        ub8Var2.h = -1;
                        ub8Var2.J = null;
                        ub8Var2.r = null;
                        ub8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        ub8Var2.n = 0L;
                        ub8Var2.h = -1;
                        ub8Var2.J = null;
                        ub8Var2.r = xi7.p0(tL_starGiftUnique);
                        ub8Var2.s = null;
                    }
                    ub8Var2.j(true);
                    ub8Var2.i();
                    ub8Var2.f(true);
                    tb8 tb8Var3 = ub8Var2.E;
                    if (tb8Var3 != null) {
                        tb8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (ub8Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    ub8Var2.n = 0L;
                    ub8Var2.h = -1;
                    ub8Var2.r = null;
                    ub8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    ub8Var2.n = 0L;
                    ub8Var2.h = -1;
                    ub8Var2.r = xi7.p0(tL_starGiftUnique2);
                    ub8Var2.s = null;
                }
                ub8Var2.J = tL_starGiftUnique2;
                ub8Var2.j(true);
                ub8Var2.i();
                ub8Var2.f(true);
                tb8 tb8Var4 = ub8Var2.E;
                if (tb8Var4 != null) {
                    tb8Var4.b(true);
                }
            }
        });
        kb8Var.j(new ob8(this, i));
        addView(kb8Var, k1f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new wo2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = kh6.M0(bc8Var.a ? 2131752402 : 2131743343, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = kh6.M0(2131743342, null);
        f(false);
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        kb8Var.setItemAnimator(je3Var);
        View view = new View(getContext());
        this.x = view;
        zm0 zm0Var = new zm0(sm0Var.c(view, null, false));
        zm0Var.b(-bm.M(24.0f), true);
        zm0Var.H = dv7.w3;
        view.setBackground(zm0Var);
        addView(view, k1f.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) bc8Var).currentAccount;
            iwbVar4 = ((e) bc8Var).resourceProvider;
            this.a = new zb8(i2, 0L, iwbVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            zm0 zm0Var2 = new zm0(sm0Var.c(view2, null, false));
            zm0Var2.b(-bm.M(16.0f), false);
            view2.setBackground(zm0Var2);
            addView(view2, k1f.e(-1, 16, 55));
            Context context4 = getContext();
            jq5Var = ((e) bc8Var).parentLayout;
            iwbVar = ((e) bc8Var).resourceProvider;
            pb8 pb8Var = new pb8(context4, jq5Var, 3, 0L, iwbVar);
            this.w = pb8Var;
            pb8Var.setImportantForAccessibility(4);
            pb8Var.x = bc8Var;
            pb8Var.setClipToOutline(true);
            float M = bm.M(16.0f);
            sj sjVar = qqc.a;
            pb8Var.setOutlineProvider(new oqc(0, M));
            addView(pb8Var, k1f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        iwbVar2 = ((e) bc8Var).resourceProvider;
        ac8 ac8Var = new ac8(context5, iwbVar2);
        this.F = ac8Var;
        qm0 c = bc8Var.F.c(ac8Var, null, false);
        iwbVar3 = ((e) bc8Var).resourceProvider;
        wm0 wm0Var = new wm0(iwbVar3);
        wm0Var.e = new g10((byte) 19);
        wm0Var.d(0, 0);
        wm0Var.c(0, 0);
        wm0Var.b(0, 0);
        c.q(wm0Var);
        c.s(bm.M(18.0f));
        c.T.e = true;
        ac8Var.I = c;
        ac8Var.H = c;
        ac8Var.G = new jb8(this, b);
        ac8Var.setVisibility(4);
        addView(ac8Var, k1f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, k1f.e(-1, -2, 55));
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
        bc8 bc8Var = this.q0;
        boolean z = bc8Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = bc8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : bkc.f(f));
                    ?? r2 = this.n == bkc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : bkc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : bkc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean E0 = bc8.E0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !E0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = bc8Var.getMessagesController().M0(0L);
        if (M0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == we2.F(M0) && this.n == we2.G(M0)) {
                    TLRPC.PeerColor peerColor2 = M0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : we2.I(M0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = M0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !bc8.E0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        kb8 kb8Var = this.b;
        if (kb8Var != null) {
            for (int i = 0; i < kb8Var.getChildCount(); i++) {
                if (kb8Var.getChildAt(i) instanceof bo4) {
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
        bc8 bc8Var = this.q0;
        if (z) {
            TLRPC.User f = bc8Var.getUserConfig().f();
            this.h = bkc.f(f);
            this.n = bkc.g(f);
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
            TLRPC.User f2 = bc8Var.getUserConfig().f();
            this.h = bkc.n(f2);
            this.n = bkc.o(f2);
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
        kb8 kb8Var = this.b;
        if (z) {
            kb8Var.G0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        kb8Var.post(new jb8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        bc8 bc8Var = this.q0;
        dq4 dq4Var = this.e;
        if (tL_starGiftUnique != null) {
            ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                dq4Var.b = y7b.t1(y7b.V0(kh6.a0(null, null, 2131745809, tL_starGiftUnique.getResellAmount(jk.b).d()), true), true);
                dq4Var.c = y7b.T0(kh6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                dq4Var.b = y7b.T0(kh6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                dq4Var.c = null;
            }
        } else {
            dq4Var.b = (bc8Var.getUserConfig().p() || bc8Var.a) ? this.r != null ? this.Q : this.P : this.O;
            dq4Var.c = null;
        }
        if (bc8Var.F0() == this) {
            bc8Var.S = this;
            bc8Var.R.i((CharSequence) dq4Var.b, z, true);
            bc8Var.R.g((SpannableStringBuilder) dq4Var.c, z);
        }
    }

    public final void g() {
        l61 l61Var = this.q0.R;
        if (l61Var != null) {
            l61Var.updateColors();
        }
        pb8 pb8Var = this.w;
        if (pb8Var != null) {
            pb8Var.invalidate();
        }
        j(true);
        bm.e0(this.b, new io7(this, (byte) 9));
        ac8 ac8Var = this.F;
        if (ac8Var != null) {
            l(ac8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        ac8 ac8Var = this.F;
        if (ac8Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (ac8Var != null) {
                ac8Var.setVisibility(4);
                boolean z = this.H;
                if (ac8Var.J != z) {
                    ac8Var.J = z;
                    ac8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        gb5 gb5Var = this.c;
        this.G = gb5Var.m(i);
        kb8 kb8Var = this.b;
        int paddingTop = kb8Var.getPaddingTop() + i2;
        int K0 = gb5Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            ac8Var.setVisibility(0);
            ac8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + kb8Var.getTop()) - ac8Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            ac8Var.setVisibility(0);
            ac8Var.setTranslationY((bm.M(1.0f) + getHeight()) - ac8Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            ac8Var.setVisibility(0);
            ac8Var.setTranslationY((kb8Var.getTop() + paddingTop) - ac8Var.getTop());
        }
        boolean z3 = this.H;
        if (ac8Var.J != z3) {
            ac8Var.J = z3;
            ac8Var.invalidate();
        }
        view.setTranslationY(this.I ? bm.M(36.0f) + i2 : 0.0f);
        kb8Var.invalidate();
        invalidate();
    }

    public final void i() {
        pa7 messageObject;
        pb8 pb8Var = this.w;
        if (pb8Var != null) {
            vd2[] cells = pb8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                vd2 vd2Var = cells[i];
                if (vd2Var != null && (messageObject = vd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    xb8 xb8Var = this.f;
                    if (xb8Var != null) {
                        messageObject.e1 = xb8Var.getColorId();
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
        bc8 bc8Var;
        db8 db8Var;
        int i;
        xb8 xb8Var = this.f;
        if (xb8Var != null) {
            xb8Var.a(this.h, z);
        }
        zb8 zb8Var = this.a;
        if (zb8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                zb8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                zb8Var.c(ni7.a(this.r), z);
                zb8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (gi3.z()) {
                    zb8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = xi7.s1(njc.t0).X1(0L);
                    zb8Var.e(X1 != null ? gi3.f(X1.emoji_status) : 0L, gi3.z(), z);
                }
                zb8Var.b(this.h, z);
                zb8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (db8Var = (bc8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                db8Var.c(ni7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) bc8Var).currentAccount;
                db8Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            nb8 nb8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    nb8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                nb8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            kb8 kb8Var = this.b;
            if (i4 >= kb8Var.getChildCount()) {
                return;
            }
            View childAt = kb8Var.getChildAt(i4);
            if (childAt instanceof hb8) {
                hb8 hb8Var = (hb8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                hb8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == hb8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == hb8Var.getGiftId()), true);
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
        bc8 bc8Var = this.q0;
        j5b j5bVar = bc8Var.b;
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
        j5b j5bVar2 = z ? bc8Var.c : j5bVar;
        if ((!z || z) && j5bVar2 != null) {
            ArrayList arrayList2 = j5bVar2.l;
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
                if (j5bVar.i || !j5bVar.j) {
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
                    j5bVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) bc8Var).currentAccount;
                long e = njc.h(i2).e();
                for (int i10 = 0; i10 < this.K.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i10);
                    if (gi3.n(tL_starGiftUnique.owner_id) != e && gi3.n(tL_starGiftUnique.host_id) != e) {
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
                al9 al9Var = this.K;
                if (al9Var.z || !al9Var.A) {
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
                    this.K.r(false);
                }
            }
            int i15 = this.l0;
            i = i15 + 1;
            this.l0 = i;
            this.h0 = i15;
        }
        this.l0 = i + 1;
        this.V = i;
        ac8 ac8Var = this.F;
        if (ac8Var != null) {
            ac8Var.post(new jb8(this, b));
        }
    }

    public final void l(ac8 ac8Var) {
        int i = nwb.d6;
        bc8 bc8Var = this.q0;
        int themedColor = bc8Var.getThemedColor(i);
        bc8Var.getThemedColor(nwb.a7);
        int themedColor2 = bc8Var.getThemedColor(nwb.z6);
        int themedColor3 = bc8Var.getThemedColor(nwb.G6);
        ac8Var.w.setColor(themedColor);
        ac8Var.y = nwb.r1(0.06f, themedColor3);
        ac8Var.E = themedColor2;
        ac8Var.F = themedColor3;
        cv cvVar = ac8Var.a;
        for (int i2 = 0; i2 < cvVar.getChildCount(); i2++) {
            View childAt = cvVar.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(S == ac8Var.d ? ac8Var.F : ac8Var.E);
                childAt.invalidate();
            }
        }
        cvVar.invalidate();
        ac8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        kb8 kb8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            pb8 pb8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + pb8Var.getMeasuredHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) pb8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) kb8Var.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            kb8Var.setPadding(kb8Var.getPaddingLeft(), bm.M(16.0f), kb8Var.getPaddingRight(), kb8Var.getPaddingBottom());
        } else {
            this.o0 = bm.M(230.0f) + bm.m;
            ((ViewGroup.MarginLayoutParams) kb8Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
