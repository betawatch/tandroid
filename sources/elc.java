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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class elc extends FrameLayout implements c6c {
    public final Drawable H;
    public final Drawable I;
    public final fgd J;
    public final Paint K;
    private final Path L;
    public final GradientDrawable M;
    public float N;
    public float O;
    public j7b P;
    public final hfd Q;
    public long R;
    public ValueAnimator S;
    public float T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final f6c b;
    public boolean b0;
    public final ld0 c;
    public TL_wallet.walletTransaction c0;
    public final ImageView d;
    public final LinearLayout d0;
    public final xf0 e;
    public final xf0 e0;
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
    public final stb r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public elc(int i, f6c f6cVar, Context context) {
        super(context);
        this.c = new ld0((f6c) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new stb(this, (byte) 25);
        this.K = new Paint(1);
        this.L = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.M = gradientDrawable2;
        this.Q = new hfd();
        this.a = i;
        this.b = f6cVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, zdf.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        xf0 xf0Var = new xf0(context);
        this.e = xf0Var;
        xf0Var.setRoundRadius(cm.M(23.0f));
        addView(xf0Var, zdf.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, zdf.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, zdf.d(-1, -1.0f, v18.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, zdf.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cm.q1("fonts/rmedium.ttf"));
        textView.setMaxWidth(cm.M(120.0f));
        TextView m = wz8.m(linearLayout2, textView, zdf.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = wz8.m(linearLayout2, m, zdf.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, zdf.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.d0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, zdf.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        xf0 xf0Var2 = new xf0(context);
        this.e0 = xf0Var2;
        xf0Var2.setRoundRadius(cm.M(8.0f));
        linearLayout3.addView(xf0Var2, zdf.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, zdf.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        wz8.w(textView2, 1, 14.0f);
        TextView m3 = wz8.m(linearLayout4, textView2, zdf.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.h0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, zdf.t(-1, -2, 55, 0, 0, 0, 0));
        fgd fgdVar = new fgd(context);
        this.J = fgdVar;
        this.y = fgdVar.a;
        Drawable e = y40.e(context, R.drawable.wallet_gram_small);
        this.H = e;
        e.setBounds(0, 0, cm.M(16.0f), cm.M(16.0f));
        Drawable e2 = y40.e(context, R.drawable.wallet_nft);
        this.I = e2;
        e2.setBounds(0, 0, cm.M(16.0f), cm.M(16.0f));
        linearLayout.addView(fgdVar, zdf.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(cm.M(16.0f));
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
                layoutParams2.topMargin = cm.M(z ? 4.0f : -2.0f);
                layoutParams2.bottomMargin = cm.M(z ? 2.0f : 8.0f);
                layoutParams.topMargin = cm.M(2.0f);
                layoutParams.bottomMargin = cm.M(10.0f);
            }
        }
    }

    private void setIconColor(tw5 tw5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new zkc(tw5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.N = f;
        this.M.setColor(j6c.p1(this.N, j6c.u0(j6c.X5, this.b)));
        c();
        setElevation(cm.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.U) {
            f = 0.0f;
        }
        fgd fgdVar = this.J;
        fgdVar.d = f;
        if (f > 0.0f && fgdVar.c == null) {
            add addVar = new add(40, fgdVar.getContext(), true);
            fgdVar.c = addVar;
            addVar.setContinuousRotation(300.0f);
            fgdVar.addView(fgdVar.c, zdf.c(40.0f, 40));
        }
        add addVar2 = fgdVar.c;
        if (addVar2 != null && f == 0.0f) {
            addVar2.setPaused(true);
            fgdVar.removeView(fgdVar.c);
            fgdVar.c = null;
        }
        fgdVar.a();
        fgdVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(dlc dlcVar, String str) {
        int indexOf;
        String a = dlcVar.a(str);
        Typeface typeface = wbd.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new wbd(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.U6));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        add pendingDiamond;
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
                        RectF a = rfd.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        hfd hfdVar = this.Q;
                        hfdVar.getClass();
                        float f3 = cm.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = hfdVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = hfdVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (hfdVar.e(0.5f, 1.4f) * (hfdVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = hfdVar.e(60.0f, 240.0f);
                            } else {
                                e = hfdVar.e(0.0f, 6.2831855f);
                                e2 = hfdVar.e(40.0f, 160.0f);
                            }
                            hfdVar.a(centerX, centerY, e, e2 * f3, hfdVar.e(2.2f, 6.5f) * f3, hfdVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.b0 = !this.a0 && this.U;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, f);
                    this.S = ofFloat;
                    ofFloat.setDuration(260L);
                    this.S.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.S.addUpdateListener(new grb(this, (byte) 15));
                    this.S.addListener(new ckb(this, (byte) 18));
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
        setTranslationY(cm.M(4.0f) * this.O);
        float f2 = this.O;
        fgd fgdVar = this.J;
        fgdVar.e = f2;
        fgdVar.a();
    }

    public final void d() {
        j7b j7bVar = this.P;
        if (j7bVar != null) {
            j7bVar.d();
            this.P = null;
        }
        this.O = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        add pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.b0 && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.b0 = false;
            this.a0 = true;
            RectF a = rfd.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        hfd hfdVar = this.Q;
        hfdVar.c(canvas);
        if (hfdVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.N;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.R;
            int i = j6c.xi;
            f6c f6cVar = this.b;
            int u0 = j6c.u0(i, f6cVar);
            Paint paint = this.K;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(j6c.u0(j6c.X5, f6cVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(cm.M(52.0f), cm.M(51.0f), cm.M(8.0f) * f, paint);
            paint.setColor(u0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(cm.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(cm.M(52.0f), cm.M(51.0f), cm.M(7.0f) * f, paint);
            e(canvas, (uptimeMillis % 1000) * 0.36f, cm.M(4.6f) * f);
            e(canvas, ((uptimeMillis % 6000) * 0.06f) + 120.0f, cm.M(3.2f) * f);
            float f3 = (uptimeMillis % 1600) / 1600.0f;
            float width = getWidth() * 0.5f;
            float g = fr1.g(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = g - f4;
            float f6 = g + f4;
            int i2 = 16777215 & u0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, u0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(cm.M(1.5f));
            canvas.drawRoundRect(cm.M(1.0f), cm.M(1.0f), getWidth() - cm.M(1.0f), getHeight() - cm.M(1.0f), cm.M(16.0f), cm.M(16.0f), paint);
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
        this.L.addCircle(cm.M(52.0f), cm.M(51.0f), cm.M(10.0f) * this.N, Path.Direction.CW);
        canvas.clipPath(this.L, Region.Op.DIFFERENCE);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(cm.M(52.0f), cm.M(51.0f), (((float) Math.cos(radians)) * f2) + cm.M(52.0f), (((float) Math.sin(radians)) * f2) + cm.M(51.0f), this.K);
    }

    public final void f(boolean z) {
        this.W = z;
        fgd fgdVar = this.J;
        fgdVar.f = z;
        fgdVar.a();
        b(!z, (this.V || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public add getPendingDiamond() {
        return this.J.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, dlc dlcVar, boolean z) {
        k88 k88Var;
        TextView textView;
        k88 k88Var2;
        String str;
        int i;
        TLRPC.WebDocument webDocument;
        int i2 = clc.b;
        TL_wallet.walletTransaction wallettransaction2 = this.c0;
        boolean z2 = wallettransaction2 != null && clc.j(wallettransaction2, wallettransaction);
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
        k88 c = k88.c(wallettransaction);
        if (c != null) {
            boolean z5 = (r9 = c.d) != 0 ? false : false;
            this.k0 = z5;
            this.U = false;
        }
        this.n0 = (c == null || wallettransaction.failed) ? false : true;
        TextView textView2 = this.w;
        textView2.setVisibility(0);
        boolean z6 = wallettransaction.key_change;
        int i3 = this.a;
        ImageView imageView = this.d;
        xf0 xf0Var = this.e;
        TextView textView3 = this.s;
        if (z6) {
            xf0Var.setVisibility(8);
            setIconColor(tw5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView3.setText(on6.M0(2131742596, null));
            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? on6.M0(2131742406, null) : dlcVar.a(wallettransaction.peer.address));
            k88Var2 = c;
            textView = textView2;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            ld0 ld0Var = this.c;
            tw5 tw5Var = tw5.n;
            tw5 tw5Var2 = tw5.c;
            if (z7) {
                k88Var = c;
                TLRPC.User X1 = ep7.s1(i3).X1(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (X1 != null) {
                    xf0Var.setVisibility(0);
                    ld0Var.q(X1);
                    xf0Var.g(X1, ld0Var);
                    textView3.setText(muc.r(X1));
                } else {
                    xf0Var.setVisibility(8);
                    if (!this.k0) {
                        tw5Var2 = tw5Var;
                    }
                    setIconColor(tw5Var2);
                    imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView3.setText(a(dlcVar, wallettransaction.peer.address));
                }
                textView = textView2;
            } else {
                k88Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    textView = textView2;
                    TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (M0 != null) {
                        xf0Var.setVisibility(0);
                        ld0Var.p(M0);
                        xf0Var.g(M0, ld0Var);
                        textView3.setText(M0.title);
                    } else {
                        xf0Var.setVisibility(8);
                        if (!this.k0) {
                            tw5Var2 = tw5Var;
                        }
                        setIconColor(tw5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView3.setText(!isEmpty ? walletTransactionPeer2.domain : a(dlcVar, walletTransactionPeer2.address));
                    }
                } else {
                    textView = textView2;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        xf0Var.setVisibility(8);
                        if (this.k0) {
                            tw5Var2 = tw5Var;
                        }
                        setIconColor(tw5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView3.setText(on6.M0(2131742418, null));
                    } else if (k88Var != null) {
                        xf0Var.setVisibility(8);
                        k88Var2 = k88Var;
                        if (k88Var2.c) {
                            tw5Var2 = tw5Var;
                        }
                        setIconColor(tw5Var2);
                        imageView.setImageResource(k88Var2.b);
                        textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? on6.M0(2131742558, null) : a(dlcVar, wallettransaction.peer.address));
                    } else {
                        k88Var2 = k88Var;
                        if (walletTransactionPeer instanceof alc) {
                            xf0Var.setVisibility(8);
                            setIconColor(tw5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? on6.M0(2131742406, null) : a(dlcVar, wallettransaction.peer.address));
                        } else {
                            int i4 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                xf0Var.setVisibility(8);
                                setIconColor(tw5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView3.setText(on6.M0(2131742416, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView3.setText(on6.M0(2131742417, null));
                                }
                                textView.setText(q83.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionDeposit;
                                this.k0 = !z8;
                                xf0Var.setVisibility(8);
                                if (!z8) {
                                    tw5Var2 = tw5Var;
                                }
                                setIconColor(tw5Var2);
                                if (!z8) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                textView3.setText(on6.M0(2131742457, null));
                            } else {
                                xf0Var.setVisibility(8);
                                if (!this.k0) {
                                    tw5Var2 = tw5Var;
                                }
                                setIconColor(tw5Var2);
                                if (this.k0) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView3.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? on6.M0(2131742406, null) : a(dlcVar, wallettransaction.peer.address));
                                } else {
                                    textView3.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            k88Var2 = k88Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView3.getText();
        Typeface typeface = wbd.x;
        boolean z10 = (text instanceof Spanned) && ((wbd[]) ((Spanned) text).getSpans(0, text.length(), wbd.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView3.getText(), dlcVar.a(str2)) && textView3.length() > 9;
        this.l0 = z11;
        textView3.setSingleLine(!z11);
        textView3.setEllipsize((this.l0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView3.setMaxWidth((this.l0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : cm.M(120.0f));
        textView3.getLayoutParams().height = (this.l0 || z10) ? -2 : cm.M(18.0f);
        textView3.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(on6.M0(2131742637, null));
        } else if (k88Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof alc) {
                textView.setText(on6.M0(2131749207, null));
            } else if (z9) {
                TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? on6.M0(2131742490, null) : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? on6.M0(2131742460, null) : on6.M0(2131742444, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.k0) {
                        i = 2131742590;
                        str = null;
                    } else {
                        str = null;
                        i = 2131742589;
                    }
                    textView.setText(on6.M0(i, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.k0;
                    if (nftitem != null) {
                        textView.setText(on6.M0(z12 ? 2131742600 : 2131742552, null));
                    } else {
                        textView.setText(on6.M0(z12 ? 2131742601 : 2131742553, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(k88Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && ce5.c(i3).d(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView4 = this.x;
        if (z14) {
            textView4.setText(rtc.a(textView4, on6.M0(2131742509, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i5 = wallettransaction.date;
            textView4.setText(i5 == 0 ? "" : on6.Q(i5));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        xf0 xf0Var2 = this.e0;
        LinearLayout linearLayout = this.d0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i6 = j6c.s6;
            f6c f6cVar = this.b;
            int u0 = j6c.u0(i6, f6cVar);
            Drawable drawable = this.f0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.f0 = drawable;
            }
            m7c.x(this, drawable, i6, f6cVar, PorterDuff.Mode.SRC_IN);
            this.m0 = j6c.Y(cm.M(8.0f), j6c.p1(0.1f, u0));
            i7c K = m7c.K(0.1f, i6);
            nhc nhcVar = new nhc((byte) 3);
            nhc nhcVar2 = new nhc((byte) 4);
            int i7 = K.a;
            float f = K.d;
            f6c f6cVar2 = this.b;
            int P = m7c.P(i7, -1, 2, f, f6cVar2);
            nhcVar2.d(P, this);
            g7c w = m7c.w(100, this);
            w.c(i7, -1, 2, f, f6cVar2);
            w.n = nhcVar;
            w.o = nhcVar2;
            w.m = false;
            w.g = P;
            pq2 pq2Var = new pq2(this.m0, drawable);
            TL_wallet.nftItem nftitem3 = wallettransaction.nft;
            TLRPC.WebDocument webDocument2 = nftitem3.image_small;
            if (webDocument2 == null && (webDocument = nftitem3.image) != null) {
                webDocument2 = webDocument;
            }
            boolean z15 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
            if (z15) {
                xf0Var2.c();
                dcb dcbVar = new dcb(xf0Var2, wallettransaction.nft.gift, 40, 0.25f);
                dcbVar.N = cm.M(8.0f);
                xf0Var2.setImageDrawable(dcbVar);
            } else if (webDocument2 != null) {
                xf0Var2.m(qy5.p(vid.c(webDocument2)), "46_46", pq2Var, wallettransaction.nft);
            } else {
                xf0Var2.setImageDrawable(pq2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String j = z15 ? j88.j(nftitem4.gift) : nftitem4.name;
            TextView textView5 = this.g0;
            textView5.setText(j);
            textView5.setTypeface(this.n0 ? Typeface.DEFAULT : cm.o());
            Typeface o = this.n0 ? cm.o() : Typeface.DEFAULT;
            TextView textView6 = this.h0;
            textView6.setTypeface(o);
            if (this.n0) {
                textView6.setText(k88Var2.b());
            } else {
                textView6.setText(on6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742689 : wallettransaction.nft.isUsername() ? 2131742687 : (z15 || wallettransaction.nft.isGift()) ? 2131742691 : 2131742692, null));
            }
        } else {
            linearLayout.setVisibility(8);
            xf0Var2.c();
        }
        boolean z16 = (k88Var2 == null || wallettransaction.nft == null) ? false : true;
        this.o0 = z16;
        setDateBelowNft(z16);
        boolean z17 = k88Var2 == null ? wallettransaction.nft != null : k88Var2.d != 0;
        long j2 = wallettransaction.amount;
        Drawable drawable2 = this.H;
        Drawable drawable3 = this.I;
        TextView textView7 = this.y;
        if (j2 == 0 && (wallettransaction.key_change || z9)) {
            textView7.setVisibility(8);
        } else if (k88Var2 != null && k88Var2.a == 9) {
            textView7.setVisibility(8);
        } else if (z17) {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.k0) {
                textView7.setText(on6.M0(2131742602, null));
            } else {
                textView7.setText(on6.M0(2131742554, null));
            }
        } else {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.k0;
            long abs = Math.abs(k88Var2 != null ? k88Var2.e : wallettransaction.amount);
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
        fgd fgdVar = this.J;
        fgdVar.setVisibility(visibility);
        CharSequence text2 = textView7.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView8 = fgdVar.a;
        textView8.setText(text2);
        textView8.setCompoundDrawablesRelative(null, null, null, null);
        fgdVar.b.setImageDrawable(drawable2);
        fgdVar.f = this.W;
        fgdVar.a();
        b(z2, (this.V || this.W) ? 1.0f : 0.0f);
        this.i0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        stb stbVar = this.r;
        removeCallbacks(stbVar);
        if (this.n) {
            int k = ce5.c(this.a).k();
            this.x.setText(k > 0 ? on6.a0(null, null, 2131742467, ce5.a(k)) : on6.M0(2131742466, null));
            if (k <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(stbVar, 1000L);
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
        fgd fgdVar = this.J;
        fgdVar.f = false;
        fgdVar.a();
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
        paint.setColor(j6c.h0.getColor());
        paint.setAlpha(Math.round((1.0f - this.N) * j6c.h0.getAlpha()));
        canvas.drawRect(on6.a0 ? 0.0f : cm.M(71.0f), getHeight() - 1, getWidth() - (on6.a0 ? cm.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.o0;
        LinearLayout linearLayout = this.d0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            fgd fgdVar = this.J;
            if (fgdVar.getVisibility() == 0) {
                fgdVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(cm.M(8.0f) + fgdVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // c6c
    public final void updateColors() {
        int i = j6c.X5;
        f6c f6cVar = this.b;
        this.M.setColor(j6c.p1(this.N, j6c.u0(i, f6cVar)));
        this.h.setStroke(cm.M(2.0f), j6c.u0(i, f6cVar));
        int i2 = j6c.A6;
        this.s.setTextColor(j6c.u0(i2, f6cVar));
        this.w.setTextColor(j6c.u0(i2, f6cVar));
        int i3 = j6c.t6;
        this.x.setTextColor(j6c.u0(i3, f6cVar));
        int u0 = (!this.j0 || this.V) ? this.k0 ? j6c.u0(j6c.dk, f6cVar) : j6c.u0(i2, f6cVar) : j6c.u0(i3, f6cVar);
        this.J.a.setTextColor(u0);
        this.I.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        int u02 = j6c.u0(j6c.U6, f6cVar);
        LinearLayout linearLayout = this.d0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != u02) {
                shapeDrawable.getPaint().setColor(u02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(j6c.Y(cm.M(10.0f), u02));
        }
        this.g0.setTextColor(j6c.u0(i2, f6cVar));
        if (!this.n0) {
            i2 = i3;
        }
        this.h0.setTextColor(j6c.u0(i2, f6cVar));
    }
}
