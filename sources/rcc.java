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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class rcc extends FrameLayout implements vxb {
    public final Drawable E;
    public final Drawable F;
    public final t5d G;
    public final Paint H;
    private final Path I;
    public final GradientDrawable J;
    public float K;
    public float L;
    public mza M;
    public final v4d N;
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
    public final yxb b;
    public final mf0 b0;
    public final ad0 c;
    public Drawable c0;
    public final ImageView d;
    public final TextView d0;
    public final mf0 e;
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
    public final cub r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public rcc(int i, yxb yxbVar, Context context) {
        super(context);
        this.c = new ad0((yxb) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new cub(this, (byte) 19);
        this.H = new Paint(1);
        this.I = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.J = gradientDrawable2;
        this.N = new v4d();
        this.a = i;
        this.b = yxbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, h3f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(23.0f));
        addView(mf0Var, h3f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, h3f.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, h3f.d(-1, -1.0f, rv7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, h3f.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.q1("fonts/rmedium.ttf"));
        textView.setMaxWidth(bm.M(120.0f));
        TextView m = ct8.m(linearLayout2, textView, h3f.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = ct8.m(linearLayout2, m, h3f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, h3f.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.a0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, h3f.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        mf0 mf0Var2 = new mf0(context);
        this.b0 = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(8.0f));
        linearLayout3.addView(mf0Var2, h3f.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, h3f.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        ct8.w(textView2, 1, 14.0f);
        TextView m3 = ct8.m(linearLayout4, textView2, h3f.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.e0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, h3f.t(-1, -2, 55, 0, 0, 0, 0));
        t5d t5dVar = new t5d(context);
        this.G = t5dVar;
        this.y = t5dVar.a;
        Drawable e = o40.e(context, R.drawable.wallet_gram_small);
        this.E = e;
        e.setBounds(0, 0, bm.M(16.0f), bm.M(16.0f));
        Drawable e2 = o40.e(context, R.drawable.wallet_nft);
        this.F = e2;
        e2.setBounds(0, 0, bm.M(16.0f), bm.M(16.0f));
        linearLayout.addView(t5dVar, h3f.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(bm.M(16.0f));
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
                layoutParams2.topMargin = bm.M(z ? 4.0f : -2.0f);
                layoutParams2.bottomMargin = bm.M(z ? 2.0f : 8.0f);
                layoutParams.topMargin = bm.M(2.0f);
                layoutParams.bottomMargin = bm.M(10.0f);
            }
        }
    }

    private void setIconColor(yr5 yr5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new mcc(yr5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.K = f;
        this.J.setColor(cyb.p1(this.K, cyb.u0(cyb.X5, this.b)));
        c();
        setElevation(bm.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.R) {
            f = 0.0f;
        }
        t5d t5dVar = this.G;
        t5dVar.d = f;
        if (f > 0.0f && t5dVar.c == null) {
            o2d o2dVar = new o2d(40, t5dVar.getContext(), true);
            t5dVar.c = o2dVar;
            o2dVar.setContinuousRotation(300.0f);
            t5dVar.addView(t5dVar.c, h3f.c(40.0f, 40));
        }
        o2d o2dVar2 = t5dVar.c;
        if (o2dVar2 != null && f == 0.0f) {
            o2dVar2.setPaused(true);
            t5dVar.removeView(t5dVar.c);
            t5dVar.c = null;
        }
        t5dVar.a();
        t5dVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(qcc qccVar, String str) {
        int indexOf;
        String a = qccVar.a(str);
        Typeface typeface = j1d.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new j1d(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.X5));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.U6));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        o2d pendingDiamond;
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
                        RectF a = f5d.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        v4d v4dVar = this.N;
                        v4dVar.getClass();
                        float f3 = bm.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = v4dVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = v4dVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (v4dVar.e(0.5f, 1.4f) * (v4dVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = v4dVar.e(60.0f, 240.0f);
                            } else {
                                e = v4dVar.e(0.0f, 6.2831855f);
                                e2 = v4dVar.e(40.0f, 160.0f);
                            }
                            v4dVar.a(centerX, centerY, e, e2 * f3, v4dVar.e(2.2f, 6.5f) * f3, v4dVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.V = !this.U && this.R;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, f);
                    this.P = ofFloat;
                    ofFloat.setDuration(260L);
                    this.P.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.P.addUpdateListener(new tjb(this, (byte) 14));
                    this.P.addListener(new hcb(this, (byte) 18));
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
        setTranslationY(bm.M(4.0f) * this.L);
        float f2 = this.L;
        t5d t5dVar = this.G;
        t5dVar.e = f2;
        t5dVar.a();
    }

    public final void d() {
        mza mzaVar = this.M;
        if (mzaVar != null) {
            mzaVar.d();
            this.M = null;
        }
        this.L = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        o2d pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.V && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.V = false;
            this.U = true;
            RectF a = f5d.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        v4d v4dVar = this.N;
        v4dVar.c(canvas);
        if (v4dVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.K;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.O;
            int i = cyb.xi;
            yxb yxbVar = this.b;
            int u0 = cyb.u0(i, yxbVar);
            Paint paint = this.H;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(cyb.u0(cyb.X5, yxbVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(bm.M(52.0f), bm.M(51.0f), bm.M(8.0f) * f, paint);
            paint.setColor(u0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(bm.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(bm.M(52.0f), bm.M(51.0f), bm.M(7.0f) * f, paint);
            e(canvas, (uptimeMillis % 1000) * 0.36f, bm.M(4.6f) * f);
            e(canvas, ((uptimeMillis % 6000) * 0.06f) + 120.0f, bm.M(3.2f) * f);
            float f3 = (uptimeMillis % 1600) / 1600.0f;
            float width = getWidth() * 0.5f;
            float j = ds1.j(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = j - f4;
            float f6 = j + f4;
            int i2 = 16777215 & u0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, u0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(bm.M(1.5f));
            canvas.drawRoundRect(bm.M(1.0f), bm.M(1.0f), getWidth() - bm.M(1.0f), getHeight() - bm.M(1.0f), bm.M(16.0f), bm.M(16.0f), paint);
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
        this.I.addCircle(bm.M(52.0f), bm.M(51.0f), bm.M(10.0f) * this.K, Path.Direction.CW);
        canvas.clipPath(this.I, Region.Op.DIFFERENCE);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(bm.M(52.0f), bm.M(51.0f), (((float) Math.cos(radians)) * f2) + bm.M(52.0f), (((float) Math.sin(radians)) * f2) + bm.M(51.0f), this.H);
    }

    public final void f(boolean z) {
        this.T = z;
        t5d t5dVar = this.G;
        t5dVar.f = z;
        t5dVar.a();
        b(!z, (this.S || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public o2d getPendingDiamond() {
        return this.G.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, qcc qccVar, boolean z) {
        w18 w18Var;
        TextView textView;
        w18 w18Var2;
        String str;
        int i;
        TLRPC.WebDocument webDocument;
        int i2 = pcc.b;
        TL_wallet.walletTransaction wallettransaction2 = this.W;
        boolean z2 = wallettransaction2 != null && pcc.j(wallettransaction2, wallettransaction);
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
        w18 c = w18.c(wallettransaction);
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
        mf0 mf0Var = this.e;
        TextView textView3 = this.s;
        if (z6) {
            mf0Var.setVisibility(8);
            setIconColor(yr5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView3.setText(hi6.M0(2131742633, null));
            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? hi6.M0(2131742444, null) : qccVar.a(wallettransaction.peer.address));
            w18Var2 = c;
            textView = textView2;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            ad0 ad0Var = this.c;
            yr5 yr5Var = yr5.n;
            yr5 yr5Var2 = yr5.c;
            if (z7) {
                w18Var = c;
                TLRPC.User X1 = lj7.s1(i3).X1(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (X1 != null) {
                    mf0Var.setVisibility(0);
                    ad0Var.q(X1);
                    mf0Var.g(X1, ad0Var);
                    textView3.setText(rlc.r(X1));
                } else {
                    mf0Var.setVisibility(8);
                    if (!this.h0) {
                        yr5Var2 = yr5Var;
                    }
                    setIconColor(yr5Var2);
                    imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView3.setText(a(qccVar, wallettransaction.peer.address));
                }
                textView = textView2;
            } else {
                w18Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    textView = textView2;
                    TLRPC.Chat M0 = lj7.s1(i3).M0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (M0 != null) {
                        mf0Var.setVisibility(0);
                        ad0Var.p(M0);
                        mf0Var.g(M0, ad0Var);
                        textView3.setText(M0.title);
                    } else {
                        mf0Var.setVisibility(8);
                        if (!this.h0) {
                            yr5Var2 = yr5Var;
                        }
                        setIconColor(yr5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView3.setText(!isEmpty ? walletTransactionPeer2.domain : a(qccVar, walletTransactionPeer2.address));
                    }
                } else {
                    textView = textView2;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        mf0Var.setVisibility(8);
                        if (this.h0) {
                            yr5Var2 = yr5Var;
                        }
                        setIconColor(yr5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView3.setText(hi6.M0(2131742456, null));
                    } else if (w18Var != null) {
                        mf0Var.setVisibility(8);
                        w18Var2 = w18Var;
                        if (w18Var2.c) {
                            yr5Var2 = yr5Var;
                        }
                        setIconColor(yr5Var2);
                        imageView.setImageResource(w18Var2.b);
                        textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? hi6.M0(2131742595, null) : a(qccVar, wallettransaction.peer.address));
                    } else {
                        w18Var2 = w18Var;
                        if (walletTransactionPeer instanceof ncc) {
                            mf0Var.setVisibility(8);
                            setIconColor(yr5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? hi6.M0(2131742444, null) : a(qccVar, wallettransaction.peer.address));
                        } else {
                            int i4 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                mf0Var.setVisibility(8);
                                setIconColor(yr5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView3.setText(hi6.M0(2131742454, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView3.setText(hi6.M0(2131742455, null));
                                }
                                textView.setText(n73.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionDeposit;
                                this.h0 = !z8;
                                mf0Var.setVisibility(8);
                                if (!z8) {
                                    yr5Var2 = yr5Var;
                                }
                                setIconColor(yr5Var2);
                                if (!z8) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                textView3.setText(hi6.M0(2131742495, null));
                            } else {
                                mf0Var.setVisibility(8);
                                if (!this.h0) {
                                    yr5Var2 = yr5Var;
                                }
                                setIconColor(yr5Var2);
                                if (this.h0) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView3.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? hi6.M0(2131742444, null) : a(qccVar, wallettransaction.peer.address));
                                } else {
                                    textView3.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            w18Var2 = w18Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView3.getText();
        Typeface typeface = j1d.x;
        boolean z10 = (text instanceof Spanned) && ((j1d[]) ((Spanned) text).getSpans(0, text.length(), j1d.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView3.getText(), qccVar.a(str2)) && textView3.length() > 9;
        this.i0 = z11;
        textView3.setSingleLine(!z11);
        textView3.setEllipsize((this.i0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView3.setMaxWidth((this.i0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : bm.M(120.0f));
        textView3.getLayoutParams().height = (this.i0 || z10) ? -2 : bm.M(18.0f);
        textView3.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(hi6.M0(2131742674, null));
        } else if (w18Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof ncc) {
                textView.setText(hi6.M0(2131749243, null));
            } else if (z9) {
                TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? hi6.M0(2131742528, null) : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? hi6.M0(2131742498, null) : hi6.M0(2131742482, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.h0) {
                        i = 2131742627;
                        str = null;
                    } else {
                        str = null;
                        i = 2131742626;
                    }
                    textView.setText(hi6.M0(i, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.h0;
                    if (nftitem != null) {
                        textView.setText(hi6.M0(z12 ? 2131742637 : 2131742589, null));
                    } else {
                        textView.setText(hi6.M0(z12 ? 2131742638 : 2131742590, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(w18Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && l95.c(i3).d(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView4 = this.x;
        if (z14) {
            textView4.setText(vkc.a(textView4, hi6.M0(2131742547, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i5 = wallettransaction.date;
            textView4.setText(i5 == 0 ? "" : hi6.Q(i5));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        mf0 mf0Var2 = this.b0;
        LinearLayout linearLayout = this.a0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i6 = cyb.s6;
            yxb yxbVar = this.b;
            int u0 = cyb.u0(i6, yxbVar);
            Drawable drawable = this.c0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.c0 = drawable;
            }
            ezb.x(this, drawable, i6, yxbVar, PorterDuff.Mode.SRC_IN);
            this.j0 = cyb.Y(bm.M(8.0f), cyb.p1(0.1f, u0));
            azb K = ezb.K(0.1f, i6);
            prb prbVar = new prb((byte) 26);
            prb prbVar2 = new prb((byte) 27);
            int i7 = K.a;
            float f = K.d;
            yxb yxbVar2 = this.b;
            int P = ezb.P(i7, -1, 2, f, yxbVar2);
            prbVar2.e(P, this);
            yyb w = ezb.w(100, this);
            w.c(i7, -1, 2, f, yxbVar2);
            w.n = prbVar;
            w.o = prbVar2;
            w.m = false;
            w.g = P;
            lp2 lp2Var = new lp2(this.j0, drawable);
            TL_wallet.nftItem nftitem3 = wallettransaction.nft;
            TLRPC.WebDocument webDocument2 = nftitem3.image_small;
            if (webDocument2 == null && (webDocument = nftitem3.image) != null) {
                webDocument2 = webDocument;
            }
            boolean z15 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
            if (z15) {
                mf0Var2.c();
                f4b f4bVar = new f4b(mf0Var2, wallettransaction.nft.gift, 40, 0.25f);
                f4bVar.K = bm.M(8.0f);
                mf0Var2.setImageDrawable(f4bVar);
            } else if (webDocument2 != null) {
                mf0Var2.n(st5.p(k8d.c(webDocument2)), "46_46", lp2Var, wallettransaction.nft);
            } else {
                mf0Var2.setImageDrawable(lp2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String j = z15 ? v18.j(nftitem4.gift) : nftitem4.name;
            TextView textView5 = this.d0;
            textView5.setText(j);
            textView5.setTypeface(this.k0 ? Typeface.DEFAULT : bm.o());
            Typeface o = this.k0 ? bm.o() : Typeface.DEFAULT;
            TextView textView6 = this.e0;
            textView6.setTypeface(o);
            if (this.k0) {
                textView6.setText(w18Var2.b());
            } else {
                textView6.setText(hi6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742726 : wallettransaction.nft.isUsername() ? 2131742724 : (z15 || wallettransaction.nft.isGift()) ? 2131742728 : 2131742729, null));
            }
        } else {
            linearLayout.setVisibility(8);
            mf0Var2.c();
        }
        boolean z16 = (w18Var2 == null || wallettransaction.nft == null) ? false : true;
        this.l0 = z16;
        setDateBelowNft(z16);
        boolean z17 = w18Var2 == null ? wallettransaction.nft != null : w18Var2.d != 0;
        long j2 = wallettransaction.amount;
        Drawable drawable2 = this.E;
        Drawable drawable3 = this.F;
        TextView textView7 = this.y;
        if (j2 == 0 && (wallettransaction.key_change || z9)) {
            textView7.setVisibility(8);
        } else if (w18Var2 != null && w18Var2.a == 9) {
            textView7.setVisibility(8);
        } else if (z17) {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.h0) {
                textView7.setText(hi6.M0(2131742639, null));
            } else {
                textView7.setText(hi6.M0(2131742591, null));
            }
        } else {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.h0;
            long abs = Math.abs(w18Var2 != null ? w18Var2.e : wallettransaction.amount);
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
        t5d t5dVar = this.G;
        t5dVar.setVisibility(visibility);
        CharSequence text2 = textView7.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView8 = t5dVar.a;
        textView8.setText(text2);
        textView8.setCompoundDrawablesRelative(null, null, null, null);
        t5dVar.b.setImageDrawable(drawable2);
        t5dVar.f = this.T;
        t5dVar.a();
        b(z2, (this.S || this.T) ? 1.0f : 0.0f);
        this.f0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        cub cubVar = this.r;
        removeCallbacks(cubVar);
        if (this.n) {
            int k = l95.c(this.a).k();
            this.x.setText(k > 0 ? hi6.a0(null, null, 2131742505, l95.a(k)) : hi6.M0(2131742504, null));
            if (k <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(cubVar, 1000L);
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
        t5d t5dVar = this.G;
        t5dVar.f = false;
        t5dVar.a();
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
        paint.setColor(cyb.h0.getColor());
        paint.setAlpha(Math.round((1.0f - this.K) * cyb.h0.getAlpha()));
        canvas.drawRect(hi6.a0 ? 0.0f : bm.M(71.0f), getHeight() - 1, getWidth() - (hi6.a0 ? bm.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.l0;
        LinearLayout linearLayout = this.a0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            t5d t5dVar = this.G;
            if (t5dVar.getVisibility() == 0) {
                t5dVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(bm.M(8.0f) + t5dVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // vxb
    public final void updateColors() {
        int i = cyb.X5;
        yxb yxbVar = this.b;
        this.J.setColor(cyb.p1(this.K, cyb.u0(i, yxbVar)));
        this.h.setStroke(bm.M(2.0f), cyb.u0(i, yxbVar));
        int i2 = cyb.A6;
        this.s.setTextColor(cyb.u0(i2, yxbVar));
        this.w.setTextColor(cyb.u0(i2, yxbVar));
        int i3 = cyb.t6;
        this.x.setTextColor(cyb.u0(i3, yxbVar));
        int u0 = (!this.g0 || this.S) ? this.h0 ? cyb.u0(cyb.dk, yxbVar) : cyb.u0(i2, yxbVar) : cyb.u0(i3, yxbVar);
        this.G.a.setTextColor(u0);
        this.F.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        int u02 = cyb.u0(cyb.U6, yxbVar);
        LinearLayout linearLayout = this.a0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != u02) {
                shapeDrawable.getPaint().setColor(u02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(cyb.Y(bm.M(10.0f), u02));
        }
        this.d0.setTextColor(cyb.u0(i2, yxbVar));
        if (!this.k0) {
            i2 = i3;
        }
        this.e0.setTextColor(cyb.u0(i2, yxbVar));
    }
}
