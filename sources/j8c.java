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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class j8c extends FrameLayout implements ptb {
    public final Drawable E;
    public final Drawable F;
    public final j1d G;
    public final Paint H;
    private final Path I;
    public final GradientDrawable J;
    public float K;
    public float L;
    public nva M;
    public final m0d N;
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
    public final stb b;
    public final af0 b0;
    public final oc0 c;
    public Drawable c0;
    public final ImageView d;
    public final TextView d0;
    public final af0 e;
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
    public final dyb r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public j8c(int i, stb stbVar, Context context) {
        super(context);
        this.c = new oc0((stb) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new dyb(this, (byte) 6);
        this.H = new Paint(1);
        this.I = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.J = gradientDrawable2;
        this.N = new m0d();
        this.a = i;
        this.b = stbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, tye.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        af0 af0Var = new af0(context);
        this.e = af0Var;
        af0Var.setRoundRadius(ol.M(23.0f));
        addView(af0Var, tye.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, tye.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, tye.d(-1, -1.0f, es7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, tye.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ol.o1("fonts/rmedium.ttf"));
        textView.setMaxWidth(ol.M(120.0f));
        TextView m = op8.m(linearLayout2, textView, tye.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = op8.m(linearLayout2, m, tye.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, tye.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.a0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, tye.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        af0 af0Var2 = new af0(context);
        this.b0 = af0Var2;
        af0Var2.setRoundRadius(ol.M(8.0f));
        linearLayout3.addView(af0Var2, tye.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, tye.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        op8.v(textView2, 1, 14.0f);
        TextView m3 = op8.m(linearLayout4, textView2, tye.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.e0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, tye.t(-1, -2, 55, 0, 0, 0, 0));
        j1d j1dVar = new j1d(context);
        this.G = j1dVar;
        this.y = j1dVar.a;
        Drawable e = z00.e(context, R.drawable.wallet_gram_small);
        this.E = e;
        e.setBounds(0, 0, ol.M(16.0f), ol.M(16.0f));
        Drawable e2 = z00.e(context, R.drawable.wallet_nft);
        this.F = e2;
        e2.setBounds(0, 0, ol.M(16.0f), ol.M(16.0f));
        linearLayout.addView(j1dVar, tye.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(ol.M(16.0f));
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
                layoutParams2.topMargin = ol.M(z ? 4.0f : -2.0f);
                layoutParams2.bottomMargin = ol.M(z ? 2.0f : 8.0f);
                layoutParams.topMargin = ol.M(2.0f);
                layoutParams.bottomMargin = ol.M(10.0f);
            }
        }
    }

    private void setIconColor(jp5 jp5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new e8c(jp5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.K = f;
        this.J.setColor(xtb.p1(this.K, xtb.v0(xtb.d6, this.b)));
        c();
        setElevation(ol.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.R) {
            f = 0.0f;
        }
        j1d j1dVar = this.G;
        j1dVar.d = f;
        if (f > 0.0f && j1dVar.c == null) {
            fyc fycVar = new fyc(40, j1dVar.getContext(), true);
            j1dVar.c = fycVar;
            fycVar.setContinuousRotation(300.0f);
            j1dVar.addView(j1dVar.c, tye.c(40.0f, 40));
        }
        fyc fycVar2 = j1dVar.c;
        if (fycVar2 != null && f == 0.0f) {
            fycVar2.setPaused(true);
            j1dVar.removeView(j1dVar.c);
            j1dVar.c = null;
        }
        j1dVar.a();
        j1dVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(i8c i8cVar, String str) {
        int indexOf;
        String a = i8cVar.a(str);
        Typeface typeface = zwc.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new zwc(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.d6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.a7));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        fyc pendingDiamond;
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
                    byte b = 6;
                    if (f == 0.0f && f2 > 0.0f && (wallettransaction = this.W) != null && !wallettransaction.failed && (pendingDiamond = getPendingDiamond()) != null) {
                        RectF a = w0d.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        m0d m0dVar = this.N;
                        m0dVar.getClass();
                        float f3 = ol.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = m0dVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = m0dVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (m0dVar.e(0.5f, 1.4f) * (m0dVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = m0dVar.e(60.0f, 240.0f);
                            } else {
                                e = m0dVar.e(0.0f, 6.2831855f);
                                e2 = m0dVar.e(40.0f, 160.0f);
                            }
                            m0dVar.a(centerX, centerY, e, e2 * f3, m0dVar.e(2.2f, 6.5f) * f3, m0dVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.V = !this.U && this.R;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, f);
                    this.P = ofFloat;
                    ofFloat.setDuration(260L);
                    this.P.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.P.addUpdateListener(new t2c(this, b));
                    this.P.addListener(new kfb(this, (byte) 10));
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
        setTranslationY(ol.M(4.0f) * this.L);
        float f2 = this.L;
        j1d j1dVar = this.G;
        j1dVar.e = f2;
        j1dVar.a();
    }

    public final void d() {
        nva nvaVar = this.M;
        if (nvaVar != null) {
            nvaVar.d();
            this.M = null;
        }
        this.L = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fyc pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.V && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.V = false;
            this.U = true;
            RectF a = w0d.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        m0d m0dVar = this.N;
        m0dVar.c(canvas);
        if (m0dVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.K;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.O;
            int i = xtb.Fi;
            stb stbVar = this.b;
            int v0 = xtb.v0(i, stbVar);
            Paint paint = this.H;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(xtb.v0(xtb.d6, stbVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(ol.M(52.0f), ol.M(51.0f), ol.M(8.0f) * f, paint);
            paint.setColor(v0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(ol.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(ol.M(52.0f), ol.M(51.0f), ol.M(7.0f) * f, paint);
            e(canvas, (uptimeMillis % 1000) * 0.36f, ol.M(4.6f) * f);
            e(canvas, ((uptimeMillis % 6000) * 0.06f) + 120.0f, ol.M(3.2f) * f);
            float f3 = (uptimeMillis % 1600) / 1600.0f;
            float width = getWidth() * 0.5f;
            float g = cq1.g(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = g - f4;
            float f6 = g + f4;
            int i2 = 16777215 & v0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, v0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(ol.M(1.5f));
            canvas.drawRoundRect(ol.M(1.0f), ol.M(1.0f), getWidth() - ol.M(1.0f), getHeight() - ol.M(1.0f), ol.M(16.0f), ol.M(16.0f), paint);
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
        this.I.addCircle(ol.M(52.0f), ol.M(51.0f), ol.M(10.0f) * this.K, Path.Direction.CW);
        canvas.clipPath(this.I, Region.Op.DIFFERENCE);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(ol.M(52.0f), ol.M(51.0f), (((float) Math.cos(radians)) * f2) + ol.M(52.0f), (((float) Math.sin(radians)) * f2) + ol.M(51.0f), this.H);
    }

    public final void f(boolean z) {
        this.T = z;
        j1d j1dVar = this.G;
        j1dVar.f = z;
        j1dVar.a();
        b(!z, (this.S || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public fyc getPendingDiamond() {
        return this.G.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, i8c i8cVar, boolean z) {
        hy7 hy7Var;
        TextView textView;
        hy7 hy7Var2;
        String str;
        int i;
        TLRPC.WebDocument webDocument;
        int i2 = h8c.b;
        TL_wallet.walletTransaction wallettransaction2 = this.W;
        boolean z2 = wallettransaction2 != null && h8c.j(wallettransaction2, wallettransaction);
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
        hy7 c = hy7.c(wallettransaction);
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
        af0 af0Var = this.e;
        TextView textView3 = this.s;
        if (z6) {
            af0Var.setVisibility(8);
            setIconColor(jp5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView3.setText(pf6.M0(2131742717, null));
            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? pf6.M0(2131742531, null) : i8cVar.a(wallettransaction.peer.address));
            hy7Var2 = c;
            textView = textView2;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            oc0 oc0Var = this.c;
            jp5 jp5Var = jp5.n;
            jp5 jp5Var2 = jp5.c;
            if (z7) {
                hy7Var = c;
                TLRPC.User X1 = zg7.s1(i3).X1(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (X1 != null) {
                    af0Var.setVisibility(0);
                    oc0Var.q(X1);
                    af0Var.g(X1, oc0Var);
                    textView3.setText(mhc.r(X1));
                } else {
                    af0Var.setVisibility(8);
                    if (!this.h0) {
                        jp5Var2 = jp5Var;
                    }
                    setIconColor(jp5Var2);
                    imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView3.setText(a(i8cVar, wallettransaction.peer.address));
                }
                textView = textView2;
            } else {
                hy7Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    textView = textView2;
                    TLRPC.Chat M0 = zg7.s1(i3).M0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (M0 != null) {
                        af0Var.setVisibility(0);
                        oc0Var.p(M0);
                        af0Var.g(M0, oc0Var);
                        textView3.setText(M0.title);
                    } else {
                        af0Var.setVisibility(8);
                        if (!this.h0) {
                            jp5Var2 = jp5Var;
                        }
                        setIconColor(jp5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView3.setText(!isEmpty ? walletTransactionPeer2.domain : a(i8cVar, walletTransactionPeer2.address));
                    }
                } else {
                    textView = textView2;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        af0Var.setVisibility(8);
                        if (this.h0) {
                            jp5Var2 = jp5Var;
                        }
                        setIconColor(jp5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView3.setText(pf6.M0(2131742543, null));
                    } else if (hy7Var != null) {
                        af0Var.setVisibility(8);
                        hy7Var2 = hy7Var;
                        if (hy7Var2.c) {
                            jp5Var2 = jp5Var;
                        }
                        setIconColor(jp5Var2);
                        imageView.setImageResource(hy7Var2.b);
                        textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? pf6.M0(2131742679, null) : a(i8cVar, wallettransaction.peer.address));
                    } else {
                        hy7Var2 = hy7Var;
                        if (walletTransactionPeer instanceof f8c) {
                            af0Var.setVisibility(8);
                            setIconColor(jp5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? pf6.M0(2131742531, null) : a(i8cVar, wallettransaction.peer.address));
                        } else {
                            int i4 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                af0Var.setVisibility(8);
                                setIconColor(jp5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView3.setText(pf6.M0(2131742541, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView3.setText(pf6.M0(2131742542, null));
                                }
                                textView.setText(r63.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionDeposit;
                                this.h0 = !z8;
                                af0Var.setVisibility(8);
                                if (!z8) {
                                    jp5Var2 = jp5Var;
                                }
                                setIconColor(jp5Var2);
                                if (!z8) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                textView3.setText(pf6.M0(2131742582, null));
                            } else {
                                af0Var.setVisibility(8);
                                if (!this.h0) {
                                    jp5Var2 = jp5Var;
                                }
                                setIconColor(jp5Var2);
                                if (this.h0) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView3.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? pf6.M0(2131742531, null) : a(i8cVar, wallettransaction.peer.address));
                                } else {
                                    textView3.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            hy7Var2 = hy7Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView3.getText();
        Typeface typeface = zwc.x;
        boolean z10 = (text instanceof Spanned) && ((zwc[]) ((Spanned) text).getSpans(0, text.length(), zwc.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView3.getText(), i8cVar.a(str2)) && textView3.length() > 9;
        this.i0 = z11;
        textView3.setSingleLine(!z11);
        textView3.setEllipsize((this.i0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView3.setMaxWidth((this.i0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : ol.M(120.0f));
        textView3.getLayoutParams().height = (this.i0 || z10) ? -2 : ol.M(18.0f);
        textView3.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(pf6.M0(2131742758, null));
        } else if (hy7Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof f8c) {
                textView.setText(pf6.M0(2131749268, null));
            } else if (z9) {
                TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? pf6.M0(2131742612, null) : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? pf6.M0(2131742585, null) : pf6.M0(2131742569, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.h0) {
                        i = 2131742711;
                        str = null;
                    } else {
                        str = null;
                        i = 2131742710;
                    }
                    textView.setText(pf6.M0(i, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.h0;
                    if (nftitem != null) {
                        textView.setText(pf6.M0(z12 ? 2131742721 : 2131742673, null));
                    } else {
                        textView.setText(pf6.M0(z12 ? 2131742722 : 2131742674, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(hy7Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && z65.c(i3).d(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView4 = this.x;
        if (z14) {
            textView4.setText(qgc.a(textView4, pf6.M0(2131742631, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i5 = wallettransaction.date;
            textView4.setText(i5 == 0 ? "" : pf6.Q(i5));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        af0 af0Var2 = this.b0;
        LinearLayout linearLayout = this.a0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i6 = xtb.y6;
            stb stbVar = this.b;
            int v0 = xtb.v0(i6, stbVar);
            Drawable drawable = this.c0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.c0 = drawable;
            }
            vub.x(this, drawable, i6, stbVar, PorterDuff.Mode.SRC_IN);
            this.j0 = xtb.b0(ol.M(8.0f), xtb.p1(0.1f, v0));
            rub K = vub.K(0.1f, i6);
            knb knbVar = new knb((byte) 16);
            knb knbVar2 = new knb((byte) 17);
            int i7 = K.a;
            float f = K.d;
            stb stbVar2 = this.b;
            int P = vub.P(i7, -1, 2, f, stbVar2);
            knbVar2.a(P, this);
            pub w = vub.w(100, this);
            w.c(i7, -1, 2, f, stbVar2);
            w.n = knbVar;
            w.o = knbVar2;
            w.m = false;
            w.g = P;
            po2 po2Var = new po2(this.j0, drawable);
            TL_wallet.nftItem nftitem3 = wallettransaction.nft;
            TLRPC.WebDocument webDocument2 = nftitem3.image_small;
            if (webDocument2 == null && (webDocument = nftitem3.image) != null) {
                webDocument2 = webDocument;
            }
            boolean z15 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
            if (z15) {
                af0Var2.b();
                e0b e0bVar = new e0b(af0Var2, wallettransaction.nft.gift, 40, 0.25f);
                e0bVar.K = ol.M(8.0f);
                af0Var2.setImageDrawable(e0bVar);
            } else if (webDocument2 != null) {
                af0Var2.n(dr5.p(b4d.c(webDocument2)), "46_46", po2Var, wallettransaction.nft);
            } else {
                af0Var2.setImageDrawable(po2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String i8 = z15 ? gy7.i(nftitem4.gift) : nftitem4.name;
            TextView textView5 = this.d0;
            textView5.setText(i8);
            textView5.setTypeface(this.k0 ? Typeface.DEFAULT : ol.o());
            Typeface o = this.k0 ? ol.o() : Typeface.DEFAULT;
            TextView textView6 = this.e0;
            textView6.setTypeface(o);
            if (this.k0) {
                textView6.setText(hy7Var2.b());
            } else {
                textView6.setText(pf6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742810 : wallettransaction.nft.isUsername() ? 2131742808 : (z15 || wallettransaction.nft.isGift()) ? 2131742812 : 2131742813, null));
            }
        } else {
            linearLayout.setVisibility(8);
            af0Var2.b();
        }
        boolean z16 = (hy7Var2 == null || wallettransaction.nft == null) ? false : true;
        this.l0 = z16;
        setDateBelowNft(z16);
        boolean z17 = hy7Var2 == null ? wallettransaction.nft != null : hy7Var2.d != 0;
        long j = wallettransaction.amount;
        Drawable drawable2 = this.E;
        Drawable drawable3 = this.F;
        TextView textView7 = this.y;
        if (j == 0 && (wallettransaction.key_change || z9)) {
            textView7.setVisibility(8);
        } else if (hy7Var2 != null && hy7Var2.a == 9) {
            textView7.setVisibility(8);
        } else if (z17) {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.h0) {
                textView7.setText(pf6.M0(2131742723, null));
            } else {
                textView7.setText(pf6.M0(2131742675, null));
            }
        } else {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.h0;
            long abs = Math.abs(hy7Var2 != null ? hy7Var2.e : wallettransaction.amount);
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
        j1d j1dVar = this.G;
        j1dVar.setVisibility(visibility);
        CharSequence text2 = textView7.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView8 = j1dVar.a;
        textView8.setText(text2);
        textView8.setCompoundDrawablesRelative(null, null, null, null);
        j1dVar.b.setImageDrawable(drawable2);
        j1dVar.f = this.T;
        j1dVar.a();
        b(z2, (this.S || this.T) ? 1.0f : 0.0f);
        this.f0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        dyb dybVar = this.r;
        removeCallbacks(dybVar);
        if (this.n) {
            int k = z65.c(this.a).k();
            this.x.setText(k > 0 ? pf6.a0(null, null, 2131742589, z65.a(k)) : pf6.M0(2131742588, null));
            if (k <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(dybVar, 1000L);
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
        j1d j1dVar = this.G;
        j1dVar.f = false;
        j1dVar.a();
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
        paint.setColor(xtb.j0.getColor());
        paint.setAlpha(Math.round((1.0f - this.K) * xtb.j0.getAlpha()));
        canvas.drawRect(pf6.a0 ? 0.0f : ol.M(71.0f), getHeight() - 1, getWidth() - (pf6.a0 ? ol.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.l0;
        LinearLayout linearLayout = this.a0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            j1d j1dVar = this.G;
            if (j1dVar.getVisibility() == 0) {
                j1dVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(ol.M(8.0f) + j1dVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // ptb
    public final void updateColors() {
        int i = xtb.d6;
        stb stbVar = this.b;
        this.J.setColor(xtb.p1(this.K, xtb.v0(i, stbVar)));
        this.h.setStroke(ol.M(2.0f), xtb.v0(i, stbVar));
        int i2 = xtb.G6;
        this.s.setTextColor(xtb.v0(i2, stbVar));
        this.w.setTextColor(xtb.v0(i2, stbVar));
        int i3 = xtb.z6;
        this.x.setTextColor(xtb.v0(i3, stbVar));
        int v0 = (!this.g0 || this.S) ? this.h0 ? xtb.v0(xtb.lk, stbVar) : xtb.v0(i2, stbVar) : xtb.v0(i3, stbVar);
        this.G.a.setTextColor(v0);
        this.F.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        int v02 = xtb.v0(xtb.a7, stbVar);
        LinearLayout linearLayout = this.a0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != v02) {
                shapeDrawable.getPaint().setColor(v02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(xtb.b0(ol.M(10.0f), v02));
        }
        this.d0.setTextColor(xtb.v0(i2, stbVar));
        if (!this.k0) {
            i2 = i3;
        }
        this.e0.setTextColor(xtb.v0(i2, stbVar));
    }
}
