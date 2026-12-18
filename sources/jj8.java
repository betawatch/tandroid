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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jj8 extends FrameLayout {
    public static final /* synthetic */ int u0 = 0;
    public ij8 H;
    public final pj8 I;
    public View J;
    public boolean K;
    public boolean L;
    public TL_stars.TL_starGiftUnique M;
    public ys9 N;
    public TL_stars.StarGift O;
    public final ArrayList P;
    public final HashMap Q;
    public final SpannableStringBuilder R;
    public final String S;
    public final String T;
    public int U;
    public int V;
    public int W;
    public final oj8 a;
    public final int a0;
    public final aj8 b;
    public int b0;
    public final tg5 c;
    public int c0;
    public final cj8 d;
    public int d0;
    public final bb4 e;
    public int e0;
    public mj8 f;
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
    public gj8 s0;
    public final /* synthetic */ qj8 t0;
    public final ej8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public jj8(qj8 qj8Var, Context context, final int i) {
        super(context);
        aw5 aw5Var;
        f6c f6cVar;
        f6c f6cVar2;
        f6c f6cVar3;
        int i2;
        f6c f6cVar4;
        this.t0 = qj8Var;
        Object[] objArr = 0;
        this.e = new bb4((byte) 19, false);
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
        f6c resourceProvider = qj8Var.getResourceProvider();
        jn0 jn0Var = qj8Var.K;
        aj8 aj8Var = new aj8(this, context2, resourceProvider, i);
        this.b = aj8Var;
        aj8Var.setClipToPadding(false);
        aj8Var.setSections(true);
        ((pg3) aj8Var.getItemAnimator()).m = false;
        getContext();
        tg5 tg5Var = new tg5(3);
        this.c = tg5Var;
        tg5Var.O = new ws0(this, (byte) 12);
        aj8Var.i(new ls(this, (byte) 10));
        aj8Var.setLayoutManager(tg5Var);
        cj8 cj8Var = new cj8(this, context, i);
        this.d = cj8Var;
        aj8Var.setAdapter(cj8Var);
        aj8Var.setOnItemClickListener(new pm9() { // from class: yi8
            @Override // pm9
            public final void d(int i3, View view) {
                oj8 oj8Var;
                jj8 jj8Var;
                int i4;
                int i5;
                jj8 jj8Var2 = jj8.this;
                qj8 qj8Var2 = jj8Var2.t0;
                ArrayList arrayList = jj8Var2.p0;
                if (view instanceof ij8) {
                    ij8 ij8Var = (ij8) view;
                    boolean z = jj8Var2.q0;
                    if (jj8Var2.s0 == null) {
                        pm pmVar = ij8Var.c;
                        zha[] zhaVarArr = new zha[1];
                        float M = cm.M(330.0f);
                        Point point = cm.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(cm.M(324.0f), point.x * 0.95f);
                        if (pmVar != null) {
                            pmVar.f();
                            ij8Var.c();
                            Rect rect = cm.Q;
                            rect.set(pmVar.getBounds());
                            i5 = z ? (cm.M(12.0f) + (-rect.centerY())) - min : (-(ij8Var.getHeight() - rect.centerY())) - cm.M(16.0f);
                            i4 = cm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        fj8 fj8Var = new fj8(jj8Var2, qj8Var2, jj8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, qj8Var2.getResourceProvider(), z ? 24 : 16, ij8Var.a(), ij8Var, zhaVarArr);
                        fj8Var.k1 = true;
                        long j = jj8Var2.n;
                        fj8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        fj8Var.setSaveState(3);
                        fj8Var.x(pmVar, ij8Var);
                        gj8 gj8Var = new gj8(jj8Var2, fj8Var);
                        jj8Var2.s0 = gj8Var;
                        zhaVarArr[0] = gj8Var;
                        gj8Var.showAsDropDown(ij8Var, 0, i6, (on6.a0 ? 3 : 5) | 48);
                        zhaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = jj8Var2.c0;
                boolean z2 = i;
                if (i3 == i7) {
                    jj8Var2.h = -1;
                    jj8Var2.n = 0L;
                    jj8Var2.r = null;
                    jj8Var2.s = null;
                    jj8Var2.M = null;
                    jj8Var2.i();
                    if (!z2) {
                        qj8Var2.h.i();
                    }
                    ij8 ij8Var2 = jj8Var2.H;
                    if (ij8Var2 != null) {
                        ij8Var2.b(true);
                    }
                    jj8Var2.j(true);
                    jj8Var2.f(true);
                    jj8 jj8Var3 = qj8Var2.n;
                    if (jj8Var3 == null || (oj8Var = jj8Var3.a) == null || (jj8Var = qj8Var2.h) == null) {
                        return;
                    }
                    oj8Var.a(jj8Var.h);
                    return;
                }
                int i8 = jj8Var2.f0;
                if (i3 < i8 || i3 >= jj8Var2.g0) {
                    return;
                }
                int i9 = i3 - i8;
                if (jj8Var2.O == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        jj8Var2.n = 0L;
                        jj8Var2.h = -1;
                        jj8Var2.M = null;
                        jj8Var2.r = null;
                        jj8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        jj8Var2.n = 0L;
                        jj8Var2.h = -1;
                        jj8Var2.M = null;
                        jj8Var2.r = ep7.p0(tL_starGiftUnique);
                        jj8Var2.s = null;
                    }
                    jj8Var2.j(true);
                    jj8Var2.i();
                    jj8Var2.f(true);
                    ij8 ij8Var3 = jj8Var2.H;
                    if (ij8Var3 != null) {
                        ij8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (jj8Var2.N == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    jj8Var2.n = 0L;
                    jj8Var2.h = -1;
                    jj8Var2.r = null;
                    jj8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    jj8Var2.n = 0L;
                    jj8Var2.h = -1;
                    jj8Var2.r = ep7.p0(tL_starGiftUnique2);
                    jj8Var2.s = null;
                }
                jj8Var2.M = tL_starGiftUnique2;
                jj8Var2.j(true);
                jj8Var2.i();
                jj8Var2.f(true);
                ij8 ij8Var4 = jj8Var2.H;
                if (ij8Var4 != null) {
                    ij8Var4.b(true);
                }
            }
        });
        aj8Var.l(new dj8(this, i));
        addView(aj8Var, zdf.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new mq2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = on6.M0(qj8Var.a ? 2131752403 : 2131743277, null);
        this.S = M0;
        this.R = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.T = on6.M0(2131743276, null);
        f(false);
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        aj8Var.setItemAnimator(pg3Var);
        View view = new View(getContext());
        this.x = view;
        rn0 rn0Var = new rn0(jn0Var.c(view, null, false));
        rn0Var.b(-cm.M(24.0f), true);
        rn0Var.K = v18.w3;
        view.setBackground(rn0Var);
        addView(view, zdf.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) qj8Var).currentAccount;
            f6cVar4 = ((e) qj8Var).resourceProvider;
            this.a = new oj8(i2, 0L, f6cVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            rn0 rn0Var2 = new rn0(jn0Var.c(view2, null, false));
            rn0Var2.b(-cm.M(16.0f), false);
            view2.setBackground(rn0Var2);
            addView(view2, zdf.e(-1, 16, 55));
            Context context4 = getContext();
            aw5Var = ((e) qj8Var).parentLayout;
            f6cVar = ((e) qj8Var).resourceProvider;
            ej8 ej8Var = new ej8(context4, aw5Var, 3, 0L, f6cVar);
            this.w = ej8Var;
            ej8Var.setImportantForAccessibility(4);
            ej8Var.y = qj8Var;
            ej8Var.setClipToOutline(true);
            float M = cm.M(16.0f);
            tj tjVar = t2d.a;
            ej8Var.setOutlineProvider(new r2d(0, M));
            addView(ej8Var, zdf.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        f6cVar2 = ((e) qj8Var).resourceProvider;
        pj8 pj8Var = new pj8(context5, f6cVar2);
        this.I = pj8Var;
        hn0 c = qj8Var.I.c(pj8Var, null, false);
        f6cVar3 = ((e) qj8Var).resourceProvider;
        nn0 nn0Var = new nn0(f6cVar3);
        nn0Var.e = new xz((byte) 21);
        nn0Var.d(0, 0);
        nn0Var.c(0, 0);
        nn0Var.b(0, 0);
        c.q(nn0Var);
        c.s(cm.M(18.0f));
        c.W.e = true;
        pj8Var.L = c;
        pj8Var.K = c;
        pj8Var.J = new zi8(this, objArr == true ? 1 : 0);
        pj8Var.setVisibility(4);
        addView(pj8Var, zdf.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, zdf.e(-1, -2, 55));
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
        qj8 qj8Var = this.t0;
        boolean z = qj8Var.a;
        boolean z2 = this.q0;
        if (!z) {
            TLRPC.User f = qj8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : muc.f(f));
                    ?? r2 = this.n == muc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : muc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : muc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean M0 = qj8.M0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !M0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M02 = qj8Var.getMessagesController().M0(0L);
        if (M02 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == dg2.F(M02) && this.n == dg2.G(M02)) {
                    TLRPC.PeerColor peerColor2 = M02.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (M02.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : dg2.I(M02))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = M02.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = M02.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !qj8.M0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        aj8 aj8Var = this.b;
        if (aj8Var != null) {
            for (int i = 0; i < aj8Var.getChildCount(); i++) {
                if (aj8Var.getChildAt(i) instanceof js4) {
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
        qj8 qj8Var = this.t0;
        if (z) {
            TLRPC.User f = qj8Var.getUserConfig().f();
            this.h = muc.f(f);
            this.n = muc.g(f);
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
            TLRPC.User f2 = qj8Var.getUserConfig().f();
            this.h = muc.n(f2);
            this.n = muc.o(f2);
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
        aj8 aj8Var = this.b;
        if (z) {
            aj8Var.I0();
        }
        d();
        if (!z || (i = this.l0) < 0) {
            return;
        }
        this.c.g1(i, this.t0.f);
        aj8Var.post(new zi8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.M;
        qj8 qj8Var = this.t0;
        bb4 bb4Var = this.e;
        if (tL_starGiftUnique != null) {
            jk resellAmount = tL_starGiftUnique.getResellAmount(kk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                bb4Var.b = fhb.B1(fhb.d1(on6.a0(null, null, 2131745749, tL_starGiftUnique.getResellAmount(kk.b).d()), true), true);
                bb4Var.c = fhb.b1(on6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                bb4Var.b = fhb.b1(on6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                bb4Var.c = null;
            }
        } else {
            bb4Var.b = (qj8Var.getUserConfig().p() || qj8Var.a) ? this.r != null ? this.T : this.S : this.R;
            bb4Var.c = null;
        }
        if (qj8Var.N0() == this) {
            qj8Var.V = this;
            qj8Var.U.i((CharSequence) bb4Var.b, z, true);
            qj8Var.U.g((SpannableStringBuilder) bb4Var.c, z);
        }
    }

    public final void g() {
        f71 f71Var = this.t0.U;
        if (f71Var != null) {
            f71Var.updateColors();
        }
        ej8 ej8Var = this.w;
        if (ej8Var != null) {
            ej8Var.invalidate();
        }
        j(true);
        cm.e0(this.b, new hi7(this, (byte) 10));
        pj8 pj8Var = this.I;
        if (pj8Var != null) {
            l(pj8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.t0.f;
        View view = this.x;
        pj8 pj8Var = this.I;
        if (pj8Var == null || (i = this.l0) < 0) {
            this.K = false;
            this.L = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (pj8Var != null) {
                pj8Var.setVisibility(4);
                boolean z = this.K;
                if (pj8Var.M != z) {
                    pj8Var.M = z;
                    pj8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        tg5 tg5Var = this.c;
        this.J = tg5Var.m(i);
        aj8 aj8Var = this.b;
        int paddingTop = aj8Var.getPaddingTop() + i2;
        int K0 = tg5Var.K0();
        View view2 = this.J;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.L = z2;
            this.K = !z2;
            pj8Var.setVisibility(0);
            pj8Var.setTranslationY((Math.max(this.J.getTop(), paddingTop) + aj8Var.getTop()) - pj8Var.getTop());
        } else if (K0 == -1 || K0 <= this.l0) {
            this.L = false;
            this.K = false;
            pj8Var.setVisibility(0);
            pj8Var.setTranslationY((cm.M(1.0f) + getHeight()) - pj8Var.getTop());
        } else {
            this.L = true;
            this.K = false;
            pj8Var.setVisibility(0);
            pj8Var.setTranslationY((aj8Var.getTop() + paddingTop) - pj8Var.getTop());
        }
        boolean z3 = this.K;
        if (pj8Var.M != z3) {
            pj8Var.M = z3;
            pj8Var.invalidate();
        }
        view.setTranslationY(this.L ? cm.M(36.0f) + i2 : 0.0f);
        aj8Var.invalidate();
        invalidate();
    }

    public final void i() {
        ug7 messageObject;
        ej8 ej8Var = this.w;
        if (ej8Var != null) {
            bf2[] cells = ej8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                bf2 bf2Var = cells[i];
                if (bf2Var != null && (messageObject = bf2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    mj8 mj8Var = this.f;
                    if (mj8Var != null) {
                        messageObject.e1 = mj8Var.getColorId();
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
        qj8 qj8Var;
        ti8 ti8Var;
        int i;
        mj8 mj8Var = this.f;
        if (mj8Var != null) {
            mj8Var.a(this.h, z);
        }
        oj8 oj8Var = this.a;
        if (oj8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                oj8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                oj8Var.c(uo7.a(this.r), z);
                oj8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (gl3.z()) {
                    oj8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = ep7.s1(ztc.w0).X1(0L);
                    oj8Var.e(X1 != null ? gl3.f(X1.emoji_status) : 0L, gl3.z(), z);
                }
                oj8Var.b(this.h, z);
                oj8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.q0;
        if (!z2 && (ti8Var = (qj8Var = this.t0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                ti8Var.c(uo7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) qj8Var).currentAccount;
                ti8Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.c0;
            k();
            int i3 = this.c0;
            cj8 cj8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    cj8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                cj8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            aj8 aj8Var = this.b;
            if (i4 >= aj8Var.getChildCount()) {
                return;
            }
            View childAt = aj8Var.getChildAt(i4);
            if (childAt instanceof xi8) {
                xi8 xi8Var = (xi8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                xi8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == xi8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == xi8Var.getGiftId()), true);
            } else if (childAt instanceof o75) {
                o75 o75Var = (o75) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                o75Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == o75Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == o75Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        qj8 qj8Var = this.t0;
        reb rebVar = qj8Var.b;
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
        reb rebVar2 = z ? qj8Var.c : rebVar;
        if ((!z || z) && rebVar2 != null) {
            ArrayList arrayList2 = rebVar2.l;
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
                if (rebVar.i || !rebVar.j) {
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
                    rebVar2.a();
                }
            } else if (this.N != null) {
                i2 = ((e) qj8Var).currentAccount;
                long e = ztc.h(i2).e();
                for (int i10 = 0; i10 < this.N.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.N.e.get(i10);
                    if (gl3.n(tL_starGiftUnique.owner_id) != e && gl3.n(tL_starGiftUnique.host_id) != e) {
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
                ys9 ys9Var = this.N;
                if (ys9Var.z || !ys9Var.A) {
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
        pj8 pj8Var = this.I;
        if (pj8Var != null) {
            pj8Var.post(new zi8(this, b));
        }
    }

    public final void l(pj8 pj8Var) {
        int i = j6c.X5;
        qj8 qj8Var = this.t0;
        int themedColor = qj8Var.getThemedColor(i);
        qj8Var.getThemedColor(j6c.U6);
        int themedColor2 = qj8Var.getThemedColor(j6c.t6);
        int themedColor3 = qj8Var.getThemedColor(j6c.A6);
        pj8Var.w.setColor(themedColor);
        pj8Var.y = j6c.p1(0.06f, themedColor3);
        pj8Var.H = themedColor2;
        pj8Var.I = themedColor3;
        ev evVar = pj8Var.a;
        for (int i2 = 0; i2 < evVar.getChildCount(); i2++) {
            View childAt = evVar.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(U == pj8Var.d ? pj8Var.I : pj8Var.H);
                childAt.invalidate();
            }
        }
        evVar.invalidate();
        pj8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.q0;
        View view = this.x;
        aj8 aj8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            ej8 ej8Var = this.w;
            this.r0 = a.getCurrentActionBarHeight() + ej8Var.getMeasuredHeight() + cm.m;
            ((ViewGroup.MarginLayoutParams) ej8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + cm.m;
            ((ViewGroup.MarginLayoutParams) aj8Var.getLayoutParams()).topMargin = this.r0 - cm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - cm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.r0 - cm.M(16.0f);
            aj8Var.setPadding(aj8Var.getPaddingLeft(), cm.M(16.0f), aj8Var.getPaddingRight(), aj8Var.getPaddingBottom());
        } else {
            this.r0 = cm.M(230.0f) + cm.m;
            ((ViewGroup.MarginLayoutParams) aj8Var.getLayoutParams()).topMargin = this.r0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - cm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.r0;
        }
        super.onMeasure(i, i2);
    }
}
