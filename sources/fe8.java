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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fe8 extends FrameLayout {
    public static final /* synthetic */ int u0 = 0;
    public ee8 H;
    public final me8 I;
    public View J;
    public boolean K;
    public boolean L;
    public TL_stars.TL_starGiftUnique M;
    public xm9 N;
    public TL_stars.StarGift O;
    public final ArrayList P;
    public final HashMap Q;
    public final SpannableStringBuilder R;
    public final String S;
    public final String T;
    public int U;
    public int V;
    public int W;
    public final ke8 a;
    public final int a0;
    public final wd8 b;
    public int b0;
    public final pd5 c;
    public int c0;
    public final yd8 d;
    public int d0;
    public final kf4 e;
    public int e0;
    public ie8 f;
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
    public ce8 s0;
    public final /* synthetic */ ne8 t0;
    public final ae8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public fe8(ne8 ne8Var, Context context, final int i) {
        super(context);
        lr5 lr5Var;
        ule uleVar;
        ule uleVar2;
        ule uleVar3;
        int i2;
        ule uleVar4;
        this.t0 = ne8Var;
        this.e = new kf4((byte) 23);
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
        byte b = 0;
        this.j0 = 0;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.p0 = new ArrayList();
        this.q0 = i;
        c();
        Context context2 = getContext();
        ule resourceProvider = ne8Var.getResourceProvider();
        kn0 kn0Var = ne8Var.K;
        wd8 wd8Var = new wd8(this, context2, resourceProvider, i);
        this.b = wd8Var;
        wd8Var.setClipToPadding(false);
        wd8Var.setSections(true);
        ((re3) wd8Var.getItemAnimator()).m = false;
        getContext();
        pd5 pd5Var = new pd5(3);
        this.c = pd5Var;
        pd5Var.O = new ts0(this, (byte) 13);
        wd8Var.i(new ws(this, (byte) 12));
        wd8Var.setLayoutManager(pd5Var);
        yd8 yd8Var = new yd8(this, context, i);
        this.d = yd8Var;
        wd8Var.setAdapter(yd8Var);
        wd8Var.setOnItemClickListener(new qg9() { // from class: ud8
            @Override // qg9
            public final void f(int i3, View view) {
                ke8 ke8Var;
                fe8 fe8Var;
                int i4;
                int i5;
                fe8 fe8Var2 = fe8.this;
                ne8 ne8Var2 = fe8Var2.t0;
                ArrayList arrayList = fe8Var2.p0;
                if (view instanceof ee8) {
                    ee8 ee8Var = (ee8) view;
                    boolean z = fe8Var2.q0;
                    if (fe8Var2.s0 == null) {
                        an anVar = ee8Var.c;
                        hba[] hbaVarArr = new hba[1];
                        float M = nm.M(330.0f);
                        Point point = nm.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(nm.M(324.0f), point.x * 0.95f);
                        if (anVar != null) {
                            anVar.f();
                            ee8Var.c();
                            Rect rect = nm.Q;
                            rect.set(anVar.getBounds());
                            i5 = z ? (nm.M(12.0f) + (-rect.centerY())) - min : (-(ee8Var.getHeight() - rect.centerY())) - nm.M(16.0f);
                            i4 = nm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        be8 be8Var = new be8(fe8Var2, ne8Var2, fe8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, ne8Var2.getResourceProvider(), z ? 24 : 16, ee8Var.a(), ee8Var, hbaVarArr);
                        be8Var.k1 = true;
                        long j = fe8Var2.n;
                        be8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        be8Var.setSaveState(3);
                        be8Var.x(anVar, ee8Var);
                        ce8 ce8Var = new ce8(fe8Var2, be8Var);
                        fe8Var2.s0 = ce8Var;
                        hbaVarArr[0] = ce8Var;
                        ce8Var.showAsDropDown(ee8Var, 0, i6, (fj6.a0 ? 3 : 5) | 48);
                        hbaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = fe8Var2.c0;
                boolean z2 = i;
                if (i3 == i7) {
                    fe8Var2.h = -1;
                    fe8Var2.n = 0L;
                    fe8Var2.r = null;
                    fe8Var2.s = null;
                    fe8Var2.M = null;
                    fe8Var2.i();
                    if (!z2) {
                        ne8Var2.h.i();
                    }
                    ee8 ee8Var2 = fe8Var2.H;
                    if (ee8Var2 != null) {
                        ee8Var2.b(true);
                    }
                    fe8Var2.j(true);
                    fe8Var2.f(true);
                    fe8 fe8Var3 = ne8Var2.n;
                    if (fe8Var3 == null || (ke8Var = fe8Var3.a) == null || (fe8Var = ne8Var2.h) == null) {
                        return;
                    }
                    ke8Var.a(fe8Var.h);
                    return;
                }
                int i8 = fe8Var2.f0;
                if (i3 < i8 || i3 >= fe8Var2.g0) {
                    return;
                }
                int i9 = i3 - i8;
                if (fe8Var2.O == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        fe8Var2.n = 0L;
                        fe8Var2.h = -1;
                        fe8Var2.M = null;
                        fe8Var2.r = null;
                        fe8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        fe8Var2.n = 0L;
                        fe8Var2.h = -1;
                        fe8Var2.M = null;
                        fe8Var2.r = mk7.q0(tL_starGiftUnique);
                        fe8Var2.s = null;
                    }
                    fe8Var2.j(true);
                    fe8Var2.i();
                    fe8Var2.f(true);
                    ee8 ee8Var3 = fe8Var2.H;
                    if (ee8Var3 != null) {
                        ee8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (fe8Var2.N == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    fe8Var2.n = 0L;
                    fe8Var2.h = -1;
                    fe8Var2.r = null;
                    fe8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    fe8Var2.n = 0L;
                    fe8Var2.h = -1;
                    fe8Var2.r = mk7.q0(tL_starGiftUnique2);
                    fe8Var2.s = null;
                }
                fe8Var2.M = tL_starGiftUnique2;
                fe8Var2.j(true);
                fe8Var2.i();
                fe8Var2.f(true);
                ee8 ee8Var4 = fe8Var2.H;
                if (ee8Var4 != null) {
                    ee8Var4.b(true);
                }
            }
        });
        wd8Var.l(new zd8(this, i));
        addView(wd8Var, euh.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new to2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = fj6.M0(ne8Var.a ? 2131752368 : 2131743170, null);
        this.S = M0;
        this.R = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.T = fj6.M0(2131743169, null);
        f(false);
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        wd8Var.setItemAnimator(re3Var);
        View view = new View(getContext());
        this.x = view;
        rn0 rn0Var = new rn0(kn0Var.c(view, null, false));
        rn0Var.b(-nm.M(24.0f), true);
        rn0Var.K = ex7.w3;
        view.setBackground(rn0Var);
        addView(view, euh.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) ne8Var).currentAccount;
            uleVar4 = ((e) ne8Var).resourceProvider;
            this.a = new ke8(i2, 0L, uleVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            rn0 rn0Var2 = new rn0(kn0Var.c(view2, null, false));
            rn0Var2.b(-nm.M(16.0f), false);
            view2.setBackground(rn0Var2);
            addView(view2, euh.e(-1, 16, 55));
            Context context4 = getContext();
            lr5Var = ((e) ne8Var).parentLayout;
            uleVar = ((e) ne8Var).resourceProvider;
            ae8 ae8Var = new ae8(context4, lr5Var, 3, 0L, uleVar);
            this.w = ae8Var;
            ae8Var.setImportantForAccessibility(4);
            ae8Var.y = ne8Var;
            ae8Var.setClipToOutline(true);
            float M = nm.M(16.0f);
            hk hkVar = uif.a;
            ae8Var.setOutlineProvider(new sif(0, M));
            addView(ae8Var, euh.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        uleVar2 = ((e) ne8Var).resourceProvider;
        me8 me8Var = new me8(context5, uleVar2);
        this.I = me8Var;
        in0 c = ne8Var.I.c(me8Var, null, false);
        uleVar3 = ((e) ne8Var).resourceProvider;
        nn0 nn0Var = new nn0(uleVar3);
        nn0Var.e = new jz((byte) 22);
        nn0Var.f(0, 0);
        nn0Var.e(0, 0);
        nn0Var.d(0, 0);
        c.q(nn0Var);
        c.s(nm.M(18.0f));
        c.V.e = true;
        me8Var.L = c;
        me8Var.K = c;
        me8Var.J = new vd8(this, b);
        me8Var.setVisibility(4);
        addView(me8Var, euh.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, euh.e(-1, -2, 55));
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
        ne8 ne8Var = this.t0;
        boolean z = ne8Var.a;
        boolean z2 = this.q0;
        if (!z) {
            k2d f = ne8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : faf.f(f));
                    ?? r2 = this.n == faf.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : faf.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : faf.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean M0 = ne8.M0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !M0) {
                    }
                }
            }
            return false;
        }
        bxb O0 = ne8Var.getMessagesController().O0(0L);
        if (O0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == qe2.F(O0) && this.n == qe2.G(O0)) {
                    TLRPC.PeerColor peerColor2 = O0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (O0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : qe2.I(O0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = O0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !ne8.M0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        wd8 wd8Var = this.b;
        if (wd8Var != null) {
            for (int i = 0; i < wd8Var.getChildCount(); i++) {
                if (wd8Var.getChildAt(i) instanceof lp4) {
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
        ne8 ne8Var = this.t0;
        if (z) {
            k2d f = ne8Var.getUserConfig().f();
            this.h = faf.f(f);
            this.n = faf.g(f);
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
            k2d f2 = ne8Var.getUserConfig().f();
            this.h = faf.n(f2);
            this.n = faf.o(f2);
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
        wd8 wd8Var = this.b;
        if (z) {
            wd8Var.I0();
        }
        d();
        if (!z || (i = this.l0) < 0) {
            return;
        }
        this.c.g1(i, this.t0.f);
        wd8Var.post(new vd8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.M;
        ne8 ne8Var = this.t0;
        kf4 kf4Var = this.e;
        if (tL_starGiftUnique != null) {
            uk resellAmount = tL_starGiftUnique.getResellAmount(vk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                kf4Var.b = l9b.B1(l9b.d1(fj6.a0(null, null, 2131745674, tL_starGiftUnique.getResellAmount(vk.b).d()), true), true);
                kf4Var.c = l9b.b1(fj6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                kf4Var.b = l9b.b1(fj6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                kf4Var.c = null;
            }
        } else {
            kf4Var.b = (ne8Var.getUserConfig().p() || ne8Var.a) ? this.r != null ? this.T : this.S : this.R;
            kf4Var.c = null;
        }
        if (ne8Var.N0() == this) {
            ne8Var.V = this;
            ne8Var.U.i((CharSequence) kf4Var.b, z, true);
            ne8Var.U.g((SpannableStringBuilder) kf4Var.c, z);
        }
    }

    public final void g() {
        w61 w61Var = this.t0.U;
        if (w61Var != null) {
            w61Var.updateColors();
        }
        ae8 ae8Var = this.w;
        if (ae8Var != null) {
            ae8Var.invalidate();
        }
        j(true);
        nm.e0(this.b, new mc7(this, (byte) 11));
        me8 me8Var = this.I;
        if (me8Var != null) {
            l(me8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.t0.f;
        View view = this.x;
        me8 me8Var = this.I;
        if (me8Var == null || (i = this.l0) < 0) {
            this.K = false;
            this.L = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (me8Var != null) {
                me8Var.setVisibility(4);
                boolean z = this.K;
                if (me8Var.M != z) {
                    me8Var.M = z;
                    me8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        pd5 pd5Var = this.c;
        this.J = pd5Var.m(i);
        wd8 wd8Var = this.b;
        int paddingTop = wd8Var.getPaddingTop() + i2;
        int K0 = pd5Var.K0();
        View view2 = this.J;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.L = z2;
            this.K = !z2;
            me8Var.setVisibility(0);
            me8Var.setTranslationY((Math.max(this.J.getTop(), paddingTop) + wd8Var.getTop()) - me8Var.getTop());
        } else if (K0 == -1 || K0 <= this.l0) {
            this.L = false;
            this.K = false;
            me8Var.setVisibility(0);
            me8Var.setTranslationY((nm.M(1.0f) + getHeight()) - me8Var.getTop());
        } else {
            this.L = true;
            this.K = false;
            me8Var.setVisibility(0);
            me8Var.setTranslationY((wd8Var.getTop() + paddingTop) - me8Var.getTop());
        }
        boolean z3 = this.K;
        if (me8Var.M != z3) {
            me8Var.M = z3;
            me8Var.invalidate();
        }
        view.setTranslationY(this.L ? nm.M(36.0f) + i2 : 0.0f);
        wd8Var.invalidate();
        invalidate();
    }

    public final void i() {
        dc7 messageObject;
        ae8 ae8Var = this.w;
        if (ae8Var != null) {
            pd2[] cells = ae8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                pd2 pd2Var = cells[i];
                if (pd2Var != null && (messageObject = pd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    ie8 ie8Var = this.f;
                    if (ie8Var != null) {
                        messageObject.e1 = ie8Var.getColorId();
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
        ne8 ne8Var;
        pd8 pd8Var;
        int i;
        ie8 ie8Var = this.f;
        if (ie8Var != null) {
            ie8Var.a(this.h, z);
        }
        ke8 ke8Var = this.a;
        if (ke8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                ke8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                ke8Var.c(ck7.a(this.r), z);
                ke8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (gj3.z()) {
                    ke8Var.e(0L, false, z);
                } else {
                    k2d b2 = mk7.w1(t9f.w0).b2(0L);
                    ke8Var.e(b2 != null ? gj3.f(b2.emoji_status) : 0L, gj3.z(), z);
                }
                ke8Var.b(this.h, z);
                ke8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.q0;
        if (!z2 && (pd8Var = (ne8Var = this.t0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                pd8Var.c(ck7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) ne8Var).currentAccount;
                pd8Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.c0;
            k();
            int i3 = this.c0;
            yd8 yd8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    yd8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                yd8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            wd8 wd8Var = this.b;
            if (i4 >= wd8Var.getChildCount()) {
                return;
            }
            View childAt = wd8Var.getChildAt(i4);
            if (childAt instanceof td8) {
                td8 td8Var = (td8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                td8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == td8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == td8Var.getGiftId()), true);
            } else if (childAt instanceof q45) {
                q45 q45Var = (q45) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                q45Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == q45Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == q45Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        ne8 ne8Var = this.t0;
        y6b y6bVar = ne8Var.b;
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
        y6b y6bVar2 = z ? ne8Var.c : y6bVar;
        if ((!z || z) && y6bVar2 != null) {
            ArrayList arrayList2 = y6bVar2.l;
            this.o0 = i + 1;
            this.l0 = i;
            if (this.O == null) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    TL_stars.StarGift starGift = ((voc) arrayList2.get(i4)).gift;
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
                if (y6bVar.i || !y6bVar.j) {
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
                    y6bVar2.a();
                }
            } else if (this.N != null) {
                i2 = ((e) ne8Var).currentAccount;
                long e = t9f.h(i2).e();
                for (int i10 = 0; i10 < this.N.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.N.e.get(i10);
                    if (gj3.n(tL_starGiftUnique.owner_id) != e && gj3.n(tL_starGiftUnique.host_id) != e) {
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
                xm9 xm9Var = this.N;
                if (xm9Var.A || !xm9Var.B) {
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
                    this.N.r(false);
                }
            }
            int i15 = this.o0;
            i = i15 + 1;
            this.o0 = i;
            this.k0 = i15;
        }
        this.o0 = i + 1;
        this.b0 = i;
        me8 me8Var = this.I;
        if (me8Var != null) {
            me8Var.post(new vd8(this, b));
        }
    }

    public final void l(me8 me8Var) {
        int i = yle.X5;
        ne8 ne8Var = this.t0;
        int themedColor = ne8Var.getThemedColor(i);
        ne8Var.getThemedColor(yle.U6);
        int themedColor2 = ne8Var.getThemedColor(yle.t6);
        int themedColor3 = ne8Var.getThemedColor(yle.A6);
        me8Var.w.setColor(themedColor);
        me8Var.y = yle.q1(0.06f, themedColor3);
        me8Var.H = themedColor2;
        me8Var.I = themedColor3;
        le8 le8Var = me8Var.a;
        for (int i2 = 0; i2 < le8Var.getChildCount(); i2++) {
            View childAt = le8Var.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(U == me8Var.d ? me8Var.I : me8Var.H);
                childAt.invalidate();
            }
        }
        le8Var.invalidate();
        me8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.q0;
        View view = this.x;
        wd8 wd8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            ae8 ae8Var = this.w;
            this.r0 = a.getCurrentActionBarHeight() + ae8Var.getMeasuredHeight() + nm.m;
            ((ViewGroup.MarginLayoutParams) ae8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + nm.m;
            ((ViewGroup.MarginLayoutParams) wd8Var.getLayoutParams()).topMargin = this.r0 - nm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - nm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.r0 - nm.M(16.0f);
            wd8Var.setPadding(wd8Var.getPaddingLeft(), nm.M(16.0f), wd8Var.getPaddingRight(), wd8Var.getPaddingBottom());
        } else {
            this.r0 = nm.M(230.0f) + nm.m;
            ((ViewGroup.MarginLayoutParams) wd8Var.getLayoutParams()).topMargin = this.r0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - nm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.r0;
        }
        super.onMeasure(i, i2);
    }
}
