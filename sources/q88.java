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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q88 extends e implements jr7 {
    public final e25 E;
    public final wl0 F;
    public final e25 G;
    public final wl0 H;
    public e I;
    public vr1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public sf4 N;
    public dra O;
    public FrameLayout P;
    public FrameLayout Q;
    public o51 R;
    public j88 S;
    public boolean T;
    public r69 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public uh1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final z1b b;
    public boolean b0;
    public final z1b c;
    public lt5 c0;
    public g56 d;
    public final kd9 d0;
    public s78 e;
    public final kd9 e0;
    public final int f;
    public j88 h;
    public j88 n;
    public boolean r;
    public ysb s;
    public final SparseIntArray w;
    public final z67 x;
    public final z67 y;

    public q88() {
        super(null);
        this.f = gl.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = ctb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = lt5.e;
        kd9 kd9Var = new kd9(0, false);
        this.d0 = kd9Var;
        kd9 kd9Var2 = new kd9(0, false);
        this.e0 = kd9Var2;
        e25 e25Var = new e25();
        this.E = e25Var;
        wl0 wl0Var = new wl0(e25Var, e25Var, e25Var);
        this.F = wl0Var;
        e25 e25Var2 = new e25();
        this.G = e25Var2;
        wl0 wl0Var2 = new wl0(e25Var2, e25Var2, e25Var2);
        this.H = wl0Var2;
        wl0Var.g = kd9Var;
        wl0Var.f = kd9Var2;
        wl0Var2.g = kd9Var;
        wl0Var2.f = kd9Var2;
        this.a = false;
        i2b.v(this.currentAccount, false).U();
        z1b z1bVar = new z1b(this.currentAccount, 0L, false);
        this.b = z1bVar;
        z1bVar.g(8, false);
        z1bVar.a();
        z1b z1bVar2 = new z1b(this.currentAccount, 0L, false);
        this.c = z1bVar2;
        z1bVar2.g(8, false);
        z1bVar2.f = true;
        z1bVar2.a();
        this.resourceProvider = new fd(this, (byte) 3);
        this.x = new z67(0, false, false, this.resourceProvider);
        this.y = new z67(0, false, true, this.resourceProvider);
    }

    public static boolean D0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        if (tL_emojiStatusCollectible == emojiStatus) {
            return true;
        }
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        return (tL_emojiStatusCollectible != null) == z && tL_emojiStatusCollectible != null && z && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_emojiStatusCollectible.collectible_id;
    }

    public static int y0(int i) {
        return ctb.a(0.5f, (gl.B(i) > 0.2f ? 1 : (gl.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
    }

    public final void A0() {
        if (this.r) {
            return;
        }
        byte b = 1;
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new np8((e) this, 23, true));
            return;
        }
        j88 E0 = E0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = E0.J;
        j88 j88Var = this.h;
        if (tL_starGiftUnique == null) {
            if (E0 == j88Var) {
                j88Var = this.n;
            }
            if (j88Var.J != null) {
                j88Var.c();
            }
            z0();
            finishFragment();
            H0();
            return;
        }
        if (E0 == j88Var) {
            j88Var = this.n;
        }
        j88Var.c();
        this.r = true;
        this.R.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = E0.J;
        n78 n78Var = new n78(this, b);
        long e = bgc.h(this.currentAccount).e();
        oj ojVar = tL_starGiftUnique2.resale_ton_only ? oj.b : oj.a;
        i2b.u(this.currentAccount, ojVar).E(tL_starGiftUnique2, e, null, true, new p78(this, ojVar, tL_starGiftUnique2, e, n78Var));
    }

    public final void B0() {
        this.E.a(getThemedColor(ctb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((ul0) this.P.getBackground()).updateColors();
        C0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((ul0) it.next()).updateColors();
        }
    }

    public final void C0() {
        int f = ((double) gl.B(getThemedColor(ctb.d6))) > 0.72d ? yn2.f(0.085f, getThemedColor(ctb.a7), this.e.getColor()) : getThemedColor(ctb.a7);
        this.d.setBackgroundColor(f);
        e25 e25Var = this.G;
        if (e25Var.b != f) {
            e25Var.a(f);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((ul0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final j88 E0() {
        vr1 vr1Var = this.J;
        return (vr1Var == null || vr1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void F0(oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, n78 n78Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        zya zyaVar = new zya(ojVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        bza bzaVar = new bza(getParentActivity(), this.resourceProvider, tL_starGiftUnique, zyaVar, this.currentAccount, j, sw6.m(tL_starGiftUnique.num, ',', sb), false, new q78(this, zArr, tL_starGiftUnique, j, n78Var, (byte) 0));
        bzaVar.h.setOnDismissListener(new ff(zArr, n78Var, (byte) 13));
        bzaVar.b();
    }

    public final void G0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, n78 n78Var, zya zyaVar, x01 x01Var) {
        zArr[0] = true;
        x01Var.d();
        i2b.u(this.currentAccount, zyaVar.a).f(zyaVar.b, tL_starGiftUnique, j, null, true, new td7(x01Var, n78Var, (byte) 7));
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
        k88 k88Var;
        if (this.I != null) {
            boolean z = this.V;
            boolean z2 = this.a;
            if (z) {
                if (this.W) {
                }
                j88 j88Var = this.h;
                if (j88Var.h >= 0) {
                    p31.b0(this.I).M(k88.a(this.currentAccount, this.h.h), ve6.M0(z2 ? 2131752402 : 2131743403, null)).j();
                } else {
                    if (j88Var.s == null) {
                        return;
                    }
                    p31 b0 = p31.b0(this.I);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = k88.j;
                    if (!ctb.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        k88Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        k88Var = new k88(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(k88Var, ve6.M0(z2 ? 2131752402 : 2131743403, null)).j();
                }
                this.I = null;
            }
            if (this.W) {
                if (this.V) {
                }
                j88 j88Var2 = this.n;
                if (j88Var2.h < 0) {
                    long j = j88Var2.n;
                    e eVar = this.I;
                    if (j != 0) {
                        p31 b02 = p31.b0(eVar);
                        TLRPC.Document e = vl.e(this.currentAccount, this.n.n);
                        String M0 = ve6.M0(z2 ? 2131752287 : 2131743385, null);
                        b02.getClass();
                        o21 o21Var = new o21(b02.X(), b02.c);
                        boolean B4 = a87.B4(e);
                        u69 u69Var = o21Var.a;
                        if (B4) {
                            aub.s(u69Var, ctb.yj, null, PorterDuff.Mode.SRC_IN);
                        }
                        o21Var.i(e, new String[0]);
                        u69Var.i();
                        o21Var.b.setText(M0);
                        o21Var.b.setTextSize(1, 14.0f);
                        o21Var.b.setSingleLine(false);
                        o21Var.b.setMaxLines(3);
                        b02.b(o21Var, 2750).j();
                    } else {
                        et2.u(null, z2 ? 2131752285 : 2131743383, p31.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    p31.b0(this.I).M(k88.c(this.currentAccount, this.n.h), ve6.M0(z2 ? 2131752288 : 2131743386, null)).j();
                }
            }
            this.I = null;
        }
    }

    public final void I0() {
        dra draVar = this.O;
        if (draVar != null) {
            draVar.setTextColor(getThemedColor(ctb.A8));
        }
        this.h.g();
        this.n.g();
        s78 s78Var = this.e;
        if (s78Var != null) {
            s78Var.a = ctb.v0(ctb.a7, s78Var.b);
            s78Var.a();
            s78Var.invalidate();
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
                vr1 vr1Var = this.J;
                float a = aze.a(((vr1Var == null ? 0.0f : vr1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                sf4 sf4Var = this.N;
                int f = yn2.f(a, tabsViewBackgroundColor, getThemedColor(ctb.d6));
                int f2 = yn2.f(a, -1, getThemedColor(ctb.a7));
                int f3 = yn2.f(a, -1, getThemedColor(ctb.z6));
                int f4 = yn2.f(a, tabsViewBackgroundColor, getThemedColor(ctb.G6));
                sf4Var.a.setColor(f);
                sf4Var.b.setColor(f2);
                sf4Var.d = f3;
                sf4Var.e = f4;
                sf4Var.invalidate();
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
        g56 g56Var = new g56((byte) 6, context, this);
        this.d = g56Var;
        this.fragmentView = g56Var;
        this.h = new j88(this, context, 1);
        this.n = new j88(this, context, 0);
        s78 s78Var = new s78(this, context, this.resourceProvider);
        this.e = s78Var;
        s78Var.F = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, uxe.e(-1, -2, 55));
        vr1 vr1Var = new vr1((byte) 5, context, this);
        this.J = vr1Var;
        vr1Var.setAdapter(new pn2(this, (byte) 4));
        g56Var.addView(this.J, uxe.e(-1, -1, nr7.D1));
        o51 o51Var = new o51(getResourceProvider(), context, true);
        this.R = o51Var;
        o51Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: o78
            public final /* synthetic */ q88 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                q88 q88Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        q88Var.A0();
                        break;
                    case 1:
                        if (q88Var.onBackPressed(true)) {
                            q88Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        q88 q88Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) q88Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        q88Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        q88Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        q88Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        uh1 uh1Var = new uh1(q88Var2, q88Var2.getParentActivity(), canvas, (q88Var2.L.getMeasuredWidth() / 2.0f) + f, (q88Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        q88Var2.Y = uh1Var;
                        uh1Var.setOnTouchListener(new q02((byte) 17));
                        q88Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        q88Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new vh1(q88Var2, b5));
                        q88Var2.a0.addListener(new gd5(q88Var2, (byte) 28));
                        q88Var2.a0.setDuration(400L);
                        q88Var2.a0.setInterpolator(mu3.e);
                        q88Var2.a0.start();
                        frameLayout2.addView(q88Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new a78(q88Var2, (byte) 2));
                        break;
                }
            }
        });
        this.P.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.P.addView(this.R, uxe.c(-1.0f, -1));
        View view = this.P;
        ul0 c = this.F.c(view, null, false);
        c.q(hzd.j(this.resourceProvider));
        c.s(gl.M(28.0f));
        c.r(gl.M(5.0f));
        view.setBackground(c);
        f4f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Q = frameLayout2;
        frameLayout2.addView(this.P, uxe.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        cm0 cm0Var = new cm0(this.H.c(this.Q, null, false));
        cm0Var.b(gl.M(40.0f), true);
        cm0Var.H = nr7.w3;
        this.Q.setBackground(cm0Var);
        j88 E0 = E0();
        o51 o51Var2 = this.R;
        if (o51Var2 != null && E0 != null && E0 != this.S) {
            this.S = E0;
            jl4 jl4Var = E0.e;
            o51Var2.i((CharSequence) jl4Var.b, false, true);
            this.R.g((SpannableStringBuilder) jl4Var.c, false);
        }
        g56Var.addView(this.Q, uxe.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.M = frameLayout3;
        g56Var.addView(frameLayout3, uxe.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            dra draVar = new dra(context);
            this.O = draVar;
            draVar.l(ve6.M0(2131752393, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            aub.W(this.O, ctb.A8, getResourceProvider());
            this.O.setTypeface(gl.o());
            this.M.addView(this.O, uxe.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            sf4 sf4Var = new sf4(context);
            this.N = sf4Var;
            sf4Var.setTabs(ve6.M0(z ? 2131752394 : 2131743393, null), ve6.M0(z ? 2131752395 : 2131743394, null));
            this.N.r = new n78(this, b2);
            J0();
            this.M.addView(this.N, uxe.e(-1, 40, 17));
        }
        s78 s78Var2 = this.e;
        if (s78Var2 != null) {
            s78Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                gl.l3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i = ctb.u8;
        aub.R(imageView2, ctb.f0(getThemedColor(i), 1, -1), null, aub.M(i), getResourceProvider());
        this.K.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) { // from class: o78
            public final /* synthetic */ q88 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                q88 q88Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        q88Var.A0();
                        break;
                    case 1:
                        if (q88Var.onBackPressed(true)) {
                            q88Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        q88 q88Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) q88Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        q88Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        q88Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        q88Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        uh1 uh1Var = new uh1(q88Var2, q88Var2.getParentActivity(), canvas, (q88Var2.L.getMeasuredWidth() / 2.0f) + f, (q88Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        q88Var2.Y = uh1Var;
                        uh1Var.setOnTouchListener(new q02((byte) 17));
                        q88Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        q88Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new vh1(q88Var2, b5));
                        q88Var2.a0.addListener(new gd5(q88Var2, (byte) 28));
                        q88Var2.a0.setDuration(400L);
                        q88Var2.a0.setInterpolator(mu3.e);
                        q88Var2.a0.start();
                        frameLayout22.addView(q88Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new a78(q88Var2, (byte) 2));
                        break;
                }
            }
        });
        f4f.a(this.K);
        this.M.addView(this.K, uxe.e(54, 54, 19));
        r69 r69Var = new r69(R.raw.sun_outline, gl.M(28.0f), gl.M(28.0f), true, null);
        this.U = r69Var;
        r69Var.h = true;
        if (this.T) {
            r69Var.H(35);
            this.U.K(36);
        } else {
            r69Var.K(0);
            this.U.H(0);
        }
        this.U.a0 = true;
        int w0 = ctb.w0(null, ctb.J9, false);
        this.U.L(w0, "Sunny");
        this.U.L(w0, "Path 6");
        this.U.L(w0, "Path");
        this.U.L(w0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        aub.R(this.L, ctb.f0(getThemedColor(i), 1, -1), null, aub.M(i), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: o78
            public final /* synthetic */ q88 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                q88 q88Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        q88Var.A0();
                        break;
                    case 1:
                        if (q88Var.onBackPressed(true)) {
                            q88Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        q88 q88Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) q88Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        q88Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        q88Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        q88Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        uh1 uh1Var = new uh1(q88Var2, q88Var2.getParentActivity(), canvas, (q88Var2.L.getMeasuredWidth() / 2.0f) + f, (q88Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        q88Var2.Y = uh1Var;
                        uh1Var.setOnTouchListener(new q02((byte) 17));
                        q88Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        q88Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new vh1(q88Var2, b5));
                        q88Var2.a0.addListener(new gd5(q88Var2, (byte) 28));
                        q88Var2.a0.setDuration(400L);
                        q88Var2.a0.setInterpolator(mu3.e);
                        q88Var2.a0.start();
                        frameLayout22.addView(q88Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new a78(q88Var2, (byte) 2));
                        break;
                }
            }
        });
        this.M.addView(this.L, uxe.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        s78 s78Var3 = this.e;
        s78Var3.getClass();
        s78Var3.a = ctb.v0(ctb.a7, s78Var3.b);
        s78Var3.a();
        s78Var3.invalidate();
        B0();
        C0();
        View view2 = this.fragmentView;
        r78 r78Var = new r78(this, b2);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(view2, r78Var);
        return this.d;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == nr7.i5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == nr7.H3) {
                this.h.d();
                this.n.d();
            } else if (i == nr7.G3) {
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
    public final su3 getEdgeToEdgeSupportMode() {
        return su3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return v4f.a(new e10(this, (byte) 12), ctb.d6, ctb.G6, ctb.z6, ctb.i6, ctb.a7, ctb.B6, ctb.p7, ctb.f6, ctb.g6, ctb.O6, ctb.P6, ctb.Q6, ctb.R6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        s78 s78Var = this.e;
        return s78Var == null ? super.isLightStatusBar() : yn2.h(s78Var.getColor()) > 0.699999988079071d;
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
            String M0 = ve6.M0(z2 ? 2131752392 : 2131743392, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.M0(z2 ? 2131752391 : 2131743391, null);
            alertDialog$Builder.g(ve6.M0(2131751326, null), new r78(this, (byte) 1));
            alertDialog$Builder.j(ve6.M0(2131754201, null), new r78(this, (byte) 2));
            showDialog(hdVar);
            aub.X((TextView) hdVar.c(-2), ctb.q7, getResourceProvider());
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
        getNotificationCenter().b(this, nr7.i5);
        getNotificationCenter().b(this, nr7.H3);
        getNotificationCenter().b(this, nr7.G3);
        setBulletinDelegate(new az((byte) 10));
        ov6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences k = pp1.k(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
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
                    ae4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis = new TL_account.getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis, new ms6(mediaDataController, k, (byte) 2));
                    if (fg7.s1(this.currentAccount).F3 == null) {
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
            mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis2, new ms6(mediaDataController, k, (byte) 2));
        } else {
            boolean z = r11.a;
        }
        if (fg7.s1(this.currentAccount).F3 == null) {
            boolean z2 = r11.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, nr7.i5);
        getNotificationCenter().n(this, nr7.H3);
        getNotificationCenter().n(this, nr7.G3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            I0();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(ysb ysbVar) {
        this.s = ysbVar;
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
    /* JADX WARN: Type inference failed for: r6v34, types: [fg7] */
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
            if (this.h.h == ogc.f(f) && this.h.n == ogc.g(f)) {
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
                j88 j88Var = this.h;
                int i2 = j88Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = j88Var.n;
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
            if (this.n.h == ogc.n(f) && this.n.n == ogc.m(f)) {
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
            j88 j88Var2 = this.n;
            if (j88Var2.h < 0) {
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
                j88 j88Var3 = this.n;
                int i5 = j88Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                j88Var2 = j88Var3;
            }
            if (j88Var2.n != 0) {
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
            if (!D0(f.emoji_status, this.n.r) && (this.n.r != null || bh3.A(f.emoji_status))) {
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
        nr7 notificationCenter = getNotificationCenter();
        int i8 = fg7.s5;
        notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_19));
    }
}
