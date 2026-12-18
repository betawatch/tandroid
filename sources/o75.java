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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class o75 extends FrameLayout implements c6c {
    public static final int[] A0 = {-2781403, -3635939};
    public final xf0 H;
    public FrameLayout.LayoutParams I;
    public final r09 J;
    public final r09 K;
    public final TextView L;
    public final TextView M;
    public final ld N;
    public final wb O;
    public final TextView P;
    public final TextView Q;
    public wfb R;
    public boolean S;
    public float T;
    public y2c U;
    public y2c V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final f6c b;
    public boolean b0;
    public final bua c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final l75 e;
    public final hn e0;
    public final p75 f;
    public m65 f0;
    public TL_stars.StarGift g0;
    public final ld0 h;
    public boolean h0;
    public boolean i0;
    public TL_stars.SavedStarGift j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final xf0 n;
    public boolean n0;
    public m65 o0;
    public TLRPC.Document p0;
    public TL_stars.SavedStarGift q0;
    public final FrameLayout.LayoutParams r;
    public ck2 r0;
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

    public o75(int i, f6c f6cVar, Context context) {
        super(context);
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new hn(this, 0L, 320L, i83.h);
        this.s0 = -1;
        this.z0 = j6c.I.o();
        this.a = i;
        this.b = f6cVar;
        nkf.b(this, 0.04f, 1.5f);
        this.c = new bua(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        l75 l75Var = new l75(f6cVar, frameLayout, true);
        this.e = l75Var;
        frameLayout.setBackground(l75Var);
        addView(frameLayout, zdf.e(-1, -1, v18.D1));
        p75 p75Var = new p75(context);
        this.f = p75Var;
        addView(p75Var, zdf.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        this.H = xf0Var;
        xf0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = zdf.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(xf0Var, d);
        r09 r09Var = new r09(3, f6cVar, context);
        this.J = r09Var;
        r09Var.setImageReceiver(xf0Var.getImageReceiver());
        frameLayout.addView(r09Var, zdf.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        r09 r09Var2 = new r09(4, f6cVar, context);
        this.K = r09Var2;
        r09Var2.setImageReceiver(xf0Var.getImageReceiver());
        frameLayout.addView(r09Var2, zdf.e(44, 44, 17));
        r09Var2.setAlpha(0.0f);
        r09Var2.setScaleX(0.3f);
        r09Var2.setScaleY(0.3f);
        r09Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i2 = j6c.A6;
        m7c.X(textView, i2, f6cVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        TextView l = wz8.l(frameLayout, textView, zdf.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = l;
        m7c.X(l, i2, f6cVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, zdf.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        ld ldVar = new ld((byte) 24, context, (Object) this);
        this.N = ldVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(cm.o());
        textView2.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(ldVar, zdf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 13);
        this.O = wbVar;
        wbVar.setBackgroundColor(-16776961);
        ldVar.addView(wbVar, zdf.c(0.0f, 0));
        ldVar.addView(textView2, zdf.e(-2, 26, 17));
        wbVar.setBackground(new t75(j6c.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(j6c.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, zdf.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new ld0((f6c) null);
        xf0 xf0Var2 = new xf0(context);
        this.n = xf0Var2;
        xf0Var2.setRoundRadius(cm.M(20.0f));
        xf0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = zdf.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(xf0Var2, d2);
        this.s = zdf.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView l2 = nk4.l(context, R.drawable.msg_limit_pin);
        l2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        l2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(l2, zdf.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, zdf.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, cm.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, zdf.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(cm.o());
        textView4.setPadding(cm.M(5.0f), 0, cm.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, zdf.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        p75Var.setImportantForAccessibility(2);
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
        this.f.setColor(j6c.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        boolean o = j6c.I.o();
        this.z0 = o;
        int i = this.y0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.x0 == 2 ? -4229632 : -2722014;
        this.O.setBackground(new t75(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(j6c.Y(cm.M(10.0f), i));
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.uj));
        hashSet.add(Integer.valueOf(j6c.vj));
        hashSet.add(Integer.valueOf(j6c.dk));
        hashSet.add(Integer.valueOf(j6c.fk));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(u56 u56Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        ld ldVar;
        float f5;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f6;
        Canvas canvas2 = canvas;
        xf0 xf0Var = this.n;
        xf0 xf0Var2 = this.H;
        p75 p75Var = this.f;
        l75 l75Var = this.e;
        Rect rect = this.W;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        ld ldVar2 = this.N;
        r09 r09Var = this.J;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? cm.M(63.0f) * f3 : 0.0f;
        l75Var.setBounds(0, 0, (int) f, (int) f2);
        l75Var.z = this.a0 ? 0 : j6c.u0(j6c.A8, j6c.a1(this.b));
        l75Var.A = f3;
        l75Var.b(canvas2, f3);
        l75Var.z = 0;
        l75Var.A = 0.0f;
        l75Var.getPadding(rect);
        float X1 = cm.X1(f3, cm.M(80.0f), cm.M(120.0f));
        float f7 = f2 - M;
        xf0Var2.getImageReceiver().h0((f - X1) / 2.0f, (f7 - X1) / 2.0f, X1, X1);
        xf0Var2.getImageReceiver().g(canvas2);
        bi9 x = xf0Var2.getImageReceiver().x();
        if (x != null && x.m0) {
            u56Var.invalidate();
        }
        if (r09Var.getVisibility() != 0) {
            f4 = 1.0f;
            ldVar = ldVar2;
            f5 = 0.0f;
        } else {
            if (r09Var.getAlpha() > 0.0f) {
                canvas2.save();
                canvas2.translate((f - r09Var.getMeasuredWidth()) / 2.0f, cm.U1(r09Var.getY(), (f7 - r09Var.getMeasuredHeight()) / 2.0f, f3));
                f4 = 1.0f;
                ldVar = ldVar2;
                f5 = 0.0f;
                imageView = imageView2;
                tL_starGiftUnique = uniqueStarGift;
                canvas2.saveLayerAlpha(0.0f, 0.0f, r09Var.getWidth(), r09Var.getHeight(), (int) (r09Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
                r09Var.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
                if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(cm.M(2.0f) + rect.left, cm.M(2.0f) + rect.top);
                    canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
                    frameLayout.draw(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                }
                if (xf0Var.getVisibility() == 0 && xf0Var.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(cm.M(2.0f) + rect.left, cm.M(2.0f) + rect.top);
                    xf0Var.draw(canvas2);
                    canvas2.restore();
                }
                if (p75Var.getVisibility() == 0 || p75Var.getAlpha() <= f5) {
                    f6 = f4;
                } else {
                    canvas2.save();
                    canvas2.translate(f - cm.M(f4), cm.M(2.0f));
                    f6 = f4;
                    float U1 = cm.U1(f6, 1.25f, f3);
                    canvas2.scale(U1, U1);
                    canvas2.translate(-p75Var.getWidth(), f5);
                    p75Var.draw(canvas2);
                    canvas2.restore();
                }
                if (tL_starGiftUnique != null) {
                    if (this.U == null) {
                        this.U = new y2c(tL_starGiftUnique.title, 20.0f, cm.o());
                    }
                    if (this.V == null) {
                        this.V = new y2c(on6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
                    }
                    y2c y2cVar = this.U;
                    y2cVar.p = f - cm.M(8.0f);
                    float f8 = f6 - f3;
                    y2cVar.c((f - this.U.j()) / 2.0f, ((f2 - cm.M(40.0f)) - (this.U.h() / 2.0f)) + (cm.M(50.0f) * f8), f3, -1, canvas);
                    y2c y2cVar2 = this.V;
                    y2cVar2.p = f - cm.M(8.0f);
                    y2cVar2.c((f - this.V.j()) / 2.0f, (cm.M(50.0f) * f8) + ((f2 - cm.M(19.0f)) - (this.V.h() / 2.0f)), 0.6f * f3, -1, canvas);
                    canvas2 = canvas;
                }
                if (ldVar != null && ldVar.getVisibility() == 0) {
                    canvas2.save();
                    canvas2.translate(ldVar.getX(), ldVar.getY());
                    canvas.saveLayerAlpha(0.0f, 0.0f, ldVar.getWidth(), ldVar.getHeight(), (int) (ldVar.getAlpha() * (f6 - f3) * 255.0f), 31);
                    canvas2 = canvas;
                    ldVar.draw(canvas2);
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
            ldVar = ldVar2;
            f5 = 0.0f;
        }
        imageView = imageView2;
        tL_starGiftUnique = uniqueStarGift;
        if (frameLayout.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(cm.M(2.0f) + rect.left, cm.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (xf0Var.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(cm.M(2.0f) + rect.left, cm.M(2.0f) + rect.top);
            xf0Var.draw(canvas2);
            canvas2.restore();
        }
        if (p75Var.getVisibility() == 0) {
        }
        f6 = f4;
        if (tL_starGiftUnique != null) {
        }
        if (ldVar != null) {
            canvas2.save();
            canvas2.translate(ldVar.getX(), ldVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, ldVar.getWidth(), ldVar.getHeight(), (int) (ldVar.getAlpha() * (f6 - f3) * 255.0f), 31);
            canvas2 = canvas;
            ldVar.draw(canvas2);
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
            ck2 ck2Var = new ck2(21, null, getContext());
            this.r0 = ck2Var;
            ck2Var.b(-1, j6c.X5, j6c.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, zdf.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new m75(this, z, (byte) 1)).start();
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
        float d = this.e0.d(this.d0);
        if (d > 0.0f) {
            this.c.a(canvas, d);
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
        this.e.g(z, z2);
        ImageView imageView = this.x;
        if (z2) {
            imageView.animate().translationX(z ? cm.M(6.0f) : 0.0f).translationY(z ? cm.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(i83.h).start();
            return;
        }
        imageView.animate().cancel();
        imageView.setTranslationX(z ? cm.M(6.0f) : 0.0f);
        imageView.setTranslationY(z ? cm.M(6.0f) : 0.0f);
    }

    public final void g(boolean z, boolean z2) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        r09 r09Var = this.K;
        if (z2) {
            r09Var.setVisibility(0);
            r09Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new m75(this, z, (byte) 0)).start();
        } else {
            r09Var.setVisibility(z ? 0 : 8);
            r09Var.setAlpha(z ? 1.0f : 0.0f);
            r09Var.setScaleX(z ? 1.0f : 0.3f);
            r09Var.setScaleY(z ? 1.0f : 0.3f);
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

    public m65 getPremiumTier() {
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
        wfb wfbVar = this.R;
        ColorFilter colorFilter = null;
        if (wfbVar != null) {
            wfbVar.run();
            this.R = null;
        }
        j(starGift.getDocument(), starGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) afb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        l75 l75Var = this.e;
        l75Var.e(stargiftattributebackdrop);
        l75Var.f((TL_stars.starGiftAttributePattern) afb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        boolean z8 = starGift.auction;
        int[] iArr = A0;
        f6c f6cVar = this.b;
        if (!z8 || (((z7 = starGift.sold_out) && !this.h0) || (z3 && starGift.availability_resale > 0))) {
            if (!starGift.require_premium || (starGift instanceof TL_stars.TL_starGiftUnique) || (z3 && starGift.availability_resale > 0)) {
                iArr = null;
            }
            l75Var.h(iArr);
        } else if (z7) {
            int i = j6c.vj;
            int[] iArr2 = {j6c.u0(i, f6cVar), j6c.u0(i, f6cVar)};
            this.w0 = iArr2;
            l75Var.h(iArr2);
        } else {
            l75Var.h(iArr);
        }
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        xf0 xf0Var = this.H;
        xf0Var.setTranslationY(0.0f);
        this.J.setVisibility(8);
        int i2 = starGift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        int i3 = z5 ? 0 : 8;
        TextView textView2 = this.y;
        textView2.setVisibility(i3);
        textView2.setTranslationX(starGift.resale_ton_only ? cm.M(23.0f) : 0.0f);
        textView2.setTranslationY(starGift.resale_ton_only ? cm.M(1.0f) : 0.0f);
        if (z5) {
            StringBuilder sb = new StringBuilder("+");
            int i4 = starGift.craft_chance_permille;
            sb.append((Object) (i4 <= 0 ? "<0.1%" : fc.R0(i4)));
            textView2.setText(sb.toString());
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 49;
        xf0Var.setLayoutParams(layoutParams);
        int i5 = this.a;
        xf0 xf0Var2 = this.n;
        if (!z4) {
            if ((!z3 || starGift.availability_resale <= 0) && starGift.locked_until_date > ConnectionsManager.getInstance(i5).getCurrentTime()) {
                xf0Var2.setVisibility(0);
                xf0Var2.setLayoutParams(this.s);
                int u0 = j6c.u0(j6c.fk, f6cVar);
                this.v0 = u0;
                xf0Var2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                this.u0 = true;
                xf0Var2.setImageResource(R.drawable.mini_gift_lock);
                int i6 = (z5 || z4) ? 0 : 8;
                TextView textView3 = this.P;
                textView3.setVisibility(i6);
                textView3.setTextSize(1, 12.0f);
                wb wbVar = this.O;
                if (!z) {
                    textView3.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
                    textView3.setText(on6.M0(2131749832, null));
                    int s = stargiftattributebackdrop != null ? j6c.s(stargiftattributebackdrop.center_color | (-16777216), j6c.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 1090519039;
                    this.x0 = (byte) 0;
                    int M = cm.M(13.0f);
                    int s2 = j6c.s(s, 822083583);
                    int i7 = s;
                    wbVar.setBackground(j6c.g0(M, M, M, M, i7, s2, s2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = cm.M(10.0f);
                    int s3 = j6c.s(i7, 822083583);
                    imageView.setBackground(j6c.g0(M2, M2, M2, M2, i7, s3, s3));
                } else if (z4) {
                    textView3.setPadding(cm.M(8.0f), 0, cm.M(10.0f), 0);
                    int s4 = j6c.s(stargiftattributebackdrop.center_color | (-16777216), j6c.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    if (j88.p(starGift)) {
                        kk kkVar = kk.b;
                        mq2[] mq2VarArr = new mq2[1];
                        b = 0;
                        textView3.setText(fhb.B1(fhb.f1(true, "XTR " + ((Object) fhb.P0(jk.j(starGift.getResellAmount(kkVar).b, kkVar).q(), 1.0f, ',')), 1.2f, mq2VarArr), true));
                        mq2 mq2Var = mq2VarArr[0];
                        if (mq2Var != null) {
                            float M3 = cm.M(0.5f);
                            mq2Var.r = 0.0f;
                            mq2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(fhb.b1("XTR ".concat(on6.E(starGift.getResellStars(), ','))));
                    }
                    this.x0 = b;
                    wbVar.setBackground(new t75(1895825407, s4, z5));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(j6c.Y(cm.M(10.0f), s4));
                    textView2.setBackground(j6c.Y(cm.M(9.0f), s4));
                } else {
                    textView3.setPadding(cm.M(8.0f), 0, cm.M(10.0f), 0);
                    if (z3) {
                        long j2 = starGift.availability_resale;
                        if (j2 > 0) {
                            j = starGift.resell_min_stars;
                            if (j2 > 1 && j < ep7.s1(i5).q4.p.f()) {
                                z6 = true;
                                if (starGift.auction) {
                                    textView = textView3;
                                    if (starGift.availability_resale == 0) {
                                        textView.setText(on6.M0(starGift.sold_out ? 2131750263 : 2131750264, null));
                                        this.x0 = (byte) 1;
                                        this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                        a();
                                        textView2.setBackground(j6c.Y(cm.M(9.0f), stargiftattributebackdrop == null ? j6c.s(stargiftattributebackdrop.center_color | (-16777216), j6c.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(on6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(fhb.j1(false, sb2.toString(), 0.71f, null));
                                this.x0 = (byte) 1;
                                this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                a();
                                textView2.setBackground(j6c.Y(cm.M(9.0f), stargiftattributebackdrop == null ? j6c.s(stargiftattributebackdrop.center_color | (-16777216), j6c.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (starGift.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(on6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(fhb.j1(false, sb22.toString(), 0.71f, null));
                            this.x0 = (byte) 1;
                            this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                            a();
                            textView2.setBackground(j6c.Y(cm.M(9.0f), stargiftattributebackdrop == null ? j6c.s(stargiftattributebackdrop.center_color | (-16777216), j6c.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && starGift.can_upgrade) ? starGift.upgrade_stars : 0L) + starGift.stars;
                    z6 = false;
                    if (starGift.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(on6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(fhb.j1(false, sb222.toString(), 0.71f, null));
                    this.x0 = (byte) 1;
                    this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                    a();
                    textView2.setBackground(j6c.Y(cm.M(9.0f), stargiftattributebackdrop == null ? j6c.s(stargiftattributebackdrop.center_color | (-16777216), j6c.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                }
                ld ldVar = this.N;
                ((ViewGroup.MarginLayoutParams) ldVar.getLayoutParams()).topMargin = cm.M(103.0f);
                ((FrameLayout.LayoutParams) ldVar.getLayoutParams()).gravity = 49;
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
        xf0Var2.setColorFilter(colorFilter);
        this.u0 = false;
        xf0Var2.setVisibility(8);
        if (z5) {
        }
        TextView textView32 = this.P;
        textView32.setVisibility(i6);
        textView32.setTextSize(1, 12.0f);
        wb wbVar2 = this.O;
        if (!z) {
        }
        ld ldVar2 = this.N;
        ((ViewGroup.MarginLayoutParams) ldVar2.getLayoutParams()).topMargin = cm.M(103.0f);
        ((FrameLayout.LayoutParams) ldVar2.getLayoutParams()).gravity = 49;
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
        wfb wfbVar = this.R;
        if (wfbVar != null) {
            wfbVar.run();
            this.R = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) afb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        l75 l75Var = this.e;
        l75Var.e(stargiftattributebackdrop);
        l75Var.f((TL_stars.starGiftAttributePattern) afb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        l75Var.h(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        xf0 xf0Var = this.H;
        xf0Var.setTranslationY(0.0f);
        r09 r09Var = this.J;
        r09Var.L = true;
        r09Var.M = false;
        r09Var.invalidate();
        r09Var.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(j6c.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        r09 r09Var2 = this.K;
        r09Var2.L = true;
        r09Var2.M = false;
        r09Var2.invalidate();
        r09Var2.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(j6c.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        int i2 = savedStarGift.gift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        FrameLayout frameLayout = this.w;
        if (stargiftattributebackdrop != null) {
            i = -16777216;
            frameLayout.setBackground(j6c.H(cm.M(20.0f), j6c.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            i = -16777216;
            int M = cm.M(20.0f);
            int i3 = j6c.xi;
            f6c f6cVar = this.b;
            m7c.B(frameLayout, j6c.H(M, j6c.u0(i3, f6cVar)), m7c.M(i3), f6cVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        xf0Var.setLayoutParams(layoutParams);
        if (this.q0 == savedStarGift) {
            r09Var.setVisibility(0);
            r09Var.animate().alpha(savedStarGift.unsaved ? 1.0f : 0.0f).scaleX(savedStarGift.unsaved ? 1.0f : 0.4f).scaleY(savedStarGift.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(i83.h).withEndAction(new hm4(this, savedStarGift, (byte) 22)).start();
        } else {
            r09Var.setAlpha(savedStarGift.unsaved ? 1.0f : 0.0f);
            r09Var.setScaleX(savedStarGift.unsaved ? 1.0f : 0.4f);
            r09Var.setScaleY(savedStarGift.unsaved ? 1.0f : 0.4f);
            r09Var.setVisibility(savedStarGift.unsaved ? 0 : 8);
        }
        boolean z3 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        xf0 xf0Var2 = this.n;
        xf0Var2.setColorFilter(null);
        this.u0 = false;
        xf0Var2.setLayoutParams(this.r);
        int i4 = this.a;
        if (z3 && savedStarGift.name_hidden) {
            xf0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            xf0Var2.setVisibility(0);
            pq2 a = zgb.a(44, "anonymous");
            int M2 = cm.M(16.0f);
            int M3 = cm.M(16.0f);
            a.e = M2;
            a.f = M3;
            xf0Var2.setImageDrawable(a);
        } else {
            long n = gl3.n(savedStarGift.from_id);
            ld0 ld0Var = this.h;
            if (n > 0) {
                TLRPC.User X1 = ep7.s1(i4).X1(Long.valueOf(n));
                if (X1 != null) {
                    xf0Var2.setVisibility(0);
                    ld0Var.q(X1);
                    xf0Var2.g(X1, ld0Var);
                } else {
                    xf0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat M0 = ep7.s1(i4).M0(Long.valueOf(-n));
                if (M0 != null) {
                    xf0Var2.setVisibility(0);
                    ld0Var.p(M0);
                    xf0Var2.g(M0, ld0Var);
                } else {
                    xf0Var2.setVisibility(8);
                }
            }
        }
        wb wbVar = this.O;
        ld ldVar = this.N;
        TextView textView = this.P;
        if (stargiftattributebackdrop == null || savedStarGift.gift.resell_amount == null) {
            if (z) {
                textView.setVisibility(8);
                this.I.topMargin = cm.M(12.0f);
                this.I.bottomMargin = cm.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams2 = this.I;
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = 0;
            }
            if (z3) {
                textView.setPadding(cm.M(8.0f), b, cm.M(8.0f), b);
                xv2.q(12.0f, 1, 2131749983, textView, null);
                b2 = b;
            } else {
                textView.setPadding(cm.M(8.0f), b, cm.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift = savedStarGift.gift;
                long j = starGift.stars;
                long j2 = savedStarGift.convert_stars;
                if (j2 <= 0) {
                    j2 = starGift.convert_stars;
                }
                String concat = "XTR ".concat(on6.E(Math.max(j, j2), ','));
                b2 = 0;
                textView.setText(fhb.j1(false, concat, 0.66f, null));
            }
            if (z3) {
                this.x0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new t75(1090519039));
                imageView.setBackground(j6c.Y(cm.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.x0 = (byte) 2;
                this.y0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) ldVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) ldVar.getLayoutParams()).topMargin = cm.M(103.0f);
        } else {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams3 = this.I;
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
            textView.setPadding(cm.M(8.0f), 0, cm.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            mq2[] mq2VarArr = new mq2[1];
            boolean p = j88.p(savedStarGift.gift);
            TL_stars.StarGift starGift2 = savedStarGift.gift;
            kk kkVar = kk.b;
            if (p) {
                textView.setText(fhb.B1(fhb.f1(true, "XTR " + ((Object) fhb.P0(jk.j(starGift2 == null ? 0L : starGift2.getResellAmount(kkVar).b, kkVar).q(), 1.0f, ',')), 1.2f, mq2VarArr), true));
            } else if (starGift2.resale_ton_only && gl3.n(starGift2.owner_id) == ztc.h(i4).e()) {
                textView.setText(fhb.B1(fhb.f1(true, "XTR " + ((Object) fhb.P0(savedStarGift.gift.getResellAmount(kkVar).q(), 1.0f, ',')), 1.2f, mq2VarArr), true));
            } else {
                textView.setText(fhb.c1("XTR ".concat(on6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, mq2VarArr));
            }
            mq2 mq2Var = mq2VarArr[0];
            if (mq2Var != null) {
                float M4 = cm.M(0.5f);
                mq2Var.r = 0.0f;
                mq2Var.s = M4;
            }
            int s = j6c.s(stargiftattributebackdrop.center_color | i, j6c.p1(0.55f, stargiftattributebackdrop.pattern_color | i));
            this.x0 = (byte) 0;
            wbVar.setBackground(new t75(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(j6c.Y(cm.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) ldVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) ldVar.getLayoutParams()).topMargin = cm.M(79.0f);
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
        xf0 xf0Var = this.H;
        if (document == null) {
            xf0Var.c();
            this.p0 = null;
        } else {
            if (this.p0 == document) {
                return;
            }
            this.p0 = document;
            TLRPC.PhotoSize x = kj4.x(document.thumbs, cm.M(100.0f), false, null, false);
            xf0Var.k(qy5.b(document), "80_80_nolimit_pcache", qy5.c(x, document), "80_80_nolimit_pcache", av3.f(document, j6c.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.T != f) {
            this.T = f;
            TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uniqueStarGift == null ? null : (TL_stars.starGiftAttributeBackdrop) afb.i(uniqueStarGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            int i = stargiftattributebackdrop == null ? -11184811 : stargiftattributebackdrop.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            xf0 xf0Var = this.H;
            xf0Var.setColorFilter(colorMatrixColorFilter);
            xf0Var.getImageReceiver().y0 = f == 0.0f;
            if (f > 0.0f) {
                xf0Var.getImageReceiver().w0();
                bi9 x = xf0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            xf0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? on6.M0(2131742619, null) : "#".concat(on6.E(r2.num, ','));
                p75 p75Var = this.f;
                if (!z2) {
                    p75Var.b(M0, true);
                    return;
                }
                p75Var.getClass();
                p75Var.b = M0;
                p75Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        TL_stars.SavedStarGift savedStarGift = this.j0;
        p75 p75Var = this.f;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
                if (!starGift.limited) {
                    p75Var.setBackdrop(null);
                    p75Var.setVisibility(8);
                    return;
                }
                p75Var.setVisibility(0);
                setRibbonColorKey(j6c.uj);
                p75Var.setStrokeColor(0);
                this.t0 = false;
                p75Var.setBackdrop(null);
                p75Var.b(on6.a0(null, null, 2131750060, cm.p0(this.j0.gift.availability_total, 0)), true);
                return;
            }
            p75Var.setVisibility(0);
            if (this.j0.gift.resell_amount == null) {
                setRibbonColorKey(j6c.uj);
                p75Var.setStrokeColor(0);
                this.t0 = false;
                p75Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) afb.i(this.j0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                p75Var.b("#".concat(on6.E(this.j0.gift.num, ',')), true);
                return;
            }
            int i = j6c.X5;
            f6c f6cVar = this.b;
            int s = j6c.s(j6c.u0(i, f6cVar), j6c.p1(0.04f, j6c.u0(j6c.A6, f6cVar)));
            setRibbonColorKey(j6c.dk);
            p75Var.setStrokeColor(s);
            this.t0 = true;
            p75Var.setBackdrop(null);
            p75Var.b(on6.M0(2131750013, null), false);
            return;
        }
        TL_stars.StarGift starGift2 = this.g0;
        if (starGift2 == null) {
            m65 m65Var = this.f0;
            if (m65Var != null) {
                if (m65Var.b() <= 0) {
                    p75Var.setVisibility(8);
                    p75Var.setBackdrop(null);
                    p75Var.setStrokeColor(0);
                    this.t0 = false;
                    return;
                }
                p75Var.setVisibility(0);
                p75Var.setBackdrop(null);
                this.s0 = -1;
                p75Var.a(-2535425, -8229377);
                p75Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = on6.a0(null, null, 2131749396, Integer.valueOf(this.f0.b()));
                p75Var.b = a0;
                p75Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.l0 || this.n0) {
            p75Var.setVisibility(0);
            setRibbonColorKey(j6c.uj);
            p75Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) afb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            p75Var.setStrokeColor(0);
            this.t0 = false;
            p75Var.b("#".concat(on6.E(this.g0.num, ',')), true);
            return;
        }
        if (this.k0 && starGift2.availability_resale > 0) {
            p75Var.setVisibility(0);
            setRibbonColorKey(j6c.dk);
            p75Var.setStrokeColor(0);
            this.t0 = false;
            p75Var.setBackdrop(null);
            p75Var.b(on6.M0(2131749954, null), false);
            return;
        }
        if (this.i0) {
            p75Var.setVisibility(0);
            setRibbonColorKey(j6c.uj);
            p75Var.setStrokeColor(0);
            this.t0 = false;
            p75Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) afb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            p75Var.b(on6.a0(null, null, 2131750060, cm.p0(this.g0.availability_issued, 0)), true);
            return;
        }
        boolean z = starGift2.limited;
        if (z && starGift2.availability_remains <= 0) {
            p75Var.setVisibility(0);
            setRibbonColorKey(j6c.vj);
            p75Var.setStrokeColor(0);
            this.t0 = false;
            p75Var.setBackdrop(null);
            p75Var.b(on6.M0(2131749889, null), true);
            return;
        }
        if (starGift2.auction) {
            p75Var.setVisibility(0);
            p75Var.setBackdrop(null);
            this.s0 = -1;
            p75Var.a(-2650077, -4227818);
            p75Var.setStrokeColor(0);
            this.t0 = false;
            if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                p75Var.b(on6.M0(2131750058, null), true);
                return;
            } else {
                p75Var.b(on6.M0(2131750059, null), true);
                return;
            }
        }
        if (starGift2.is_new) {
            p75Var.setVisibility(0);
            setRibbonColorKey(j6c.uj);
            p75Var.setStrokeColor(0);
            this.t0 = false;
            p75Var.setBackdrop(null);
            p75Var.b(on6.M0(2131750019, null), true);
            return;
        }
        if (starGift2.require_premium) {
            p75Var.setVisibility(0);
            p75Var.setBackdrop(null);
            this.s0 = -1;
            p75Var.a(-2650077, -4227818);
            p75Var.setStrokeColor(0);
            this.t0 = false;
            p75Var.b(on6.M0(2131750057, null), true);
            return;
        }
        if (!z) {
            p75Var.setBackdrop(null);
            p75Var.setStrokeColor(0);
            this.t0 = false;
            p75Var.setVisibility(8);
            return;
        }
        p75Var.setVisibility(0);
        setRibbonColorKey(j6c.uj);
        p75Var.setStrokeColor(0);
        this.t0 = false;
        p75Var.setBackdrop(null);
        p75Var.b(on6.M0(2131750056, null), true);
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
        p75 p75Var;
        ld ldVar;
        TL_stars.SavedStarGift savedStarGift;
        TL_stars.SavedStarGift savedStarGift2;
        ck2 ck2Var;
        xf0 xf0Var;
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
                        p75Var = this.f;
                        if (p75Var != null) {
                        }
                        ldVar = this.N;
                        if (ldVar != null) {
                        }
                        savedStarGift = this.j0;
                        if (savedStarGift != null) {
                        }
                        savedStarGift2 = this.j0;
                        if (savedStarGift2 != null) {
                        }
                        ck2Var = this.r0;
                        if (ck2Var != null) {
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
                    p75Var = this.f;
                    if (p75Var != null) {
                    }
                    ldVar = this.N;
                    if (ldVar != null) {
                    }
                    savedStarGift = this.j0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.j0;
                    if (savedStarGift2 != null) {
                    }
                    ck2Var = this.r0;
                    if (ck2Var != null) {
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
                    p75Var = this.f;
                    if (p75Var != null) {
                    }
                    ldVar = this.N;
                    if (ldVar != null) {
                    }
                    savedStarGift = this.j0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.j0;
                    if (savedStarGift2 != null) {
                    }
                    ck2Var = this.r0;
                    if (ck2Var != null) {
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
                p75Var = this.f;
                if (p75Var != null) {
                }
                ldVar = this.N;
                if (ldVar != null) {
                }
                savedStarGift = this.j0;
                if (savedStarGift != null) {
                }
                savedStarGift2 = this.j0;
                if (savedStarGift2 != null) {
                }
                ck2Var = this.r0;
                if (ck2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.L;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = on6.M0(2131750117, null);
                }
                sb.append(charSequence);
                textView = this.M;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                p75Var = this.f;
                if (p75Var != null && p75Var.getVisibility() == 0) {
                    text = p75Var.getText();
                    if (!TextUtils.isEmpty(text)) {
                        sb.append(", ");
                        sb.append(text);
                    }
                }
                ldVar = this.N;
                if (ldVar != null && ldVar.getVisibility() == 0 && (textView2 = this.P) != null && textView2.getVisibility() == 0 && !TextUtils.isEmpty(textView2.getText())) {
                    sb.append(", ");
                    sb.append(textView2.getText());
                }
                savedStarGift = this.j0;
                if (savedStarGift != null && savedStarGift.unsaved) {
                    sb.append(", ");
                    sb.append(on6.M0(2131750125, null));
                }
                savedStarGift2 = this.j0;
                if (savedStarGift2 != null && !(savedStarGift2.gift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift2.name_hidden && (xf0Var = this.n) != null && xf0Var.getVisibility() == 0) {
                    n = gl3.n(this.j0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(n));
                            if (X1 != null) {
                                str = muc.r(X1);
                            }
                        } else {
                            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-n));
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
                ck2Var = this.r0;
                if (ck2Var != null && ck2Var.a.q) {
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
            p75Var = this.f;
            if (p75Var != null) {
                text = p75Var.getText();
                if (!TextUtils.isEmpty(text)) {
                }
            }
            ldVar = this.N;
            if (ldVar != null) {
                sb.append(", ");
                sb.append(textView2.getText());
            }
            savedStarGift = this.j0;
            if (savedStarGift != null) {
                sb.append(", ");
                sb.append(on6.M0(2131750125, null));
            }
            savedStarGift2 = this.j0;
            if (savedStarGift2 != null) {
                n = gl3.n(this.j0.from_id);
                if (n != 0) {
                }
            }
            ck2Var = this.r0;
            if (ck2Var != null) {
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
        p75 p75Var = this.f;
        p75Var.setColor(i);
        p75Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        p75 p75Var = this.f;
        p75Var.setVisibility(0);
        setRibbonColorKey(j6c.uj);
        p75Var.setStrokeColor(0);
        this.t0 = false;
        p75Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) afb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        p75Var.b(on6.a0(null, null, 2131750060, cm.p0(i, 0)), true);
    }

    @Override // c6c
    public final void updateColors() {
        int u0;
        xf0 xf0Var;
        int u02;
        try {
            boolean o = j6c.I.o();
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
            p75 p75Var = this.f;
            f6c f6cVar = this.b;
            if (p75Var != null) {
                int i = this.s0;
                if (i >= 0) {
                    r75 r75Var = p75Var.a;
                    ((Paint) r75Var.b).setColor(j6c.u0(i, f6cVar));
                    r75Var.invalidateSelf();
                }
                if (this.t0) {
                    p75Var.setStrokeColor(j6c.s(j6c.u0(j6c.X5, f6cVar), j6c.p1(0.04f, j6c.u0(j6c.A6, f6cVar))));
                }
                p75Var.invalidate();
            }
            if (this.u0 && (xf0Var = this.n) != null && (u02 = j6c.u0(j6c.fk, f6cVar)) != this.v0) {
                this.v0 = u02;
                xf0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            l75 l75Var = this.e;
            if (l75Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && l75Var.m == iArr && (iArr[0] != (u0 = j6c.u0(j6c.vj, f6cVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    l75Var.n = null;
                }
                l75Var.invalidateSelf();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
