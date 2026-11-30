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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class kz4 extends FrameLayout implements qrb {
    public static final int[] w0 = {-2781403, -3635939};
    public final de0 E;
    public FrameLayout.LayoutParams F;
    public final no8 G;
    public final no8 H;
    public final TextView I;
    public final TextView J;
    public final zc K;
    public final tb L;
    public final TextView M;
    public final TextView N;
    public a2b O;
    public boolean P;
    public float Q;
    public mob R;
    public mob S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public final mm a0;
    public final trb b;
    public hy4 b0;
    public final lga c;
    public TL_stars.StarGift c0;
    public final FrameLayout d;
    public boolean d0;
    public final hz4 e;
    public boolean e0;
    public final lz4 f;
    public TL_stars.SavedStarGift f0;
    public boolean g0;
    public final rb0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public hy4 k0;
    public TLRPC.Document l0;
    public TL_stars.SavedStarGift m0;
    public final de0 n;
    public yg2 n0;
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

    public kz4(int i, trb trbVar, Context context) {
        super(context);
        this.Q = -1.0f;
        this.T = new Rect();
        this.a0 = new mm(this, 0L, 320L, v43.h);
        this.o0 = -1;
        this.v0 = xrb.I.o();
        this.a = i;
        this.b = trbVar;
        c3f.b(this, 0.04f, 1.5f);
        this.c = new lga(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        hz4 hz4Var = new hz4(frameLayout, trbVar, true);
        this.e = hz4Var;
        frameLayout.setBackground(hz4Var);
        addView(frameLayout, rwe.e(-1, -1, lq7.D1));
        lz4 lz4Var = new lz4(context);
        this.f = lz4Var;
        addView(lz4Var, rwe.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        de0 de0Var = new de0(context);
        this.E = de0Var;
        de0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = rwe.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(de0Var, d);
        no8 no8Var = new no8(3, trbVar, context);
        this.G = no8Var;
        no8Var.setImageReceiver(de0Var.getImageReceiver());
        frameLayout.addView(no8Var, rwe.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        no8 no8Var2 = new no8(4, trbVar, context);
        this.H = no8Var2;
        no8Var2.setImageReceiver(de0Var.getImageReceiver());
        frameLayout.addView(no8Var2, rwe.e(44, 44, 17));
        no8Var2.setAlpha(0.0f);
        no8Var2.setScaleX(0.3f);
        no8Var2.setScaleY(0.3f);
        no8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i2 = xrb.G6;
        vsb.X(textView, i2, trbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        TextView l = tn8.l(frameLayout, textView, rwe.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        vsb.X(l, i2, trbVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, rwe.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        zc zcVar = new zc((byte) 23, context, (Object) this);
        this.K = zcVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(hl.o());
        textView2.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(zcVar, rwe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        tb tbVar = new tb(context, (byte) 13);
        this.L = tbVar;
        tbVar.setBackgroundColor(-16776961);
        zcVar.addView(tbVar, rwe.c(0.0f, 0));
        zcVar.addView(textView2, rwe.e(-2, 26, 17));
        tbVar.setBackground(new pz4(xrb.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(xrb.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, rwe.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new rb0((trb) null);
        de0 de0Var2 = new de0(context);
        this.n = de0Var2;
        de0Var2.setRoundRadius(hl.M(20.0f));
        de0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = rwe.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(de0Var2, d2);
        this.s = rwe.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = se4.k(context, R.drawable.msg_limit_pin);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, rwe.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, rwe.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, hl.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, rwe.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(hl.o());
        textView4.setPadding(hl.M(5.0f), 0, hl.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, rwe.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        lz4Var.setImportantForAccessibility(2);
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
        this.f.setColor(xrb.v0(i, this.b));
        this.o0 = i;
    }

    public final void a() {
        boolean o = xrb.I.o();
        this.v0 = o;
        int i = this.u0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.t0 == 2 ? -4229632 : -2722014;
        this.L.setBackground(new pz4(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(xrb.b0(hl.M(10.0f), i));
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Cj));
        hashSet.add(Integer.valueOf(xrb.Dj));
        hashSet.add(Integer.valueOf(xrb.lk));
        hashSet.add(Integer.valueOf(xrb.nk));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    public void b(fw5 fw5Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        zc zcVar;
        float f5;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f6;
        Canvas canvas2 = canvas;
        de0 de0Var = this.n;
        de0 de0Var2 = this.E;
        hz4 hz4Var = this.e;
        lz4 lz4Var = this.f;
        Rect rect = this.T;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        zc zcVar2 = this.K;
        no8 no8Var = this.G;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? hl.M(63.0f) * f3 : 0.0f;
        hz4Var.setBounds(0, 0, (int) f, (int) f2);
        hz4Var.b(canvas2, f3);
        hz4Var.getPadding(rect);
        float V1 = hl.V1(f3, hl.M(80.0f), hl.M(120.0f));
        float f7 = f2 - M;
        de0Var2.getImageReceiver().i0((f - V1) / 2.0f, (f7 - V1) / 2.0f, V1, V1);
        de0Var2.getImageReceiver().h(canvas2, null);
        p59 y = de0Var2.getImageReceiver().y();
        if (y != null && y.l0) {
            fw5Var.invalidate();
        }
        if (no8Var.getVisibility() != 0 || no8Var.getAlpha() <= 0.0f) {
            f4 = 1.0f;
            zcVar = zcVar2;
            f5 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
        } else {
            canvas2.save();
            canvas2.translate((f - no8Var.getMeasuredWidth()) / 2.0f, hl.S1(no8Var.getY(), (f7 - no8Var.getMeasuredHeight()) / 2.0f, f3));
            f4 = 1.0f;
            zcVar = zcVar2;
            f5 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
            canvas2.saveLayerAlpha(0.0f, 0.0f, no8Var.getWidth(), no8Var.getHeight(), (int) (no8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
            no8Var.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f5) {
            canvas2.save();
            canvas2.translate(hl.M(2.0f) + rect.left, hl.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (de0Var.getVisibility() == 0 && de0Var.getAlpha() > f5) {
            canvas2.save();
            canvas2.translate(hl.M(2.0f) + rect.left, hl.M(2.0f) + rect.top);
            de0Var.draw(canvas2);
            canvas2.restore();
        }
        if (lz4Var.getVisibility() != 0 || lz4Var.getAlpha() <= f5) {
            f6 = f4;
        } else {
            canvas2.save();
            canvas2.translate(f - hl.M(f4), hl.M(2.0f));
            f6 = f4;
            float S1 = hl.S1(f6, 1.25f, f3);
            canvas2.scale(S1, S1);
            canvas2.translate(-lz4Var.getWidth(), f5);
            lz4Var.draw(canvas2);
            canvas2.restore();
        }
        if (tL_starGiftUnique != null) {
            if (this.R == null) {
                this.R = new mob(tL_starGiftUnique.title, 20.0f, hl.o());
            }
            if (this.S == null) {
                this.S = new mob(xd6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
            }
            mob mobVar = this.R;
            mobVar.p = f - hl.M(8.0f);
            float f8 = f6 - f3;
            mobVar.c((f - this.R.j()) / 2.0f, ((f2 - hl.M(40.0f)) - (this.R.h() / 2.0f)) + (hl.M(50.0f) * f8), f3, -1, canvas);
            mob mobVar2 = this.S;
            mobVar2.p = f - hl.M(8.0f);
            mobVar2.c((f - this.S.j()) / 2.0f, (hl.M(50.0f) * f8) + ((f2 - hl.M(19.0f)) - (this.S.h() / 2.0f)), 0.6f * f3, -1, canvas);
            canvas2 = canvas;
        }
        if (zcVar != null && zcVar.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(zcVar.getX(), zcVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, zcVar.getWidth(), zcVar.getHeight(), (int) (zcVar.getAlpha() * (f6 - f3) * 255.0f), 31);
            canvas2 = canvas;
            zcVar.draw(canvas2);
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
            yg2 yg2Var = new yg2(21, null, getContext());
            this.n0 = yg2Var;
            yg2Var.b(-1, xrb.d6, xrb.k7);
            this.n0.setDrawUnchecked(false);
            this.d.addView(this.n0, rwe.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new iz4(this, z, (byte) 1)).start();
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
            imageView.animate().translationX(z ? hl.M(6.0f) : 0.0f).translationY(z ? hl.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(v43.h).start();
            return;
        }
        imageView.animate().cancel();
        imageView.setTranslationX(z ? hl.M(6.0f) : 0.0f);
        imageView.setTranslationY(z ? hl.M(6.0f) : 0.0f);
    }

    public final void g(boolean z, boolean z2) {
        if (this.V == z) {
            return;
        }
        this.V = z;
        no8 no8Var = this.H;
        if (z2) {
            no8Var.setVisibility(0);
            no8Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new iz4(this, z, (byte) 0)).start();
        } else {
            no8Var.setVisibility(z ? 0 : 8);
            no8Var.setAlpha(z ? 1.0f : 0.0f);
            no8Var.setScaleX(z ? 1.0f : 0.3f);
            no8Var.setScaleY(z ? 1.0f : 0.3f);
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

    public hy4 getPremiumTier() {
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
        a2b a2bVar = this.O;
        ColorFilter colorFilter = null;
        if (a2bVar != null) {
            a2bVar.run();
            this.O = null;
        }
        j(starGift, starGift.getDocument());
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e1b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        hz4 hz4Var = this.e;
        hz4Var.d(stargiftattributebackdrop);
        hz4Var.e((TL_stars.starGiftAttributePattern) e1b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        boolean z8 = starGift.auction;
        int[] iArr = w0;
        trb trbVar = this.b;
        if (!z8 || (((z7 = starGift.sold_out) && !this.d0) || (z3 && starGift.availability_resale > 0))) {
            if (!starGift.require_premium || (starGift instanceof TL_stars.TL_starGiftUnique) || (z3 && starGift.availability_resale > 0)) {
                iArr = null;
            }
            hz4Var.g(iArr);
        } else if (z7) {
            int i = xrb.Dj;
            int[] iArr2 = {xrb.v0(i, trbVar), xrb.v0(i, trbVar)};
            this.s0 = iArr2;
            hz4Var.g(iArr2);
        } else {
            hz4Var.g(iArr);
        }
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        de0 de0Var = this.E;
        de0Var.setTranslationY(0.0f);
        this.G.setVisibility(8);
        int i2 = starGift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        int i3 = z5 ? 0 : 8;
        TextView textView2 = this.y;
        textView2.setVisibility(i3);
        textView2.setTranslationX(starGift.resale_ton_only ? hl.M(23.0f) : 0.0f);
        textView2.setTranslationY(starGift.resale_ton_only ? hl.M(1.0f) : 0.0f);
        if (z5) {
            StringBuilder sb = new StringBuilder("+");
            int i4 = starGift.craft_chance_permille;
            sb.append((Object) (i4 <= 0 ? "<0.1%" : cc.I0(i4)));
            textView2.setText(sb.toString());
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 49;
        de0Var.setLayoutParams(layoutParams);
        int i5 = this.a;
        de0 de0Var2 = this.n;
        if (!z4) {
            if ((!z3 || starGift.availability_resale <= 0) && starGift.locked_until_date > ConnectionsManager.getInstance(i5).getCurrentTime()) {
                de0Var2.setVisibility(0);
                de0Var2.setLayoutParams(this.s);
                int v0 = xrb.v0(xrb.nk, trbVar);
                this.r0 = v0;
                de0Var2.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                this.q0 = true;
                de0Var2.setImageResource(R.drawable.mini_gift_lock);
                int i6 = (z5 || z4) ? 0 : 8;
                TextView textView3 = this.M;
                textView3.setVisibility(i6);
                textView3.setTextSize(1, 12.0f);
                tb tbVar = this.L;
                if (!z) {
                    textView3.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
                    textView3.setText(xd6.M0(2131749857, null));
                    int v = stargiftattributebackdrop != null ? xrb.v(stargiftattributebackdrop.center_color | (-16777216), xrb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 1090519039;
                    this.t0 = (byte) 0;
                    int M = hl.M(13.0f);
                    int v2 = xrb.v(v, 822083583);
                    int i7 = v;
                    tbVar.setBackground(xrb.i0(M, M, M, M, i7, v2, v2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = hl.M(10.0f);
                    int v3 = xrb.v(i7, 822083583);
                    imageView.setBackground(xrb.i0(M2, M2, M2, M2, i7, v3, v3));
                } else if (z4) {
                    textView3.setPadding(hl.M(8.0f), 0, hl.M(10.0f), 0);
                    int v4 = xrb.v(stargiftattributebackdrop.center_color | (-16777216), xrb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    if (lw7.n(starGift)) {
                        pj pjVar = pj.b;
                        gn2[] gn2VarArr = new gn2[1];
                        b = 0;
                        textView3.setText(h3b.s1(h3b.W0(true, "XTR " + ((Object) h3b.G0(oj.j(starGift.getResellAmount(pjVar).b, pjVar).q(), 1.0f, ',')), 1.2f, gn2VarArr), true));
                        gn2 gn2Var = gn2VarArr[0];
                        if (gn2Var != null) {
                            float M3 = hl.M(0.5f);
                            gn2Var.r = 0.0f;
                            gn2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(h3b.S0("XTR ".concat(xd6.E(starGift.getResellStars(), ','))));
                    }
                    this.t0 = b;
                    tbVar.setBackground(new pz4(1895825407, v4));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(xrb.b0(hl.M(10.0f), v4));
                    textView2.setBackground(xrb.b0(hl.M(9.0f), v4));
                } else {
                    textView3.setPadding(hl.M(8.0f), 0, hl.M(10.0f), 0);
                    if (z3) {
                        long j2 = starGift.availability_resale;
                        if (j2 > 0) {
                            j = starGift.resell_min_stars;
                            if (j2 > 1 && j < ef7.s1(i5).l4.p.f()) {
                                z6 = true;
                                if (starGift.auction) {
                                    textView = textView3;
                                    if (starGift.availability_resale == 0) {
                                        textView.setText(xd6.M0(starGift.sold_out ? 2131750289 : 2131750290, null));
                                        this.t0 = (byte) 1;
                                        this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                        a();
                                        textView2.setBackground(xrb.b0(hl.M(9.0f), stargiftattributebackdrop == null ? xrb.v(stargiftattributebackdrop.center_color | (-16777216), xrb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(xd6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(h3b.a1(false, sb2.toString(), 0.71f, null));
                                this.t0 = (byte) 1;
                                this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                a();
                                textView2.setBackground(xrb.b0(hl.M(9.0f), stargiftattributebackdrop == null ? xrb.v(stargiftattributebackdrop.center_color | (-16777216), xrb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (starGift.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(xd6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(h3b.a1(false, sb22.toString(), 0.71f, null));
                            this.t0 = (byte) 1;
                            this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                            a();
                            textView2.setBackground(xrb.b0(hl.M(9.0f), stargiftattributebackdrop == null ? xrb.v(stargiftattributebackdrop.center_color | (-16777216), xrb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && starGift.can_upgrade) ? starGift.upgrade_stars : 0L) + starGift.stars;
                    z6 = false;
                    if (starGift.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(xd6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(h3b.a1(false, sb222.toString(), 0.71f, null));
                    this.t0 = (byte) 1;
                    this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                    a();
                    textView2.setBackground(xrb.b0(hl.M(9.0f), stargiftattributebackdrop == null ? xrb.v(stargiftattributebackdrop.center_color | (-16777216), xrb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                }
                zc zcVar = this.K;
                ((ViewGroup.MarginLayoutParams) zcVar.getLayoutParams()).topMargin = hl.M(103.0f);
                ((FrameLayout.LayoutParams) zcVar.getLayoutParams()).gravity = 49;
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
        de0Var2.setColorFilter(colorFilter);
        this.q0 = false;
        de0Var2.setVisibility(8);
        if (z5) {
        }
        TextView textView32 = this.M;
        textView32.setVisibility(i6);
        textView32.setTextSize(1, 12.0f);
        tb tbVar2 = this.L;
        if (!z) {
        }
        zc zcVar2 = this.K;
        ((ViewGroup.MarginLayoutParams) zcVar2.getLayoutParams()).topMargin = hl.M(103.0f);
        ((FrameLayout.LayoutParams) zcVar2.getLayoutParams()).gravity = 49;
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
        zc zcVar;
        float f;
        float f2;
        byte b;
        zc zcVar2;
        long j2;
        pj pjVar = pj.b;
        de0 de0Var = this.E;
        hz4 hz4Var = this.e;
        zc zcVar3 = this.K;
        rb0 rb0Var = this.h;
        ImageView imageView = this.x;
        no8 no8Var = this.G;
        de0 de0Var2 = this.n;
        TextView textView = this.M;
        a2b a2bVar = this.O;
        if (a2bVar != null) {
            a2bVar.run();
            this.O = null;
        }
        j(savedStarGift, savedStarGift.gift.getDocument());
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e1b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        hz4Var.d(stargiftattributebackdrop);
        hz4Var.e((TL_stars.starGiftAttributePattern) e1b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        hz4Var.g(null);
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        de0Var.setTranslationY(0.0f);
        no8Var.I = true;
        no8Var.J = false;
        no8Var.invalidate();
        no8Var.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(xrb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        no8 no8Var2 = this.H;
        no8Var2.I = true;
        no8Var2.J = false;
        no8Var2.invalidate();
        this.H.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(xrb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        imageView.setVisibility(savedStarGift.gift.resale_ton_only ? 0 : 8);
        FrameLayout frameLayout = this.w;
        if (stargiftattributebackdrop != null) {
            frameLayout.setBackground(xrb.K(hl.M(20.0f), xrb.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            int M = hl.M(20.0f);
            int i = xrb.Fi;
            vsb.B(frameLayout, xrb.K(M, xrb.v0(i, this.b)), vsb.M(i), this.b);
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 17;
        de0Var.setLayoutParams(layoutParams);
        if (this.m0 == savedStarGift) {
            no8Var.setVisibility(0);
            no8Var.animate().alpha(savedStarGift.unsaved ? 1.0f : 0.0f).scaleX(savedStarGift.unsaved ? 1.0f : 0.4f).scaleY(savedStarGift.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(v43.h).withEndAction(new vf4(this, savedStarGift, (byte) 12)).start();
        } else {
            no8Var.setAlpha(savedStarGift.unsaved ? 1.0f : 0.0f);
            no8Var.setScaleX(savedStarGift.unsaved ? 1.0f : 0.4f);
            no8Var.setScaleY(savedStarGift.unsaved ? 1.0f : 0.4f);
            no8Var.setVisibility(savedStarGift.unsaved ? 0 : 8);
        }
        boolean z3 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        de0Var2.setColorFilter(null);
        this.q0 = false;
        de0Var2.setLayoutParams(this.r);
        if (z3 && savedStarGift.name_hidden) {
            de0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            de0Var2.setVisibility(0);
            jn2 a = c3b.a(44, "anonymous");
            int M2 = hl.M(16.0f);
            int M3 = hl.M(16.0f);
            a.e = M2;
            a.f = M3;
            de0Var2.setImageDrawable(a);
        } else {
            j = 0;
            long n = ig3.n(savedStarGift.from_id);
            int i2 = this.a;
            if (n > 0) {
                TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(n));
                if (X1 != null) {
                    de0Var2.setVisibility(0);
                    rb0Var.q(X1);
                    de0Var2.g(X1, rb0Var);
                } else {
                    de0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    de0Var2.setVisibility(0);
                    rb0Var.p(M0);
                    de0Var2.g(M0, rb0Var);
                } else {
                    de0Var2.setVisibility(8);
                }
            }
            if (stargiftattributebackdrop == null) {
                f = 10.0f;
                TL_stars.StarGift starGift = savedStarGift.gift;
                f2 = 8.0f;
                if (starGift.resell_amount != null && (!lw7.n(starGift) || ef7.s1(this.a).l4.v0.f)) {
                    textView.setVisibility(0);
                    FrameLayout.LayoutParams layoutParams2 = this.F;
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                    textView.setPadding(hl.M(8.0f), 0, hl.M(10.0f), 0);
                    textView.setTextSize(1, 12.0f);
                    gn2[] gn2VarArr = new gn2[1];
                    boolean n2 = lw7.n(savedStarGift.gift);
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (n2) {
                        if (starGift2 == null) {
                            zcVar2 = zcVar3;
                            j2 = j;
                        } else {
                            zcVar2 = zcVar3;
                            j2 = starGift2.getResellAmount(pjVar).b;
                        }
                        textView.setText(h3b.s1(h3b.W0(true, "XTR " + ((Object) h3b.G0(oj.j(j2, pjVar).q(), 1.0f, ',')), 1.2f, gn2VarArr), true));
                    } else {
                        zcVar2 = zcVar3;
                        if (starGift2.resale_ton_only && ig3.n(starGift2.owner_id) == wec.h(this.a).e()) {
                            textView.setText(h3b.s1(h3b.W0(true, "XTR " + ((Object) h3b.G0(savedStarGift.gift.getResellAmount(pjVar).q(), 1.0f, ',')), 1.2f, gn2VarArr), true));
                        } else {
                            textView.setText(h3b.T0("XTR ".concat(xd6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, gn2VarArr));
                        }
                    }
                    gn2 gn2Var = gn2VarArr[0];
                    if (gn2Var != null) {
                        float M4 = hl.M(0.5f);
                        gn2Var.r = 0.0f;
                        gn2Var.s = M4;
                    }
                    int v = xrb.v(stargiftattributebackdrop.center_color | (-16777216), xrb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    this.t0 = (byte) 0;
                    this.L.setBackground(new pz4(1895825407, v));
                    textView.setTextColor(-1);
                    imageView.setBackground(xrb.b0(hl.M(10.0f), v));
                    imageView.setColorFilter(-1);
                    ((FrameLayout.LayoutParams) zcVar2.getLayoutParams()).gravity = 49;
                    ((ViewGroup.MarginLayoutParams) zcVar2.getLayoutParams()).topMargin = hl.M(79.0f);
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
                zcVar = zcVar3;
            } else {
                zcVar = zcVar3;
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
                this.F.topMargin = hl.M(12.0f);
                this.F.bottomMargin = hl.M(12.0f);
                b = 0;
            }
            if (z3) {
                textView.setPadding(hl.M(f2), b, hl.M(f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift3 = savedStarGift.gift;
                long j3 = starGift3.stars;
                long j4 = savedStarGift.convert_stars;
                if (j4 <= j) {
                    j4 = starGift3.convert_stars;
                }
                b = 0;
                textView.setText(h3b.a1(false, "XTR ".concat(xd6.E(Math.max(j3, j4), ',')), 0.66f, null));
            } else {
                textView.setPadding(hl.M(f2), b, hl.M(f2), b);
                ls2.q(12.0f, 1, 2131750009, textView, null);
            }
            if (z3) {
                this.t0 = (byte) 2;
                this.u0 = false;
                a();
            } else {
                this.t0 = b;
                textView.setTextColor(-1);
                this.L.setBackground(new pz4(1090519039));
                imageView.setBackground(xrb.b0(hl.M(f), 1090519039));
                imageView.setColorFilter(-1);
            }
            ((FrameLayout.LayoutParams) zcVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) zcVar.getLayoutParams()).topMargin = hl.M(103.0f);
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
        ((FrameLayout.LayoutParams) zcVar.getLayoutParams()).gravity = 49;
        ((ViewGroup.MarginLayoutParams) zcVar.getLayoutParams()).topMargin = hl.M(103.0f);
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

    public final void j(TLObject tLObject, TLRPC.Document document) {
        de0 de0Var = this.E;
        if (document == null) {
            de0Var.b();
            this.l0 = null;
        } else {
            if (this.l0 == document) {
                return;
            }
            this.l0 = document;
            TLRPC.PhotoSize x = zc4.x(document.thumbs, hl.M(100.0f), false, null, false);
            de0Var.k(mp5.b(document), "80_80_nolimit_pcache", mp5.c(x, document), "80_80_nolimit_pcache", yp3.f(document, xrb.a7, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.Q != f) {
            this.Q = f;
            TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uniqueStarGift == null ? null : (TL_stars.starGiftAttributeBackdrop) e1b.i(uniqueStarGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            int i = stargiftattributebackdrop == null ? -11184811 : stargiftattributebackdrop.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            de0 de0Var = this.E;
            de0Var.setColorFilter(colorMatrixColorFilter);
            de0Var.getImageReceiver().v0 = f == 0.0f;
            if (f > 0.0f) {
                de0Var.getImageReceiver().x0();
                p59 y = de0Var.getImageReceiver().y();
                if (y != null) {
                    y.I(0, false, false);
                }
            }
            de0Var.invalidate();
        }
        if (this.P != z) {
            this.P = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? xd6.M0(2131742746, null) : "#".concat(xd6.E(r2.num, ','));
                lz4 lz4Var = this.f;
                if (!z2) {
                    lz4Var.b(M0, true);
                    return;
                }
                lz4Var.getClass();
                lz4Var.b = M0;
                lz4Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        trb trbVar = this.b;
        lz4 lz4Var = this.f;
        TL_stars.SavedStarGift savedStarGift = this.f0;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
                if (!starGift.limited) {
                    lz4Var.setBackdrop(null);
                    lz4Var.setVisibility(8);
                    return;
                }
                lz4Var.setVisibility(0);
                setRibbonColorKey(xrb.Cj);
                lz4Var.setStrokeColor(0);
                this.p0 = false;
                lz4Var.setBackdrop(null);
                lz4Var.b(xd6.a0(null, null, 2131750086, hl.p0(this.f0.gift.availability_total, 0)), true);
                return;
            }
            lz4Var.setVisibility(0);
            TL_stars.StarGift starGift2 = this.f0.gift;
            if (starGift2.resell_amount == null || (lw7.n(starGift2) && !ef7.s1(this.a).l4.v0.f)) {
                setRibbonColorKey(xrb.Cj);
                lz4Var.setStrokeColor(0);
                this.p0 = false;
                lz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e1b.i(this.f0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                lz4Var.b("#".concat(xd6.E(this.f0.gift.num, ',')), true);
                return;
            }
            int v = xrb.v(xrb.v0(xrb.d6, trbVar), xrb.p1(0.04f, xrb.v0(xrb.G6, trbVar)));
            setRibbonColorKey(xrb.lk);
            lz4Var.setStrokeColor(v);
            this.p0 = true;
            lz4Var.setBackdrop(null);
            lz4Var.b(xd6.M0(2131750039, null), false);
            return;
        }
        TL_stars.StarGift starGift3 = this.c0;
        if (starGift3 == null) {
            hy4 hy4Var = this.b0;
            if (hy4Var != null) {
                if (hy4Var.b() <= 0) {
                    lz4Var.setVisibility(8);
                    lz4Var.setBackdrop(null);
                    lz4Var.setStrokeColor(0);
                    this.p0 = false;
                    return;
                }
                lz4Var.setVisibility(0);
                lz4Var.setBackdrop(null);
                this.o0 = -1;
                lz4Var.a(-2535425, -8229377);
                lz4Var.setStrokeColor(0);
                this.p0 = false;
                String a0 = xd6.a0(null, null, 2131749445, Integer.valueOf(this.b0.b()));
                lz4Var.b = a0;
                lz4Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.h0 || this.j0) {
            lz4Var.setVisibility(0);
            setRibbonColorKey(xrb.Cj);
            lz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e1b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            lz4Var.setStrokeColor(0);
            this.p0 = false;
            lz4Var.b("#".concat(xd6.E(this.c0.num, ',')), true);
            return;
        }
        if (this.g0 && starGift3.availability_resale > 0) {
            lz4Var.setVisibility(0);
            setRibbonColorKey(xrb.lk);
            lz4Var.setStrokeColor(0);
            this.p0 = false;
            lz4Var.setBackdrop(null);
            lz4Var.b(xd6.M0(2131749980, null), false);
            return;
        }
        if (this.e0) {
            lz4Var.setVisibility(0);
            setRibbonColorKey(xrb.Cj);
            lz4Var.setStrokeColor(0);
            this.p0 = false;
            lz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e1b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            lz4Var.b(xd6.a0(null, null, 2131750086, hl.p0(this.c0.availability_issued, 0)), true);
            return;
        }
        boolean z = starGift3.limited;
        if (z && starGift3.availability_remains <= 0) {
            lz4Var.setVisibility(0);
            setRibbonColorKey(xrb.Dj);
            lz4Var.setStrokeColor(0);
            this.p0 = false;
            lz4Var.setBackdrop(null);
            lz4Var.b(xd6.M0(2131749914, null), true);
            return;
        }
        if (starGift3.auction) {
            lz4Var.setVisibility(0);
            lz4Var.setBackdrop(null);
            this.o0 = -1;
            lz4Var.a(-2650077, -4227818);
            lz4Var.setStrokeColor(0);
            this.p0 = false;
            if (this.c0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                lz4Var.b(xd6.M0(2131750084, null), true);
                return;
            } else {
                lz4Var.b(xd6.M0(2131750085, null), true);
                return;
            }
        }
        if (starGift3.is_new) {
            lz4Var.setVisibility(0);
            setRibbonColorKey(xrb.Cj);
            lz4Var.setStrokeColor(0);
            this.p0 = false;
            lz4Var.setBackdrop(null);
            lz4Var.b(xd6.M0(2131750045, null), true);
            return;
        }
        if (starGift3.require_premium) {
            lz4Var.setVisibility(0);
            lz4Var.setBackdrop(null);
            this.o0 = -1;
            lz4Var.a(-2650077, -4227818);
            lz4Var.setStrokeColor(0);
            this.p0 = false;
            lz4Var.b(xd6.M0(2131750083, null), true);
            return;
        }
        if (!z) {
            lz4Var.setBackdrop(null);
            lz4Var.setStrokeColor(0);
            this.p0 = false;
            lz4Var.setVisibility(8);
            return;
        }
        lz4Var.setVisibility(0);
        setRibbonColorKey(xrb.Cj);
        lz4Var.setStrokeColor(0);
        this.p0 = false;
        lz4Var.setBackdrop(null);
        lz4Var.b(xd6.M0(2131750082, null), true);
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
        lz4 lz4Var;
        zc zcVar;
        TL_stars.SavedStarGift savedStarGift;
        TL_stars.SavedStarGift savedStarGift2;
        yg2 yg2Var;
        de0 de0Var;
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
                        lz4Var = this.f;
                        if (lz4Var != null) {
                        }
                        zcVar = this.K;
                        if (zcVar != null) {
                        }
                        savedStarGift = this.f0;
                        if (savedStarGift != null) {
                        }
                        savedStarGift2 = this.f0;
                        if (savedStarGift2 != null) {
                        }
                        yg2Var = this.n0;
                        if (yg2Var != null) {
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
                    lz4Var = this.f;
                    if (lz4Var != null) {
                    }
                    zcVar = this.K;
                    if (zcVar != null) {
                    }
                    savedStarGift = this.f0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.f0;
                    if (savedStarGift2 != null) {
                    }
                    yg2Var = this.n0;
                    if (yg2Var != null) {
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
                    lz4Var = this.f;
                    if (lz4Var != null) {
                    }
                    zcVar = this.K;
                    if (zcVar != null) {
                    }
                    savedStarGift = this.f0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.f0;
                    if (savedStarGift2 != null) {
                    }
                    yg2Var = this.n0;
                    if (yg2Var != null) {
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
                lz4Var = this.f;
                if (lz4Var != null) {
                }
                zcVar = this.K;
                if (zcVar != null) {
                }
                savedStarGift = this.f0;
                if (savedStarGift != null) {
                }
                savedStarGift2 = this.f0;
                if (savedStarGift2 != null) {
                }
                yg2Var = this.n0;
                if (yg2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.I;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = xd6.M0(2131750143, null);
                }
                sb.append(charSequence);
                textView = this.J;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                lz4Var = this.f;
                if (lz4Var != null && lz4Var.getVisibility() == 0) {
                    text = lz4Var.getText();
                    if (!TextUtils.isEmpty(text)) {
                        sb.append(", ");
                        sb.append(text);
                    }
                }
                zcVar = this.K;
                if (zcVar != null && zcVar.getVisibility() == 0 && (textView2 = this.M) != null && textView2.getVisibility() == 0 && !TextUtils.isEmpty(textView2.getText())) {
                    sb.append(", ");
                    sb.append(textView2.getText());
                }
                savedStarGift = this.f0;
                if (savedStarGift != null && savedStarGift.unsaved) {
                    sb.append(", ");
                    sb.append(xd6.M0(2131750151, null));
                }
                savedStarGift2 = this.f0;
                if (savedStarGift2 != null && !(savedStarGift2.gift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift2.name_hidden && (de0Var = this.n) != null && de0Var.getVisibility() == 0) {
                    n = ig3.n(this.f0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(n));
                            if (X1 != null) {
                                str = jfc.r(X1);
                            }
                        } else {
                            TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-n));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        if (!TextUtils.isEmpty(str)) {
                            sb.append(", ");
                            sb.append((CharSequence) str);
                        }
                    }
                }
                yg2Var = this.n0;
                if (yg2Var != null && yg2Var.a.q) {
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
            lz4Var = this.f;
            if (lz4Var != null) {
                text = lz4Var.getText();
                if (!TextUtils.isEmpty(text)) {
                }
            }
            zcVar = this.K;
            if (zcVar != null) {
                sb.append(", ");
                sb.append(textView2.getText());
            }
            savedStarGift = this.f0;
            if (savedStarGift != null) {
                sb.append(", ");
                sb.append(xd6.M0(2131750151, null));
            }
            savedStarGift2 = this.f0;
            if (savedStarGift2 != null) {
                n = ig3.n(this.f0.from_id);
                if (n != 0) {
                }
            }
            yg2Var = this.n0;
            if (yg2Var != null) {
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
        lz4 lz4Var = this.f;
        lz4Var.setColor(i);
        lz4Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        lz4 lz4Var = this.f;
        lz4Var.setVisibility(0);
        setRibbonColorKey(xrb.Cj);
        lz4Var.setStrokeColor(0);
        this.p0 = false;
        lz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e1b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        lz4Var.b(xd6.a0(null, null, 2131750086, hl.p0(i, 0)), true);
    }

    @Override // qrb
    public final void updateColors() {
        int v0;
        de0 de0Var;
        int v02;
        try {
            boolean o = xrb.I.o();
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
            lz4 lz4Var = this.f;
            trb trbVar = this.b;
            if (lz4Var != null) {
                int i = this.o0;
                if (i >= 0) {
                    nz4 nz4Var = lz4Var.a;
                    ((Paint) nz4Var.b).setColor(xrb.v0(i, trbVar));
                    nz4Var.invalidateSelf();
                }
                if (this.p0) {
                    lz4Var.setStrokeColor(xrb.v(xrb.v0(xrb.d6, trbVar), xrb.p1(0.04f, xrb.v0(xrb.G6, trbVar))));
                }
                lz4Var.invalidate();
            }
            if (this.q0 && (de0Var = this.n) != null && (v02 = xrb.v0(xrb.nk, trbVar)) != this.r0) {
                this.r0 = v02;
                de0Var.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            hz4 hz4Var = this.e;
            if (hz4Var != null) {
                int[] iArr = this.s0;
                if (iArr != null && hz4Var.m == iArr && (iArr[0] != (v0 = xrb.v0(xrb.Dj, trbVar)) || iArr[1] != v0)) {
                    iArr[1] = v0;
                    iArr[0] = v0;
                    hz4Var.n = null;
                }
                hz4Var.invalidateSelf();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
