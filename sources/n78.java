// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n78 extends e implements hq7 {
    public final g15 E;
    public final ll0 F;
    public final g15 G;
    public final ll0 H;
    public e I;
    public kr1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public we4 N;
    public xpa O;
    public FrameLayout P;
    public FrameLayout Q;
    public d51 R;
    public g78 S;
    public boolean T;
    public p59 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public ih1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final v0b b;
    public boolean b0;
    public final v0b c;
    public os5 c0;
    public i46 d;
    public final gc9 d0;
    public p68 e;
    public final gc9 e0;
    public final int f;
    public g78 h;
    public g78 n;
    public boolean r;
    public trb s;
    public final SparseIntArray w;
    public final a67 x;
    public final a67 y;

    public n78() {
        super(null);
        this.f = hl.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = xrb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = os5.e;
        gc9 gc9Var = new gc9(0, false);
        this.d0 = gc9Var;
        gc9 gc9Var2 = new gc9(0, false);
        this.e0 = gc9Var2;
        g15 g15Var = new g15();
        this.E = g15Var;
        ll0 ll0Var = new ll0(g15Var, g15Var, g15Var);
        this.F = ll0Var;
        g15 g15Var2 = new g15();
        this.G = g15Var2;
        ll0 ll0Var2 = new ll0(g15Var2, g15Var2, g15Var2);
        this.H = ll0Var2;
        ll0Var.g = gc9Var;
        ll0Var.f = gc9Var2;
        ll0Var2.g = gc9Var;
        ll0Var2.f = gc9Var2;
        this.a = false;
        e1b.v(this.currentAccount, false).U();
        v0b v0bVar = new v0b(this.currentAccount, 0L, false);
        this.b = v0bVar;
        v0bVar.g(8, false);
        v0bVar.a();
        v0b v0bVar2 = new v0b(this.currentAccount, 0L, false);
        this.c = v0bVar2;
        v0bVar2.g(8, false);
        v0bVar2.f = true;
        v0bVar2.a();
        this.resourceProvider = new gd(this, (byte) 3);
        this.x = new a67(0, false, false, this.resourceProvider);
        this.y = new a67(0, false, true, this.resourceProvider);
    }

    public static boolean D0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        if (tL_emojiStatusCollectible == emojiStatus) {
            return true;
        }
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        return (tL_emojiStatusCollectible != null) == z && tL_emojiStatusCollectible != null && z && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_emojiStatusCollectible.collectible_id;
    }

    public static int y0(int i) {
        return xrb.a(0.5f, (hl.B(i) > 0.2f ? 1 : (hl.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
    }

    public final void A0() {
        if (this.r) {
            return;
        }
        byte b = 1;
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new io8((e) this, 23, true));
            return;
        }
        g78 E0 = E0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = E0.J;
        g78 g78Var = this.h;
        if (tL_starGiftUnique == null) {
            if (E0 == g78Var) {
                g78Var = this.n;
            }
            if (g78Var.J != null) {
                g78Var.c();
            }
            z0();
            finishFragment();
            H0();
            return;
        }
        if (E0 == g78Var) {
            g78Var = this.n;
        }
        g78Var.c();
        this.r = true;
        this.R.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = E0.J;
        k68 k68Var = new k68(this, b);
        long e = wec.h(this.currentAccount).e();
        pj pjVar = tL_starGiftUnique2.resale_ton_only ? pj.b : pj.a;
        e1b.u(this.currentAccount, pjVar).E(tL_starGiftUnique2, e, null, true, new m68(this, pjVar, tL_starGiftUnique2, e, k68Var));
    }

    public final void B0() {
        this.E.a(getThemedColor(xrb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((jl0) this.P.getBackground()).updateColors();
        C0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((jl0) it.next()).updateColors();
        }
    }

    public final void C0() {
        int f = ((double) hl.B(getThemedColor(xrb.d6))) > 0.72d ? fn2.f(0.085f, getThemedColor(xrb.a7), this.e.getColor()) : getThemedColor(xrb.a7);
        this.d.setBackgroundColor(f);
        g15 g15Var = this.G;
        if (g15Var.b != f) {
            g15Var.a(f);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((jl0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final g78 E0() {
        kr1 kr1Var = this.J;
        return (kr1Var == null || kr1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void F0(pj pjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, k68 k68Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        vxa vxaVar = new vxa(pjVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        xxa xxaVar = new xxa(getParentActivity(), this.resourceProvider, tL_starGiftUnique, vxaVar, this.currentAccount, j, uv6.m(tL_starGiftUnique.num, ',', sb), false, new n68(this, zArr, tL_starGiftUnique, j, k68Var, (byte) 0));
        xxaVar.h.setOnDismissListener(new gf(zArr, k68Var, (byte) 13));
        xxaVar.b();
    }

    public final void G0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, k68 k68Var, vxa vxaVar, m01 m01Var) {
        zArr[0] = true;
        m01Var.d();
        e1b.u(this.currentAccount, vxaVar.a).f(vxaVar.b, tL_starGiftUnique, j, null, true, new sc7(m01Var, k68Var, (byte) 7));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if ((r18.J.getCurrentPosition() == 0 ? r18.n : r18.h) == r18.h) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e0, code lost:
    
        if ((r18.J.getCurrentPosition() == 0 ? r18.n : r18.h) == r18.n) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0() {
        ArrayList<Integer> arrayList;
        h78 h78Var;
        if (this.I != null) {
            boolean z = this.V;
            boolean z2 = this.a;
            if (z) {
                if (this.W) {
                }
                g78 g78Var = this.h;
                if (g78Var.h >= 0) {
                    e31.b0(this.I).M(h78.a(this.currentAccount, this.h.h), xd6.M0(z2 ? 2131752402 : 2131743403, null)).j();
                } else {
                    if (g78Var.s == null) {
                        return;
                    }
                    e31 b0 = e31.b0(this.I);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = h78.j;
                    if (!xrb.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        h78Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        h78Var = new h78(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(h78Var, xd6.M0(z2 ? 2131752402 : 2131743403, null)).j();
                }
                this.I = null;
            }
            if (this.W) {
                if (this.V) {
                }
                g78 g78Var2 = this.n;
                if (g78Var2.h < 0) {
                    long j = g78Var2.n;
                    e eVar = this.I;
                    if (j != 0) {
                        e31 b02 = e31.b0(eVar);
                        TLRPC.Document e = wl.e(this.currentAccount, this.n.n);
                        String M0 = xd6.M0(z2 ? 2131752287 : 2131743385, null);
                        b02.getClass();
                        d21 d21Var = new d21(b02.X(), b02.c);
                        boolean B4 = a77.B4(e);
                        s59 s59Var = d21Var.a;
                        if (B4) {
                            vsb.s(s59Var, xrb.yj, null, PorterDuff.Mode.SRC_IN);
                        }
                        d21Var.i(e, new String[0]);
                        s59Var.i();
                        d21Var.b.setText(M0);
                        d21Var.b.setTextSize(1, 14.0f);
                        d21Var.b.setSingleLine(false);
                        d21Var.b.setMaxLines(3);
                        b02.b(d21Var, 2750).j();
                    } else {
                        ls2.u(null, z2 ? 2131752285 : 2131743383, e31.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    e31.b0(this.I).M(h78.c(this.currentAccount, this.n.h), xd6.M0(z2 ? 2131752288 : 2131743386, null)).j();
                }
            }
            this.I = null;
        }
    }

    public final void I0() {
        xpa xpaVar = this.O;
        if (xpaVar != null) {
            xpaVar.setTextColor(getThemedColor(xrb.A8));
        }
        this.h.g();
        this.n.g();
        p68 p68Var = this.e;
        if (p68Var != null) {
            p68Var.a = xrb.v0(xrb.a7, p68Var.b);
            p68Var.a();
            p68Var.invalidate();
        }
        J0();
        B0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void J0() {
        if (this.e != null) {
            C0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.N != null) {
                kr1 kr1Var = this.J;
                float a = xxe.a(((kr1Var == null ? 0.0f : kr1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                we4 we4Var = this.N;
                int f = fn2.f(a, tabsViewBackgroundColor, getThemedColor(xrb.d6));
                int f2 = fn2.f(a, -1, getThemedColor(xrb.a7));
                int f3 = fn2.f(a, -1, getThemedColor(xrb.z6));
                int f4 = fn2.f(a, tabsViewBackgroundColor, getThemedColor(xrb.G6));
                we4Var.a.setColor(f);
                we4Var.b.setColor(f2);
                we4Var.d = f3;
                we4Var.e = f4;
                we4Var.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setVisibility(8);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        i46 i46Var = new i46((byte) 6, context, this);
        this.d = i46Var;
        this.fragmentView = i46Var;
        this.h = new g78(this, context, 1);
        this.n = new g78(this, context, 0);
        p68 p68Var = new p68(this, context, this.resourceProvider);
        this.e = p68Var;
        p68Var.F = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, rwe.e(-1, -2, 55));
        kr1 kr1Var = new kr1((byte) 5, context, this);
        this.J = kr1Var;
        kr1Var.setAdapter(new wm2(this, (byte) 4));
        i46Var.addView(this.J, rwe.e(-1, -1, lq7.D1));
        d51 d51Var = new d51(getResourceProvider(), context, true);
        this.R = d51Var;
        d51Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: l68
            public final /* synthetic */ n78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                n78 n78Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        n78Var.A0();
                        break;
                    case 1:
                        if (n78Var.onBackPressed(true)) {
                            n78Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        n78 n78Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) n78Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        n78Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        n78Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        n78Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ih1 ih1Var = new ih1(n78Var2, n78Var2.getParentActivity(), canvas, (n78Var2.L.getMeasuredWidth() / 2.0f) + f, (n78Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        n78Var2.Y = ih1Var;
                        ih1Var.setOnTouchListener(new e02((byte) 17));
                        n78Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        n78Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(n78Var2, b5));
                        n78Var2.a0.addListener(new cf5(n78Var2, (byte) 26));
                        n78Var2.a0.setDuration(400L);
                        n78Var2.a0.setInterpolator(rt3.e);
                        n78Var2.a0.start();
                        frameLayout2.addView(n78Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        hl.d3(new a68(n78Var2, (byte) 1));
                        break;
                }
            }
        });
        this.P.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        this.P.addView(this.R, rwe.c(-1.0f, -1));
        View view = this.P;
        jl0 c = this.F.c(view, null, false);
        c.q(cyd.j(this.resourceProvider));
        c.s(hl.M(28.0f));
        c.r(hl.M(5.0f));
        view.setBackground(c);
        c3f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Q = frameLayout2;
        frameLayout2.addView(this.P, rwe.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rl0 rl0Var = new rl0(this.H.c(this.Q, null, false));
        rl0Var.b(hl.M(40.0f), true);
        rl0Var.H = lq7.w3;
        this.Q.setBackground(rl0Var);
        g78 E0 = E0();
        d51 d51Var2 = this.R;
        if (d51Var2 != null && E0 != null && E0 != this.S) {
            this.S = E0;
            ao4 ao4Var = E0.e;
            d51Var2.i((CharSequence) ao4Var.b, false, true);
            this.R.g((SpannableStringBuilder) ao4Var.c, false);
        }
        i46Var.addView(this.Q, rwe.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.M = frameLayout3;
        i46Var.addView(frameLayout3, rwe.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            xpa xpaVar = new xpa(context);
            this.O = xpaVar;
            xpaVar.l(xd6.M0(2131752393, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            vsb.W(this.O, xrb.A8, getResourceProvider());
            this.O.setTypeface(hl.o());
            this.M.addView(this.O, rwe.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            we4 we4Var = new we4(context);
            this.N = we4Var;
            we4Var.setTabs(xd6.M0(z ? 2131752394 : 2131743393, null), xd6.M0(z ? 2131752395 : 2131743394, null));
            this.N.r = new k68(this, b2);
            J0();
            this.M.addView(this.N, rwe.e(-1, 40, 17));
        }
        p68 p68Var2 = this.e;
        if (p68Var2 != null) {
            p68Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                hl.l3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i = xrb.u8;
        vsb.R(imageView2, xrb.f0(getThemedColor(i), 1, -1), null, vsb.M(i), getResourceProvider());
        this.K.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) { // from class: l68
            public final /* synthetic */ n78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                n78 n78Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        n78Var.A0();
                        break;
                    case 1:
                        if (n78Var.onBackPressed(true)) {
                            n78Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        n78 n78Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) n78Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        n78Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        n78Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        n78Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ih1 ih1Var = new ih1(n78Var2, n78Var2.getParentActivity(), canvas, (n78Var2.L.getMeasuredWidth() / 2.0f) + f, (n78Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        n78Var2.Y = ih1Var;
                        ih1Var.setOnTouchListener(new e02((byte) 17));
                        n78Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        n78Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(n78Var2, b5));
                        n78Var2.a0.addListener(new cf5(n78Var2, (byte) 26));
                        n78Var2.a0.setDuration(400L);
                        n78Var2.a0.setInterpolator(rt3.e);
                        n78Var2.a0.start();
                        frameLayout22.addView(n78Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        hl.d3(new a68(n78Var2, (byte) 1));
                        break;
                }
            }
        });
        c3f.a(this.K);
        this.M.addView(this.K, rwe.e(54, 54, 19));
        p59 p59Var = new p59(R.raw.sun_outline, hl.M(28.0f), hl.M(28.0f), true, null);
        this.U = p59Var;
        p59Var.h = true;
        if (this.T) {
            p59Var.H(35);
            this.U.K(36);
        } else {
            p59Var.K(0);
            this.U.H(0);
        }
        this.U.a0 = true;
        int w0 = xrb.w0(null, xrb.J9, false);
        this.U.L(w0, "Sunny");
        this.U.L(w0, "Path 6");
        this.U.L(w0, "Path");
        this.U.L(w0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        vsb.R(this.L, xrb.f0(getThemedColor(i), 1, -1), null, vsb.M(i), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: l68
            public final /* synthetic */ n78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                n78 n78Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        n78Var.A0();
                        break;
                    case 1:
                        if (n78Var.onBackPressed(true)) {
                            n78Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        n78 n78Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) n78Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        n78Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        n78Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        n78Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ih1 ih1Var = new ih1(n78Var2, n78Var2.getParentActivity(), canvas, (n78Var2.L.getMeasuredWidth() / 2.0f) + f, (n78Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        n78Var2.Y = ih1Var;
                        ih1Var.setOnTouchListener(new e02((byte) 17));
                        n78Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        n78Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(n78Var2, b5));
                        n78Var2.a0.addListener(new cf5(n78Var2, (byte) 26));
                        n78Var2.a0.setDuration(400L);
                        n78Var2.a0.setInterpolator(rt3.e);
                        n78Var2.a0.start();
                        frameLayout22.addView(n78Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        hl.d3(new a68(n78Var2, (byte) 1));
                        break;
                }
            }
        });
        this.M.addView(this.L, rwe.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        p68 p68Var3 = this.e;
        p68Var3.getClass();
        p68Var3.a = xrb.v0(xrb.a7, p68Var3.b);
        p68Var3.a();
        p68Var3.invalidate();
        B0();
        C0();
        View view2 = this.fragmentView;
        o68 o68Var = new o68(this, b2);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(view2, o68Var);
        return this.d;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == lq7.i5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == lq7.H3) {
                this.h.d();
                this.n.d();
            } else if (i == lq7.G3) {
                this.h.d();
                this.n.d();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final xt3 getEdgeToEdgeSupportMode() {
        return xt3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return s3f.a(new t00(this, (byte) 12), xrb.d6, xrb.G6, xrb.z6, xrb.i6, xrb.a7, xrb.B6, xrb.p7, xrb.f6, xrb.g6, xrb.O6, xrb.P6, xrb.Q6, xrb.R6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        p68 p68Var = this.e;
        return p68Var == null ? super.isLightStatusBar() : fn2.h(p68Var.getColor()) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.a || !((this.h.a() || this.n.a()) && getUserConfig().p())) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.a;
        if (z2 || !((this.h.a() || this.n.a()) && getUserConfig().p())) {
            return super.onBackPressed(z);
        }
        if (z && getVisibleDialog() == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = xd6.M0(z2 ? 2131752392 : 2131743392, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(z2 ? 2131752391 : 2131743391, null);
            alertDialog$Builder.g(xd6.M0(2131751326, null), new o68(this, (byte) 1));
            alertDialog$Builder.j(xd6.M0(2131754201, null), new o68(this, (byte) 2));
            showDialog(idVar);
            vsb.X((TextView) idVar.c(-2), xrb.q7, getResourceProvider());
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        setBulletinDelegate(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0087  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        TLRPC.TL_emojiList tL_emojiList;
        Throwable th;
        getNotificationCenter().b(this, lq7.i5);
        getNotificationCenter().b(this, lq7.H3);
        getNotificationCenter().b(this, lq7.G3);
        setBulletinDelegate(new oy((byte) 9));
        qu6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences k = dp1.k(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
        TLRPC.TL_emojiList tL_emojiList2 = null;
        String string = k.getString("replyicons", null);
        long j = k.getLong("replyicons_last_check", 0L);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                tL_emojiList = (TLRPC.TL_emojiList) TLRPC.EmojiList.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                try {
                    mediaDataController.O1 = tL_emojiList;
                } catch (Throwable th2) {
                    th = th2;
                    ed4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis = new TL_account.getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis, new or6(mediaDataController, k, (byte) 2));
                    if (ef7.s1(this.currentAccount).F3 == null) {
                    }
                    return super.onFragmentCreate();
                }
            } catch (Throwable th3) {
                tL_emojiList = null;
                th = th3;
            }
            tL_emojiList2 = tL_emojiList;
        }
        if (tL_emojiList2 != null || System.currentTimeMillis() - j > 86400000) {
            TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis2 = new TL_account.getDefaultBackgroundEmojis();
            if (tL_emojiList2 != null) {
                getdefaultbackgroundemojis2.hash = tL_emojiList2.hash;
            }
            mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis2, new or6(mediaDataController, k, (byte) 2));
        } else {
            boolean z = g11.a;
        }
        if (ef7.s1(this.currentAccount).F3 == null) {
            boolean z2 = g11.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, lq7.i5);
        getNotificationCenter().n(this, lq7.H3);
        getNotificationCenter().n(this, lq7.G3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            I0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(trb trbVar) {
        this.s = trbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r5 != (r10 instanceof org.telegram.tgnet.TLRPC.TL_peerColorCollectible ? r10.collectible_id : 0)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x010c, code lost:
    
        if (r5 != (r10 instanceof org.telegram.tgnet.TLRPC.TL_emojiStatusCollectible ? ((org.telegram.tgnet.TLRPC.TL_emojiStatusCollectible) r10).collectible_id : 0)) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [org.telegram.tgnet.TLRPC$TL_emojiStatusEmpty] */
    /* JADX WARN: Type inference failed for: r5v15, types: [org.telegram.tgnet.TLRPC$EmojiStatus] */
    /* JADX WARN: Type inference failed for: r5v16, types: [org.telegram.tgnet.TLRPC$TL_inputEmojiStatusCollectible] */
    /* JADX WARN: Type inference failed for: r6v34, types: [ef7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0() {
        TLRPC.PeerColor peerColor;
        if (this.X) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else {
            if (!getUserConfig().p()) {
                return;
            }
            TLRPC.User f = getUserConfig().f();
            if (f.color == null) {
                TLRPC.TL_peerColor tL_peerColor = new TLRPC.TL_peerColor();
                f.color = tL_peerColor;
                tL_peerColor.flags |= 1;
                tL_peerColor.color = (int) (f.id % 7);
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = null;
            if (this.h.h == jfc.f(f) && this.h.n == jfc.g(f)) {
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                long j = tL_peerColorCollectible == null ? 0L : tL_peerColorCollectible.collectible_id;
                TLRPC.PeerColor peerColor2 = f.color;
            }
            this.V = true;
            TL_account.updateColor updatecolor = new TL_account.updateColor();
            f.flags2 |= 256;
            f.color.flags |= 1;
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.h.s;
            int i = updatecolor.flags | 4;
            if (tL_peerColorCollectible2 != null) {
                updatecolor.flags = i;
                TLRPC.TL_inputPeerColorCollectible tL_inputPeerColorCollectible = new TLRPC.TL_inputPeerColorCollectible();
                updatecolor.color = tL_inputPeerColorCollectible;
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = this.h.s;
                tL_inputPeerColorCollectible.collectible_id = tL_peerColorCollectible3.collectible_id;
                f.color = tL_peerColorCollectible3;
            } else {
                updatecolor.flags = i;
                TLRPC.TL_peerColor tL_peerColor2 = new TLRPC.TL_peerColor();
                updatecolor.color = tL_peerColor2;
                tL_peerColor2.flags |= 1;
                g78 g78Var = this.h;
                int i2 = g78Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = g78Var.n;
                if (j2 != 0) {
                    updatecolor.flags |= 1;
                    peerColor3.flags = i3 | 3;
                    tL_peerColor2.flags |= 2;
                    peerColor3.background_emoji_id = j2;
                    tL_peerColor2.background_emoji_id = j2;
                } else {
                    peerColor3.flags = i4 & (-3);
                    peerColor3.background_emoji_id = 0L;
                }
            }
            getConnectionsManager().sendRequest(updatecolor, null);
            if (this.n.h == jfc.n(f) && this.n.n == jfc.m(f)) {
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.n.r;
                long j3 = tL_emojiStatusCollectible == null ? 0L : tL_emojiStatusCollectible.collectible_id;
                TLRPC.EmojiStatus emojiStatus = f.emoji_status;
            }
            this.W = true;
            if (f.profile_color == null) {
                f.profile_color = new TLRPC.TL_peerColor();
            }
            TL_account.updateColor updatecolor2 = new TL_account.updateColor();
            updatecolor2.for_profile = true;
            f.flags2 |= 512;
            g78 g78Var2 = this.n;
            if (g78Var2.h < 0) {
                peerColor = f.profile_color;
                peerColor.flags &= -2;
            } else {
                TLRPC.PeerColor peerColor4 = updatecolor2.color;
                if (peerColor4 == null) {
                    updatecolor2.flags |= 4;
                    peerColor4 = new TLRPC.TL_peerColor();
                    updatecolor2.color = peerColor4;
                }
                peerColor4.flags |= 1;
                g78 g78Var3 = this.n;
                int i5 = g78Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                g78Var2 = g78Var3;
            }
            if (g78Var2.n != 0) {
                int i6 = updatecolor2.flags;
                updatecolor2.flags = i6 | 1;
                peerColor.flags |= 2;
                TLRPC.PeerColor peerColor6 = updatecolor2.color;
                if (peerColor6 == null) {
                    updatecolor2.flags = i6 | 5;
                    peerColor6 = new TLRPC.TL_peerColor();
                    updatecolor2.color = peerColor6;
                }
                peerColor6.flags |= 2;
                TLRPC.PeerColor peerColor7 = f.profile_color;
                long j4 = this.n.n;
                peerColor7.background_emoji_id = j4;
                peerColor6.background_emoji_id = j4;
            } else {
                peerColor.flags &= -3;
                peerColor.background_emoji_id = 0L;
            }
            getConnectionsManager().sendRequest(updatecolor2, null);
            if (!D0(f.emoji_status, this.n.r) && (this.n.r != null || ig3.A(f.emoji_status))) {
                ?? tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.n.r;
                if (tL_emojiStatusCollectible2 != null) {
                    long j5 = tL_emojiStatusCollectible2.collectible_id;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= this.n.m0.size()) {
                            break;
                        }
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.n.m0.get(i7);
                        if (tL_starGiftUnique2.id == j5) {
                            tL_starGiftUnique = tL_starGiftUnique2;
                            break;
                        }
                        i7++;
                    }
                }
                if (tL_starGiftUnique != null) {
                    tL_emojiStatusEmpty = new TLRPC.TL_inputEmojiStatusCollectible();
                    tL_emojiStatusEmpty.collectible_id = tL_starGiftUnique.id;
                }
                getMessagesController().u5(0L, tL_emojiStatusEmpty, tL_starGiftUnique);
            }
            getMessagesController().i4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            H0();
        }
        this.X = true;
        lq7 notificationCenter = getNotificationCenter();
        int i8 = ef7.s5;
        notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_19));
    }
}
