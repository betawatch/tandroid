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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class j35 extends FrameLayout implements vxb {
    public static final int[] x0 = {-2781403, -3635939};
    public final mf0 E;
    public FrameLayout.LayoutParams F;
    public final wt8 G;
    public final wt8 H;
    public final TextView I;
    public final TextView J;
    public final kd K;
    public final wb L;
    public final TextView M;
    public final TextView N;
    public z7b O;
    public boolean P;
    public float Q;
    public tub R;
    public tub S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final yxb b;
    public final gn b0;
    public final ama c;
    public h25 c0;
    public final FrameLayout d;
    public TL_stars.StarGift d0;
    public final g35 e;
    public boolean e0;
    public final k35 f;
    public boolean f0;
    public TL_stars.SavedStarGift g0;
    public final ad0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public h25 l0;
    public TLRPC.Document m0;
    public final mf0 n;
    public TL_stars.SavedStarGift n0;
    public yi2 o0;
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

    public j35(int i, yxb yxbVar, Context context) {
        super(context);
        this.Q = -1.0f;
        this.T = new Rect();
        this.b0 = new gn(this, 0L, 320L, f73.h);
        this.p0 = -1;
        this.w0 = cyb.I.o();
        this.a = i;
        this.b = yxbVar;
        r9f.b(this, 0.04f, 1.5f);
        this.c = new ama(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        g35 g35Var = new g35(yxbVar, frameLayout, true);
        this.e = g35Var;
        frameLayout.setBackground(g35Var);
        addView(frameLayout, h3f.e(-1, -1, rv7.D1));
        k35 k35Var = new k35(context);
        this.f = k35Var;
        addView(k35Var, h3f.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.E = mf0Var;
        mf0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = h3f.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(mf0Var, d);
        wt8 wt8Var = new wt8(3, yxbVar, context);
        this.G = wt8Var;
        wt8Var.setImageReceiver(mf0Var.getImageReceiver());
        frameLayout.addView(wt8Var, h3f.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        wt8 wt8Var2 = new wt8(4, yxbVar, context);
        this.H = wt8Var2;
        wt8Var2.setImageReceiver(mf0Var.getImageReceiver());
        frameLayout.addView(wt8Var2, h3f.e(44, 44, 17));
        wt8Var2.setAlpha(0.0f);
        wt8Var2.setScaleX(0.3f);
        wt8Var2.setScaleY(0.3f);
        wt8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i2 = cyb.A6;
        ezb.X(textView, i2, yxbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        TextView l = ct8.l(frameLayout, textView, h3f.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        ezb.X(l, i2, yxbVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, h3f.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        kd kdVar = new kd((byte) 24, context, (Object) this);
        this.K = kdVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(bm.o());
        textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(kdVar, h3f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 13);
        this.L = wbVar;
        wbVar.setBackgroundColor(-16776961);
        kdVar.addView(wbVar, h3f.c(0.0f, 0));
        kdVar.addView(textView2, h3f.e(-2, 26, 17));
        wbVar.setBackground(new o35(cyb.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(cyb.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, h3f.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new ad0((yxb) null);
        mf0 mf0Var2 = new mf0(context);
        this.n = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(20.0f));
        mf0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = h3f.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(mf0Var2, d2);
        this.s = h3f.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = io4.k(context, R.drawable.msg_limit_pin);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, h3f.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, h3f.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, bm.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, h3f.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(bm.o());
        textView4.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, h3f.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        k35Var.setImportantForAccessibility(2);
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
        this.f.setColor(cyb.u0(i, this.b));
        this.p0 = i;
    }

    public final void a() {
        boolean o = cyb.I.o();
        this.w0 = o;
        int i = this.v0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.u0 == 2 ? -4229632 : -2722014;
        this.L.setBackground(new o35(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(cyb.Y(bm.M(10.0f), i));
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.uj));
        hashSet.add(Integer.valueOf(cyb.vj));
        hashSet.add(Integer.valueOf(cyb.dk));
        hashSet.add(Integer.valueOf(cyb.fk));
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(o06 o06Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        kd kdVar;
        float f5;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f6;
        Canvas canvas2 = canvas;
        mf0 mf0Var = this.n;
        mf0 mf0Var2 = this.E;
        k35 k35Var = this.f;
        g35 g35Var = this.e;
        Rect rect = this.T;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        kd kdVar2 = this.K;
        wt8 wt8Var = this.G;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? bm.M(63.0f) * f3 : 0.0f;
        g35Var.setBounds(0, 0, (int) f, (int) f2);
        g35Var.z = this.U ? 0 : cyb.u0(cyb.A8, cyb.a1(this.b));
        g35Var.A = f3;
        g35Var.b(canvas2, f3);
        g35Var.z = 0;
        g35Var.A = 0.0f;
        g35Var.getPadding(rect);
        float X1 = bm.X1(f3, bm.M(80.0f), bm.M(120.0f));
        float f7 = f2 - M;
        mf0Var2.getImageReceiver().i0((f - X1) / 2.0f, (f7 - X1) / 2.0f, X1, X1);
        mf0Var2.getImageReceiver().h(canvas2, null);
        db9 y = mf0Var2.getImageReceiver().y();
        if (y != null && y.l0) {
            o06Var.invalidate();
        }
        if (wt8Var.getVisibility() != 0) {
            f4 = 1.0f;
            kdVar = kdVar2;
            f5 = 0.0f;
        } else {
            if (wt8Var.getAlpha() > 0.0f) {
                canvas2.save();
                canvas2.translate((f - wt8Var.getMeasuredWidth()) / 2.0f, bm.U1(wt8Var.getY(), (f7 - wt8Var.getMeasuredHeight()) / 2.0f, f3));
                f4 = 1.0f;
                kdVar = kdVar2;
                f5 = 0.0f;
                imageView = imageView2;
                tL_starGiftUnique = uniqueStarGift;
                canvas2.saveLayerAlpha(0.0f, 0.0f, wt8Var.getWidth(), wt8Var.getHeight(), (int) (wt8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
                wt8Var.draw(canvas2);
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
                if (mf0Var.getVisibility() == 0 && mf0Var.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(bm.M(2.0f) + rect.left, bm.M(2.0f) + rect.top);
                    mf0Var.draw(canvas2);
                    canvas2.restore();
                }
                if (k35Var.getVisibility() == 0 || k35Var.getAlpha() <= f5) {
                    f6 = f4;
                } else {
                    canvas2.save();
                    canvas2.translate(f - bm.M(f4), bm.M(2.0f));
                    f6 = f4;
                    float U1 = bm.U1(f6, 1.25f, f3);
                    canvas2.scale(U1, U1);
                    canvas2.translate(-k35Var.getWidth(), f5);
                    k35Var.draw(canvas2);
                    canvas2.restore();
                }
                if (tL_starGiftUnique != null) {
                    if (this.R == null) {
                        this.R = new tub(tL_starGiftUnique.title, 20.0f, bm.o());
                    }
                    if (this.S == null) {
                        this.S = new tub(hi6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
                    }
                    tub tubVar = this.R;
                    tubVar.p = f - bm.M(8.0f);
                    float f8 = f6 - f3;
                    tubVar.c((f - this.R.j()) / 2.0f, ((f2 - bm.M(40.0f)) - (this.R.h() / 2.0f)) + (bm.M(50.0f) * f8), f3, -1, canvas);
                    tub tubVar2 = this.S;
                    tubVar2.p = f - bm.M(8.0f);
                    tubVar2.c((f - this.S.j()) / 2.0f, (bm.M(50.0f) * f8) + ((f2 - bm.M(19.0f)) - (this.S.h() / 2.0f)), 0.6f * f3, -1, canvas);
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
        if (mf0Var.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(bm.M(2.0f) + rect.left, bm.M(2.0f) + rect.top);
            mf0Var.draw(canvas2);
            canvas2.restore();
        }
        if (k35Var.getVisibility() == 0) {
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
            yi2 yi2Var = new yi2(21, null, getContext());
            this.o0 = yi2Var;
            yi2Var.b(-1, cyb.X5, cyb.e7);
            this.o0.setDrawUnchecked(false);
            this.d.addView(this.o0, h3f.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new h35(this, z, (byte) 1)).start();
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
            imageView.animate().translationX(z ? bm.M(6.0f) : 0.0f).translationY(z ? bm.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(f73.h).start();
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
        wt8 wt8Var = this.H;
        if (z2) {
            wt8Var.setVisibility(0);
            wt8Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new h35(this, z, (byte) 0)).start();
        } else {
            wt8Var.setVisibility(z ? 0 : 8);
            wt8Var.setAlpha(z ? 1.0f : 0.0f);
            wt8Var.setScaleX(z ? 1.0f : 0.3f);
            wt8Var.setScaleY(z ? 1.0f : 0.3f);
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

    public h25 getPremiumTier() {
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
        z7b z7bVar = this.O;
        ColorFilter colorFilter = null;
        if (z7bVar != null) {
            z7bVar.run();
            this.O = null;
        }
        j(starGift.getDocument(), starGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) d7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        g35 g35Var = this.e;
        g35Var.e(stargiftattributebackdrop);
        g35Var.f((TL_stars.starGiftAttributePattern) d7b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        boolean z8 = starGift.auction;
        int[] iArr = x0;
        yxb yxbVar = this.b;
        if (!z8 || (((z7 = starGift.sold_out) && !this.e0) || (z3 && starGift.availability_resale > 0))) {
            if (!starGift.require_premium || (starGift instanceof TL_stars.TL_starGiftUnique) || (z3 && starGift.availability_resale > 0)) {
                iArr = null;
            }
            g35Var.h(iArr);
        } else if (z7) {
            int i = cyb.vj;
            int[] iArr2 = {cyb.u0(i, yxbVar), cyb.u0(i, yxbVar)};
            this.t0 = iArr2;
            g35Var.h(iArr2);
        } else {
            g35Var.h(iArr);
        }
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        mf0 mf0Var = this.E;
        mf0Var.setTranslationY(0.0f);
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
            sb.append((Object) (i4 <= 0 ? "<0.1%" : fc.K0(i4)));
            textView2.setText(sb.toString());
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 49;
        mf0Var.setLayoutParams(layoutParams);
        int i5 = this.a;
        mf0 mf0Var2 = this.n;
        if (!z4) {
            if ((!z3 || starGift.availability_resale <= 0) && starGift.locked_until_date > ConnectionsManager.getInstance(i5).getCurrentTime()) {
                mf0Var2.setVisibility(0);
                mf0Var2.setLayoutParams(this.s);
                int u0 = cyb.u0(cyb.fk, yxbVar);
                this.s0 = u0;
                mf0Var2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                this.r0 = true;
                mf0Var2.setImageResource(R.drawable.mini_gift_lock);
                int i6 = (z5 || z4) ? 0 : 8;
                TextView textView3 = this.M;
                textView3.setVisibility(i6);
                textView3.setTextSize(1, 12.0f);
                wb wbVar = this.L;
                if (!z) {
                    textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                    textView3.setText(hi6.M0(2131749856, null));
                    int s = stargiftattributebackdrop != null ? cyb.s(stargiftattributebackdrop.center_color | (-16777216), cyb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 1090519039;
                    this.u0 = (byte) 0;
                    int M = bm.M(13.0f);
                    int s2 = cyb.s(s, 822083583);
                    int i7 = s;
                    wbVar.setBackground(cyb.g0(M, M, M, M, i7, s2, s2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = bm.M(10.0f);
                    int s3 = cyb.s(i7, 822083583);
                    imageView.setBackground(cyb.g0(M2, M2, M2, M2, i7, s3, s3));
                } else if (z4) {
                    textView3.setPadding(bm.M(8.0f), 0, bm.M(10.0f), 0);
                    int s4 = cyb.s(stargiftattributebackdrop.center_color | (-16777216), cyb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    if (v18.p(starGift)) {
                        jk jkVar = jk.b;
                        ip2[] ip2VarArr = new ip2[1];
                        b = 0;
                        textView3.setText(j9b.u1(j9b.Y0(true, "XTR " + ((Object) j9b.I0(ik.j(starGift.getResellAmount(jkVar).b, jkVar).q(), 1.0f, ',')), 1.2f, ip2VarArr), true));
                        ip2 ip2Var = ip2VarArr[0];
                        if (ip2Var != null) {
                            float M3 = bm.M(0.5f);
                            ip2Var.r = 0.0f;
                            ip2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(j9b.U0("XTR ".concat(hi6.E(starGift.getResellStars(), ','))));
                    }
                    this.u0 = b;
                    wbVar.setBackground(new o35(1895825407, s4, z5));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(cyb.Y(bm.M(10.0f), s4));
                    textView2.setBackground(cyb.Y(bm.M(9.0f), s4));
                } else {
                    textView3.setPadding(bm.M(8.0f), 0, bm.M(10.0f), 0);
                    if (z3) {
                        long j2 = starGift.availability_resale;
                        if (j2 > 0) {
                            j = starGift.resell_min_stars;
                            if (j2 > 1 && j < lj7.s1(i5).n4.p.f()) {
                                z6 = true;
                                if (starGift.auction) {
                                    textView = textView3;
                                    if (starGift.availability_resale == 0) {
                                        textView.setText(hi6.M0(starGift.sold_out ? 2131750287 : 2131750288, null));
                                        this.u0 = (byte) 1;
                                        this.v0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                        a();
                                        textView2.setBackground(cyb.Y(bm.M(9.0f), stargiftattributebackdrop == null ? cyb.s(stargiftattributebackdrop.center_color | (-16777216), cyb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(hi6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(j9b.c1(false, sb2.toString(), 0.71f, null));
                                this.u0 = (byte) 1;
                                this.v0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                a();
                                textView2.setBackground(cyb.Y(bm.M(9.0f), stargiftattributebackdrop == null ? cyb.s(stargiftattributebackdrop.center_color | (-16777216), cyb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (starGift.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(hi6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(j9b.c1(false, sb22.toString(), 0.71f, null));
                            this.u0 = (byte) 1;
                            this.v0 = starGift instanceof TL_stars.TL_starGiftUnique;
                            a();
                            textView2.setBackground(cyb.Y(bm.M(9.0f), stargiftattributebackdrop == null ? cyb.s(stargiftattributebackdrop.center_color | (-16777216), cyb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && starGift.can_upgrade) ? starGift.upgrade_stars : 0L) + starGift.stars;
                    z6 = false;
                    if (starGift.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(hi6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(j9b.c1(false, sb222.toString(), 0.71f, null));
                    this.u0 = (byte) 1;
                    this.v0 = starGift instanceof TL_stars.TL_starGiftUnique;
                    a();
                    textView2.setBackground(cyb.Y(bm.M(9.0f), stargiftattributebackdrop == null ? cyb.s(stargiftattributebackdrop.center_color | (-16777216), cyb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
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
        mf0Var2.setColorFilter(colorFilter);
        this.r0 = false;
        mf0Var2.setVisibility(8);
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

    public final boolean i(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
        int i;
        byte b;
        byte b2;
        z7b z7bVar = this.O;
        if (z7bVar != null) {
            z7bVar.run();
            this.O = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) d7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        g35 g35Var = this.e;
        g35Var.e(stargiftattributebackdrop);
        g35Var.f((TL_stars.starGiftAttributePattern) d7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        g35Var.h(null);
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        mf0 mf0Var = this.E;
        mf0Var.setTranslationY(0.0f);
        wt8 wt8Var = this.G;
        wt8Var.I = true;
        wt8Var.J = false;
        wt8Var.invalidate();
        wt8Var.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(cyb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        wt8 wt8Var2 = this.H;
        wt8Var2.I = true;
        wt8Var2.J = false;
        wt8Var2.invalidate();
        wt8Var2.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(cyb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        int i2 = savedStarGift.gift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        FrameLayout frameLayout = this.w;
        if (stargiftattributebackdrop != null) {
            i = -16777216;
            frameLayout.setBackground(cyb.H(bm.M(20.0f), cyb.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            i = -16777216;
            int M = bm.M(20.0f);
            int i3 = cyb.xi;
            yxb yxbVar = this.b;
            ezb.B(frameLayout, cyb.H(M, cyb.u0(i3, yxbVar)), ezb.M(i3), yxbVar);
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 17;
        mf0Var.setLayoutParams(layoutParams);
        if (this.n0 == savedStarGift) {
            wt8Var.setVisibility(0);
            wt8Var.animate().alpha(savedStarGift.unsaved ? 1.0f : 0.0f).scaleX(savedStarGift.unsaved ? 1.0f : 0.4f).scaleY(savedStarGift.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(f73.h).withEndAction(new ri4(this, savedStarGift, (byte) 15)).start();
        } else {
            wt8Var.setAlpha(savedStarGift.unsaved ? 1.0f : 0.0f);
            wt8Var.setScaleX(savedStarGift.unsaved ? 1.0f : 0.4f);
            wt8Var.setScaleY(savedStarGift.unsaved ? 1.0f : 0.4f);
            wt8Var.setVisibility(savedStarGift.unsaved ? 0 : 8);
        }
        boolean z3 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        mf0 mf0Var2 = this.n;
        mf0Var2.setColorFilter(null);
        this.r0 = false;
        mf0Var2.setLayoutParams(this.r);
        int i4 = this.a;
        if (z3 && savedStarGift.name_hidden) {
            mf0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            mf0Var2.setVisibility(0);
            lp2 a = d9b.a(44, "anonymous");
            int M2 = bm.M(16.0f);
            int M3 = bm.M(16.0f);
            a.e = M2;
            a.f = M3;
            mf0Var2.setImageDrawable(a);
        } else {
            long n = si3.n(savedStarGift.from_id);
            ad0 ad0Var = this.h;
            if (n > 0) {
                TLRPC.User X1 = lj7.s1(i4).X1(Long.valueOf(n));
                if (X1 != null) {
                    mf0Var2.setVisibility(0);
                    ad0Var.q(X1);
                    mf0Var2.g(X1, ad0Var);
                } else {
                    mf0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat M0 = lj7.s1(i4).M0(Long.valueOf(-n));
                if (M0 != null) {
                    mf0Var2.setVisibility(0);
                    ad0Var.p(M0);
                    mf0Var2.g(M0, ad0Var);
                } else {
                    mf0Var2.setVisibility(8);
                }
            }
        }
        wb wbVar = this.L;
        kd kdVar = this.K;
        TextView textView = this.M;
        if (stargiftattributebackdrop == null || savedStarGift.gift.resell_amount == null) {
            if (z) {
                textView.setVisibility(8);
                this.F.topMargin = bm.M(12.0f);
                this.F.bottomMargin = bm.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams2 = this.F;
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = 0;
            }
            if (z3) {
                textView.setPadding(bm.M(8.0f), b, bm.M(8.0f), b);
                zu2.p(12.0f, 1, 2131750007, textView, null);
                b2 = b;
            } else {
                textView.setPadding(bm.M(8.0f), b, bm.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift = savedStarGift.gift;
                long j = starGift.stars;
                long j2 = savedStarGift.convert_stars;
                if (j2 <= 0) {
                    j2 = starGift.convert_stars;
                }
                String concat = "XTR ".concat(hi6.E(Math.max(j, j2), ','));
                b2 = 0;
                textView.setText(j9b.c1(false, concat, 0.66f, null));
            }
            if (z3) {
                this.u0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new o35(1090519039));
                imageView.setBackground(cyb.Y(bm.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.u0 = (byte) 2;
                this.v0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) kdVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) kdVar.getLayoutParams()).topMargin = bm.M(103.0f);
        } else {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams3 = this.F;
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
            textView.setPadding(bm.M(8.0f), 0, bm.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            ip2[] ip2VarArr = new ip2[1];
            boolean p = v18.p(savedStarGift.gift);
            TL_stars.StarGift starGift2 = savedStarGift.gift;
            jk jkVar = jk.b;
            if (p) {
                textView.setText(j9b.u1(j9b.Y0(true, "XTR " + ((Object) j9b.I0(ik.j(starGift2 == null ? 0L : starGift2.getResellAmount(jkVar).b, jkVar).q(), 1.0f, ',')), 1.2f, ip2VarArr), true));
            } else if (starGift2.resale_ton_only && si3.n(starGift2.owner_id) == dlc.h(i4).e()) {
                textView.setText(j9b.u1(j9b.Y0(true, "XTR " + ((Object) j9b.I0(savedStarGift.gift.getResellAmount(jkVar).q(), 1.0f, ',')), 1.2f, ip2VarArr), true));
            } else {
                textView.setText(j9b.V0("XTR ".concat(hi6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, ip2VarArr));
            }
            ip2 ip2Var = ip2VarArr[0];
            if (ip2Var != null) {
                float M4 = bm.M(0.5f);
                ip2Var.r = 0.0f;
                ip2Var.s = M4;
            }
            int s = cyb.s(stargiftattributebackdrop.center_color | i, cyb.p1(0.55f, stargiftattributebackdrop.pattern_color | i));
            this.u0 = (byte) 0;
            wbVar.setBackground(new o35(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(cyb.Y(bm.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) kdVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) kdVar.getLayoutParams()).topMargin = bm.M(79.0f);
        }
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
        d(savedStarGift.pinned_to_top && (!z3 || savedStarGift.name_hidden), savedStarGift2 == savedStarGift);
        l();
        return savedStarGift2 == savedStarGift;
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        mf0 mf0Var = this.E;
        if (document == null) {
            mf0Var.c();
            this.m0 = null;
        } else {
            if (this.m0 == document) {
                return;
            }
            this.m0 = document;
            TLRPC.PhotoSize x = wf4.x(document.thumbs, bm.M(100.0f), false, null, false);
            mf0Var.k(st5.b(document), "80_80_nolimit_pcache", st5.c(x, document), "80_80_nolimit_pcache", ks3.f(document, cyb.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.Q != f) {
            this.Q = f;
            TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uniqueStarGift == null ? null : (TL_stars.starGiftAttributeBackdrop) d7b.i(uniqueStarGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            int i = stargiftattributebackdrop == null ? -11184811 : stargiftattributebackdrop.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            mf0 mf0Var = this.E;
            mf0Var.setColorFilter(colorMatrixColorFilter);
            mf0Var.getImageReceiver().v0 = f == 0.0f;
            if (f > 0.0f) {
                mf0Var.getImageReceiver().x0();
                db9 y = mf0Var.getImageReceiver().y();
                if (y != null) {
                    y.J(0, false, false);
                }
            }
            mf0Var.invalidate();
        }
        if (this.P != z) {
            this.P = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? hi6.M0(2131742656, null) : "#".concat(hi6.E(r2.num, ','));
                k35 k35Var = this.f;
                if (!z2) {
                    k35Var.b(M0, true);
                    return;
                }
                k35Var.getClass();
                k35Var.b = M0;
                k35Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        TL_stars.SavedStarGift savedStarGift = this.g0;
        k35 k35Var = this.f;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
                if (!starGift.limited) {
                    k35Var.setBackdrop(null);
                    k35Var.setVisibility(8);
                    return;
                }
                k35Var.setVisibility(0);
                setRibbonColorKey(cyb.uj);
                k35Var.setStrokeColor(0);
                this.q0 = false;
                k35Var.setBackdrop(null);
                k35Var.b(hi6.a0(null, null, 2131750084, bm.p0(this.g0.gift.availability_total, 0)), true);
                return;
            }
            k35Var.setVisibility(0);
            if (this.g0.gift.resell_amount == null) {
                setRibbonColorKey(cyb.uj);
                k35Var.setStrokeColor(0);
                this.q0 = false;
                k35Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) d7b.i(this.g0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                k35Var.b("#".concat(hi6.E(this.g0.gift.num, ',')), true);
                return;
            }
            int i = cyb.X5;
            yxb yxbVar = this.b;
            int s = cyb.s(cyb.u0(i, yxbVar), cyb.p1(0.04f, cyb.u0(cyb.A6, yxbVar)));
            setRibbonColorKey(cyb.dk);
            k35Var.setStrokeColor(s);
            this.q0 = true;
            k35Var.setBackdrop(null);
            k35Var.b(hi6.M0(2131750037, null), false);
            return;
        }
        TL_stars.StarGift starGift2 = this.d0;
        if (starGift2 == null) {
            h25 h25Var = this.c0;
            if (h25Var != null) {
                if (h25Var.b() <= 0) {
                    k35Var.setVisibility(8);
                    k35Var.setBackdrop(null);
                    k35Var.setStrokeColor(0);
                    this.q0 = false;
                    return;
                }
                k35Var.setVisibility(0);
                k35Var.setBackdrop(null);
                this.p0 = -1;
                k35Var.a(-2535425, -8229377);
                k35Var.setStrokeColor(0);
                this.q0 = false;
                String a0 = hi6.a0(null, null, 2131749420, Integer.valueOf(this.c0.b()));
                k35Var.b = a0;
                k35Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.i0 || this.k0) {
            k35Var.setVisibility(0);
            setRibbonColorKey(cyb.uj);
            k35Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) d7b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            k35Var.setStrokeColor(0);
            this.q0 = false;
            k35Var.b("#".concat(hi6.E(this.d0.num, ',')), true);
            return;
        }
        if (this.h0 && starGift2.availability_resale > 0) {
            k35Var.setVisibility(0);
            setRibbonColorKey(cyb.dk);
            k35Var.setStrokeColor(0);
            this.q0 = false;
            k35Var.setBackdrop(null);
            k35Var.b(hi6.M0(2131749978, null), false);
            return;
        }
        if (this.f0) {
            k35Var.setVisibility(0);
            setRibbonColorKey(cyb.uj);
            k35Var.setStrokeColor(0);
            this.q0 = false;
            k35Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) d7b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            k35Var.b(hi6.a0(null, null, 2131750084, bm.p0(this.d0.availability_issued, 0)), true);
            return;
        }
        boolean z = starGift2.limited;
        if (z && starGift2.availability_remains <= 0) {
            k35Var.setVisibility(0);
            setRibbonColorKey(cyb.vj);
            k35Var.setStrokeColor(0);
            this.q0 = false;
            k35Var.setBackdrop(null);
            k35Var.b(hi6.M0(2131749913, null), true);
            return;
        }
        if (starGift2.auction) {
            k35Var.setVisibility(0);
            k35Var.setBackdrop(null);
            this.p0 = -1;
            k35Var.a(-2650077, -4227818);
            k35Var.setStrokeColor(0);
            this.q0 = false;
            if (this.d0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                k35Var.b(hi6.M0(2131750082, null), true);
                return;
            } else {
                k35Var.b(hi6.M0(2131750083, null), true);
                return;
            }
        }
        if (starGift2.is_new) {
            k35Var.setVisibility(0);
            setRibbonColorKey(cyb.uj);
            k35Var.setStrokeColor(0);
            this.q0 = false;
            k35Var.setBackdrop(null);
            k35Var.b(hi6.M0(2131750043, null), true);
            return;
        }
        if (starGift2.require_premium) {
            k35Var.setVisibility(0);
            k35Var.setBackdrop(null);
            this.p0 = -1;
            k35Var.a(-2650077, -4227818);
            k35Var.setStrokeColor(0);
            this.q0 = false;
            k35Var.b(hi6.M0(2131750081, null), true);
            return;
        }
        if (!z) {
            k35Var.setBackdrop(null);
            k35Var.setStrokeColor(0);
            this.q0 = false;
            k35Var.setVisibility(8);
            return;
        }
        k35Var.setVisibility(0);
        setRibbonColorKey(cyb.uj);
        k35Var.setStrokeColor(0);
        this.q0 = false;
        k35Var.setBackdrop(null);
        k35Var.b(hi6.M0(2131750080, null), true);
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
        k35 k35Var;
        kd kdVar;
        TL_stars.SavedStarGift savedStarGift;
        TL_stars.SavedStarGift savedStarGift2;
        yi2 yi2Var;
        mf0 mf0Var;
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
                        k35Var = this.f;
                        if (k35Var != null) {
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
                        yi2Var = this.o0;
                        if (yi2Var != null) {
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
                    k35Var = this.f;
                    if (k35Var != null) {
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
                    yi2Var = this.o0;
                    if (yi2Var != null) {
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
                    k35Var = this.f;
                    if (k35Var != null) {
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
                    yi2Var = this.o0;
                    if (yi2Var != null) {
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
                k35Var = this.f;
                if (k35Var != null) {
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
                yi2Var = this.o0;
                if (yi2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.I;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = hi6.M0(2131750141, null);
                }
                sb.append(charSequence);
                textView = this.J;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                k35Var = this.f;
                if (k35Var != null && k35Var.getVisibility() == 0) {
                    text = k35Var.getText();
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
                    sb.append(hi6.M0(2131750149, null));
                }
                savedStarGift2 = this.g0;
                if (savedStarGift2 != null && !(savedStarGift2.gift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift2.name_hidden && (mf0Var = this.n) != null && mf0Var.getVisibility() == 0) {
                    n = si3.n(this.g0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(n));
                            if (X1 != null) {
                                str = rlc.r(X1);
                            }
                        } else {
                            TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-n));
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
                yi2Var = this.o0;
                if (yi2Var != null && yi2Var.a.q) {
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
            k35Var = this.f;
            if (k35Var != null) {
                text = k35Var.getText();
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
                sb.append(hi6.M0(2131750149, null));
            }
            savedStarGift2 = this.g0;
            if (savedStarGift2 != null) {
                n = si3.n(this.g0.from_id);
                if (n != 0) {
                }
            }
            yi2Var = this.o0;
            if (yi2Var != null) {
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
        k35 k35Var = this.f;
        k35Var.setColor(i);
        k35Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        k35 k35Var = this.f;
        k35Var.setVisibility(0);
        setRibbonColorKey(cyb.uj);
        k35Var.setStrokeColor(0);
        this.q0 = false;
        k35Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) d7b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        k35Var.b(hi6.a0(null, null, 2131750084, bm.p0(i, 0)), true);
    }

    @Override // vxb
    public final void updateColors() {
        int u0;
        mf0 mf0Var;
        int u02;
        try {
            boolean o = cyb.I.o();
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
            k35 k35Var = this.f;
            yxb yxbVar = this.b;
            if (k35Var != null) {
                int i = this.p0;
                if (i >= 0) {
                    m35 m35Var = k35Var.a;
                    ((Paint) m35Var.b).setColor(cyb.u0(i, yxbVar));
                    m35Var.invalidateSelf();
                }
                if (this.q0) {
                    k35Var.setStrokeColor(cyb.s(cyb.u0(cyb.X5, yxbVar), cyb.p1(0.04f, cyb.u0(cyb.A6, yxbVar))));
                }
                k35Var.invalidate();
            }
            if (this.r0 && (mf0Var = this.n) != null && (u02 = cyb.u0(cyb.fk, yxbVar)) != this.s0) {
                this.s0 = u02;
                mf0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            g35 g35Var = this.e;
            if (g35Var != null) {
                int[] iArr = this.t0;
                if (iArr != null && g35Var.m == iArr && (iArr[0] != (u0 = cyb.u0(cyb.vj, yxbVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    g35Var.n = null;
                }
                g35Var.invalidateSelf();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
