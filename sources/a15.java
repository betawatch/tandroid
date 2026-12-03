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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class a15 extends FrameLayout implements otb {
    public static final int[] w0 = {-2781403, -3635939};
    public final af0 E;
    public FrameLayout.LayoutParams F;
    public final hq8 G;
    public final hq8 H;
    public final TextView I;
    public final TextView J;
    public final gd K;
    public final tb L;
    public final TextView M;
    public final TextView N;
    public x3b O;
    public boolean P;
    public float Q;
    public mqb R;
    public mqb S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public final tm a0;
    public final rtb b;
    public xz4 b0;
    public final fia c;
    public TL_stars.StarGift c0;
    public final FrameLayout d;
    public boolean d0;
    public final x05 e;
    public boolean e0;
    public final b15 f;
    public TL_stars.SavedStarGift f0;
    public boolean g0;
    public final oc0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public xz4 k0;
    public TLRPC.Document l0;
    public TL_stars.SavedStarGift m0;
    public final af0 n;
    public di2 n0;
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

    public a15(int i, rtb rtbVar, Context context) {
        super(context);
        this.Q = -1.0f;
        this.T = new Rect();
        this.a0 = new tm(this, 0L, 320L, j63.h);
        this.o0 = -1;
        this.v0 = wtb.I.o();
        this.a = i;
        this.b = rtbVar;
        d5f.b(this, 0.04f, 1.5f);
        this.c = new fia(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        x05 x05Var = new x05(frameLayout, rtbVar, true);
        this.e = x05Var;
        frameLayout.setBackground(x05Var);
        addView(frameLayout, sye.e(-1, -1, ds7.D1));
        b15 b15Var = new b15(context);
        this.f = b15Var;
        addView(b15Var, sye.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        af0 af0Var = new af0(context);
        this.E = af0Var;
        af0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = sye.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(af0Var, d);
        hq8 hq8Var = new hq8(3, rtbVar, context);
        this.G = hq8Var;
        hq8Var.setImageReceiver(af0Var.getImageReceiver());
        frameLayout.addView(hq8Var, sye.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        hq8 hq8Var2 = new hq8(4, rtbVar, context);
        this.H = hq8Var2;
        hq8Var2.setImageReceiver(af0Var.getImageReceiver());
        frameLayout.addView(hq8Var2, sye.e(44, 44, 17));
        hq8Var2.setAlpha(0.0f);
        hq8Var2.setScaleX(0.3f);
        hq8Var2.setScaleY(0.3f);
        hq8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i2 = wtb.G6;
        uub.X(textView, i2, rtbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        TextView l = np8.l(frameLayout, textView, sye.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        uub.X(l, i2, rtbVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, sye.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        gd gdVar = new gd((byte) 23, context, (Object) this);
        this.K = gdVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(ol.o());
        textView2.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(gdVar, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        tb tbVar = new tb(context, (byte) 13);
        this.L = tbVar;
        tbVar.setBackgroundColor(-16776961);
        gdVar.addView(tbVar, sye.c(0.0f, 0));
        gdVar.addView(textView2, sye.e(-2, 26, 17));
        tbVar.setBackground(new f15(wtb.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(wtb.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, sye.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new oc0((rtb) null);
        af0 af0Var2 = new af0(context);
        this.n = af0Var2;
        af0Var2.setRoundRadius(ol.M(20.0f));
        af0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = sye.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(af0Var2, d2);
        this.s = sye.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = ig4.k(context, R.drawable.msg_limit_pin);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, sye.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, sye.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, ol.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, sye.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(ol.o());
        textView4.setPadding(ol.M(5.0f), 0, ol.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, sye.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        b15Var.setImportantForAccessibility(2);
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
        this.f.setColor(wtb.v0(i, this.b));
        this.o0 = i;
    }

    public final void a() {
        boolean o = wtb.I.o();
        this.v0 = o;
        int i = this.u0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.t0 == 2 ? -4229632 : -2722014;
        this.L.setBackground(new f15(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(wtb.b0(ol.M(10.0f), i));
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Cj));
        hashSet.add(Integer.valueOf(wtb.Dj));
        hashSet.add(Integer.valueOf(wtb.lk));
        hashSet.add(Integer.valueOf(wtb.nk));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    public void b(xx5 xx5Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        gd gdVar;
        float f5;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f6;
        Canvas canvas2 = canvas;
        af0 af0Var = this.n;
        af0 af0Var2 = this.E;
        x05 x05Var = this.e;
        b15 b15Var = this.f;
        Rect rect = this.T;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        gd gdVar2 = this.K;
        hq8 hq8Var = this.G;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? ol.M(63.0f) * f3 : 0.0f;
        x05Var.setBounds(0, 0, (int) f, (int) f2);
        x05Var.b(canvas2, f3);
        x05Var.getPadding(rect);
        float V1 = ol.V1(f3, ol.M(80.0f), ol.M(120.0f));
        float f7 = f2 - M;
        af0Var2.getImageReceiver().i0((f - V1) / 2.0f, (f7 - V1) / 2.0f, V1, V1);
        af0Var2.getImageReceiver().h(canvas2, null);
        k79 y = af0Var2.getImageReceiver().y();
        if (y != null && y.l0) {
            xx5Var.invalidate();
        }
        if (hq8Var.getVisibility() != 0 || hq8Var.getAlpha() <= 0.0f) {
            f4 = 1.0f;
            gdVar = gdVar2;
            f5 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
        } else {
            canvas2.save();
            canvas2.translate((f - hq8Var.getMeasuredWidth()) / 2.0f, ol.S1(hq8Var.getY(), (f7 - hq8Var.getMeasuredHeight()) / 2.0f, f3));
            f4 = 1.0f;
            gdVar = gdVar2;
            f5 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
            canvas2.saveLayerAlpha(0.0f, 0.0f, hq8Var.getWidth(), hq8Var.getHeight(), (int) (hq8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
            hq8Var.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f5) {
            canvas2.save();
            canvas2.translate(ol.M(2.0f) + rect.left, ol.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (af0Var.getVisibility() == 0 && af0Var.getAlpha() > f5) {
            canvas2.save();
            canvas2.translate(ol.M(2.0f) + rect.left, ol.M(2.0f) + rect.top);
            af0Var.draw(canvas2);
            canvas2.restore();
        }
        if (b15Var.getVisibility() != 0 || b15Var.getAlpha() <= f5) {
            f6 = f4;
        } else {
            canvas2.save();
            canvas2.translate(f - ol.M(f4), ol.M(2.0f));
            f6 = f4;
            float S1 = ol.S1(f6, 1.25f, f3);
            canvas2.scale(S1, S1);
            canvas2.translate(-b15Var.getWidth(), f5);
            b15Var.draw(canvas2);
            canvas2.restore();
        }
        if (tL_starGiftUnique != null) {
            if (this.R == null) {
                this.R = new mqb(tL_starGiftUnique.title, 20.0f, ol.o());
            }
            if (this.S == null) {
                this.S = new mqb(of6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
            }
            mqb mqbVar = this.R;
            mqbVar.p = f - ol.M(8.0f);
            float f8 = f6 - f3;
            mqbVar.c((f - this.R.j()) / 2.0f, ((f2 - ol.M(40.0f)) - (this.R.h() / 2.0f)) + (ol.M(50.0f) * f8), f3, -1, canvas);
            mqb mqbVar2 = this.S;
            mqbVar2.p = f - ol.M(8.0f);
            mqbVar2.c((f - this.S.j()) / 2.0f, (ol.M(50.0f) * f8) + ((f2 - ol.M(19.0f)) - (this.S.h() / 2.0f)), 0.6f * f3, -1, canvas);
            canvas2 = canvas;
        }
        if (gdVar != null && gdVar.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(gdVar.getX(), gdVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, gdVar.getWidth(), gdVar.getHeight(), (int) (gdVar.getAlpha() * (f6 - f3) * 255.0f), 31);
            canvas2 = canvas;
            gdVar.draw(canvas2);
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
            di2 di2Var = new di2(21, null, getContext());
            this.n0 = di2Var;
            di2Var.b(-1, wtb.d6, wtb.k7);
            this.n0.setDrawUnchecked(false);
            this.d.addView(this.n0, sye.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new y05(this, z, (byte) 1)).start();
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
            imageView.animate().translationX(z ? ol.M(6.0f) : 0.0f).translationY(z ? ol.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(j63.h).start();
            return;
        }
        imageView.animate().cancel();
        imageView.setTranslationX(z ? ol.M(6.0f) : 0.0f);
        imageView.setTranslationY(z ? ol.M(6.0f) : 0.0f);
    }

    public final void g(boolean z, boolean z2) {
        if (this.V == z) {
            return;
        }
        this.V = z;
        hq8 hq8Var = this.H;
        if (z2) {
            hq8Var.setVisibility(0);
            hq8Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new y05(this, z, (byte) 0)).start();
        } else {
            hq8Var.setVisibility(z ? 0 : 8);
            hq8Var.setAlpha(z ? 1.0f : 0.0f);
            hq8Var.setScaleX(z ? 1.0f : 0.3f);
            hq8Var.setScaleY(z ? 1.0f : 0.3f);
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

    public xz4 getPremiumTier() {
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
        x3b x3bVar = this.O;
        ColorFilter colorFilter = null;
        if (x3bVar != null) {
            x3bVar.run();
            this.O = null;
        }
        j(starGift.getDocument(), starGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) b3b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        x05 x05Var = this.e;
        x05Var.d(stargiftattributebackdrop);
        x05Var.e((TL_stars.starGiftAttributePattern) b3b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        boolean z8 = starGift.auction;
        int[] iArr = w0;
        rtb rtbVar = this.b;
        if (!z8 || (((z7 = starGift.sold_out) && !this.d0) || (z3 && starGift.availability_resale > 0))) {
            if (!starGift.require_premium || (starGift instanceof TL_stars.TL_starGiftUnique) || (z3 && starGift.availability_resale > 0)) {
                iArr = null;
            }
            x05Var.g(iArr);
        } else if (z7) {
            int i = wtb.Dj;
            int[] iArr2 = {wtb.v0(i, rtbVar), wtb.v0(i, rtbVar)};
            this.s0 = iArr2;
            x05Var.g(iArr2);
        } else {
            x05Var.g(iArr);
        }
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        af0 af0Var = this.E;
        af0Var.setTranslationY(0.0f);
        this.G.setVisibility(8);
        int i2 = starGift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        int i3 = z5 ? 0 : 8;
        TextView textView2 = this.y;
        textView2.setVisibility(i3);
        textView2.setTranslationX(starGift.resale_ton_only ? ol.M(23.0f) : 0.0f);
        textView2.setTranslationY(starGift.resale_ton_only ? ol.M(1.0f) : 0.0f);
        if (z5) {
            StringBuilder sb = new StringBuilder("+");
            int i4 = starGift.craft_chance_permille;
            sb.append((Object) (i4 <= 0 ? "<0.1%" : cc.J0(i4)));
            textView2.setText(sb.toString());
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 49;
        af0Var.setLayoutParams(layoutParams);
        int i5 = this.a;
        af0 af0Var2 = this.n;
        if (!z4) {
            if ((!z3 || starGift.availability_resale <= 0) && starGift.locked_until_date > ConnectionsManager.getInstance(i5).getCurrentTime()) {
                af0Var2.setVisibility(0);
                af0Var2.setLayoutParams(this.s);
                int v0 = wtb.v0(wtb.nk, rtbVar);
                this.r0 = v0;
                af0Var2.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                this.q0 = true;
                af0Var2.setImageResource(R.drawable.mini_gift_lock);
                int i6 = (z5 || z4) ? 0 : 8;
                TextView textView3 = this.M;
                textView3.setVisibility(i6);
                textView3.setTextSize(1, 12.0f);
                tb tbVar = this.L;
                if (!z) {
                    textView3.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
                    textView3.setText(of6.M0(2131749857, null));
                    int v = stargiftattributebackdrop != null ? wtb.v(stargiftattributebackdrop.center_color | (-16777216), wtb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 1090519039;
                    this.t0 = (byte) 0;
                    int M = ol.M(13.0f);
                    int v2 = wtb.v(v, 822083583);
                    int i7 = v;
                    tbVar.setBackground(wtb.i0(M, M, M, M, i7, v2, v2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = ol.M(10.0f);
                    int v3 = wtb.v(i7, 822083583);
                    imageView.setBackground(wtb.i0(M2, M2, M2, M2, i7, v3, v3));
                } else if (z4) {
                    textView3.setPadding(ol.M(8.0f), 0, ol.M(10.0f), 0);
                    int v4 = wtb.v(stargiftattributebackdrop.center_color | (-16777216), wtb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    if (fy7.n(starGift)) {
                        wj wjVar = wj.b;
                        mo2[] mo2VarArr = new mo2[1];
                        b = 0;
                        textView3.setText(e5b.t1(e5b.X0(true, "XTR " + ((Object) e5b.H0(vj.j(starGift.getResellAmount(wjVar).b, wjVar).q(), 1.0f, ',')), 1.2f, mo2VarArr), true));
                        mo2 mo2Var = mo2VarArr[0];
                        if (mo2Var != null) {
                            float M3 = ol.M(0.5f);
                            mo2Var.r = 0.0f;
                            mo2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(e5b.T0("XTR ".concat(of6.E(starGift.getResellStars(), ','))));
                    }
                    this.t0 = b;
                    tbVar.setBackground(new f15(1895825407, v4));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(wtb.b0(ol.M(10.0f), v4));
                    textView2.setBackground(wtb.b0(ol.M(9.0f), v4));
                } else {
                    textView3.setPadding(ol.M(8.0f), 0, ol.M(10.0f), 0);
                    if (z3) {
                        long j2 = starGift.availability_resale;
                        if (j2 > 0) {
                            j = starGift.resell_min_stars;
                            if (j2 > 1 && j < yg7.s1(i5).l4.p.f()) {
                                z6 = true;
                                if (starGift.auction) {
                                    textView = textView3;
                                    if (starGift.availability_resale == 0) {
                                        textView.setText(of6.M0(starGift.sold_out ? 2131750289 : 2131750290, null));
                                        this.t0 = (byte) 1;
                                        this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                        a();
                                        textView2.setBackground(wtb.b0(ol.M(9.0f), stargiftattributebackdrop == null ? wtb.v(stargiftattributebackdrop.center_color | (-16777216), wtb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(of6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(e5b.b1(false, sb2.toString(), 0.71f, null));
                                this.t0 = (byte) 1;
                                this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                a();
                                textView2.setBackground(wtb.b0(ol.M(9.0f), stargiftattributebackdrop == null ? wtb.v(stargiftattributebackdrop.center_color | (-16777216), wtb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (starGift.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(of6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(e5b.b1(false, sb22.toString(), 0.71f, null));
                            this.t0 = (byte) 1;
                            this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                            a();
                            textView2.setBackground(wtb.b0(ol.M(9.0f), stargiftattributebackdrop == null ? wtb.v(stargiftattributebackdrop.center_color | (-16777216), wtb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && starGift.can_upgrade) ? starGift.upgrade_stars : 0L) + starGift.stars;
                    z6 = false;
                    if (starGift.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(of6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(e5b.b1(false, sb222.toString(), 0.71f, null));
                    this.t0 = (byte) 1;
                    this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                    a();
                    textView2.setBackground(wtb.b0(ol.M(9.0f), stargiftattributebackdrop == null ? wtb.v(stargiftattributebackdrop.center_color | (-16777216), wtb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                }
                gd gdVar = this.K;
                ((ViewGroup.MarginLayoutParams) gdVar.getLayoutParams()).topMargin = ol.M(103.0f);
                ((FrameLayout.LayoutParams) gdVar.getLayoutParams()).gravity = 49;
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
        af0Var2.setColorFilter(colorFilter);
        this.q0 = false;
        af0Var2.setVisibility(8);
        if (z5) {
        }
        TextView textView32 = this.M;
        textView32.setVisibility(i6);
        textView32.setTextSize(1, 12.0f);
        tb tbVar2 = this.L;
        if (!z) {
        }
        gd gdVar2 = this.K;
        ((ViewGroup.MarginLayoutParams) gdVar2.getLayoutParams()).topMargin = ol.M(103.0f);
        ((FrameLayout.LayoutParams) gdVar2.getLayoutParams()).gravity = 49;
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
        gd gdVar;
        float f;
        float f2;
        byte b;
        gd gdVar2;
        long j2;
        wj wjVar = wj.b;
        af0 af0Var = this.E;
        x05 x05Var = this.e;
        gd gdVar3 = this.K;
        oc0 oc0Var = this.h;
        ImageView imageView = this.x;
        hq8 hq8Var = this.G;
        af0 af0Var2 = this.n;
        TextView textView = this.M;
        x3b x3bVar = this.O;
        if (x3bVar != null) {
            x3bVar.run();
            this.O = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) b3b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        x05Var.d(stargiftattributebackdrop);
        x05Var.e((TL_stars.starGiftAttributePattern) b3b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        x05Var.g(null);
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        af0Var.setTranslationY(0.0f);
        hq8Var.I = true;
        hq8Var.J = false;
        hq8Var.invalidate();
        hq8Var.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(wtb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        hq8 hq8Var2 = this.H;
        hq8Var2.I = true;
        hq8Var2.J = false;
        hq8Var2.invalidate();
        this.H.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(wtb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        imageView.setVisibility(savedStarGift.gift.resale_ton_only ? 0 : 8);
        FrameLayout frameLayout = this.w;
        if (stargiftattributebackdrop != null) {
            frameLayout.setBackground(wtb.K(ol.M(20.0f), wtb.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            int M = ol.M(20.0f);
            int i = wtb.Fi;
            uub.B(frameLayout, wtb.K(M, wtb.v0(i, this.b)), uub.M(i), this.b);
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 17;
        af0Var.setLayoutParams(layoutParams);
        if (this.m0 == savedStarGift) {
            hq8Var.setVisibility(0);
            hq8Var.animate().alpha(savedStarGift.unsaved ? 1.0f : 0.0f).scaleX(savedStarGift.unsaved ? 1.0f : 0.4f).scaleY(savedStarGift.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(j63.h).withEndAction(new ii4(this, savedStarGift, (byte) 11)).start();
        } else {
            hq8Var.setAlpha(savedStarGift.unsaved ? 1.0f : 0.0f);
            hq8Var.setScaleX(savedStarGift.unsaved ? 1.0f : 0.4f);
            hq8Var.setScaleY(savedStarGift.unsaved ? 1.0f : 0.4f);
            hq8Var.setVisibility(savedStarGift.unsaved ? 0 : 8);
        }
        boolean z3 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        af0Var2.setColorFilter(null);
        this.q0 = false;
        af0Var2.setLayoutParams(this.r);
        if (z3 && savedStarGift.name_hidden) {
            af0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            af0Var2.setVisibility(0);
            po2 a = z4b.a(44, "anonymous");
            int M2 = ol.M(16.0f);
            int M3 = ol.M(16.0f);
            a.e = M2;
            a.f = M3;
            af0Var2.setImageDrawable(a);
        } else {
            j = 0;
            long n = uh3.n(savedStarGift.from_id);
            int i2 = this.a;
            if (n > 0) {
                TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(n));
                if (X1 != null) {
                    af0Var2.setVisibility(0);
                    oc0Var.q(X1);
                    af0Var2.g(X1, oc0Var);
                } else {
                    af0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    af0Var2.setVisibility(0);
                    oc0Var.p(M0);
                    af0Var2.g(M0, oc0Var);
                } else {
                    af0Var2.setVisibility(8);
                }
            }
            if (stargiftattributebackdrop == null) {
                f = 10.0f;
                TL_stars.StarGift starGift = savedStarGift.gift;
                f2 = 8.0f;
                if (starGift.resell_amount != null && (!fy7.n(starGift) || yg7.s1(this.a).l4.w0.f)) {
                    textView.setVisibility(0);
                    FrameLayout.LayoutParams layoutParams2 = this.F;
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                    textView.setPadding(ol.M(8.0f), 0, ol.M(10.0f), 0);
                    textView.setTextSize(1, 12.0f);
                    mo2[] mo2VarArr = new mo2[1];
                    boolean n2 = fy7.n(savedStarGift.gift);
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (n2) {
                        if (starGift2 == null) {
                            gdVar2 = gdVar3;
                            j2 = j;
                        } else {
                            gdVar2 = gdVar3;
                            j2 = starGift2.getResellAmount(wjVar).b;
                        }
                        textView.setText(e5b.t1(e5b.X0(true, "XTR " + ((Object) e5b.H0(vj.j(j2, wjVar).q(), 1.0f, ',')), 1.2f, mo2VarArr), true));
                    } else {
                        gdVar2 = gdVar3;
                        if (starGift2.resale_ton_only && uh3.n(starGift2.owner_id) == xgc.h(this.a).e()) {
                            textView.setText(e5b.t1(e5b.X0(true, "XTR " + ((Object) e5b.H0(savedStarGift.gift.getResellAmount(wjVar).q(), 1.0f, ',')), 1.2f, mo2VarArr), true));
                        } else {
                            textView.setText(e5b.U0("XTR ".concat(of6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, mo2VarArr));
                        }
                    }
                    mo2 mo2Var = mo2VarArr[0];
                    if (mo2Var != null) {
                        float M4 = ol.M(0.5f);
                        mo2Var.r = 0.0f;
                        mo2Var.s = M4;
                    }
                    int v = wtb.v(stargiftattributebackdrop.center_color | (-16777216), wtb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    this.t0 = (byte) 0;
                    this.L.setBackground(new f15(1895825407, v));
                    textView.setTextColor(-1);
                    imageView.setBackground(wtb.b0(ol.M(10.0f), v));
                    imageView.setColorFilter(-1);
                    ((FrameLayout.LayoutParams) gdVar2.getLayoutParams()).gravity = 49;
                    ((ViewGroup.MarginLayoutParams) gdVar2.getLayoutParams()).topMargin = ol.M(79.0f);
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
                gdVar = gdVar3;
            } else {
                gdVar = gdVar3;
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
                this.F.topMargin = ol.M(12.0f);
                this.F.bottomMargin = ol.M(12.0f);
                b = 0;
            }
            if (z3) {
                textView.setPadding(ol.M(f2), b, ol.M(f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift3 = savedStarGift.gift;
                long j3 = starGift3.stars;
                long j4 = savedStarGift.convert_stars;
                if (j4 <= j) {
                    j4 = starGift3.convert_stars;
                }
                b = 0;
                textView.setText(e5b.b1(false, "XTR ".concat(of6.E(Math.max(j3, j4), ',')), 0.66f, null));
            } else {
                textView.setPadding(ol.M(f2), b, ol.M(f2), b);
                wt2.r(12.0f, 1, 2131750009, textView, null);
            }
            if (z3) {
                this.t0 = (byte) 2;
                this.u0 = false;
                a();
            } else {
                this.t0 = b;
                textView.setTextColor(-1);
                this.L.setBackground(new f15(1090519039));
                imageView.setBackground(wtb.b0(ol.M(f), 1090519039));
                imageView.setColorFilter(-1);
            }
            ((FrameLayout.LayoutParams) gdVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) gdVar.getLayoutParams()).topMargin = ol.M(103.0f);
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
        ((FrameLayout.LayoutParams) gdVar.getLayoutParams()).gravity = 49;
        ((ViewGroup.MarginLayoutParams) gdVar.getLayoutParams()).topMargin = ol.M(103.0f);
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
        af0 af0Var = this.E;
        if (document == null) {
            af0Var.b();
            this.l0 = null;
        } else {
            if (this.l0 == document) {
                return;
            }
            this.l0 = document;
            TLRPC.PhotoSize x = pe4.x(document.thumbs, ol.M(100.0f), false, null, false);
            af0Var.k(cr5.b(document), "80_80_nolimit_pcache", cr5.c(x, document), "80_80_nolimit_pcache", mr3.f(document, wtb.a7, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.Q != f) {
            this.Q = f;
            TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uniqueStarGift == null ? null : (TL_stars.starGiftAttributeBackdrop) b3b.i(uniqueStarGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            int i = stargiftattributebackdrop == null ? -11184811 : stargiftattributebackdrop.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            af0 af0Var = this.E;
            af0Var.setColorFilter(colorMatrixColorFilter);
            af0Var.getImageReceiver().v0 = f == 0.0f;
            if (f > 0.0f) {
                af0Var.getImageReceiver().x0();
                k79 y = af0Var.getImageReceiver().y();
                if (y != null) {
                    y.J(0, false, false);
                }
            }
            af0Var.invalidate();
        }
        if (this.P != z) {
            this.P = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? of6.M0(2131742740, null) : "#".concat(of6.E(r2.num, ','));
                b15 b15Var = this.f;
                if (!z2) {
                    b15Var.b(M0, true);
                    return;
                }
                b15Var.getClass();
                b15Var.b = M0;
                b15Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        rtb rtbVar = this.b;
        b15 b15Var = this.f;
        TL_stars.SavedStarGift savedStarGift = this.f0;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
                if (!starGift.limited) {
                    b15Var.setBackdrop(null);
                    b15Var.setVisibility(8);
                    return;
                }
                b15Var.setVisibility(0);
                setRibbonColorKey(wtb.Cj);
                b15Var.setStrokeColor(0);
                this.p0 = false;
                b15Var.setBackdrop(null);
                b15Var.b(of6.a0(null, null, 2131750086, ol.p0(this.f0.gift.availability_total, 0)), true);
                return;
            }
            b15Var.setVisibility(0);
            TL_stars.StarGift starGift2 = this.f0.gift;
            if (starGift2.resell_amount == null || (fy7.n(starGift2) && !yg7.s1(this.a).l4.w0.f)) {
                setRibbonColorKey(wtb.Cj);
                b15Var.setStrokeColor(0);
                this.p0 = false;
                b15Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) b3b.i(this.f0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                b15Var.b("#".concat(of6.E(this.f0.gift.num, ',')), true);
                return;
            }
            int v = wtb.v(wtb.v0(wtb.d6, rtbVar), wtb.p1(0.04f, wtb.v0(wtb.G6, rtbVar)));
            setRibbonColorKey(wtb.lk);
            b15Var.setStrokeColor(v);
            this.p0 = true;
            b15Var.setBackdrop(null);
            b15Var.b(of6.M0(2131750039, null), false);
            return;
        }
        TL_stars.StarGift starGift3 = this.c0;
        if (starGift3 == null) {
            xz4 xz4Var = this.b0;
            if (xz4Var != null) {
                if (xz4Var.b() <= 0) {
                    b15Var.setVisibility(8);
                    b15Var.setBackdrop(null);
                    b15Var.setStrokeColor(0);
                    this.p0 = false;
                    return;
                }
                b15Var.setVisibility(0);
                b15Var.setBackdrop(null);
                this.o0 = -1;
                b15Var.a(-2535425, -8229377);
                b15Var.setStrokeColor(0);
                this.p0 = false;
                String a0 = of6.a0(null, null, 2131749445, Integer.valueOf(this.b0.b()));
                b15Var.b = a0;
                b15Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.h0 || this.j0) {
            b15Var.setVisibility(0);
            setRibbonColorKey(wtb.Cj);
            b15Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) b3b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            b15Var.setStrokeColor(0);
            this.p0 = false;
            b15Var.b("#".concat(of6.E(this.c0.num, ',')), true);
            return;
        }
        if (this.g0 && starGift3.availability_resale > 0) {
            b15Var.setVisibility(0);
            setRibbonColorKey(wtb.lk);
            b15Var.setStrokeColor(0);
            this.p0 = false;
            b15Var.setBackdrop(null);
            b15Var.b(of6.M0(2131749980, null), false);
            return;
        }
        if (this.e0) {
            b15Var.setVisibility(0);
            setRibbonColorKey(wtb.Cj);
            b15Var.setStrokeColor(0);
            this.p0 = false;
            b15Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) b3b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            b15Var.b(of6.a0(null, null, 2131750086, ol.p0(this.c0.availability_issued, 0)), true);
            return;
        }
        boolean z = starGift3.limited;
        if (z && starGift3.availability_remains <= 0) {
            b15Var.setVisibility(0);
            setRibbonColorKey(wtb.Dj);
            b15Var.setStrokeColor(0);
            this.p0 = false;
            b15Var.setBackdrop(null);
            b15Var.b(of6.M0(2131749914, null), true);
            return;
        }
        if (starGift3.auction) {
            b15Var.setVisibility(0);
            b15Var.setBackdrop(null);
            this.o0 = -1;
            b15Var.a(-2650077, -4227818);
            b15Var.setStrokeColor(0);
            this.p0 = false;
            if (this.c0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                b15Var.b(of6.M0(2131750084, null), true);
                return;
            } else {
                b15Var.b(of6.M0(2131750085, null), true);
                return;
            }
        }
        if (starGift3.is_new) {
            b15Var.setVisibility(0);
            setRibbonColorKey(wtb.Cj);
            b15Var.setStrokeColor(0);
            this.p0 = false;
            b15Var.setBackdrop(null);
            b15Var.b(of6.M0(2131750045, null), true);
            return;
        }
        if (starGift3.require_premium) {
            b15Var.setVisibility(0);
            b15Var.setBackdrop(null);
            this.o0 = -1;
            b15Var.a(-2650077, -4227818);
            b15Var.setStrokeColor(0);
            this.p0 = false;
            b15Var.b(of6.M0(2131750083, null), true);
            return;
        }
        if (!z) {
            b15Var.setBackdrop(null);
            b15Var.setStrokeColor(0);
            this.p0 = false;
            b15Var.setVisibility(8);
            return;
        }
        b15Var.setVisibility(0);
        setRibbonColorKey(wtb.Cj);
        b15Var.setStrokeColor(0);
        this.p0 = false;
        b15Var.setBackdrop(null);
        b15Var.b(of6.M0(2131750082, null), true);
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
        b15 b15Var;
        gd gdVar;
        TL_stars.SavedStarGift savedStarGift;
        TL_stars.SavedStarGift savedStarGift2;
        di2 di2Var;
        af0 af0Var;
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
                        b15Var = this.f;
                        if (b15Var != null) {
                        }
                        gdVar = this.K;
                        if (gdVar != null) {
                        }
                        savedStarGift = this.f0;
                        if (savedStarGift != null) {
                        }
                        savedStarGift2 = this.f0;
                        if (savedStarGift2 != null) {
                        }
                        di2Var = this.n0;
                        if (di2Var != null) {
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
                    b15Var = this.f;
                    if (b15Var != null) {
                    }
                    gdVar = this.K;
                    if (gdVar != null) {
                    }
                    savedStarGift = this.f0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.f0;
                    if (savedStarGift2 != null) {
                    }
                    di2Var = this.n0;
                    if (di2Var != null) {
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
                    b15Var = this.f;
                    if (b15Var != null) {
                    }
                    gdVar = this.K;
                    if (gdVar != null) {
                    }
                    savedStarGift = this.f0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.f0;
                    if (savedStarGift2 != null) {
                    }
                    di2Var = this.n0;
                    if (di2Var != null) {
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
                b15Var = this.f;
                if (b15Var != null) {
                }
                gdVar = this.K;
                if (gdVar != null) {
                }
                savedStarGift = this.f0;
                if (savedStarGift != null) {
                }
                savedStarGift2 = this.f0;
                if (savedStarGift2 != null) {
                }
                di2Var = this.n0;
                if (di2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.I;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = of6.M0(2131750143, null);
                }
                sb.append(charSequence);
                textView = this.J;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                b15Var = this.f;
                if (b15Var != null && b15Var.getVisibility() == 0) {
                    text = b15Var.getText();
                    if (!TextUtils.isEmpty(text)) {
                        sb.append(", ");
                        sb.append(text);
                    }
                }
                gdVar = this.K;
                if (gdVar != null && gdVar.getVisibility() == 0 && (textView2 = this.M) != null && textView2.getVisibility() == 0 && !TextUtils.isEmpty(textView2.getText())) {
                    sb.append(", ");
                    sb.append(textView2.getText());
                }
                savedStarGift = this.f0;
                if (savedStarGift != null && savedStarGift.unsaved) {
                    sb.append(", ");
                    sb.append(of6.M0(2131750151, null));
                }
                savedStarGift2 = this.f0;
                if (savedStarGift2 != null && !(savedStarGift2.gift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift2.name_hidden && (af0Var = this.n) != null && af0Var.getVisibility() == 0) {
                    n = uh3.n(this.f0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(n));
                            if (X1 != null) {
                                str = lhc.r(X1);
                            }
                        } else {
                            TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-n));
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
                di2Var = this.n0;
                if (di2Var != null && di2Var.a.q) {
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
            b15Var = this.f;
            if (b15Var != null) {
                text = b15Var.getText();
                if (!TextUtils.isEmpty(text)) {
                }
            }
            gdVar = this.K;
            if (gdVar != null) {
                sb.append(", ");
                sb.append(textView2.getText());
            }
            savedStarGift = this.f0;
            if (savedStarGift != null) {
                sb.append(", ");
                sb.append(of6.M0(2131750151, null));
            }
            savedStarGift2 = this.f0;
            if (savedStarGift2 != null) {
                n = uh3.n(this.f0.from_id);
                if (n != 0) {
                }
            }
            di2Var = this.n0;
            if (di2Var != null) {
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
        b15 b15Var = this.f;
        b15Var.setColor(i);
        b15Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        b15 b15Var = this.f;
        b15Var.setVisibility(0);
        setRibbonColorKey(wtb.Cj);
        b15Var.setStrokeColor(0);
        this.p0 = false;
        b15Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) b3b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        b15Var.b(of6.a0(null, null, 2131750086, ol.p0(i, 0)), true);
    }

    @Override // otb
    public final void updateColors() {
        int v0;
        af0 af0Var;
        int v02;
        try {
            boolean o = wtb.I.o();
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
            b15 b15Var = this.f;
            rtb rtbVar = this.b;
            if (b15Var != null) {
                int i = this.o0;
                if (i >= 0) {
                    d15 d15Var = b15Var.a;
                    ((Paint) d15Var.b).setColor(wtb.v0(i, rtbVar));
                    d15Var.invalidateSelf();
                }
                if (this.p0) {
                    b15Var.setStrokeColor(wtb.v(wtb.v0(wtb.d6, rtbVar), wtb.p1(0.04f, wtb.v0(wtb.G6, rtbVar))));
                }
                b15Var.invalidate();
            }
            if (this.q0 && (af0Var = this.n) != null && (v02 = wtb.v0(wtb.nk, rtbVar)) != this.r0) {
                this.r0 = v02;
                af0Var.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            x05 x05Var = this.e;
            if (x05Var != null) {
                int[] iArr = this.s0;
                if (iArr != null && x05Var.m == iArr && (iArr[0] != (v0 = wtb.v0(wtb.Dj, rtbVar)) || iArr[1] != v0)) {
                    iArr[1] = v0;
                    iArr[0] = v0;
                    x05Var.n = null;
                }
                x05Var.invalidateSelf();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
