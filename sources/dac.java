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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class dac extends FrameLayout implements kvb {
    public final Drawable E;
    public final Drawable F;
    public final f3d G;
    public final Paint H;
    private final Path I;
    public final GradientDrawable J;
    public float K;
    public float L;
    public jxa M;
    public final g2d N;
    public long O;
    public ValueAnimator P;
    public float Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public TL_wallet.walletTransaction W;
    public final int a;
    public final LinearLayout a0;
    public final nvb b;
    public final gf0 b0;
    public final uc0 c;
    public Drawable c0;
    public final ImageView d;
    public final TextView d0;
    public final gf0 e;
    public final TextView e0;
    public final ImageView f;
    public boolean f0;
    public boolean g0;
    public final GradientDrawable h;
    public boolean h0;
    public boolean i0;
    public ShapeDrawable j0;
    public boolean k0;
    public boolean l0;
    public boolean n;
    public final wub r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public dac(int i, nvb nvbVar, Context context) {
        super(context);
        this.c = new uc0((nvb) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new wub(this, (byte) 12);
        this.H = new Paint(1);
        this.I = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.J = gradientDrawable2;
        this.N = new g2d();
        this.a = i;
        this.b = nvbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, n0f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        gf0 gf0Var = new gf0(context);
        this.e = gf0Var;
        gf0Var.setRoundRadius(ul.M(23.0f));
        addView(gf0Var, n0f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, n0f.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, n0f.d(-1, -1.0f, yt7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, n0f.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ul.p1("fonts/rmedium.ttf"));
        textView.setMaxWidth(ul.M(120.0f));
        TextView m = er8.m(linearLayout2, textView, n0f.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = er8.m(linearLayout2, m, n0f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, n0f.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.a0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, n0f.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        gf0 gf0Var2 = new gf0(context);
        this.b0 = gf0Var2;
        gf0Var2.setRoundRadius(ul.M(8.0f));
        linearLayout3.addView(gf0Var2, n0f.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, n0f.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        er8.v(textView2, 1, 14.0f);
        TextView m3 = er8.m(linearLayout4, textView2, n0f.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.e0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, n0f.t(-1, -2, 55, 0, 0, 0, 0));
        f3d f3dVar = new f3d(context);
        this.G = f3dVar;
        this.y = f3dVar.a;
        Drawable e = f10.e(context, R.drawable.wallet_gram_small);
        this.E = e;
        e.setBounds(0, 0, ul.M(16.0f), ul.M(16.0f));
        Drawable e2 = f10.e(context, R.drawable.wallet_nft);
        this.F = e2;
        e2.setBounds(0, 0, ul.M(16.0f), ul.M(16.0f));
        linearLayout.addView(f3dVar, n0f.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(ul.M(16.0f));
        setBackground(gradientDrawable2);
        updateColors();
    }

    private void setDateBelowNft(boolean z) {
        View view = this.x;
        LinearLayout linearLayout = (LinearLayout) view.getParent();
        if (linearLayout != null) {
            int indexOfChild = linearLayout.indexOfChild(view);
            View view2 = this.a0;
            if ((indexOfChild > linearLayout.indexOfChild(view2)) != z) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                linearLayout.removeView(view);
                linearLayout.addView(view, linearLayout.indexOfChild(view2) + (z ? 1 : 0), layoutParams);
                layoutParams2.topMargin = ul.M(z ? 4.0f : -2.0f);
                layoutParams2.bottomMargin = ul.M(z ? 2.0f : 8.0f);
                layoutParams.topMargin = ul.M(2.0f);
                layoutParams.bottomMargin = ul.M(10.0f);
            }
        }
    }

    private void setIconColor(yp5 yp5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new y9c(yp5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.K = f;
        this.J.setColor(svb.r1(this.K, svb.w0(svb.d6, this.b)));
        c();
        setElevation(ul.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.R) {
            f = 0.0f;
        }
        f3d f3dVar = this.G;
        f3dVar.d = f;
        if (f > 0.0f && f3dVar.c == null) {
            c0d c0dVar = new c0d(40, f3dVar.getContext(), true);
            f3dVar.c = c0dVar;
            c0dVar.setContinuousRotation(300.0f);
            f3dVar.addView(f3dVar.c, n0f.c(40.0f, 40));
        }
        c0d c0dVar2 = f3dVar.c;
        if (c0dVar2 != null && f == 0.0f) {
            c0dVar2.setPaused(true);
            f3dVar.removeView(f3dVar.c);
            f3dVar.c = null;
        }
        f3dVar.a();
        f3dVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(cac cacVar, String str) {
        int indexOf;
        String a = cacVar.a(str);
        Typeface typeface = xyc.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new xyc(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.d6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.a7));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        c0d pendingDiamond;
        float e;
        float e2;
        if (z && this.P != null && this.Q == f) {
            return;
        }
        this.Q = f;
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.P = null;
        }
        if (!z || f != 0.0f || this.K <= 0.0f || isAttachedToWindow()) {
            if (z) {
                float f2 = this.K;
                if (f2 != f) {
                    if (f == 0.0f && f2 > 0.0f && (wallettransaction = this.W) != null && !wallettransaction.failed && (pendingDiamond = getPendingDiamond()) != null) {
                        RectF a = q2d.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        g2d g2dVar = this.N;
                        g2dVar.getClass();
                        float f3 = ul.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = g2dVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = g2dVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (g2dVar.e(0.5f, 1.4f) * (g2dVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = g2dVar.e(60.0f, 240.0f);
                            } else {
                                e = g2dVar.e(0.0f, 6.2831855f);
                                e2 = g2dVar.e(40.0f, 160.0f);
                            }
                            g2dVar.a(centerX, centerY, e, e2 * f3, g2dVar.e(2.2f, 6.5f) * f3, g2dVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.V = !this.U && this.R;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, f);
                    this.P = ofFloat;
                    ofFloat.setDuration(260L);
                    this.P.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.P.addUpdateListener(new dxb(this, (byte) 10));
                    this.P.addListener(new tcb(this, (byte) 14));
                    this.P.start();
                    return;
                }
            }
            setPendingProgress(f);
        }
    }

    public final void c() {
        float f = (this.K * 0.035f) + 1.0f;
        setScaleX(((this.L * 0.012f) + 1.0f) * f);
        setScaleY((1.0f - (this.L * 0.04f)) * f);
        setTranslationY(ul.M(4.0f) * this.L);
        float f2 = this.L;
        f3d f3dVar = this.G;
        f3dVar.e = f2;
        f3dVar.a();
    }

    public final void d() {
        jxa jxaVar = this.M;
        if (jxaVar != null) {
            jxaVar.d();
            this.M = null;
        }
        this.L = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        c0d pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.V && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.V = false;
            this.U = true;
            RectF a = q2d.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        g2d g2dVar = this.N;
        g2dVar.c(canvas);
        if (g2dVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.K;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.O;
            int i = svb.Di;
            nvb nvbVar = this.b;
            int w0 = svb.w0(i, nvbVar);
            Paint paint = this.H;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(svb.w0(svb.d6, nvbVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(ul.M(52.0f), ul.M(51.0f), ul.M(8.0f) * f, paint);
            paint.setColor(w0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(ul.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(ul.M(52.0f), ul.M(51.0f), ul.M(7.0f) * f, paint);
            e(canvas, (uptimeMillis % 1000) * 0.36f, ul.M(4.6f) * f);
            e(canvas, ((uptimeMillis % 6000) * 0.06f) + 120.0f, ul.M(3.2f) * f);
            float f3 = (uptimeMillis % 1600) / 1600.0f;
            float width = getWidth() * 0.5f;
            float i2 = iq1.i(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = i2 - f4;
            float f6 = i2 + f4;
            int i3 = 16777215 & w0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i3, w0, -7346433, i3}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(ul.M(1.5f));
            canvas.drawRoundRect(ul.M(1.0f), ul.M(1.0f), getWidth() - ul.M(1.0f), getHeight() - ul.M(1.0f), ul.M(16.0f), ul.M(16.0f), paint);
            paint.setShader(null);
            if (isAttachedToWindow() && isShown() && getWindowVisibility() == 0) {
                postInvalidateOnAnimation();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.K <= 0.0f || !(view == this.e || view == this.d)) {
            return super.drawChild(canvas, view, j);
        }
        int save = canvas.save();
        this.I.rewind();
        this.I.addCircle(ul.M(52.0f), ul.M(51.0f), ul.M(10.0f) * this.K, Path.Direction.CW);
        canvas.clipPath(this.I, Region.Op.DIFFERENCE);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(ul.M(52.0f), ul.M(51.0f), (((float) Math.cos(radians)) * f2) + ul.M(52.0f), (((float) Math.sin(radians)) * f2) + ul.M(51.0f), this.H);
    }

    public final void f(boolean z) {
        this.T = z;
        f3d f3dVar = this.G;
        f3dVar.f = z;
        f3dVar.a();
        b(!z, (this.S || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public c0d getPendingDiamond() {
        return this.G.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, cac cacVar, boolean z) {
        xz7 xz7Var;
        TextView textView;
        xz7 xz7Var2;
        String str;
        int i;
        TLRPC.WebDocument webDocument;
        int i2 = bac.b;
        TL_wallet.walletTransaction wallettransaction2 = this.W;
        boolean z2 = wallettransaction2 != null && bac.j(wallettransaction2, wallettransaction);
        if (!z2) {
            this.T = false;
            this.U = false;
            this.V = false;
            this.O = SystemClock.uptimeMillis();
            d();
            this.N.a.clear();
        }
        this.W = wallettransaction;
        boolean z3 = wallettransaction.pending;
        this.S = z3 && !wallettransaction.failed;
        boolean z4 = wallettransaction.incoming;
        this.R = (z4 || wallettransaction.key_change || wallettransaction.nft != null) ? false : true;
        this.g0 = z3 || wallettransaction.failed;
        this.h0 = z4;
        xz7 c = xz7.c(wallettransaction);
        if (c != null) {
            boolean z5 = (r9 = c.d) != 0 ? false : false;
            this.h0 = z5;
            this.R = false;
        }
        this.k0 = (c == null || wallettransaction.failed) ? false : true;
        TextView textView2 = this.w;
        textView2.setVisibility(0);
        boolean z6 = wallettransaction.key_change;
        int i3 = this.a;
        ImageView imageView = this.d;
        gf0 gf0Var = this.e;
        TextView textView3 = this.s;
        if (z6) {
            gf0Var.setVisibility(8);
            setIconColor(yp5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView3.setText(fg6.M0(2131742673, null));
            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? fg6.M0(2131742487, null) : cacVar.a(wallettransaction.peer.address));
            xz7Var2 = c;
            textView = textView2;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            uc0 uc0Var = this.c;
            yp5 yp5Var = yp5.n;
            yp5 yp5Var2 = yp5.c;
            if (z7) {
                xz7Var = c;
                TLRPC.User X1 = qh7.s1(i3).X1(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (X1 != null) {
                    gf0Var.setVisibility(0);
                    uc0Var.q(X1);
                    gf0Var.g(X1, uc0Var);
                    textView3.setText(ijc.r(X1));
                } else {
                    gf0Var.setVisibility(8);
                    if (!this.h0) {
                        yp5Var2 = yp5Var;
                    }
                    setIconColor(yp5Var2);
                    imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView3.setText(a(cacVar, wallettransaction.peer.address));
                }
                textView = textView2;
            } else {
                xz7Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    textView = textView2;
                    TLRPC.Chat M0 = qh7.s1(i3).M0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (M0 != null) {
                        gf0Var.setVisibility(0);
                        uc0Var.p(M0);
                        gf0Var.g(M0, uc0Var);
                        textView3.setText(M0.title);
                    } else {
                        gf0Var.setVisibility(8);
                        if (!this.h0) {
                            yp5Var2 = yp5Var;
                        }
                        setIconColor(yp5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView3.setText(!isEmpty ? walletTransactionPeer2.domain : a(cacVar, walletTransactionPeer2.address));
                    }
                } else {
                    textView = textView2;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        gf0Var.setVisibility(8);
                        if (this.h0) {
                            yp5Var2 = yp5Var;
                        }
                        setIconColor(yp5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView3.setText(fg6.M0(2131742499, null));
                    } else if (xz7Var != null) {
                        gf0Var.setVisibility(8);
                        xz7Var2 = xz7Var;
                        if (xz7Var2.c) {
                            yp5Var2 = yp5Var;
                        }
                        setIconColor(yp5Var2);
                        imageView.setImageResource(xz7Var2.b);
                        textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? fg6.M0(2131742635, null) : a(cacVar, wallettransaction.peer.address));
                    } else {
                        xz7Var2 = xz7Var;
                        if (walletTransactionPeer instanceof z9c) {
                            gf0Var.setVisibility(8);
                            setIconColor(yp5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? fg6.M0(2131742487, null) : a(cacVar, wallettransaction.peer.address));
                        } else {
                            int i4 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                gf0Var.setVisibility(8);
                                setIconColor(yp5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView3.setText(fg6.M0(2131742497, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView3.setText(fg6.M0(2131742498, null));
                                }
                                textView.setText(v63.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionDeposit;
                                this.h0 = !z8;
                                gf0Var.setVisibility(8);
                                if (!z8) {
                                    yp5Var2 = yp5Var;
                                }
                                setIconColor(yp5Var2);
                                if (!z8) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                textView3.setText(fg6.M0(2131742538, null));
                            } else {
                                gf0Var.setVisibility(8);
                                if (!this.h0) {
                                    yp5Var2 = yp5Var;
                                }
                                setIconColor(yp5Var2);
                                if (this.h0) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView3.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? fg6.M0(2131742487, null) : a(cacVar, wallettransaction.peer.address));
                                } else {
                                    textView3.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            xz7Var2 = xz7Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView3.getText();
        Typeface typeface = xyc.x;
        boolean z10 = (text instanceof Spanned) && ((xyc[]) ((Spanned) text).getSpans(0, text.length(), xyc.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView3.getText(), cacVar.a(str2)) && textView3.length() > 9;
        this.i0 = z11;
        textView3.setSingleLine(!z11);
        textView3.setEllipsize((this.i0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView3.setMaxWidth((this.i0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : ul.M(120.0f));
        textView3.getLayoutParams().height = (this.i0 || z10) ? -2 : ul.M(18.0f);
        textView3.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(fg6.M0(2131742714, null));
        } else if (xz7Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof z9c) {
                textView.setText(fg6.M0(2131749269, null));
            } else if (z9) {
                TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? fg6.M0(2131742568, null) : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? fg6.M0(2131742541, null) : fg6.M0(2131742525, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.h0) {
                        i = 2131742667;
                        str = null;
                    } else {
                        str = null;
                        i = 2131742666;
                    }
                    textView.setText(fg6.M0(i, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.h0;
                    if (nftitem != null) {
                        textView.setText(fg6.M0(z12 ? 2131742677 : 2131742629, null));
                    } else {
                        textView.setText(fg6.M0(z12 ? 2131742678 : 2131742630, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(xz7Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && o75.c(i3).d(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView4 = this.x;
        if (z14) {
            textView4.setText(mic.a(textView4, fg6.M0(2131742587, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i5 = wallettransaction.date;
            textView4.setText(i5 == 0 ? "" : fg6.Q(i5));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        gf0 gf0Var2 = this.b0;
        LinearLayout linearLayout = this.a0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i6 = svb.y6;
            nvb nvbVar = this.b;
            int w0 = svb.w0(i6, nvbVar);
            Drawable drawable = this.c0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.c0 = drawable;
            }
            qwb.x(this, drawable, i6, nvbVar, PorterDuff.Mode.SRC_IN);
            this.j0 = svb.b0(ul.M(8.0f), svb.r1(0.1f, w0));
            mwb K = qwb.K(0.1f, i6);
            fpb fpbVar = new fpb((byte) 22);
            fpb fpbVar2 = new fpb((byte) 23);
            int i7 = K.a;
            float f = K.d;
            nvb nvbVar2 = this.b;
            int P = qwb.P(i7, -1, 2, f, nvbVar2);
            fpbVar2.e(P, this);
            kwb w = qwb.w(100, this);
            w.c(i7, -1, 2, f, nvbVar2);
            w.n = fpbVar;
            w.o = fpbVar2;
            w.m = false;
            w.g = P;
            uo2 uo2Var = new uo2(this.j0, drawable);
            TL_wallet.nftItem nftitem3 = wallettransaction.nft;
            TLRPC.WebDocument webDocument2 = nftitem3.image_small;
            if (webDocument2 == null && (webDocument = nftitem3.image) != null) {
                webDocument2 = webDocument;
            }
            boolean z15 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
            if (z15) {
                gf0Var2.c();
                a2b a2bVar = new a2b(gf0Var2, wallettransaction.nft.gift, 40, 0.25f);
                a2bVar.K = ul.M(8.0f);
                gf0Var2.setImageDrawable(a2bVar);
            } else if (webDocument2 != null) {
                gf0Var2.n(sr5.p(x5d.c(webDocument2)), "46_46", uo2Var, wallettransaction.nft);
            } else {
                gf0Var2.setImageDrawable(uo2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String j = z15 ? wz7.j(nftitem4.gift) : nftitem4.name;
            TextView textView5 = this.d0;
            textView5.setText(j);
            textView5.setTypeface(this.k0 ? Typeface.DEFAULT : ul.o());
            Typeface o = this.k0 ? ul.o() : Typeface.DEFAULT;
            TextView textView6 = this.e0;
            textView6.setTypeface(o);
            if (this.k0) {
                textView6.setText(xz7Var2.b());
            } else {
                textView6.setText(fg6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742766 : wallettransaction.nft.isUsername() ? 2131742764 : (z15 || wallettransaction.nft.isGift()) ? 2131742768 : 2131742769, null));
            }
        } else {
            linearLayout.setVisibility(8);
            gf0Var2.c();
        }
        boolean z16 = (xz7Var2 == null || wallettransaction.nft == null) ? false : true;
        this.l0 = z16;
        setDateBelowNft(z16);
        boolean z17 = xz7Var2 == null ? wallettransaction.nft != null : xz7Var2.d != 0;
        long j2 = wallettransaction.amount;
        Drawable drawable2 = this.E;
        Drawable drawable3 = this.F;
        TextView textView7 = this.y;
        if (j2 == 0 && (wallettransaction.key_change || z9)) {
            textView7.setVisibility(8);
        } else if (xz7Var2 != null && xz7Var2.a == 9) {
            textView7.setVisibility(8);
        } else if (z17) {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.h0) {
                textView7.setText(fg6.M0(2131742679, null));
            } else {
                textView7.setText(fg6.M0(2131742631, null));
            }
        } else {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.h0;
            long abs = Math.abs(xz7Var2 != null ? xz7Var2.e : wallettransaction.amount);
            SpannableStringBuilder u = c.u(c.s(abs, false), 0.78571427f);
            if (abs != 0) {
                if (z18) {
                    u.insert(0, (CharSequence) "+");
                } else if (!z18) {
                    u.insert(0, (CharSequence) "–");
                }
            }
            textView7.setText(u);
        }
        int visibility = textView7.getVisibility();
        f3d f3dVar = this.G;
        f3dVar.setVisibility(visibility);
        CharSequence text2 = textView7.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView8 = f3dVar.a;
        textView8.setText(text2);
        textView8.setCompoundDrawablesRelative(null, null, null, null);
        f3dVar.b.setImageDrawable(drawable2);
        f3dVar.f = this.T;
        f3dVar.a();
        b(z2, (this.S || this.T) ? 1.0f : 0.0f);
        this.f0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        wub wubVar = this.r;
        removeCallbacks(wubVar);
        if (this.n) {
            int k = o75.c(this.a).k();
            this.x.setText(k > 0 ? fg6.a0(null, null, 2131742545, o75.a(k)) : fg6.M0(2131742544, null));
            if (k <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(wubVar, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(true, (this.S || this.T) ? 1.0f : 0.0f);
        if (this.n) {
            i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.r);
        d();
        this.N.a.clear();
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.P = null;
        }
        this.T = false;
        f3d f3dVar = this.G;
        f3dVar.f = false;
        f3dVar.a();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f0 || this.K >= 1.0f) {
            return;
        }
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.H;
        paint.setStyle(style);
        paint.setColor(svb.j0.getColor());
        paint.setAlpha(Math.round((1.0f - this.K) * svb.j0.getAlpha()));
        canvas.drawRect(fg6.a0 ? 0.0f : ul.M(71.0f), getHeight() - 1, getWidth() - (fg6.a0 ? ul.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.l0;
        LinearLayout linearLayout = this.a0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            f3d f3dVar = this.G;
            if (f3dVar.getVisibility() == 0) {
                f3dVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(ul.M(8.0f) + f3dVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // kvb
    public final void updateColors() {
        int i = svb.d6;
        nvb nvbVar = this.b;
        this.J.setColor(svb.r1(this.K, svb.w0(i, nvbVar)));
        this.h.setStroke(ul.M(2.0f), svb.w0(i, nvbVar));
        int i2 = svb.G6;
        this.s.setTextColor(svb.w0(i2, nvbVar));
        this.w.setTextColor(svb.w0(i2, nvbVar));
        int i3 = svb.z6;
        this.x.setTextColor(svb.w0(i3, nvbVar));
        int w0 = (!this.g0 || this.S) ? this.h0 ? svb.w0(svb.jk, nvbVar) : svb.w0(i2, nvbVar) : svb.w0(i3, nvbVar);
        this.G.a.setTextColor(w0);
        this.F.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        int w02 = svb.w0(svb.a7, nvbVar);
        LinearLayout linearLayout = this.a0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != w02) {
                shapeDrawable.getPaint().setColor(w02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(svb.b0(ul.M(10.0f), w02));
        }
        this.d0.setTextColor(svb.w0(i2, nvbVar));
        if (!this.k0) {
            i2 = i3;
        }
        this.e0.setTextColor(svb.w0(i2, nvbVar));
    }
}
