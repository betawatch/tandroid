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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ia8 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public ha8 E;
    public final oa8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public vj9 K;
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
    public final na8 a;
    public int a0;
    public final y98 b;
    public int b0;
    public final v95 c;
    public int c0;
    public final ba8 d;
    public int d0;
    public final nm4 e;
    public int e0;
    public la8 f;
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
    public fa8 p0;
    public final /* synthetic */ pa8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final da8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ia8(pa8 pa8Var, Context context, final int i) {
        super(context);
        zo5 zo5Var;
        hvb hvbVar;
        hvb hvbVar2;
        hvb hvbVar3;
        int i2;
        hvb hvbVar4;
        this.q0 = pa8Var;
        Object[] objArr = 0;
        this.e = new nm4((byte) 15, false);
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
        hvb resourceProvider = pa8Var.getResourceProvider();
        jm0 jm0Var = pa8Var.H;
        y98 y98Var = new y98(this, context2, resourceProvider, i);
        this.b = y98Var;
        y98Var.setClipToPadding(false);
        y98Var.setSections(true);
        ((yd3) y98Var.getItemAnimator()).m = false;
        getContext();
        v95 v95Var = new v95(3);
        this.c = v95Var;
        v95Var.O = new as1(this, (byte) 11);
        y98Var.i(new xr(this, (byte) 8));
        y98Var.setLayoutManager(v95Var);
        ba8 ba8Var = new ba8(this, context, i);
        this.d = ba8Var;
        y98Var.setAdapter(ba8Var);
        y98Var.setOnItemClickListener(new hd9() { // from class: w98
            @Override // hd9
            public final void c(int i3, View view) {
                na8 na8Var;
                ia8 ia8Var;
                int i4;
                int i5;
                ia8 ia8Var2 = ia8.this;
                pa8 pa8Var2 = ia8Var2.q0;
                ArrayList arrayList = ia8Var2.m0;
                if (view instanceof ha8) {
                    ha8 ha8Var = (ha8) view;
                    boolean z = ia8Var2.n0;
                    if (ia8Var2.p0 == null) {
                        cm cmVar = ha8Var.c;
                        w7a[] w7aVarArr = new w7a[1];
                        float M = pl.M(330.0f);
                        Point point = pl.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(pl.M(324.0f), point.x * 0.95f);
                        if (cmVar != null) {
                            cmVar.f();
                            ha8Var.c();
                            Rect rect = pl.Q;
                            rect.set(cmVar.getBounds());
                            i5 = z ? (pl.M(12.0f) + (-rect.centerY())) - min : (-(ha8Var.getHeight() - rect.centerY())) - pl.M(16.0f);
                            i4 = pl.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        ea8 ea8Var = new ea8(ia8Var2, pa8Var2, ia8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, pa8Var2.getResourceProvider(), z ? 24 : 16, ha8Var.a(), ha8Var, w7aVarArr);
                        ea8Var.h1 = true;
                        long j = ia8Var2.n;
                        ea8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        ea8Var.setSaveState(3);
                        ea8Var.y(cmVar, ha8Var);
                        fa8 fa8Var = new fa8(ia8Var2, ea8Var);
                        ia8Var2.p0 = fa8Var;
                        w7aVarArr[0] = fa8Var;
                        fa8Var.showAsDropDown(ha8Var, 0, i6, (ag6.a0 ? 3 : 5) | 48);
                        w7aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = ia8Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    ia8Var2.h = -1;
                    ia8Var2.n = 0L;
                    ia8Var2.r = null;
                    ia8Var2.s = null;
                    ia8Var2.J = null;
                    ia8Var2.i();
                    if (!z2) {
                        pa8Var2.h.i();
                    }
                    ha8 ha8Var2 = ia8Var2.E;
                    if (ha8Var2 != null) {
                        ha8Var2.b(true);
                    }
                    ia8Var2.j(true);
                    ia8Var2.f(true);
                    ia8 ia8Var3 = pa8Var2.n;
                    if (ia8Var3 == null || (na8Var = ia8Var3.a) == null || (ia8Var = pa8Var2.h) == null) {
                        return;
                    }
                    na8Var.a(ia8Var.h);
                    return;
                }
                int i8 = ia8Var2.c0;
                if (i3 < i8 || i3 >= ia8Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (ia8Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        ia8Var2.n = 0L;
                        ia8Var2.h = -1;
                        ia8Var2.J = null;
                        ia8Var2.r = null;
                        ia8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        ia8Var2.n = 0L;
                        ia8Var2.h = -1;
                        ia8Var2.J = null;
                        ia8Var2.r = kh7.p0(tL_starGiftUnique);
                        ia8Var2.s = null;
                    }
                    ia8Var2.j(true);
                    ia8Var2.i();
                    ia8Var2.f(true);
                    ha8 ha8Var3 = ia8Var2.E;
                    if (ha8Var3 != null) {
                        ha8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (ia8Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    ia8Var2.n = 0L;
                    ia8Var2.h = -1;
                    ia8Var2.r = null;
                    ia8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    ia8Var2.n = 0L;
                    ia8Var2.h = -1;
                    ia8Var2.r = kh7.p0(tL_starGiftUnique2);
                    ia8Var2.s = null;
                }
                ia8Var2.J = tL_starGiftUnique2;
                ia8Var2.j(true);
                ia8Var2.i();
                ia8Var2.f(true);
                ha8 ha8Var4 = ia8Var2.E;
                if (ha8Var4 != null) {
                    ha8Var4.b(true);
                }
            }
        });
        y98Var.j(new ca8(this, i));
        addView(y98Var, j0f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new no2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = ag6.M0(pa8Var.a ? 2131752401 : 2131743351, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = ag6.M0(2131743350, null);
        f(false);
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        y98Var.setItemAnimator(yd3Var);
        View view = new View(getContext());
        this.x = view;
        pm0 pm0Var = new pm0(jm0Var.c(view, null, false));
        pm0Var.b(-pl.M(24.0f), true);
        pm0Var.H = rt7.w3;
        view.setBackground(pm0Var);
        addView(view, j0f.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) pa8Var).currentAccount;
            hvbVar4 = ((e) pa8Var).resourceProvider;
            this.a = new na8(i2, 0L, hvbVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            pm0 pm0Var2 = new pm0(jm0Var.c(view2, null, false));
            pm0Var2.b(-pl.M(16.0f), false);
            view2.setBackground(pm0Var2);
            addView(view2, j0f.e(-1, 16, 55));
            Context context4 = getContext();
            zo5Var = ((e) pa8Var).parentLayout;
            hvbVar = ((e) pa8Var).resourceProvider;
            da8 da8Var = new da8(context4, zo5Var, 3, 0L, hvbVar);
            this.w = da8Var;
            da8Var.setImportantForAccessibility(4);
            da8Var.x = pa8Var;
            da8Var.setClipToOutline(true);
            float M = pl.M(16.0f);
            gj gjVar = ppc.a;
            da8Var.setOutlineProvider(new npc(0, M));
            addView(da8Var, j0f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        hvbVar2 = ((e) pa8Var).resourceProvider;
        oa8 oa8Var = new oa8(context5, hvbVar2);
        this.F = oa8Var;
        hm0 c = pa8Var.F.c(oa8Var, null, false);
        hvbVar3 = ((e) pa8Var).resourceProvider;
        mm0 mm0Var = new mm0(hvbVar3);
        mm0Var.e = new w00((byte) 19);
        mm0Var.f(0, 0);
        mm0Var.e(0, 0);
        mm0Var.d(0, 0);
        c.q(mm0Var);
        c.s(pl.M(18.0f));
        c.S.e = true;
        oa8Var.I = c;
        oa8Var.H = c;
        oa8Var.G = new x98(this, objArr == true ? 1 : 0);
        oa8Var.setVisibility(4);
        addView(oa8Var, j0f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, j0f.e(-1, -2, 55));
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
        pa8 pa8Var = this.q0;
        boolean z = pa8Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = pa8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : bjc.f(f));
                    ?? r2 = this.n == bjc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : bjc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : bjc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean E0 = pa8.E0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !E0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = pa8Var.getMessagesController().M0(0L);
        if (M0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == ne2.F(M0) && this.n == ne2.G(M0)) {
                    TLRPC.PeerColor peerColor2 = M0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : ne2.I(M0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = M0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !pa8.E0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        y98 y98Var = this.b;
        if (y98Var != null) {
            for (int i = 0; i < y98Var.getChildCount(); i++) {
                if (y98Var.getChildAt(i) instanceof vn4) {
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
        pa8 pa8Var = this.q0;
        if (z) {
            TLRPC.User f = pa8Var.getUserConfig().f();
            this.h = bjc.f(f);
            this.n = bjc.g(f);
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
            TLRPC.User f2 = pa8Var.getUserConfig().f();
            this.h = bjc.n(f2);
            this.n = bjc.o(f2);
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
        y98 y98Var = this.b;
        if (z) {
            y98Var.G0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        y98Var.post(new x98(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        pa8 pa8Var = this.q0;
        nm4 nm4Var = this.e;
        if (tL_starGiftUnique != null) {
            wj resellAmount = tL_starGiftUnique.getResellAmount(xj.a);
            if (tL_starGiftUnique.resale_ton_only) {
                nm4Var.b = t6b.t1(t6b.V0(ag6.a0(null, null, 2131745817, tL_starGiftUnique.getResellAmount(xj.b).d()), true), true);
                nm4Var.c = t6b.T0(ag6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                nm4Var.b = t6b.T0(ag6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                nm4Var.c = null;
            }
        } else {
            nm4Var.b = (pa8Var.getUserConfig().p() || pa8Var.a) ? this.r != null ? this.Q : this.P : this.O;
            nm4Var.c = null;
        }
        if (pa8Var.F0() == this) {
            pa8Var.S = this;
            pa8Var.R.i((CharSequence) nm4Var.b, z, true);
            pa8Var.R.g((SpannableStringBuilder) nm4Var.c, z);
        }
    }

    public final void g() {
        b61 b61Var = this.q0.R;
        if (b61Var != null) {
            b61Var.updateColors();
        }
        da8 da8Var = this.w;
        if (da8Var != null) {
            da8Var.invalidate();
        }
        j(true);
        pl.e0(this.b, new wm7(this, (byte) 9));
        oa8 oa8Var = this.F;
        if (oa8Var != null) {
            l(oa8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        oa8 oa8Var = this.F;
        if (oa8Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (oa8Var != null) {
                oa8Var.setVisibility(4);
                boolean z = this.H;
                if (oa8Var.J != z) {
                    oa8Var.J = z;
                    oa8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        v95 v95Var = this.c;
        this.G = v95Var.m(i);
        y98 y98Var = this.b;
        int paddingTop = y98Var.getPaddingTop() + i2;
        int K0 = v95Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            oa8Var.setVisibility(0);
            oa8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + y98Var.getTop()) - oa8Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            oa8Var.setVisibility(0);
            oa8Var.setTranslationY((pl.M(1.0f) + getHeight()) - oa8Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            oa8Var.setVisibility(0);
            oa8Var.setTranslationY((y98Var.getTop() + paddingTop) - oa8Var.getTop());
        }
        boolean z3 = this.H;
        if (oa8Var.J != z3) {
            oa8Var.J = z3;
            oa8Var.invalidate();
        }
        view.setTranslationY(this.I ? pl.M(36.0f) + i2 : 0.0f);
        y98Var.invalidate();
        invalidate();
    }

    public final void i() {
        e97 messageObject;
        da8 da8Var = this.w;
        if (da8Var != null) {
            ld2[] cells = da8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                ld2 ld2Var = cells[i];
                if (ld2Var != null && (messageObject = ld2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    la8 la8Var = this.f;
                    if (la8Var != null) {
                        messageObject.e1 = la8Var.getColorId();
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
        pa8 pa8Var;
        r98 r98Var;
        int i;
        la8 la8Var = this.f;
        if (la8Var != null) {
            la8Var.a(this.h, z);
        }
        na8 na8Var = this.a;
        if (na8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                na8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                na8Var.c(ah7.a(this.r), z);
                na8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (uh3.z()) {
                    na8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = kh7.s1(nic.t0).X1(0L);
                    na8Var.e(X1 != null ? uh3.f(X1.emoji_status) : 0L, uh3.z(), z);
                }
                na8Var.b(this.h, z);
                na8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (r98Var = (pa8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                r98Var.c(ah7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) pa8Var).currentAccount;
                r98Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            ba8 ba8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    ba8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                ba8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            y98 y98Var = this.b;
            if (i4 >= y98Var.getChildCount()) {
                return;
            }
            View childAt = y98Var.getChildAt(i4);
            if (childAt instanceof v98) {
                v98 v98Var = (v98) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                v98Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == v98Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == v98Var.getGiftId()), true);
            } else if (childAt instanceof k15) {
                k15 k15Var = (k15) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                k15Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == k15Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == k15Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        pa8 pa8Var = this.q0;
        f4b f4bVar = pa8Var.b;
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
        f4b f4bVar2 = z ? pa8Var.c : f4bVar;
        if ((!z || z) && f4bVar2 != null) {
            ArrayList arrayList2 = f4bVar2.l;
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
                if (f4bVar.i || !f4bVar.j) {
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
                    f4bVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) pa8Var).currentAccount;
                long e = nic.h(i2).e();
                for (int i10 = 0; i10 < this.K.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i10);
                    if (uh3.n(tL_starGiftUnique.owner_id) != e && uh3.n(tL_starGiftUnique.host_id) != e) {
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
                vj9 vj9Var = this.K;
                if (vj9Var.z || !vj9Var.A) {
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
                    this.K.o(false);
                }
            }
            int i15 = this.l0;
            i = i15 + 1;
            this.l0 = i;
            this.h0 = i15;
        }
        this.l0 = i + 1;
        this.V = i;
        oa8 oa8Var = this.F;
        if (oa8Var != null) {
            oa8Var.post(new x98(this, b));
        }
    }

    public final void l(oa8 oa8Var) {
        int i = lvb.d6;
        pa8 pa8Var = this.q0;
        int themedColor = pa8Var.getThemedColor(i);
        pa8Var.getThemedColor(lvb.a7);
        int themedColor2 = pa8Var.getThemedColor(lvb.z6);
        int themedColor3 = pa8Var.getThemedColor(lvb.G6);
        oa8Var.w.setColor(themedColor);
        oa8Var.y = lvb.p1(0.06f, themedColor3);
        oa8Var.E = themedColor2;
        oa8Var.F = themedColor3;
        su suVar = oa8Var.a;
        for (int i2 = 0; i2 < suVar.getChildCount(); i2++) {
            View childAt = suVar.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(S == oa8Var.d ? oa8Var.F : oa8Var.E);
                childAt.invalidate();
            }
        }
        suVar.invalidate();
        oa8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        y98 y98Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            da8 da8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + da8Var.getMeasuredHeight() + pl.m;
            ((ViewGroup.MarginLayoutParams) da8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pl.m;
            ((ViewGroup.MarginLayoutParams) y98Var.getLayoutParams()).topMargin = this.o0 - pl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - pl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - pl.M(16.0f);
            y98Var.setPadding(y98Var.getPaddingLeft(), pl.M(16.0f), y98Var.getPaddingRight(), y98Var.getPaddingBottom());
        } else {
            this.o0 = pl.M(230.0f) + pl.m;
            ((ViewGroup.MarginLayoutParams) y98Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - pl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
