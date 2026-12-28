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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class p45 extends FrameLayout implements tie {
    public static final int[] A0 = {-2781403, -3635939};
    public final cg0 H;
    public FrameLayout.LayoutParams I;
    public final qt8 J;
    public final qt8 K;
    public final TextView L;
    public final TextView M;
    public final ie N;
    public final ub O;
    public final TextView P;
    public final TextView Q;
    public k6b R;
    public boolean S;
    public float T;
    public qfe U;
    public qfe V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final wie b;
    public boolean b0;
    public final zka c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final m45 e;
    public final sn e0;
    public final q45 f;
    public o35 f0;
    public TL_stars.StarGift g0;
    public final sd0 h;
    public boolean h0;
    public boolean i0;
    public dmc j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final cg0 n;
    public boolean n0;
    public o35 o0;
    public TLRPC.Document p0;
    public dmc q0;
    public final FrameLayout.LayoutParams r;
    public ji2 r0;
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

    public p45(int i, wie wieVar, Context context) {
        super(context);
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new sn(this, 0L, 320L, h63.h);
        this.s0 = -1;
        this.z0 = aje.I.o();
        this.a = i;
        this.b = wieVar;
        cxh.b(this, 0.04f, 1.5f);
        this.c = new zka(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        m45 m45Var = new m45(wieVar, frameLayout, true);
        this.e = m45Var;
        frameLayout.setBackground(m45Var);
        addView(frameLayout, nqh.e(-1, -1, yv7.D1));
        q45 q45Var = new q45(context);
        this.f = q45Var;
        addView(q45Var, nqh.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.H = cg0Var;
        cg0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = nqh.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(cg0Var, d);
        qt8 qt8Var = new qt8(3, wieVar, context);
        this.J = qt8Var;
        qt8Var.setImageReceiver(cg0Var.getImageReceiver());
        frameLayout.addView(qt8Var, nqh.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        qt8 qt8Var2 = new qt8(4, wieVar, context);
        this.K = qt8Var2;
        qt8Var2.setImageReceiver(cg0Var.getImageReceiver());
        frameLayout.addView(qt8Var2, nqh.e(44, 44, 17));
        qt8Var2.setAlpha(0.0f);
        qt8Var2.setScaleX(0.3f);
        qt8Var2.setScaleY(0.3f);
        qt8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i2 = aje.A6;
        cke.X(textView, i2, wieVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        TextView m = vs8.m(frameLayout, textView, nqh.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = m;
        cke.X(m, i2, wieVar);
        m.setGravity(17);
        m.setTextSize(1, 12.0f);
        frameLayout.addView(m, nqh.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        ie ieVar = new ie((byte) 25, context, (Object) this);
        this.N = ieVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(nm.o());
        textView2.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(ieVar, nqh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        ub ubVar = new ub(context, (byte) 13);
        this.O = ubVar;
        ubVar.setBackgroundColor(-16776961);
        ieVar.addView(ubVar, nqh.c(0.0f, 0));
        ieVar.addView(textView2, nqh.e(-2, 26, 17));
        ubVar.setBackground(new v45(aje.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(aje.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, nqh.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new sd0((wie) null);
        cg0 cg0Var2 = new cg0(context);
        this.n = cg0Var2;
        cg0Var2.setRoundRadius(nm.M(20.0f));
        cg0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = nqh.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(cg0Var2, d2);
        this.s = nqh.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView l = rh4.l(context, R.drawable.msg_limit_pin);
        l.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(l, nqh.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, nqh.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, nm.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, nqh.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(nm.o());
        textView4.setPadding(nm.M(5.0f), 0, nm.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, nqh.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        q45Var.setImportantForAccessibility(2);
    }

    private TL_stars.TL_starGiftUnique getUniqueStarGift() {
        dmc dmcVar = this.j0;
        if (dmcVar == null) {
            return null;
        }
        TL_stars.StarGift starGift = dmcVar.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) starGift;
        }
        return null;
    }

    private void setRibbonColorKey(int i) {
        this.f.setColor(aje.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        boolean o = aje.I.o();
        this.z0 = o;
        int i = this.y0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.x0 == 2 ? -4229632 : -2722014;
        this.O.setBackground(new v45(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(aje.Z(nm.M(10.0f), i));
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.uj));
        hashSet.add(Integer.valueOf(aje.vj));
        hashSet.add(Integer.valueOf(aje.dk));
        hashSet.add(Integer.valueOf(aje.fk));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(c16 c16Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        ie ieVar;
        float f5;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f6;
        Canvas canvas2 = canvas;
        cg0 cg0Var = this.n;
        cg0 cg0Var2 = this.H;
        m45 m45Var = this.e;
        q45 q45Var = this.f;
        Rect rect = this.W;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        ie ieVar2 = this.N;
        qt8 qt8Var = this.J;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? nm.M(63.0f) * f3 : 0.0f;
        m45Var.setBounds(0, 0, (int) f, (int) f2);
        m45Var.z = this.a0 ? f3 : 0.0f;
        m45Var.b(canvas2, f3);
        m45Var.z = 0.0f;
        m45Var.getPadding(rect);
        float Y1 = nm.Y1(f3, nm.M(80.0f), nm.M(120.0f));
        float f7 = f2 - M;
        cg0Var2.getImageReceiver().g0((f - Y1) / 2.0f, (f7 - Y1) / 2.0f, Y1, Y1);
        cg0Var2.getImageReceiver().g(canvas2);
        pa9 x = cg0Var2.getImageReceiver().x();
        if (x != null && x.m0) {
            c16Var.invalidate();
        }
        if (qt8Var.getVisibility() != 0) {
            f4 = 1.0f;
            ieVar = ieVar2;
            f5 = 0.0f;
        } else {
            if (qt8Var.getAlpha() > 0.0f) {
                canvas2.save();
                canvas2.translate((f - qt8Var.getMeasuredWidth()) / 2.0f, nm.V1(qt8Var.getY(), (f7 - qt8Var.getMeasuredHeight()) / 2.0f, f3));
                f4 = 1.0f;
                ieVar = ieVar2;
                f5 = 0.0f;
                imageView = imageView2;
                tL_starGiftUnique = uniqueStarGift;
                canvas2.saveLayerAlpha(0.0f, 0.0f, qt8Var.getWidth(), qt8Var.getHeight(), (int) (qt8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
                qt8Var.draw(canvas2);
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
                if (q45Var.getVisibility() == 0 || q45Var.getAlpha() <= f5) {
                    f6 = f4;
                } else {
                    canvas2.save();
                    canvas2.translate(f - nm.M(f4), nm.M(2.0f));
                    f6 = f4;
                    float V1 = nm.V1(f6, 1.25f, f3);
                    canvas2.scale(V1, V1);
                    canvas2.translate(-q45Var.getWidth(), f5);
                    q45Var.draw(canvas2);
                    canvas2.restore();
                }
                if (tL_starGiftUnique != null) {
                    if (this.U == null) {
                        this.U = new qfe(tL_starGiftUnique.title, 20.0f, nm.o());
                    }
                    if (this.V == null) {
                        this.V = new qfe(ki6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
                    }
                    qfe qfeVar = this.U;
                    qfeVar.p = f - nm.M(8.0f);
                    float f8 = f6 - f3;
                    qfeVar.c((f - this.U.j()) / 2.0f, ((f2 - nm.M(40.0f)) - (this.U.h() / 2.0f)) + (nm.M(50.0f) * f8), f3, -1, canvas);
                    qfe qfeVar2 = this.V;
                    qfeVar2.p = f - nm.M(8.0f);
                    qfeVar2.c((f - this.V.j()) / 2.0f, (nm.M(50.0f) * f8) + ((f2 - nm.M(19.0f)) - (this.V.h() / 2.0f)), 0.6f * f3, -1, canvas);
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
        if (q45Var.getVisibility() == 0) {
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
            ji2 ji2Var = new ji2(21, null, getContext());
            this.r0 = ji2Var;
            ji2Var.b(-1, aje.X5, aje.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, nqh.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.r0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        dmc dmcVar;
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
        FrameLayout frameLayout = this.w;
        if (z2) {
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new n45(this, z, (byte) 1)).start();
        } else {
            frameLayout.setVisibility(z ? 0 : 8);
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setScaleX(z ? 1.0f : 0.3f);
            frameLayout.setScaleY(z ? 1.0f : 0.3f);
        }
        g((this.b0 || !this.d0 || this.m0 || (dmcVar = this.j0) == null || !(dmcVar.gift instanceof TL_stars.TL_starGiftUnique)) ? false : true, z2);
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
        dmc dmcVar;
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (!z2) {
            this.e0.a(z);
        }
        invalidate();
        g((this.b0 || !z || this.m0 || (dmcVar = this.j0) == null || !(dmcVar.gift instanceof TL_stars.TL_starGiftUnique)) ? false : true, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.e.f(z, z2);
        ImageView imageView = this.x;
        if (z2) {
            imageView.animate().translationX(z ? nm.M(6.0f) : 0.0f).translationY(z ? nm.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(h63.h).start();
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
        qt8 qt8Var = this.K;
        if (z2) {
            qt8Var.setVisibility(0);
            qt8Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new n45(this, z, (byte) 0)).start();
        } else {
            qt8Var.setVisibility(z ? 0 : 8);
            qt8Var.setAlpha(z ? 1.0f : 0.0f);
            qt8Var.setScaleX(z ? 1.0f : 0.3f);
            qt8Var.setScaleY(z ? 1.0f : 0.3f);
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

    public o35 getPremiumTier() {
        return this.f0;
    }

    public dmc getSavedGift() {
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
        k6b k6bVar = this.R;
        ColorFilter colorFilter = null;
        if (k6bVar != null) {
            k6bVar.run();
            this.R = null;
        }
        j(starGift.getDocument(), starGift);
        rpc rpcVar = (rpc) o5b.i(starGift.attributes, rpc.class);
        m45 m45Var = this.e;
        m45Var.d(rpcVar);
        m45Var.e((xpc) o5b.i(starGift.attributes, xpc.class));
        boolean z8 = starGift.auction;
        int[] iArr = A0;
        wie wieVar = this.b;
        if (!z8 || (((z7 = starGift.sold_out) && !this.h0) || (z3 && starGift.availability_resale > 0))) {
            if (!starGift.require_premium || (starGift instanceof TL_stars.TL_starGiftUnique) || (z3 && starGift.availability_resale > 0)) {
                iArr = null;
            }
            m45Var.g(iArr);
        } else if (z7) {
            int i = aje.vj;
            int[] iArr2 = {aje.u0(i, wieVar), aje.u0(i, wieVar)};
            this.w0 = iArr2;
            m45Var.g(iArr2);
        } else {
            m45Var.g(iArr);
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
                int u0 = aje.u0(aje.fk, wieVar);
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
                    textView3.setText(ki6.M0(2131749785, null));
                    int s = rpcVar != null ? aje.s(rpcVar.center_color | (-16777216), aje.q1(0.55f, rpcVar.pattern_color | (-16777216))) : 1090519039;
                    this.x0 = (byte) 0;
                    int M = nm.M(13.0f);
                    int s2 = aje.s(s, 822083583);
                    int i7 = s;
                    ubVar.setBackground(aje.h0(M, M, M, M, i7, s2, s2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = nm.M(10.0f);
                    int s3 = aje.s(i7, 822083583);
                    imageView.setBackground(aje.h0(M2, M2, M2, M2, i7, s3, s3));
                } else if (z4) {
                    textView3.setPadding(nm.M(8.0f), 0, nm.M(10.0f), 0);
                    int s4 = aje.s(rpcVar.center_color | (-16777216), aje.q1(0.55f, rpcVar.pattern_color | (-16777216)));
                    if (d28.p(starGift)) {
                        vk vkVar = vk.b;
                        so2[] so2VarArr = new so2[1];
                        b = 0;
                        textView3.setText(s7b.B1(s7b.f1(true, "XTR " + ((Object) s7b.P0(uk.j(starGift.getResellAmount(vkVar).b, vkVar).q(), 1.0f, ',')), 1.2f, so2VarArr), true));
                        so2 so2Var = so2VarArr[0];
                        if (so2Var != null) {
                            float M3 = nm.M(0.5f);
                            so2Var.r = 0.0f;
                            so2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(s7b.b1("XTR ".concat(ki6.E(starGift.getResellStars(), ','))));
                    }
                    this.x0 = b;
                    ubVar.setBackground(new v45(1895825407, s4, z5));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(aje.Z(nm.M(10.0f), s4));
                    textView2.setBackground(aje.Z(nm.M(9.0f), s4));
                } else {
                    textView3.setPadding(nm.M(8.0f), 0, nm.M(10.0f), 0);
                    if (z3) {
                        long j2 = starGift.availability_resale;
                        if (j2 > 0) {
                            j = starGift.resell_min_stars;
                            if (j2 > 1 && j < gj7.w1(i5).r4.p.f()) {
                                z6 = true;
                                if (starGift.auction) {
                                    textView = textView3;
                                    if (starGift.availability_resale == 0) {
                                        textView.setText(ki6.M0(starGift.sold_out ? 2131750216 : 2131750217, null));
                                        this.x0 = (byte) 1;
                                        this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                        a();
                                        textView2.setBackground(aje.Z(nm.M(9.0f), rpcVar == null ? aje.s(rpcVar.center_color | (-16777216), aje.q1(0.55f, rpcVar.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(ki6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(s7b.j1(false, sb2.toString(), 0.71f, null));
                                this.x0 = (byte) 1;
                                this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                a();
                                textView2.setBackground(aje.Z(nm.M(9.0f), rpcVar == null ? aje.s(rpcVar.center_color | (-16777216), aje.q1(0.55f, rpcVar.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (starGift.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(ki6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(s7b.j1(false, sb22.toString(), 0.71f, null));
                            this.x0 = (byte) 1;
                            this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                            a();
                            textView2.setBackground(aje.Z(nm.M(9.0f), rpcVar == null ? aje.s(rpcVar.center_color | (-16777216), aje.q1(0.55f, rpcVar.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && starGift.can_upgrade) ? starGift.upgrade_stars : 0L) + starGift.stars;
                    z6 = false;
                    if (starGift.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(ki6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(s7b.j1(false, sb222.toString(), 0.71f, null));
                    this.x0 = (byte) 1;
                    this.y0 = starGift instanceof TL_stars.TL_starGiftUnique;
                    a();
                    textView2.setBackground(aje.Z(nm.M(9.0f), rpcVar == null ? aje.s(rpcVar.center_color | (-16777216), aje.q1(0.55f, rpcVar.pattern_color | (-16777216))) : 0));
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

    public final boolean i(dmc dmcVar, boolean z, boolean z2) {
        int i;
        byte b;
        byte b2;
        k6b k6bVar = this.R;
        if (k6bVar != null) {
            k6bVar.run();
            this.R = null;
        }
        j(dmcVar.gift.getDocument(), dmcVar);
        rpc rpcVar = (rpc) o5b.i(dmcVar.gift.attributes, rpc.class);
        m45 m45Var = this.e;
        m45Var.d(rpcVar);
        m45Var.e((xpc) o5b.i(dmcVar.gift.attributes, xpc.class));
        m45Var.g(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        cg0 cg0Var = this.H;
        cg0Var.setTranslationY(0.0f);
        qt8 qt8Var = this.J;
        qt8Var.L = true;
        qt8Var.M = false;
        qt8Var.invalidate();
        qt8Var.setBlendWithColor(rpcVar != null ? Integer.valueOf(aje.q1(0.75f, rpcVar.center_color | (-16777216))) : null);
        qt8 qt8Var2 = this.K;
        qt8Var2.L = true;
        qt8Var2.M = false;
        qt8Var2.invalidate();
        qt8Var2.setBlendWithColor(rpcVar != null ? Integer.valueOf(aje.q1(0.75f, rpcVar.center_color | (-16777216))) : null);
        int i2 = dmcVar.gift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        FrameLayout frameLayout = this.w;
        if (rpcVar != null) {
            i = -16777216;
            frameLayout.setBackground(aje.I(nm.M(20.0f), aje.a(0.1f, -0.2f, rpcVar.center_color | (-16777216))));
        } else {
            i = -16777216;
            int M = nm.M(20.0f);
            int i3 = aje.xi;
            wie wieVar = this.b;
            cke.B(frameLayout, aje.I(M, aje.u0(i3, wieVar)), cke.M(i3), wieVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        cg0Var.setLayoutParams(layoutParams);
        if (this.q0 == dmcVar) {
            qt8Var.setVisibility(0);
            qt8Var.animate().alpha(dmcVar.unsaved ? 1.0f : 0.0f).scaleX(dmcVar.unsaved ? 1.0f : 0.4f).scaleY(dmcVar.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(h63.h).withEndAction(new mj4(this, dmcVar, (byte) 24)).start();
        } else {
            qt8Var.setAlpha(dmcVar.unsaved ? 1.0f : 0.0f);
            qt8Var.setScaleX(dmcVar.unsaved ? 1.0f : 0.4f);
            qt8Var.setScaleY(dmcVar.unsaved ? 1.0f : 0.4f);
            qt8Var.setVisibility(dmcVar.unsaved ? 0 : 8);
        }
        boolean z3 = dmcVar.gift instanceof TL_stars.TL_starGiftUnique;
        cg0 cg0Var2 = this.n;
        cg0Var2.setColorFilter(null);
        this.u0 = false;
        cg0Var2.setLayoutParams(this.r);
        int i4 = this.a;
        if (z3 && dmcVar.name_hidden) {
            cg0Var2.setVisibility(8);
        } else if (dmcVar.name_hidden) {
            cg0Var2.setVisibility(0);
            vo2 a = m7b.a(44, "anonymous");
            int M2 = nm.M(16.0f);
            int M3 = nm.M(16.0f);
            a.e = M2;
            a.f = M3;
            cg0Var2.setImageDrawable(a);
        } else {
            long n = fj3.n(dmcVar.from_id);
            sd0 sd0Var = this.h;
            if (n > 0) {
                qzc b22 = gj7.w1(i4).b2(Long.valueOf(n));
                if (b22 != null) {
                    cg0Var2.setVisibility(0);
                    sd0Var.p(b22);
                    cg0Var2.g(b22, sd0Var);
                } else {
                    cg0Var2.setVisibility(8);
                }
            } else {
                tub O0 = gj7.w1(i4).O0(Long.valueOf(-n));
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
        if (rpcVar == null || dmcVar.gift.resell_amount == null) {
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
                du2.q(12.0f, 1, 2131749936, textView, null);
                b2 = b;
            } else {
                textView.setPadding(nm.M(8.0f), b, nm.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift = dmcVar.gift;
                long j = starGift.stars;
                long j2 = dmcVar.convert_stars;
                if (j2 <= 0) {
                    j2 = starGift.convert_stars;
                }
                String concat = "XTR ".concat(ki6.E(Math.max(j, j2), ','));
                b2 = 0;
                textView.setText(s7b.j1(false, concat, 0.66f, null));
            }
            if (z3) {
                this.x0 = b2;
                textView.setTextColor(-1);
                ubVar.setBackground(new v45(1090519039));
                imageView.setBackground(aje.Z(nm.M(10.0f), 1090519039));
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
            so2[] so2VarArr = new so2[1];
            boolean p = d28.p(dmcVar.gift);
            TL_stars.StarGift starGift2 = dmcVar.gift;
            vk vkVar = vk.b;
            if (p) {
                textView.setText(s7b.B1(s7b.f1(true, "XTR " + ((Object) s7b.P0(uk.j(starGift2 == null ? 0L : starGift2.getResellAmount(vkVar).b, vkVar).q(), 1.0f, ',')), 1.2f, so2VarArr), true));
            } else if (starGift2.resale_ton_only && fj3.n(starGift2.owner_id) == b6f.h(i4).e()) {
                textView.setText(s7b.B1(s7b.f1(true, "XTR " + ((Object) s7b.P0(dmcVar.gift.getResellAmount(vkVar).q(), 1.0f, ',')), 1.2f, so2VarArr), true));
            } else {
                textView.setText(s7b.c1("XTR ".concat(ki6.E(dmcVar.gift.getResellStars(), ',')), 0.95f, so2VarArr));
            }
            so2 so2Var = so2VarArr[0];
            if (so2Var != null) {
                float M4 = nm.M(0.5f);
                so2Var.r = 0.0f;
                so2Var.s = M4;
            }
            int s = aje.s(rpcVar.center_color | i, aje.q1(0.55f, rpcVar.pattern_color | i));
            this.x0 = (byte) 0;
            ubVar.setBackground(new v45(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(aje.Z(nm.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) ieVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) ieVar.getLayoutParams()).topMargin = nm.M(79.0f);
        }
        this.Q.setVisibility(8);
        this.q0 = dmcVar;
        this.o0 = null;
        dmc dmcVar2 = this.j0;
        this.f0 = null;
        this.g0 = null;
        this.i0 = false;
        this.j0 = dmcVar;
        this.k0 = false;
        this.l0 = false;
        this.m0 = z2;
        this.U = null;
        this.V = null;
        d(dmcVar.pinned_to_top && (!z3 || dmcVar.name_hidden), dmcVar2 == dmcVar);
        l();
        return dmcVar2 == dmcVar;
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
            TLRPC.PhotoSize y = og4.y(document.thumbs, nm.M(100.0f), false, null, false);
            cg0Var.k(yt5.b(document), "80_80_nolimit_pcache", yt5.c(y, document), "80_80_nolimit_pcache", at3.f(document, aje.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.T != f) {
            this.T = f;
            TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
            rpc rpcVar = uniqueStarGift == null ? null : (rpc) o5b.i(uniqueStarGift.attributes, rpc.class);
            int i = rpcVar == null ? -11184811 : rpcVar.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            cg0 cg0Var = this.H;
            cg0Var.setColorFilter(colorMatrixColorFilter);
            cg0Var.getImageReceiver().y0 = f == 0.0f;
            if (f > 0.0f) {
                cg0Var.getImageReceiver().v0();
                pa9 x = cg0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            cg0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? ki6.M0(2131742546, null) : "#".concat(ki6.E(r2.num, ','));
                q45 q45Var = this.f;
                if (!z2) {
                    q45Var.b(M0, true);
                    return;
                }
                q45Var.getClass();
                q45Var.b = M0;
                q45Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        dmc dmcVar = this.j0;
        q45 q45Var = this.f;
        if (dmcVar != null) {
            TL_stars.StarGift starGift = dmcVar.gift;
            if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
                if (!starGift.limited) {
                    q45Var.setBackdrop(null);
                    q45Var.setVisibility(8);
                    return;
                }
                q45Var.setVisibility(0);
                setRibbonColorKey(aje.uj);
                q45Var.setStrokeColor(0);
                this.t0 = false;
                q45Var.setBackdrop(null);
                q45Var.b(ki6.a0(null, null, 2131750013, nm.p0(this.j0.gift.availability_total, 0)), true);
                return;
            }
            q45Var.setVisibility(0);
            if (this.j0.gift.resell_amount == null) {
                setRibbonColorKey(aje.uj);
                q45Var.setStrokeColor(0);
                this.t0 = false;
                q45Var.setBackdrop((rpc) o5b.i(this.j0.gift.attributes, rpc.class));
                q45Var.b("#".concat(ki6.E(this.j0.gift.num, ',')), true);
                return;
            }
            int i = aje.X5;
            wie wieVar = this.b;
            int s = aje.s(aje.u0(i, wieVar), aje.q1(0.04f, aje.u0(aje.A6, wieVar)));
            setRibbonColorKey(aje.dk);
            q45Var.setStrokeColor(s);
            this.t0 = true;
            q45Var.setBackdrop(null);
            q45Var.b(ki6.M0(2131749966, null), false);
            return;
        }
        TL_stars.StarGift starGift2 = this.g0;
        if (starGift2 == null) {
            o35 o35Var = this.f0;
            if (o35Var != null) {
                if (o35Var.b() <= 0) {
                    q45Var.setVisibility(8);
                    q45Var.setBackdrop(null);
                    q45Var.setStrokeColor(0);
                    this.t0 = false;
                    return;
                }
                q45Var.setVisibility(0);
                q45Var.setBackdrop(null);
                this.s0 = -1;
                q45Var.a(-2535425, -8229377);
                q45Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = ki6.a0(null, null, 2131749353, Integer.valueOf(this.f0.b()));
                q45Var.b = a0;
                q45Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.l0 || this.n0) {
            q45Var.setVisibility(0);
            setRibbonColorKey(aje.uj);
            q45Var.setBackdrop((rpc) o5b.i(this.g0.attributes, rpc.class));
            q45Var.setStrokeColor(0);
            this.t0 = false;
            q45Var.b("#".concat(ki6.E(this.g0.num, ',')), true);
            return;
        }
        if (this.k0 && starGift2.availability_resale > 0) {
            q45Var.setVisibility(0);
            setRibbonColorKey(aje.dk);
            q45Var.setStrokeColor(0);
            this.t0 = false;
            q45Var.setBackdrop(null);
            q45Var.b(ki6.M0(2131749907, null), false);
            return;
        }
        if (this.i0) {
            q45Var.setVisibility(0);
            setRibbonColorKey(aje.uj);
            q45Var.setStrokeColor(0);
            this.t0 = false;
            q45Var.setBackdrop((rpc) o5b.i(this.g0.attributes, rpc.class));
            q45Var.b(ki6.a0(null, null, 2131750013, nm.p0(this.g0.availability_issued, 0)), true);
            return;
        }
        boolean z = starGift2.limited;
        if (z && starGift2.availability_remains <= 0) {
            q45Var.setVisibility(0);
            setRibbonColorKey(aje.vj);
            q45Var.setStrokeColor(0);
            this.t0 = false;
            q45Var.setBackdrop(null);
            q45Var.b(ki6.M0(2131749842, null), true);
            return;
        }
        if (starGift2.auction) {
            q45Var.setVisibility(0);
            q45Var.setBackdrop(null);
            this.s0 = -1;
            q45Var.a(-2650077, -4227818);
            q45Var.setStrokeColor(0);
            this.t0 = false;
            if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                q45Var.b(ki6.M0(2131750011, null), true);
                return;
            } else {
                q45Var.b(ki6.M0(2131750012, null), true);
                return;
            }
        }
        if (starGift2.is_new) {
            q45Var.setVisibility(0);
            setRibbonColorKey(aje.uj);
            q45Var.setStrokeColor(0);
            this.t0 = false;
            q45Var.setBackdrop(null);
            q45Var.b(ki6.M0(2131749972, null), true);
            return;
        }
        if (starGift2.require_premium) {
            q45Var.setVisibility(0);
            q45Var.setBackdrop(null);
            this.s0 = -1;
            q45Var.a(-2650077, -4227818);
            q45Var.setStrokeColor(0);
            this.t0 = false;
            q45Var.b(ki6.M0(2131750010, null), true);
            return;
        }
        if (!z) {
            q45Var.setBackdrop(null);
            q45Var.setStrokeColor(0);
            this.t0 = false;
            q45Var.setVisibility(8);
            return;
        }
        q45Var.setVisibility(0);
        setRibbonColorKey(aje.uj);
        q45Var.setStrokeColor(0);
        this.t0 = false;
        q45Var.setBackdrop(null);
        q45Var.b(ki6.M0(2131750009, null), true);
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
        q45 q45Var;
        ie ieVar;
        dmc dmcVar;
        dmc dmcVar2;
        ji2 ji2Var;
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
                dmc dmcVar3 = this.j0;
                if (dmcVar3 != null && (starGift = dmcVar3.gift) != null) {
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.title)) {
                        charSequence = this.j0.gift.title;
                        if (TextUtils.isEmpty(charSequence)) {
                        }
                        sb.append(charSequence);
                        textView = this.M;
                        if (textView != null) {
                        }
                        q45Var = this.f;
                        if (q45Var != null) {
                        }
                        ieVar = this.N;
                        if (ieVar != null) {
                        }
                        dmcVar = this.j0;
                        if (dmcVar != null) {
                        }
                        dmcVar2 = this.j0;
                        if (dmcVar2 != null) {
                        }
                        ji2Var = this.r0;
                        if (ji2Var != null) {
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
                    q45Var = this.f;
                    if (q45Var != null) {
                    }
                    ieVar = this.N;
                    if (ieVar != null) {
                    }
                    dmcVar = this.j0;
                    if (dmcVar != null) {
                    }
                    dmcVar2 = this.j0;
                    if (dmcVar2 != null) {
                    }
                    ji2Var = this.r0;
                    if (ji2Var != null) {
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
                    q45Var = this.f;
                    if (q45Var != null) {
                    }
                    ieVar = this.N;
                    if (ieVar != null) {
                    }
                    dmcVar = this.j0;
                    if (dmcVar != null) {
                    }
                    dmcVar2 = this.j0;
                    if (dmcVar2 != null) {
                    }
                    ji2Var = this.r0;
                    if (ji2Var != null) {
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
                q45Var = this.f;
                if (q45Var != null) {
                }
                ieVar = this.N;
                if (ieVar != null) {
                }
                dmcVar = this.j0;
                if (dmcVar != null) {
                }
                dmcVar2 = this.j0;
                if (dmcVar2 != null) {
                }
                ji2Var = this.r0;
                if (ji2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.L;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = ki6.M0(2131750070, null);
                }
                sb.append(charSequence);
                textView = this.M;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                q45Var = this.f;
                if (q45Var != null && q45Var.getVisibility() == 0) {
                    text = q45Var.getText();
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
                dmcVar = this.j0;
                if (dmcVar != null && dmcVar.unsaved) {
                    sb.append(", ");
                    sb.append(ki6.M0(2131750078, null));
                }
                dmcVar2 = this.j0;
                if (dmcVar2 != null && !(dmcVar2.gift instanceof TL_stars.TL_starGiftUnique) && !dmcVar2.name_hidden && (cg0Var = this.n) != null && cg0Var.getVisibility() == 0) {
                    n = fj3.n(this.j0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            qzc b2 = gj7.w1(i).b2(Long.valueOf(n));
                            if (b2 != null) {
                                str = n6f.r(b2);
                            }
                        } else {
                            tub O0 = gj7.w1(i).O0(Long.valueOf(-n));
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
                ji2Var = this.r0;
                if (ji2Var != null && ji2Var.a.q) {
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
            q45Var = this.f;
            if (q45Var != null) {
                text = q45Var.getText();
                if (!TextUtils.isEmpty(text)) {
                }
            }
            ieVar = this.N;
            if (ieVar != null) {
                sb.append(", ");
                sb.append(textView2.getText());
            }
            dmcVar = this.j0;
            if (dmcVar != null) {
                sb.append(", ");
                sb.append(ki6.M0(2131750078, null));
            }
            dmcVar2 = this.j0;
            if (dmcVar2 != null) {
                n = fj3.n(this.j0.from_id);
                if (n != 0) {
                }
            }
            ji2Var = this.r0;
            if (ji2Var != null) {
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
        q45 q45Var = this.f;
        q45Var.setColor(i);
        q45Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        q45 q45Var = this.f;
        q45Var.setVisibility(0);
        setRibbonColorKey(aje.uj);
        q45Var.setStrokeColor(0);
        this.t0 = false;
        q45Var.setBackdrop((rpc) o5b.i(this.g0.attributes, rpc.class));
        q45Var.b(ki6.a0(null, null, 2131750013, nm.p0(i, 0)), true);
    }

    @Override // tie
    public final void updateColors() {
        int u0;
        cg0 cg0Var;
        int u02;
        try {
            boolean o = aje.I.o();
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
            q45 q45Var = this.f;
            wie wieVar = this.b;
            if (q45Var != null) {
                int i = this.s0;
                if (i >= 0) {
                    t45 t45Var = q45Var.a;
                    ((Paint) t45Var.b).setColor(aje.u0(i, wieVar));
                    t45Var.invalidateSelf();
                }
                if (this.t0) {
                    q45Var.setStrokeColor(aje.s(aje.u0(aje.X5, wieVar), aje.q1(0.04f, aje.u0(aje.A6, wieVar))));
                }
                q45Var.invalidate();
            }
            if (this.u0 && (cg0Var = this.n) != null && (u02 = aje.u0(aje.fk, wieVar)) != this.v0) {
                this.v0 = u02;
                cg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            m45 m45Var = this.e;
            if (m45Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && m45Var.m == iArr && (iArr[0] != (u0 = aje.u0(aje.vj, wieVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    m45Var.n = null;
                }
                m45Var.invalidateSelf();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
