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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class rac extends FrameLayout implements bwb {
    public final Drawable E;
    public final Drawable F;
    public final q3d G;
    public final Paint H;
    private final Path I;
    public final GradientDrawable J;
    public float K;
    public float L;
    public zxa M;
    public final r2d N;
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
    public final ewb b;
    public final lf0 b0;
    public final zc0 c;
    public Drawable c0;
    public final ImageView d;
    public final TextView d0;
    public final lf0 e;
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
    public final hub r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public rac(int i, ewb ewbVar, Context context) {
        super(context);
        this.c = new zc0((ewb) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new hub(this, (byte) 16);
        this.H = new Paint(1);
        this.I = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.J = gradientDrawable2;
        this.N = new r2d();
        this.a = i;
        this.b = ewbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, b1f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        lf0 lf0Var = new lf0(context);
        this.e = lf0Var;
        lf0Var.setRoundRadius(am.M(23.0f));
        addView(lf0Var, b1f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, b1f.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, b1f.d(-1, -1.0f, ru7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, b1f.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(am.q1("fonts/rmedium.ttf"));
        textView.setMaxWidth(am.M(120.0f));
        TextView m = zr8.m(linearLayout2, textView, b1f.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = zr8.m(linearLayout2, m, b1f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, b1f.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.a0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, b1f.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        lf0 lf0Var2 = new lf0(context);
        this.b0 = lf0Var2;
        lf0Var2.setRoundRadius(am.M(8.0f));
        linearLayout3.addView(lf0Var2, b1f.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, b1f.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        zr8.v(textView2, 1, 14.0f);
        TextView m3 = zr8.m(linearLayout4, textView2, b1f.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.e0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, b1f.t(-1, -2, 55, 0, 0, 0, 0));
        q3d q3dVar = new q3d(context);
        this.G = q3dVar;
        this.y = q3dVar.a;
        Drawable e = j10.e(context, R.drawable.wallet_gram_small);
        this.E = e;
        e.setBounds(0, 0, am.M(16.0f), am.M(16.0f));
        Drawable e2 = j10.e(context, R.drawable.wallet_nft);
        this.F = e2;
        e2.setBounds(0, 0, am.M(16.0f), am.M(16.0f));
        linearLayout.addView(q3dVar, b1f.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(am.M(16.0f));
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
                layoutParams2.topMargin = am.M(z ? 4.0f : -2.0f);
                layoutParams2.bottomMargin = am.M(z ? 2.0f : 8.0f);
                layoutParams.topMargin = am.M(2.0f);
                layoutParams.bottomMargin = am.M(10.0f);
            }
        }
    }

    private void setIconColor(br5 br5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new mac(br5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.K = f;
        this.J.setColor(jwb.r1(this.K, jwb.w0(jwb.d6, this.b)));
        c();
        setElevation(am.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.R) {
            f = 0.0f;
        }
        q3d q3dVar = this.G;
        q3dVar.d = f;
        if (f > 0.0f && q3dVar.c == null) {
            m0d m0dVar = new m0d(40, q3dVar.getContext(), true);
            q3dVar.c = m0dVar;
            m0dVar.setContinuousRotation(300.0f);
            q3dVar.addView(q3dVar.c, b1f.c(40.0f, 40));
        }
        m0d m0dVar2 = q3dVar.c;
        if (m0dVar2 != null && f == 0.0f) {
            m0dVar2.setPaused(true);
            q3dVar.removeView(q3dVar.c);
            q3dVar.c = null;
        }
        q3dVar.a();
        q3dVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(qac qacVar, String str) {
        int indexOf;
        String a = qacVar.a(str);
        Typeface typeface = izc.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new izc(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.d6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.a7));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        m0d pendingDiamond;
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
                        RectF a = c3d.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        r2d r2dVar = this.N;
                        r2dVar.getClass();
                        float f3 = am.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = r2dVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = r2dVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (r2dVar.e(0.5f, 1.4f) * (r2dVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = r2dVar.e(60.0f, 240.0f);
                            } else {
                                e = r2dVar.e(0.0f, 6.2831855f);
                                e2 = r2dVar.e(40.0f, 160.0f);
                            }
                            r2dVar.a(centerX, centerY, e, e2 * f3, r2dVar.e(2.2f, 6.5f) * f3, r2dVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.V = !this.U && this.R;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, f);
                    this.P = ofFloat;
                    ofFloat.setDuration(260L);
                    this.P.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.P.addUpdateListener(new pmb(this, (byte) 12));
                    this.P.addListener(new ocb(this, (byte) 16));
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
        setTranslationY(am.M(4.0f) * this.L);
        float f2 = this.L;
        q3d q3dVar = this.G;
        q3dVar.e = f2;
        q3dVar.a();
    }

    public final void d() {
        zxa zxaVar = this.M;
        if (zxaVar != null) {
            zxaVar.d();
            this.M = null;
        }
        this.L = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        m0d pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.V && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.V = false;
            this.U = true;
            RectF a = c3d.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        r2d r2dVar = this.N;
        r2dVar.c(canvas);
        if (r2dVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.K;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.O;
            int i = jwb.Di;
            ewb ewbVar = this.b;
            int w0 = jwb.w0(i, ewbVar);
            Paint paint = this.H;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(jwb.w0(jwb.d6, ewbVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(am.M(52.0f), am.M(51.0f), am.M(8.0f) * f, paint);
            paint.setColor(w0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(am.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(am.M(52.0f), am.M(51.0f), am.M(7.0f) * f, paint);
            e(canvas, (uptimeMillis % 1000) * 0.36f, am.M(4.6f) * f);
            e(canvas, ((uptimeMillis % 6000) * 0.06f) + 120.0f, am.M(3.2f) * f);
            float f3 = (uptimeMillis % 1600) / 1600.0f;
            float width = getWidth() * 0.5f;
            float i2 = kq1.i(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = i2 - f4;
            float f6 = i2 + f4;
            int i3 = 16777215 & w0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i3, w0, -7346433, i3}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(am.M(1.5f));
            canvas.drawRoundRect(am.M(1.0f), am.M(1.0f), getWidth() - am.M(1.0f), getHeight() - am.M(1.0f), am.M(16.0f), am.M(16.0f), paint);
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
        this.I.addCircle(am.M(52.0f), am.M(51.0f), am.M(10.0f) * this.K, Path.Direction.CW);
        canvas.clipPath(this.I, Region.Op.DIFFERENCE);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(am.M(52.0f), am.M(51.0f), (((float) Math.cos(radians)) * f2) + am.M(52.0f), (((float) Math.sin(radians)) * f2) + am.M(51.0f), this.H);
    }

    public final void f(boolean z) {
        this.T = z;
        q3d q3dVar = this.G;
        q3dVar.f = z;
        q3dVar.a();
        b(!z, (this.S || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public m0d getPendingDiamond() {
        return this.G.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, qac qacVar, boolean z) {
        r08 r08Var;
        TextView textView;
        r08 r08Var2;
        String str;
        int i;
        TLRPC.WebDocument webDocument;
        int i2 = pac.b;
        TL_wallet.walletTransaction wallettransaction2 = this.W;
        boolean z2 = wallettransaction2 != null && pac.j(wallettransaction2, wallettransaction);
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
        r08 c = r08.c(wallettransaction);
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
        lf0 lf0Var = this.e;
        TextView textView3 = this.s;
        if (z6) {
            lf0Var.setVisibility(8);
            setIconColor(br5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView3.setText(jh6.M0(2131742650, null));
            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? jh6.M0(2131742464, null) : qacVar.a(wallettransaction.peer.address));
            r08Var2 = c;
            textView = textView2;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            zc0 zc0Var = this.c;
            br5 br5Var = br5.n;
            br5 br5Var2 = br5.c;
            if (z7) {
                r08Var = c;
                TLRPC.User X1 = li7.s1(i3).X1(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (X1 != null) {
                    lf0Var.setVisibility(0);
                    zc0Var.q(X1);
                    lf0Var.g(X1, zc0Var);
                    textView3.setText(rjc.r(X1));
                } else {
                    lf0Var.setVisibility(8);
                    if (!this.h0) {
                        br5Var2 = br5Var;
                    }
                    setIconColor(br5Var2);
                    imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView3.setText(a(qacVar, wallettransaction.peer.address));
                }
                textView = textView2;
            } else {
                r08Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    textView = textView2;
                    TLRPC.Chat M0 = li7.s1(i3).M0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (M0 != null) {
                        lf0Var.setVisibility(0);
                        zc0Var.p(M0);
                        lf0Var.g(M0, zc0Var);
                        textView3.setText(M0.title);
                    } else {
                        lf0Var.setVisibility(8);
                        if (!this.h0) {
                            br5Var2 = br5Var;
                        }
                        setIconColor(br5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView3.setText(!isEmpty ? walletTransactionPeer2.domain : a(qacVar, walletTransactionPeer2.address));
                    }
                } else {
                    textView = textView2;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        lf0Var.setVisibility(8);
                        if (this.h0) {
                            br5Var2 = br5Var;
                        }
                        setIconColor(br5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView3.setText(jh6.M0(2131742476, null));
                    } else if (r08Var != null) {
                        lf0Var.setVisibility(8);
                        r08Var2 = r08Var;
                        if (r08Var2.c) {
                            br5Var2 = br5Var;
                        }
                        setIconColor(br5Var2);
                        imageView.setImageResource(r08Var2.b);
                        textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? jh6.M0(2131742612, null) : a(qacVar, wallettransaction.peer.address));
                    } else {
                        r08Var2 = r08Var;
                        if (walletTransactionPeer instanceof nac) {
                            lf0Var.setVisibility(8);
                            setIconColor(br5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? jh6.M0(2131742464, null) : a(qacVar, wallettransaction.peer.address));
                        } else {
                            int i4 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                lf0Var.setVisibility(8);
                                setIconColor(br5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView3.setText(jh6.M0(2131742474, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView3.setText(jh6.M0(2131742475, null));
                                }
                                textView.setText(z63.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionDeposit;
                                this.h0 = !z8;
                                lf0Var.setVisibility(8);
                                if (!z8) {
                                    br5Var2 = br5Var;
                                }
                                setIconColor(br5Var2);
                                if (!z8) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                textView3.setText(jh6.M0(2131742515, null));
                            } else {
                                lf0Var.setVisibility(8);
                                if (!this.h0) {
                                    br5Var2 = br5Var;
                                }
                                setIconColor(br5Var2);
                                if (this.h0) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView3.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? jh6.M0(2131742464, null) : a(qacVar, wallettransaction.peer.address));
                                } else {
                                    textView3.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            r08Var2 = r08Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView3.getText();
        Typeface typeface = izc.x;
        boolean z10 = (text instanceof Spanned) && ((izc[]) ((Spanned) text).getSpans(0, text.length(), izc.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView3.getText(), qacVar.a(str2)) && textView3.length() > 9;
        this.i0 = z11;
        textView3.setSingleLine(!z11);
        textView3.setEllipsize((this.i0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView3.setMaxWidth((this.i0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : am.M(120.0f));
        textView3.getLayoutParams().height = (this.i0 || z10) ? -2 : am.M(18.0f);
        textView3.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(jh6.M0(2131742691, null));
        } else if (r08Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof nac) {
                textView.setText(jh6.M0(2131749252, null));
            } else if (z9) {
                TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? jh6.M0(2131742545, null) : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? jh6.M0(2131742518, null) : jh6.M0(2131742502, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.h0) {
                        i = 2131742644;
                        str = null;
                    } else {
                        str = null;
                        i = 2131742643;
                    }
                    textView.setText(jh6.M0(i, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.h0;
                    if (nftitem != null) {
                        textView.setText(jh6.M0(z12 ? 2131742654 : 2131742606, null));
                    } else {
                        textView.setText(jh6.M0(z12 ? 2131742655 : 2131742607, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(r08Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && s85.c(i3).d(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView4 = this.x;
        if (z14) {
            textView4.setText(vic.a(textView4, jh6.M0(2131742564, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i5 = wallettransaction.date;
            textView4.setText(i5 == 0 ? "" : jh6.Q(i5));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        lf0 lf0Var2 = this.b0;
        LinearLayout linearLayout = this.a0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i6 = jwb.y6;
            ewb ewbVar = this.b;
            int w0 = jwb.w0(i6, ewbVar);
            Drawable drawable = this.c0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.c0 = drawable;
            }
            hxb.x(this, drawable, i6, ewbVar, PorterDuff.Mode.SRC_IN);
            this.j0 = jwb.b0(am.M(8.0f), jwb.r1(0.1f, w0));
            dxb K = hxb.K(0.1f, i6);
            xpb xpbVar = new xpb((byte) 23);
            xpb xpbVar2 = new xpb((byte) 24);
            int i7 = K.a;
            float f = K.d;
            ewb ewbVar2 = this.b;
            int P = hxb.P(i7, -1, 2, f, ewbVar2);
            xpbVar2.c(P, this);
            bxb w = hxb.w(100, this);
            w.c(i7, -1, 2, f, ewbVar2);
            w.n = xpbVar;
            w.o = xpbVar2;
            w.m = false;
            w.g = P;
            zo2 zo2Var = new zo2(this.j0, drawable);
            TL_wallet.nftItem nftitem3 = wallettransaction.nft;
            TLRPC.WebDocument webDocument2 = nftitem3.image_small;
            if (webDocument2 == null && (webDocument = nftitem3.image) != null) {
                webDocument2 = webDocument;
            }
            boolean z15 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
            if (z15) {
                lf0Var2.c();
                q2b q2bVar = new q2b(lf0Var2, wallettransaction.nft.gift, 40, 0.25f);
                q2bVar.K = am.M(8.0f);
                lf0Var2.setImageDrawable(q2bVar);
            } else if (webDocument2 != null) {
                lf0Var2.n(vs5.p(g6d.c(webDocument2)), "46_46", zo2Var, wallettransaction.nft);
            } else {
                lf0Var2.setImageDrawable(zo2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String j = z15 ? q08.j(nftitem4.gift) : nftitem4.name;
            TextView textView5 = this.d0;
            textView5.setText(j);
            textView5.setTypeface(this.k0 ? Typeface.DEFAULT : am.o());
            Typeface o = this.k0 ? am.o() : Typeface.DEFAULT;
            TextView textView6 = this.e0;
            textView6.setTypeface(o);
            if (this.k0) {
                textView6.setText(r08Var2.b());
            } else {
                textView6.setText(jh6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742743 : wallettransaction.nft.isUsername() ? 2131742741 : (z15 || wallettransaction.nft.isGift()) ? 2131742745 : 2131742746, null));
            }
        } else {
            linearLayout.setVisibility(8);
            lf0Var2.c();
        }
        boolean z16 = (r08Var2 == null || wallettransaction.nft == null) ? false : true;
        this.l0 = z16;
        setDateBelowNft(z16);
        boolean z17 = r08Var2 == null ? wallettransaction.nft != null : r08Var2.d != 0;
        long j2 = wallettransaction.amount;
        Drawable drawable2 = this.E;
        Drawable drawable3 = this.F;
        TextView textView7 = this.y;
        if (j2 == 0 && (wallettransaction.key_change || z9)) {
            textView7.setVisibility(8);
        } else if (r08Var2 != null && r08Var2.a == 9) {
            textView7.setVisibility(8);
        } else if (z17) {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.h0) {
                textView7.setText(jh6.M0(2131742656, null));
            } else {
                textView7.setText(jh6.M0(2131742608, null));
            }
        } else {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.h0;
            long abs = Math.abs(r08Var2 != null ? r08Var2.e : wallettransaction.amount);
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
        q3d q3dVar = this.G;
        q3dVar.setVisibility(visibility);
        CharSequence text2 = textView7.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView8 = q3dVar.a;
        textView8.setText(text2);
        textView8.setCompoundDrawablesRelative(null, null, null, null);
        q3dVar.b.setImageDrawable(drawable2);
        q3dVar.f = this.T;
        q3dVar.a();
        b(z2, (this.S || this.T) ? 1.0f : 0.0f);
        this.f0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        hub hubVar = this.r;
        removeCallbacks(hubVar);
        if (this.n) {
            int k = s85.c(this.a).k();
            this.x.setText(k > 0 ? jh6.a0(null, null, 2131742522, s85.a(k)) : jh6.M0(2131742521, null));
            if (k <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(hubVar, 1000L);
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
        q3d q3dVar = this.G;
        q3dVar.f = false;
        q3dVar.a();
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
        paint.setColor(jwb.j0.getColor());
        paint.setAlpha(Math.round((1.0f - this.K) * jwb.j0.getAlpha()));
        canvas.drawRect(jh6.a0 ? 0.0f : am.M(71.0f), getHeight() - 1, getWidth() - (jh6.a0 ? am.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.l0;
        LinearLayout linearLayout = this.a0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            q3d q3dVar = this.G;
            if (q3dVar.getVisibility() == 0) {
                q3dVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(am.M(8.0f) + q3dVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // bwb
    public final void updateColors() {
        int i = jwb.d6;
        ewb ewbVar = this.b;
        this.J.setColor(jwb.r1(this.K, jwb.w0(i, ewbVar)));
        this.h.setStroke(am.M(2.0f), jwb.w0(i, ewbVar));
        int i2 = jwb.G6;
        this.s.setTextColor(jwb.w0(i2, ewbVar));
        this.w.setTextColor(jwb.w0(i2, ewbVar));
        int i3 = jwb.z6;
        this.x.setTextColor(jwb.w0(i3, ewbVar));
        int w0 = (!this.g0 || this.S) ? this.h0 ? jwb.w0(jwb.jk, ewbVar) : jwb.w0(i2, ewbVar) : jwb.w0(i3, ewbVar);
        this.G.a.setTextColor(w0);
        this.F.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        int w02 = jwb.w0(jwb.a7, ewbVar);
        LinearLayout linearLayout = this.a0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != w02) {
                shapeDrawable.getPaint().setColor(w02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(jwb.b0(am.M(10.0f), w02));
        }
        this.d0.setTextColor(jwb.w0(i2, ewbVar));
        if (!this.k0) {
            i2 = i3;
        }
        this.e0.setTextColor(jwb.w0(i2, ewbVar));
    }
}
