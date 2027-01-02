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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class b05 extends FrameLayout implements xue {
    public static final int[] A0 = {-2781403, -3635939};
    public final vf0 H;
    public FrameLayout.LayoutParams I;
    public final ln8 J;
    public final ln8 K;
    public final TextView L;
    public final TextView M;
    public final ke N;
    public final wb O;
    public final TextView P;
    public final TextView Q;
    public jwa R;
    public boolean S;
    public float T;
    public tre U;
    public tre V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final ave b;
    public boolean b0;
    public final vba c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final yz4 e;
    public final un e0;
    public final c05 f;
    public cz4 f0;
    public cwc g0;
    public final md0 h;
    public boolean h0;
    public boolean i0;
    public btc j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final vf0 n;
    public boolean n0;
    public cz4 o0;
    public dsb p0;
    public btc q0;
    public final FrameLayout.LayoutParams r;
    public cg2 r0;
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

    public b05(int i, ave aveVar, Context context) {
        super(context);
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new un(this, 0L, 320L, q33.h);
        this.s0 = -1;
        this.z0 = eve.I.o();
        this.a = i;
        this.b = aveVar;
        bai.b(this, 0.04f, 1.5f);
        this.c = new vba(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        yz4 yz4Var = new yz4(aveVar, frameLayout, true);
        this.e = yz4Var;
        frameLayout.setBackground(yz4Var);
        addView(frameLayout, f2i.e(-1, -1, jq7.D1));
        c05 c05Var = new c05(context);
        this.f = c05Var;
        addView(c05Var, f2i.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        vf0 vf0Var = new vf0(context);
        this.H = vf0Var;
        vf0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = f2i.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(vf0Var, d);
        ln8 ln8Var = new ln8(3, aveVar, context);
        this.J = ln8Var;
        ln8Var.setImageReceiver(vf0Var.getImageReceiver());
        frameLayout.addView(ln8Var, f2i.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        ln8 ln8Var2 = new ln8(4, aveVar, context);
        this.K = ln8Var2;
        ln8Var2.setImageReceiver(vf0Var.getImageReceiver());
        frameLayout.addView(ln8Var2, f2i.e(44, 44, 17));
        ln8Var2.setAlpha(0.0f);
        ln8Var2.setScaleX(0.3f);
        ln8Var2.setScaleY(0.3f);
        ln8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i2 = eve.A6;
        fwe.X(textView, i2, aveVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        TextView m = qm8.m(frameLayout, textView, f2i.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = m;
        fwe.X(m, i2, aveVar);
        m.setGravity(17);
        m.setTextSize(1, 12.0f);
        frameLayout.addView(m, f2i.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        ke keVar = new ke((byte) 25, context, (Object) this);
        this.N = keVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(pm.o());
        textView2.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(keVar, f2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 14);
        this.O = wbVar;
        wbVar.setBackgroundColor(-16776961);
        keVar.addView(wbVar, f2i.c(0.0f, 0));
        keVar.addView(textView2, f2i.e(-2, 26, 17));
        wbVar.setBackground(new g05(eve.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(eve.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, f2i.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new md0((ave) null);
        vf0 vf0Var2 = new vf0(context);
        this.n = vf0Var2;
        vf0Var2.setRoundRadius(pm.M(20.0f));
        vf0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = f2i.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(vf0Var2, d2);
        this.s = f2i.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView m2 = vd4.m(context, R.drawable.msg_limit_pin);
        m2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        m2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(m2, f2i.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, f2i.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, pm.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, f2i.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(pm.o());
        textView4.setPadding(pm.M(5.0f), 0, pm.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, f2i.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        c05Var.setImportantForAccessibility(2);
    }

    private kxc getUniqueStarGift() {
        btc btcVar = this.j0;
        if (btcVar == null) {
            return null;
        }
        cwc cwcVar = btcVar.gift;
        if (cwcVar instanceof kxc) {
            return (kxc) cwcVar;
        }
        return null;
    }

    private void setRibbonColorKey(int i) {
        this.f.setColor(eve.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        boolean o = eve.I.o();
        this.z0 = o;
        int i = this.y0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.x0 == 2 ? -4229632 : -2722014;
        this.O.setBackground(new g05(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(eve.Z(pm.M(10.0f), i));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.uj));
        hashSet.add(Integer.valueOf(eve.vj));
        hashSet.add(Integer.valueOf(eve.dk));
        hashSet.add(Integer.valueOf(eve.fk));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(qv5 qv5Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        ke keVar;
        float f5;
        ImageView imageView;
        kxc kxcVar;
        float f6;
        Canvas canvas2 = canvas;
        vf0 vf0Var = this.n;
        vf0 vf0Var2 = this.H;
        yz4 yz4Var = this.e;
        c05 c05Var = this.f;
        Rect rect = this.W;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        ke keVar2 = this.N;
        ln8 ln8Var = this.J;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        kxc uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? pm.M(63.0f) * f3 : 0.0f;
        yz4Var.setBounds(0, 0, (int) f, (int) f2);
        yz4Var.z = this.a0 ? f3 : 0.0f;
        yz4Var.b(canvas2, f3);
        yz4Var.z = 0.0f;
        yz4Var.getPadding(rect);
        float Y1 = pm.Y1(f3, pm.M(80.0f), pm.M(120.0f));
        float f7 = f2 - M;
        vf0Var2.getImageReceiver().g0((f - Y1) / 2.0f, (f7 - Y1) / 2.0f, Y1, Y1);
        vf0Var2.getImageReceiver().g(canvas2);
        n39 x = vf0Var2.getImageReceiver().x();
        if (x != null && x.m0) {
            qv5Var.invalidate();
        }
        if (ln8Var.getVisibility() != 0) {
            f4 = 1.0f;
            keVar = keVar2;
            f5 = 0.0f;
        } else {
            if (ln8Var.getAlpha() > 0.0f) {
                canvas2.save();
                canvas2.translate((f - ln8Var.getMeasuredWidth()) / 2.0f, pm.V1(ln8Var.getY(), (f7 - ln8Var.getMeasuredHeight()) / 2.0f, f3));
                f4 = 1.0f;
                keVar = keVar2;
                f5 = 0.0f;
                imageView = imageView2;
                kxcVar = uniqueStarGift;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ln8Var.getWidth(), ln8Var.getHeight(), (int) (ln8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
                ln8Var.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
                if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(pm.M(2.0f) + rect.left, pm.M(2.0f) + rect.top);
                    canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
                    frameLayout.draw(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                }
                if (vf0Var.getVisibility() == 0 && vf0Var.getAlpha() > f5) {
                    canvas2.save();
                    canvas2.translate(pm.M(2.0f) + rect.left, pm.M(2.0f) + rect.top);
                    vf0Var.draw(canvas2);
                    canvas2.restore();
                }
                if (c05Var.getVisibility() == 0 || c05Var.getAlpha() <= f5) {
                    f6 = f4;
                } else {
                    canvas2.save();
                    canvas2.translate(f - pm.M(f4), pm.M(2.0f));
                    f6 = f4;
                    float V1 = pm.V1(f6, 1.25f, f3);
                    canvas2.scale(V1, V1);
                    canvas2.translate(-c05Var.getWidth(), f5);
                    c05Var.draw(canvas2);
                    canvas2.restore();
                }
                if (kxcVar != null) {
                    if (this.U == null) {
                        this.U = new tre(kxcVar.title, 20.0f, pm.o());
                    }
                    if (this.V == null) {
                        this.V = new tre(md6.H(',', "Gift2CollectionNumber", kxcVar.num), 13.0f, null);
                    }
                    tre treVar = this.U;
                    treVar.p = f - pm.M(8.0f);
                    float f8 = f6 - f3;
                    treVar.c((f - this.U.j()) / 2.0f, ((f2 - pm.M(40.0f)) - (this.U.h() / 2.0f)) + (pm.M(50.0f) * f8), f3, -1, canvas);
                    tre treVar2 = this.V;
                    treVar2.p = f - pm.M(8.0f);
                    treVar2.c((f - this.V.j()) / 2.0f, (pm.M(50.0f) * f8) + ((f2 - pm.M(19.0f)) - (this.V.h() / 2.0f)), 0.6f * f3, -1, canvas);
                    canvas2 = canvas;
                }
                if (keVar != null && keVar.getVisibility() == 0) {
                    canvas2.save();
                    canvas2.translate(keVar.getX(), keVar.getY());
                    canvas.saveLayerAlpha(0.0f, 0.0f, keVar.getWidth(), keVar.getHeight(), (int) (keVar.getAlpha() * (f6 - f3) * 255.0f), 31);
                    canvas2 = canvas;
                    keVar.draw(canvas2);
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
            keVar = keVar2;
            f5 = 0.0f;
        }
        imageView = imageView2;
        kxcVar = uniqueStarGift;
        if (frameLayout.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(pm.M(2.0f) + rect.left, pm.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (vf0Var.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(pm.M(2.0f) + rect.left, pm.M(2.0f) + rect.top);
            vf0Var.draw(canvas2);
            canvas2.restore();
        }
        if (c05Var.getVisibility() == 0) {
        }
        f6 = f4;
        if (kxcVar != null) {
        }
        if (keVar != null) {
            canvas2.save();
            canvas2.translate(keVar.getX(), keVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, keVar.getWidth(), keVar.getHeight(), (int) (keVar.getAlpha() * (f6 - f3) * 255.0f), 31);
            canvas2 = canvas;
            keVar.draw(canvas2);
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
            cg2 cg2Var = new cg2(21, null, getContext());
            this.r0 = cg2Var;
            cg2Var.b(-1, eve.X5, eve.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, f2i.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.r0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        btc btcVar;
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
        FrameLayout frameLayout = this.w;
        if (z2) {
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new zz4(this, z, (byte) 1)).start();
        } else {
            frameLayout.setVisibility(z ? 0 : 8);
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setScaleX(z ? 1.0f : 0.3f);
            frameLayout.setScaleY(z ? 1.0f : 0.3f);
        }
        g((this.b0 || !this.d0 || this.m0 || (btcVar = this.j0) == null || !(btcVar.gift instanceof kxc)) ? false : true, z2);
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
        btc btcVar;
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (!z2) {
            this.e0.a(z);
        }
        invalidate();
        g((this.b0 || !z || this.m0 || (btcVar = this.j0) == null || !(btcVar.gift instanceof kxc)) ? false : true, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.e.f(z, z2);
        ImageView imageView = this.x;
        if (z2) {
            imageView.animate().translationX(z ? pm.M(6.0f) : 0.0f).translationY(z ? pm.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(q33.h).start();
            return;
        }
        imageView.animate().cancel();
        imageView.setTranslationX(z ? pm.M(6.0f) : 0.0f);
        imageView.setTranslationY(z ? pm.M(6.0f) : 0.0f);
    }

    public final void g(boolean z, boolean z2) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        ln8 ln8Var = this.K;
        if (z2) {
            ln8Var.setVisibility(0);
            ln8Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new zz4(this, z, (byte) 0)).start();
        } else {
            ln8Var.setVisibility(z ? 0 : 8);
            ln8Var.setAlpha(z ? 1.0f : 0.0f);
            ln8Var.setScaleX(z ? 1.0f : 0.3f);
            ln8Var.setScaleY(z ? 1.0f : 0.3f);
        }
    }

    public cwc getGift() {
        return this.g0;
    }

    public long getGiftId() {
        cwc cwcVar = this.g0;
        if (cwcVar != null) {
            return cwcVar.id;
        }
        return 0L;
    }

    public cz4 getPremiumTier() {
        return this.f0;
    }

    public btc getSavedGift() {
        return this.j0;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(cwc cwcVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        long j;
        boolean z6;
        TextView textView;
        byte b;
        boolean z7;
        jwa jwaVar = this.R;
        ColorFilter colorFilter = null;
        if (jwaVar != null) {
            jwaVar.run();
            this.R = null;
        }
        j(vci.b(cwcVar), cwcVar);
        qwc qwcVar = (qwc) nva.i(cwcVar.attributes, qwc.class);
        yz4 yz4Var = this.e;
        yz4Var.d(qwcVar);
        yz4Var.e((wwc) nva.i(cwcVar.attributes, wwc.class));
        boolean z8 = cwcVar.auction;
        int[] iArr = A0;
        ave aveVar = this.b;
        if (!z8 || (((z7 = cwcVar.sold_out) && !this.h0) || (z3 && cwcVar.availability_resale > 0))) {
            if (!cwcVar.require_premium || (cwcVar instanceof kxc) || (z3 && cwcVar.availability_resale > 0)) {
                iArr = null;
            }
            yz4Var.g(iArr);
        } else if (z7) {
            int i = eve.vj;
            int[] iArr2 = {eve.u0(i, aveVar), eve.u0(i, aveVar)};
            this.w0 = iArr2;
            yz4Var.g(iArr2);
        } else {
            yz4Var.g(iArr);
        }
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        vf0 vf0Var = this.H;
        vf0Var.setTranslationY(0.0f);
        this.J.setVisibility(8);
        int i2 = cwcVar.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        int i3 = z5 ? 0 : 8;
        TextView textView2 = this.y;
        textView2.setVisibility(i3);
        textView2.setTranslationX(cwcVar.resale_ton_only ? pm.M(23.0f) : 0.0f);
        textView2.setTranslationY(cwcVar.resale_ton_only ? pm.M(1.0f) : 0.0f);
        if (z5) {
            StringBuilder sb = new StringBuilder("+");
            int i4 = cwcVar.craft_chance_permille;
            sb.append((Object) (i4 <= 0 ? "<0.1%" : fc.R0(i4)));
            textView2.setText(sb.toString());
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 49;
        vf0Var.setLayoutParams(layoutParams);
        int i5 = this.a;
        vf0 vf0Var2 = this.n;
        if (!z4) {
            if ((!z3 || cwcVar.availability_resale <= 0) && cwcVar.locked_until_date > ConnectionsManager.getInstance(i5).getCurrentTime()) {
                vf0Var2.setVisibility(0);
                vf0Var2.setLayoutParams(this.s);
                int u0 = eve.u0(eve.fk, aveVar);
                this.v0 = u0;
                vf0Var2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                this.u0 = true;
                vf0Var2.setImageResource(R.drawable.mini_gift_lock);
                int i6 = (z5 || z4) ? 0 : 8;
                TextView textView3 = this.P;
                textView3.setVisibility(i6);
                textView3.setTextSize(1, 12.0f);
                wb wbVar = this.O;
                if (!z) {
                    textView3.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
                    textView3.setText(md6.M0(2131749785, null));
                    int s = qwcVar != null ? eve.s(qwcVar.center_color | (-16777216), eve.q1(0.55f, qwcVar.pattern_color | (-16777216))) : 1090519039;
                    this.x0 = (byte) 0;
                    int M = pm.M(13.0f);
                    int s2 = eve.s(s, 822083583);
                    int i7 = s;
                    wbVar.setBackground(eve.h0(M, M, M, M, i7, s2, s2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = pm.M(10.0f);
                    int s3 = eve.s(i7, 822083583);
                    imageView.setBackground(eve.h0(M2, M2, M2, M2, i7, s3, s3));
                } else if (z4) {
                    textView3.setPadding(pm.M(8.0f), 0, pm.M(10.0f), 0);
                    int s4 = eve.s(qwcVar.center_color | (-16777216), eve.q1(0.55f, qwcVar.pattern_color | (-16777216)));
                    if (ww7.p(cwcVar)) {
                        xk xkVar = xk.b;
                        jm2[] jm2VarArr = new jm2[1];
                        b = 0;
                        textView3.setText(oxa.B1(oxa.f1(true, "XTR " + ((Object) oxa.P0(wk.j(vci.c(cwcVar, xkVar).b, xkVar).q(), 1.0f, ',')), 1.2f, jm2VarArr), true));
                        jm2 jm2Var = jm2VarArr[0];
                        if (jm2Var != null) {
                            float M3 = pm.M(0.5f);
                            jm2Var.r = 0.0f;
                            jm2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(oxa.c1("XTR ".concat(md6.E(vci.c(cwcVar, xk.a).a(), ','))));
                    }
                    this.x0 = b;
                    wbVar.setBackground(new g05(1895825407, s4, z5));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(eve.Z(pm.M(10.0f), s4));
                    textView2.setBackground(eve.Z(pm.M(9.0f), s4));
                } else {
                    textView3.setPadding(pm.M(8.0f), 0, pm.M(10.0f), 0);
                    if (z3) {
                        long j2 = cwcVar.availability_resale;
                        if (j2 > 0) {
                            j = cwcVar.resell_min_stars;
                            if (j2 > 1 && j < rd7.w1(i5).r4.p.f()) {
                                z6 = true;
                                if (cwcVar.auction) {
                                    textView = textView3;
                                    if (cwcVar.availability_resale == 0) {
                                        textView.setText(md6.M0(cwcVar.sold_out ? 2131750216 : 2131750217, null));
                                        this.x0 = (byte) 1;
                                        this.y0 = cwcVar instanceof kxc;
                                        a();
                                        textView2.setBackground(eve.Z(pm.M(9.0f), qwcVar == null ? eve.s(qwcVar.center_color | (-16777216), eve.q1(0.55f, qwcVar.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(md6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(oxa.j1(false, sb2.toString(), 0.71f, null));
                                this.x0 = (byte) 1;
                                this.y0 = cwcVar instanceof kxc;
                                a();
                                textView2.setBackground(eve.Z(pm.M(9.0f), qwcVar == null ? eve.s(qwcVar.center_color | (-16777216), eve.q1(0.55f, qwcVar.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (cwcVar.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(md6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(oxa.j1(false, sb22.toString(), 0.71f, null));
                            this.x0 = (byte) 1;
                            this.y0 = cwcVar instanceof kxc;
                            a();
                            textView2.setBackground(eve.Z(pm.M(9.0f), qwcVar == null ? eve.s(qwcVar.center_color | (-16777216), eve.q1(0.55f, qwcVar.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && cwcVar.can_upgrade) ? cwcVar.upgrade_stars : 0L) + cwcVar.stars;
                    z6 = false;
                    if (cwcVar.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(md6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(oxa.j1(false, sb222.toString(), 0.71f, null));
                    this.x0 = (byte) 1;
                    this.y0 = cwcVar instanceof kxc;
                    a();
                    textView2.setBackground(eve.Z(pm.M(9.0f), qwcVar == null ? eve.s(qwcVar.center_color | (-16777216), eve.q1(0.55f, qwcVar.pattern_color | (-16777216))) : 0));
                }
                ke keVar = this.N;
                ((ViewGroup.MarginLayoutParams) keVar.getLayoutParams()).topMargin = pm.M(103.0f);
                ((FrameLayout.LayoutParams) keVar.getLayoutParams()).gravity = 49;
                this.Q.setVisibility(8);
                this.o0 = null;
                this.f0 = null;
                this.g0 = cwcVar;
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
        vf0Var2.setColorFilter(colorFilter);
        this.u0 = false;
        vf0Var2.setVisibility(8);
        if (z5) {
        }
        TextView textView32 = this.P;
        textView32.setVisibility(i6);
        textView32.setTextSize(1, 12.0f);
        wb wbVar2 = this.O;
        if (!z) {
        }
        ke keVar2 = this.N;
        ((ViewGroup.MarginLayoutParams) keVar2.getLayoutParams()).topMargin = pm.M(103.0f);
        ((FrameLayout.LayoutParams) keVar2.getLayoutParams()).gravity = 49;
        this.Q.setVisibility(8);
        this.o0 = null;
        this.f0 = null;
        this.g0 = cwcVar;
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

    public final boolean i(btc btcVar, boolean z, boolean z2) {
        int i;
        byte b;
        byte b2;
        jwa jwaVar = this.R;
        if (jwaVar != null) {
            jwaVar.run();
            this.R = null;
        }
        j(vci.b(btcVar.gift), btcVar);
        qwc qwcVar = (qwc) nva.i(btcVar.gift.attributes, qwc.class);
        yz4 yz4Var = this.e;
        yz4Var.d(qwcVar);
        yz4Var.e((wwc) nva.i(btcVar.gift.attributes, wwc.class));
        yz4Var.g(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        vf0 vf0Var = this.H;
        vf0Var.setTranslationY(0.0f);
        ln8 ln8Var = this.J;
        ln8Var.L = true;
        ln8Var.M = false;
        ln8Var.invalidate();
        ln8Var.setBlendWithColor(qwcVar != null ? Integer.valueOf(eve.q1(0.75f, qwcVar.center_color | (-16777216))) : null);
        ln8 ln8Var2 = this.K;
        ln8Var2.L = true;
        ln8Var2.M = false;
        ln8Var2.invalidate();
        ln8Var2.setBlendWithColor(qwcVar != null ? Integer.valueOf(eve.q1(0.75f, qwcVar.center_color | (-16777216))) : null);
        int i2 = btcVar.gift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        FrameLayout frameLayout = this.w;
        if (qwcVar != null) {
            i = -16777216;
            frameLayout.setBackground(eve.I(pm.M(20.0f), eve.a(0.1f, -0.2f, qwcVar.center_color | (-16777216))));
        } else {
            i = -16777216;
            int M = pm.M(20.0f);
            int i3 = eve.xi;
            ave aveVar = this.b;
            fwe.B(frameLayout, eve.I(M, eve.u0(i3, aveVar)), fwe.M(i3), aveVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        vf0Var.setLayoutParams(layoutParams);
        if (this.q0 == btcVar) {
            ln8Var.setVisibility(0);
            ln8Var.animate().alpha(btcVar.unsaved ? 1.0f : 0.0f).scaleX(btcVar.unsaved ? 1.0f : 0.4f).scaleY(btcVar.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(q33.h).withEndAction(new of4(this, btcVar, (byte) 24)).start();
        } else {
            ln8Var.setAlpha(btcVar.unsaved ? 1.0f : 0.0f);
            ln8Var.setScaleX(btcVar.unsaved ? 1.0f : 0.4f);
            ln8Var.setScaleY(btcVar.unsaved ? 1.0f : 0.4f);
            ln8Var.setVisibility(btcVar.unsaved ? 0 : 8);
        }
        boolean z3 = btcVar.gift instanceof kxc;
        vf0 vf0Var2 = this.n;
        vf0Var2.setColorFilter(null);
        this.u0 = false;
        vf0Var2.setLayoutParams(this.r);
        int i4 = this.a;
        if (z3 && btcVar.name_hidden) {
            vf0Var2.setVisibility(8);
        } else if (btcVar.name_hidden) {
            vf0Var2.setVisibility(0);
            mm2 a = ixa.a(44, "anonymous");
            int M2 = pm.M(16.0f);
            int M3 = pm.M(16.0f);
            a.e = M2;
            a.f = M3;
            vf0Var2.setImageDrawable(a);
        } else {
            long n = pth.n(btcVar.from_id);
            md0 md0Var = this.h;
            if (n > 0) {
                w8d b22 = rd7.w1(i4).b2(Long.valueOf(n));
                if (b22 != null) {
                    vf0Var2.setVisibility(0);
                    md0Var.p(b22);
                    vf0Var2.h(b22, md0Var);
                } else {
                    vf0Var2.setVisibility(8);
                }
            } else {
                jlb O0 = rd7.w1(i4).O0(Long.valueOf(-n));
                if (O0 != null) {
                    vf0Var2.setVisibility(0);
                    md0Var.o(O0);
                    vf0Var2.h(O0, md0Var);
                } else {
                    vf0Var2.setVisibility(8);
                }
            }
        }
        wb wbVar = this.O;
        ke keVar = this.N;
        TextView textView = this.P;
        if (qwcVar == null || btcVar.gift.resell_amount == null) {
            if (z) {
                textView.setVisibility(8);
                this.I.topMargin = pm.M(12.0f);
                this.I.bottomMargin = pm.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams2 = this.I;
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = 0;
            }
            if (z3) {
                textView.setPadding(pm.M(8.0f), b, pm.M(8.0f), b);
                s98.l(12.0f, 1, 2131749936, textView, null);
                b2 = b;
            } else {
                textView.setPadding(pm.M(8.0f), b, pm.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                cwc cwcVar = btcVar.gift;
                long j = cwcVar.stars;
                long j2 = btcVar.convert_stars;
                if (j2 <= 0) {
                    j2 = cwcVar.convert_stars;
                }
                String concat = "XTR ".concat(md6.E(Math.max(j, j2), ','));
                b2 = 0;
                textView.setText(oxa.j1(false, concat, 0.66f, null));
            }
            if (z3) {
                this.x0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new g05(1090519039));
                imageView.setBackground(eve.Z(pm.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.x0 = (byte) 2;
                this.y0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) keVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) keVar.getLayoutParams()).topMargin = pm.M(103.0f);
        } else {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams3 = this.I;
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
            textView.setPadding(pm.M(8.0f), 0, pm.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            jm2[] jm2VarArr = new jm2[1];
            boolean p = ww7.p(btcVar.gift);
            cwc cwcVar2 = btcVar.gift;
            xk xkVar = xk.b;
            if (p) {
                textView.setText(oxa.B1(oxa.f1(true, "XTR " + ((Object) oxa.P0(wk.j(cwcVar2 == null ? 0L : vci.c(cwcVar2, xkVar).b, xkVar).q(), 1.0f, ',')), 1.2f, jm2VarArr), true));
            } else if (cwcVar2.resale_ton_only && pth.n(cwcVar2.owner_id) == yhf.h(i4).e()) {
                textView.setText(oxa.B1(oxa.f1(true, "XTR " + ((Object) oxa.P0(vci.c(btcVar.gift, xkVar).q(), 1.0f, ',')), 1.2f, jm2VarArr), true));
            } else {
                textView.setText(oxa.d1("XTR ".concat(md6.E(vci.c(btcVar.gift, xk.a).a(), ',')), 0.95f, jm2VarArr));
            }
            jm2 jm2Var = jm2VarArr[0];
            if (jm2Var != null) {
                float M4 = pm.M(0.5f);
                jm2Var.r = 0.0f;
                jm2Var.s = M4;
            }
            int s = eve.s(qwcVar.center_color | i, eve.q1(0.55f, qwcVar.pattern_color | i));
            this.x0 = (byte) 0;
            wbVar.setBackground(new g05(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(eve.Z(pm.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) keVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) keVar.getLayoutParams()).topMargin = pm.M(79.0f);
        }
        this.Q.setVisibility(8);
        this.q0 = btcVar;
        this.o0 = null;
        btc btcVar2 = this.j0;
        this.f0 = null;
        this.g0 = null;
        this.i0 = false;
        this.j0 = btcVar;
        this.k0 = false;
        this.l0 = false;
        this.m0 = z2;
        this.U = null;
        this.V = null;
        d(btcVar.pinned_to_top && (!z3 || btcVar.name_hidden), btcVar2 == btcVar);
        l();
        return btcVar2 == btcVar;
    }

    public final void j(dsb dsbVar, TLObject tLObject) {
        vf0 vf0Var = this.H;
        if (dsbVar == null) {
            vf0Var.c();
            this.p0 = null;
        } else {
            if (this.p0 == dsbVar) {
                return;
            }
            this.p0 = dsbVar;
            qnc y = sc4.y(dsbVar.thumbs, pm.M(100.0f), false, null, false);
            vf0Var.k(vo5.b(dsbVar), "80_80_nolimit_pcache", vo5.c(y, dsbVar), "80_80_nolimit_pcache", iuh.e(dsbVar, eve.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.T != f) {
            this.T = f;
            kxc uniqueStarGift = getUniqueStarGift();
            qwc qwcVar = uniqueStarGift == null ? null : (qwc) nva.i(uniqueStarGift.attributes, qwc.class);
            int i = qwcVar == null ? -11184811 : qwcVar.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            vf0 vf0Var = this.H;
            vf0Var.setColorFilter(colorMatrixColorFilter);
            vf0Var.getImageReceiver().y0 = f == 0.0f;
            if (f > 0.0f) {
                vf0Var.getImageReceiver().v0();
                n39 x = vf0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            vf0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? md6.M0(2131742447, null) : "#".concat(md6.E(r2.num, ','));
                c05 c05Var = this.f;
                if (!z2) {
                    c05Var.b(M0, true);
                    return;
                }
                c05Var.getClass();
                c05Var.b = M0;
                c05Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        btc btcVar = this.j0;
        c05 c05Var = this.f;
        if (btcVar != null) {
            cwc cwcVar = btcVar.gift;
            if (!(cwcVar instanceof kxc)) {
                if (!cwcVar.limited) {
                    c05Var.setBackdrop(null);
                    c05Var.setVisibility(8);
                    return;
                }
                c05Var.setVisibility(0);
                setRibbonColorKey(eve.uj);
                c05Var.setStrokeColor(0);
                this.t0 = false;
                c05Var.setBackdrop(null);
                c05Var.b(md6.a0(null, null, 2131750013, pm.p0(this.j0.gift.availability_total, 0)), true);
                return;
            }
            c05Var.setVisibility(0);
            if (this.j0.gift.resell_amount == null) {
                setRibbonColorKey(eve.uj);
                c05Var.setStrokeColor(0);
                this.t0 = false;
                c05Var.setBackdrop((qwc) nva.i(this.j0.gift.attributes, qwc.class));
                c05Var.b("#".concat(md6.E(this.j0.gift.num, ',')), true);
                return;
            }
            int i = eve.X5;
            ave aveVar = this.b;
            int s = eve.s(eve.u0(i, aveVar), eve.q1(0.04f, eve.u0(eve.A6, aveVar)));
            setRibbonColorKey(eve.dk);
            c05Var.setStrokeColor(s);
            this.t0 = true;
            c05Var.setBackdrop(null);
            c05Var.b(md6.M0(2131749966, null), false);
            return;
        }
        cwc cwcVar2 = this.g0;
        if (cwcVar2 == null) {
            cz4 cz4Var = this.f0;
            if (cz4Var != null) {
                if (cz4Var.b() <= 0) {
                    c05Var.setVisibility(8);
                    c05Var.setBackdrop(null);
                    c05Var.setStrokeColor(0);
                    this.t0 = false;
                    return;
                }
                c05Var.setVisibility(0);
                c05Var.setBackdrop(null);
                this.s0 = -1;
                c05Var.a(-2535425, -8229377);
                c05Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = md6.a0(null, null, 2131749353, Integer.valueOf(this.f0.b()));
                c05Var.b = a0;
                c05Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.l0 || this.n0) {
            c05Var.setVisibility(0);
            setRibbonColorKey(eve.uj);
            c05Var.setBackdrop((qwc) nva.i(this.g0.attributes, qwc.class));
            c05Var.setStrokeColor(0);
            this.t0 = false;
            c05Var.b("#".concat(md6.E(this.g0.num, ',')), true);
            return;
        }
        if (this.k0 && cwcVar2.availability_resale > 0) {
            c05Var.setVisibility(0);
            setRibbonColorKey(eve.dk);
            c05Var.setStrokeColor(0);
            this.t0 = false;
            c05Var.setBackdrop(null);
            c05Var.b(md6.M0(2131749907, null), false);
            return;
        }
        if (this.i0) {
            c05Var.setVisibility(0);
            setRibbonColorKey(eve.uj);
            c05Var.setStrokeColor(0);
            this.t0 = false;
            c05Var.setBackdrop((qwc) nva.i(this.g0.attributes, qwc.class));
            c05Var.b(md6.a0(null, null, 2131750013, pm.p0(this.g0.availability_issued, 0)), true);
            return;
        }
        boolean z = cwcVar2.limited;
        if (z && cwcVar2.availability_remains <= 0) {
            c05Var.setVisibility(0);
            setRibbonColorKey(eve.vj);
            c05Var.setStrokeColor(0);
            this.t0 = false;
            c05Var.setBackdrop(null);
            c05Var.b(md6.M0(2131749842, null), true);
            return;
        }
        if (cwcVar2.auction) {
            c05Var.setVisibility(0);
            c05Var.setBackdrop(null);
            this.s0 = -1;
            c05Var.a(-2650077, -4227818);
            c05Var.setStrokeColor(0);
            this.t0 = false;
            if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                c05Var.b(md6.M0(2131750011, null), true);
                return;
            } else {
                c05Var.b(md6.M0(2131750012, null), true);
                return;
            }
        }
        if (cwcVar2.is_new) {
            c05Var.setVisibility(0);
            setRibbonColorKey(eve.uj);
            c05Var.setStrokeColor(0);
            this.t0 = false;
            c05Var.setBackdrop(null);
            c05Var.b(md6.M0(2131749972, null), true);
            return;
        }
        if (cwcVar2.require_premium) {
            c05Var.setVisibility(0);
            c05Var.setBackdrop(null);
            this.s0 = -1;
            c05Var.a(-2650077, -4227818);
            c05Var.setStrokeColor(0);
            this.t0 = false;
            c05Var.b(md6.M0(2131750010, null), true);
            return;
        }
        if (!z) {
            c05Var.setBackdrop(null);
            c05Var.setStrokeColor(0);
            this.t0 = false;
            c05Var.setVisibility(8);
            return;
        }
        c05Var.setVisibility(0);
        setRibbonColorKey(eve.uj);
        c05Var.setStrokeColor(0);
        this.t0 = false;
        c05Var.setBackdrop(null);
        c05Var.b(md6.M0(2131750009, null), true);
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
        cwc cwcVar;
        TextView textView;
        c05 c05Var;
        ke keVar;
        btc btcVar;
        btc btcVar2;
        cg2 cg2Var;
        vf0 vf0Var;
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
                btc btcVar3 = this.j0;
                if (btcVar3 != null && (cwcVar = btcVar3.gift) != null) {
                    if ((cwcVar instanceof kxc) && !TextUtils.isEmpty(cwcVar.title)) {
                        charSequence = this.j0.gift.title;
                        if (TextUtils.isEmpty(charSequence)) {
                        }
                        sb.append(charSequence);
                        textView = this.M;
                        if (textView != null) {
                        }
                        c05Var = this.f;
                        if (c05Var != null) {
                        }
                        keVar = this.N;
                        if (keVar != null) {
                        }
                        btcVar = this.j0;
                        if (btcVar != null) {
                        }
                        btcVar2 = this.j0;
                        if (btcVar2 != null) {
                        }
                        cg2Var = this.r0;
                        if (cg2Var != null) {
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
                    c05Var = this.f;
                    if (c05Var != null) {
                    }
                    keVar = this.N;
                    if (keVar != null) {
                    }
                    btcVar = this.j0;
                    if (btcVar != null) {
                    }
                    btcVar2 = this.j0;
                    if (btcVar2 != null) {
                    }
                    cg2Var = this.r0;
                    if (cg2Var != null) {
                    }
                    accessibilityNodeInfo.setContentDescription(sb.toString());
                }
                cwc cwcVar2 = this.g0;
                if (cwcVar2 != null && (cwcVar2 instanceof kxc) && !TextUtils.isEmpty(cwcVar2.title)) {
                    charSequence = this.g0.title;
                    if (TextUtils.isEmpty(charSequence)) {
                    }
                    sb.append(charSequence);
                    textView = this.M;
                    if (textView != null) {
                    }
                    c05Var = this.f;
                    if (c05Var != null) {
                    }
                    keVar = this.N;
                    if (keVar != null) {
                    }
                    btcVar = this.j0;
                    if (btcVar != null) {
                    }
                    btcVar2 = this.j0;
                    if (btcVar2 != null) {
                    }
                    cg2Var = this.r0;
                    if (cg2Var != null) {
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
                c05Var = this.f;
                if (c05Var != null) {
                }
                keVar = this.N;
                if (keVar != null) {
                }
                btcVar = this.j0;
                if (btcVar != null) {
                }
                btcVar2 = this.j0;
                if (btcVar2 != null) {
                }
                cg2Var = this.r0;
                if (cg2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.L;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = md6.M0(2131750070, null);
                }
                sb.append(charSequence);
                textView = this.M;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                c05Var = this.f;
                if (c05Var != null && c05Var.getVisibility() == 0) {
                    text = c05Var.getText();
                    if (!TextUtils.isEmpty(text)) {
                        sb.append(", ");
                        sb.append(text);
                    }
                }
                keVar = this.N;
                if (keVar != null && keVar.getVisibility() == 0 && (textView2 = this.P) != null && textView2.getVisibility() == 0 && !TextUtils.isEmpty(textView2.getText())) {
                    sb.append(", ");
                    sb.append(textView2.getText());
                }
                btcVar = this.j0;
                if (btcVar != null && btcVar.unsaved) {
                    sb.append(", ");
                    sb.append(md6.M0(2131750078, null));
                }
                btcVar2 = this.j0;
                if (btcVar2 != null && !(btcVar2.gift instanceof kxc) && !btcVar2.name_hidden && (vf0Var = this.n) != null && vf0Var.getVisibility() == 0) {
                    n = pth.n(this.j0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            w8d b2 = rd7.w1(i).b2(Long.valueOf(n));
                            if (b2 != null) {
                                str = hif.r(b2);
                            }
                        } else {
                            jlb O0 = rd7.w1(i).O0(Long.valueOf(-n));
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
                cg2Var = this.r0;
                if (cg2Var != null && cg2Var.a.q) {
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
            c05Var = this.f;
            if (c05Var != null) {
                text = c05Var.getText();
                if (!TextUtils.isEmpty(text)) {
                }
            }
            keVar = this.N;
            if (keVar != null) {
                sb.append(", ");
                sb.append(textView2.getText());
            }
            btcVar = this.j0;
            if (btcVar != null) {
                sb.append(", ");
                sb.append(md6.M0(2131750078, null));
            }
            btcVar2 = this.j0;
            if (btcVar2 != null) {
                n = pth.n(this.j0.from_id);
                if (n != 0) {
                }
            }
            cg2Var = this.r0;
            if (cg2Var != null) {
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
        c05 c05Var = this.f;
        c05Var.setColor(i);
        c05Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        c05 c05Var = this.f;
        c05Var.setVisibility(0);
        setRibbonColorKey(eve.uj);
        c05Var.setStrokeColor(0);
        this.t0 = false;
        c05Var.setBackdrop((qwc) nva.i(this.g0.attributes, qwc.class));
        c05Var.b(md6.a0(null, null, 2131750013, pm.p0(i, 0)), true);
    }

    @Override // xue
    public final void updateColors() {
        int u0;
        vf0 vf0Var;
        int u02;
        try {
            boolean o = eve.I.o();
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
            c05 c05Var = this.f;
            ave aveVar = this.b;
            if (c05Var != null) {
                int i = this.s0;
                if (i >= 0) {
                    e05 e05Var = c05Var.a;
                    ((Paint) e05Var.b).setColor(eve.u0(i, aveVar));
                    e05Var.invalidateSelf();
                }
                if (this.t0) {
                    c05Var.setStrokeColor(eve.s(eve.u0(eve.X5, aveVar), eve.q1(0.04f, eve.u0(eve.A6, aveVar))));
                }
                c05Var.invalidate();
            }
            if (this.u0 && (vf0Var = this.n) != null && (u02 = eve.u0(eve.fk, aveVar)) != this.v0) {
                this.v0 = u02;
                vf0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            yz4 yz4Var = this.e;
            if (yz4Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && yz4Var.m == iArr && (iArr[0] != (u0 = eve.u0(eve.vj, aveVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    yz4Var.n = null;
                }
                yz4Var.invalidateSelf();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
