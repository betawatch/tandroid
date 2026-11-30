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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class j6c extends FrameLayout implements qrb {
    public final Drawable E;
    public final Drawable F;
    public final kzc G;
    public final Paint H;
    private final Path I;
    public final GradientDrawable J;
    public float K;
    public float L;
    public pta M;
    public final myc N;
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
    public final trb b;
    public final de0 b0;
    public final rb0 c;
    public Drawable c0;
    public final ImageView d;
    public final TextView d0;
    public final de0 e;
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
    public final y1c r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public j6c(int i, trb trbVar, Context context) {
        super(context);
        this.c = new rb0((trb) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new y1c(this, (byte) 4);
        this.H = new Paint(1);
        this.I = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.J = gradientDrawable2;
        this.N = new myc();
        this.a = i;
        this.b = trbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, rwe.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        de0 de0Var = new de0(context);
        this.e = de0Var;
        de0Var.setRoundRadius(hl.M(23.0f));
        addView(de0Var, rwe.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, rwe.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, rwe.d(-1, -1.0f, lq7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, rwe.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(hl.o1("fonts/rmedium.ttf"));
        textView.setMaxWidth(hl.M(120.0f));
        TextView m = tn8.m(linearLayout2, textView, rwe.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = tn8.m(linearLayout2, m, rwe.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, rwe.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.a0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, rwe.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        de0 de0Var2 = new de0(context);
        this.b0 = de0Var2;
        de0Var2.setRoundRadius(hl.M(8.0f));
        linearLayout3.addView(de0Var2, rwe.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, rwe.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        tn8.v(textView2, 1, 14.0f);
        TextView m3 = tn8.m(linearLayout4, textView2, rwe.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.e0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, rwe.t(-1, -2, 55, 0, 0, 0, 0));
        kzc kzcVar = new kzc(context);
        this.G = kzcVar;
        this.y = kzcVar.a;
        Drawable e = b00.e(context, R.drawable.wallet_gram_small);
        this.E = e;
        e.setBounds(0, 0, hl.M(16.0f), hl.M(16.0f));
        Drawable e2 = b00.e(context, R.drawable.wallet_nft);
        this.F = e2;
        e2.setBounds(0, 0, hl.M(16.0f), hl.M(16.0f));
        linearLayout.addView(kzcVar, rwe.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(hl.M(16.0f));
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
                layoutParams2.topMargin = hl.M(z ? 4.0f : -2.0f);
                layoutParams2.bottomMargin = hl.M(z ? 2.0f : 8.0f);
                layoutParams.topMargin = hl.M(2.0f);
                layoutParams.bottomMargin = hl.M(10.0f);
            }
        }
    }

    private void setIconColor(rn5 rn5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new e6c(rn5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.K = f;
        this.J.setColor(xrb.p1(this.K, xrb.v0(xrb.d6, this.b)));
        c();
        setElevation(hl.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.R) {
            f = 0.0f;
        }
        kzc kzcVar = this.G;
        kzcVar.d = f;
        if (f > 0.0f && kzcVar.c == null) {
            ewc ewcVar = new ewc(40, kzcVar.getContext(), true);
            kzcVar.c = ewcVar;
            ewcVar.setContinuousRotation(300.0f);
            kzcVar.addView(kzcVar.c, rwe.c(40.0f, 40));
        }
        ewc ewcVar2 = kzcVar.c;
        if (ewcVar2 != null && f == 0.0f) {
            ewcVar2.setPaused(true);
            kzcVar.removeView(kzcVar.c);
            kzcVar.c = null;
        }
        kzcVar.a();
        kzcVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(i6c i6cVar, String str) {
        int indexOf;
        String a = i6cVar.a(str);
        Typeface typeface = avc.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new avc(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.d6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.a7));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        ewc pendingDiamond;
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
                    byte b = 8;
                    if (f == 0.0f && f2 > 0.0f && (wallettransaction = this.W) != null && !wallettransaction.failed && (pendingDiamond = getPendingDiamond()) != null) {
                        RectF a = xyc.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        myc mycVar = this.N;
                        mycVar.getClass();
                        float f3 = hl.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = mycVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = mycVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (mycVar.e(0.5f, 1.4f) * (mycVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = mycVar.e(60.0f, 240.0f);
                            } else {
                                e = mycVar.e(0.0f, 6.2831855f);
                                e2 = mycVar.e(40.0f, 160.0f);
                            }
                            mycVar.a(centerX, centerY, e, e2 * f3, mycVar.e(2.2f, 6.5f) * f3, mycVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.V = !this.U && this.R;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, f);
                    this.P = ofFloat;
                    ofFloat.setDuration(260L);
                    this.P.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.P.addUpdateListener(new o3c(this, (byte) 2));
                    this.P.addListener(new mqb(this, b));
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
        setTranslationY(hl.M(4.0f) * this.L);
        float f2 = this.L;
        kzc kzcVar = this.G;
        kzcVar.e = f2;
        kzcVar.a();
    }

    public final void d() {
        pta ptaVar = this.M;
        if (ptaVar != null) {
            ptaVar.d();
            this.M = null;
        }
        this.L = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ewc pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.V && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.V = false;
            this.U = true;
            RectF a = xyc.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        myc mycVar = this.N;
        mycVar.c(canvas);
        if (mycVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.K;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.O;
            int i = xrb.Fi;
            trb trbVar = this.b;
            int v0 = xrb.v0(i, trbVar);
            Paint paint = this.H;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(xrb.v0(xrb.d6, trbVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(hl.M(52.0f), hl.M(51.0f), hl.M(8.0f) * f, paint);
            paint.setColor(v0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(hl.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(hl.M(52.0f), hl.M(51.0f), hl.M(7.0f) * f, paint);
            e(canvas, (uptimeMillis % 1000) * 0.36f, hl.M(4.6f) * f);
            e(canvas, ((uptimeMillis % 6000) * 0.06f) + 120.0f, hl.M(3.2f) * f);
            float f3 = (uptimeMillis % 1600) / 1600.0f;
            float width = getWidth() * 0.5f;
            float g = dp1.g(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = g - f4;
            float f6 = g + f4;
            int i2 = 16777215 & v0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, v0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(hl.M(1.5f));
            canvas.drawRoundRect(hl.M(1.0f), hl.M(1.0f), getWidth() - hl.M(1.0f), getHeight() - hl.M(1.0f), hl.M(16.0f), hl.M(16.0f), paint);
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
        this.I.addCircle(hl.M(52.0f), hl.M(51.0f), hl.M(10.0f) * this.K, Path.Direction.CW);
        canvas.clipPath(this.I, Region.Op.DIFFERENCE);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(hl.M(52.0f), hl.M(51.0f), (((float) Math.cos(radians)) * f2) + hl.M(52.0f), (((float) Math.sin(radians)) * f2) + hl.M(51.0f), this.H);
    }

    public final void f(boolean z) {
        this.T = z;
        kzc kzcVar = this.G;
        kzcVar.f = z;
        kzcVar.a();
        b(!z, (this.S || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public ewc getPendingDiamond() {
        return this.G.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, i6c i6cVar, boolean z) {
        mw7 mw7Var;
        TextView textView;
        mw7 mw7Var2;
        String str;
        int i;
        TLRPC.WebDocument webDocument;
        int i2 = h6c.b;
        TL_wallet.walletTransaction wallettransaction2 = this.W;
        boolean z2 = wallettransaction2 != null && h6c.j(wallettransaction2, wallettransaction);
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
        mw7 c = mw7.c(wallettransaction);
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
        de0 de0Var = this.e;
        TextView textView3 = this.s;
        if (z6) {
            de0Var.setVisibility(8);
            setIconColor(rn5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView3.setText(xd6.M0(2131742723, null));
            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? xd6.M0(2131742537, null) : i6cVar.a(wallettransaction.peer.address));
            mw7Var2 = c;
            textView = textView2;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            rb0 rb0Var = this.c;
            rn5 rn5Var = rn5.n;
            rn5 rn5Var2 = rn5.c;
            if (z7) {
                mw7Var = c;
                TLRPC.User X1 = ef7.s1(i3).X1(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (X1 != null) {
                    de0Var.setVisibility(0);
                    rb0Var.q(X1);
                    de0Var.g(X1, rb0Var);
                    textView3.setText(jfc.r(X1));
                } else {
                    de0Var.setVisibility(8);
                    if (!this.h0) {
                        rn5Var2 = rn5Var;
                    }
                    setIconColor(rn5Var2);
                    imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView3.setText(a(i6cVar, wallettransaction.peer.address));
                }
                textView = textView2;
            } else {
                mw7Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    textView = textView2;
                    TLRPC.Chat M0 = ef7.s1(i3).M0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (M0 != null) {
                        de0Var.setVisibility(0);
                        rb0Var.p(M0);
                        de0Var.g(M0, rb0Var);
                        textView3.setText(M0.title);
                    } else {
                        de0Var.setVisibility(8);
                        if (!this.h0) {
                            rn5Var2 = rn5Var;
                        }
                        setIconColor(rn5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView3.setText(!isEmpty ? walletTransactionPeer2.domain : a(i6cVar, walletTransactionPeer2.address));
                    }
                } else {
                    textView = textView2;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        de0Var.setVisibility(8);
                        if (this.h0) {
                            rn5Var2 = rn5Var;
                        }
                        setIconColor(rn5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView3.setText(xd6.M0(2131742549, null));
                    } else if (mw7Var != null) {
                        de0Var.setVisibility(8);
                        mw7Var2 = mw7Var;
                        if (mw7Var2.c) {
                            rn5Var2 = rn5Var;
                        }
                        setIconColor(rn5Var2);
                        imageView.setImageResource(mw7Var2.b);
                        textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? xd6.M0(2131742685, null) : a(i6cVar, wallettransaction.peer.address));
                    } else {
                        mw7Var2 = mw7Var;
                        if (walletTransactionPeer instanceof f6c) {
                            de0Var.setVisibility(8);
                            setIconColor(rn5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? xd6.M0(2131742537, null) : a(i6cVar, wallettransaction.peer.address));
                        } else {
                            int i4 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                de0Var.setVisibility(8);
                                setIconColor(rn5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView3.setText(xd6.M0(2131742547, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView3.setText(xd6.M0(2131742548, null));
                                }
                                textView.setText(d53.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionDeposit;
                                this.h0 = !z8;
                                de0Var.setVisibility(8);
                                if (!z8) {
                                    rn5Var2 = rn5Var;
                                }
                                setIconColor(rn5Var2);
                                if (!z8) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                textView3.setText(xd6.M0(2131742588, null));
                            } else {
                                de0Var.setVisibility(8);
                                if (!this.h0) {
                                    rn5Var2 = rn5Var;
                                }
                                setIconColor(rn5Var2);
                                if (this.h0) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView3.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? xd6.M0(2131742537, null) : a(i6cVar, wallettransaction.peer.address));
                                } else {
                                    textView3.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            mw7Var2 = mw7Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView3.getText();
        Typeface typeface = avc.x;
        boolean z10 = (text instanceof Spanned) && ((avc[]) ((Spanned) text).getSpans(0, text.length(), avc.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView3.getText(), i6cVar.a(str2)) && textView3.length() > 9;
        this.i0 = z11;
        textView3.setSingleLine(!z11);
        textView3.setEllipsize((this.i0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView3.setMaxWidth((this.i0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : hl.M(120.0f));
        textView3.getLayoutParams().height = (this.i0 || z10) ? -2 : hl.M(18.0f);
        textView3.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(xd6.M0(2131742764, null));
        } else if (mw7Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof f6c) {
                textView.setText(xd6.M0(2131749268, null));
            } else if (z9) {
                TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? xd6.M0(2131742618, null) : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? xd6.M0(2131742591, null) : xd6.M0(2131742575, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.h0) {
                        i = 2131742717;
                        str = null;
                    } else {
                        str = null;
                        i = 2131742716;
                    }
                    textView.setText(xd6.M0(i, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.h0;
                    if (nftitem != null) {
                        textView.setText(xd6.M0(z12 ? 2131742727 : 2131742679, null));
                    } else {
                        textView.setText(xd6.M0(z12 ? 2131742728 : 2131742680, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(mw7Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && h55.c(i3).d(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView4 = this.x;
        if (z14) {
            textView4.setText(oec.a(textView4, xd6.M0(2131742637, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i5 = wallettransaction.date;
            textView4.setText(i5 == 0 ? "" : xd6.Q(i5));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        de0 de0Var2 = this.b0;
        LinearLayout linearLayout = this.a0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i6 = xrb.y6;
            trb trbVar = this.b;
            int v0 = xrb.v0(i6, trbVar);
            Drawable drawable = this.c0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.c0 = drawable;
            }
            vsb.x(this, drawable, i6, trbVar, PorterDuff.Mode.SRC_IN);
            this.j0 = xrb.b0(hl.M(8.0f), xrb.p1(0.1f, v0));
            rsb K = vsb.K(0.1f, i6);
            llb llbVar = new llb((byte) 17);
            llb llbVar2 = new llb((byte) 18);
            int i7 = K.a;
            float f = K.d;
            trb trbVar2 = this.b;
            int P = vsb.P(i7, -1, 2, f, trbVar2);
            llbVar2.a(P, this);
            psb w = vsb.w(100, this);
            w.c(i7, -1, 2, f, trbVar2);
            w.n = llbVar;
            w.o = llbVar2;
            w.m = false;
            w.g = P;
            jn2 jn2Var = new jn2(this.j0, drawable);
            TL_wallet.nftItem nftitem3 = wallettransaction.nft;
            TLRPC.WebDocument webDocument2 = nftitem3.image_small;
            if (webDocument2 == null && (webDocument = nftitem3.image) != null) {
                webDocument2 = webDocument;
            }
            boolean z15 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
            if (z15) {
                de0Var2.b();
                gya gyaVar = new gya(de0Var2, wallettransaction.nft.gift, 40, 0.25f);
                gyaVar.K = hl.M(8.0f);
                de0Var2.setImageDrawable(gyaVar);
            } else if (webDocument2 != null) {
                de0Var2.n(mp5.p(y1d.c(webDocument2)), "46_46", jn2Var, wallettransaction.nft);
            } else {
                de0Var2.setImageDrawable(jn2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String i8 = z15 ? lw7.i(nftitem4.gift) : nftitem4.name;
            TextView textView5 = this.d0;
            textView5.setText(i8);
            textView5.setTypeface(this.k0 ? Typeface.DEFAULT : hl.o());
            Typeface o = this.k0 ? hl.o() : Typeface.DEFAULT;
            TextView textView6 = this.e0;
            textView6.setTypeface(o);
            if (this.k0) {
                textView6.setText(mw7Var2.b());
            } else {
                textView6.setText(xd6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742816 : wallettransaction.nft.isUsername() ? 2131742814 : (z15 || wallettransaction.nft.isGift()) ? 2131742818 : 2131742819, null));
            }
        } else {
            linearLayout.setVisibility(8);
            de0Var2.b();
        }
        boolean z16 = (mw7Var2 == null || wallettransaction.nft == null) ? false : true;
        this.l0 = z16;
        setDateBelowNft(z16);
        boolean z17 = mw7Var2 == null ? wallettransaction.nft != null : mw7Var2.d != 0;
        long j = wallettransaction.amount;
        Drawable drawable2 = this.E;
        Drawable drawable3 = this.F;
        TextView textView7 = this.y;
        if (j == 0 && (wallettransaction.key_change || z9)) {
            textView7.setVisibility(8);
        } else if (mw7Var2 != null && mw7Var2.a == 9) {
            textView7.setVisibility(8);
        } else if (z17) {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.h0) {
                textView7.setText(xd6.M0(2131742729, null));
            } else {
                textView7.setText(xd6.M0(2131742681, null));
            }
        } else {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.h0;
            long abs = Math.abs(mw7Var2 != null ? mw7Var2.e : wallettransaction.amount);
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
        kzc kzcVar = this.G;
        kzcVar.setVisibility(visibility);
        CharSequence text2 = textView7.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView8 = kzcVar.a;
        textView8.setText(text2);
        textView8.setCompoundDrawablesRelative(null, null, null, null);
        kzcVar.b.setImageDrawable(drawable2);
        kzcVar.f = this.T;
        kzcVar.a();
        b(z2, (this.S || this.T) ? 1.0f : 0.0f);
        this.f0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        y1c y1cVar = this.r;
        removeCallbacks(y1cVar);
        if (this.n) {
            int k = h55.c(this.a).k();
            this.x.setText(k > 0 ? xd6.a0(null, null, 2131742595, h55.a(k)) : xd6.M0(2131742594, null));
            if (k <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(y1cVar, 1000L);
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
        kzc kzcVar = this.G;
        kzcVar.f = false;
        kzcVar.a();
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
        paint.setColor(xrb.j0.getColor());
        paint.setAlpha(Math.round((1.0f - this.K) * xrb.j0.getAlpha()));
        canvas.drawRect(xd6.a0 ? 0.0f : hl.M(71.0f), getHeight() - 1, getWidth() - (xd6.a0 ? hl.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.l0;
        LinearLayout linearLayout = this.a0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            kzc kzcVar = this.G;
            if (kzcVar.getVisibility() == 0) {
                kzcVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(hl.M(8.0f) + kzcVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // qrb
    public final void updateColors() {
        int i = xrb.d6;
        trb trbVar = this.b;
        this.J.setColor(xrb.p1(this.K, xrb.v0(i, trbVar)));
        this.h.setStroke(hl.M(2.0f), xrb.v0(i, trbVar));
        int i2 = xrb.G6;
        this.s.setTextColor(xrb.v0(i2, trbVar));
        this.w.setTextColor(xrb.v0(i2, trbVar));
        int i3 = xrb.z6;
        this.x.setTextColor(xrb.v0(i3, trbVar));
        int v0 = (!this.g0 || this.S) ? this.h0 ? xrb.v0(xrb.lk, trbVar) : xrb.v0(i2, trbVar) : xrb.v0(i3, trbVar);
        this.G.a.setTextColor(v0);
        this.F.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        int v02 = xrb.v0(xrb.a7, trbVar);
        LinearLayout linearLayout = this.a0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != v02) {
                shapeDrawable.getPaint().setColor(v02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(xrb.b0(hl.M(10.0f), v02));
        }
        this.d0.setTextColor(xrb.v0(i2, trbVar));
        if (!this.k0) {
            i2 = i3;
        }
        this.e0.setTextColor(xrb.v0(i2, trbVar));
    }
}
