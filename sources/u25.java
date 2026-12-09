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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class u25 extends FrameLayout implements fwb {
    public static final int[] x0 = {-2781403, -3635939};
    public final lf0 E;
    public FrameLayout.LayoutParams F;
    public final dt8 G;
    public final dt8 H;
    public final TextView I;
    public final TextView J;
    public final kd K;
    public final wb L;
    public final TextView M;
    public final TextView N;
    public o6b O;
    public boolean P;
    public float Q;
    public dtb R;
    public dtb S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final iwb b;
    public final gn b0;
    public final tka c;
    public r15 c0;
    public final FrameLayout d;
    public TL_stars.StarGift d0;
    public final r25 e;
    public boolean e0;
    public final v25 f;
    public boolean f0;
    public TL_stars.SavedStarGift g0;
    public final zc0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public r15 l0;
    public TLRPC.Document m0;
    public final lf0 n;
    public TL_stars.SavedStarGift n0;
    public mi2 o0;
    public int p0;
    public boolean q0;
    public final FrameLayout.LayoutParams r;
    public boolean r0;
    public final FrameLayout.LayoutParams s;
    public int s0;
    public int[] t0;
    public byte u0;
    public boolean v0;
    public final FrameLayout w;
    public boolean w0;
    public final ImageView x;
    public final TextView y;

    public u25(int i, iwb iwbVar, Context context) {
        super(context);
        this.Q = -1.0f;
        this.T = new Rect();
        this.b0 = new gn(this, 0L, 320L, t63.h);
        this.p0 = -1;
        this.w0 = nwb.I.o();
        this.a = i;
        this.b = iwbVar;
        w7f.b(this, 0.04f, 1.5f);
        this.c = new tka(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        r25 r25Var = new r25(frameLayout, iwbVar, true);
        this.e = r25Var;
        frameLayout.setBackground(r25Var);
        addView(frameLayout, k1f.e(-1, -1, dv7.D1));
        v25 v25Var = new v25(context);
        this.f = v25Var;
        addView(v25Var, k1f.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        this.E = lf0Var;
        lf0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = k1f.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(lf0Var, d);
        dt8 dt8Var = new dt8(3, iwbVar, context);
        this.G = dt8Var;
        dt8Var.setImageReceiver(lf0Var.getImageReceiver());
        frameLayout.addView(dt8Var, k1f.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        dt8 dt8Var2 = new dt8(4, iwbVar, context);
        this.H = dt8Var2;
        dt8Var2.setImageReceiver(lf0Var.getImageReceiver());
        frameLayout.addView(dt8Var2, k1f.e(44, 44, 17));
        dt8Var2.setAlpha(0.0f);
        dt8Var2.setScaleX(0.3f);
        dt8Var2.setScaleY(0.3f);
        dt8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i2 = nwb.G6;
        lxb.X(textView, i2, iwbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        TextView l = js8.l(frameLayout, textView, k1f.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        lxb.X(l, i2, iwbVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, k1f.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        kd kdVar = new kd((byte) 24, context, (Object) this);
        this.K = kdVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(bm.o());
        textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(kdVar, k1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 13);
        this.L = wbVar;
        wbVar.setBackgroundColor(-16776961);
        kdVar.addView(wbVar, k1f.c(0.0f, 0));
        kdVar.addView(textView2, k1f.e(-2, 26, 17));
        wbVar.setBackground(new z25(nwb.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(nwb.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, k1f.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new zc0((iwb) null);
        lf0 lf0Var2 = new lf0(context);
        this.n = lf0Var2;
        lf0Var2.setRoundRadius(bm.M(20.0f));
        lf0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = k1f.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(lf0Var2, d2);
        this.s = k1f.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = bh4.k(context, R.drawable.msg_limit_pin);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, k1f.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, k1f.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, bm.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, k1f.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(bm.o());
        textView4.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, k1f.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        v25Var.setImportantForAccessibility(2);
    }

    private TL_stars.TL_starGiftUnique getUniqueStarGift() {
        TL_stars.SavedStarGift savedStarGift = this.g0;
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
        this.f.setColor(nwb.w0(i, this.b));
        this.p0 = i;
    }

    public final void a() {
        boolean o = nwb.I.o();
        this.w0 = o;
        int i = this.v0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.u0 == 2 ? -4229632 : -2722014;
        this.L.setBackground(new z25(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(nwb.b0(bm.M(10.0f), i));
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Aj));
        hashSet.add(Integer.valueOf(nwb.Bj));
        hashSet.add(Integer.valueOf(nwb.jk));
        hashSet.add(Integer.valueOf(nwb.lk));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(sz5 sz5Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        kd kdVar;
        float f5;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f6;
        Canvas canvas2 = canvas;
        lf0 lf0Var = this.n;
        lf0 lf0Var2 = this.E;
        v25 v25Var = this.f;
        r25 r25Var = this.e;
        Rect rect = this.T;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        kd kdVar2 = this.K;
        dt8 dt8Var = this.G;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? bm.M(63.0f) * f3 : 0.0f;
        r25Var.setBounds(0, 0, (int) f, (int) f2);
        r25Var.z = this.U ? 0 : nwb.w0(nwb.G8, nwb.b1(this.b));
        r25Var.A = f3;
        r25Var.b(canvas2, f3);
        r25Var.z = 0;
        r25Var.A = 0.0f;
        r25Var.getPadding(rect);
        float X1 = bm.X1(f3, bm.M(80.0f), bm.M(120.0f));
        float f7 = f2 - M;
        lf0Var2.getImageReceiver().i0((f - X1) / 2.0f, (f7 - X1) / 2.0f, X1, X1);
        lf0Var2.getImageReceiver().h(canvas2, null);
        ia9 y = lf0Var2.getImageReceiver().y();
        if (y != null && y.l0) {
            sz5Var.invalidate();
        }
        if (dt8Var.getVisibility() != 0) {
            f4 = 1.0f;
            kdVar = kdVar2;
            f5 = 0.0f;
        } else {
            if (dt8Var.getAlpha() > 0.0f) {
                canvas2.save();
                canvas2.translate((f - dt8Var.getMeasuredWidth()) / 2.0f, bm.U1(dt8Var.getY(), (f7 - dt8Var.getMeasuredHeight()) / 2.0f, f3));
                f4 = 1.0f;
                kdVar = kdVar2;
                f5 = 0.0f;
                imageView = imageView2;
                tL_starGiftUnique = uniqueStarGift;
                canvas2.saveLayerAlpha(0.0f, 0.0f, dt8Var.getWidth(), dt8Var.getHeight(), (int) (dt8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
                dt8Var.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
                if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(bm.M(2.0f) + rect.left, bm.M(2.0f) + rect.top);
                    canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
                    frameLayout.draw(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                }
                if (lf0Var.getVisibility() == 0 && lf0Var.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(bm.M(2.0f) + rect.left, bm.M(2.0f) + rect.top);
                    lf0Var.draw(canvas2);
                    canvas2.restore();
                }
                if (v25Var.getVisibility() == 0 || v25Var.getAlpha() <= f5) {
                    f6 = f4;
                } else {
                    canvas2.save();
                    canvas2.translate(f - bm.M(f4), bm.M(2.0f));
                    f6 = f4;
                    float U1 = bm.U1(f6, 1.25f, f3);
                    canvas2.scale(U1, U1);
                    canvas2.translate(-v25Var.getWidth(), f5);
                    v25Var.draw(canvas2);
                    canvas2.restore();
                }
                if (tL_starGiftUnique != null) {
                    if (this.R == null) {
                        this.R = new dtb(tL_starGiftUnique.title, 20.0f, bm.o());
                    }
                    if (this.S == null) {
                        this.S = new dtb(kh6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
                    }
                    dtb dtbVar = this.R;
                    dtbVar.p = f - bm.M(8.0f);
                    float f8 = f6 - f3;
                    dtbVar.c((f - this.R.j()) / 2.0f, ((f2 - bm.M(40.0f)) - (this.R.h() / 2.0f)) + (bm.M(50.0f) * f8), f3, -1, canvas);
                    dtb dtbVar2 = this.S;
                    dtbVar2.p = f - bm.M(8.0f);
                    dtbVar2.c((f - this.S.j()) / 2.0f, (bm.M(50.0f) * f8) + ((f2 - bm.M(19.0f)) - (this.S.h() / 2.0f)), 0.6f * f3, -1, canvas);
                    canvas2 = canvas;
                }
                if (kdVar != null && kdVar.getVisibility() == 0) {
                    canvas2.save();
                    canvas2.translate(kdVar.getX(), kdVar.getY());
                    canvas.saveLayerAlpha(0.0f, 0.0f, kdVar.getWidth(), kdVar.getHeight(), (int) (kdVar.getAlpha() * (f6 - f3) * 255.0f), 31);
                    canvas2 = canvas;
                    kdVar.draw(canvas2);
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
            kdVar = kdVar2;
            f5 = 0.0f;
        }
        imageView = imageView2;
        tL_starGiftUnique = uniqueStarGift;
        if (frameLayout.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(bm.M(2.0f) + rect.left, bm.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (lf0Var.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(bm.M(2.0f) + rect.left, bm.M(2.0f) + rect.top);
            lf0Var.draw(canvas2);
            canvas2.restore();
        }
        if (v25Var.getVisibility() == 0) {
        }
        f6 = f4;
        if (tL_starGiftUnique != null) {
        }
        if (kdVar != null) {
            canvas2.save();
            canvas2.translate(kdVar.getX(), kdVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, kdVar.getWidth(), kdVar.getHeight(), (int) (kdVar.getAlpha() * (f6 - f3) * 255.0f), 31);
            canvas2 = canvas;
            kdVar.draw(canvas2);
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
        if (this.o0 == null) {
            mi2 mi2Var = new mi2(21, null, getContext());
            this.o0 = mi2Var;
            mi2Var.b(-1, nwb.d6, nwb.k7);
            this.o0.setDrawUnchecked(false);
            this.d.addView(this.o0, k1f.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.o0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        TL_stars.SavedStarGift savedStarGift;
        if (this.V == z) {
            return;
        }
        this.V = z;
        FrameLayout frameLayout = this.w;
        if (z2) {
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new s25(this, z, (byte) 1)).start();
        } else {
            frameLayout.setVisibility(z ? 0 : 8);
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setScaleX(z ? 1.0f : 0.3f);
            frameLayout.setScaleY(z ? 1.0f : 0.3f);
        }
        g((this.V || !this.a0 || this.j0 || (savedStarGift = this.g0) == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) ? false : true, z2);
        l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        float d = this.b0.d(this.a0);
        if (d > 0.0f) {
            this.c.a(canvas, d);
        }
        canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(boolean z, boolean z2) {
        TL_stars.SavedStarGift savedStarGift;
        if (this.a0 == z) {
            return;
        }
        this.a0 = z;
        if (!z2) {
            this.b0.a(z);
        }
        invalidate();
        g((this.V || !z || this.j0 || (savedStarGift = this.g0) == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) ? false : true, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.e.g(z, z2);
        ImageView imageView = this.x;
        if (z2) {
            imageView.animate().translationX(z ? bm.M(6.0f) : 0.0f).translationY(z ? bm.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(t63.h).start();
            return;
        }
        imageView.animate().cancel();
        imageView.setTranslationX(z ? bm.M(6.0f) : 0.0f);
        imageView.setTranslationY(z ? bm.M(6.0f) : 0.0f);
    }

    public final void g(boolean z, boolean z2) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        dt8 dt8Var = this.H;
        if (z2) {
            dt8Var.setVisibility(0);
            dt8Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new s25(this, z, (byte) 0)).start();
        } else {
            dt8Var.setVisibility(z ? 0 : 8);
            dt8Var.setAlpha(z ? 1.0f : 0.0f);
            dt8Var.setScaleX(z ? 1.0f : 0.3f);
            dt8Var.setScaleY(z ? 1.0f : 0.3f);
        }
    }

    public TL_stars.StarGift getGift() {
        return this.d0;
    }

    public long getGiftId() {
        TL_stars.StarGift starGift = this.d0;
        if (starGift != null) {
            return starGift.id;
        }
        return 0L;
    }

    public r15 getPremiumTier() {
        return this.c0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.g0;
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
        o6b o6bVar = this.O;
        ColorFilter colorFilter = null;
        if (o6bVar != null) {
            o6bVar.run();
            this.O = null;
        }
        j(starGift.getDocument(), starGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) s5b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        r25 r25Var = this.e;
        r25Var.e(stargiftattributebackdrop);
        r25Var.f((TL_stars.starGiftAttributePattern) s5b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        boolean z8 = starGift.auction;
        int[] iArr = x0;
        iwb iwbVar = this.b;
        if (!z8 || (((z7 = starGift.sold_out) && !this.e0) || (z3 && starGift.availability_resale > 0))) {
            if (!starGift.require_premium || (starGift instanceof TL_stars.TL_starGiftUnique) || (z3 && starGift.availability_resale > 0)) {
                iArr = null;
            }
            r25Var.h(iArr);
        } else if (z7) {
            int i = nwb.Bj;
            int[] iArr2 = {nwb.w0(i, iwbVar), nwb.w0(i, iwbVar)};
            this.t0 = iArr2;
            r25Var.h(iArr2);
        } else {
            r25Var.h(iArr);
        }
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        lf0 lf0Var = this.E;
        lf0Var.setTranslationY(0.0f);
        this.G.setVisibility(8);
        int i2 = starGift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        int i3 = z5 ? 0 : 8;
        TextView textView2 = this.y;
        textView2.setVisibility(i3);
        textView2.setTranslationX(starGift.resale_ton_only ? bm.M(23.0f) : 0.0f);
        textView2.setTranslationY(starGift.resale_ton_only ? bm.M(1.0f) : 0.0f);
        if (z5) {
            StringBuilder sb = new StringBuilder("+");
            int i4 = starGift.craft_chance_permille;
            sb.append((Object) (i4 <= 0 ? "<0.1%" : fc.J0(i4)));
            textView2.setText(sb.toString());
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 49;
        lf0Var.setLayoutParams(layoutParams);
        int i5 = this.a;
        lf0 lf0Var2 = this.n;
        if (!z4) {
            if ((!z3 || starGift.availability_resale <= 0) && starGift.locked_until_date > ConnectionsManager.getInstance(i5).getCurrentTime()) {
                lf0Var2.setVisibility(0);
                lf0Var2.setLayoutParams(this.s);
                int w0 = nwb.w0(nwb.lk, iwbVar);
                this.s0 = w0;
                lf0Var2.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                this.r0 = true;
                lf0Var2.setImageResource(R.drawable.mini_gift_lock);
                int i6 = (z5 || z4) ? 0 : 8;
                TextView textView3 = this.M;
                textView3.setVisibility(i6);
                textView3.setTextSize(1, 12.0f);
                wb wbVar = this.L;
                if (!z) {
                    textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                    textView3.setText(kh6.M0(2131749859, null));
                    int v = stargiftattributebackdrop != null ? nwb.v(stargiftattributebackdrop.center_color | (-16777216), nwb.r1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 1090519039;
                    this.u0 = (byte) 0;
                    int M = bm.M(13.0f);
                    int v2 = nwb.v(v, 822083583);
                    int i7 = v;
                    wbVar.setBackground(nwb.i0(M, M, M, M, i7, v2, v2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = bm.M(10.0f);
                    int v3 = nwb.v(i7, 822083583);
                    imageView.setBackground(nwb.i0(M2, M2, M2, M2, i7, v3, v3));
                } else if (z4) {
                    textView3.setPadding(bm.M(8.0f), 0, bm.M(10.0f), 0);
                    int v4 = nwb.v(stargiftattributebackdrop.center_color | (-16777216), nwb.r1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    if (b18.o(starGift)) {
                        jk jkVar = jk.b;
                        wo2[] wo2VarArr = new wo2[1];
                        b = 0;
                        textView3.setText(y7b.t1(y7b.X0(true, "XTR " + ((Object) y7b.H0(ik.j(starGift.getResellAmount(jkVar).b, jkVar).q(), 1.0f, ',')), 1.2f, wo2VarArr), true));
                        wo2 wo2Var = wo2VarArr[0];
                        if (wo2Var != null) {
                            float M3 = bm.M(0.5f);
                            wo2Var.r = 0.0f;
                            wo2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(y7b.T0("XTR ".concat(kh6.E(starGift.getResellStars(), ','))));
                    }
                    this.u0 = b;
                    wbVar.setBackground(new z25(1895825407, v4, z5));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(nwb.b0(bm.M(10.0f), v4));
                    textView2.setBackground(nwb.b0(bm.M(9.0f), v4));
                } else {
                    textView3.setPadding(bm.M(8.0f), 0, bm.M(10.0f), 0);
                    if (z3) {
                        long j2 = starGift.availability_resale;
                        if (j2 > 0) {
                            j = starGift.resell_min_stars;
                            if (j2 > 1 && j < xi7.s1(i5).n4.p.f()) {
                                z6 = true;
                                if (starGift.auction) {
                                    textView = textView3;
                                    if (starGift.availability_resale == 0) {
                                        textView.setText(kh6.M0(starGift.sold_out ? 2131750290 : 2131750291, null));
                                        this.u0 = (byte) 1;
                                        this.v0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                        a();
                                        textView2.setBackground(nwb.b0(bm.M(9.0f), stargiftattributebackdrop == null ? nwb.v(stargiftattributebackdrop.center_color | (-16777216), nwb.r1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(kh6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(y7b.b1(false, sb2.toString(), 0.71f, null));
                                this.u0 = (byte) 1;
                                this.v0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                a();
                                textView2.setBackground(nwb.b0(bm.M(9.0f), stargiftattributebackdrop == null ? nwb.v(stargiftattributebackdrop.center_color | (-16777216), nwb.r1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (starGift.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(kh6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(y7b.b1(false, sb22.toString(), 0.71f, null));
                            this.u0 = (byte) 1;
                            this.v0 = starGift instanceof TL_stars.TL_starGiftUnique;
                            a();
                            textView2.setBackground(nwb.b0(bm.M(9.0f), stargiftattributebackdrop == null ? nwb.v(stargiftattributebackdrop.center_color | (-16777216), nwb.r1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && starGift.can_upgrade) ? starGift.upgrade_stars : 0L) + starGift.stars;
                    z6 = false;
                    if (starGift.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(kh6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(y7b.b1(false, sb222.toString(), 0.71f, null));
                    this.u0 = (byte) 1;
                    this.v0 = starGift instanceof TL_stars.TL_starGiftUnique;
                    a();
                    textView2.setBackground(nwb.b0(bm.M(9.0f), stargiftattributebackdrop == null ? nwb.v(stargiftattributebackdrop.center_color | (-16777216), nwb.r1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                }
                kd kdVar = this.K;
                ((ViewGroup.MarginLayoutParams) kdVar.getLayoutParams()).topMargin = bm.M(103.0f);
                ((FrameLayout.LayoutParams) kdVar.getLayoutParams()).gravity = 49;
                this.N.setVisibility(8);
                this.l0 = null;
                this.c0 = null;
                this.d0 = starGift;
                this.f0 = z;
                this.g0 = null;
                this.h0 = z3;
                this.i0 = z4;
                this.j0 = false;
                this.k0 = z5;
                this.R = null;
                this.S = null;
                d(false, false);
                l();
            }
            colorFilter = null;
        }
        lf0Var2.setColorFilter(colorFilter);
        this.r0 = false;
        lf0Var2.setVisibility(8);
        if (z5) {
        }
        TextView textView32 = this.M;
        textView32.setVisibility(i6);
        textView32.setTextSize(1, 12.0f);
        wb wbVar2 = this.L;
        if (!z) {
        }
        kd kdVar2 = this.K;
        ((ViewGroup.MarginLayoutParams) kdVar2.getLayoutParams()).topMargin = bm.M(103.0f);
        ((FrameLayout.LayoutParams) kdVar2.getLayoutParams()).gravity = 49;
        this.N.setVisibility(8);
        this.l0 = null;
        this.c0 = null;
        this.d0 = starGift;
        this.f0 = z;
        this.g0 = null;
        this.h0 = z3;
        this.i0 = z4;
        this.j0 = false;
        this.k0 = z5;
        this.R = null;
        this.S = null;
        d(false, false);
        l();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0409 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x041f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0422 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x032a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
        long j;
        kd kdVar;
        float f;
        float f2;
        byte b;
        kd kdVar2;
        long j2;
        jk jkVar = jk.b;
        lf0 lf0Var = this.E;
        r25 r25Var = this.e;
        kd kdVar3 = this.K;
        zc0 zc0Var = this.h;
        ImageView imageView = this.x;
        dt8 dt8Var = this.G;
        lf0 lf0Var2 = this.n;
        TextView textView = this.M;
        o6b o6bVar = this.O;
        if (o6bVar != null) {
            o6bVar.run();
            this.O = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) s5b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        r25Var.e(stargiftattributebackdrop);
        r25Var.f((TL_stars.starGiftAttributePattern) s5b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        r25Var.h(null);
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        lf0Var.setTranslationY(0.0f);
        dt8Var.I = true;
        dt8Var.J = false;
        dt8Var.invalidate();
        dt8Var.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(nwb.r1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        dt8 dt8Var2 = this.H;
        dt8Var2.I = true;
        dt8Var2.J = false;
        dt8Var2.invalidate();
        this.H.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(nwb.r1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        imageView.setVisibility(savedStarGift.gift.resale_ton_only ? 0 : 8);
        FrameLayout frameLayout = this.w;
        if (stargiftattributebackdrop != null) {
            frameLayout.setBackground(nwb.K(bm.M(20.0f), nwb.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            int M = bm.M(20.0f);
            int i = nwb.Di;
            lxb.B(frameLayout, nwb.K(M, nwb.w0(i, this.b)), lxb.M(i), this.b);
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 17;
        lf0Var.setLayoutParams(layoutParams);
        if (this.n0 == savedStarGift) {
            dt8Var.setVisibility(0);
            dt8Var.animate().alpha(savedStarGift.unsaved ? 1.0f : 0.0f).scaleX(savedStarGift.unsaved ? 1.0f : 0.4f).scaleY(savedStarGift.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(t63.h).withEndAction(new di4(this, savedStarGift, (byte) 16)).start();
        } else {
            dt8Var.setAlpha(savedStarGift.unsaved ? 1.0f : 0.0f);
            dt8Var.setScaleX(savedStarGift.unsaved ? 1.0f : 0.4f);
            dt8Var.setScaleY(savedStarGift.unsaved ? 1.0f : 0.4f);
            dt8Var.setVisibility(savedStarGift.unsaved ? 0 : 8);
        }
        boolean z3 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        lf0Var2.setColorFilter(null);
        this.r0 = false;
        lf0Var2.setLayoutParams(this.r);
        if (z3 && savedStarGift.name_hidden) {
            lf0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            lf0Var2.setVisibility(0);
            zo2 a = s7b.a(44, "anonymous");
            int M2 = bm.M(16.0f);
            int M3 = bm.M(16.0f);
            a.e = M2;
            a.f = M3;
            lf0Var2.setImageDrawable(a);
        } else {
            j = 0;
            long n = gi3.n(savedStarGift.from_id);
            int i2 = this.a;
            if (n > 0) {
                TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(n));
                if (X1 != null) {
                    lf0Var2.setVisibility(0);
                    zc0Var.q(X1);
                    lf0Var2.g(X1, zc0Var);
                } else {
                    lf0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    lf0Var2.setVisibility(0);
                    zc0Var.p(M0);
                    lf0Var2.g(M0, zc0Var);
                } else {
                    lf0Var2.setVisibility(8);
                }
            }
            if (stargiftattributebackdrop == null) {
                f = 10.0f;
                TL_stars.StarGift starGift = savedStarGift.gift;
                f2 = 8.0f;
                if (starGift.resell_amount != null && (!b18.o(starGift) || xi7.s1(this.a).n4.x0.f)) {
                    textView.setVisibility(0);
                    FrameLayout.LayoutParams layoutParams2 = this.F;
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                    textView.setPadding(bm.M(8.0f), 0, bm.M(10.0f), 0);
                    textView.setTextSize(1, 12.0f);
                    wo2[] wo2VarArr = new wo2[1];
                    boolean o = b18.o(savedStarGift.gift);
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (o) {
                        if (starGift2 == null) {
                            kdVar2 = kdVar3;
                            j2 = j;
                        } else {
                            kdVar2 = kdVar3;
                            j2 = starGift2.getResellAmount(jkVar).b;
                        }
                        textView.setText(y7b.t1(y7b.X0(true, "XTR " + ((Object) y7b.H0(ik.j(j2, jkVar).q(), 1.0f, ',')), 1.2f, wo2VarArr), true));
                    } else {
                        kdVar2 = kdVar3;
                        if (starGift2.resale_ton_only && gi3.n(starGift2.owner_id) == njc.h(this.a).e()) {
                            textView.setText(y7b.t1(y7b.X0(true, "XTR " + ((Object) y7b.H0(savedStarGift.gift.getResellAmount(jkVar).q(), 1.0f, ',')), 1.2f, wo2VarArr), true));
                        } else {
                            textView.setText(y7b.U0("XTR ".concat(kh6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, wo2VarArr));
                        }
                    }
                    wo2 wo2Var = wo2VarArr[0];
                    if (wo2Var != null) {
                        float M4 = bm.M(0.5f);
                        wo2Var.r = 0.0f;
                        wo2Var.s = M4;
                    }
                    int v = nwb.v(stargiftattributebackdrop.center_color | (-16777216), nwb.r1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    this.u0 = (byte) 0;
                    this.L.setBackground(new z25(1895825407, v, true));
                    textView.setTextColor(-1);
                    imageView.setBackground(nwb.b0(bm.M(10.0f), v));
                    imageView.setColorFilter(-1);
                    ((FrameLayout.LayoutParams) kdVar2.getLayoutParams()).gravity = 49;
                    ((ViewGroup.MarginLayoutParams) kdVar2.getLayoutParams()).topMargin = bm.M(79.0f);
                    this.N.setVisibility(8);
                    this.n0 = savedStarGift;
                    this.l0 = null;
                    TL_stars.SavedStarGift savedStarGift2 = this.g0;
                    this.c0 = null;
                    this.d0 = null;
                    this.f0 = false;
                    this.g0 = savedStarGift;
                    this.h0 = false;
                    this.i0 = false;
                    this.j0 = z2;
                    this.R = null;
                    this.S = null;
                    d(!savedStarGift.pinned_to_top && (!z3 || savedStarGift.name_hidden), savedStarGift2 == savedStarGift);
                    l();
                    return savedStarGift2 == savedStarGift;
                }
                kdVar = kdVar3;
            } else {
                kdVar = kdVar3;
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
                this.F.topMargin = bm.M(12.0f);
                this.F.bottomMargin = bm.M(12.0f);
                b = 0;
            }
            if (z3) {
                textView.setPadding(bm.M(f2), b, bm.M(f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift3 = savedStarGift.gift;
                long j3 = starGift3.stars;
                long j4 = savedStarGift.convert_stars;
                if (j4 <= j) {
                    j4 = starGift3.convert_stars;
                }
                b = 0;
                textView.setText(y7b.b1(false, "XTR ".concat(kh6.E(Math.max(j3, j4), ',')), 0.66f, null));
            } else {
                textView.setPadding(bm.M(f2), b, bm.M(f2), b);
                lu2.q(12.0f, 1, 2131750010, textView, null);
            }
            if (z3) {
                this.u0 = (byte) 2;
                this.v0 = false;
                a();
            } else {
                this.u0 = b;
                textView.setTextColor(-1);
                this.L.setBackground(new z25(1090519039));
                imageView.setBackground(nwb.b0(bm.M(f), 1090519039));
                imageView.setColorFilter(-1);
            }
            ((FrameLayout.LayoutParams) kdVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) kdVar.getLayoutParams()).topMargin = bm.M(103.0f);
            this.N.setVisibility(8);
            this.n0 = savedStarGift;
            this.l0 = null;
            TL_stars.SavedStarGift savedStarGift22 = this.g0;
            this.c0 = null;
            this.d0 = null;
            this.f0 = false;
            this.g0 = savedStarGift;
            this.h0 = false;
            this.i0 = false;
            this.j0 = z2;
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
        ((FrameLayout.LayoutParams) kdVar.getLayoutParams()).gravity = 49;
        ((ViewGroup.MarginLayoutParams) kdVar.getLayoutParams()).topMargin = bm.M(103.0f);
        this.N.setVisibility(8);
        this.n0 = savedStarGift;
        this.l0 = null;
        TL_stars.SavedStarGift savedStarGift222 = this.g0;
        this.c0 = null;
        this.d0 = null;
        this.f0 = false;
        this.g0 = savedStarGift;
        this.h0 = false;
        this.i0 = false;
        this.j0 = z2;
        this.R = null;
        this.S = null;
        d(!savedStarGift.pinned_to_top && (!z3 || savedStarGift.name_hidden), savedStarGift222 == savedStarGift);
        l();
        if (savedStarGift222 == savedStarGift) {
        }
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        lf0 lf0Var = this.E;
        if (document == null) {
            lf0Var.c();
            this.m0 = null;
        } else {
            if (this.m0 == document) {
                return;
            }
            this.m0 = document;
            TLRPC.PhotoSize x = hf4.x(document.thumbs, bm.M(100.0f), false, null, false);
            lf0Var.k(ws5.b(document), "80_80_nolimit_pcache", ws5.c(x, document), "80_80_nolimit_pcache", vr3.f(document, nwb.a7, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.Q != f) {
            this.Q = f;
            TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uniqueStarGift == null ? null : (TL_stars.starGiftAttributeBackdrop) s5b.i(uniqueStarGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            int i = stargiftattributebackdrop == null ? -11184811 : stargiftattributebackdrop.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            lf0 lf0Var = this.E;
            lf0Var.setColorFilter(colorMatrixColorFilter);
            lf0Var.getImageReceiver().v0 = f == 0.0f;
            if (f > 0.0f) {
                lf0Var.getImageReceiver().x0();
                ia9 y = lf0Var.getImageReceiver().y();
                if (y != null) {
                    y.J(0, false, false);
                }
            }
            lf0Var.invalidate();
        }
        if (this.P != z) {
            this.P = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? kh6.M0(2131742687, null) : "#".concat(kh6.E(r2.num, ','));
                v25 v25Var = this.f;
                if (!z2) {
                    v25Var.b(M0, true);
                    return;
                }
                v25Var.getClass();
                v25Var.b = M0;
                v25Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        iwb iwbVar = this.b;
        v25 v25Var = this.f;
        TL_stars.SavedStarGift savedStarGift = this.g0;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
                if (!starGift.limited) {
                    v25Var.setBackdrop(null);
                    v25Var.setVisibility(8);
                    return;
                }
                v25Var.setVisibility(0);
                setRibbonColorKey(nwb.Aj);
                v25Var.setStrokeColor(0);
                this.q0 = false;
                v25Var.setBackdrop(null);
                v25Var.b(kh6.a0(null, null, 2131750087, bm.p0(this.g0.gift.availability_total, 0)), true);
                return;
            }
            v25Var.setVisibility(0);
            TL_stars.StarGift starGift2 = this.g0.gift;
            if (starGift2.resell_amount == null || (b18.o(starGift2) && !xi7.s1(this.a).n4.x0.f)) {
                setRibbonColorKey(nwb.Aj);
                v25Var.setStrokeColor(0);
                this.q0 = false;
                v25Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) s5b.i(this.g0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                v25Var.b("#".concat(kh6.E(this.g0.gift.num, ',')), true);
                return;
            }
            int v = nwb.v(nwb.w0(nwb.d6, iwbVar), nwb.r1(0.04f, nwb.w0(nwb.G6, iwbVar)));
            setRibbonColorKey(nwb.jk);
            v25Var.setStrokeColor(v);
            this.q0 = true;
            v25Var.setBackdrop(null);
            v25Var.b(kh6.M0(2131750040, null), false);
            return;
        }
        TL_stars.StarGift starGift3 = this.d0;
        if (starGift3 == null) {
            r15 r15Var = this.c0;
            if (r15Var != null) {
                if (r15Var.b() <= 0) {
                    v25Var.setVisibility(8);
                    v25Var.setBackdrop(null);
                    v25Var.setStrokeColor(0);
                    this.q0 = false;
                    return;
                }
                v25Var.setVisibility(0);
                v25Var.setBackdrop(null);
                this.p0 = -1;
                v25Var.a(-2535425, -8229377);
                v25Var.setStrokeColor(0);
                this.q0 = false;
                String a0 = kh6.a0(null, null, 2131749437, Integer.valueOf(this.c0.b()));
                v25Var.b = a0;
                v25Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.i0 || this.k0) {
            v25Var.setVisibility(0);
            setRibbonColorKey(nwb.Aj);
            v25Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) s5b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            v25Var.setStrokeColor(0);
            this.q0 = false;
            v25Var.b("#".concat(kh6.E(this.d0.num, ',')), true);
            return;
        }
        if (this.h0 && starGift3.availability_resale > 0) {
            v25Var.setVisibility(0);
            setRibbonColorKey(nwb.jk);
            v25Var.setStrokeColor(0);
            this.q0 = false;
            v25Var.setBackdrop(null);
            v25Var.b(kh6.M0(2131749981, null), false);
            return;
        }
        if (this.f0) {
            v25Var.setVisibility(0);
            setRibbonColorKey(nwb.Aj);
            v25Var.setStrokeColor(0);
            this.q0 = false;
            v25Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) s5b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            v25Var.b(kh6.a0(null, null, 2131750087, bm.p0(this.d0.availability_issued, 0)), true);
            return;
        }
        boolean z = starGift3.limited;
        if (z && starGift3.availability_remains <= 0) {
            v25Var.setVisibility(0);
            setRibbonColorKey(nwb.Bj);
            v25Var.setStrokeColor(0);
            this.q0 = false;
            v25Var.setBackdrop(null);
            v25Var.b(kh6.M0(2131749916, null), true);
            return;
        }
        if (starGift3.auction) {
            v25Var.setVisibility(0);
            v25Var.setBackdrop(null);
            this.p0 = -1;
            v25Var.a(-2650077, -4227818);
            v25Var.setStrokeColor(0);
            this.q0 = false;
            if (this.d0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                v25Var.b(kh6.M0(2131750085, null), true);
                return;
            } else {
                v25Var.b(kh6.M0(2131750086, null), true);
                return;
            }
        }
        if (starGift3.is_new) {
            v25Var.setVisibility(0);
            setRibbonColorKey(nwb.Aj);
            v25Var.setStrokeColor(0);
            this.q0 = false;
            v25Var.setBackdrop(null);
            v25Var.b(kh6.M0(2131750046, null), true);
            return;
        }
        if (starGift3.require_premium) {
            v25Var.setVisibility(0);
            v25Var.setBackdrop(null);
            this.p0 = -1;
            v25Var.a(-2650077, -4227818);
            v25Var.setStrokeColor(0);
            this.q0 = false;
            v25Var.b(kh6.M0(2131750084, null), true);
            return;
        }
        if (!z) {
            v25Var.setBackdrop(null);
            v25Var.setStrokeColor(0);
            this.q0 = false;
            v25Var.setVisibility(8);
            return;
        }
        v25Var.setVisibility(0);
        setRibbonColorKey(nwb.Aj);
        v25Var.setStrokeColor(0);
        this.q0 = false;
        v25Var.setBackdrop(null);
        v25Var.b(kh6.M0(2131750083, null), true);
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
        v25 v25Var;
        kd kdVar;
        TL_stars.SavedStarGift savedStarGift;
        TL_stars.SavedStarGift savedStarGift2;
        mi2 mi2Var;
        lf0 lf0Var;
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
            if (this.c0 == null) {
                TL_stars.SavedStarGift savedStarGift3 = this.g0;
                if (savedStarGift3 != null && (starGift = savedStarGift3.gift) != null) {
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.title)) {
                        charSequence = this.g0.gift.title;
                        if (TextUtils.isEmpty(charSequence)) {
                        }
                        sb.append(charSequence);
                        textView = this.J;
                        if (textView != null) {
                        }
                        v25Var = this.f;
                        if (v25Var != null) {
                        }
                        kdVar = this.K;
                        if (kdVar != null) {
                        }
                        savedStarGift = this.g0;
                        if (savedStarGift != null) {
                        }
                        savedStarGift2 = this.g0;
                        if (savedStarGift2 != null) {
                        }
                        mi2Var = this.o0;
                        if (mi2Var != null) {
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
                    v25Var = this.f;
                    if (v25Var != null) {
                    }
                    kdVar = this.K;
                    if (kdVar != null) {
                    }
                    savedStarGift = this.g0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.g0;
                    if (savedStarGift2 != null) {
                    }
                    mi2Var = this.o0;
                    if (mi2Var != null) {
                    }
                    accessibilityNodeInfo.setContentDescription(sb.toString());
                }
                TL_stars.StarGift starGift2 = this.d0;
                if (starGift2 != null && (starGift2 instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift2.title)) {
                    charSequence = this.d0.title;
                    if (TextUtils.isEmpty(charSequence)) {
                    }
                    sb.append(charSequence);
                    textView = this.J;
                    if (textView != null) {
                    }
                    v25Var = this.f;
                    if (v25Var != null) {
                    }
                    kdVar = this.K;
                    if (kdVar != null) {
                    }
                    savedStarGift = this.g0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.g0;
                    if (savedStarGift2 != null) {
                    }
                    mi2Var = this.o0;
                    if (mi2Var != null) {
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
                v25Var = this.f;
                if (v25Var != null) {
                }
                kdVar = this.K;
                if (kdVar != null) {
                }
                savedStarGift = this.g0;
                if (savedStarGift != null) {
                }
                savedStarGift2 = this.g0;
                if (savedStarGift2 != null) {
                }
                mi2Var = this.o0;
                if (mi2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.I;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = kh6.M0(2131750144, null);
                }
                sb.append(charSequence);
                textView = this.J;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                v25Var = this.f;
                if (v25Var != null && v25Var.getVisibility() == 0) {
                    text = v25Var.getText();
                    if (!TextUtils.isEmpty(text)) {
                        sb.append(", ");
                        sb.append(text);
                    }
                }
                kdVar = this.K;
                if (kdVar != null && kdVar.getVisibility() == 0 && (textView2 = this.M) != null && textView2.getVisibility() == 0 && !TextUtils.isEmpty(textView2.getText())) {
                    sb.append(", ");
                    sb.append(textView2.getText());
                }
                savedStarGift = this.g0;
                if (savedStarGift != null && savedStarGift.unsaved) {
                    sb.append(", ");
                    sb.append(kh6.M0(2131750152, null));
                }
                savedStarGift2 = this.g0;
                if (savedStarGift2 != null && !(savedStarGift2.gift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift2.name_hidden && (lf0Var = this.n) != null && lf0Var.getVisibility() == 0) {
                    n = gi3.n(this.g0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(n));
                            if (X1 != null) {
                                str = bkc.r(X1);
                            }
                        } else {
                            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-n));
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
                mi2Var = this.o0;
                if (mi2Var != null && mi2Var.a.q) {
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
            v25Var = this.f;
            if (v25Var != null) {
                text = v25Var.getText();
                if (!TextUtils.isEmpty(text)) {
                }
            }
            kdVar = this.K;
            if (kdVar != null) {
                sb.append(", ");
                sb.append(textView2.getText());
            }
            savedStarGift = this.g0;
            if (savedStarGift != null) {
                sb.append(", ");
                sb.append(kh6.M0(2131750152, null));
            }
            savedStarGift2 = this.g0;
            if (savedStarGift2 != null) {
                n = gi3.n(this.g0.from_id);
                if (n != 0) {
                }
            }
            mi2Var = this.o0;
            if (mi2Var != null) {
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

    public void setLiftedOnGlass(boolean z) {
        this.U = z;
    }

    public void setRibbonColor(int i) {
        this.p0 = -1;
        v25 v25Var = this.f;
        v25Var.setColor(i);
        v25Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        v25 v25Var = this.f;
        v25Var.setVisibility(0);
        setRibbonColorKey(nwb.Aj);
        v25Var.setStrokeColor(0);
        this.q0 = false;
        v25Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) s5b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        v25Var.b(kh6.a0(null, null, 2131750087, bm.p0(i, 0)), true);
    }

    @Override // fwb
    public final void updateColors() {
        int w0;
        lf0 lf0Var;
        int w02;
        try {
            boolean o = nwb.I.o();
            if (o != this.w0) {
                this.w0 = o;
                if (this.u0 != 0 && this.L != null && this.M != null && this.x != null) {
                    a();
                }
                TextView textView = this.N;
                if (textView != null) {
                    textView.setTextColor(o ? -1333971 : -2722014);
                }
            }
            v25 v25Var = this.f;
            iwb iwbVar = this.b;
            if (v25Var != null) {
                int i = this.p0;
                if (i >= 0) {
                    x25 x25Var = v25Var.a;
                    ((Paint) x25Var.b).setColor(nwb.w0(i, iwbVar));
                    x25Var.invalidateSelf();
                }
                if (this.q0) {
                    v25Var.setStrokeColor(nwb.v(nwb.w0(nwb.d6, iwbVar), nwb.r1(0.04f, nwb.w0(nwb.G6, iwbVar))));
                }
                v25Var.invalidate();
            }
            if (this.r0 && (lf0Var = this.n) != null && (w02 = nwb.w0(nwb.lk, iwbVar)) != this.s0) {
                this.s0 = w02;
                lf0Var.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
            }
            r25 r25Var = this.e;
            if (r25Var != null) {
                int[] iArr = this.t0;
                if (iArr != null && r25Var.m == iArr && (iArr[0] != (w0 = nwb.w0(nwb.Bj, iwbVar)) || iArr[1] != w0)) {
                    iArr[1] = w0;
                    iArr[0] = w0;
                    r25Var.n = null;
                }
                r25Var.invalidateSelf();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
