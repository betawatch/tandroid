// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class lz4 extends FrameLayout implements tqb {
    public static final int[] w0 = {-2781403, -3635939};
    public final df0 E;
    public FrameLayout.LayoutParams F;
    public final on8 G;
    public final on8 H;
    public final TextView I;
    public final TextView J;
    public final zd K;
    public final tb L;
    public final TextView M;
    public final TextView N;
    public a1b O;
    public boolean P;
    public float Q;
    public qnb R;
    public qnb S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public final mn a0;
    public final wqb b;
    public iy4 b0;
    public final lfa c;
    public TL_stars.StarGift c0;
    public final FrameLayout d;
    public boolean d0;
    public final iz4 e;
    public boolean e0;
    public final mz4 f;
    public TL_stars.SavedStarGift f0;
    public boolean g0;
    public final rc0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public iy4 k0;
    public TLRPC.Document l0;
    public TL_stars.SavedStarGift m0;
    public final df0 n;
    public vh2 n0;
    public int o0;
    public boolean p0;
    public boolean q0;
    public final FrameLayout.LayoutParams r;
    public int r0;
    public final FrameLayout.LayoutParams s;
    public int[] s0;
    public byte t0;
    public boolean u0;
    public boolean v0;
    public final FrameLayout w;
    public final ImageView x;
    public final TextView y;

    public lz4(int i, wqb wqbVar, Context context) {
        super(context);
        this.Q = -1.0f;
        this.T = new Rect();
        this.a0 = new mn(this, 0L, 320L, r53.h);
        this.o0 = -1;
        this.v0 = brb.I.o();
        this.a = i;
        this.b = wqbVar;
        s1f.b(this, 0.04f, 1.5f);
        this.c = new lfa(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        iz4 iz4Var = new iz4(frameLayout, wqbVar, true);
        this.e = iz4Var;
        frameLayout.setBackground(iz4Var);
        addView(frameLayout, dve.e(-1, -1, op7.D1));
        mz4 mz4Var = new mz4(context);
        this.f = mz4Var;
        addView(mz4Var, dve.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        df0 df0Var = new df0(context);
        this.E = df0Var;
        df0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = dve.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(df0Var, d);
        on8 on8Var = new on8(3, wqbVar, context);
        this.G = on8Var;
        on8Var.setImageReceiver(df0Var.getImageReceiver());
        frameLayout.addView(on8Var, dve.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        on8 on8Var2 = new on8(4, wqbVar, context);
        this.H = on8Var2;
        on8Var2.setImageReceiver(df0Var.getImageReceiver());
        frameLayout.addView(on8Var2, dve.e(44, 44, 17));
        on8Var2.setAlpha(0.0f);
        on8Var2.setScaleX(0.3f);
        on8Var2.setScaleY(0.3f);
        on8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i2 = brb.G6;
        asb.X(textView, i2, wqbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
        TextView l = um8.l(frameLayout, textView, dve.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        asb.X(l, i2, wqbVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, dve.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        zd zdVar = new zd((byte) 23, context, (Object) this);
        this.K = zdVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(hm.o());
        textView2.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(zdVar, dve.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        tb tbVar = new tb(context, (byte) 13);
        this.L = tbVar;
        tbVar.setBackgroundColor(-16776961);
        zdVar.addView(tbVar, dve.c(0.0f, 0));
        zdVar.addView(textView2, dve.e(-2, 26, 17));
        tbVar.setBackground(new qz4(brb.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(brb.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, dve.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new rc0((wqb) null);
        df0 df0Var2 = new df0(context);
        this.n = df0Var2;
        df0Var2.setRoundRadius(hm.L(20.0f));
        df0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = dve.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(df0Var2, d2);
        this.s = dve.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = te4.k(context, R.drawable.msg_limit_pin);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, dve.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, dve.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, hm.L(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, dve.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(hm.o());
        textView4.setPadding(hm.L(5.0f), 0, hm.L(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, dve.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        mz4Var.setImportantForAccessibility(2);
    }

    private TL_stars.TL_starGiftUnique getUniqueStarGift() {
        TL_stars.SavedStarGift savedStarGift = this.f0;
        if (savedStarGift == null) {
            return null;
        }
        TL_stars.StarGift starGift = savedStarGift.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) starGift;
        }
        return null;
    }

    private void setRibbonColorKey(int i) {
        this.f.setColor(brb.v0(i, this.b));
        this.o0 = i;
    }

    public final void a() {
        boolean o = brb.I.o();
        this.v0 = o;
        int i = this.u0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.t0 == 2 ? -4229632 : -2722014;
        this.L.setBackground(new qz4(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(brb.b0(hm.L(10.0f), i));
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Cj));
        hashSet.add(Integer.valueOf(brb.Dj));
        hashSet.add(Integer.valueOf(brb.lk));
        hashSet.add(Integer.valueOf(brb.nk));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    public void b(xv5 xv5Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        zd zdVar;
        float f5;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f6;
        Canvas canvas2 = canvas;
        df0 df0Var = this.n;
        df0 df0Var2 = this.E;
        iz4 iz4Var = this.e;
        mz4 mz4Var = this.f;
        Rect rect = this.T;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        zd zdVar2 = this.K;
        on8 on8Var = this.G;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        float L = uniqueStarGift != null ? hm.L(63.0f) * f3 : 0.0f;
        iz4Var.setBounds(0, 0, (int) f, (int) f2);
        iz4Var.b(canvas2, f3);
        iz4Var.getPadding(rect);
        float U1 = hm.U1(f3, hm.L(80.0f), hm.L(120.0f));
        float f7 = f2 - L;
        df0Var2.getImageReceiver().i0((f - U1) / 2.0f, (f7 - U1) / 2.0f, U1, U1);
        df0Var2.getImageReceiver().h(canvas2, null);
        q49 y = df0Var2.getImageReceiver().y();
        if (y != null && y.l0) {
            xv5Var.invalidate();
        }
        if (on8Var.getVisibility() != 0 || on8Var.getAlpha() <= 0.0f) {
            f4 = 1.0f;
            zdVar = zdVar2;
            f5 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
        } else {
            canvas2.save();
            canvas2.translate((f - on8Var.getMeasuredWidth()) / 2.0f, hm.R1(on8Var.getY(), (f7 - on8Var.getMeasuredHeight()) / 2.0f, f3));
            f4 = 1.0f;
            zdVar = zdVar2;
            f5 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
            canvas2.saveLayerAlpha(0.0f, 0.0f, on8Var.getWidth(), on8Var.getHeight(), (int) (on8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
            on8Var.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f5) {
            canvas2.save();
            canvas2.translate(hm.L(2.0f) + rect.left, hm.L(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (df0Var.getVisibility() == 0 && df0Var.getAlpha() > f5) {
            canvas2.save();
            canvas2.translate(hm.L(2.0f) + rect.left, hm.L(2.0f) + rect.top);
            df0Var.draw(canvas2);
            canvas2.restore();
        }
        if (mz4Var.getVisibility() != 0 || mz4Var.getAlpha() <= f5) {
            f6 = f4;
        } else {
            canvas2.save();
            canvas2.translate(f - hm.L(f4), hm.L(2.0f));
            f6 = f4;
            float R1 = hm.R1(f6, 1.25f, f3);
            canvas2.scale(R1, R1);
            canvas2.translate(-mz4Var.getWidth(), f5);
            mz4Var.draw(canvas2);
            canvas2.restore();
        }
        if (tL_starGiftUnique != null) {
            if (this.R == null) {
                this.R = new qnb(tL_starGiftUnique.title, 20.0f, hm.o());
            }
            if (this.S == null) {
                this.S = new qnb(nd6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
            }
            qnb qnbVar = this.R;
            qnbVar.p = f - hm.L(8.0f);
            float f8 = f6 - f3;
            qnbVar.c((f - this.R.j()) / 2.0f, ((f2 - hm.L(40.0f)) - (this.R.h() / 2.0f)) + (hm.L(50.0f) * f8), f3, -1, canvas);
            qnb qnbVar2 = this.S;
            qnbVar2.p = f - hm.L(8.0f);
            qnbVar2.c((f - this.S.j()) / 2.0f, (hm.L(50.0f) * f8) + ((f2 - hm.L(19.0f)) - (this.S.h() / 2.0f)), 0.6f * f3, -1, canvas);
            canvas2 = canvas;
        }
        if (zdVar != null && zdVar.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(zdVar.getX(), zdVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, zdVar.getWidth(), zdVar.getHeight(), (int) (zdVar.getAlpha() * (f6 - f3) * 255.0f), 31);
            canvas2 = canvas;
            zdVar.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (imageView != null && imageView.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(imageView.getX(), imageView.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, imageView.getWidth(), imageView.getHeight(), (int) (imageView.getAlpha() * (f6 - f3) * 255.0f), 31);
            canvas2 = canvas;
            imageView.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        canvas2.restore();
    }

    public final void c(boolean z, boolean z2) {
        if (this.n0 == null) {
            vh2 vh2Var = new vh2(21, null, getContext());
            this.n0 = vh2Var;
            vh2Var.b(-1, brb.d6, brb.k7);
            this.n0.setDrawUnchecked(false);
            this.d.addView(this.n0, dve.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.n0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        TL_stars.SavedStarGift savedStarGift;
        if (this.U == z) {
            return;
        }
        this.U = z;
        FrameLayout frameLayout = this.w;
        if (z2) {
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new jz4(this, z, (byte) 1)).start();
        } else {
            frameLayout.setVisibility(z ? 0 : 8);
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setScaleX(z ? 1.0f : 0.3f);
            frameLayout.setScaleY(z ? 1.0f : 0.3f);
        }
        g((this.U || !this.W || this.i0 || (savedStarGift = this.f0) == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) ? false : true, z2);
        l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        float d = this.a0.d(this.W);
        if (d > 0.0f) {
            this.c.a(canvas, d);
        }
        canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(boolean z, boolean z2) {
        TL_stars.SavedStarGift savedStarGift;
        if (this.W == z) {
            return;
        }
        this.W = z;
        if (!z2) {
            this.a0.a(z);
        }
        invalidate();
        g((this.U || !z || this.i0 || (savedStarGift = this.f0) == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) ? false : true, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.e.f(z, z2);
        ImageView imageView = this.x;
        if (z2) {
            imageView.animate().translationX(z ? hm.L(6.0f) : 0.0f).translationY(z ? hm.L(6.0f) : 0.0f).setDuration(320L).setInterpolator(r53.h).start();
            return;
        }
        imageView.animate().cancel();
        imageView.setTranslationX(z ? hm.L(6.0f) : 0.0f);
        imageView.setTranslationY(z ? hm.L(6.0f) : 0.0f);
    }

    public final void g(boolean z, boolean z2) {
        if (this.V == z) {
            return;
        }
        this.V = z;
        on8 on8Var = this.H;
        if (z2) {
            on8Var.setVisibility(0);
            on8Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new jz4(this, z, (byte) 0)).start();
        } else {
            on8Var.setVisibility(z ? 0 : 8);
            on8Var.setAlpha(z ? 1.0f : 0.0f);
            on8Var.setScaleX(z ? 1.0f : 0.3f);
            on8Var.setScaleY(z ? 1.0f : 0.3f);
        }
    }

    public TL_stars.StarGift getGift() {
        return this.c0;
    }

    public long getGiftId() {
        TL_stars.StarGift starGift = this.c0;
        if (starGift != null) {
            return starGift.id;
        }
        return 0L;
    }

    public iy4 getPremiumTier() {
        return this.b0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.f0;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        long j;
        boolean z6;
        TextView textView;
        byte b;
        boolean z7;
        a1b a1bVar = this.O;
        ColorFilter colorFilter = null;
        if (a1bVar != null) {
            a1bVar.run();
            this.O = null;
        }
        j(starGift.getDocument(), starGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e0b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        iz4 iz4Var = this.e;
        iz4Var.d(stargiftattributebackdrop);
        iz4Var.e((TL_stars.starGiftAttributePattern) e0b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        boolean z8 = starGift.auction;
        int[] iArr = w0;
        wqb wqbVar = this.b;
        if (!z8 || (((z7 = starGift.sold_out) && !this.d0) || (z3 && starGift.availability_resale > 0))) {
            if (!starGift.require_premium || (starGift instanceof TL_stars.TL_starGiftUnique) || (z3 && starGift.availability_resale > 0)) {
                iArr = null;
            }
            iz4Var.g(iArr);
        } else if (z7) {
            int i = brb.Dj;
            int[] iArr2 = {brb.v0(i, wqbVar), brb.v0(i, wqbVar)};
            this.s0 = iArr2;
            iz4Var.g(iArr2);
        } else {
            iz4Var.g(iArr);
        }
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        df0 df0Var = this.E;
        df0Var.setTranslationY(0.0f);
        this.G.setVisibility(8);
        int i2 = starGift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        int i3 = z5 ? 0 : 8;
        TextView textView2 = this.y;
        textView2.setVisibility(i3);
        textView2.setTranslationX(starGift.resale_ton_only ? hm.L(23.0f) : 0.0f);
        textView2.setTranslationY(starGift.resale_ton_only ? hm.L(1.0f) : 0.0f);
        if (z5) {
            StringBuilder sb = new StringBuilder("+");
            int i4 = starGift.craft_chance_permille;
            sb.append((Object) (i4 <= 0 ? "<0.1%" : cc.J0(i4)));
            textView2.setText(sb.toString());
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 49;
        df0Var.setLayoutParams(layoutParams);
        int i5 = this.a;
        df0 df0Var2 = this.n;
        if (!z4) {
            if ((!z3 || starGift.availability_resale <= 0) && starGift.locked_until_date > ConnectionsManager.getInstance(i5).getCurrentTime()) {
                df0Var2.setVisibility(0);
                df0Var2.setLayoutParams(this.s);
                int v0 = brb.v0(brb.nk, wqbVar);
                this.r0 = v0;
                df0Var2.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                this.q0 = true;
                df0Var2.setImageResource(R.drawable.mini_gift_lock);
                int i6 = (z5 || z4) ? 0 : 8;
                TextView textView3 = this.M;
                textView3.setVisibility(i6);
                textView3.setTextSize(1, 12.0f);
                tb tbVar = this.L;
                if (!z) {
                    textView3.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
                    textView3.setText(nd6.M0(2131749833, null));
                    int v = stargiftattributebackdrop != null ? brb.v(stargiftattributebackdrop.center_color | (-16777216), brb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 1090519039;
                    this.t0 = (byte) 0;
                    int L = hm.L(13.0f);
                    int v2 = brb.v(v, 822083583);
                    int i7 = v;
                    tbVar.setBackground(brb.i0(L, L, L, L, i7, v2, v2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int L2 = hm.L(10.0f);
                    int v3 = brb.v(i7, 822083583);
                    imageView.setBackground(brb.i0(L2, L2, L2, L2, i7, v3, v3));
                } else if (z4) {
                    textView3.setPadding(hm.L(8.0f), 0, hm.L(10.0f), 0);
                    int v4 = brb.v(stargiftattributebackdrop.center_color | (-16777216), brb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    if (nv7.n(starGift)) {
                        pk pkVar = pk.b;
                        do2[] do2VarArr = new do2[1];
                        b = 0;
                        textView3.setText(h2b.t1(h2b.X0(true, "XTR " + ((Object) h2b.H0(ok.j(starGift.getResellAmount(pkVar).b, pkVar).q(), 1.0f, ',')), 1.2f, do2VarArr), true));
                        do2 do2Var = do2VarArr[0];
                        if (do2Var != null) {
                            float L3 = hm.L(0.5f);
                            do2Var.r = 0.0f;
                            do2Var.s = L3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(h2b.T0("XTR ".concat(nd6.E(starGift.getResellStars(), ','))));
                    }
                    this.t0 = b;
                    tbVar.setBackground(new qz4(1895825407, v4));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(brb.b0(hm.L(10.0f), v4));
                    textView2.setBackground(brb.b0(hm.L(9.0f), v4));
                } else {
                    textView3.setPadding(hm.L(8.0f), 0, hm.L(10.0f), 0);
                    if (z3) {
                        long j2 = starGift.availability_resale;
                        if (j2 > 0) {
                            j = starGift.resell_min_stars;
                            if (j2 > 1 && j < ye7.t1(i5).m4.p.f()) {
                                z6 = true;
                                if (starGift.auction) {
                                    textView = textView3;
                                    if (starGift.availability_resale == 0) {
                                        textView.setText(nd6.M0(starGift.sold_out ? 2131750265 : 2131750266, null));
                                        this.t0 = (byte) 1;
                                        this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                        a();
                                        textView2.setBackground(brb.b0(hm.L(9.0f), stargiftattributebackdrop == null ? brb.v(stargiftattributebackdrop.center_color | (-16777216), brb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(nd6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(h2b.b1(false, sb2.toString(), 0.71f, null));
                                this.t0 = (byte) 1;
                                this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                a();
                                textView2.setBackground(brb.b0(hm.L(9.0f), stargiftattributebackdrop == null ? brb.v(stargiftattributebackdrop.center_color | (-16777216), brb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (starGift.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(nd6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(h2b.b1(false, sb22.toString(), 0.71f, null));
                            this.t0 = (byte) 1;
                            this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                            a();
                            textView2.setBackground(brb.b0(hm.L(9.0f), stargiftattributebackdrop == null ? brb.v(stargiftattributebackdrop.center_color | (-16777216), brb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && starGift.can_upgrade) ? starGift.upgrade_stars : 0L) + starGift.stars;
                    z6 = false;
                    if (starGift.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(nd6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(h2b.b1(false, sb222.toString(), 0.71f, null));
                    this.t0 = (byte) 1;
                    this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                    a();
                    textView2.setBackground(brb.b0(hm.L(9.0f), stargiftattributebackdrop == null ? brb.v(stargiftattributebackdrop.center_color | (-16777216), brb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                }
                zd zdVar = this.K;
                ((ViewGroup.MarginLayoutParams) zdVar.getLayoutParams()).topMargin = hm.L(103.0f);
                ((FrameLayout.LayoutParams) zdVar.getLayoutParams()).gravity = 49;
                this.N.setVisibility(8);
                this.k0 = null;
                this.b0 = null;
                this.c0 = starGift;
                this.e0 = z;
                this.f0 = null;
                this.g0 = z3;
                this.h0 = z4;
                this.i0 = false;
                this.j0 = z5;
                this.R = null;
                this.S = null;
                d(false, false);
                l();
            }
            colorFilter = null;
        }
        df0Var2.setColorFilter(colorFilter);
        this.q0 = false;
        df0Var2.setVisibility(8);
        if (z5) {
        }
        TextView textView32 = this.M;
        textView32.setVisibility(i6);
        textView32.setTextSize(1, 12.0f);
        tb tbVar2 = this.L;
        if (!z) {
        }
        zd zdVar2 = this.K;
        ((ViewGroup.MarginLayoutParams) zdVar2.getLayoutParams()).topMargin = hm.L(103.0f);
        ((FrameLayout.LayoutParams) zdVar2.getLayoutParams()).gravity = 49;
        this.N.setVisibility(8);
        this.k0 = null;
        this.b0 = null;
        this.c0 = starGift;
        this.e0 = z;
        this.f0 = null;
        this.g0 = z3;
        this.h0 = z4;
        this.i0 = false;
        this.j0 = z5;
        this.R = null;
        this.S = null;
        d(false, false);
        l();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0408 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x041e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0421 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0329  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
        long j;
        zd zdVar;
        float f;
        float f2;
        byte b;
        zd zdVar2;
        long j2;
        pk pkVar = pk.b;
        df0 df0Var = this.E;
        iz4 iz4Var = this.e;
        zd zdVar3 = this.K;
        rc0 rc0Var = this.h;
        ImageView imageView = this.x;
        on8 on8Var = this.G;
        df0 df0Var2 = this.n;
        TextView textView = this.M;
        a1b a1bVar = this.O;
        if (a1bVar != null) {
            a1bVar.run();
            this.O = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e0b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        iz4Var.d(stargiftattributebackdrop);
        iz4Var.e((TL_stars.starGiftAttributePattern) e0b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        iz4Var.g(null);
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        df0Var.setTranslationY(0.0f);
        on8Var.I = true;
        on8Var.J = false;
        on8Var.invalidate();
        on8Var.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(brb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        on8 on8Var2 = this.H;
        on8Var2.I = true;
        on8Var2.J = false;
        on8Var2.invalidate();
        this.H.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(brb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        imageView.setVisibility(savedStarGift.gift.resale_ton_only ? 0 : 8);
        FrameLayout frameLayout = this.w;
        if (stargiftattributebackdrop != null) {
            frameLayout.setBackground(brb.K(hm.L(20.0f), brb.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            int L = hm.L(20.0f);
            int i = brb.Fi;
            asb.B(frameLayout, brb.K(L, brb.v0(i, this.b)), asb.M(i), this.b);
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 17;
        df0Var.setLayoutParams(layoutParams);
        if (this.m0 == savedStarGift) {
            on8Var.setVisibility(0);
            on8Var.animate().alpha(savedStarGift.unsaved ? 1.0f : 0.0f).scaleX(savedStarGift.unsaved ? 1.0f : 0.4f).scaleY(savedStarGift.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(r53.h).withEndAction(new vf4(this, savedStarGift, (byte) 13)).start();
        } else {
            on8Var.setAlpha(savedStarGift.unsaved ? 1.0f : 0.0f);
            on8Var.setScaleX(savedStarGift.unsaved ? 1.0f : 0.4f);
            on8Var.setScaleY(savedStarGift.unsaved ? 1.0f : 0.4f);
            on8Var.setVisibility(savedStarGift.unsaved ? 0 : 8);
        }
        boolean z3 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        df0Var2.setColorFilter(null);
        this.q0 = false;
        df0Var2.setLayoutParams(this.r);
        if (z3 && savedStarGift.name_hidden) {
            df0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            df0Var2.setVisibility(0);
            go2 a = c2b.a(44, "anonymous");
            int L2 = hm.L(16.0f);
            int L3 = hm.L(16.0f);
            a.e = L2;
            a.f = L3;
            df0Var2.setImageDrawable(a);
        } else {
            j = 0;
            long n = fh3.n(savedStarGift.from_id);
            int i2 = this.a;
            if (n > 0) {
                TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(n));
                if (Y1 != null) {
                    df0Var2.setVisibility(0);
                    rc0Var.q(Y1);
                    df0Var2.g(Y1, rc0Var);
                } else {
                    df0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-n));
                if (N0 != null) {
                    df0Var2.setVisibility(0);
                    rc0Var.p(N0);
                    df0Var2.g(N0, rc0Var);
                } else {
                    df0Var2.setVisibility(8);
                }
            }
            if (stargiftattributebackdrop == null) {
                f = 10.0f;
                TL_stars.StarGift starGift = savedStarGift.gift;
                f2 = 8.0f;
                if (starGift.resell_amount != null && (!nv7.n(starGift) || ye7.t1(this.a).m4.v0.f)) {
                    textView.setVisibility(0);
                    FrameLayout.LayoutParams layoutParams2 = this.F;
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                    textView.setPadding(hm.L(8.0f), 0, hm.L(10.0f), 0);
                    textView.setTextSize(1, 12.0f);
                    do2[] do2VarArr = new do2[1];
                    boolean n2 = nv7.n(savedStarGift.gift);
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (n2) {
                        if (starGift2 == null) {
                            zdVar2 = zdVar3;
                            j2 = j;
                        } else {
                            zdVar2 = zdVar3;
                            j2 = starGift2.getResellAmount(pkVar).b;
                        }
                        textView.setText(h2b.t1(h2b.X0(true, "XTR " + ((Object) h2b.H0(ok.j(j2, pkVar).q(), 1.0f, ',')), 1.2f, do2VarArr), true));
                    } else {
                        zdVar2 = zdVar3;
                        if (starGift2.resale_ton_only && fh3.n(starGift2.owner_id) == aec.h(this.a).e()) {
                            textView.setText(h2b.t1(h2b.X0(true, "XTR " + ((Object) h2b.H0(savedStarGift.gift.getResellAmount(pkVar).q(), 1.0f, ',')), 1.2f, do2VarArr), true));
                        } else {
                            textView.setText(h2b.U0("XTR ".concat(nd6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, do2VarArr));
                        }
                    }
                    do2 do2Var = do2VarArr[0];
                    if (do2Var != null) {
                        float L4 = hm.L(0.5f);
                        do2Var.r = 0.0f;
                        do2Var.s = L4;
                    }
                    int v = brb.v(stargiftattributebackdrop.center_color | (-16777216), brb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    this.t0 = (byte) 0;
                    this.L.setBackground(new qz4(1895825407, v));
                    textView.setTextColor(-1);
                    imageView.setBackground(brb.b0(hm.L(10.0f), v));
                    imageView.setColorFilter(-1);
                    ((FrameLayout.LayoutParams) zdVar2.getLayoutParams()).gravity = 49;
                    ((ViewGroup.MarginLayoutParams) zdVar2.getLayoutParams()).topMargin = hm.L(79.0f);
                    this.N.setVisibility(8);
                    this.m0 = savedStarGift;
                    this.k0 = null;
                    TL_stars.SavedStarGift savedStarGift2 = this.f0;
                    this.b0 = null;
                    this.c0 = null;
                    this.e0 = false;
                    this.f0 = savedStarGift;
                    this.g0 = false;
                    this.h0 = false;
                    this.i0 = z2;
                    this.R = null;
                    this.S = null;
                    d(!savedStarGift.pinned_to_top && (!z3 || savedStarGift.name_hidden), savedStarGift2 == savedStarGift);
                    l();
                    return savedStarGift2 == savedStarGift;
                }
                zdVar = zdVar3;
            } else {
                zdVar = zdVar3;
                f = 10.0f;
                f2 = 8.0f;
            }
            if (z) {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams3 = this.F;
                layoutParams3.topMargin = 0;
                layoutParams3.bottomMargin = 0;
            } else {
                textView.setVisibility(8);
                this.F.topMargin = hm.L(12.0f);
                this.F.bottomMargin = hm.L(12.0f);
                b = 0;
            }
            if (z3) {
                textView.setPadding(hm.L(f2), b, hm.L(f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift3 = savedStarGift.gift;
                long j3 = starGift3.stars;
                long j4 = savedStarGift.convert_stars;
                if (j4 <= j) {
                    j4 = starGift3.convert_stars;
                }
                b = 0;
                textView.setText(h2b.b1(false, "XTR ".concat(nd6.E(Math.max(j3, j4), ',')), 0.66f, null));
            } else {
                textView.setPadding(hm.L(f2), b, hm.L(f2), b);
                ht2.r(12.0f, 1, 2131749985, textView, null);
            }
            if (z3) {
                this.t0 = (byte) 2;
                this.u0 = false;
                a();
            } else {
                this.t0 = b;
                textView.setTextColor(-1);
                this.L.setBackground(new qz4(1090519039));
                imageView.setBackground(brb.b0(hm.L(f), 1090519039));
                imageView.setColorFilter(-1);
            }
            ((FrameLayout.LayoutParams) zdVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) zdVar.getLayoutParams()).topMargin = hm.L(103.0f);
            this.N.setVisibility(8);
            this.m0 = savedStarGift;
            this.k0 = null;
            TL_stars.SavedStarGift savedStarGift22 = this.f0;
            this.b0 = null;
            this.c0 = null;
            this.e0 = false;
            this.f0 = savedStarGift;
            this.g0 = false;
            this.h0 = false;
            this.i0 = z2;
            this.R = null;
            this.S = null;
            d(!savedStarGift.pinned_to_top && (!z3 || savedStarGift.name_hidden), savedStarGift22 == savedStarGift);
            l();
            if (savedStarGift22 == savedStarGift) {
            }
        }
        j = 0;
        if (stargiftattributebackdrop == null) {
        }
        if (z) {
        }
        if (z3) {
        }
        if (z3) {
        }
        ((FrameLayout.LayoutParams) zdVar.getLayoutParams()).gravity = 49;
        ((ViewGroup.MarginLayoutParams) zdVar.getLayoutParams()).topMargin = hm.L(103.0f);
        this.N.setVisibility(8);
        this.m0 = savedStarGift;
        this.k0 = null;
        TL_stars.SavedStarGift savedStarGift222 = this.f0;
        this.b0 = null;
        this.c0 = null;
        this.e0 = false;
        this.f0 = savedStarGift;
        this.g0 = false;
        this.h0 = false;
        this.i0 = z2;
        this.R = null;
        this.S = null;
        d(!savedStarGift.pinned_to_top && (!z3 || savedStarGift.name_hidden), savedStarGift222 == savedStarGift);
        l();
        if (savedStarGift222 == savedStarGift) {
        }
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        df0 df0Var = this.E;
        if (document == null) {
            df0Var.b();
            this.l0 = null;
        } else {
            if (this.l0 == document) {
                return;
            }
            this.l0 = document;
            TLRPC.PhotoSize w = ad4.w(document.thumbs, hm.L(100.0f), false, null, false);
            df0Var.k(ep5.b(document), "80_80_nolimit_pcache", ep5.c(w, document), "80_80_nolimit_pcache", sq3.f(document, brb.a7, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.Q != f) {
            this.Q = f;
            TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uniqueStarGift == null ? null : (TL_stars.starGiftAttributeBackdrop) e0b.i(uniqueStarGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            int i = stargiftattributebackdrop == null ? -11184811 : stargiftattributebackdrop.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            df0 df0Var = this.E;
            df0Var.setColorFilter(colorMatrixColorFilter);
            df0Var.getImageReceiver().v0 = f == 0.0f;
            if (f > 0.0f) {
                df0Var.getImageReceiver().x0();
                q49 y = df0Var.getImageReceiver().y();
                if (y != null) {
                    y.I(0, false, false);
                }
            }
            df0Var.invalidate();
        }
        if (this.P != z) {
            this.P = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? nd6.M0(2131742722, null) : "#".concat(nd6.E(r2.num, ','));
                mz4 mz4Var = this.f;
                if (!z2) {
                    mz4Var.b(M0, true);
                    return;
                }
                mz4Var.getClass();
                mz4Var.b = M0;
                mz4Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        wqb wqbVar = this.b;
        mz4 mz4Var = this.f;
        TL_stars.SavedStarGift savedStarGift = this.f0;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
                if (!starGift.limited) {
                    mz4Var.setBackdrop(null);
                    mz4Var.setVisibility(8);
                    return;
                }
                mz4Var.setVisibility(0);
                setRibbonColorKey(brb.Cj);
                mz4Var.setStrokeColor(0);
                this.p0 = false;
                mz4Var.setBackdrop(null);
                mz4Var.b(nd6.a0(null, null, 2131750062, hm.o0(this.f0.gift.availability_total, 0)), true);
                return;
            }
            mz4Var.setVisibility(0);
            TL_stars.StarGift starGift2 = this.f0.gift;
            if (starGift2.resell_amount == null || (nv7.n(starGift2) && !ye7.t1(this.a).m4.v0.f)) {
                setRibbonColorKey(brb.Cj);
                mz4Var.setStrokeColor(0);
                this.p0 = false;
                mz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e0b.i(this.f0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                mz4Var.b("#".concat(nd6.E(this.f0.gift.num, ',')), true);
                return;
            }
            int v = brb.v(brb.v0(brb.d6, wqbVar), brb.p1(0.04f, brb.v0(brb.G6, wqbVar)));
            setRibbonColorKey(brb.lk);
            mz4Var.setStrokeColor(v);
            this.p0 = true;
            mz4Var.setBackdrop(null);
            mz4Var.b(nd6.M0(2131750015, null), false);
            return;
        }
        TL_stars.StarGift starGift3 = this.c0;
        if (starGift3 == null) {
            iy4 iy4Var = this.b0;
            if (iy4Var != null) {
                if (iy4Var.b() <= 0) {
                    mz4Var.setVisibility(8);
                    mz4Var.setBackdrop(null);
                    mz4Var.setStrokeColor(0);
                    this.p0 = false;
                    return;
                }
                mz4Var.setVisibility(0);
                mz4Var.setBackdrop(null);
                this.o0 = -1;
                mz4Var.a(-2535425, -8229377);
                mz4Var.setStrokeColor(0);
                this.p0 = false;
                String a0 = nd6.a0(null, null, 2131749421, Integer.valueOf(this.b0.b()));
                mz4Var.b = a0;
                mz4Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.h0 || this.j0) {
            mz4Var.setVisibility(0);
            setRibbonColorKey(brb.Cj);
            mz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e0b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            mz4Var.setStrokeColor(0);
            this.p0 = false;
            mz4Var.b("#".concat(nd6.E(this.c0.num, ',')), true);
            return;
        }
        if (this.g0 && starGift3.availability_resale > 0) {
            mz4Var.setVisibility(0);
            setRibbonColorKey(brb.lk);
            mz4Var.setStrokeColor(0);
            this.p0 = false;
            mz4Var.setBackdrop(null);
            mz4Var.b(nd6.M0(2131749956, null), false);
            return;
        }
        if (this.e0) {
            mz4Var.setVisibility(0);
            setRibbonColorKey(brb.Cj);
            mz4Var.setStrokeColor(0);
            this.p0 = false;
            mz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e0b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            mz4Var.b(nd6.a0(null, null, 2131750062, hm.o0(this.c0.availability_issued, 0)), true);
            return;
        }
        boolean z = starGift3.limited;
        if (z && starGift3.availability_remains <= 0) {
            mz4Var.setVisibility(0);
            setRibbonColorKey(brb.Dj);
            mz4Var.setStrokeColor(0);
            this.p0 = false;
            mz4Var.setBackdrop(null);
            mz4Var.b(nd6.M0(2131749890, null), true);
            return;
        }
        if (starGift3.auction) {
            mz4Var.setVisibility(0);
            mz4Var.setBackdrop(null);
            this.o0 = -1;
            mz4Var.a(-2650077, -4227818);
            mz4Var.setStrokeColor(0);
            this.p0 = false;
            if (this.c0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                mz4Var.b(nd6.M0(2131750060, null), true);
                return;
            } else {
                mz4Var.b(nd6.M0(2131750061, null), true);
                return;
            }
        }
        if (starGift3.is_new) {
            mz4Var.setVisibility(0);
            setRibbonColorKey(brb.Cj);
            mz4Var.setStrokeColor(0);
            this.p0 = false;
            mz4Var.setBackdrop(null);
            mz4Var.b(nd6.M0(2131750021, null), true);
            return;
        }
        if (starGift3.require_premium) {
            mz4Var.setVisibility(0);
            mz4Var.setBackdrop(null);
            this.o0 = -1;
            mz4Var.a(-2650077, -4227818);
            mz4Var.setStrokeColor(0);
            this.p0 = false;
            mz4Var.b(nd6.M0(2131750059, null), true);
            return;
        }
        if (!z) {
            mz4Var.setBackdrop(null);
            mz4Var.setStrokeColor(0);
            this.p0 = false;
            mz4Var.setVisibility(8);
            return;
        }
        mz4Var.setVisibility(0);
        setRibbonColorKey(brb.Cj);
        mz4Var.setStrokeColor(0);
        this.p0 = false;
        mz4Var.setBackdrop(null);
        mz4Var.b(nd6.M0(2131750058, null), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071 A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0081 A[Catch: Exception -> 0x0163, TRY_ENTER, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f A[Catch: Exception -> 0x0163, TRY_ENTER, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9 A[Catch: Exception -> 0x0163, TRY_LEAVE, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1 A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f6 A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0118 A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0150 A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:5:0x0017, B:10:0x0025, B:12:0x002b, B:14:0x0035, B:15:0x006b, B:17:0x0071, B:18:0x0078, B:21:0x0081, B:23:0x0087, B:25:0x0091, B:28:0x009f, B:30:0x00a5, B:32:0x00af, B:33:0x00b5, B:35:0x00b9, B:39:0x00c3, B:41:0x00c9, B:43:0x00d3, B:44:0x00dd, B:46:0x00e1, B:48:0x00e5, B:49:0x00f2, B:51:0x00f6, B:53:0x00fc, B:55:0x0100, B:57:0x0104, B:59:0x010a, B:61:0x0118, B:63:0x011c, B:65:0x012a, B:66:0x0140, B:68:0x0146, B:69:0x012f, B:71:0x013e, B:72:0x014c, B:74:0x0150, B:76:0x0156, B:77:0x015c, B:82:0x003a, B:84:0x003e, B:86:0x0042, B:88:0x0046, B:90:0x004e, B:91:0x0055, B:93:0x0059, B:95:0x005d, B:97:0x0065), top: B:4:0x0017 }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        TL_stars.StarGift starGift;
        TextView textView;
        mz4 mz4Var;
        zd zdVar;
        TL_stars.SavedStarGift savedStarGift;
        TL_stars.SavedStarGift savedStarGift2;
        vh2 vh2Var;
        df0 df0Var;
        long n;
        TextView textView2;
        CharSequence text;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        if (isEnabled()) {
            accessibilityNodeInfo.addAction(16);
        }
        try {
            StringBuilder sb = new StringBuilder();
            String str = null;
            if (this.b0 == null) {
                TL_stars.SavedStarGift savedStarGift3 = this.f0;
                if (savedStarGift3 != null && (starGift = savedStarGift3.gift) != null) {
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.title)) {
                        charSequence = this.f0.gift.title;
                        if (TextUtils.isEmpty(charSequence)) {
                        }
                        sb.append(charSequence);
                        textView = this.J;
                        if (textView != null) {
                        }
                        mz4Var = this.f;
                        if (mz4Var != null) {
                        }
                        zdVar = this.K;
                        if (zdVar != null) {
                        }
                        savedStarGift = this.f0;
                        if (savedStarGift != null) {
                        }
                        savedStarGift2 = this.f0;
                        if (savedStarGift2 != null) {
                        }
                        vh2Var = this.n0;
                        if (vh2Var != null) {
                        }
                        accessibilityNodeInfo.setContentDescription(sb.toString());
                    }
                    charSequence = null;
                    if (TextUtils.isEmpty(charSequence)) {
                    }
                    sb.append(charSequence);
                    textView = this.J;
                    if (textView != null) {
                    }
                    mz4Var = this.f;
                    if (mz4Var != null) {
                    }
                    zdVar = this.K;
                    if (zdVar != null) {
                    }
                    savedStarGift = this.f0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.f0;
                    if (savedStarGift2 != null) {
                    }
                    vh2Var = this.n0;
                    if (vh2Var != null) {
                    }
                    accessibilityNodeInfo.setContentDescription(sb.toString());
                }
                TL_stars.StarGift starGift2 = this.c0;
                if (starGift2 != null && (starGift2 instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift2.title)) {
                    charSequence = this.c0.title;
                    if (TextUtils.isEmpty(charSequence)) {
                    }
                    sb.append(charSequence);
                    textView = this.J;
                    if (textView != null) {
                    }
                    mz4Var = this.f;
                    if (mz4Var != null) {
                    }
                    zdVar = this.K;
                    if (zdVar != null) {
                    }
                    savedStarGift = this.f0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.f0;
                    if (savedStarGift2 != null) {
                    }
                    vh2Var = this.n0;
                    if (vh2Var != null) {
                    }
                    accessibilityNodeInfo.setContentDescription(sb.toString());
                }
                charSequence = null;
                if (TextUtils.isEmpty(charSequence)) {
                }
                sb.append(charSequence);
                textView = this.J;
                if (textView != null) {
                }
                mz4Var = this.f;
                if (mz4Var != null) {
                }
                zdVar = this.K;
                if (zdVar != null) {
                }
                savedStarGift = this.f0;
                if (savedStarGift != null) {
                }
                savedStarGift2 = this.f0;
                if (savedStarGift2 != null) {
                }
                vh2Var = this.n0;
                if (vh2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.I;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = nd6.M0(2131750119, null);
                }
                sb.append(charSequence);
                textView = this.J;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                mz4Var = this.f;
                if (mz4Var != null && mz4Var.getVisibility() == 0) {
                    text = mz4Var.getText();
                    if (!TextUtils.isEmpty(text)) {
                        sb.append(", ");
                        sb.append(text);
                    }
                }
                zdVar = this.K;
                if (zdVar != null && zdVar.getVisibility() == 0 && (textView2 = this.M) != null && textView2.getVisibility() == 0 && !TextUtils.isEmpty(textView2.getText())) {
                    sb.append(", ");
                    sb.append(textView2.getText());
                }
                savedStarGift = this.f0;
                if (savedStarGift != null && savedStarGift.unsaved) {
                    sb.append(", ");
                    sb.append(nd6.M0(2131750127, null));
                }
                savedStarGift2 = this.f0;
                if (savedStarGift2 != null && !(savedStarGift2.gift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift2.name_hidden && (df0Var = this.n) != null && df0Var.getVisibility() == 0) {
                    n = fh3.n(this.f0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(n));
                            if (Y1 != null) {
                                str = nec.r(Y1);
                            }
                        } else {
                            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-n));
                            if (N0 != null) {
                                str = N0.title;
                            }
                        }
                        if (!TextUtils.isEmpty(str)) {
                            sb.append(", ");
                            sb.append((CharSequence) str);
                        }
                    }
                }
                vh2Var = this.n0;
                if (vh2Var != null && vh2Var.a.q) {
                    accessibilityNodeInfo.setCheckable(true);
                    accessibilityNodeInfo.setChecked(true);
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            charSequence = null;
            if (TextUtils.isEmpty(charSequence)) {
            }
            sb.append(charSequence);
            textView = this.J;
            if (textView != null) {
                sb.append(", ");
                sb.append(textView.getText());
            }
            mz4Var = this.f;
            if (mz4Var != null) {
                text = mz4Var.getText();
                if (!TextUtils.isEmpty(text)) {
                }
            }
            zdVar = this.K;
            if (zdVar != null) {
                sb.append(", ");
                sb.append(textView2.getText());
            }
            savedStarGift = this.f0;
            if (savedStarGift != null) {
                sb.append(", ");
                sb.append(nd6.M0(2131750127, null));
            }
            savedStarGift2 = this.f0;
            if (savedStarGift2 != null) {
                n = fh3.n(this.f0.from_id);
                if (n != 0) {
                }
            }
            vh2Var = this.n0;
            if (vh2Var != null) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(true);
            }
            accessibilityNodeInfo.setContentDescription(sb.toString());
        } catch (Exception unused) {
        }
    }

    public void setImageLayer(int i) {
        this.E.setLayerNum(i);
    }

    public void setImageSize(int i) {
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.width = i;
        layoutParams.height = i;
    }

    public void setRibbonColor(int i) {
        this.o0 = -1;
        mz4 mz4Var = this.f;
        mz4Var.setColor(i);
        mz4Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        mz4 mz4Var = this.f;
        mz4Var.setVisibility(0);
        setRibbonColorKey(brb.Cj);
        mz4Var.setStrokeColor(0);
        this.p0 = false;
        mz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e0b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        mz4Var.b(nd6.a0(null, null, 2131750062, hm.o0(i, 0)), true);
    }

    @Override // tqb
    public final void updateColors() {
        int v0;
        df0 df0Var;
        int v02;
        try {
            boolean o = brb.I.o();
            if (o != this.v0) {
                this.v0 = o;
                if (this.t0 != 0 && this.L != null && this.M != null && this.x != null) {
                    a();
                }
                TextView textView = this.N;
                if (textView != null) {
                    textView.setTextColor(o ? -1333971 : -2722014);
                }
            }
            mz4 mz4Var = this.f;
            wqb wqbVar = this.b;
            if (mz4Var != null) {
                int i = this.o0;
                if (i >= 0) {
                    oz4 oz4Var = mz4Var.a;
                    ((Paint) oz4Var.b).setColor(brb.v0(i, wqbVar));
                    oz4Var.invalidateSelf();
                }
                if (this.p0) {
                    mz4Var.setStrokeColor(brb.v(brb.v0(brb.d6, wqbVar), brb.p1(0.04f, brb.v0(brb.G6, wqbVar))));
                }
                mz4Var.invalidate();
            }
            if (this.q0 && (df0Var = this.n) != null && (v02 = brb.v0(brb.nk, wqbVar)) != this.r0) {
                this.r0 = v02;
                df0Var.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            iz4 iz4Var = this.e;
            if (iz4Var != null) {
                int[] iArr = this.s0;
                if (iArr != null && iz4Var.m == iArr && (iArr[0] != (v0 = brb.v0(brb.Dj, wqbVar)) || iArr[1] != v0)) {
                    iArr[1] = v0;
                    iArr[0] = v0;
                    iz4Var.n = null;
                }
                iz4Var.invalidateSelf();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
