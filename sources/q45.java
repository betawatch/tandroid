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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class q45 extends FrameLayout implements rle {
    public static final int[] A0 = {-2781403, -3635939};
    public final cg0 H;
    public FrameLayout.LayoutParams I;
    public final iv8 J;
    public final iv8 K;
    public final TextView L;
    public final TextView M;
    public final ie N;
    public final ub O;
    public final TextView P;
    public final TextView Q;
    public d8b R;
    public boolean S;
    public float T;
    public mie U;
    public mie V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final ule b;
    public boolean b0;
    public final uma c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final n45 e;
    public final sn e0;
    public final r45 f;
    public p35 f0;
    public TL_stars.StarGift g0;
    public final sd0 h;
    public boolean h0;
    public boolean i0;
    public voc j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final cg0 n;
    public boolean n0;
    public p35 o0;
    public TLRPC.Document p0;
    public voc q0;
    public final FrameLayout.LayoutParams r;
    public ki2 r0;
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

    public q45(int i, ule uleVar, Context context) {
        super(context);
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new sn(this, 0L, 320L, i63.h);
        this.s0 = -1;
        this.z0 = yle.I.o();
        this.a = i;
        this.b = uleVar;
        u0i.b(this, 0.04f, 1.5f);
        this.c = new uma(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        n45 n45Var = new n45(uleVar, frameLayout, true);
        this.e = n45Var;
        frameLayout.setBackground(n45Var);
        addView(frameLayout, euh.e(-1, -1, ex7.D1));
        r45 r45Var = new r45(context);
        this.f = r45Var;
        addView(r45Var, euh.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.H = cg0Var;
        cg0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = euh.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(cg0Var, d);
        iv8 iv8Var = new iv8(3, uleVar, context);
        this.J = iv8Var;
        iv8Var.setImageReceiver(cg0Var.getImageReceiver());
        frameLayout.addView(iv8Var, euh.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        iv8 iv8Var2 = new iv8(4, uleVar, context);
        this.K = iv8Var2;
        iv8Var2.setImageReceiver(cg0Var.getImageReceiver());
        frameLayout.addView(iv8Var2, euh.e(44, 44, 17));
        iv8Var2.setAlpha(0.0f);
        iv8Var2.setScaleX(0.3f);
        iv8Var2.setScaleY(0.3f);
        iv8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i2 = yle.A6;
        ane.X(textView, i2, uleVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        TextView m = nu8.m(frameLayout, textView, euh.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = m;
        ane.X(m, i2, uleVar);
        m.setGravity(17);
        m.setTextSize(1, 12.0f);
        frameLayout.addView(m, euh.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        ie ieVar = new ie((byte) 25, context, (Object) this);
        this.N = ieVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(nm.o());
        textView2.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(ieVar, euh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        ub ubVar = new ub(context, (byte) 13);
        this.O = ubVar;
        ubVar.setBackgroundColor(-16776961);
        ieVar.addView(ubVar, euh.c(0.0f, 0));
        ieVar.addView(textView2, euh.e(-2, 26, 17));
        ubVar.setBackground(new w45(yle.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(yle.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, euh.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new sd0((ule) null);
        cg0 cg0Var2 = new cg0(context);
        this.n = cg0Var2;
        cg0Var2.setRoundRadius(nm.M(20.0f));
        cg0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = euh.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(cg0Var2, d2);
        this.s = euh.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView l = sh4.l(context, R.drawable.msg_limit_pin);
        l.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(l, euh.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, euh.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, nm.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, euh.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(nm.o());
        textView4.setPadding(nm.M(5.0f), 0, nm.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, euh.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        r45Var.setImportantForAccessibility(2);
    }

    private TL_stars.TL_starGiftUnique getUniqueStarGift() {
        voc vocVar = this.j0;
        if (vocVar == null) {
            return null;
        }
        TL_stars.StarGift starGift = vocVar.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) starGift;
        }
        return null;
    }

    private void setRibbonColorKey(int i) {
        this.f.setColor(yle.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        boolean o = yle.I.o();
        this.z0 = o;
        int i = this.y0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.x0 == 2 ? -4229632 : -2722014;
        this.O.setBackground(new w45(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(yle.Z(nm.M(10.0f), i));
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.uj));
        hashSet.add(Integer.valueOf(yle.vj));
        hashSet.add(Integer.valueOf(yle.dk));
        hashSet.add(Integer.valueOf(yle.fk));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(d16 d16Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        ie ieVar;
        float f5;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f6;
        Canvas canvas2 = canvas;
        cg0 cg0Var = this.n;
        cg0 cg0Var2 = this.H;
        n45 n45Var = this.e;
        r45 r45Var = this.f;
        Rect rect = this.W;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        ie ieVar2 = this.N;
        iv8 iv8Var = this.J;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? nm.M(63.0f) * f3 : 0.0f;
        n45Var.setBounds(0, 0, (int) f, (int) f2);
        n45Var.z = this.a0 ? f3 : 0.0f;
        n45Var.b(canvas2, f3);
        n45Var.z = 0.0f;
        n45Var.getPadding(rect);
        float Y1 = nm.Y1(f3, nm.M(80.0f), nm.M(120.0f));
        float f7 = f2 - M;
        cg0Var2.getImageReceiver().g0((f - Y1) / 2.0f, (f7 - Y1) / 2.0f, Y1, Y1);
        cg0Var2.getImageReceiver().g(canvas2);
        ic9 x = cg0Var2.getImageReceiver().x();
        if (x != null && x.m0) {
            d16Var.invalidate();
        }
        if (iv8Var.getVisibility() != 0) {
            f4 = 1.0f;
            ieVar = ieVar2;
            f5 = 0.0f;
        } else {
            if (iv8Var.getAlpha() > 0.0f) {
                canvas2.save();
                canvas2.translate((f - iv8Var.getMeasuredWidth()) / 2.0f, nm.V1(iv8Var.getY(), (f7 - iv8Var.getMeasuredHeight()) / 2.0f, f3));
                f4 = 1.0f;
                ieVar = ieVar2;
                f5 = 0.0f;
                imageView = imageView2;
                tL_starGiftUnique = uniqueStarGift;
                canvas2.saveLayerAlpha(0.0f, 0.0f, iv8Var.getWidth(), iv8Var.getHeight(), (int) (iv8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
                iv8Var.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
                if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(nm.M(2.0f) + rect.left, nm.M(2.0f) + rect.top);
                    canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
                    frameLayout.draw(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                }
                if (cg0Var.getVisibility() == 0 && cg0Var.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(nm.M(2.0f) + rect.left, nm.M(2.0f) + rect.top);
                    cg0Var.draw(canvas2);
                    canvas2.restore();
                }
                if (r45Var.getVisibility() == 0 || r45Var.getAlpha() <= f5) {
                    f6 = f4;
                } else {
                    canvas2.save();
                    canvas2.translate(f - nm.M(f4), nm.M(2.0f));
                    f6 = f4;
                    float V1 = nm.V1(f6, 1.25f, f3);
                    canvas2.scale(V1, V1);
                    canvas2.translate(-r45Var.getWidth(), f5);
                    r45Var.draw(canvas2);
                    canvas2.restore();
                }
                if (tL_starGiftUnique != null) {
                    if (this.U == null) {
                        this.U = new mie(tL_starGiftUnique.title, 20.0f, nm.o());
                    }
                    if (this.V == null) {
                        this.V = new mie(fj6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
                    }
                    mie mieVar = this.U;
                    mieVar.p = f - nm.M(8.0f);
                    float f8 = f6 - f3;
                    mieVar.c((f - this.U.j()) / 2.0f, ((f2 - nm.M(40.0f)) - (this.U.h() / 2.0f)) + (nm.M(50.0f) * f8), f3, -1, canvas);
                    mie mieVar2 = this.V;
                    mieVar2.p = f - nm.M(8.0f);
                    mieVar2.c((f - this.V.j()) / 2.0f, (nm.M(50.0f) * f8) + ((f2 - nm.M(19.0f)) - (this.V.h() / 2.0f)), 0.6f * f3, -1, canvas);
                    canvas2 = canvas;
                }
                if (ieVar != null && ieVar.getVisibility() == 0) {
                    canvas2.save();
                    canvas2.translate(ieVar.getX(), ieVar.getY());
                    canvas.saveLayerAlpha(0.0f, 0.0f, ieVar.getWidth(), ieVar.getHeight(), (int) (ieVar.getAlpha() * (f6 - f3) * 255.0f), 31);
                    canvas2 = canvas;
                    ieVar.draw(canvas2);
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
            ieVar = ieVar2;
            f5 = 0.0f;
        }
        imageView = imageView2;
        tL_starGiftUnique = uniqueStarGift;
        if (frameLayout.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(nm.M(2.0f) + rect.left, nm.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (cg0Var.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(nm.M(2.0f) + rect.left, nm.M(2.0f) + rect.top);
            cg0Var.draw(canvas2);
            canvas2.restore();
        }
        if (r45Var.getVisibility() == 0) {
        }
        f6 = f4;
        if (tL_starGiftUnique != null) {
        }
        if (ieVar != null) {
            canvas2.save();
            canvas2.translate(ieVar.getX(), ieVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, ieVar.getWidth(), ieVar.getHeight(), (int) (ieVar.getAlpha() * (f6 - f3) * 255.0f), 31);
            canvas2 = canvas;
            ieVar.draw(canvas2);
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
            ki2 ki2Var = new ki2(21, null, getContext());
            this.r0 = ki2Var;
            ki2Var.b(-1, yle.X5, yle.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, euh.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.r0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        voc vocVar;
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
        FrameLayout frameLayout = this.w;
        if (z2) {
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new o45(this, z, (byte) 1)).start();
        } else {
            frameLayout.setVisibility(z ? 0 : 8);
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setScaleX(z ? 1.0f : 0.3f);
            frameLayout.setScaleY(z ? 1.0f : 0.3f);
        }
        g((this.b0 || !this.d0 || this.m0 || (vocVar = this.j0) == null || !(vocVar.gift instanceof TL_stars.TL_starGiftUnique)) ? false : true, z2);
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
        voc vocVar;
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (!z2) {
            this.e0.a(z);
        }
        invalidate();
        g((this.b0 || !z || this.m0 || (vocVar = this.j0) == null || !(vocVar.gift instanceof TL_stars.TL_starGiftUnique)) ? false : true, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.e.f(z, z2);
        ImageView imageView = this.x;
        if (z2) {
            imageView.animate().translationX(z ? nm.M(6.0f) : 0.0f).translationY(z ? nm.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(i63.h).start();
            return;
        }
        imageView.animate().cancel();
        imageView.setTranslationX(z ? nm.M(6.0f) : 0.0f);
        imageView.setTranslationY(z ? nm.M(6.0f) : 0.0f);
    }

    public final void g(boolean z, boolean z2) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        iv8 iv8Var = this.K;
        if (z2) {
            iv8Var.setVisibility(0);
            iv8Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new o45(this, z, (byte) 0)).start();
        } else {
            iv8Var.setVisibility(z ? 0 : 8);
            iv8Var.setAlpha(z ? 1.0f : 0.0f);
            iv8Var.setScaleX(z ? 1.0f : 0.3f);
            iv8Var.setScaleY(z ? 1.0f : 0.3f);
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

    public p35 getPremiumTier() {
        return this.f0;
    }

    public voc getSavedGift() {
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
        d8b d8bVar = this.R;
        ColorFilter colorFilter = null;
        if (d8bVar != null) {
            d8bVar.run();
            this.R = null;
        }
        j(starGift.getDocument(), starGift);
        jsc jscVar = (jsc) h7b.i(starGift.attributes, jsc.class);
        n45 n45Var = this.e;
        n45Var.d(jscVar);
        n45Var.e((psc) h7b.i(starGift.attributes, psc.class));
        boolean z8 = starGift.auction;
        int[] iArr = A0;
        ule uleVar = this.b;
        if (!z8 || (((z7 = starGift.sold_out) && !this.h0) || (z3 && starGift.availability_resale > 0))) {
            if (!starGift.require_premium || (starGift instanceof TL_stars.TL_starGiftUnique) || (z3 && starGift.availability_resale > 0)) {
                iArr = null;
            }
            n45Var.g(iArr);
        } else if (z7) {
            int i = yle.vj;
            int[] iArr2 = {yle.u0(i, uleVar), yle.u0(i, uleVar)};
            this.w0 = iArr2;
            n45Var.g(iArr2);
        } else {
            n45Var.g(iArr);
        }
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        cg0 cg0Var = this.H;
        cg0Var.setTranslationY(0.0f);
        this.J.setVisibility(8);
        int i2 = starGift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        int i3 = z5 ? 0 : 8;
        TextView textView2 = this.y;
        textView2.setVisibility(i3);
        textView2.setTranslationX(starGift.resale_ton_only ? nm.M(23.0f) : 0.0f);
        textView2.setTranslationY(starGift.resale_ton_only ? nm.M(1.0f) : 0.0f);
        if (z5) {
            StringBuilder sb = new StringBuilder("+");
            int i4 = starGift.craft_chance_permille;
            sb.append((Object) (i4 <= 0 ? "<0.1%" : dc.R0(i4)));
            textView2.setText(sb.toString());
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 49;
        cg0Var.setLayoutParams(layoutParams);
        int i5 = this.a;
        cg0 cg0Var2 = this.n;
        if (!z4) {
            if ((!z3 || starGift.availability_resale <= 0) && starGift.locked_until_date > ConnectionsManager.getInstance(i5).getCurrentTime()) {
                cg0Var2.setVisibility(0);
                cg0Var2.setLayoutParams(this.s);
                int u0 = yle.u0(yle.fk, uleVar);
                this.v0 = u0;
                cg0Var2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                this.u0 = true;
                cg0Var2.setImageResource(R.drawable.mini_gift_lock);
                int i6 = (z5 || z4) ? 0 : 8;
                TextView textView3 = this.P;
                textView3.setVisibility(i6);
                textView3.setTextSize(1, 12.0f);
                ub ubVar = this.O;
                if (!z) {
                    textView3.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
                    textView3.setText(fj6.M0(2131749785, null));
                    int s = jscVar != null ? yle.s(jscVar.center_color | (-16777216), yle.q1(0.55f, jscVar.pattern_color | (-16777216))) : 1090519039;
                    this.x0 = (byte) 0;
                    int M = nm.M(13.0f);
                    int s2 = yle.s(s, 822083583);
                    int i7 = s;
                    ubVar.setBackground(yle.h0(M, M, M, M, i7, s2, s2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = nm.M(10.0f);
                    int s3 = yle.s(i7, 822083583);
                    imageView.setBackground(yle.h0(M2, M2, M2, M2, i7, s3, s3));
                } else if (z4) {
                    textView3.setPadding(nm.M(8.0f), 0, nm.M(10.0f), 0);
                    int s4 = yle.s(jscVar.center_color | (-16777216), yle.q1(0.55f, jscVar.pattern_color | (-16777216)));
                    if (v38.p(starGift)) {
                        vk vkVar = vk.b;
                        to2[] to2VarArr = new to2[1];
                        b = 0;
                        textView3.setText(l9b.B1(l9b.f1(true, "XTR " + ((Object) l9b.P0(uk.j(starGift.getResellAmount(vkVar).b, vkVar).q(), 1.0f, ',')), 1.2f, to2VarArr), true));
                        to2 to2Var = to2VarArr[0];
                        if (to2Var != null) {
                            float M3 = nm.M(0.5f);
                            to2Var.r = 0.0f;
                            to2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(l9b.b1("XTR ".concat(fj6.E(starGift.getResellStars(), ','))));
                    }
                    this.x0 = b;
                    ubVar.setBackground(new w45(1895825407, s4, z5));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(yle.Z(nm.M(10.0f), s4));
                    textView2.setBackground(yle.Z(nm.M(9.0f), s4));
                } else {
                    textView3.setPadding(nm.M(8.0f), 0, nm.M(10.0f), 0);
                    if (z3) {
                        long j2 = starGift.availability_resale;
                        if (j2 > 0) {
                            j = starGift.resell_min_stars;
                            if (j2 > 1 && j < mk7.w1(i5).r4.p.f()) {
                                z6 = true;
                                if (starGift.auction) {
                                    textView = textView3;
                                    if (starGift.availability_resale == 0) {
                                        textView.setText(fj6.M0(starGift.sold_out ? 2131750216 : 2131750217, null));
                                        this.x0 = (byte) 1;
                                        this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                        a();
                                        textView2.setBackground(yle.Z(nm.M(9.0f), jscVar == null ? yle.s(jscVar.center_color | (-16777216), yle.q1(0.55f, jscVar.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(fj6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(l9b.j1(false, sb2.toString(), 0.71f, null));
                                this.x0 = (byte) 1;
                                this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                a();
                                textView2.setBackground(yle.Z(nm.M(9.0f), jscVar == null ? yle.s(jscVar.center_color | (-16777216), yle.q1(0.55f, jscVar.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (starGift.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(fj6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(l9b.j1(false, sb22.toString(), 0.71f, null));
                            this.x0 = (byte) 1;
                            this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                            a();
                            textView2.setBackground(yle.Z(nm.M(9.0f), jscVar == null ? yle.s(jscVar.center_color | (-16777216), yle.q1(0.55f, jscVar.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && starGift.can_upgrade) ? starGift.upgrade_stars : 0L) + starGift.stars;
                    z6 = false;
                    if (starGift.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(fj6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(l9b.j1(false, sb222.toString(), 0.71f, null));
                    this.x0 = (byte) 1;
                    this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                    a();
                    textView2.setBackground(yle.Z(nm.M(9.0f), jscVar == null ? yle.s(jscVar.center_color | (-16777216), yle.q1(0.55f, jscVar.pattern_color | (-16777216))) : 0));
                }
                ie ieVar = this.N;
                ((ViewGroup.MarginLayoutParams) ieVar.getLayoutParams()).topMargin = nm.M(103.0f);
                ((FrameLayout.LayoutParams) ieVar.getLayoutParams()).gravity = 49;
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
        cg0Var2.setColorFilter(colorFilter);
        this.u0 = false;
        cg0Var2.setVisibility(8);
        if (z5) {
        }
        TextView textView32 = this.P;
        textView32.setVisibility(i6);
        textView32.setTextSize(1, 12.0f);
        ub ubVar2 = this.O;
        if (!z) {
        }
        ie ieVar2 = this.N;
        ((ViewGroup.MarginLayoutParams) ieVar2.getLayoutParams()).topMargin = nm.M(103.0f);
        ((FrameLayout.LayoutParams) ieVar2.getLayoutParams()).gravity = 49;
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

    public final boolean i(voc vocVar, boolean z, boolean z2) {
        int i;
        byte b;
        byte b2;
        d8b d8bVar = this.R;
        if (d8bVar != null) {
            d8bVar.run();
            this.R = null;
        }
        j(vocVar.gift.getDocument(), vocVar);
        jsc jscVar = (jsc) h7b.i(vocVar.gift.attributes, jsc.class);
        n45 n45Var = this.e;
        n45Var.d(jscVar);
        n45Var.e((psc) h7b.i(vocVar.gift.attributes, psc.class));
        n45Var.g(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        cg0 cg0Var = this.H;
        cg0Var.setTranslationY(0.0f);
        iv8 iv8Var = this.J;
        iv8Var.L = true;
        iv8Var.M = false;
        iv8Var.invalidate();
        iv8Var.setBlendWithColor(jscVar != null ? Integer.valueOf(yle.q1(0.75f, jscVar.center_color | (-16777216))) : null);
        iv8 iv8Var2 = this.K;
        iv8Var2.L = true;
        iv8Var2.M = false;
        iv8Var2.invalidate();
        iv8Var2.setBlendWithColor(jscVar != null ? Integer.valueOf(yle.q1(0.75f, jscVar.center_color | (-16777216))) : null);
        int i2 = vocVar.gift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        FrameLayout frameLayout = this.w;
        if (jscVar != null) {
            i = -16777216;
            frameLayout.setBackground(yle.I(nm.M(20.0f), yle.a(0.1f, -0.2f, jscVar.center_color | (-16777216))));
        } else {
            i = -16777216;
            int M = nm.M(20.0f);
            int i3 = yle.xi;
            ule uleVar = this.b;
            ane.B(frameLayout, yle.I(M, yle.u0(i3, uleVar)), ane.M(i3), uleVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        cg0Var.setLayoutParams(layoutParams);
        if (this.q0 == vocVar) {
            iv8Var.setVisibility(0);
            iv8Var.animate().alpha(vocVar.unsaved ? 1.0f : 0.0f).scaleX(vocVar.unsaved ? 1.0f : 0.4f).scaleY(vocVar.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(i63.h).withEndAction(new nj4(this, vocVar, (byte) 24)).start();
        } else {
            iv8Var.setAlpha(vocVar.unsaved ? 1.0f : 0.0f);
            iv8Var.setScaleX(vocVar.unsaved ? 1.0f : 0.4f);
            iv8Var.setScaleY(vocVar.unsaved ? 1.0f : 0.4f);
            iv8Var.setVisibility(vocVar.unsaved ? 0 : 8);
        }
        boolean z3 = vocVar.gift instanceof TL_stars.TL_starGiftUnique;
        cg0 cg0Var2 = this.n;
        cg0Var2.setColorFilter(null);
        this.u0 = false;
        cg0Var2.setLayoutParams(this.r);
        int i4 = this.a;
        if (z3 && vocVar.name_hidden) {
            cg0Var2.setVisibility(8);
        } else if (vocVar.name_hidden) {
            cg0Var2.setVisibility(0);
            wo2 a = f9b.a(44, "anonymous");
            int M2 = nm.M(16.0f);
            int M3 = nm.M(16.0f);
            a.e = M2;
            a.f = M3;
            cg0Var2.setImageDrawable(a);
        } else {
            long n = gj3.n(vocVar.from_id);
            sd0 sd0Var = this.h;
            if (n > 0) {
                k2d b22 = mk7.w1(i4).b2(Long.valueOf(n));
                if (b22 != null) {
                    cg0Var2.setVisibility(0);
                    sd0Var.p(b22);
                    cg0Var2.g(b22, sd0Var);
                } else {
                    cg0Var2.setVisibility(8);
                }
            } else {
                bxb O0 = mk7.w1(i4).O0(Long.valueOf(-n));
                if (O0 != null) {
                    cg0Var2.setVisibility(0);
                    sd0Var.o(O0);
                    cg0Var2.g(O0, sd0Var);
                } else {
                    cg0Var2.setVisibility(8);
                }
            }
        }
        ub ubVar = this.O;
        ie ieVar = this.N;
        TextView textView = this.P;
        if (jscVar == null || vocVar.gift.resell_amount == null) {
            if (z) {
                textView.setVisibility(8);
                this.I.topMargin = nm.M(12.0f);
                this.I.bottomMargin = nm.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams2 = this.I;
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = 0;
            }
            if (z3) {
                textView.setPadding(nm.M(8.0f), b, nm.M(8.0f), b);
                eu2.q(12.0f, 1, 2131749936, textView, null);
                b2 = b;
            } else {
                textView.setPadding(nm.M(8.0f), b, nm.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift = vocVar.gift;
                long j = starGift.stars;
                long j2 = vocVar.convert_stars;
                if (j2 <= 0) {
                    j2 = starGift.convert_stars;
                }
                String concat = "XTR ".concat(fj6.E(Math.max(j, j2), ','));
                b2 = 0;
                textView.setText(l9b.j1(false, concat, 0.66f, null));
            }
            if (z3) {
                this.x0 = b2;
                textView.setTextColor(-1);
                ubVar.setBackground(new w45(1090519039));
                imageView.setBackground(yle.Z(nm.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.x0 = (byte) 2;
                this.y0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) ieVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) ieVar.getLayoutParams()).topMargin = nm.M(103.0f);
        } else {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams3 = this.I;
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
            textView.setPadding(nm.M(8.0f), 0, nm.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            to2[] to2VarArr = new to2[1];
            boolean p = v38.p(vocVar.gift);
            TL_stars.StarGift starGift2 = vocVar.gift;
            vk vkVar = vk.b;
            if (p) {
                textView.setText(l9b.B1(l9b.f1(true, "XTR " + ((Object) l9b.P0(uk.j(starGift2 == null ? 0L : starGift2.getResellAmount(vkVar).b, vkVar).q(), 1.0f, ',')), 1.2f, to2VarArr), true));
            } else if (starGift2.resale_ton_only && gj3.n(starGift2.owner_id) == t9f.h(i4).e()) {
                textView.setText(l9b.B1(l9b.f1(true, "XTR " + ((Object) l9b.P0(vocVar.gift.getResellAmount(vkVar).q(), 1.0f, ',')), 1.2f, to2VarArr), true));
            } else {
                textView.setText(l9b.c1("XTR ".concat(fj6.E(vocVar.gift.getResellStars(), ',')), 0.95f, to2VarArr));
            }
            to2 to2Var = to2VarArr[0];
            if (to2Var != null) {
                float M4 = nm.M(0.5f);
                to2Var.r = 0.0f;
                to2Var.s = M4;
            }
            int s = yle.s(jscVar.center_color | i, yle.q1(0.55f, jscVar.pattern_color | i));
            this.x0 = (byte) 0;
            ubVar.setBackground(new w45(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(yle.Z(nm.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) ieVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) ieVar.getLayoutParams()).topMargin = nm.M(79.0f);
        }
        this.Q.setVisibility(8);
        this.q0 = vocVar;
        this.o0 = null;
        voc vocVar2 = this.j0;
        this.f0 = null;
        this.g0 = null;
        this.i0 = false;
        this.j0 = vocVar;
        this.k0 = false;
        this.l0 = false;
        this.m0 = z2;
        this.U = null;
        this.V = null;
        d(vocVar.pinned_to_top && (!z3 || vocVar.name_hidden), vocVar2 == vocVar);
        l();
        return vocVar2 == vocVar;
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        cg0 cg0Var = this.H;
        if (document == null) {
            cg0Var.c();
            this.p0 = null;
        } else {
            if (this.p0 == document) {
                return;
            }
            this.p0 = document;
            TLRPC.PhotoSize y = pg4.y(document.thumbs, nm.M(100.0f), false, null, false);
            cg0Var.k(au5.b(document), "80_80_nolimit_pcache", au5.c(y, document), "80_80_nolimit_pcache", bt3.f(document, yle.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.T != f) {
            this.T = f;
            TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
            jsc jscVar = uniqueStarGift == null ? null : (jsc) h7b.i(uniqueStarGift.attributes, jsc.class);
            int i = jscVar == null ? -11184811 : jscVar.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            cg0 cg0Var = this.H;
            cg0Var.setColorFilter(colorMatrixColorFilter);
            cg0Var.getImageReceiver().y0 = f == 0.0f;
            if (f > 0.0f) {
                cg0Var.getImageReceiver().v0();
                ic9 x = cg0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            cg0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? fj6.M0(2131742511, null) : "#".concat(fj6.E(r2.num, ','));
                r45 r45Var = this.f;
                if (!z2) {
                    r45Var.b(M0, true);
                    return;
                }
                r45Var.getClass();
                r45Var.b = M0;
                r45Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        voc vocVar = this.j0;
        r45 r45Var = this.f;
        if (vocVar != null) {
            TL_stars.StarGift starGift = vocVar.gift;
            if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
                if (!starGift.limited) {
                    r45Var.setBackdrop(null);
                    r45Var.setVisibility(8);
                    return;
                }
                r45Var.setVisibility(0);
                setRibbonColorKey(yle.uj);
                r45Var.setStrokeColor(0);
                this.t0 = false;
                r45Var.setBackdrop(null);
                r45Var.b(fj6.a0(null, null, 2131750013, nm.p0(this.j0.gift.availability_total, 0)), true);
                return;
            }
            r45Var.setVisibility(0);
            if (this.j0.gift.resell_amount == null) {
                setRibbonColorKey(yle.uj);
                r45Var.setStrokeColor(0);
                this.t0 = false;
                r45Var.setBackdrop((jsc) h7b.i(this.j0.gift.attributes, jsc.class));
                r45Var.b("#".concat(fj6.E(this.j0.gift.num, ',')), true);
                return;
            }
            int i = yle.X5;
            ule uleVar = this.b;
            int s = yle.s(yle.u0(i, uleVar), yle.q1(0.04f, yle.u0(yle.A6, uleVar)));
            setRibbonColorKey(yle.dk);
            r45Var.setStrokeColor(s);
            this.t0 = true;
            r45Var.setBackdrop(null);
            r45Var.b(fj6.M0(2131749966, null), false);
            return;
        }
        TL_stars.StarGift starGift2 = this.g0;
        if (starGift2 == null) {
            p35 p35Var = this.f0;
            if (p35Var != null) {
                if (p35Var.b() <= 0) {
                    r45Var.setVisibility(8);
                    r45Var.setBackdrop(null);
                    r45Var.setStrokeColor(0);
                    this.t0 = false;
                    return;
                }
                r45Var.setVisibility(0);
                r45Var.setBackdrop(null);
                this.s0 = -1;
                r45Var.a(-2535425, -8229377);
                r45Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = fj6.a0(null, null, 2131749353, Integer.valueOf(this.f0.b()));
                r45Var.b = a0;
                r45Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.l0 || this.n0) {
            r45Var.setVisibility(0);
            setRibbonColorKey(yle.uj);
            r45Var.setBackdrop((jsc) h7b.i(this.g0.attributes, jsc.class));
            r45Var.setStrokeColor(0);
            this.t0 = false;
            r45Var.b("#".concat(fj6.E(this.g0.num, ',')), true);
            return;
        }
        if (this.k0 && starGift2.availability_resale > 0) {
            r45Var.setVisibility(0);
            setRibbonColorKey(yle.dk);
            r45Var.setStrokeColor(0);
            this.t0 = false;
            r45Var.setBackdrop(null);
            r45Var.b(fj6.M0(2131749907, null), false);
            return;
        }
        if (this.i0) {
            r45Var.setVisibility(0);
            setRibbonColorKey(yle.uj);
            r45Var.setStrokeColor(0);
            this.t0 = false;
            r45Var.setBackdrop((jsc) h7b.i(this.g0.attributes, jsc.class));
            r45Var.b(fj6.a0(null, null, 2131750013, nm.p0(this.g0.availability_issued, 0)), true);
            return;
        }
        boolean z = starGift2.limited;
        if (z && starGift2.availability_remains <= 0) {
            r45Var.setVisibility(0);
            setRibbonColorKey(yle.vj);
            r45Var.setStrokeColor(0);
            this.t0 = false;
            r45Var.setBackdrop(null);
            r45Var.b(fj6.M0(2131749842, null), true);
            return;
        }
        if (starGift2.auction) {
            r45Var.setVisibility(0);
            r45Var.setBackdrop(null);
            this.s0 = -1;
            r45Var.a(-2650077, -4227818);
            r45Var.setStrokeColor(0);
            this.t0 = false;
            if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                r45Var.b(fj6.M0(2131750011, null), true);
                return;
            } else {
                r45Var.b(fj6.M0(2131750012, null), true);
                return;
            }
        }
        if (starGift2.is_new) {
            r45Var.setVisibility(0);
            setRibbonColorKey(yle.uj);
            r45Var.setStrokeColor(0);
            this.t0 = false;
            r45Var.setBackdrop(null);
            r45Var.b(fj6.M0(2131749972, null), true);
            return;
        }
        if (starGift2.require_premium) {
            r45Var.setVisibility(0);
            r45Var.setBackdrop(null);
            this.s0 = -1;
            r45Var.a(-2650077, -4227818);
            r45Var.setStrokeColor(0);
            this.t0 = false;
            r45Var.b(fj6.M0(2131750010, null), true);
            return;
        }
        if (!z) {
            r45Var.setBackdrop(null);
            r45Var.setStrokeColor(0);
            this.t0 = false;
            r45Var.setVisibility(8);
            return;
        }
        r45Var.setVisibility(0);
        setRibbonColorKey(yle.uj);
        r45Var.setStrokeColor(0);
        this.t0 = false;
        r45Var.setBackdrop(null);
        r45Var.b(fj6.M0(2131750009, null), true);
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
        r45 r45Var;
        ie ieVar;
        voc vocVar;
        voc vocVar2;
        ki2 ki2Var;
        cg0 cg0Var;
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
                voc vocVar3 = this.j0;
                if (vocVar3 != null && (starGift = vocVar3.gift) != null) {
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.title)) {
                        charSequence = this.j0.gift.title;
                        if (TextUtils.isEmpty(charSequence)) {
                        }
                        sb.append(charSequence);
                        textView = this.M;
                        if (textView != null) {
                        }
                        r45Var = this.f;
                        if (r45Var != null) {
                        }
                        ieVar = this.N;
                        if (ieVar != null) {
                        }
                        vocVar = this.j0;
                        if (vocVar != null) {
                        }
                        vocVar2 = this.j0;
                        if (vocVar2 != null) {
                        }
                        ki2Var = this.r0;
                        if (ki2Var != null) {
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
                    r45Var = this.f;
                    if (r45Var != null) {
                    }
                    ieVar = this.N;
                    if (ieVar != null) {
                    }
                    vocVar = this.j0;
                    if (vocVar != null) {
                    }
                    vocVar2 = this.j0;
                    if (vocVar2 != null) {
                    }
                    ki2Var = this.r0;
                    if (ki2Var != null) {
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
                    r45Var = this.f;
                    if (r45Var != null) {
                    }
                    ieVar = this.N;
                    if (ieVar != null) {
                    }
                    vocVar = this.j0;
                    if (vocVar != null) {
                    }
                    vocVar2 = this.j0;
                    if (vocVar2 != null) {
                    }
                    ki2Var = this.r0;
                    if (ki2Var != null) {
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
                r45Var = this.f;
                if (r45Var != null) {
                }
                ieVar = this.N;
                if (ieVar != null) {
                }
                vocVar = this.j0;
                if (vocVar != null) {
                }
                vocVar2 = this.j0;
                if (vocVar2 != null) {
                }
                ki2Var = this.r0;
                if (ki2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.L;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = fj6.M0(2131750070, null);
                }
                sb.append(charSequence);
                textView = this.M;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                r45Var = this.f;
                if (r45Var != null && r45Var.getVisibility() == 0) {
                    text = r45Var.getText();
                    if (!TextUtils.isEmpty(text)) {
                        sb.append(", ");
                        sb.append(text);
                    }
                }
                ieVar = this.N;
                if (ieVar != null && ieVar.getVisibility() == 0 && (textView2 = this.P) != null && textView2.getVisibility() == 0 && !TextUtils.isEmpty(textView2.getText())) {
                    sb.append(", ");
                    sb.append(textView2.getText());
                }
                vocVar = this.j0;
                if (vocVar != null && vocVar.unsaved) {
                    sb.append(", ");
                    sb.append(fj6.M0(2131750078, null));
                }
                vocVar2 = this.j0;
                if (vocVar2 != null && !(vocVar2.gift instanceof TL_stars.TL_starGiftUnique) && !vocVar2.name_hidden && (cg0Var = this.n) != null && cg0Var.getVisibility() == 0) {
                    n = gj3.n(this.j0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            k2d b2 = mk7.w1(i).b2(Long.valueOf(n));
                            if (b2 != null) {
                                str = faf.r(b2);
                            }
                        } else {
                            bxb O0 = mk7.w1(i).O0(Long.valueOf(-n));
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
                ki2Var = this.r0;
                if (ki2Var != null && ki2Var.a.q) {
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
            r45Var = this.f;
            if (r45Var != null) {
                text = r45Var.getText();
                if (!TextUtils.isEmpty(text)) {
                }
            }
            ieVar = this.N;
            if (ieVar != null) {
                sb.append(", ");
                sb.append(textView2.getText());
            }
            vocVar = this.j0;
            if (vocVar != null) {
                sb.append(", ");
                sb.append(fj6.M0(2131750078, null));
            }
            vocVar2 = this.j0;
            if (vocVar2 != null) {
                n = gj3.n(this.j0.from_id);
                if (n != 0) {
                }
            }
            ki2Var = this.r0;
            if (ki2Var != null) {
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
        r45 r45Var = this.f;
        r45Var.setColor(i);
        r45Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        r45 r45Var = this.f;
        r45Var.setVisibility(0);
        setRibbonColorKey(yle.uj);
        r45Var.setStrokeColor(0);
        this.t0 = false;
        r45Var.setBackdrop((jsc) h7b.i(this.g0.attributes, jsc.class));
        r45Var.b(fj6.a0(null, null, 2131750013, nm.p0(i, 0)), true);
    }

    @Override // rle
    public final void updateColors() {
        int u0;
        cg0 cg0Var;
        int u02;
        try {
            boolean o = yle.I.o();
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
            r45 r45Var = this.f;
            ule uleVar = this.b;
            if (r45Var != null) {
                int i = this.s0;
                if (i >= 0) {
                    u45 u45Var = r45Var.a;
                    ((Paint) u45Var.b).setColor(yle.u0(i, uleVar));
                    u45Var.invalidateSelf();
                }
                if (this.t0) {
                    r45Var.setStrokeColor(yle.s(yle.u0(yle.X5, uleVar), yle.q1(0.04f, yle.u0(yle.A6, uleVar))));
                }
                r45Var.invalidate();
            }
            if (this.u0 && (cg0Var = this.n) != null && (u02 = yle.u0(yle.fk, uleVar)) != this.v0) {
                this.v0 = u02;
                cg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            n45 n45Var = this.e;
            if (n45Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && n45Var.m == iArr && (iArr[0] != (u0 = yle.u0(yle.vj, uleVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    n45Var.n = null;
                }
                n45Var.invalidateSelf();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
