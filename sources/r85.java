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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class r85 extends FrameLayout implements hrd {
    public static final int[] A0 = {-2781403, -3635939};
    public final vg0 H;
    public FrameLayout.LayoutParams I;
    public final b29 J;
    public final b29 K;
    public final TextView L;
    public final TextView M;
    public final me N;
    public final wb O;
    public final TextView P;
    public final TextView Q;
    public ohb R;
    public boolean S;
    public float T;
    public eod U;
    public eod V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final krd b;
    public boolean b0;
    public final jva c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final o85 e;
    public final go e0;
    public final s85 f;
    public p75 f0;
    public TL_stars.StarGift g0;
    public final je0 h;
    public boolean h0;
    public boolean i0;
    public TL_stars.SavedStarGift j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final vg0 n;
    public boolean n0;
    public p75 o0;
    public TLRPC.Document p0;
    public TL_stars.SavedStarGift q0;
    public final FrameLayout.LayoutParams r;
    public wk2 r0;
    public final FrameLayout.LayoutParams s;
    public int s0;
    public boolean t0;
    public boolean u0;
    public int v0;
    public final FrameLayout w;
    public int[] w0;
    public final ImageView x;
    public byte x0;
    public final TextView y;
    public boolean y0;
    public boolean z0;

    public r85(int i, krd krdVar, Context context) {
        super(context);
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new go(this, 0L, 320L, d93.h);
        this.s0 = -1;
        this.z0 = ord.I.o();
        this.a = i;
        this.b = krdVar;
        m6h.b(this, 0.04f, 1.5f);
        this.c = new jva(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        o85 o85Var = new o85(krdVar, frameLayout, true);
        this.e = o85Var;
        frameLayout.setBackground(o85Var);
        addView(frameLayout, tzg.e(-1, -1, e38.D1));
        s85 s85Var = new s85(context);
        this.f = s85Var;
        addView(s85Var, tzg.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.H = vg0Var;
        vg0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = tzg.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(vg0Var, d);
        b29 b29Var = new b29(3, krdVar, context);
        this.J = b29Var;
        b29Var.setImageReceiver(vg0Var.getImageReceiver());
        frameLayout.addView(b29Var, tzg.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        b29 b29Var2 = new b29(4, krdVar, context);
        this.K = b29Var2;
        b29Var2.setImageReceiver(vg0Var.getImageReceiver());
        frameLayout.addView(b29Var2, tzg.e(44, 44, 17));
        b29Var2.setAlpha(0.0f);
        b29Var2.setScaleX(0.3f);
        b29Var2.setScaleY(0.3f);
        b29Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i2 = ord.A6;
        qsd.X(textView, i2, krdVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        TextView m = g19.m(frameLayout, textView, tzg.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = m;
        qsd.X(m, i2, krdVar);
        m.setGravity(17);
        m.setTextSize(1, 12.0f);
        frameLayout.addView(m, tzg.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        me meVar = new me((byte) 24, context, (Object) this);
        this.N = meVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(an.o());
        textView2.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(meVar, tzg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 13);
        this.O = wbVar;
        wbVar.setBackgroundColor(-16776961);
        meVar.addView(wbVar, tzg.c(0.0f, 0));
        meVar.addView(textView2, tzg.e(-2, 26, 17));
        wbVar.setBackground(new w85(ord.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(ord.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, tzg.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new je0((krd) null);
        vg0 vg0Var2 = new vg0(context);
        this.n = vg0Var2;
        vg0Var2.setRoundRadius(an.M(20.0f));
        vg0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = tzg.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(vg0Var2, d2);
        this.s = tzg.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView l = kl4.l(context, R.drawable.msg_limit_pin);
        l.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(l, tzg.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, tzg.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, an.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, tzg.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(an.o());
        textView4.setPadding(an.M(5.0f), 0, an.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, tzg.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        s85Var.setImportantForAccessibility(2);
    }

    private TL_stars.TL_starGiftUnique getUniqueStarGift() {
        TL_stars.SavedStarGift savedStarGift = this.j0;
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
        this.f.setColor(ord.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        boolean o = ord.I.o();
        this.z0 = o;
        int i = this.y0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.x0 == 2 ? -4229632 : -2722014;
        this.O.setBackground(new w85(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(ord.Z(an.M(10.0f), i));
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.uj));
        hashSet.add(Integer.valueOf(ord.vj));
        hashSet.add(Integer.valueOf(ord.dk));
        hashSet.add(Integer.valueOf(ord.fk));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(u66 u66Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        me meVar;
        float f5;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f6;
        Canvas canvas2 = canvas;
        vg0 vg0Var = this.n;
        vg0 vg0Var2 = this.H;
        o85 o85Var = this.e;
        s85 s85Var = this.f;
        Rect rect = this.W;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        me meVar2 = this.N;
        b29 b29Var = this.J;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? an.M(63.0f) * f3 : 0.0f;
        o85Var.setBounds(0, 0, (int) f, (int) f2);
        o85Var.z = this.a0 ? f3 : 0.0f;
        o85Var.b(canvas2, f3);
        o85Var.z = 0.0f;
        o85Var.getPadding(rect);
        float Y1 = an.Y1(f3, an.M(80.0f), an.M(120.0f));
        float f7 = f2 - M;
        vg0Var2.getImageReceiver().h0((f - Y1) / 2.0f, (f7 - Y1) / 2.0f, Y1, Y1);
        vg0Var2.getImageReceiver().g(canvas2);
        qj9 x = vg0Var2.getImageReceiver().x();
        if (x != null && x.m0) {
            u66Var.invalidate();
        }
        if (b29Var.getVisibility() != 0) {
            f4 = 1.0f;
            meVar = meVar2;
            f5 = 0.0f;
        } else {
            if (b29Var.getAlpha() > 0.0f) {
                canvas2.save();
                canvas2.translate((f - b29Var.getMeasuredWidth()) / 2.0f, an.V1(b29Var.getY(), (f7 - b29Var.getMeasuredHeight()) / 2.0f, f3));
                f4 = 1.0f;
                meVar = meVar2;
                f5 = 0.0f;
                imageView = imageView2;
                tL_starGiftUnique = uniqueStarGift;
                canvas2.saveLayerAlpha(0.0f, 0.0f, b29Var.getWidth(), b29Var.getHeight(), (int) (b29Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
                b29Var.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
                if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(an.M(2.0f) + rect.left, an.M(2.0f) + rect.top);
                    canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
                    frameLayout.draw(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                }
                if (vg0Var.getVisibility() == 0 && vg0Var.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(an.M(2.0f) + rect.left, an.M(2.0f) + rect.top);
                    vg0Var.draw(canvas2);
                    canvas2.restore();
                }
                if (s85Var.getVisibility() == 0 || s85Var.getAlpha() <= f5) {
                    f6 = f4;
                } else {
                    canvas2.save();
                    canvas2.translate(f - an.M(f4), an.M(2.0f));
                    f6 = f4;
                    float V1 = an.V1(f6, 1.25f, f3);
                    canvas2.scale(V1, V1);
                    canvas2.translate(-s85Var.getWidth(), f5);
                    s85Var.draw(canvas2);
                    canvas2.restore();
                }
                if (tL_starGiftUnique != null) {
                    if (this.U == null) {
                        this.U = new eod(tL_starGiftUnique.title, 20.0f, an.o());
                    }
                    if (this.V == null) {
                        this.V = new eod(qo6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
                    }
                    eod eodVar = this.U;
                    eodVar.p = f - an.M(8.0f);
                    float f8 = f6 - f3;
                    eodVar.c((f - this.U.j()) / 2.0f, ((f2 - an.M(40.0f)) - (this.U.h() / 2.0f)) + (an.M(50.0f) * f8), f3, -1, canvas);
                    eod eodVar2 = this.V;
                    eodVar2.p = f - an.M(8.0f);
                    eodVar2.c((f - this.V.j()) / 2.0f, (an.M(50.0f) * f8) + ((f2 - an.M(19.0f)) - (this.V.h() / 2.0f)), 0.6f * f3, -1, canvas);
                    canvas2 = canvas;
                }
                if (meVar != null && meVar.getVisibility() == 0) {
                    canvas2.save();
                    canvas2.translate(meVar.getX(), meVar.getY());
                    canvas.saveLayerAlpha(0.0f, 0.0f, meVar.getWidth(), meVar.getHeight(), (int) (meVar.getAlpha() * (f6 - f3) * 255.0f), 31);
                    canvas2 = canvas;
                    meVar.draw(canvas2);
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
            f4 = 1.0f;
            meVar = meVar2;
            f5 = 0.0f;
        }
        imageView = imageView2;
        tL_starGiftUnique = uniqueStarGift;
        if (frameLayout.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(an.M(2.0f) + rect.left, an.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (vg0Var.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(an.M(2.0f) + rect.left, an.M(2.0f) + rect.top);
            vg0Var.draw(canvas2);
            canvas2.restore();
        }
        if (s85Var.getVisibility() == 0) {
        }
        f6 = f4;
        if (tL_starGiftUnique != null) {
        }
        if (meVar != null) {
            canvas2.save();
            canvas2.translate(meVar.getX(), meVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, meVar.getWidth(), meVar.getHeight(), (int) (meVar.getAlpha() * (f6 - f3) * 255.0f), 31);
            canvas2 = canvas;
            meVar.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (imageView != null) {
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
        if (this.r0 == null) {
            wk2 wk2Var = new wk2(21, null, getContext());
            this.r0 = wk2Var;
            wk2Var.b(-1, ord.X5, ord.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, tzg.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.r0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        TL_stars.SavedStarGift savedStarGift;
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
        FrameLayout frameLayout = this.w;
        if (z2) {
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new p85(this, z, (byte) 1)).start();
        } else {
            frameLayout.setVisibility(z ? 0 : 8);
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setScaleX(z ? 1.0f : 0.3f);
            frameLayout.setScaleY(z ? 1.0f : 0.3f);
        }
        g((this.b0 || !this.d0 || this.m0 || (savedStarGift = this.j0) == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) ? false : true, z2);
        l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        float e = this.e0.e(this.d0);
        if (e > 0.0f) {
            this.c.a(canvas, e);
        }
        canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(boolean z, boolean z2) {
        TL_stars.SavedStarGift savedStarGift;
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (!z2) {
            this.e0.a(z);
        }
        invalidate();
        g((this.b0 || !z || this.m0 || (savedStarGift = this.j0) == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) ? false : true, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.e.f(z, z2);
        ImageView imageView = this.x;
        if (z2) {
            imageView.animate().translationX(z ? an.M(6.0f) : 0.0f).translationY(z ? an.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(d93.h).start();
            return;
        }
        imageView.animate().cancel();
        imageView.setTranslationX(z ? an.M(6.0f) : 0.0f);
        imageView.setTranslationY(z ? an.M(6.0f) : 0.0f);
    }

    public final void g(boolean z, boolean z2) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        b29 b29Var = this.K;
        if (z2) {
            b29Var.setVisibility(0);
            b29Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new p85(this, z, (byte) 0)).start();
        } else {
            b29Var.setVisibility(z ? 0 : 8);
            b29Var.setAlpha(z ? 1.0f : 0.0f);
            b29Var.setScaleX(z ? 1.0f : 0.3f);
            b29Var.setScaleY(z ? 1.0f : 0.3f);
        }
    }

    public TL_stars.StarGift getGift() {
        return this.g0;
    }

    public long getGiftId() {
        TL_stars.StarGift starGift = this.g0;
        if (starGift != null) {
            return starGift.id;
        }
        return 0L;
    }

    public p75 getPremiumTier() {
        return this.f0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.j0;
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
        ohb ohbVar = this.R;
        ColorFilter colorFilter = null;
        if (ohbVar != null) {
            ohbVar.run();
            this.R = null;
        }
        j(starGift.getDocument(), starGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) sgb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        o85 o85Var = this.e;
        o85Var.d(stargiftattributebackdrop);
        o85Var.e((TL_stars.starGiftAttributePattern) sgb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        boolean z8 = starGift.auction;
        int[] iArr = A0;
        krd krdVar = this.b;
        if (!z8 || (((z7 = starGift.sold_out) && !this.h0) || (z3 && starGift.availability_resale > 0))) {
            if (!starGift.require_premium || (starGift instanceof TL_stars.TL_starGiftUnique) || (z3 && starGift.availability_resale > 0)) {
                iArr = null;
            }
            o85Var.g(iArr);
        } else if (z7) {
            int i = ord.vj;
            int[] iArr2 = {ord.u0(i, krdVar), ord.u0(i, krdVar)};
            this.w0 = iArr2;
            o85Var.g(iArr2);
        } else {
            o85Var.g(iArr);
        }
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        vg0 vg0Var = this.H;
        vg0Var.setTranslationY(0.0f);
        this.J.setVisibility(8);
        int i2 = starGift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        int i3 = z5 ? 0 : 8;
        TextView textView2 = this.y;
        textView2.setVisibility(i3);
        textView2.setTranslationX(starGift.resale_ton_only ? an.M(23.0f) : 0.0f);
        textView2.setTranslationY(starGift.resale_ton_only ? an.M(1.0f) : 0.0f);
        if (z5) {
            StringBuilder sb = new StringBuilder("+");
            int i4 = starGift.craft_chance_permille;
            sb.append((Object) (i4 <= 0 ? "<0.1%" : fc.R0(i4)));
            textView2.setText(sb.toString());
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 49;
        vg0Var.setLayoutParams(layoutParams);
        int i5 = this.a;
        vg0 vg0Var2 = this.n;
        if (!z4) {
            if ((!z3 || starGift.availability_resale <= 0) && starGift.locked_until_date > ConnectionsManager.getInstance(i5).getCurrentTime()) {
                vg0Var2.setVisibility(0);
                vg0Var2.setLayoutParams(this.s);
                int u0 = ord.u0(ord.fk, krdVar);
                this.v0 = u0;
                vg0Var2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                this.u0 = true;
                vg0Var2.setImageResource(R.drawable.mini_gift_lock);
                int i6 = (z5 || z4) ? 0 : 8;
                TextView textView3 = this.P;
                textView3.setVisibility(i6);
                textView3.setTextSize(1, 12.0f);
                wb wbVar = this.O;
                if (!z) {
                    textView3.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
                    textView3.setText(qo6.M0(2131749785, null));
                    int s = stargiftattributebackdrop != null ? ord.s(stargiftattributebackdrop.center_color | (-16777216), ord.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 1090519039;
                    this.x0 = (byte) 0;
                    int M = an.M(13.0f);
                    int s2 = ord.s(s, 822083583);
                    int i7 = s;
                    wbVar.setBackground(ord.h0(M, M, M, M, i7, s2, s2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = an.M(10.0f);
                    int s3 = ord.s(i7, 822083583);
                    imageView.setBackground(ord.h0(M2, M2, M2, M2, i7, s3, s3));
                } else if (z4) {
                    textView3.setPadding(an.M(8.0f), 0, an.M(10.0f), 0);
                    int s4 = ord.s(stargiftattributebackdrop.center_color | (-16777216), ord.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    if (u98.p(starGift)) {
                        il ilVar = il.b;
                        hr2[] hr2VarArr = new hr2[1];
                        b = 0;
                        textView3.setText(wib.B1(wib.f1(true, "XTR " + ((Object) wib.P0(hl.j(starGift.getResellAmount(ilVar).b, ilVar).q(), 1.0f, ',')), 1.2f, hr2VarArr), true));
                        hr2 hr2Var = hr2VarArr[0];
                        if (hr2Var != null) {
                            float M3 = an.M(0.5f);
                            hr2Var.r = 0.0f;
                            hr2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(wib.b1("XTR ".concat(qo6.E(starGift.getResellStars(), ','))));
                    }
                    this.x0 = b;
                    wbVar.setBackground(new w85(1895825407, s4, z5));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(ord.Z(an.M(10.0f), s4));
                    textView2.setBackground(ord.Z(an.M(9.0f), s4));
                } else {
                    textView3.setPadding(an.M(8.0f), 0, an.M(10.0f), 0);
                    if (z3) {
                        long j2 = starGift.availability_resale;
                        if (j2 > 0) {
                            j = starGift.resell_min_stars;
                            if (j2 > 1 && j < kq7.w1(i5).r4.p.f()) {
                                z6 = true;
                                if (starGift.auction) {
                                    textView = textView3;
                                    if (starGift.availability_resale == 0) {
                                        textView.setText(qo6.M0(starGift.sold_out ? 2131750216 : 2131750217, null));
                                        this.x0 = (byte) 1;
                                        this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                        a();
                                        textView2.setBackground(ord.Z(an.M(9.0f), stargiftattributebackdrop == null ? ord.s(stargiftattributebackdrop.center_color | (-16777216), ord.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(qo6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(wib.j1(false, sb2.toString(), 0.71f, null));
                                this.x0 = (byte) 1;
                                this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                a();
                                textView2.setBackground(ord.Z(an.M(9.0f), stargiftattributebackdrop == null ? ord.s(stargiftattributebackdrop.center_color | (-16777216), ord.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (starGift.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(qo6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(wib.j1(false, sb22.toString(), 0.71f, null));
                            this.x0 = (byte) 1;
                            this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                            a();
                            textView2.setBackground(ord.Z(an.M(9.0f), stargiftattributebackdrop == null ? ord.s(stargiftattributebackdrop.center_color | (-16777216), ord.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && starGift.can_upgrade) ? starGift.upgrade_stars : 0L) + starGift.stars;
                    z6 = false;
                    if (starGift.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(qo6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(wib.j1(false, sb222.toString(), 0.71f, null));
                    this.x0 = (byte) 1;
                    this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                    a();
                    textView2.setBackground(ord.Z(an.M(9.0f), stargiftattributebackdrop == null ? ord.s(stargiftattributebackdrop.center_color | (-16777216), ord.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                }
                me meVar = this.N;
                ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = an.M(103.0f);
                ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
                this.Q.setVisibility(8);
                this.o0 = null;
                this.f0 = null;
                this.g0 = starGift;
                this.i0 = z;
                this.j0 = null;
                this.k0 = z3;
                this.l0 = z4;
                this.m0 = false;
                this.n0 = z5;
                this.U = null;
                this.V = null;
                d(false, false);
                l();
            }
            colorFilter = null;
        }
        vg0Var2.setColorFilter(colorFilter);
        this.u0 = false;
        vg0Var2.setVisibility(8);
        if (z5) {
        }
        TextView textView32 = this.P;
        textView32.setVisibility(i6);
        textView32.setTextSize(1, 12.0f);
        wb wbVar2 = this.O;
        if (!z) {
        }
        me meVar2 = this.N;
        ((ViewGroup.MarginLayoutParams) meVar2.getLayoutParams()).topMargin = an.M(103.0f);
        ((FrameLayout.LayoutParams) meVar2.getLayoutParams()).gravity = 49;
        this.Q.setVisibility(8);
        this.o0 = null;
        this.f0 = null;
        this.g0 = starGift;
        this.i0 = z;
        this.j0 = null;
        this.k0 = z3;
        this.l0 = z4;
        this.m0 = false;
        this.n0 = z5;
        this.U = null;
        this.V = null;
        d(false, false);
        l();
    }

    public final boolean i(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
        int i;
        byte b;
        byte b2;
        ohb ohbVar = this.R;
        if (ohbVar != null) {
            ohbVar.run();
            this.R = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) sgb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        o85 o85Var = this.e;
        o85Var.d(stargiftattributebackdrop);
        o85Var.e((TL_stars.starGiftAttributePattern) sgb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        o85Var.g(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        vg0 vg0Var = this.H;
        vg0Var.setTranslationY(0.0f);
        b29 b29Var = this.J;
        b29Var.L = true;
        b29Var.M = false;
        b29Var.invalidate();
        b29Var.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(ord.q1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        b29 b29Var2 = this.K;
        b29Var2.L = true;
        b29Var2.M = false;
        b29Var2.invalidate();
        b29Var2.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(ord.q1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        int i2 = savedStarGift.gift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        FrameLayout frameLayout = this.w;
        if (stargiftattributebackdrop != null) {
            i = -16777216;
            frameLayout.setBackground(ord.I(an.M(20.0f), ord.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            i = -16777216;
            int M = an.M(20.0f);
            int i3 = ord.xi;
            krd krdVar = this.b;
            qsd.B(frameLayout, ord.I(M, ord.u0(i3, krdVar)), qsd.M(i3), krdVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        vg0Var.setLayoutParams(layoutParams);
        if (this.q0 == savedStarGift) {
            b29Var.setVisibility(0);
            b29Var.animate().alpha(savedStarGift.unsaved ? 1.0f : 0.0f).scaleX(savedStarGift.unsaved ? 1.0f : 0.4f).scaleY(savedStarGift.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(d93.h).withEndAction(new en4(this, savedStarGift, (byte) 24)).start();
        } else {
            b29Var.setAlpha(savedStarGift.unsaved ? 1.0f : 0.0f);
            b29Var.setScaleX(savedStarGift.unsaved ? 1.0f : 0.4f);
            b29Var.setScaleY(savedStarGift.unsaved ? 1.0f : 0.4f);
            b29Var.setVisibility(savedStarGift.unsaved ? 0 : 8);
        }
        boolean z3 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        vg0 vg0Var2 = this.n;
        vg0Var2.setColorFilter(null);
        this.u0 = false;
        vg0Var2.setLayoutParams(this.r);
        int i4 = this.a;
        if (z3 && savedStarGift.name_hidden) {
            vg0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            vg0Var2.setVisibility(0);
            kr2 a = qib.a(44, "anonymous");
            int M2 = an.M(16.0f);
            int M3 = an.M(16.0f);
            a.e = M2;
            a.f = M3;
            vg0Var2.setImageDrawable(a);
        } else {
            long n = dm3.n(savedStarGift.from_id);
            je0 je0Var = this.h;
            if (n > 0) {
                TLRPC.User b22 = kq7.w1(i4).b2(Long.valueOf(n));
                if (b22 != null) {
                    vg0Var2.setVisibility(0);
                    je0Var.q(b22);
                    vg0Var2.g(b22, je0Var);
                } else {
                    vg0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat O0 = kq7.w1(i4).O0(Long.valueOf(-n));
                if (O0 != null) {
                    vg0Var2.setVisibility(0);
                    je0Var.p(O0);
                    vg0Var2.g(O0, je0Var);
                } else {
                    vg0Var2.setVisibility(8);
                }
            }
        }
        wb wbVar = this.O;
        me meVar = this.N;
        TextView textView = this.P;
        if (stargiftattributebackdrop == null || savedStarGift.gift.resell_amount == null) {
            if (z) {
                textView.setVisibility(8);
                this.I.topMargin = an.M(12.0f);
                this.I.bottomMargin = an.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams2 = this.I;
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = 0;
            }
            if (z3) {
                textView.setPadding(an.M(8.0f), b, an.M(8.0f), b);
                sw2.q(12.0f, 1, 2131749936, textView, null);
                b2 = b;
            } else {
                textView.setPadding(an.M(8.0f), b, an.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift = savedStarGift.gift;
                long j = starGift.stars;
                long j2 = savedStarGift.convert_stars;
                if (j2 <= 0) {
                    j2 = starGift.convert_stars;
                }
                String concat = "XTR ".concat(qo6.E(Math.max(j, j2), ','));
                b2 = 0;
                textView.setText(wib.j1(false, concat, 0.66f, null));
            }
            if (z3) {
                this.x0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new w85(1090519039));
                imageView.setBackground(ord.Z(an.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.x0 = (byte) 2;
                this.y0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = an.M(103.0f);
        } else {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams3 = this.I;
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
            textView.setPadding(an.M(8.0f), 0, an.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            hr2[] hr2VarArr = new hr2[1];
            boolean p = u98.p(savedStarGift.gift);
            TL_stars.StarGift starGift2 = savedStarGift.gift;
            il ilVar = il.b;
            if (p) {
                textView.setText(wib.B1(wib.f1(true, "XTR " + ((Object) wib.P0(hl.j(starGift2 == null ? 0L : starGift2.getResellAmount(ilVar).b, ilVar).q(), 1.0f, ',')), 1.2f, hr2VarArr), true));
            } else if (starGift2.resale_ton_only && dm3.n(starGift2.owner_id) == mfe.h(i4).e()) {
                textView.setText(wib.B1(wib.f1(true, "XTR " + ((Object) wib.P0(savedStarGift.gift.getResellAmount(ilVar).q(), 1.0f, ',')), 1.2f, hr2VarArr), true));
            } else {
                textView.setText(wib.c1("XTR ".concat(qo6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, hr2VarArr));
            }
            hr2 hr2Var = hr2VarArr[0];
            if (hr2Var != null) {
                float M4 = an.M(0.5f);
                hr2Var.r = 0.0f;
                hr2Var.s = M4;
            }
            int s = ord.s(stargiftattributebackdrop.center_color | i, ord.q1(0.55f, stargiftattributebackdrop.pattern_color | i));
            this.x0 = (byte) 0;
            wbVar.setBackground(new w85(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(ord.Z(an.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = an.M(79.0f);
        }
        this.Q.setVisibility(8);
        this.q0 = savedStarGift;
        this.o0 = null;
        TL_stars.SavedStarGift savedStarGift2 = this.j0;
        this.f0 = null;
        this.g0 = null;
        this.i0 = false;
        this.j0 = savedStarGift;
        this.k0 = false;
        this.l0 = false;
        this.m0 = z2;
        this.U = null;
        this.V = null;
        d(savedStarGift.pinned_to_top && (!z3 || savedStarGift.name_hidden), savedStarGift2 == savedStarGift);
        l();
        return savedStarGift2 == savedStarGift;
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        vg0 vg0Var = this.H;
        if (document == null) {
            vg0Var.c();
            this.p0 = null;
        } else {
            if (this.p0 == document) {
                return;
            }
            this.p0 = document;
            TLRPC.PhotoSize y = hk4.y(document.thumbs, an.M(100.0f), false, null, false);
            vg0Var.k(oz5.b(document), "80_80_nolimit_pcache", oz5.c(y, document), "80_80_nolimit_pcache", bw3.f(document, ord.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.T != f) {
            this.T = f;
            TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uniqueStarGift == null ? null : (TL_stars.starGiftAttributeBackdrop) sgb.i(uniqueStarGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            int i = stargiftattributebackdrop == null ? -11184811 : stargiftattributebackdrop.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            vg0 vg0Var = this.H;
            vg0Var.setColorFilter(colorMatrixColorFilter);
            vg0Var.getImageReceiver().y0 = f == 0.0f;
            if (f > 0.0f) {
                vg0Var.getImageReceiver().w0();
                qj9 x = vg0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            vg0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? qo6.M0(2131742546, null) : "#".concat(qo6.E(r2.num, ','));
                s85 s85Var = this.f;
                if (!z2) {
                    s85Var.b(M0, true);
                    return;
                }
                s85Var.getClass();
                s85Var.b = M0;
                s85Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        TL_stars.SavedStarGift savedStarGift = this.j0;
        s85 s85Var = this.f;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
                if (!starGift.limited) {
                    s85Var.setBackdrop(null);
                    s85Var.setVisibility(8);
                    return;
                }
                s85Var.setVisibility(0);
                setRibbonColorKey(ord.uj);
                s85Var.setStrokeColor(0);
                this.t0 = false;
                s85Var.setBackdrop(null);
                s85Var.b(qo6.a0(null, null, 2131750013, an.p0(this.j0.gift.availability_total, 0)), true);
                return;
            }
            s85Var.setVisibility(0);
            if (this.j0.gift.resell_amount == null) {
                setRibbonColorKey(ord.uj);
                s85Var.setStrokeColor(0);
                this.t0 = false;
                s85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) sgb.i(this.j0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                s85Var.b("#".concat(qo6.E(this.j0.gift.num, ',')), true);
                return;
            }
            int i = ord.X5;
            krd krdVar = this.b;
            int s = ord.s(ord.u0(i, krdVar), ord.q1(0.04f, ord.u0(ord.A6, krdVar)));
            setRibbonColorKey(ord.dk);
            s85Var.setStrokeColor(s);
            this.t0 = true;
            s85Var.setBackdrop(null);
            s85Var.b(qo6.M0(2131749966, null), false);
            return;
        }
        TL_stars.StarGift starGift2 = this.g0;
        if (starGift2 == null) {
            p75 p75Var = this.f0;
            if (p75Var != null) {
                if (p75Var.b() <= 0) {
                    s85Var.setVisibility(8);
                    s85Var.setBackdrop(null);
                    s85Var.setStrokeColor(0);
                    this.t0 = false;
                    return;
                }
                s85Var.setVisibility(0);
                s85Var.setBackdrop(null);
                this.s0 = -1;
                s85Var.a(-2535425, -8229377);
                s85Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = qo6.a0(null, null, 2131749353, Integer.valueOf(this.f0.b()));
                s85Var.b = a0;
                s85Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.l0 || this.n0) {
            s85Var.setVisibility(0);
            setRibbonColorKey(ord.uj);
            s85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) sgb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            s85Var.setStrokeColor(0);
            this.t0 = false;
            s85Var.b("#".concat(qo6.E(this.g0.num, ',')), true);
            return;
        }
        if (this.k0 && starGift2.availability_resale > 0) {
            s85Var.setVisibility(0);
            setRibbonColorKey(ord.dk);
            s85Var.setStrokeColor(0);
            this.t0 = false;
            s85Var.setBackdrop(null);
            s85Var.b(qo6.M0(2131749907, null), false);
            return;
        }
        if (this.i0) {
            s85Var.setVisibility(0);
            setRibbonColorKey(ord.uj);
            s85Var.setStrokeColor(0);
            this.t0 = false;
            s85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) sgb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            s85Var.b(qo6.a0(null, null, 2131750013, an.p0(this.g0.availability_issued, 0)), true);
            return;
        }
        boolean z = starGift2.limited;
        if (z && starGift2.availability_remains <= 0) {
            s85Var.setVisibility(0);
            setRibbonColorKey(ord.vj);
            s85Var.setStrokeColor(0);
            this.t0 = false;
            s85Var.setBackdrop(null);
            s85Var.b(qo6.M0(2131749842, null), true);
            return;
        }
        if (starGift2.auction) {
            s85Var.setVisibility(0);
            s85Var.setBackdrop(null);
            this.s0 = -1;
            s85Var.a(-2650077, -4227818);
            s85Var.setStrokeColor(0);
            this.t0 = false;
            if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                s85Var.b(qo6.M0(2131750011, null), true);
                return;
            } else {
                s85Var.b(qo6.M0(2131750012, null), true);
                return;
            }
        }
        if (starGift2.is_new) {
            s85Var.setVisibility(0);
            setRibbonColorKey(ord.uj);
            s85Var.setStrokeColor(0);
            this.t0 = false;
            s85Var.setBackdrop(null);
            s85Var.b(qo6.M0(2131749972, null), true);
            return;
        }
        if (starGift2.require_premium) {
            s85Var.setVisibility(0);
            s85Var.setBackdrop(null);
            this.s0 = -1;
            s85Var.a(-2650077, -4227818);
            s85Var.setStrokeColor(0);
            this.t0 = false;
            s85Var.b(qo6.M0(2131750010, null), true);
            return;
        }
        if (!z) {
            s85Var.setBackdrop(null);
            s85Var.setStrokeColor(0);
            this.t0 = false;
            s85Var.setVisibility(8);
            return;
        }
        s85Var.setVisibility(0);
        setRibbonColorKey(ord.uj);
        s85Var.setStrokeColor(0);
        this.t0 = false;
        s85Var.setBackdrop(null);
        s85Var.b(qo6.M0(2131750009, null), true);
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
        s85 s85Var;
        me meVar;
        TL_stars.SavedStarGift savedStarGift;
        TL_stars.SavedStarGift savedStarGift2;
        wk2 wk2Var;
        vg0 vg0Var;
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
            if (this.f0 == null) {
                TL_stars.SavedStarGift savedStarGift3 = this.j0;
                if (savedStarGift3 != null && (starGift = savedStarGift3.gift) != null) {
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.title)) {
                        charSequence = this.j0.gift.title;
                        if (TextUtils.isEmpty(charSequence)) {
                        }
                        sb.append(charSequence);
                        textView = this.M;
                        if (textView != null) {
                        }
                        s85Var = this.f;
                        if (s85Var != null) {
                        }
                        meVar = this.N;
                        if (meVar != null) {
                        }
                        savedStarGift = this.j0;
                        if (savedStarGift != null) {
                        }
                        savedStarGift2 = this.j0;
                        if (savedStarGift2 != null) {
                        }
                        wk2Var = this.r0;
                        if (wk2Var != null) {
                        }
                        accessibilityNodeInfo.setContentDescription(sb.toString());
                    }
                    charSequence = null;
                    if (TextUtils.isEmpty(charSequence)) {
                    }
                    sb.append(charSequence);
                    textView = this.M;
                    if (textView != null) {
                    }
                    s85Var = this.f;
                    if (s85Var != null) {
                    }
                    meVar = this.N;
                    if (meVar != null) {
                    }
                    savedStarGift = this.j0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.j0;
                    if (savedStarGift2 != null) {
                    }
                    wk2Var = this.r0;
                    if (wk2Var != null) {
                    }
                    accessibilityNodeInfo.setContentDescription(sb.toString());
                }
                TL_stars.StarGift starGift2 = this.g0;
                if (starGift2 != null && (starGift2 instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift2.title)) {
                    charSequence = this.g0.title;
                    if (TextUtils.isEmpty(charSequence)) {
                    }
                    sb.append(charSequence);
                    textView = this.M;
                    if (textView != null) {
                    }
                    s85Var = this.f;
                    if (s85Var != null) {
                    }
                    meVar = this.N;
                    if (meVar != null) {
                    }
                    savedStarGift = this.j0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.j0;
                    if (savedStarGift2 != null) {
                    }
                    wk2Var = this.r0;
                    if (wk2Var != null) {
                    }
                    accessibilityNodeInfo.setContentDescription(sb.toString());
                }
                charSequence = null;
                if (TextUtils.isEmpty(charSequence)) {
                }
                sb.append(charSequence);
                textView = this.M;
                if (textView != null) {
                }
                s85Var = this.f;
                if (s85Var != null) {
                }
                meVar = this.N;
                if (meVar != null) {
                }
                savedStarGift = this.j0;
                if (savedStarGift != null) {
                }
                savedStarGift2 = this.j0;
                if (savedStarGift2 != null) {
                }
                wk2Var = this.r0;
                if (wk2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.L;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = qo6.M0(2131750070, null);
                }
                sb.append(charSequence);
                textView = this.M;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                s85Var = this.f;
                if (s85Var != null && s85Var.getVisibility() == 0) {
                    text = s85Var.getText();
                    if (!TextUtils.isEmpty(text)) {
                        sb.append(", ");
                        sb.append(text);
                    }
                }
                meVar = this.N;
                if (meVar != null && meVar.getVisibility() == 0 && (textView2 = this.P) != null && textView2.getVisibility() == 0 && !TextUtils.isEmpty(textView2.getText())) {
                    sb.append(", ");
                    sb.append(textView2.getText());
                }
                savedStarGift = this.j0;
                if (savedStarGift != null && savedStarGift.unsaved) {
                    sb.append(", ");
                    sb.append(qo6.M0(2131750078, null));
                }
                savedStarGift2 = this.j0;
                if (savedStarGift2 != null && !(savedStarGift2.gift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift2.name_hidden && (vg0Var = this.n) != null && vg0Var.getVisibility() == 0) {
                    n = dm3.n(this.j0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(n));
                            if (b2 != null) {
                                str = zfe.r(b2);
                            }
                        } else {
                            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-n));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        if (!TextUtils.isEmpty(str)) {
                            sb.append(", ");
                            sb.append((CharSequence) str);
                        }
                    }
                }
                wk2Var = this.r0;
                if (wk2Var != null && wk2Var.a.q) {
                    accessibilityNodeInfo.setCheckable(true);
                    accessibilityNodeInfo.setChecked(true);
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            charSequence = null;
            if (TextUtils.isEmpty(charSequence)) {
            }
            sb.append(charSequence);
            textView = this.M;
            if (textView != null) {
                sb.append(", ");
                sb.append(textView.getText());
            }
            s85Var = this.f;
            if (s85Var != null) {
                text = s85Var.getText();
                if (!TextUtils.isEmpty(text)) {
                }
            }
            meVar = this.N;
            if (meVar != null) {
                sb.append(", ");
                sb.append(textView2.getText());
            }
            savedStarGift = this.j0;
            if (savedStarGift != null) {
                sb.append(", ");
                sb.append(qo6.M0(2131750078, null));
            }
            savedStarGift2 = this.j0;
            if (savedStarGift2 != null) {
                n = dm3.n(this.j0.from_id);
                if (n != 0) {
                }
            }
            wk2Var = this.r0;
            if (wk2Var != null) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(true);
            }
            accessibilityNodeInfo.setContentDescription(sb.toString());
        } catch (Exception unused) {
        }
    }

    public void setImageLayer(int i) {
        this.H.setLayerNum(i);
    }

    public void setImageSize(int i) {
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.width = i;
        layoutParams.height = i;
    }

    public void setLiftedOnGlass(boolean z) {
        this.a0 = z;
    }

    public void setRibbonColor(int i) {
        this.s0 = -1;
        s85 s85Var = this.f;
        s85Var.setColor(i);
        s85Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        s85 s85Var = this.f;
        s85Var.setVisibility(0);
        setRibbonColorKey(ord.uj);
        s85Var.setStrokeColor(0);
        this.t0 = false;
        s85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) sgb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        s85Var.b(qo6.a0(null, null, 2131750013, an.p0(i, 0)), true);
    }

    @Override // hrd
    public final void updateColors() {
        int u0;
        vg0 vg0Var;
        int u02;
        try {
            boolean o = ord.I.o();
            if (o != this.z0) {
                this.z0 = o;
                if (this.x0 != 0 && this.O != null && this.P != null && this.x != null) {
                    a();
                }
                TextView textView = this.Q;
                if (textView != null) {
                    textView.setTextColor(o ? -1333971 : -2722014);
                }
            }
            s85 s85Var = this.f;
            krd krdVar = this.b;
            if (s85Var != null) {
                int i = this.s0;
                if (i >= 0) {
                    u85 u85Var = s85Var.a;
                    ((Paint) u85Var.b).setColor(ord.u0(i, krdVar));
                    u85Var.invalidateSelf();
                }
                if (this.t0) {
                    s85Var.setStrokeColor(ord.s(ord.u0(ord.X5, krdVar), ord.q1(0.04f, ord.u0(ord.A6, krdVar))));
                }
                s85Var.invalidate();
            }
            if (this.u0 && (vg0Var = this.n) != null && (u02 = ord.u0(ord.fk, krdVar)) != this.v0) {
                this.v0 = u02;
                vg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            o85 o85Var = this.e;
            if (o85Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && o85Var.m == iArr && (iArr[0] != (u0 = ord.u0(ord.vj, krdVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    o85Var.n = null;
                }
                o85Var.invalidateSelf();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
