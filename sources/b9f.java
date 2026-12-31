// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class b9f extends FrameLayout implements tue {
    public final Drawable H;
    public final Drawable I;
    public final a4g J;
    public final Paint K;
    private final Path L;
    public final GradientDrawable M;
    public float N;
    public float O;
    public ata P;
    public final g3g Q;
    public long R;
    public ValueAnimator S;
    public float T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final wue b;
    public boolean b0;
    public final nd0 c;
    public TL_wallet.walletTransaction c0;
    public final ImageView d;
    public final LinearLayout d0;
    public final wf0 e;
    public final wf0 e0;
    public final ImageView f;
    public Drawable f0;
    public final TextView g0;
    public final GradientDrawable h;
    public final TextView h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public ShapeDrawable m0;
    public boolean n;
    public boolean n0;
    public boolean o0;
    public final u8f r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public b9f(int i, wue wueVar, Context context) {
        super(context);
        this.c = new nd0((wue) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new u8f(this, (byte) 0);
        this.K = new Paint(1);
        this.L = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.M = gradientDrawable2;
        this.Q = new g3g();
        this.a = i;
        this.b = wueVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, g2i.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        wf0 wf0Var = new wf0(context);
        this.e = wf0Var;
        wf0Var.setRoundRadius(pm.M(23.0f));
        addView(wf0Var, g2i.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, g2i.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, g2i.d(-1, -1.0f, ws7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, g2i.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.r1("fonts/rmedium.ttf"));
        textView.setMaxWidth(pm.M(120.0f));
        TextView l = dd8.l(linearLayout2, textView, g2i.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = l;
        l.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        l.setEllipsize(truncateAt);
        l.setIncludeFontPadding(false);
        l.setGravity(16);
        l.setTextSize(1, 13.0f);
        TextView l2 = dd8.l(linearLayout2, l, g2i.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = l2;
        l2.setSingleLine(true);
        l2.setEllipsize(truncateAt);
        l2.setIncludeFontPadding(false);
        l2.setGravity(16);
        l2.setTextSize(1, 13.0f);
        linearLayout2.addView(l2, g2i.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.d0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, g2i.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        wf0 wf0Var2 = new wf0(context);
        this.e0 = wf0Var2;
        wf0Var2.setRoundRadius(pm.M(8.0f));
        linearLayout3.addView(wf0Var2, g2i.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, g2i.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        qp8.w(textView2, 1, 14.0f);
        TextView l3 = dd8.l(linearLayout4, textView2, g2i.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.h0 = l3;
        l3.setTextSize(1, 14.0f);
        linearLayout4.addView(l3, g2i.t(-1, -2, 55, 0, 0, 0, 0));
        a4g a4gVar = new a4g(context);
        this.J = a4gVar;
        this.y = a4gVar.a;
        Drawable e = c50.e(context, R.drawable.wallet_gram_small);
        this.H = e;
        e.setBounds(0, 0, pm.M(16.0f), pm.M(16.0f));
        Drawable e2 = c50.e(context, R.drawable.wallet_nft);
        this.I = e2;
        e2.setBounds(0, 0, pm.M(16.0f), pm.M(16.0f));
        linearLayout.addView(a4gVar, g2i.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(pm.M(16.0f));
        setBackground(gradientDrawable2);
        updateColors();
    }

    private void setDateBelowNft(boolean z) {
        View view = this.x;
        LinearLayout linearLayout = (LinearLayout) view.getParent();
        if (linearLayout != null) {
            int indexOfChild = linearLayout.indexOfChild(view);
            View view2 = this.d0;
            if ((indexOfChild > linearLayout.indexOfChild(view2)) != z) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                linearLayout.removeView(view);
                linearLayout.addView(view, linearLayout.indexOfChild(view2) + (z ? 1 : 0), layoutParams);
                layoutParams2.topMargin = pm.M(z ? 4.0f : -2.0f);
                layoutParams2.bottomMargin = pm.M(z ? 2.0f : 8.0f);
                layoutParams.topMargin = pm.M(2.0f);
                layoutParams.bottomMargin = pm.M(10.0f);
            }
        }
    }

    private void setIconColor(xo5 xo5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new w8f(xo5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.N = f;
        this.M.setColor(ave.q1(this.N, ave.u0(ave.X5, this.b)));
        c();
        setElevation(pm.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.U) {
            f = 0.0f;
        }
        a4g a4gVar = this.J;
        a4gVar.d = f;
        if (f > 0.0f && a4gVar.c == null) {
            b1g b1gVar = new b1g(40, a4gVar.getContext(), true);
            a4gVar.c = b1gVar;
            b1gVar.setContinuousRotation(300.0f);
            a4gVar.addView(a4gVar.c, g2i.c(40.0f, 40));
        }
        b1g b1gVar2 = a4gVar.c;
        if (b1gVar2 != null && f == 0.0f) {
            b1gVar2.setPaused(true);
            a4gVar.removeView(a4gVar.c);
            a4gVar.c = null;
        }
        a4gVar.a();
        a4gVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(a9f a9fVar, String str) {
        int indexOf;
        String a = a9fVar.a(str);
        Typeface typeface = xzf.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new xzf(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.U6));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        b1g pendingDiamond;
        float e;
        float e2;
        if (z && this.S != null && this.T == f) {
            return;
        }
        this.T = f;
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.S = null;
        }
        if (!z || f != 0.0f || this.N <= 0.0f || isAttachedToWindow()) {
            if (z) {
                float f2 = this.N;
                if (f2 != f) {
                    if (f == 0.0f && f2 > 0.0f && (wallettransaction = this.c0) != null && !wallettransaction.failed && (pendingDiamond = getPendingDiamond()) != null) {
                        RectF a = q3g.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        g3g g3gVar = this.Q;
                        g3gVar.getClass();
                        float f3 = pm.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = g3gVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = g3gVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (g3gVar.e(0.5f, 1.4f) * (g3gVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = g3gVar.e(60.0f, 240.0f);
                            } else {
                                e = g3gVar.e(0.0f, 6.2831855f);
                                e2 = g3gVar.e(40.0f, 160.0f);
                            }
                            g3gVar.a(centerX, centerY, e, e2 * f3, g3gVar.e(2.2f, 6.5f) * f3, g3gVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.b0 = !this.a0 && this.U;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, f);
                    this.S = ofFloat;
                    ofFloat.setDuration(260L);
                    this.S.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.S.addUpdateListener(new fbb(this, (byte) 17));
                    this.S.addListener(new msa(this, (byte) 22));
                    this.S.start();
                    return;
                }
            }
            setPendingProgress(f);
        }
    }

    public final void c() {
        float f = (this.N * 0.035f) + 1.0f;
        setScaleX(((this.O * 0.012f) + 1.0f) * f);
        setScaleY((1.0f - (this.O * 0.04f)) * f);
        setTranslationY(pm.M(4.0f) * this.O);
        float f2 = this.O;
        a4g a4gVar = this.J;
        a4gVar.e = f2;
        a4gVar.a();
    }

    public final void d() {
        ata ataVar = this.P;
        if (ataVar != null) {
            ataVar.d();
            this.P = null;
        }
        this.O = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        b1g pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.b0 && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.b0 = false;
            this.a0 = true;
            RectF a = q3g.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.b0(a.centerX(), a.centerY(), 1.5f);
        }
        g3g g3gVar = this.Q;
        g3gVar.c(canvas);
        if (g3gVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.N;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.R;
            int i = ave.xi;
            wue wueVar = this.b;
            int u0 = ave.u0(i, wueVar);
            Paint paint = this.K;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(ave.u0(ave.X5, wueVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(pm.M(52.0f), pm.M(51.0f), pm.M(8.0f) * f, paint);
            paint.setColor(u0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(pm.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(pm.M(52.0f), pm.M(51.0f), pm.M(7.0f) * f, paint);
            e(canvas, (uptimeMillis % 1000) * 0.36f, pm.M(4.6f) * f);
            e(canvas, ((uptimeMillis % 6000) * 0.06f) + 120.0f, pm.M(3.2f) * f);
            float f3 = (uptimeMillis % 1600) / 1600.0f;
            float width = getWidth() * 0.5f;
            float g = vp1.g(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = g - f4;
            float f6 = g + f4;
            int i2 = 16777215 & u0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, u0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(pm.M(1.5f));
            canvas.drawRoundRect(pm.M(1.0f), pm.M(1.0f), getWidth() - pm.M(1.0f), getHeight() - pm.M(1.0f), pm.M(16.0f), pm.M(16.0f), paint);
            paint.setShader(null);
            if (isAttachedToWindow() && isShown() && getWindowVisibility() == 0) {
                postInvalidateOnAnimation();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.N <= 0.0f || !(view == this.e || view == this.d)) {
            return super.drawChild(canvas, view, j);
        }
        int save = canvas.save();
        this.L.rewind();
        this.L.addCircle(pm.M(52.0f), pm.M(51.0f), pm.M(10.0f) * this.N, Path.Direction.CW);
        canvas.clipPath(this.L, Region.Op.DIFFERENCE);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(pm.M(52.0f), pm.M(51.0f), (((float) Math.cos(radians)) * f2) + pm.M(52.0f), (((float) Math.sin(radians)) * f2) + pm.M(51.0f), this.K);
    }

    public final void f(boolean z) {
        this.W = z;
        a4g a4gVar = this.J;
        a4gVar.f = z;
        a4gVar.a();
        b(!z, (this.V || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public b1g getPendingDiamond() {
        return this.J.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, a9f a9fVar, boolean z) {
        nz7 nz7Var;
        int i;
        nz7 nz7Var2;
        String str;
        int i2;
        ocd ocdVar;
        int i3 = z8f.b;
        TL_wallet.walletTransaction wallettransaction2 = this.c0;
        boolean z2 = wallettransaction2 != null && z8f.j(wallettransaction2, wallettransaction);
        if (!z2) {
            this.W = false;
            this.a0 = false;
            this.b0 = false;
            this.R = SystemClock.uptimeMillis();
            d();
            this.Q.a.clear();
        }
        this.c0 = wallettransaction;
        boolean z3 = wallettransaction.pending;
        this.V = z3 && !wallettransaction.failed;
        boolean z4 = wallettransaction.incoming;
        this.U = (z4 || wallettransaction.key_change || wallettransaction.nft != null) ? false : true;
        this.j0 = z3 || wallettransaction.failed;
        this.k0 = z4;
        nz7 c = nz7.c(wallettransaction);
        if (c != null) {
            boolean z5 = (r9 = c.d) != 0 ? false : false;
            this.k0 = z5;
            this.U = false;
        }
        this.n0 = (c == null || wallettransaction.failed) ? false : true;
        TextView textView = this.w;
        textView.setVisibility(0);
        boolean z6 = wallettransaction.key_change;
        zbd zbdVar = zbd.a;
        int i4 = this.a;
        ImageView imageView = this.d;
        wf0 wf0Var = this.e;
        TextView textView2 = this.s;
        if (z6) {
            wf0Var.setVisibility(8);
            setIconColor(xo5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView2.setText(rf6.M0(2131742486, null));
            textView.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? rf6.M0(2131742296, null) : a9fVar.a(wallettransaction.peer.address));
            nz7Var2 = c;
            i = i4;
        } else {
            dcd dcdVar = wallettransaction.peer;
            boolean z7 = dcdVar instanceof lcd;
            nd0 nd0Var = this.c;
            xo5 xo5Var = xo5.n;
            xo5 xo5Var2 = xo5.c;
            if (z7) {
                nz7Var = c;
                s8d b2 = gg7.w1(i4).b2(Long.valueOf(((lcd) wallettransaction.peer).user_id));
                if (b2 != null) {
                    wf0Var.setVisibility(0);
                    nd0Var.p(b2);
                    wf0Var.g(b2, nd0Var);
                    textView2.setText(iif.r(b2));
                } else {
                    wf0Var.setVisibility(8);
                    if (!this.k0) {
                        xo5Var2 = xo5Var;
                    }
                    setIconColor(xo5Var2);
                    imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView2.setText(a(a9fVar, wallettransaction.peer.address));
                }
                i = i4;
            } else {
                nz7Var = c;
                if (dcdVar instanceof fcd) {
                    i = i4;
                    iqb O0 = gg7.w1(i4).O0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (O0 != null) {
                        wf0Var.setVisibility(0);
                        nd0Var.o(O0);
                        wf0Var.g(O0, nd0Var);
                        textView2.setText(O0.title);
                    } else {
                        wf0Var.setVisibility(8);
                        if (!this.k0) {
                            xo5Var2 = xo5Var;
                        }
                        setIconColor(xo5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        dcd dcdVar2 = wallettransaction.peer;
                        textView2.setText(!isEmpty ? dcdVar2.domain : a(a9fVar, dcdVar2.address));
                    }
                } else {
                    i = i4;
                    if (dcdVar instanceof jcd) {
                        wf0Var.setVisibility(8);
                        if (this.k0) {
                            xo5Var2 = xo5Var;
                        }
                        setIconColor(xo5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView2.setText(rf6.M0(2131742308, null));
                    } else if (nz7Var != null) {
                        wf0Var.setVisibility(8);
                        nz7Var2 = nz7Var;
                        if (nz7Var2.c) {
                            xo5Var2 = xo5Var;
                        }
                        setIconColor(xo5Var2);
                        imageView.setImageResource(nz7Var2.b);
                        textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? rf6.M0(2131742448, null) : a(a9fVar, wallettransaction.peer.address));
                    } else {
                        nz7Var2 = nz7Var;
                        if (dcdVar instanceof x8f) {
                            wf0Var.setVisibility(8);
                            setIconColor(xo5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? rf6.M0(2131742296, null) : a(a9fVar, wallettransaction.peer.address));
                        } else {
                            int i5 = R.drawable.wallet_transaction_out;
                            if (dcdVar instanceof hcd) {
                                hcd hcdVar = (hcd) dcdVar;
                                wf0Var.setVisibility(8);
                                setIconColor(xo5Var2);
                                if ("walt".equalsIgnoreCase(hcdVar.provider_name) || "wallet".equalsIgnoreCase(hcdVar.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView2.setText(rf6.M0(2131742306, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView2.setText(rf6.M0(2131742307, null));
                                }
                                textView.setText(b53.d(hcdVar.provider_name, Locale.getDefault()));
                            } else if (dcdVar instanceof icd) {
                                boolean z8 = ((icd) dcdVar).action == zbdVar;
                                this.k0 = !z8;
                                wf0Var.setVisibility(8);
                                if (!z8) {
                                    xo5Var2 = xo5Var;
                                }
                                setIconColor(xo5Var2);
                                if (!z8) {
                                    i5 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i5);
                                textView2.setText(rf6.M0(2131742347, null));
                            } else {
                                wf0Var.setVisibility(8);
                                if (!this.k0) {
                                    xo5Var2 = xo5Var;
                                }
                                setIconColor(xo5Var2);
                                if (this.k0) {
                                    i5 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i5);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                dcd dcdVar3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView2.setText(TextUtils.isEmpty(dcdVar3.address) ? rf6.M0(2131742296, null) : a(a9fVar, wallettransaction.peer.address));
                                } else {
                                    textView2.setText(dcdVar3.domain);
                                }
                            }
                        }
                    }
                }
            }
            nz7Var2 = nz7Var;
        }
        dcd dcdVar4 = wallettransaction.peer;
        boolean z9 = dcdVar4 instanceof icd;
        String str2 = z9 ? null : dcdVar4.address;
        CharSequence text = textView2.getText();
        Typeface typeface = xzf.x;
        boolean z10 = (text instanceof Spanned) && ((xzf[]) ((Spanned) text).getSpans(0, text.length(), xzf.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView2.getText(), a9fVar.a(str2)) && textView2.length() > 9;
        this.l0 = z11;
        textView2.setSingleLine(!z11);
        textView2.setEllipsize((this.l0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView2.setMaxWidth((this.l0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : pm.M(120.0f));
        textView2.getLayoutParams().height = (this.l0 || z10) ? -2 : pm.M(18.0f);
        textView2.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(rf6.M0(2131742527, null));
        } else if (nz7Var2 == null) {
            dcd dcdVar5 = wallettransaction.peer;
            if (dcdVar5 instanceof x8f) {
                textView.setText(rf6.M0(2131749164, null));
            } else if (z9) {
                zbd zbdVar2 = ((icd) dcdVar5).action;
                textView.setText(zbdVar2 == zbdVar ? rf6.M0(2131742380, null) : zbdVar2 == zbd.c ? rf6.M0(2131742350, null) : rf6.M0(2131742334, null));
            } else if (!wallettransaction.key_change && !(dcdVar5 instanceof hcd)) {
                if ((dcdVar5 instanceof jcd) && ((jcd) dcdVar5).own_profile) {
                    if (this.k0) {
                        i2 = 2131742480;
                        str = null;
                    } else {
                        str = null;
                        i2 = 2131742479;
                    }
                    textView.setText(rf6.M0(i2, str));
                } else {
                    wud wudVar = wallettransaction.nft;
                    boolean z12 = this.k0;
                    if (wudVar != null) {
                        textView.setText(rf6.M0(z12 ? 2131742490 : 2131742442, null));
                    } else {
                        textView.setText(rf6.M0(z12 ? 2131742491 : 2131742443, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(nz7Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && h85.e(i).g(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView3 = this.x;
        if (z14) {
            textView3.setText(qhf.a(textView3, rf6.M0(2131742399, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i6 = wallettransaction.date;
            textView3.setText(i6 == 0 ? "" : rf6.Q(i6));
        }
        wud wudVar2 = wallettransaction.nft;
        wf0 wf0Var2 = this.e0;
        LinearLayout linearLayout = this.d0;
        if (wudVar2 != null) {
            linearLayout.setVisibility(0);
            int i7 = ave.s6;
            wue wueVar = this.b;
            int u0 = ave.u0(i7, wueVar);
            Drawable drawable = this.f0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.f0 = drawable;
            }
            bwe.x(this, drawable, i7, wueVar, PorterDuff.Mode.SRC_IN);
            this.m0 = ave.Z(pm.M(8.0f), ave.q1(0.1f, u0));
            xve K = bwe.K(0.1f, i7);
            v8f v8fVar = new v8f((byte) 0);
            v8f v8fVar2 = new v8f((byte) 1);
            int i8 = K.a;
            float f = K.d;
            wue wueVar2 = this.b;
            int P = bwe.P(i8, -1, 2, f, wueVar2);
            v8fVar2.b(P, this);
            vve w = bwe.w(100, this);
            w.c(i8, -1, 2, f, wueVar2);
            w.n = v8fVar;
            w.o = v8fVar2;
            w.m = false;
            w.g = P;
            in2 in2Var = new in2(this.m0, drawable);
            wud wudVar3 = wallettransaction.nft;
            ocd ocdVar2 = wudVar3.image_small;
            if (ocdVar2 == null && (ocdVar = wudVar3.image) != null) {
                ocdVar2 = ocdVar;
            }
            boolean z15 = wudVar3.gift instanceof nxc;
            if (z15) {
                wf0Var2.c();
                nxa nxaVar = new nxa(wf0Var2, wallettransaction.nft.gift, 40, 0.25f);
                nxaVar.N = pm.M(8.0f);
                wf0Var2.setImageDrawable(nxaVar);
            } else if (ocdVar2 != null) {
                wf0Var2.n(tq5.p(o6g.c(ocdVar2)), "46_46", in2Var, wallettransaction.nft);
            } else {
                wf0Var2.setImageDrawable(in2Var);
            }
            wud wudVar4 = wallettransaction.nft;
            String j = z15 ? mz7.j(wudVar4.gift) : wudVar4.name;
            TextView textView4 = this.g0;
            textView4.setText(j);
            textView4.setTypeface(this.n0 ? Typeface.DEFAULT : pm.o());
            Typeface o = this.n0 ? pm.o() : Typeface.DEFAULT;
            TextView textView5 = this.h0;
            textView5.setTypeface(o);
            if (this.n0) {
                textView5.setText(nz7Var2.b());
            } else {
                textView5.setText(rf6.M0(pbi.a(wallettransaction.nft, "number/") ? 2131742579 : pbi.a(wallettransaction.nft, "username/") ? 2131742577 : (z15 || pbi.a(wallettransaction.nft, "gift/")) ? 2131742581 : 2131742582, null));
            }
        } else {
            linearLayout.setVisibility(8);
            wf0Var2.c();
        }
        boolean z16 = (nz7Var2 == null || wallettransaction.nft == null) ? false : true;
        this.o0 = z16;
        setDateBelowNft(z16);
        boolean z17 = nz7Var2 == null ? wallettransaction.nft != null : nz7Var2.d != 0;
        long j2 = wallettransaction.amount;
        Drawable drawable2 = this.H;
        Drawable drawable3 = this.I;
        TextView textView6 = this.y;
        if (j2 == 0 && (wallettransaction.key_change || z9)) {
            textView6.setVisibility(8);
        } else if (nz7Var2 != null && nz7Var2.a == 9) {
            textView6.setVisibility(8);
        } else if (z17) {
            textView6.setVisibility(0);
            textView6.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.k0) {
                textView6.setText(rf6.M0(2131742492, null));
            } else {
                textView6.setText(rf6.M0(2131742444, null));
            }
        } else {
            textView6.setVisibility(0);
            textView6.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.k0;
            long abs = Math.abs(nz7Var2 != null ? nz7Var2.e : wallettransaction.amount);
            SpannableStringBuilder w2 = c.w(c.u(abs, false), 0.78571427f);
            if (abs != 0) {
                if (z18) {
                    w2.insert(0, (CharSequence) "+");
                } else if (!z18) {
                    w2.insert(0, (CharSequence) "–");
                }
            }
            textView6.setText(w2);
        }
        int visibility = textView6.getVisibility();
        a4g a4gVar = this.J;
        a4gVar.setVisibility(visibility);
        CharSequence text2 = textView6.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView7 = a4gVar.a;
        textView7.setText(text2);
        textView7.setCompoundDrawablesRelative(null, null, null, null);
        a4gVar.b.setImageDrawable(drawable2);
        a4gVar.f = this.W;
        a4gVar.a();
        b(z2, (this.V || this.W) ? 1.0f : 0.0f);
        this.i0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        u8f u8fVar = this.r;
        removeCallbacks(u8fVar);
        if (this.n) {
            int o = h85.e(this.a).o();
            this.x.setText(o > 0 ? rf6.a0(null, null, 2131742357, h85.c(o)) : rf6.M0(2131742356, null));
            if (o <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(u8fVar, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(true, (this.V || this.W) ? 1.0f : 0.0f);
        if (this.n) {
            i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.r);
        d();
        this.Q.a.clear();
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.S = null;
        }
        this.W = false;
        a4g a4gVar = this.J;
        a4gVar.f = false;
        a4gVar.a();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.i0 || this.N >= 1.0f) {
            return;
        }
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.K;
        paint.setStyle(style);
        paint.setColor(ave.h0.getColor());
        paint.setAlpha(Math.round((1.0f - this.N) * ave.h0.getAlpha()));
        canvas.drawRect(rf6.a0 ? 0.0f : pm.M(71.0f), getHeight() - 1, getWidth() - (rf6.a0 ? pm.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.o0;
        LinearLayout linearLayout = this.d0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            a4g a4gVar = this.J;
            if (a4gVar.getVisibility() == 0) {
                a4gVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(pm.M(8.0f) + a4gVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // tue
    public final void updateColors() {
        int i = ave.X5;
        wue wueVar = this.b;
        this.M.setColor(ave.q1(this.N, ave.u0(i, wueVar)));
        this.h.setStroke(pm.M(2.0f), ave.u0(i, wueVar));
        int i2 = ave.A6;
        this.s.setTextColor(ave.u0(i2, wueVar));
        this.w.setTextColor(ave.u0(i2, wueVar));
        int i3 = ave.t6;
        this.x.setTextColor(ave.u0(i3, wueVar));
        int u0 = (!this.j0 || this.V) ? this.k0 ? ave.u0(ave.dk, wueVar) : ave.u0(i2, wueVar) : ave.u0(i3, wueVar);
        this.J.a.setTextColor(u0);
        this.I.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        int u02 = ave.u0(ave.U6, wueVar);
        LinearLayout linearLayout = this.d0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != u02) {
                shapeDrawable.getPaint().setColor(u02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(ave.Z(pm.M(10.0f), u02));
        }
        this.g0.setTextColor(ave.u0(i2, wueVar));
        if (!this.n0) {
            i2 = i3;
        }
        this.h0.setTextColor(ave.u0(i2, wueVar));
    }
}
