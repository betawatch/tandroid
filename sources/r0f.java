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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class r0f extends FrameLayout implements rle {
    public final Drawable H;
    public final Drawable I;
    public final gwf J;
    public final Paint K;
    private final Path L;
    public final GradientDrawable M;
    public float N;
    public float O;
    public sza P;
    public final ivf Q;
    public long R;
    public ValueAnimator S;
    public float T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final ule b;
    public boolean b0;
    public final sd0 c;
    public TL_wallet.walletTransaction c0;
    public final ImageView d;
    public final LinearLayout d0;
    public final cg0 e;
    public final cg0 e0;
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
    public final axe r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public r0f(int i, ule uleVar, Context context) {
        super(context);
        this.c = new sd0((ule) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new axe(this, (byte) 3);
        this.K = new Paint(1);
        this.L = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.M = gradientDrawable2;
        this.Q = new ivf();
        this.a = i;
        this.b = uleVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, euh.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        cg0Var.setRoundRadius(nm.M(23.0f));
        addView(cg0Var, euh.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, euh.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, euh.d(-1, -1.0f, ex7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, euh.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(nm.r1("fonts/rmedium.ttf"));
        textView.setMaxWidth(nm.M(120.0f));
        TextView l = y69.l(linearLayout2, textView, euh.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = l;
        l.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        l.setEllipsize(truncateAt);
        l.setIncludeFontPadding(false);
        l.setGravity(16);
        l.setTextSize(1, 13.0f);
        TextView l2 = y69.l(linearLayout2, l, euh.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = l2;
        l2.setSingleLine(true);
        l2.setEllipsize(truncateAt);
        l2.setIncludeFontPadding(false);
        l2.setGravity(16);
        l2.setTextSize(1, 13.0f);
        linearLayout2.addView(l2, euh.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.d0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, euh.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        cg0 cg0Var2 = new cg0(context);
        this.e0 = cg0Var2;
        cg0Var2.setRoundRadius(nm.M(8.0f));
        linearLayout3.addView(cg0Var2, euh.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, euh.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        nu8.w(textView2, 1, 14.0f);
        TextView l3 = y69.l(linearLayout4, textView2, euh.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.h0 = l3;
        l3.setTextSize(1, 14.0f);
        linearLayout4.addView(l3, euh.t(-1, -2, 55, 0, 0, 0, 0));
        gwf gwfVar = new gwf(context);
        this.J = gwfVar;
        this.y = gwfVar.a;
        Drawable e = h50.e(context, R.drawable.wallet_gram_small);
        this.H = e;
        e.setBounds(0, 0, nm.M(16.0f), nm.M(16.0f));
        Drawable e2 = h50.e(context, R.drawable.wallet_nft);
        this.I = e2;
        e2.setBounds(0, 0, nm.M(16.0f), nm.M(16.0f));
        linearLayout.addView(gwfVar, euh.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(nm.M(16.0f));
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
                layoutParams2.topMargin = nm.M(z ? 4.0f : -2.0f);
                layoutParams2.bottomMargin = nm.M(z ? 2.0f : 8.0f);
                layoutParams.topMargin = nm.M(2.0f);
                layoutParams.bottomMargin = nm.M(10.0f);
            }
        }
    }

    private void setIconColor(es5 es5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new m0f(es5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.N = f;
        this.M.setColor(yle.q1(this.N, yle.u0(yle.X5, this.b)));
        c();
        setElevation(nm.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.U) {
            f = 0.0f;
        }
        gwf gwfVar = this.J;
        gwfVar.d = f;
        if (f > 0.0f && gwfVar.c == null) {
            btf btfVar = new btf(40, gwfVar.getContext(), true);
            gwfVar.c = btfVar;
            btfVar.setContinuousRotation(300.0f);
            gwfVar.addView(gwfVar.c, euh.c(40.0f, 40));
        }
        btf btfVar2 = gwfVar.c;
        if (btfVar2 != null && f == 0.0f) {
            btfVar2.setPaused(true);
            gwfVar.removeView(gwfVar.c);
            gwfVar.c = null;
        }
        gwfVar.a();
        gwfVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(q0f q0fVar, String str) {
        int indexOf;
        String a = q0fVar.a(str);
        Typeface typeface = xrf.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new xrf(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.X5));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.U6));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        btf pendingDiamond;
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
                        RectF a = tvf.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        ivf ivfVar = this.Q;
                        ivfVar.getClass();
                        float f3 = nm.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = ivfVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = ivfVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (ivfVar.e(0.5f, 1.4f) * (ivfVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = ivfVar.e(60.0f, 240.0f);
                            } else {
                                e = ivfVar.e(0.0f, 6.2831855f);
                                e2 = ivfVar.e(40.0f, 160.0f);
                            }
                            ivfVar.a(centerX, centerY, e, e2 * f3, ivfVar.e(2.2f, 6.5f) * f3, ivfVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.b0 = !this.a0 && this.U;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, f);
                    this.S = ofFloat;
                    ofFloat.setDuration(260L);
                    this.S.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.S.addUpdateListener(new jib(this, (byte) 17));
                    this.S.addListener(new eza(this, (byte) 22));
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
        setTranslationY(nm.M(4.0f) * this.O);
        float f2 = this.O;
        gwf gwfVar = this.J;
        gwfVar.e = f2;
        gwfVar.a();
    }

    public final void d() {
        sza szaVar = this.P;
        if (szaVar != null) {
            szaVar.d();
            this.P = null;
        }
        this.O = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        btf pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.b0 && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.b0 = false;
            this.a0 = true;
            RectF a = tvf.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.b0(a.centerX(), a.centerY(), 1.5f);
        }
        ivf ivfVar = this.Q;
        ivfVar.c(canvas);
        if (ivfVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.N;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.R;
            int i = yle.xi;
            ule uleVar = this.b;
            int u0 = yle.u0(i, uleVar);
            Paint paint = this.K;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(yle.u0(yle.X5, uleVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(nm.M(52.0f), nm.M(51.0f), nm.M(8.0f) * f, paint);
            paint.setColor(u0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(nm.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(nm.M(52.0f), nm.M(51.0f), nm.M(7.0f) * f, paint);
            e(canvas, (uptimeMillis % 1000) * 0.36f, nm.M(4.6f) * f);
            e(canvas, ((uptimeMillis % 6000) * 0.06f) + 120.0f, nm.M(3.2f) * f);
            float f3 = (uptimeMillis % 1600) / 1600.0f;
            float width = getWidth() * 0.5f;
            float g = oq1.g(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = g - f4;
            float f6 = g + f4;
            int i2 = 16777215 & u0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, u0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(nm.M(1.5f));
            canvas.drawRoundRect(nm.M(1.0f), nm.M(1.0f), getWidth() - nm.M(1.0f), getHeight() - nm.M(1.0f), nm.M(16.0f), nm.M(16.0f), paint);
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
        this.L.addCircle(nm.M(52.0f), nm.M(51.0f), nm.M(10.0f) * this.N, Path.Direction.CW);
        canvas.clipPath(this.L, Region.Op.DIFFERENCE);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(nm.M(52.0f), nm.M(51.0f), (((float) Math.cos(radians)) * f2) + nm.M(52.0f), (((float) Math.sin(radians)) * f2) + nm.M(51.0f), this.K);
    }

    public final void f(boolean z) {
        this.W = z;
        gwf gwfVar = this.J;
        gwfVar.f = z;
        gwfVar.a();
        b(!z, (this.V || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public btf getPendingDiamond() {
        return this.J.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, q0f q0fVar, boolean z) {
        w38 w38Var;
        int i;
        w38 w38Var2;
        String str;
        int i2;
        z4d z4dVar;
        int i3 = p0f.b;
        TL_wallet.walletTransaction wallettransaction2 = this.c0;
        boolean z2 = wallettransaction2 != null && p0f.j(wallettransaction2, wallettransaction);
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
        w38 c = w38.c(wallettransaction);
        if (c != null) {
            boolean z5 = (r9 = c.d) != 0 ? false : false;
            this.k0 = z5;
            this.U = false;
        }
        this.n0 = (c == null || wallettransaction.failed) ? false : true;
        TextView textView = this.w;
        textView.setVisibility(0);
        boolean z6 = wallettransaction.key_change;
        t4d t4dVar = t4d.a;
        int i4 = this.a;
        ImageView imageView = this.d;
        cg0 cg0Var = this.e;
        TextView textView2 = this.s;
        if (z6) {
            cg0Var.setVisibility(8);
            setIconColor(es5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView2.setText(fj6.M0(2131742488, null));
            textView.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? fj6.M0(2131742298, null) : q0fVar.a(wallettransaction.peer.address));
            w38Var2 = c;
            i = i4;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            sd0 sd0Var = this.c;
            es5 es5Var = es5.n;
            es5 es5Var2 = es5.c;
            if (z7) {
                w38Var = c;
                k2d b2 = mk7.w1(i4).b2(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (b2 != null) {
                    cg0Var.setVisibility(0);
                    sd0Var.p(b2);
                    cg0Var.g(b2, sd0Var);
                    textView2.setText(faf.r(b2));
                } else {
                    cg0Var.setVisibility(8);
                    if (!this.k0) {
                        es5Var2 = es5Var;
                    }
                    setIconColor(es5Var2);
                    imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView2.setText(a(q0fVar, wallettransaction.peer.address));
                }
                i = i4;
            } else {
                w38Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    i = i4;
                    bxb O0 = mk7.w1(i4).O0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (O0 != null) {
                        cg0Var.setVisibility(0);
                        sd0Var.o(O0);
                        cg0Var.g(O0, sd0Var);
                        textView2.setText(O0.title);
                    } else {
                        cg0Var.setVisibility(8);
                        if (!this.k0) {
                            es5Var2 = es5Var;
                        }
                        setIconColor(es5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView2.setText(!isEmpty ? walletTransactionPeer2.domain : a(q0fVar, walletTransactionPeer2.address));
                    }
                } else {
                    i = i4;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        cg0Var.setVisibility(8);
                        if (this.k0) {
                            es5Var2 = es5Var;
                        }
                        setIconColor(es5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView2.setText(fj6.M0(2131742310, null));
                    } else if (w38Var != null) {
                        cg0Var.setVisibility(8);
                        w38Var2 = w38Var;
                        if (w38Var2.c) {
                            es5Var2 = es5Var;
                        }
                        setIconColor(es5Var2);
                        imageView.setImageResource(w38Var2.b);
                        textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? fj6.M0(2131742450, null) : a(q0fVar, wallettransaction.peer.address));
                    } else {
                        w38Var2 = w38Var;
                        if (walletTransactionPeer instanceof n0f) {
                            cg0Var.setVisibility(8);
                            setIconColor(es5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? fj6.M0(2131742298, null) : a(q0fVar, wallettransaction.peer.address));
                        } else {
                            int i5 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                cg0Var.setVisibility(8);
                                setIconColor(es5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView2.setText(fj6.M0(2131742308, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView2.setText(fj6.M0(2131742309, null));
                                }
                                textView.setText(q63.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action == t4dVar;
                                this.k0 = !z8;
                                cg0Var.setVisibility(8);
                                if (!z8) {
                                    es5Var2 = es5Var;
                                }
                                setIconColor(es5Var2);
                                if (!z8) {
                                    i5 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i5);
                                textView2.setText(fj6.M0(2131742349, null));
                            } else {
                                cg0Var.setVisibility(8);
                                if (!this.k0) {
                                    es5Var2 = es5Var;
                                }
                                setIconColor(es5Var2);
                                if (this.k0) {
                                    i5 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i5);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView2.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? fj6.M0(2131742298, null) : a(q0fVar, wallettransaction.peer.address));
                                } else {
                                    textView2.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            w38Var2 = w38Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView2.getText();
        Typeface typeface = xrf.x;
        boolean z10 = (text instanceof Spanned) && ((xrf[]) ((Spanned) text).getSpans(0, text.length(), xrf.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView2.getText(), q0fVar.a(str2)) && textView2.length() > 9;
        this.l0 = z11;
        textView2.setSingleLine(!z11);
        textView2.setEllipsize((this.l0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView2.setMaxWidth((this.l0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : nm.M(120.0f));
        textView2.getLayoutParams().height = (this.l0 || z10) ? -2 : nm.M(18.0f);
        textView2.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(fj6.M0(2131742529, null));
        } else if (w38Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof n0f) {
                textView.setText(fj6.M0(2131749164, null));
            } else if (z9) {
                t4d t4dVar2 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(t4dVar2 == t4dVar ? fj6.M0(2131742382, null) : t4dVar2 == t4d.c ? fj6.M0(2131742352, null) : fj6.M0(2131742336, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.k0) {
                        i2 = 2131742482;
                        str = null;
                    } else {
                        str = null;
                        i2 = 2131742481;
                    }
                    textView.setText(fj6.M0(i2, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.k0;
                    if (nftitem != null) {
                        textView.setText(fj6.M0(z12 ? 2131742492 : 2131742444, null));
                    } else {
                        textView.setText(fj6.M0(z12 ? 2131742493 : 2131742445, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(w38Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && bb5.e(i).g(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView3 = this.x;
        if (z14) {
            textView3.setText(m9f.a(textView3, fj6.M0(2131742401, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i6 = wallettransaction.date;
            textView3.setText(i6 == 0 ? "" : fj6.Q(i6));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        cg0 cg0Var2 = this.e0;
        LinearLayout linearLayout = this.d0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i7 = yle.s6;
            ule uleVar = this.b;
            int u0 = yle.u0(i7, uleVar);
            Drawable drawable = this.f0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.f0 = drawable;
            }
            ane.x(this, drawable, i7, uleVar, PorterDuff.Mode.SRC_IN);
            this.m0 = yle.Z(nm.M(8.0f), yle.q1(0.1f, u0));
            wme K = ane.K(0.1f, i7);
            cze czeVar = new cze((byte) 2);
            cze czeVar2 = new cze((byte) 3);
            int i8 = K.a;
            float f = K.d;
            ule uleVar2 = this.b;
            int P = ane.P(i8, -1, 2, f, uleVar2);
            czeVar2.a(P, this);
            ume w = ane.w(100, this);
            w.c(i8, -1, 2, f, uleVar2);
            w.n = czeVar;
            w.o = czeVar2;
            w.m = false;
            w.g = P;
            wo2 wo2Var = new wo2(this.m0, drawable);
            TL_wallet.nftItem nftitem3 = wallettransaction.nft;
            z4d z4dVar2 = nftitem3.image_small;
            if (z4dVar2 == null && (z4dVar = nftitem3.image) != null) {
                z4dVar2 = z4dVar;
            }
            boolean z15 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
            if (z15) {
                cg0Var2.c();
                j4b j4bVar = new j4b(cg0Var2, wallettransaction.nft.gift, 40, 0.25f);
                j4bVar.N = nm.M(8.0f);
                cg0Var2.setImageDrawable(j4bVar);
            } else if (z4dVar2 != null) {
                cg0Var2.m(au5.p(wyf.c(z4dVar2)), "46_46", wo2Var, wallettransaction.nft);
            } else {
                cg0Var2.setImageDrawable(wo2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String j = z15 ? v38.j(nftitem4.gift) : nftitem4.name;
            TextView textView4 = this.g0;
            textView4.setText(j);
            textView4.setTypeface(this.n0 ? Typeface.DEFAULT : nm.o());
            Typeface o = this.n0 ? nm.o() : Typeface.DEFAULT;
            TextView textView5 = this.h0;
            textView5.setTypeface(o);
            if (this.n0) {
                textView5.setText(w38Var2.b());
            } else {
                textView5.setText(fj6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742581 : wallettransaction.nft.isUsername() ? 2131742579 : (z15 || wallettransaction.nft.isGift()) ? 2131742583 : 2131742584, null));
            }
        } else {
            linearLayout.setVisibility(8);
            cg0Var2.c();
        }
        boolean z16 = (w38Var2 == null || wallettransaction.nft == null) ? false : true;
        this.o0 = z16;
        setDateBelowNft(z16);
        boolean z17 = w38Var2 == null ? wallettransaction.nft != null : w38Var2.d != 0;
        long j2 = wallettransaction.amount;
        Drawable drawable2 = this.H;
        Drawable drawable3 = this.I;
        TextView textView6 = this.y;
        if (j2 == 0 && (wallettransaction.key_change || z9)) {
            textView6.setVisibility(8);
        } else if (w38Var2 != null && w38Var2.a == 9) {
            textView6.setVisibility(8);
        } else if (z17) {
            textView6.setVisibility(0);
            textView6.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.k0) {
                textView6.setText(fj6.M0(2131742494, null));
            } else {
                textView6.setText(fj6.M0(2131742446, null));
            }
        } else {
            textView6.setVisibility(0);
            textView6.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.k0;
            long abs = Math.abs(w38Var2 != null ? w38Var2.e : wallettransaction.amount);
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
        gwf gwfVar = this.J;
        gwfVar.setVisibility(visibility);
        CharSequence text2 = textView6.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView7 = gwfVar.a;
        textView7.setText(text2);
        textView7.setCompoundDrawablesRelative(null, null, null, null);
        gwfVar.b.setImageDrawable(drawable2);
        gwfVar.f = this.W;
        gwfVar.a();
        b(z2, (this.V || this.W) ? 1.0f : 0.0f);
        this.i0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        axe axeVar = this.r;
        removeCallbacks(axeVar);
        if (this.n) {
            int o = bb5.e(this.a).o();
            this.x.setText(o > 0 ? fj6.a0(null, null, 2131742359, bb5.c(o)) : fj6.M0(2131742358, null));
            if (o <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(axeVar, 1000L);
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
        gwf gwfVar = this.J;
        gwfVar.f = false;
        gwfVar.a();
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
        paint.setColor(yle.h0.getColor());
        paint.setAlpha(Math.round((1.0f - this.N) * yle.h0.getAlpha()));
        canvas.drawRect(fj6.a0 ? 0.0f : nm.M(71.0f), getHeight() - 1, getWidth() - (fj6.a0 ? nm.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.o0;
        LinearLayout linearLayout = this.d0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            gwf gwfVar = this.J;
            if (gwfVar.getVisibility() == 0) {
                gwfVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(nm.M(8.0f) + gwfVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // rle
    public final void updateColors() {
        int i = yle.X5;
        ule uleVar = this.b;
        this.M.setColor(yle.q1(this.N, yle.u0(i, uleVar)));
        this.h.setStroke(nm.M(2.0f), yle.u0(i, uleVar));
        int i2 = yle.A6;
        this.s.setTextColor(yle.u0(i2, uleVar));
        this.w.setTextColor(yle.u0(i2, uleVar));
        int i3 = yle.t6;
        this.x.setTextColor(yle.u0(i3, uleVar));
        int u0 = (!this.j0 || this.V) ? this.k0 ? yle.u0(yle.dk, uleVar) : yle.u0(i2, uleVar) : yle.u0(i3, uleVar);
        this.J.a.setTextColor(u0);
        this.I.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        int u02 = yle.u0(yle.U6, uleVar);
        LinearLayout linearLayout = this.d0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != u02) {
                shapeDrawable.getPaint().setColor(u02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(yle.Z(nm.M(10.0f), u02));
        }
        this.g0.setTextColor(yle.u0(i2, uleVar));
        if (!this.n0) {
            i2 = i3;
        }
        this.h0.setTextColor(yle.u0(i2, uleVar));
    }
}
