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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class py4 extends FrameLayout implements hqb {
    public static final int[] w0 = {-2781403, -3635939};
    public final de0 E;
    public FrameLayout.LayoutParams F;
    public final fn8 G;
    public final fn8 H;
    public final TextView I;
    public final TextView J;
    public final yc K;
    public final sb L;
    public final TextView M;
    public final TextView N;
    public u0b O;
    public boolean P;
    public float Q;
    public enb R;
    public enb S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public final lm a0;
    public final kqb b;
    public mx4 b0;
    public final ffa c;
    public TL_stars.StarGift c0;
    public final FrameLayout d;
    public boolean d0;
    public final my4 e;
    public boolean e0;
    public final qy4 f;
    public TL_stars.SavedStarGift f0;
    public boolean g0;
    public final rb0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public mx4 k0;
    public TLRPC.Document l0;
    public TL_stars.SavedStarGift m0;
    public final de0 n;
    public xg2 n0;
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

    public py4(int i, kqb kqbVar, Context context) {
        super(context);
        this.Q = -1.0f;
        this.T = new Rect();
        this.a0 = new lm(this, 0L, 320L, t43.h);
        this.o0 = -1;
        this.v0 = pqb.I.o();
        this.a = i;
        this.b = kqbVar;
        g1f.b(this, 0.04f, 1.5f);
        this.c = new ffa(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        my4 my4Var = new my4(frameLayout, kqbVar, true);
        this.e = my4Var;
        frameLayout.setBackground(my4Var);
        addView(frameLayout, que.e(-1, -1, ep7.D1));
        qy4 qy4Var = new qy4(context);
        this.f = qy4Var;
        addView(qy4Var, que.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        de0 de0Var = new de0(context);
        this.E = de0Var;
        de0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = que.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(de0Var, d);
        fn8 fn8Var = new fn8(3, kqbVar, context);
        this.G = fn8Var;
        fn8Var.setImageReceiver(de0Var.getImageReceiver());
        frameLayout.addView(fn8Var, que.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        fn8 fn8Var2 = new fn8(4, kqbVar, context);
        this.H = fn8Var2;
        fn8Var2.setImageReceiver(de0Var.getImageReceiver());
        frameLayout.addView(fn8Var2, que.e(44, 44, 17));
        fn8Var2.setAlpha(0.0f);
        fn8Var2.setScaleX(0.3f);
        fn8Var2.setScaleY(0.3f);
        fn8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i2 = pqb.G6;
        nrb.X(textView, i2, kqbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        TextView l = km8.l(frameLayout, textView, que.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        nrb.X(l, i2, kqbVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, que.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        yc ycVar = new yc((byte) 23, context, (Object) this);
        this.K = ycVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(gl.o());
        textView2.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(ycVar, que.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        sb sbVar = new sb(context, (byte) 13);
        this.L = sbVar;
        sbVar.setBackgroundColor(-16776961);
        ycVar.addView(sbVar, que.c(0.0f, 0));
        ycVar.addView(textView2, que.e(-2, 26, 17));
        sbVar.setBackground(new uy4(pqb.I.o() ? 518759725 : 1088989954));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        textView3.setTextColor(pqb.I.o() ? -1333971 : -2722014);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, que.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new rb0((kqb) null);
        de0 de0Var2 = new de0(context);
        this.n = de0Var2;
        de0Var2.setRoundRadius(gl.M(20.0f));
        de0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = que.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(de0Var2, d2);
        this.s = que.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = me4.k(context, R.drawable.msg_limit_pin);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, que.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, que.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.mini_gram_14);
        imageView.setPadding(0, gl.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, que.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(gl.o());
        textView4.setPadding(gl.M(5.0f), 0, gl.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, que.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        qy4Var.setImportantForAccessibility(2);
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
        this.f.setColor(pqb.v0(i, this.b));
        this.o0 = i;
    }

    public final void a() {
        boolean o = pqb.I.o();
        this.v0 = o;
        int i = this.u0 ? 1090519039 : o ? 518759725 : 1088989954;
        int i2 = o ? -1333971 : this.t0 == 2 ? -4229632 : -2722014;
        this.L.setBackground(new uy4(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(pqb.b0(gl.M(10.0f), i));
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Cj));
        hashSet.add(Integer.valueOf(pqb.Dj));
        hashSet.add(Integer.valueOf(pqb.lk));
        hashSet.add(Integer.valueOf(pqb.nk));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public void b(cv5 cv5Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        yc ycVar;
        float f5;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f6;
        Canvas canvas2 = canvas;
        de0 de0Var = this.n;
        de0 de0Var2 = this.E;
        my4 my4Var = this.e;
        qy4 qy4Var = this.f;
        Rect rect = this.T;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        yc ycVar2 = this.K;
        fn8 fn8Var = this.G;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        float M = uniqueStarGift != null ? gl.M(63.0f) * f3 : 0.0f;
        my4Var.setBounds(0, 0, (int) f, (int) f2);
        my4Var.b(canvas2, f3);
        my4Var.getPadding(rect);
        float V1 = gl.V1(f3, gl.M(80.0f), gl.M(120.0f));
        float f7 = f2 - M;
        de0Var2.getImageReceiver().i0((f - V1) / 2.0f, (f7 - V1) / 2.0f, V1, V1);
        de0Var2.getImageReceiver().h(canvas2, null);
        j49 y = de0Var2.getImageReceiver().y();
        if (y != null && y.l0) {
            cv5Var.invalidate();
        }
        if (fn8Var.getVisibility() != 0 || fn8Var.getAlpha() <= 0.0f) {
            f4 = 1.0f;
            ycVar = ycVar2;
            f5 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
        } else {
            canvas2.save();
            canvas2.translate((f - fn8Var.getMeasuredWidth()) / 2.0f, gl.S1(fn8Var.getY(), (f7 - fn8Var.getMeasuredHeight()) / 2.0f, f3));
            f4 = 1.0f;
            ycVar = ycVar2;
            f5 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
            canvas2.saveLayerAlpha(0.0f, 0.0f, fn8Var.getWidth(), fn8Var.getHeight(), (int) (fn8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
            fn8Var.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f5) {
            canvas2.save();
            canvas2.translate(gl.M(2.0f) + rect.left, gl.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (de0Var.getVisibility() == 0 && de0Var.getAlpha() > f5) {
            canvas2.save();
            canvas2.translate(gl.M(2.0f) + rect.left, gl.M(2.0f) + rect.top);
            de0Var.draw(canvas2);
            canvas2.restore();
        }
        if (qy4Var.getVisibility() != 0 || qy4Var.getAlpha() <= f5) {
            f6 = f4;
        } else {
            canvas2.save();
            canvas2.translate(f - gl.M(f4), gl.M(2.0f));
            f6 = f4;
            float S1 = gl.S1(f6, 1.25f, f3);
            canvas2.scale(S1, S1);
            canvas2.translate(-qy4Var.getWidth(), f5);
            qy4Var.draw(canvas2);
            canvas2.restore();
        }
        if (tL_starGiftUnique != null) {
            if (this.R == null) {
                this.R = new enb(tL_starGiftUnique.title, 20.0f, gl.o());
            }
            if (this.S == null) {
                this.S = new enb(sc6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
            }
            enb enbVar = this.R;
            enbVar.p = f - gl.M(8.0f);
            float f8 = f6 - f3;
            enbVar.c((f - this.R.j()) / 2.0f, ((f2 - gl.M(40.0f)) - (this.R.h() / 2.0f)) + (gl.M(50.0f) * f8), f3, -1, canvas);
            enb enbVar2 = this.S;
            enbVar2.p = f - gl.M(8.0f);
            enbVar2.c((f - this.S.j()) / 2.0f, (gl.M(50.0f) * f8) + ((f2 - gl.M(19.0f)) - (this.S.h() / 2.0f)), 0.6f * f3, -1, canvas);
            canvas2 = canvas;
        }
        if (ycVar != null && ycVar.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(ycVar.getX(), ycVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, ycVar.getWidth(), ycVar.getHeight(), (int) (ycVar.getAlpha() * (f6 - f3) * 255.0f), 31);
            canvas2 = canvas;
            ycVar.draw(canvas2);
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
            xg2 xg2Var = new xg2(21, null, getContext());
            this.n0 = xg2Var;
            xg2Var.b(-1, pqb.d6, pqb.k7);
            this.n0.setDrawUnchecked(false);
            this.d.addView(this.n0, que.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            frameLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new ny4(this, z, (byte) 1)).start();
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
            imageView.animate().translationX(z ? gl.M(6.0f) : 0.0f).translationY(z ? gl.M(6.0f) : 0.0f).setDuration(320L).setInterpolator(t43.h).start();
            return;
        }
        imageView.animate().cancel();
        imageView.setTranslationX(z ? gl.M(6.0f) : 0.0f);
        imageView.setTranslationY(z ? gl.M(6.0f) : 0.0f);
    }

    public final void g(boolean z, boolean z2) {
        if (this.V == z) {
            return;
        }
        this.V = z;
        fn8 fn8Var = this.H;
        if (z2) {
            fn8Var.setVisibility(0);
            fn8Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.3f).scaleY(z ? 1.0f : 0.3f).withEndAction(new ny4(this, z, (byte) 0)).start();
        } else {
            fn8Var.setVisibility(z ? 0 : 8);
            fn8Var.setAlpha(z ? 1.0f : 0.0f);
            fn8Var.setScaleX(z ? 1.0f : 0.3f);
            fn8Var.setScaleY(z ? 1.0f : 0.3f);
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

    public mx4 getPremiumTier() {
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
        u0b u0bVar = this.O;
        ColorFilter colorFilter = null;
        if (u0bVar != null) {
            u0bVar.run();
            this.O = null;
        }
        j(starGift.getDocument(), starGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) wza.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        my4 my4Var = this.e;
        my4Var.d(stargiftattributebackdrop);
        my4Var.e((TL_stars.starGiftAttributePattern) wza.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        boolean z8 = starGift.auction;
        int[] iArr = w0;
        kqb kqbVar = this.b;
        if (!z8 || (((z7 = starGift.sold_out) && !this.d0) || (z3 && starGift.availability_resale > 0))) {
            if (!starGift.require_premium || (starGift instanceof TL_stars.TL_starGiftUnique) || (z3 && starGift.availability_resale > 0)) {
                iArr = null;
            }
            my4Var.g(iArr);
        } else if (z7) {
            int i = pqb.Dj;
            int[] iArr2 = {pqb.v0(i, kqbVar), pqb.v0(i, kqbVar)};
            this.s0 = iArr2;
            my4Var.g(iArr2);
        } else {
            my4Var.g(iArr);
        }
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        de0 de0Var = this.E;
        de0Var.setTranslationY(0.0f);
        this.G.setVisibility(8);
        int i2 = starGift.resale_ton_only ? 0 : 8;
        ImageView imageView = this.x;
        imageView.setVisibility(i2);
        int i3 = z5 ? 0 : 8;
        TextView textView2 = this.y;
        textView2.setVisibility(i3);
        textView2.setTranslationX(starGift.resale_ton_only ? gl.M(23.0f) : 0.0f);
        textView2.setTranslationY(starGift.resale_ton_only ? gl.M(1.0f) : 0.0f);
        if (z5) {
            StringBuilder sb = new StringBuilder("+");
            int i4 = starGift.craft_chance_permille;
            sb.append((Object) (i4 <= 0 ? "<0.1%" : bc.I0(i4)));
            textView2.setText(sb.toString());
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 49;
        de0Var.setLayoutParams(layoutParams);
        int i5 = this.a;
        de0 de0Var2 = this.n;
        if (!z4) {
            if ((!z3 || starGift.availability_resale <= 0) && starGift.locked_until_date > ConnectionsManager.getInstance(i5).getCurrentTime()) {
                de0Var2.setVisibility(0);
                de0Var2.setLayoutParams(this.s);
                int v0 = pqb.v0(pqb.nk, kqbVar);
                this.r0 = v0;
                de0Var2.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                this.q0 = true;
                de0Var2.setImageResource(R.drawable.mini_gift_lock);
                int i6 = (z5 || z4) ? 0 : 8;
                TextView textView3 = this.M;
                textView3.setVisibility(i6);
                textView3.setTextSize(1, 12.0f);
                sb sbVar = this.L;
                if (!z) {
                    textView3.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
                    textView3.setText(sc6.M0(2131749857, null));
                    int v = stargiftattributebackdrop != null ? pqb.v(stargiftattributebackdrop.center_color | (-16777216), pqb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 1090519039;
                    this.t0 = (byte) 0;
                    int M = gl.M(13.0f);
                    int v2 = pqb.v(v, 822083583);
                    int i7 = v;
                    sbVar.setBackground(pqb.i0(M, M, M, M, i7, v2, v2));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    int M2 = gl.M(10.0f);
                    int v3 = pqb.v(i7, 822083583);
                    imageView.setBackground(pqb.i0(M2, M2, M2, M2, i7, v3, v3));
                } else if (z4) {
                    textView3.setPadding(gl.M(8.0f), 0, gl.M(10.0f), 0);
                    int v4 = pqb.v(stargiftattributebackdrop.center_color | (-16777216), pqb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    if (ev7.n(starGift)) {
                        oj ojVar = oj.b;
                        fn2[] fn2VarArr = new fn2[1];
                        b = 0;
                        textView3.setText(b2b.s1(b2b.W0(true, "XTR " + ((Object) b2b.G0(nj.j(starGift.getResellAmount(ojVar).b, ojVar).q(), 1.0f, ',')), 1.2f, fn2VarArr), true));
                        fn2 fn2Var = fn2VarArr[0];
                        if (fn2Var != null) {
                            float M3 = gl.M(0.5f);
                            fn2Var.r = 0.0f;
                            fn2Var.s = M3;
                        }
                    } else {
                        b = 0;
                        textView3.setText(b2b.S0("XTR ".concat(sc6.E(starGift.getResellStars(), ','))));
                    }
                    this.t0 = b;
                    sbVar.setBackground(new uy4(1895825407, v4));
                    textView3.setTextColor(-1);
                    imageView.setColorFilter(-1);
                    imageView.setBackground(pqb.b0(gl.M(10.0f), v4));
                    textView2.setBackground(pqb.b0(gl.M(9.0f), v4));
                } else {
                    textView3.setPadding(gl.M(8.0f), 0, gl.M(10.0f), 0);
                    if (z3) {
                        long j2 = starGift.availability_resale;
                        if (j2 > 0) {
                            j = starGift.resell_min_stars;
                            if (j2 > 1 && j < ce7.s1(i5).l4.p.f()) {
                                z6 = true;
                                if (starGift.auction) {
                                    textView = textView3;
                                    if (starGift.availability_resale == 0) {
                                        textView.setText(sc6.M0(starGift.sold_out ? 2131750289 : 2131750290, null));
                                        this.t0 = (byte) 1;
                                        this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                        a();
                                        textView2.setBackground(pqb.b0(gl.M(9.0f), stargiftattributebackdrop == null ? pqb.v(stargiftattributebackdrop.center_color | (-16777216), pqb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                                    }
                                } else {
                                    textView = textView3;
                                }
                                StringBuilder sb2 = new StringBuilder("XTR ");
                                sb2.append(sc6.E(j, ','));
                                sb2.append(z6 ? "+" : "");
                                textView.setText(b2b.a1(false, sb2.toString(), 0.71f, null));
                                this.t0 = (byte) 1;
                                this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                                a();
                                textView2.setBackground(pqb.b0(gl.M(9.0f), stargiftattributebackdrop == null ? pqb.v(stargiftattributebackdrop.center_color | (-16777216), pqb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                            }
                            z6 = false;
                            if (starGift.auction) {
                            }
                            StringBuilder sb22 = new StringBuilder("XTR ");
                            sb22.append(sc6.E(j, ','));
                            sb22.append(z6 ? "+" : "");
                            textView.setText(b2b.a1(false, sb22.toString(), 0.71f, null));
                            this.t0 = (byte) 1;
                            this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                            a();
                            textView2.setBackground(pqb.b0(gl.M(9.0f), stargiftattributebackdrop == null ? pqb.v(stargiftattributebackdrop.center_color | (-16777216), pqb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                        }
                    }
                    j = ((z2 && starGift.can_upgrade) ? starGift.upgrade_stars : 0L) + starGift.stars;
                    z6 = false;
                    if (starGift.auction) {
                    }
                    StringBuilder sb222 = new StringBuilder("XTR ");
                    sb222.append(sc6.E(j, ','));
                    sb222.append(z6 ? "+" : "");
                    textView.setText(b2b.a1(false, sb222.toString(), 0.71f, null));
                    this.t0 = (byte) 1;
                    this.u0 = starGift instanceof TL_stars.TL_starGiftUnique;
                    a();
                    textView2.setBackground(pqb.b0(gl.M(9.0f), stargiftattributebackdrop == null ? pqb.v(stargiftattributebackdrop.center_color | (-16777216), pqb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216))) : 0));
                }
                yc ycVar = this.K;
                ((ViewGroup.MarginLayoutParams) ycVar.getLayoutParams()).topMargin = gl.M(103.0f);
                ((FrameLayout.LayoutParams) ycVar.getLayoutParams()).gravity = 49;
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
        de0Var2.setColorFilter(colorFilter);
        this.q0 = false;
        de0Var2.setVisibility(8);
        if (z5) {
        }
        TextView textView32 = this.M;
        textView32.setVisibility(i6);
        textView32.setTextSize(1, 12.0f);
        sb sbVar2 = this.L;
        if (!z) {
        }
        yc ycVar2 = this.K;
        ((ViewGroup.MarginLayoutParams) ycVar2.getLayoutParams()).topMargin = gl.M(103.0f);
        ((FrameLayout.LayoutParams) ycVar2.getLayoutParams()).gravity = 49;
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
        yc ycVar;
        float f;
        float f2;
        byte b;
        yc ycVar2;
        long j2;
        oj ojVar = oj.b;
        de0 de0Var = this.E;
        my4 my4Var = this.e;
        yc ycVar3 = this.K;
        rb0 rb0Var = this.h;
        ImageView imageView = this.x;
        fn8 fn8Var = this.G;
        de0 de0Var2 = this.n;
        TextView textView = this.M;
        u0b u0bVar = this.O;
        if (u0bVar != null) {
            u0bVar.run();
            this.O = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) wza.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        my4Var.d(stargiftattributebackdrop);
        my4Var.e((TL_stars.starGiftAttributePattern) wza.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        my4Var.g(null);
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        de0Var.setTranslationY(0.0f);
        fn8Var.I = true;
        fn8Var.J = false;
        fn8Var.invalidate();
        fn8Var.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(pqb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        fn8 fn8Var2 = this.H;
        fn8Var2.I = true;
        fn8Var2.J = false;
        fn8Var2.invalidate();
        this.H.setBlendWithColor(stargiftattributebackdrop != null ? Integer.valueOf(pqb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216))) : null);
        imageView.setVisibility(savedStarGift.gift.resale_ton_only ? 0 : 8);
        FrameLayout frameLayout = this.w;
        if (stargiftattributebackdrop != null) {
            frameLayout.setBackground(pqb.K(gl.M(20.0f), pqb.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            int M = gl.M(20.0f);
            int i = pqb.Fi;
            nrb.B(frameLayout, pqb.K(M, pqb.v0(i, this.b)), nrb.M(i), this.b);
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 17;
        de0Var.setLayoutParams(layoutParams);
        if (this.m0 == savedStarGift) {
            fn8Var.setVisibility(0);
            fn8Var.animate().alpha(savedStarGift.unsaved ? 1.0f : 0.0f).scaleX(savedStarGift.unsaved ? 1.0f : 0.4f).scaleY(savedStarGift.unsaved ? 1.0f : 0.4f).setDuration(350L).setInterpolator(t43.h).withEndAction(new pf4(this, savedStarGift, (byte) 12)).start();
        } else {
            fn8Var.setAlpha(savedStarGift.unsaved ? 1.0f : 0.0f);
            fn8Var.setScaleX(savedStarGift.unsaved ? 1.0f : 0.4f);
            fn8Var.setScaleY(savedStarGift.unsaved ? 1.0f : 0.4f);
            fn8Var.setVisibility(savedStarGift.unsaved ? 0 : 8);
        }
        boolean z3 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        de0Var2.setColorFilter(null);
        this.q0 = false;
        de0Var2.setLayoutParams(this.r);
        if (z3 && savedStarGift.name_hidden) {
            de0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            de0Var2.setVisibility(0);
            in2 a = w1b.a(44, "anonymous");
            int M2 = gl.M(16.0f);
            int M3 = gl.M(16.0f);
            a.e = M2;
            a.f = M3;
            de0Var2.setImageDrawable(a);
        } else {
            j = 0;
            long n = fg3.n(savedStarGift.from_id);
            int i2 = this.a;
            if (n > 0) {
                TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(n));
                if (X1 != null) {
                    de0Var2.setVisibility(0);
                    rb0Var.q(X1);
                    de0Var2.g(X1, rb0Var);
                } else {
                    de0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    de0Var2.setVisibility(0);
                    rb0Var.p(M0);
                    de0Var2.g(M0, rb0Var);
                } else {
                    de0Var2.setVisibility(8);
                }
            }
            if (stargiftattributebackdrop == null) {
                f = 10.0f;
                TL_stars.StarGift starGift = savedStarGift.gift;
                f2 = 8.0f;
                if (starGift.resell_amount != null && (!ev7.n(starGift) || ce7.s1(this.a).l4.v0.f)) {
                    textView.setVisibility(0);
                    FrameLayout.LayoutParams layoutParams2 = this.F;
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                    textView.setPadding(gl.M(8.0f), 0, gl.M(10.0f), 0);
                    textView.setTextSize(1, 12.0f);
                    fn2[] fn2VarArr = new fn2[1];
                    boolean n2 = ev7.n(savedStarGift.gift);
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (n2) {
                        if (starGift2 == null) {
                            ycVar2 = ycVar3;
                            j2 = j;
                        } else {
                            ycVar2 = ycVar3;
                            j2 = starGift2.getResellAmount(ojVar).b;
                        }
                        textView.setText(b2b.s1(b2b.W0(true, "XTR " + ((Object) b2b.G0(nj.j(j2, ojVar).q(), 1.0f, ',')), 1.2f, fn2VarArr), true));
                    } else {
                        ycVar2 = ycVar3;
                        if (starGift2.resale_ton_only && fg3.n(starGift2.owner_id) == pdc.h(this.a).e()) {
                            textView.setText(b2b.s1(b2b.W0(true, "XTR " + ((Object) b2b.G0(savedStarGift.gift.getResellAmount(ojVar).q(), 1.0f, ',')), 1.2f, fn2VarArr), true));
                        } else {
                            textView.setText(b2b.T0("XTR ".concat(sc6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, fn2VarArr));
                        }
                    }
                    fn2 fn2Var = fn2VarArr[0];
                    if (fn2Var != null) {
                        float M4 = gl.M(0.5f);
                        fn2Var.r = 0.0f;
                        fn2Var.s = M4;
                    }
                    int v = pqb.v(stargiftattributebackdrop.center_color | (-16777216), pqb.p1(0.55f, stargiftattributebackdrop.pattern_color | (-16777216)));
                    this.t0 = (byte) 0;
                    this.L.setBackground(new uy4(1895825407, v));
                    textView.setTextColor(-1);
                    imageView.setBackground(pqb.b0(gl.M(10.0f), v));
                    imageView.setColorFilter(-1);
                    ((FrameLayout.LayoutParams) ycVar2.getLayoutParams()).gravity = 49;
                    ((ViewGroup.MarginLayoutParams) ycVar2.getLayoutParams()).topMargin = gl.M(79.0f);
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
                ycVar = ycVar3;
            } else {
                ycVar = ycVar3;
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
                this.F.topMargin = gl.M(12.0f);
                this.F.bottomMargin = gl.M(12.0f);
                b = 0;
            }
            if (z3) {
                textView.setPadding(gl.M(f2), b, gl.M(f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift3 = savedStarGift.gift;
                long j3 = starGift3.stars;
                long j4 = savedStarGift.convert_stars;
                if (j4 <= j) {
                    j4 = starGift3.convert_stars;
                }
                b = 0;
                textView.setText(b2b.a1(false, "XTR ".concat(sc6.E(Math.max(j3, j4), ',')), 0.66f, null));
            } else {
                textView.setPadding(gl.M(f2), b, gl.M(f2), b);
                ks2.r(12.0f, 1, 2131750009, textView, null);
            }
            if (z3) {
                this.t0 = (byte) 2;
                this.u0 = false;
                a();
            } else {
                this.t0 = b;
                textView.setTextColor(-1);
                this.L.setBackground(new uy4(1090519039));
                imageView.setBackground(pqb.b0(gl.M(f), 1090519039));
                imageView.setColorFilter(-1);
            }
            ((FrameLayout.LayoutParams) ycVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) ycVar.getLayoutParams()).topMargin = gl.M(103.0f);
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
        ((FrameLayout.LayoutParams) ycVar.getLayoutParams()).gravity = 49;
        ((ViewGroup.MarginLayoutParams) ycVar.getLayoutParams()).topMargin = gl.M(103.0f);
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
        de0 de0Var = this.E;
        if (document == null) {
            de0Var.b();
            this.l0 = null;
        } else {
            if (this.l0 == document) {
                return;
            }
            this.l0 = document;
            TLRPC.PhotoSize x = tc4.x(document.thumbs, gl.M(100.0f), false, null, false);
            de0Var.k(io5.b(document), "80_80_nolimit_pcache", io5.c(x, document), "80_80_nolimit_pcache", vp3.f(document, pqb.a7, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        if (this.Q != f) {
            this.Q = f;
            TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uniqueStarGift == null ? null : (TL_stars.starGiftAttributeBackdrop) wza.i(uniqueStarGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            int i = stargiftattributebackdrop == null ? -11184811 : stargiftattributebackdrop.pattern_color | (-16777216);
            float f2 = 1.0f - f;
            ColorMatrixColorFilter colorMatrixColorFilter = f <= 0.0f ? null : new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            de0 de0Var = this.E;
            de0Var.setColorFilter(colorMatrixColorFilter);
            de0Var.getImageReceiver().v0 = f == 0.0f;
            if (f > 0.0f) {
                de0Var.getImageReceiver().x0();
                j49 y = de0Var.getImageReceiver().y();
                if (y != null) {
                    y.I(0, false, false);
                }
            }
            de0Var.invalidate();
        }
        if (this.P != z) {
            this.P = z;
            if (getUniqueStarGift() != null) {
                String M0 = z ? sc6.M0(2131742746, null) : "#".concat(sc6.E(r2.num, ','));
                qy4 qy4Var = this.f;
                if (!z2) {
                    qy4Var.b(M0, true);
                    return;
                }
                qy4Var.getClass();
                qy4Var.b = M0;
                qy4Var.a.i(10, M0);
            }
        }
    }

    public final void l() {
        kqb kqbVar = this.b;
        qy4 qy4Var = this.f;
        TL_stars.SavedStarGift savedStarGift = this.f0;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
                if (!starGift.limited) {
                    qy4Var.setBackdrop(null);
                    qy4Var.setVisibility(8);
                    return;
                }
                qy4Var.setVisibility(0);
                setRibbonColorKey(pqb.Cj);
                qy4Var.setStrokeColor(0);
                this.p0 = false;
                qy4Var.setBackdrop(null);
                qy4Var.b(sc6.a0(null, null, 2131750086, gl.p0(this.f0.gift.availability_total, 0)), true);
                return;
            }
            qy4Var.setVisibility(0);
            TL_stars.StarGift starGift2 = this.f0.gift;
            if (starGift2.resell_amount == null || (ev7.n(starGift2) && !ce7.s1(this.a).l4.v0.f)) {
                setRibbonColorKey(pqb.Cj);
                qy4Var.setStrokeColor(0);
                this.p0 = false;
                qy4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) wza.i(this.f0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                qy4Var.b("#".concat(sc6.E(this.f0.gift.num, ',')), true);
                return;
            }
            int v = pqb.v(pqb.v0(pqb.d6, kqbVar), pqb.p1(0.04f, pqb.v0(pqb.G6, kqbVar)));
            setRibbonColorKey(pqb.lk);
            qy4Var.setStrokeColor(v);
            this.p0 = true;
            qy4Var.setBackdrop(null);
            qy4Var.b(sc6.M0(2131750039, null), false);
            return;
        }
        TL_stars.StarGift starGift3 = this.c0;
        if (starGift3 == null) {
            mx4 mx4Var = this.b0;
            if (mx4Var != null) {
                if (mx4Var.b() <= 0) {
                    qy4Var.setVisibility(8);
                    qy4Var.setBackdrop(null);
                    qy4Var.setStrokeColor(0);
                    this.p0 = false;
                    return;
                }
                qy4Var.setVisibility(0);
                qy4Var.setBackdrop(null);
                this.o0 = -1;
                qy4Var.a(-2535425, -8229377);
                qy4Var.setStrokeColor(0);
                this.p0 = false;
                String a0 = sc6.a0(null, null, 2131749445, Integer.valueOf(this.b0.b()));
                qy4Var.b = a0;
                qy4Var.a.h(12, a0, true);
                return;
            }
            return;
        }
        if (this.h0 || this.j0) {
            qy4Var.setVisibility(0);
            setRibbonColorKey(pqb.Cj);
            qy4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) wza.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            qy4Var.setStrokeColor(0);
            this.p0 = false;
            qy4Var.b("#".concat(sc6.E(this.c0.num, ',')), true);
            return;
        }
        if (this.g0 && starGift3.availability_resale > 0) {
            qy4Var.setVisibility(0);
            setRibbonColorKey(pqb.lk);
            qy4Var.setStrokeColor(0);
            this.p0 = false;
            qy4Var.setBackdrop(null);
            qy4Var.b(sc6.M0(2131749980, null), false);
            return;
        }
        if (this.e0) {
            qy4Var.setVisibility(0);
            setRibbonColorKey(pqb.Cj);
            qy4Var.setStrokeColor(0);
            this.p0 = false;
            qy4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) wza.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            qy4Var.b(sc6.a0(null, null, 2131750086, gl.p0(this.c0.availability_issued, 0)), true);
            return;
        }
        boolean z = starGift3.limited;
        if (z && starGift3.availability_remains <= 0) {
            qy4Var.setVisibility(0);
            setRibbonColorKey(pqb.Dj);
            qy4Var.setStrokeColor(0);
            this.p0 = false;
            qy4Var.setBackdrop(null);
            qy4Var.b(sc6.M0(2131749914, null), true);
            return;
        }
        if (starGift3.auction) {
            qy4Var.setVisibility(0);
            qy4Var.setBackdrop(null);
            this.o0 = -1;
            qy4Var.a(-2650077, -4227818);
            qy4Var.setStrokeColor(0);
            this.p0 = false;
            if (this.c0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                qy4Var.b(sc6.M0(2131750084, null), true);
                return;
            } else {
                qy4Var.b(sc6.M0(2131750085, null), true);
                return;
            }
        }
        if (starGift3.is_new) {
            qy4Var.setVisibility(0);
            setRibbonColorKey(pqb.Cj);
            qy4Var.setStrokeColor(0);
            this.p0 = false;
            qy4Var.setBackdrop(null);
            qy4Var.b(sc6.M0(2131750045, null), true);
            return;
        }
        if (starGift3.require_premium) {
            qy4Var.setVisibility(0);
            qy4Var.setBackdrop(null);
            this.o0 = -1;
            qy4Var.a(-2650077, -4227818);
            qy4Var.setStrokeColor(0);
            this.p0 = false;
            qy4Var.b(sc6.M0(2131750083, null), true);
            return;
        }
        if (!z) {
            qy4Var.setBackdrop(null);
            qy4Var.setStrokeColor(0);
            this.p0 = false;
            qy4Var.setVisibility(8);
            return;
        }
        qy4Var.setVisibility(0);
        setRibbonColorKey(pqb.Cj);
        qy4Var.setStrokeColor(0);
        this.p0 = false;
        qy4Var.setBackdrop(null);
        qy4Var.b(sc6.M0(2131750082, null), true);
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
        qy4 qy4Var;
        yc ycVar;
        TL_stars.SavedStarGift savedStarGift;
        TL_stars.SavedStarGift savedStarGift2;
        xg2 xg2Var;
        de0 de0Var;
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
                        qy4Var = this.f;
                        if (qy4Var != null) {
                        }
                        ycVar = this.K;
                        if (ycVar != null) {
                        }
                        savedStarGift = this.f0;
                        if (savedStarGift != null) {
                        }
                        savedStarGift2 = this.f0;
                        if (savedStarGift2 != null) {
                        }
                        xg2Var = this.n0;
                        if (xg2Var != null) {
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
                    qy4Var = this.f;
                    if (qy4Var != null) {
                    }
                    ycVar = this.K;
                    if (ycVar != null) {
                    }
                    savedStarGift = this.f0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.f0;
                    if (savedStarGift2 != null) {
                    }
                    xg2Var = this.n0;
                    if (xg2Var != null) {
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
                    qy4Var = this.f;
                    if (qy4Var != null) {
                    }
                    ycVar = this.K;
                    if (ycVar != null) {
                    }
                    savedStarGift = this.f0;
                    if (savedStarGift != null) {
                    }
                    savedStarGift2 = this.f0;
                    if (savedStarGift2 != null) {
                    }
                    xg2Var = this.n0;
                    if (xg2Var != null) {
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
                qy4Var = this.f;
                if (qy4Var != null) {
                }
                ycVar = this.K;
                if (ycVar != null) {
                }
                savedStarGift = this.f0;
                if (savedStarGift != null) {
                }
                savedStarGift2 = this.f0;
                if (savedStarGift2 != null) {
                }
                xg2Var = this.n0;
                if (xg2Var != null) {
                }
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            TextView textView3 = this.I;
            if (textView3 != null && textView3.getVisibility() == 0 && !TextUtils.isEmpty(textView3.getText())) {
                charSequence = textView3.getText();
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = sc6.M0(2131750143, null);
                }
                sb.append(charSequence);
                textView = this.J;
                if (textView != null && textView.getVisibility() == 0 && !TextUtils.isEmpty(textView.getText())) {
                    sb.append(", ");
                    sb.append(textView.getText());
                }
                qy4Var = this.f;
                if (qy4Var != null && qy4Var.getVisibility() == 0) {
                    text = qy4Var.getText();
                    if (!TextUtils.isEmpty(text)) {
                        sb.append(", ");
                        sb.append(text);
                    }
                }
                ycVar = this.K;
                if (ycVar != null && ycVar.getVisibility() == 0 && (textView2 = this.M) != null && textView2.getVisibility() == 0 && !TextUtils.isEmpty(textView2.getText())) {
                    sb.append(", ");
                    sb.append(textView2.getText());
                }
                savedStarGift = this.f0;
                if (savedStarGift != null && savedStarGift.unsaved) {
                    sb.append(", ");
                    sb.append(sc6.M0(2131750151, null));
                }
                savedStarGift2 = this.f0;
                if (savedStarGift2 != null && !(savedStarGift2.gift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift2.name_hidden && (de0Var = this.n) != null && de0Var.getVisibility() == 0) {
                    n = fg3.n(this.f0.from_id);
                    if (n != 0) {
                        int i = this.a;
                        if (n > 0) {
                            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(n));
                            if (X1 != null) {
                                str = cec.r(X1);
                            }
                        } else {
                            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-n));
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
                xg2Var = this.n0;
                if (xg2Var != null && xg2Var.a.q) {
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
            qy4Var = this.f;
            if (qy4Var != null) {
                text = qy4Var.getText();
                if (!TextUtils.isEmpty(text)) {
                }
            }
            ycVar = this.K;
            if (ycVar != null) {
                sb.append(", ");
                sb.append(textView2.getText());
            }
            savedStarGift = this.f0;
            if (savedStarGift != null) {
                sb.append(", ");
                sb.append(sc6.M0(2131750151, null));
            }
            savedStarGift2 = this.f0;
            if (savedStarGift2 != null) {
                n = fg3.n(this.f0.from_id);
                if (n != 0) {
                }
            }
            xg2Var = this.n0;
            if (xg2Var != null) {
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
        qy4 qy4Var = this.f;
        qy4Var.setColor(i);
        qy4Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        qy4 qy4Var = this.f;
        qy4Var.setVisibility(0);
        setRibbonColorKey(pqb.Cj);
        qy4Var.setStrokeColor(0);
        this.p0 = false;
        qy4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) wza.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        qy4Var.b(sc6.a0(null, null, 2131750086, gl.p0(i, 0)), true);
    }

    @Override // hqb
    public final void updateColors() {
        int v0;
        de0 de0Var;
        int v02;
        try {
            boolean o = pqb.I.o();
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
            qy4 qy4Var = this.f;
            kqb kqbVar = this.b;
            if (qy4Var != null) {
                int i = this.o0;
                if (i >= 0) {
                    sy4 sy4Var = qy4Var.a;
                    ((Paint) sy4Var.b).setColor(pqb.v0(i, kqbVar));
                    sy4Var.invalidateSelf();
                }
                if (this.p0) {
                    qy4Var.setStrokeColor(pqb.v(pqb.v0(pqb.d6, kqbVar), pqb.p1(0.04f, pqb.v0(pqb.G6, kqbVar))));
                }
                qy4Var.invalidate();
            }
            if (this.q0 && (de0Var = this.n) != null && (v02 = pqb.v0(pqb.nk, kqbVar)) != this.r0) {
                this.r0 = v02;
                de0Var.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            my4 my4Var = this.e;
            if (my4Var != null) {
                int[] iArr = this.s0;
                if (iArr != null && my4Var.m == iArr && (iArr[0] != (v0 = pqb.v0(pqb.Dj, kqbVar)) || iArr[1] != v0)) {
                    iArr[1] = v0;
                    iArr[0] = v0;
                    my4Var.n = null;
                }
                my4Var.invalidateSelf();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
