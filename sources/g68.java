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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g68 extends e implements ap7 {
    public final l05 E;
    public final ll0 F;
    public final l05 G;
    public final ll0 H;
    public e I;
    public kr1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public qe4 N;
    public qoa O;
    public FrameLayout P;
    public FrameLayout Q;
    public d51 R;
    public z58 S;
    public boolean T;
    public j49 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public ih1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final nza b;
    public boolean b0;
    public final nza c;
    public lr5 c0;
    public f36 d;
    public final za9 d0;
    public i58 e;
    public final za9 e0;
    public final int f;
    public z58 h;
    public z58 n;
    public boolean r;
    public kqb s;
    public final SparseIntArray w;
    public final y47 x;
    public final y47 y;

    public g68() {
        super(null);
        this.f = gl.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = pqb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = lr5.e;
        za9 za9Var = new za9(0, false);
        this.d0 = za9Var;
        za9 za9Var2 = new za9(0, false);
        this.e0 = za9Var2;
        l05 l05Var = new l05();
        this.E = l05Var;
        ll0 ll0Var = new ll0(l05Var, l05Var, l05Var);
        this.F = ll0Var;
        l05 l05Var2 = new l05();
        this.G = l05Var2;
        ll0 ll0Var2 = new ll0(l05Var2, l05Var2, l05Var2);
        this.H = ll0Var2;
        ll0Var.g = za9Var;
        ll0Var.f = za9Var2;
        ll0Var2.g = za9Var;
        ll0Var2.f = za9Var2;
        this.a = false;
        wza.v(this.currentAccount, false).U();
        nza nzaVar = new nza(this.currentAccount, 0L, false);
        this.b = nzaVar;
        nzaVar.g(8, false);
        nzaVar.a();
        nza nzaVar2 = new nza(this.currentAccount, 0L, false);
        this.c = nzaVar2;
        nzaVar2.g(8, false);
        nzaVar2.f = true;
        nzaVar2.a();
        this.resourceProvider = new fd(this, (byte) 3);
        this.x = new y47(0, false, false, this.resourceProvider);
        this.y = new y47(0, false, true, this.resourceProvider);
    }

    public static boolean D0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        if (tL_emojiStatusCollectible == emojiStatus) {
            return true;
        }
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        return (tL_emojiStatusCollectible != null) == z && tL_emojiStatusCollectible != null && z && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_emojiStatusCollectible.collectible_id;
    }

    public static int y0(int i) {
        return pqb.a(0.5f, (gl.B(i) > 0.2f ? 1 : (gl.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
    }

    public final void A0() {
        if (this.r) {
            return;
        }
        byte b = 1;
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new an8((e) this, 23, true));
            return;
        }
        z58 E0 = E0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = E0.J;
        z58 z58Var = this.h;
        if (tL_starGiftUnique == null) {
            if (E0 == z58Var) {
                z58Var = this.n;
            }
            if (z58Var.J != null) {
                z58Var.c();
            }
            z0();
            finishFragment();
            H0();
            return;
        }
        if (E0 == z58Var) {
            z58Var = this.n;
        }
        z58Var.c();
        this.r = true;
        this.R.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = E0.J;
        c58 c58Var = new c58(this, b);
        long e = pdc.h(this.currentAccount).e();
        oj ojVar = tL_starGiftUnique2.resale_ton_only ? oj.b : oj.a;
        wza.u(this.currentAccount, ojVar).E(tL_starGiftUnique2, e, null, true, new e58(this, ojVar, tL_starGiftUnique2, e, c58Var));
    }

    public final void B0() {
        this.E.a(getThemedColor(pqb.d6));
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
        int f = ((double) gl.B(getThemedColor(pqb.d6))) > 0.72d ? en2.f(0.085f, getThemedColor(pqb.a7), this.e.getColor()) : getThemedColor(pqb.a7);
        this.d.setBackgroundColor(f);
        l05 l05Var = this.G;
        if (l05Var.b != f) {
            l05Var.a(f);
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

    public final z58 E0() {
        kr1 kr1Var = this.J;
        return (kr1Var == null || kr1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void F0(oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, c58 c58Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        nwa nwaVar = new nwa(ojVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        pwa pwaVar = new pwa(getParentActivity(), this.resourceProvider, tL_starGiftUnique, nwaVar, this.currentAccount, j, uv6.m(tL_starGiftUnique.num, ',', sb), false, new f58(this, zArr, tL_starGiftUnique, j, c58Var, (byte) 0));
        pwaVar.h.setOnDismissListener(new ff(zArr, c58Var, (byte) 13));
        pwaVar.b();
    }

    public final void G0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, c58 c58Var, nwa nwaVar, m01 m01Var) {
        zArr[0] = true;
        m01Var.d();
        wza.u(this.currentAccount, nwaVar.a).f(nwaVar.b, tL_starGiftUnique, j, null, true, new qb7(m01Var, c58Var, (byte) 6));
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
        a68 a68Var;
        if (this.I != null) {
            boolean z = this.V;
            boolean z2 = this.a;
            if (z) {
                if (this.W) {
                }
                z58 z58Var = this.h;
                if (z58Var.h >= 0) {
                    e31.b0(this.I).M(a68.a(this.currentAccount, this.h.h), sc6.M0(z2 ? 2131752402 : 2131743403, null)).j();
                } else {
                    if (z58Var.s == null) {
                        return;
                    }
                    e31 b0 = e31.b0(this.I);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = a68.j;
                    if (!pqb.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        a68Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        a68Var = new a68(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(a68Var, sc6.M0(z2 ? 2131752402 : 2131743403, null)).j();
                }
                this.I = null;
            }
            if (this.W) {
                if (this.V) {
                }
                z58 z58Var2 = this.n;
                if (z58Var2.h < 0) {
                    long j = z58Var2.n;
                    e eVar = this.I;
                    if (j != 0) {
                        e31 b02 = e31.b0(eVar);
                        TLRPC.Document e = vl.e(this.currentAccount, this.n.n);
                        String M0 = sc6.M0(z2 ? 2131752287 : 2131743385, null);
                        b02.getClass();
                        d21 d21Var = new d21(b02.X(), b02.c);
                        boolean B4 = y57.B4(e);
                        m49 m49Var = d21Var.a;
                        if (B4) {
                            nrb.s(m49Var, pqb.yj, null, PorterDuff.Mode.SRC_IN);
                        }
                        d21Var.i(e, new String[0]);
                        m49Var.i();
                        d21Var.b.setText(M0);
                        d21Var.b.setTextSize(1, 14.0f);
                        d21Var.b.setSingleLine(false);
                        d21Var.b.setMaxLines(3);
                        b02.b(d21Var, 2750).j();
                    } else {
                        ks2.v(null, z2 ? 2131752285 : 2131743383, e31.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    e31.b0(this.I).M(a68.c(this.currentAccount, this.n.h), sc6.M0(z2 ? 2131752288 : 2131743386, null)).j();
                }
            }
            this.I = null;
        }
    }

    public final void I0() {
        qoa qoaVar = this.O;
        if (qoaVar != null) {
            qoaVar.setTextColor(getThemedColor(pqb.A8));
        }
        this.h.g();
        this.n.g();
        i58 i58Var = this.e;
        if (i58Var != null) {
            i58Var.a = pqb.v0(pqb.a7, i58Var.b);
            i58Var.a();
            i58Var.invalidate();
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
                float a = bwe.a(((kr1Var == null ? 0.0f : kr1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                qe4 qe4Var = this.N;
                int f = en2.f(a, tabsViewBackgroundColor, getThemedColor(pqb.d6));
                int f2 = en2.f(a, -1, getThemedColor(pqb.a7));
                int f3 = en2.f(a, -1, getThemedColor(pqb.z6));
                int f4 = en2.f(a, tabsViewBackgroundColor, getThemedColor(pqb.G6));
                qe4Var.a.setColor(f);
                qe4Var.b.setColor(f2);
                qe4Var.d = f3;
                qe4Var.e = f4;
                qe4Var.invalidate();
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
        f36 f36Var = new f36((byte) 6, context, this);
        this.d = f36Var;
        this.fragmentView = f36Var;
        this.h = new z58(this, context, 1);
        this.n = new z58(this, context, 0);
        i58 i58Var = new i58(this, context, this.resourceProvider);
        this.e = i58Var;
        i58Var.F = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, que.e(-1, -2, 55));
        kr1 kr1Var = new kr1((byte) 5, context, this);
        this.J = kr1Var;
        kr1Var.setAdapter(new vm2(this, (byte) 4));
        f36Var.addView(this.J, que.e(-1, -1, ep7.D1));
        d51 d51Var = new d51(getResourceProvider(), context, true);
        this.R = d51Var;
        d51Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: d58
            public final /* synthetic */ g68 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                g68 g68Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        g68Var.A0();
                        break;
                    case 1:
                        if (g68Var.onBackPressed(true)) {
                            g68Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        g68 g68Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) g68Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        g68Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        g68Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        g68Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ih1 ih1Var = new ih1(g68Var2, g68Var2.getParentActivity(), canvas, (g68Var2.L.getMeasuredWidth() / 2.0f) + f, (g68Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        g68Var2.Y = ih1Var;
                        ih1Var.setOnTouchListener(new e02((byte) 17));
                        g68Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g68Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(g68Var2, b5));
                        g68Var2.a0.addListener(new yd5(g68Var2, (byte) 26));
                        g68Var2.a0.setDuration(400L);
                        g68Var2.a0.setInterpolator(nt3.e);
                        g68Var2.a0.start();
                        frameLayout2.addView(g68Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new h58(g68Var2, (byte) 0));
                        break;
                }
            }
        });
        this.P.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.P.addView(this.R, que.c(-1.0f, -1));
        View view = this.P;
        jl0 c = this.F.c(view, null, false);
        c.q(awd.j(this.resourceProvider));
        c.s(gl.M(28.0f));
        c.r(gl.M(5.0f));
        view.setBackground(c);
        g1f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Q = frameLayout2;
        frameLayout2.addView(this.P, que.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rl0 rl0Var = new rl0(this.H.c(this.Q, null, false));
        rl0Var.b(gl.M(40.0f), true);
        rl0Var.H = ep7.w3;
        this.Q.setBackground(rl0Var);
        z58 E0 = E0();
        d51 d51Var2 = this.R;
        if (d51Var2 != null && E0 != null && E0 != this.S) {
            this.S = E0;
            vn4 vn4Var = E0.e;
            d51Var2.i((CharSequence) vn4Var.b, false, true);
            this.R.g((SpannableStringBuilder) vn4Var.c, false);
        }
        f36Var.addView(this.Q, que.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.M = frameLayout3;
        f36Var.addView(frameLayout3, que.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            qoa qoaVar = new qoa(context);
            this.O = qoaVar;
            qoaVar.l(sc6.M0(2131752393, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            nrb.W(this.O, pqb.A8, getResourceProvider());
            this.O.setTypeface(gl.o());
            this.M.addView(this.O, que.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            qe4 qe4Var = new qe4(context);
            this.N = qe4Var;
            qe4Var.setTabs(sc6.M0(z ? 2131752394 : 2131743393, null), sc6.M0(z ? 2131752395 : 2131743394, null));
            this.N.r = new c58(this, b2);
            J0();
            this.M.addView(this.N, que.e(-1, 40, 17));
        }
        i58 i58Var2 = this.e;
        if (i58Var2 != null) {
            i58Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                gl.l3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i = pqb.u8;
        nrb.R(imageView2, pqb.f0(getThemedColor(i), 1, -1), null, nrb.M(i), getResourceProvider());
        this.K.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) { // from class: d58
            public final /* synthetic */ g68 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                g68 g68Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        g68Var.A0();
                        break;
                    case 1:
                        if (g68Var.onBackPressed(true)) {
                            g68Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        g68 g68Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) g68Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        g68Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        g68Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        g68Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ih1 ih1Var = new ih1(g68Var2, g68Var2.getParentActivity(), canvas, (g68Var2.L.getMeasuredWidth() / 2.0f) + f, (g68Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        g68Var2.Y = ih1Var;
                        ih1Var.setOnTouchListener(new e02((byte) 17));
                        g68Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g68Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(g68Var2, b5));
                        g68Var2.a0.addListener(new yd5(g68Var2, (byte) 26));
                        g68Var2.a0.setDuration(400L);
                        g68Var2.a0.setInterpolator(nt3.e);
                        g68Var2.a0.start();
                        frameLayout22.addView(g68Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new h58(g68Var2, (byte) 0));
                        break;
                }
            }
        });
        g1f.a(this.K);
        this.M.addView(this.K, que.e(54, 54, 19));
        j49 j49Var = new j49(R.raw.sun_outline, gl.M(28.0f), gl.M(28.0f), true, null);
        this.U = j49Var;
        j49Var.h = true;
        if (this.T) {
            j49Var.H(35);
            this.U.K(36);
        } else {
            j49Var.K(0);
            this.U.H(0);
        }
        this.U.a0 = true;
        int w0 = pqb.w0(null, pqb.J9, false);
        this.U.L(w0, "Sunny");
        this.U.L(w0, "Path 6");
        this.U.L(w0, "Path");
        this.U.L(w0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        nrb.R(this.L, pqb.f0(getThemedColor(i), 1, -1), null, nrb.M(i), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: d58
            public final /* synthetic */ g68 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                g68 g68Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        g68Var.A0();
                        break;
                    case 1:
                        if (g68Var.onBackPressed(true)) {
                            g68Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        g68 g68Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) g68Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        g68Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        g68Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        g68Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ih1 ih1Var = new ih1(g68Var2, g68Var2.getParentActivity(), canvas, (g68Var2.L.getMeasuredWidth() / 2.0f) + f, (g68Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        g68Var2.Y = ih1Var;
                        ih1Var.setOnTouchListener(new e02((byte) 17));
                        g68Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g68Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(g68Var2, b5));
                        g68Var2.a0.addListener(new yd5(g68Var2, (byte) 26));
                        g68Var2.a0.setDuration(400L);
                        g68Var2.a0.setInterpolator(nt3.e);
                        g68Var2.a0.start();
                        frameLayout22.addView(g68Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new h58(g68Var2, (byte) 0));
                        break;
                }
            }
        });
        this.M.addView(this.L, que.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        i58 i58Var3 = this.e;
        i58Var3.getClass();
        i58Var3.a = pqb.v0(pqb.a7, i58Var3.b);
        i58Var3.a();
        i58Var3.invalidate();
        B0();
        C0();
        View view2 = this.fragmentView;
        g58 g58Var = new g58(this, b2);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(view2, g58Var);
        return this.d;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ep7.i5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == ep7.I3) {
                this.h.d();
                this.n.d();
            } else if (i == ep7.H3) {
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
    public final tt3 getEdgeToEdgeSupportMode() {
        return tt3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return x1f.a(new t00(this, (byte) 12), pqb.d6, pqb.G6, pqb.z6, pqb.i6, pqb.a7, pqb.B6, pqb.p7, pqb.f6, pqb.g6, pqb.O6, pqb.P6, pqb.Q6, pqb.R6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        i58 i58Var = this.e;
        return i58Var == null ? super.isLightStatusBar() : en2.h(i58Var.getColor()) > 0.699999988079071d;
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
            String M0 = sc6.M0(z2 ? 2131752392 : 2131743392, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(z2 ? 2131752391 : 2131743391, null);
            alertDialog$Builder.g(sc6.M0(2131751326, null), new g58(this, (byte) 1));
            alertDialog$Builder.j(sc6.M0(2131754201, null), new g58(this, (byte) 2));
            showDialog(hdVar);
            nrb.X((TextView) hdVar.c(-2), pqb.q7, getResourceProvider());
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
        getNotificationCenter().b(this, ep7.i5);
        getNotificationCenter().b(this, ep7.I3);
        getNotificationCenter().b(this, ep7.H3);
        setBulletinDelegate(new oy((byte) 9));
        ot6 mediaDataController = getMediaDataController();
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
                    yc4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis = new TL_account.getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis, new lq6(mediaDataController, k, (byte) 2));
                    if (ce7.s1(this.currentAccount).F3 == null) {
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
            mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis2, new lq6(mediaDataController, k, (byte) 2));
        } else {
            boolean z = g11.a;
        }
        if (ce7.s1(this.currentAccount).F3 == null) {
            boolean z2 = g11.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ep7.i5);
        getNotificationCenter().n(this, ep7.I3);
        getNotificationCenter().n(this, ep7.H3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            I0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(kqb kqbVar) {
        this.s = kqbVar;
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
    /* JADX WARN: Type inference failed for: r6v34, types: [ce7] */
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
            if (this.h.h == cec.f(f) && this.h.n == cec.g(f)) {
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
                z58 z58Var = this.h;
                int i2 = z58Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = z58Var.n;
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
            if (this.n.h == cec.n(f) && this.n.n == cec.m(f)) {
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
            z58 z58Var2 = this.n;
            if (z58Var2.h < 0) {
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
                z58 z58Var3 = this.n;
                int i5 = z58Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                z58Var2 = z58Var3;
            }
            if (z58Var2.n != 0) {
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
            if (!D0(f.emoji_status, this.n.r) && (this.n.r != null || fg3.A(f.emoji_status))) {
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
        ep7 notificationCenter = getNotificationCenter();
        int i8 = ce7.s5;
        notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_19));
    }
}
