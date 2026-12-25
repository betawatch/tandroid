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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class u85 extends FrameLayout implements w6c {
    public static final int[] A0 = {-2781403, -3635939};
    public final yg0 H;
    public FrameLayout.LayoutParams I;
    public final f19 J;
    public final f19 K;
    public final TextView L;
    public final TextView M;
    public final me N;
    public final wb O;
    public final TextView P;
    public final TextView Q;
    public vgb R;
    public boolean S;
    public float T;
    public t3c U;
    public t3c V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final z6c b;
    public boolean b0;
    public final rua c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final r85 e;
    public final io e0;
    public final v85 f;
    public s75 f0;
    public TL_stars.StarGift g0;
    public final le0 h;
    public boolean h0;
    public boolean i0;
    public TL_stars.SavedStarGift j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final yg0 n;
    public boolean n0;
    public s75 o0;
    public TLRPC.Document p0;
    public TL_stars.SavedStarGift q0;
    public final FrameLayout.LayoutParams r;
    public dl2 r0;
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

    public u85(int i, z6c z6cVar, Context context) {
        super(context);
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new io(this, 0L, 320L, k93.h);
        this.s0 = -1;
        this.z0 = d7c.I.o();
        this.a = i;
        this.b = z6cVar;
        slf.b(this, 0.04f, 1.5f);
        this.c = new rua(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        r85 r85Var = new r85(z6cVar, frameLayout, true);
        this.e = r85Var;
        frameLayout.setBackground(r85Var);
        addView(frameLayout, eff.e(-1, -1, v28.D1));
        v85 v85Var = new v85(context);
        this.f = v85Var;
        addView(v85Var, eff.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.H = yg0Var;
        yg0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = eff.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(yg0Var, d);
        f19 f19Var = new f19(3, z6cVar, context);
        this.J = f19Var;
        f19Var.setImageReceiver(yg0Var.getImageReceiver());
        frameLayout.addView(f19Var, eff.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        f19 f19Var2 = new f19(4, z6cVar, context);
        this.K = f19Var2;
        f19Var2.setImageReceiver(yg0Var.getImageReceiver());
        frameLayout.addView(f19Var2, eff.e(44, 44, 17));
        f19Var2.setAlpha(0.0f);
        f19Var2.setScaleX(0.3f);
        f19Var2.setScaleY(0.3f);
        f19Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i2 = d7c.A6;
        f8c.X(textView, i2, z6cVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        TextView m = k09.m(frameLayout, textView, eff.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = m;
        f8c.X(m, i2, z6cVar);
        m.setGravity(17);
        m.setTextSize(1, 12.0f);
        frameLayout.addView(m, eff.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        me meVar = new me((byte) 24, context, (Object) this);
        this.N = meVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(cn.o());
        textView2.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(meVar, eff.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 13);
        this.O = wbVar;
        wbVar.setBackgroundColor(-16776961);
        meVar.addView(wbVar, eff.c(0.0f, 0));
        meVar.addView(textView2, eff.e(-2, 26, 17));
        wbVar.setBackground(new a95(d7c.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(d7c.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, eff.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new le0((z6c) null);
        yg0 yg0Var2 = new yg0(context);
        this.n = yg0Var2;
        yg0Var2.setRoundRadius(cn.M(20.0f));
        yg0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = eff.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(yg0Var2, d2);
        this.s = eff.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView l = pl4.l(context, R.drawable.msg_limit_pin);
        l.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(l, eff.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, eff.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, cn.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, eff.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(cn.o());
        textView4.setPadding(cn.M(5.0f), 0, cn.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, eff.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        v85Var.setImportantForAccessibility(2);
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
        this.f.setColor(d7c.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        boolean o = d7c.I.o();
        this.z0 = o;
        int i = this.y0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.x0 == 2 ? -4229632 : -2722014;
        this.O.setBackground(new a95(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(d7c.Z(cn.M(10.0f), i));
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.uj));
        hashSet.add(Integer.valueOf(d7c.vj));
        hashSet.add(Integer.valueOf(d7c.dk));
        hashSet.add(Integer.valueOf(d7c.fk));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(z66 z66Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        me meVar;
        float f5;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f6;
        Canvas canvas2 = canvas;
        yg0 yg0Var = this.n;
        yg0 yg0Var2 = this.H;
        r85 r85Var = this.e;
        v85 v85Var = this.f;
        Rect rect = this.W;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        me meVar2 = this.N;
        f19 f19Var = this.J;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? cn.M(63.0f) * f3 : 0.0f;
        r85Var.setBounds(0, 0, (int) f, (int) f2);
        r85Var.z = this.a0 ? f3 : 0.0f;
        r85Var.b(canvas2, f3);
        r85Var.z = 0.0f;
        r85Var.getPadding(rect);
        float Y1 = cn.Y1(f3, cn.M(80.0f), cn.M(120.0f));
        float f7 = f2 - M;
        yg0Var2.getImageReceiver().h0((f - Y1) / 2.0f, (f7 - Y1) / 2.0f, Y1, Y1);
        yg0Var2.getImageReceiver().g(canvas2);
        vi9 x = yg0Var2.getImageReceiver().x();
        if (x != null && x.m0) {
            z66Var.invalidate();
        }
        if (f19Var.getVisibility() != 0) {
            f4 = 1.0f;
            meVar = meVar2;
            f5 = 0.0f;
        } else {
            if (f19Var.getAlpha() > 0.0f) {
                canvas2.save();
                canvas2.translate((f - f19Var.getMeasuredWidth()) / 2.0f, cn.V1(f19Var.getY(), (f7 - f19Var.getMeasuredHeight()) / 2.0f, f3));
                f4 = 1.0f;
                meVar = meVar2;
                f5 = 0.0f;
                imageView = imageView2;
                tL_starGiftUnique = uniqueStarGift;
                canvas2.saveLayerAlpha(0.0f, 0.0f, f19Var.getWidth(), f19Var.getHeight(), (int) (f19Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
                f19Var.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
                if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(cn.M(2.0f) + rect.left, cn.M(2.0f) + rect.top);
                    canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
                    frameLayout.draw(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                }
                if (yg0Var.getVisibility() == 0 && yg0Var.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(cn.M(2.0f) + rect.left, cn.M(2.0f) + rect.top);
                    yg0Var.draw(canvas2);
                    canvas2.restore();
                }
                if (v85Var.getVisibility() == 0 || v85Var.getAlpha() <= f5) {
                    f6 = f4;
                } else {
                    canvas2.save();
                    canvas2.translate(f - cn.M(f4), cn.M(2.0f));
                    f6 = f4;
                    float V1 = cn.V1(f6, 1.25f, f3);
                    canvas2.scale(V1, V1);
                    canvas2.translate(-v85Var.getWidth(), f5);
                    v85Var.draw(canvas2);
                    canvas2.restore();
                }
                if (tL_starGiftUnique != null) {
                    if (this.U == null) {
                        this.U = new t3c(tL_starGiftUnique.title, 20.0f, cn.o());
                    }
                    if (this.V == null) {
                        this.V = new t3c(uo6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
                    }
                    t3c t3cVar = this.U;
                    t3cVar.p = f - cn.M(8.0f);
                    float f8 = f6 - f3;
                    t3cVar.c((f - this.U.j()) / 2.0f, ((f2 - cn.M(40.0f)) - (this.U.h() / 2.0f)) + (cn.M(50.0f) * f8), f3, -1, canvas);
                    t3c t3cVar2 = this.V;
                    t3cVar2.p = f - cn.M(8.0f);
                    t3cVar2.c((f - this.V.j()) / 2.0f, (cn.M(50.0f) * f8) + ((f2 - cn.M(19.0f)) - (this.V.h() / 2.0f)), 0.6f * f3, -1, canvas);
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
            canvas2.translate(cn.M(2.0f) + rect.left, cn.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (yg0Var.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(cn.M(2.0f) + rect.left, cn.M(2.0f) + rect.top);
            yg0Var.draw(canvas2);
            canvas2.restore();
        }
        if (v85Var.getVisibility() == 0) {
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
            dl2 dl2Var = new dl2(21, null, getContext());
            this.r0 = dl2Var;
            dl2Var.b(-1, d7c.X5, d7c.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, eff.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new s85(this, z, (byte) 1)).start();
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
            imageView.animate().translationX(z ? cn.M(6.0f) : 0.0f).translationY(z ? cn.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(k93.h).start();
            return;
        }
        imageView.animate().cancel();
        imageView.setTranslationX(z ? cn.M(6.0f) : 0.0f);
        imageView.setTranslationY(z ? cn.M(6.0f) : 0.0f);
    }

    public final void g(boolean z, boolean z2) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        f19 f19Var = this.K;
        if (z2) {
            f19Var.setVisibility(0);
            f19Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new s85(this, z, (byte) 0)).start();
        } else {
            f19Var.setVisibility(z ? 0 : 8);
            f19Var.setAlpha(z ? 1.0f : 0.0f);
            f19Var.setScaleX(z ? 1.0f : 0.3f);
            f19Var.setScaleY(z ? 1.0f : 0.3f);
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

    public s75 getPremiumTier() {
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
        vgb vgbVar = this.R;
        ColorFilter colorFilter = null;
        if (vgbVar != null) {
            vgbVar.run();
            this.R = null;
        }
        j(starGift.getDocument(), starGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) zfb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        r85 r85Var = this.e;
        r85Var.d(stargiftattributebackdrop);
        r85Var.e((TL_stars.starGiftAttributePattern) zfb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        boolean z8 = starGift.auction;
        int[] iArr = A0;
        z6c z6cVar = this.b;
        if (!z8 || (((z7 = starGift.sold_out) && !this.h0) || (z3 && starGift.availability_resale > 0))) {
            if (!starGift.require_premium || (starGift instanceof TL_stars.TL_starGiftUnique) || (z3 && starGift.availability_resale > 0)) {
                iArr = null;
            }
            r85Var.g(iArr);
        } else if (z7) {
            int i = d7c.vj;
            int[] iArr2 = {d7c.u0(i, z6cVar), d7c.u0(i, z6cVar)};
            this.w0 = iArr2;
            r85Var.g(iArr2);
        } else {
            r85Var.g(iArr);
        }
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        yg0 yg0Var = this.H;
        yg0Var.setTranslationY(0.0f);
        this.J.setVisibility(8);
        int i2 = starGift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        int i3 = z5 ? 0 : 8;
        TextView textView2 = this.y;
        textView2.setVisibility(i3);
        textView2.setTranslationX(starGift.resale_ton_only ? cn.M(23.0f) : 0.0f);
        textView2.setTranslationY(starGift.resale_ton_only ? cn.M(1.0f) : 0.0f);
        if (z5) {
            StringBuilder sb = new StringBuilder("+");
            int i4 = starGift.craft_chance_permille;
            sb.append((Object) (i4 <= 0 ? "<0.1%" : fc.R0(i4)));
            textView2.setText(sb.toString());
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 49;
        yg0Var.setLayoutParams(layoutParams);
        int i5 = this.a;
        yg0 yg0Var2 = this.n;
        if (!z4) {
            if ((!z3 || starGift.availability_resale <= 0) && starGift.locked_until_date > ConnectionsManager.getInstance(i5).getCurrentTime()) {
                yg0Var2.setVisibility(0);
                yg0Var2.setLayoutParams(this.s);
                int u0 = d7c.u0(d7c.fk, z6cVar);
                this.v0 = u0;
                yg0Var2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                this.u0 = true;
                yg0Var2.setImageResource(R.drawable.mini_gift_lock);
                int i6 = (z5 || z4) ? 0 : 8;
                TextView textView3 = this.P;
                textView3.setVisibility(i6);
                textView3.setTextSize(1, 12.0f);
                wb wbVar = this.O;
                if (!z) {
                    textView3.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
                    textView3.setText(uo6.M0(2131749785, null));
                    int s = stargiftattributebackdrop != null ? d7c.s(stargiftattributebackdrop.center_color | (-16777216), d7c.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 1090519039;
                    this.x0 = (byte) 0;
                    int M = cn.M(13.0f);
                    int s2 = d7c.s(s, 822083583);
                    int i7 = s;
                    wbVar.setBackground(d7c.h0(M, M, M, M, i7, s2, s2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = cn.M(10.0f);
                    int s3 = d7c.s(i7, 822083583);
                    imageView.setBackground(d7c.h0(M2, M2, M2, M2, i7, s3, s3));
                } else if (z4) {
                    textView3.setPadding(cn.M(8.0f), 0, cn.M(10.0f), 0);
                    int s4 = d7c.s(stargiftattributebackdrop.center_color | (-16777216), d7c.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    if (b98.p(starGift)) {
                        kl klVar = kl.b;
                        nr2[] nr2VarArr = new nr2[1];
                        b = 0;
                        textView3.setText(eib.B1(eib.f1(true, "XTR " + ((Object) eib.P0(jl.j(starGift.getResellAmount(klVar).b, klVar).q(), 1.0f, ',')), 1.2f, nr2VarArr), true));
                        nr2 nr2Var = nr2VarArr[0];
                        if (nr2Var != null) {
                            float M3 = cn.M(0.5f);
                            nr2Var.r = 0.0f;
                            nr2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(eib.b1("XTR ".concat(uo6.E(starGift.getResellStars(), ','))));
                    }
                    this.x0 = b;
                    wbVar.setBackground(new a95(1895825407, s4, z5));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(d7c.Z(cn.M(10.0f), s4));
                    textView2.setBackground(d7c.Z(cn.M(9.0f), s4));
                } else {
                    textView3.setPadding(cn.M(8.0f), 0, cn.M(10.0f), 0);
                    if (z3) {
                        long j2 = starGift.availability_resale;
                        if (j2 > 0) {
                            j = starGift.resell_min_stars;
                            if (j2 > 1 && j < cq7.w1(i5).r4.p.f()) {
                                z6 = true;
                                if (starGift.auction) {
                                    textView = textView3;
                                    if (starGift.availability_resale == 0) {
                                        textView.setText(uo6.M0(starGift.sold_out ? 2131750216 : 2131750217, null));
                                        this.x0 = (byte) 1;
                                        this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                        a();
                                        textView2.setBackground(d7c.Z(cn.M(9.0f), stargiftattributebackdrop == null ? d7c.s(stargiftattributebackdrop.center_color | (-16777216), d7c.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(uo6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(eib.j1(false, sb2.toString(), 0.71f, null));
                                this.x0 = (byte) 1;
                                this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                a();
                                textView2.setBackground(d7c.Z(cn.M(9.0f), stargiftattributebackdrop == null ? d7c.s(stargiftattributebackdrop.center_color | (-16777216), d7c.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (starGift.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(uo6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(eib.j1(false, sb22.toString(), 0.71f, null));
                            this.x0 = (byte) 1;
                            this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                            a();
                            textView2.setBackground(d7c.Z(cn.M(9.0f), stargiftattributebackdrop == null ? d7c.s(stargiftattributebackdrop.center_color | (-16777216), d7c.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && starGift.can_upgrade) ? starGift.upgrade_stars : 0L) + starGift.stars;
                    z6 = false;
                    if (starGift.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(uo6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(eib.j1(false, sb222.toString(), 0.71f, null));
                    this.x0 = (byte) 1;
                    this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                    a();
                    textView2.setBackground(d7c.Z(cn.M(9.0f), stargiftattributebackdrop == null ? d7c.s(stargiftattributebackdrop.center_color | (-16777216), d7c.q1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                }
                me meVar = this.N;
                ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = cn.M(103.0f);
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
        yg0Var2.setColorFilter(colorFilter);
        this.u0 = false;
        yg0Var2.setVisibility(8);
        if (z5) {
        }
        TextView textView32 = this.P;
        textView32.setVisibility(i6);
        textView32.setTextSize(1, 12.0f);
        wb wbVar2 = this.O;
        if (!z) {
        }
        me meVar2 = this.N;
        ((ViewGroup.MarginLayoutParams) meVar2.getLayoutParams()).topMargin = cn.M(103.0f);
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
        vgb vgbVar = this.R;
        if (vgbVar != null) {
            vgbVar.run();
            this.R = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) zfb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        r85 r85Var = this.e;
        r85Var.d(stargiftattributebackdrop);
        r85Var.e((TL_stars.starGiftAttributePattern) zfb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        r85Var.g(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        yg0 yg0Var = this.H;
        yg0Var.setTranslationY(0.0f);
        f19 f19Var = this.J;
        f19Var.L = true;
        f19Var.M = false;
        f19Var.invalidate();
        f19Var.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(d7c.q1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        f19 f19Var2 = this.K;
        f19Var2.L = true;
        f19Var2.M = false;
        f19Var2.invalidate();
        f19Var2.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(d7c.q1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        int i2 = savedStarGift.gift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        FrameLayout frameLayout = this.w;
        if (stargiftattributebackdrop != null) {
            i = -16777216;
            frameLayout.setBackground(d7c.I(cn.M(20.0f), d7c.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            i = -16777216;
            int M = cn.M(20.0f);
            int i3 = d7c.xi;
            z6c z6cVar = this.b;
            f8c.B(frameLayout, d7c.I(M, d7c.u0(i3, z6cVar)), f8c.M(i3), z6cVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        yg0Var.setLayoutParams(layoutParams);
        if (this.q0 == savedStarGift) {
            f19Var.setVisibility(0);
            f19Var.animate().alpha(savedStarGift.unsaved ? 1.0f : 0.0f).scaleX(savedStarGift.unsaved ? 1.0f : 0.4f).scaleY(savedStarGift.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(k93.h).withEndAction(new jn4(this, savedStarGift, (byte) 24)).start();
        } else {
            f19Var.setAlpha(savedStarGift.unsaved ? 1.0f : 0.0f);
            f19Var.setScaleX(savedStarGift.unsaved ? 1.0f : 0.4f);
            f19Var.setScaleY(savedStarGift.unsaved ? 1.0f : 0.4f);
            f19Var.setVisibility(savedStarGift.unsaved ? 0 : 8);
        }
        boolean z3 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        yg0 yg0Var2 = this.n;
        yg0Var2.setColorFilter(null);
        this.u0 = false;
        yg0Var2.setLayoutParams(this.r);
        int i4 = this.a;
        if (z3 && savedStarGift.name_hidden) {
            yg0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            yg0Var2.setVisibility(0);
            qr2 a = yhb.a(44, "anonymous");
            int M2 = cn.M(16.0f);
            int M3 = cn.M(16.0f);
            a.e = M2;
            a.f = M3;
            yg0Var2.setImageDrawable(a);
        } else {
            long n = im3.n(savedStarGift.from_id);
            le0 le0Var = this.h;
            if (n > 0) {
                TLRPC.User b22 = cq7.w1(i4).b2(Long.valueOf(n));
                if (b22 != null) {
                    yg0Var2.setVisibility(0);
                    le0Var.q(b22);
                    yg0Var2.g(b22, le0Var);
                } else {
                    yg0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat O0 = cq7.w1(i4).O0(Long.valueOf(-n));
                if (O0 != null) {
                    yg0Var2.setVisibility(0);
                    le0Var.p(O0);
                    yg0Var2.g(O0, le0Var);
                } else {
                    yg0Var2.setVisibility(8);
                }
            }
        }
        wb wbVar = this.O;
        me meVar = this.N;
        TextView textView = this.P;
        if (stargiftattributebackdrop == null || savedStarGift.gift.resell_amount == null) {
            if (z) {
                textView.setVisibility(8);
                this.I.topMargin = cn.M(12.0f);
                this.I.bottomMargin = cn.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams2 = this.I;
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = 0;
            }
            if (z3) {
                textView.setPadding(cn.M(8.0f), b, cn.M(8.0f), b);
                yw2.q(12.0f, 1, 2131749936, textView, null);
                b2 = b;
            } else {
                textView.setPadding(cn.M(8.0f), b, cn.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift = savedStarGift.gift;
                long j = starGift.stars;
                long j2 = savedStarGift.convert_stars;
                if (j2 <= 0) {
                    j2 = starGift.convert_stars;
                }
                String concat = "XTR ".concat(uo6.E(Math.max(j, j2), ','));
                b2 = 0;
                textView.setText(eib.j1(false, concat, 0.66f, null));
            }
            if (z3) {
                this.x0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new a95(1090519039));
                imageView.setBackground(d7c.Z(cn.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.x0 = (byte) 2;
                this.y0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = cn.M(103.0f);
        } else {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams3 = this.I;
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
            textView.setPadding(cn.M(8.0f), 0, cn.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            nr2[] nr2VarArr = new nr2[1];
            boolean p = b98.p(savedStarGift.gift);
            TL_stars.StarGift starGift2 = savedStarGift.gift;
            kl klVar = kl.b;
            if (p) {
                textView.setText(eib.B1(eib.f1(true, "XTR " + ((Object) eib.P0(jl.j(starGift2 == null ? 0L : starGift2.getResellAmount(klVar).b, klVar).q(), 1.0f, ',')), 1.2f, nr2VarArr), true));
            } else if (starGift2.resale_ton_only && im3.n(starGift2.owner_id) == yuc.h(i4).e()) {
                textView.setText(eib.B1(eib.f1(true, "XTR " + ((Object) eib.P0(savedStarGift.gift.getResellAmount(klVar).q(), 1.0f, ',')), 1.2f, nr2VarArr), true));
            } else {
                textView.setText(eib.c1("XTR ".concat(uo6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, nr2VarArr));
            }
            nr2 nr2Var = nr2VarArr[0];
            if (nr2Var != null) {
                float M4 = cn.M(0.5f);
                nr2Var.r = 0.0f;
                nr2Var.s = M4;
            }
            int s = d7c.s(stargiftattributebackdrop.center_color | i, d7c.q1(0.55f, stargiftattributebackdrop.pattern_color | i));
            this.x0 = (byte) 0;
            wbVar.setBackground(new a95(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(d7c.Z(cn.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = cn.M(79.0f);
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
        yg0 yg0Var = this.H;
        if (document == null) {
            yg0Var.c();
            this.p0 = null;
        } else {
            if (this.p0 == document) {
                return;
            }
            this.p0 = document;
            TLRPC.PhotoSize y = mk4.y(document.thumbs, cn.M(100.0f), false, null, false);
            yg0Var.k(tz5.b(document), "80_80_nolimit_pcache", tz5.c(y, document), "80_80_nolimit_pcache", fw3.f(document, d7c.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.T != f) {
            this.T = f;
            TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uniqueStarGift == null ? null : (TL_stars.starGiftAttributeBackdrop) zfb.i(uniqueStarGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            int i = stargiftattributebackdrop == null ? -11184811 : stargiftattributebackdrop.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            yg0 yg0Var = this.H;
            yg0Var.setColorFilter(colorMatrixColorFilter);
            yg0Var.getImageReceiver().y0 = f == 0.0f;
            if (f > 0.0f) {
                yg0Var.getImageReceiver().w0();
                vi9 x = yg0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            yg0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? uo6.M0(2131742546, null) : "#".concat(uo6.E(r2.num, ','));
                v85 v85Var = this.f;
                if (!z2) {
                    v85Var.b(M0, true);
                    return;
                }
                v85Var.getClass();
                v85Var.b = M0;
                v85Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        TL_stars.SavedStarGift savedStarGift = this.j0;
        v85 v85Var = this.f;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
                if (!starGift.limited) {
                    v85Var.setBackdrop(null);
                    v85Var.setVisibility(8);
                    return;
                }
                v85Var.setVisibility(0);
                setRibbonColorKey(d7c.uj);
                v85Var.setStrokeColor(0);
                this.t0 = false;
                v85Var.setBackdrop(null);
                v85Var.b(uo6.a0(null, null, 2131750013, cn.p0(this.j0.gift.availability_total, 0)), true);
                return;
            }
            v85Var.setVisibility(0);
            if (this.j0.gift.resell_amount == null) {
                setRibbonColorKey(d7c.uj);
                v85Var.setStrokeColor(0);
                this.t0 = false;
                v85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) zfb.i(this.j0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                v85Var.b("#".concat(uo6.E(this.j0.gift.num, ',')), true);
                return;
            }
            int i = d7c.X5;
            z6c z6cVar = this.b;
            int s = d7c.s(d7c.u0(i, z6cVar), d7c.q1(0.04f, d7c.u0(d7c.A6, z6cVar)));
            setRibbonColorKey(d7c.dk);
            v85Var.setStrokeColor(s);
            this.t0 = true;
            v85Var.setBackdrop(null);
            v85Var.b(uo6.M0(2131749966, null), false);
            return;
        }
        TL_stars.StarGift starGift2 = this.g0;
        if (starGift2 == null) {
            s75 s75Var = this.f0;
            if (s75Var != null) {
                if (s75Var.b() <= 0) {
                    v85Var.setVisibility(8);
                    v85Var.setBackdrop(null);
                    v85Var.setStrokeColor(0);
                    this.t0 = false;
                    return;
                }
                v85Var.setVisibility(0);
                v85Var.setBackdrop(null);
                this.s0 = -1;
                v85Var.a(-2535425, -8229377);
                v85Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = uo6.a0(null, null, 2131749353, Integer.valueOf(this.f0.b()));
                v85Var.b = a0;
                v85Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.l0 || this.n0) {
            v85Var.setVisibility(0);
            setRibbonColorKey(d7c.uj);
            v85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) zfb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            v85Var.setStrokeColor(0);
            this.t0 = false;
            v85Var.b("#".concat(uo6.E(this.g0.num, ',')), true);
            return;
        }
        if (this.k0 && starGift2.availability_resale > 0) {
            v85Var.setVisibility(0);
            setRibbonColorKey(d7c.dk);
            v85Var.setStrokeColor(0);
            this.t0 = false;
            v85Var.setBackdrop(null);
            v85Var.b(uo6.M0(2131749907, null), false);
            return;
        }
        if (this.i0) {
            v85Var.setVisibility(0);
            setRibbonColorKey(d7c.uj);
            v85Var.setStrokeColor(0);
            this.t0 = false;
            v85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) zfb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            v85Var.b(uo6.a0(null, null, 2131750013, cn.p0(this.g0.availability_issued, 0)), true);
            return;
        }
        boolean z = starGift2.limited;
        if (z && starGift2.availability_remains <= 0) {
            v85Var.setVisibility(0);
            setRibbonColorKey(d7c.vj);
            v85Var.setStrokeColor(0);
            this.t0 = false;
            v85Var.setBackdrop(null);
            v85Var.b(uo6.M0(2131749842, null), true);
            return;
        }
        if (starGift2.auction) {
            v85Var.setVisibility(0);
            v85Var.setBackdrop(null);
            this.s0 = -1;
            v85Var.a(-2650077, -4227818);
            v85Var.setStrokeColor(0);
            this.t0 = false;
            if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                v85Var.b(uo6.M0(2131750011, null), true);
                return;
            } else {
                v85Var.b(uo6.M0(2131750012, null), true);
                return;
            }
        }
        if (starGift2.is_new) {
            v85Var.setVisibility(0);
            setRibbonColorKey(d7c.uj);
            v85Var.setStrokeColor(0);
            this.t0 = false;
            v85Var.setBackdrop(null);
            v85Var.b(uo6.M0(2131749972, null), true);
            return;
        }
        if (starGift2.require_premium) {
            v85Var.setVisibility(0);
            v85Var.setBackdrop(null);
            this.s0 = -1;
            v85Var.a(-2650077, -4227818);
            v85Var.setStrokeColor(0);
            this.t0 = false;
            v85Var.b(uo6.M0(2131750010, null), true);
            return;
        }
        if (!z) {
            v85Var.setBackdrop(null);
            v85Var.setStrokeColor(0);
            this.t0 = false;
            v85Var.setVisibility(8);
            return;
        }
        v85Var.setVisibility(0);
        setRibbonColorKey(d7c.uj);
        v85Var.setStrokeColor(0);
        this.t0 = false;
        v85Var.setBackdrop(null);
        v85Var.b(uo6.M0(2131750009, null), true);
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
        v85 v85Var;
        me meVar;
        TL_stars.SavedStarGift savedStarGift;
        TL_stars.SavedStarGift savedStarGift2;
        dl2 dl2Var;
        yg0 yg0Var;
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
                        v85Var = this.f;
                        if (v85Var != null) {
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
                        dl2Var = this.r0;
                        if (dl2Var != null) {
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
                    v85Var = this.f;
                    if (v85Var != null) {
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
                    dl2Var = this.r0;
                    if (dl2Var != null) {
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
                    v85Var = this.f;
                    if (v85Var != null) {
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
                    dl2Var = this.r0;
                    if (dl2Var != null) {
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
                v85Var = this.f;
                if (v85Var != null) {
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
                dl2Var = this.r0;
                if (dl2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.L;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = uo6.M0(2131750070, null);
                }
                sb.append(charSequence);
                textView = this.M;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                v85Var = this.f;
                if (v85Var != null && v85Var.getVisibility() == 0) {
                    text = v85Var.getText();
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
                    sb.append(uo6.M0(2131750078, null));
                }
                savedStarGift2 = this.j0;
                if (savedStarGift2 != null && !(savedStarGift2.gift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift2.name_hidden && (yg0Var = this.n) != null && yg0Var.getVisibility() == 0) {
                    n = im3.n(this.j0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(n));
                            if (b2 != null) {
                                str = lvc.r(b2);
                            }
                        } else {
                            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-n));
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
                dl2Var = this.r0;
                if (dl2Var != null && dl2Var.a.q) {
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
            v85Var = this.f;
            if (v85Var != null) {
                text = v85Var.getText();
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
                sb.append(uo6.M0(2131750078, null));
            }
            savedStarGift2 = this.j0;
            if (savedStarGift2 != null) {
                n = im3.n(this.j0.from_id);
                if (n != 0) {
                }
            }
            dl2Var = this.r0;
            if (dl2Var != null) {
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
        v85 v85Var = this.f;
        v85Var.setColor(i);
        v85Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        v85 v85Var = this.f;
        v85Var.setVisibility(0);
        setRibbonColorKey(d7c.uj);
        v85Var.setStrokeColor(0);
        this.t0 = false;
        v85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) zfb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        v85Var.b(uo6.a0(null, null, 2131750013, cn.p0(i, 0)), true);
    }

    @Override // w6c
    public final void updateColors() {
        int u0;
        yg0 yg0Var;
        int u02;
        try {
            boolean o = d7c.I.o();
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
            v85 v85Var = this.f;
            z6c z6cVar = this.b;
            if (v85Var != null) {
                int i = this.s0;
                if (i >= 0) {
                    y85 y85Var = v85Var.a;
                    ((Paint) y85Var.b).setColor(d7c.u0(i, z6cVar));
                    y85Var.invalidateSelf();
                }
                if (this.t0) {
                    v85Var.setStrokeColor(d7c.s(d7c.u0(d7c.X5, z6cVar), d7c.q1(0.04f, d7c.u0(d7c.A6, z6cVar))));
                }
                v85Var.invalidate();
            }
            if (this.u0 && (yg0Var = this.n) != null && (u02 = d7c.u0(d7c.fk, z6cVar)) != this.v0) {
                this.v0 = u02;
                yg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            r85 r85Var = this.e;
            if (r85Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && r85Var.m == iArr && (iArr[0] != (u0 = d7c.u0(d7c.vj, z6cVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    r85Var.n = null;
                }
                r85Var.invalidateSelf();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
