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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class q85 extends FrameLayout implements ypd {
    public static final int[] A0 = {-2781403, -3635939};
    public final vg0 H;
    public FrameLayout.LayoutParams I;
    public final b19 J;
    public final b19 K;
    public final TextView L;
    public final TextView M;
    public final me N;
    public final wb O;
    public final TextView P;
    public final TextView Q;
    public pgb R;
    public boolean S;
    public float T;
    public vmd U;
    public vmd V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final bqd b;
    public boolean b0;
    public final jua c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final n85 e;
    public final go e0;
    public final r85 f;
    public o75 f0;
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
    public o75 o0;
    public TLRPC.Document p0;
    public TL_stars.SavedStarGift q0;
    public final FrameLayout.LayoutParams r;
    public vk2 r0;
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

    public q85(int i, bqd bqdVar, Context context) {
        super(context);
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new go(this, 0L, 320L, c93.h);
        this.s0 = -1;
        this.z0 = fqd.I.o();
        this.a = i;
        this.b = bqdVar;
        y4h.b(this, 0.04f, 1.5f);
        this.c = new jua(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        n85 n85Var = new n85(bqdVar, frameLayout, true);
        this.e = n85Var;
        frameLayout.setBackground(n85Var);
        addView(frameLayout, hyg.e(-1, -1, q28.D1));
        r85 r85Var = new r85(context);
        this.f = r85Var;
        addView(r85Var, hyg.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.H = vg0Var;
        vg0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = hyg.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(vg0Var, d);
        b19 b19Var = new b19(3, bqdVar, context);
        this.J = b19Var;
        b19Var.setImageReceiver(vg0Var.getImageReceiver());
        frameLayout.addView(b19Var, hyg.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        b19 b19Var2 = new b19(4, bqdVar, context);
        this.K = b19Var2;
        b19Var2.setImageReceiver(vg0Var.getImageReceiver());
        frameLayout.addView(b19Var2, hyg.e(44, 44, 17));
        b19Var2.setAlpha(0.0f);
        b19Var2.setScaleX(0.3f);
        b19Var2.setScaleY(0.3f);
        b19Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i2 = fqd.A6;
        hrd.X(textView, i2, bqdVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        TextView m = g09.m(frameLayout, textView, hyg.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = m;
        hrd.X(m, i2, bqdVar);
        m.setGravity(17);
        m.setTextSize(1, 12.0f);
        frameLayout.addView(m, hyg.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        me meVar = new me((byte) 24, context, (Object) this);
        this.N = meVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(an.o());
        textView2.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(meVar, hyg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 13);
        this.O = wbVar;
        wbVar.setBackgroundColor(-16776961);
        meVar.addView(wbVar, hyg.c(0.0f, 0));
        meVar.addView(textView2, hyg.e(-2, 26, 17));
        wbVar.setBackground(new v85(fqd.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(fqd.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, hyg.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new je0((bqd) null);
        vg0 vg0Var2 = new vg0(context);
        this.n = vg0Var2;
        vg0Var2.setRoundRadius(an.M(20.0f));
        vg0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = hyg.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(vg0Var2, d2);
        this.s = hyg.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView l = jl4.l(context, R.drawable.msg_limit_pin);
        l.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(l, hyg.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, hyg.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, an.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, hyg.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(an.o());
        textView4.setPadding(an.M(5.0f), 0, an.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, hyg.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        r85Var.setImportantForAccessibility(2);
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
        this.f.setColor(fqd.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        boolean o = fqd.I.o();
        this.z0 = o;
        int i = this.y0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.x0 == 2 ? -4229632 : -2722014;
        this.O.setBackground(new v85(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(fqd.Z(an.M(10.0f), i));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.uj));
        hashSet.add(Integer.valueOf(fqd.vj));
        hashSet.add(Integer.valueOf(fqd.dk));
        hashSet.add(Integer.valueOf(fqd.fk));
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(s66 s66Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        me meVar;
        float f5;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f6;
        Canvas canvas2 = canvas;
        vg0 vg0Var = this.n;
        vg0 vg0Var2 = this.H;
        n85 n85Var = this.e;
        r85 r85Var = this.f;
        Rect rect = this.W;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        me meVar2 = this.N;
        b19 b19Var = this.J;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? an.M(63.0f) * f3 : 0.0f;
        n85Var.setBounds(0, 0, (int) f, (int) f2);
        n85Var.z = this.a0 ? f3 : 0.0f;
        n85Var.b(canvas2, f3);
        n85Var.z = 0.0f;
        n85Var.getPadding(rect);
        float Y1 = an.Y1(f3, an.M(80.0f), an.M(120.0f));
        float f7 = f2 - M;
        vg0Var2.getImageReceiver().h0((f - Y1) / 2.0f, (f7 - Y1) / 2.0f, Y1, Y1);
        vg0Var2.getImageReceiver().g(canvas2);
        qi9 x = vg0Var2.getImageReceiver().x();
        if (x != null && x.m0) {
            s66Var.invalidate();
        }
        if (b19Var.getVisibility() != 0) {
            f4 = 1.0f;
            meVar = meVar2;
            f5 = 0.0f;
        } else {
            if (b19Var.getAlpha() > 0.0f) {
                canvas2.save();
                canvas2.translate((f - b19Var.getMeasuredWidth()) / 2.0f, an.V1(b19Var.getY(), (f7 - b19Var.getMeasuredHeight()) / 2.0f, f3));
                f4 = 1.0f;
                meVar = meVar2;
                f5 = 0.0f;
                imageView = imageView2;
                tL_starGiftUnique = uniqueStarGift;
                canvas2.saveLayerAlpha(0.0f, 0.0f, b19Var.getWidth(), b19Var.getHeight(), (int) (b19Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
                b19Var.draw(canvas2);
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
                if (r85Var.getVisibility() == 0 || r85Var.getAlpha() <= f5) {
                    f6 = f4;
                } else {
                    canvas2.save();
                    canvas2.translate(f - an.M(f4), an.M(2.0f));
                    f6 = f4;
                    float V1 = an.V1(f6, 1.25f, f3);
                    canvas2.scale(V1, V1);
                    canvas2.translate(-r85Var.getWidth(), f5);
                    r85Var.draw(canvas2);
                    canvas2.restore();
                }
                if (tL_starGiftUnique != null) {
                    if (this.U == null) {
                        this.U = new vmd(tL_starGiftUnique.title, 20.0f, an.o());
                    }
                    if (this.V == null) {
                        this.V = new vmd(oo6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
                    }
                    vmd vmdVar = this.U;
                    vmdVar.p = f - an.M(8.0f);
                    float f8 = f6 - f3;
                    vmdVar.c((f - this.U.j()) / 2.0f, ((f2 - an.M(40.0f)) - (this.U.h() / 2.0f)) + (an.M(50.0f) * f8), f3, -1, canvas);
                    vmd vmdVar2 = this.V;
                    vmdVar2.p = f - an.M(8.0f);
                    vmdVar2.c((f - this.V.j()) / 2.0f, (an.M(50.0f) * f8) + ((f2 - an.M(19.0f)) - (this.V.h() / 2.0f)), 0.6f * f3, -1, canvas);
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
        if (r85Var.getVisibility() == 0) {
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
            vk2 vk2Var = new vk2(21, null, getContext());
            this.r0 = vk2Var;
            vk2Var.b(-1, fqd.X5, fqd.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, hyg.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new o85(this, z, (byte) 1)).start();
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
            imageView.animate().translationX(z ? an.M(6.0f) : 0.0f).translationY(z ? an.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(c93.h).start();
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
        b19 b19Var = this.K;
        if (z2) {
            b19Var.setVisibility(0);
            b19Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new o85(this, z, (byte) 0)).start();
        } else {
            b19Var.setVisibility(z ? 0 : 8);
            b19Var.setAlpha(z ? 1.0f : 0.0f);
            b19Var.setScaleX(z ? 1.0f : 0.3f);
            b19Var.setScaleY(z ? 1.0f : 0.3f);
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

    public o75 getPremiumTier() {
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
        pgb pgbVar = this.R;
        ColorFilter colorFilter = null;
        if (pgbVar != null) {
            pgbVar.run();
            this.R = null;
        }
        j(starGift.getDocument(), starGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) tfb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        n85 n85Var = this.e;
        n85Var.d(stargiftattributebackdrop);
        n85Var.e((TL_stars.starGiftAttributePattern) tfb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        boolean z8 = starGift.auction;
        int[] iArr = A0;
        bqd bqdVar = this.b;
        if (!z8 || (((z7 = starGift.sold_out) && !this.h0) || (z3 && starGift.availability_resale > 0))) {
            if (!starGift.require_premium || (starGift instanceof TL_stars.TL_starGiftUnique) || (z3 && starGift.availability_resale > 0)) {
                iArr = null;
            }
            n85Var.g(iArr);
        } else if (z7) {
            int i = fqd.vj;
            int[] iArr2 = {fqd.u0(i, bqdVar), fqd.u0(i, bqdVar)};
            this.w0 = iArr2;
            n85Var.g(iArr2);
        } else {
            n85Var.g(iArr);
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
                int u0 = fqd.u0(fqd.fk, bqdVar);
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
                    textView3.setText(oo6.M0(2131749785, null));
                    int s = stargiftattributebackdrop != null ? fqd.s(stargiftattributebackdrop.center_color | (-16777216), fqd.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 1090519039;
                    this.x0 = (byte) 0;
                    int M = an.M(13.0f);
                    int s2 = fqd.s(s, 822083583);
                    int i7 = s;
                    wbVar.setBackground(fqd.h0(M, M, M, M, i7, s2, s2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = an.M(10.0f);
                    int s3 = fqd.s(i7, 822083583);
                    imageView.setBackground(fqd.h0(M2, M2, M2, M2, i7, s3, s3));
                } else if (z4) {
                    textView3.setPadding(an.M(8.0f), 0, an.M(10.0f), 0);
                    int s4 = fqd.s(stargiftattributebackdrop.center_color | (-16777216), fqd.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    if (w88.p(starGift)) {
                        il ilVar = il.b;
                        gr2[] gr2VarArr = new gr2[1];
                        b = 0;
                        textView3.setText(xhb.B1(xhb.f1(true, "XTR " + ((Object) xhb.P0(hl.j(starGift.getResellAmount(ilVar).b, ilVar).q(), 1.0f, ',')), 1.2f, gr2VarArr), true));
                        gr2 gr2Var = gr2VarArr[0];
                        if (gr2Var != null) {
                            float M3 = an.M(0.5f);
                            gr2Var.r = 0.0f;
                            gr2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(xhb.b1("XTR ".concat(oo6.E(starGift.getResellStars(), ','))));
                    }
                    this.x0 = b;
                    wbVar.setBackground(new v85(1895825407, s4, z5));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(fqd.Z(an.M(10.0f), s4));
                    textView2.setBackground(fqd.Z(an.M(9.0f), s4));
                } else {
                    textView3.setPadding(an.M(8.0f), 0, an.M(10.0f), 0);
                    if (z3) {
                        long j2 = starGift.availability_resale;
                        if (j2 > 0) {
                            j = starGift.resell_min_stars;
                            if (j2 > 1 && j < wp7.w1(i5).r4.p.f()) {
                                z6 = true;
                                if (starGift.auction) {
                                    textView = textView3;
                                    if (starGift.availability_resale == 0) {
                                        textView.setText(oo6.M0(starGift.sold_out ? 2131750216 : 2131750217, null));
                                        this.x0 = (byte) 1;
                                        this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                        a();
                                        textView2.setBackground(fqd.Z(an.M(9.0f), stargiftattributebackdrop == null ? fqd.s(stargiftattributebackdrop.center_color | (-16777216), fqd.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(oo6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(xhb.j1(false, sb2.toString(), 0.71f, null));
                                this.x0 = (byte) 1;
                                this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                a();
                                textView2.setBackground(fqd.Z(an.M(9.0f), stargiftattributebackdrop == null ? fqd.s(stargiftattributebackdrop.center_color | (-16777216), fqd.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (starGift.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(oo6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(xhb.j1(false, sb22.toString(), 0.71f, null));
                            this.x0 = (byte) 1;
                            this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                            a();
                            textView2.setBackground(fqd.Z(an.M(9.0f), stargiftattributebackdrop == null ? fqd.s(stargiftattributebackdrop.center_color | (-16777216), fqd.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && starGift.can_upgrade) ? starGift.upgrade_stars : 0L) + starGift.stars;
                    z6 = false;
                    if (starGift.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(oo6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(xhb.j1(false, sb222.toString(), 0.71f, null));
                    this.x0 = (byte) 1;
                    this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                    a();
                    textView2.setBackground(fqd.Z(an.M(9.0f), stargiftattributebackdrop == null ? fqd.s(stargiftattributebackdrop.center_color | (-16777216), fqd.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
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
        pgb pgbVar = this.R;
        if (pgbVar != null) {
            pgbVar.run();
            this.R = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) tfb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        n85 n85Var = this.e;
        n85Var.d(stargiftattributebackdrop);
        n85Var.e((TL_stars.starGiftAttributePattern) tfb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        n85Var.g(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        vg0 vg0Var = this.H;
        vg0Var.setTranslationY(0.0f);
        b19 b19Var = this.J;
        b19Var.L = true;
        b19Var.M = false;
        b19Var.invalidate();
        b19Var.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(fqd.q1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        b19 b19Var2 = this.K;
        b19Var2.L = true;
        b19Var2.M = false;
        b19Var2.invalidate();
        b19Var2.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(fqd.q1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        int i2 = savedStarGift.gift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        FrameLayout frameLayout = this.w;
        if (stargiftattributebackdrop != null) {
            i = -16777216;
            frameLayout.setBackground(fqd.I(an.M(20.0f), fqd.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            i = -16777216;
            int M = an.M(20.0f);
            int i3 = fqd.xi;
            bqd bqdVar = this.b;
            hrd.B(frameLayout, fqd.I(M, fqd.u0(i3, bqdVar)), hrd.M(i3), bqdVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        vg0Var.setLayoutParams(layoutParams);
        if (this.q0 == savedStarGift) {
            b19Var.setVisibility(0);
            b19Var.animate().alpha(savedStarGift.unsaved ? 1.0f : 0.0f).scaleX(savedStarGift.unsaved ? 1.0f : 0.4f).scaleY(savedStarGift.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(c93.h).withEndAction(new dn4(this, savedStarGift, (byte) 24)).start();
        } else {
            b19Var.setAlpha(savedStarGift.unsaved ? 1.0f : 0.0f);
            b19Var.setScaleX(savedStarGift.unsaved ? 1.0f : 0.4f);
            b19Var.setScaleY(savedStarGift.unsaved ? 1.0f : 0.4f);
            b19Var.setVisibility(savedStarGift.unsaved ? 0 : 8);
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
            jr2 a = rhb.a(44, "anonymous");
            int M2 = an.M(16.0f);
            int M3 = an.M(16.0f);
            a.e = M2;
            a.f = M3;
            vg0Var2.setImageDrawable(a);
        } else {
            long n = cm3.n(savedStarGift.from_id);
            je0 je0Var = this.h;
            if (n > 0) {
                TLRPC.User b22 = wp7.w1(i4).b2(Long.valueOf(n));
                if (b22 != null) {
                    vg0Var2.setVisibility(0);
                    je0Var.q(b22);
                    vg0Var2.g(b22, je0Var);
                } else {
                    vg0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat O0 = wp7.w1(i4).O0(Long.valueOf(-n));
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
                rw2.q(12.0f, 1, 2131749936, textView, null);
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
                String concat = "XTR ".concat(oo6.E(Math.max(j, j2), ','));
                b2 = 0;
                textView.setText(xhb.j1(false, concat, 0.66f, null));
            }
            if (z3) {
                this.x0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new v85(1090519039));
                imageView.setBackground(fqd.Z(an.M(10.0f), 1090519039));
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
            gr2[] gr2VarArr = new gr2[1];
            boolean p = w88.p(savedStarGift.gift);
            TL_stars.StarGift starGift2 = savedStarGift.gift;
            il ilVar = il.b;
            if (p) {
                textView.setText(xhb.B1(xhb.f1(true, "XTR " + ((Object) xhb.P0(hl.j(starGift2 == null ? 0L : starGift2.getResellAmount(ilVar).b, ilVar).q(), 1.0f, ',')), 1.2f, gr2VarArr), true));
            } else if (starGift2.resale_ton_only && cm3.n(starGift2.owner_id) == aee.h(i4).e()) {
                textView.setText(xhb.B1(xhb.f1(true, "XTR " + ((Object) xhb.P0(savedStarGift.gift.getResellAmount(ilVar).q(), 1.0f, ',')), 1.2f, gr2VarArr), true));
            } else {
                textView.setText(xhb.c1("XTR ".concat(oo6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, gr2VarArr));
            }
            gr2 gr2Var = gr2VarArr[0];
            if (gr2Var != null) {
                float M4 = an.M(0.5f);
                gr2Var.r = 0.0f;
                gr2Var.s = M4;
            }
            int s = fqd.s(stargiftattributebackdrop.center_color | i, fqd.q1(0.55f, stargiftattributebackdrop.pattern_color | i));
            this.x0 = (byte) 0;
            wbVar.setBackground(new v85(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(fqd.Z(an.M(10.0f), s));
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
            TLRPC.PhotoSize y = gk4.y(document.thumbs, an.M(100.0f), false, null, false);
            vg0Var.k(mz5.b(document), "80_80_nolimit_pcache", mz5.c(y, document), "80_80_nolimit_pcache", aw3.f(document, fqd.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.T != f) {
            this.T = f;
            TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uniqueStarGift == null ? null : (TL_stars.starGiftAttributeBackdrop) tfb.i(uniqueStarGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            int i = stargiftattributebackdrop == null ? -11184811 : stargiftattributebackdrop.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            vg0 vg0Var = this.H;
            vg0Var.setColorFilter(colorMatrixColorFilter);
            vg0Var.getImageReceiver().y0 = f == 0.0f;
            if (f > 0.0f) {
                vg0Var.getImageReceiver().w0();
                qi9 x = vg0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            vg0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? oo6.M0(2131742546, null) : "#".concat(oo6.E(r2.num, ','));
                r85 r85Var = this.f;
                if (!z2) {
                    r85Var.b(M0, true);
                    return;
                }
                r85Var.getClass();
                r85Var.b = M0;
                r85Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        TL_stars.SavedStarGift savedStarGift = this.j0;
        r85 r85Var = this.f;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
                if (!starGift.limited) {
                    r85Var.setBackdrop(null);
                    r85Var.setVisibility(8);
                    return;
                }
                r85Var.setVisibility(0);
                setRibbonColorKey(fqd.uj);
                r85Var.setStrokeColor(0);
                this.t0 = false;
                r85Var.setBackdrop(null);
                r85Var.b(oo6.a0(null, null, 2131750013, an.p0(this.j0.gift.availability_total, 0)), true);
                return;
            }
            r85Var.setVisibility(0);
            if (this.j0.gift.resell_amount == null) {
                setRibbonColorKey(fqd.uj);
                r85Var.setStrokeColor(0);
                this.t0 = false;
                r85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) tfb.i(this.j0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                r85Var.b("#".concat(oo6.E(this.j0.gift.num, ',')), true);
                return;
            }
            int i = fqd.X5;
            bqd bqdVar = this.b;
            int s = fqd.s(fqd.u0(i, bqdVar), fqd.q1(0.04f, fqd.u0(fqd.A6, bqdVar)));
            setRibbonColorKey(fqd.dk);
            r85Var.setStrokeColor(s);
            this.t0 = true;
            r85Var.setBackdrop(null);
            r85Var.b(oo6.M0(2131749966, null), false);
            return;
        }
        TL_stars.StarGift starGift2 = this.g0;
        if (starGift2 == null) {
            o75 o75Var = this.f0;
            if (o75Var != null) {
                if (o75Var.b() <= 0) {
                    r85Var.setVisibility(8);
                    r85Var.setBackdrop(null);
                    r85Var.setStrokeColor(0);
                    this.t0 = false;
                    return;
                }
                r85Var.setVisibility(0);
                r85Var.setBackdrop(null);
                this.s0 = -1;
                r85Var.a(-2535425, -8229377);
                r85Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = oo6.a0(null, null, 2131749353, Integer.valueOf(this.f0.b()));
                r85Var.b = a0;
                r85Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.l0 || this.n0) {
            r85Var.setVisibility(0);
            setRibbonColorKey(fqd.uj);
            r85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) tfb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            r85Var.setStrokeColor(0);
            this.t0 = false;
            r85Var.b("#".concat(oo6.E(this.g0.num, ',')), true);
            return;
        }
        if (this.k0 && starGift2.availability_resale > 0) {
            r85Var.setVisibility(0);
            setRibbonColorKey(fqd.dk);
            r85Var.setStrokeColor(0);
            this.t0 = false;
            r85Var.setBackdrop(null);
            r85Var.b(oo6.M0(2131749907, null), false);
            return;
        }
        if (this.i0) {
            r85Var.setVisibility(0);
            setRibbonColorKey(fqd.uj);
            r85Var.setStrokeColor(0);
            this.t0 = false;
            r85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) tfb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            r85Var.b(oo6.a0(null, null, 2131750013, an.p0(this.g0.availability_issued, 0)), true);
            return;
        }
        boolean z = starGift2.limited;
        if (z && starGift2.availability_remains <= 0) {
            r85Var.setVisibility(0);
            setRibbonColorKey(fqd.vj);
            r85Var.setStrokeColor(0);
            this.t0 = false;
            r85Var.setBackdrop(null);
            r85Var.b(oo6.M0(2131749842, null), true);
            return;
        }
        if (starGift2.auction) {
            r85Var.setVisibility(0);
            r85Var.setBackdrop(null);
            this.s0 = -1;
            r85Var.a(-2650077, -4227818);
            r85Var.setStrokeColor(0);
            this.t0 = false;
            if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                r85Var.b(oo6.M0(2131750011, null), true);
                return;
            } else {
                r85Var.b(oo6.M0(2131750012, null), true);
                return;
            }
        }
        if (starGift2.is_new) {
            r85Var.setVisibility(0);
            setRibbonColorKey(fqd.uj);
            r85Var.setStrokeColor(0);
            this.t0 = false;
            r85Var.setBackdrop(null);
            r85Var.b(oo6.M0(2131749972, null), true);
            return;
        }
        if (starGift2.require_premium) {
            r85Var.setVisibility(0);
            r85Var.setBackdrop(null);
            this.s0 = -1;
            r85Var.a(-2650077, -4227818);
            r85Var.setStrokeColor(0);
            this.t0 = false;
            r85Var.b(oo6.M0(2131750010, null), true);
            return;
        }
        if (!z) {
            r85Var.setBackdrop(null);
            r85Var.setStrokeColor(0);
            this.t0 = false;
            r85Var.setVisibility(8);
            return;
        }
        r85Var.setVisibility(0);
        setRibbonColorKey(fqd.uj);
        r85Var.setStrokeColor(0);
        this.t0 = false;
        r85Var.setBackdrop(null);
        r85Var.b(oo6.M0(2131750009, null), true);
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
        r85 r85Var;
        me meVar;
        TL_stars.SavedStarGift savedStarGift;
        TL_stars.SavedStarGift savedStarGift2;
        vk2 vk2Var;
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
                        r85Var = this.f;
                        if (r85Var != null) {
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
                        vk2Var = this.r0;
                        if (vk2Var != null) {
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
                    r85Var = this.f;
                    if (r85Var != null) {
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
                    vk2Var = this.r0;
                    if (vk2Var != null) {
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
                    r85Var = this.f;
                    if (r85Var != null) {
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
                    vk2Var = this.r0;
                    if (vk2Var != null) {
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
                r85Var = this.f;
                if (r85Var != null) {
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
                vk2Var = this.r0;
                if (vk2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.L;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = oo6.M0(2131750070, null);
                }
                sb.append(charSequence);
                textView = this.M;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                r85Var = this.f;
                if (r85Var != null && r85Var.getVisibility() == 0) {
                    text = r85Var.getText();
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
                    sb.append(oo6.M0(2131750078, null));
                }
                savedStarGift2 = this.j0;
                if (savedStarGift2 != null && !(savedStarGift2.gift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift2.name_hidden && (vg0Var = this.n) != null && vg0Var.getVisibility() == 0) {
                    n = cm3.n(this.j0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(n));
                            if (b2 != null) {
                                str = nee.r(b2);
                            }
                        } else {
                            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-n));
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
                vk2Var = this.r0;
                if (vk2Var != null && vk2Var.a.q) {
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
            r85Var = this.f;
            if (r85Var != null) {
                text = r85Var.getText();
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
                sb.append(oo6.M0(2131750078, null));
            }
            savedStarGift2 = this.j0;
            if (savedStarGift2 != null) {
                n = cm3.n(this.j0.from_id);
                if (n != 0) {
                }
            }
            vk2Var = this.r0;
            if (vk2Var != null) {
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
        r85 r85Var = this.f;
        r85Var.setColor(i);
        r85Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        r85 r85Var = this.f;
        r85Var.setVisibility(0);
        setRibbonColorKey(fqd.uj);
        r85Var.setStrokeColor(0);
        this.t0 = false;
        r85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) tfb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        r85Var.b(oo6.a0(null, null, 2131750013, an.p0(i, 0)), true);
    }

    @Override // ypd
    public final void updateColors() {
        int u0;
        vg0 vg0Var;
        int u02;
        try {
            boolean o = fqd.I.o();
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
            r85 r85Var = this.f;
            bqd bqdVar = this.b;
            if (r85Var != null) {
                int i = this.s0;
                if (i >= 0) {
                    t85 t85Var = r85Var.a;
                    ((Paint) t85Var.b).setColor(fqd.u0(i, bqdVar));
                    t85Var.invalidateSelf();
                }
                if (this.t0) {
                    r85Var.setStrokeColor(fqd.s(fqd.u0(fqd.X5, bqdVar), fqd.q1(0.04f, fqd.u0(fqd.A6, bqdVar))));
                }
                r85Var.invalidate();
            }
            if (this.u0 && (vg0Var = this.n) != null && (u02 = fqd.u0(fqd.fk, bqdVar)) != this.v0) {
                this.v0 = u02;
                vg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            n85 n85Var = this.e;
            if (n85Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && n85Var.m == iArr && (iArr[0] != (u0 = fqd.u0(fqd.vj, bqdVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    n85Var.n = null;
                }
                n85Var.invalidateSelf();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
