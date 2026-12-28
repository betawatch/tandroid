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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class oxe extends FrameLayout implements tie {
    public final Drawable H;
    public final Drawable I;
    public final msf J;
    public final Paint K;
    private final Path L;
    public final GradientDrawable M;
    public float N;
    public float O;
    public xxa P;
    public final prf Q;
    public long R;
    public ValueAnimator S;
    public float T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final wie b;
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
    public final dwe r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public oxe(int i, wie wieVar, Context context) {
        super(context);
        this.c = new sd0((wie) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new dwe(this, (byte) 1);
        this.K = new Paint(1);
        this.L = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.M = gradientDrawable2;
        this.Q = new prf();
        this.a = i;
        this.b = wieVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, nqh.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        cg0Var.setRoundRadius(nm.M(23.0f));
        addView(cg0Var, nqh.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, nqh.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, nqh.d(-1, -1.0f, yv7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, nqh.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(nm.r1("fonts/rmedium.ttf"));
        textView.setMaxWidth(nm.M(120.0f));
        TextView l = g59.l(linearLayout2, textView, nqh.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = l;
        l.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        l.setEllipsize(truncateAt);
        l.setIncludeFontPadding(false);
        l.setGravity(16);
        l.setTextSize(1, 13.0f);
        TextView l2 = g59.l(linearLayout2, l, nqh.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = l2;
        l2.setSingleLine(true);
        l2.setEllipsize(truncateAt);
        l2.setIncludeFontPadding(false);
        l2.setGravity(16);
        l2.setTextSize(1, 13.0f);
        linearLayout2.addView(l2, nqh.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.d0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, nqh.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        cg0 cg0Var2 = new cg0(context);
        this.e0 = cg0Var2;
        cg0Var2.setRoundRadius(nm.M(8.0f));
        linearLayout3.addView(cg0Var2, nqh.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, nqh.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        vs8.w(textView2, 1, 14.0f);
        TextView l3 = g59.l(linearLayout4, textView2, nqh.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.h0 = l3;
        l3.setTextSize(1, 14.0f);
        linearLayout4.addView(l3, nqh.t(-1, -2, 55, 0, 0, 0, 0));
        msf msfVar = new msf(context);
        this.J = msfVar;
        this.y = msfVar.a;
        Drawable e = h50.e(context, R.drawable.wallet_gram_small);
        this.H = e;
        e.setBounds(0, 0, nm.M(16.0f), nm.M(16.0f));
        Drawable e2 = h50.e(context, R.drawable.wallet_nft);
        this.I = e2;
        e2.setBounds(0, 0, nm.M(16.0f), nm.M(16.0f));
        linearLayout.addView(msfVar, nqh.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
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

    private void setIconColor(cs5 cs5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new jxe(cs5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.N = f;
        this.M.setColor(aje.q1(this.N, aje.u0(aje.X5, this.b)));
        c();
        setElevation(nm.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.U) {
            f = 0.0f;
        }
        msf msfVar = this.J;
        msfVar.d = f;
        if (f > 0.0f && msfVar.c == null) {
            hpf hpfVar = new hpf(40, msfVar.getContext(), true);
            msfVar.c = hpfVar;
            hpfVar.setContinuousRotation(300.0f);
            msfVar.addView(msfVar.c, nqh.c(40.0f, 40));
        }
        hpf hpfVar2 = msfVar.c;
        if (hpfVar2 != null && f == 0.0f) {
            hpfVar2.setPaused(true);
            msfVar.removeView(msfVar.c);
            msfVar.c = null;
        }
        msfVar.a();
        msfVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(nxe nxeVar, String str) {
        int indexOf;
        String a = nxeVar.a(str);
        Typeface typeface = dof.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new dof(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.X5));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.U6));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        hpf pendingDiamond;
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
                        RectF a = asf.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        prf prfVar = this.Q;
                        prfVar.getClass();
                        float f3 = nm.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = prfVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = prfVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (prfVar.e(0.5f, 1.4f) * (prfVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = prfVar.e(60.0f, 240.0f);
                            } else {
                                e = prfVar.e(0.0f, 6.2831855f);
                                e2 = prfVar.e(40.0f, 160.0f);
                            }
                            prfVar.a(centerX, centerY, e, e2 * f3, prfVar.e(2.2f, 6.5f) * f3, prfVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.b0 = !this.a0 && this.U;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, f);
                    this.S = ofFloat;
                    ofFloat.setDuration(260L);
                    this.S.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.S.addUpdateListener(new ogb(this, (byte) 17));
                    this.S.addListener(new jxa(this, (byte) 22));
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
        msf msfVar = this.J;
        msfVar.e = f2;
        msfVar.a();
    }

    public final void d() {
        xxa xxaVar = this.P;
        if (xxaVar != null) {
            xxaVar.d();
            this.P = null;
        }
        this.O = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hpf pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.b0 && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.b0 = false;
            this.a0 = true;
            RectF a = asf.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.b0(a.centerX(), a.centerY(), 1.5f);
        }
        prf prfVar = this.Q;
        prfVar.c(canvas);
        if (prfVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.N;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.R;
            int i = aje.xi;
            wie wieVar = this.b;
            int u0 = aje.u0(i, wieVar);
            Paint paint = this.K;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(aje.u0(aje.X5, wieVar));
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
            float g = mq1.g(width, 2.0f, getWidth(), f3, -width);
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
        msf msfVar = this.J;
        msfVar.f = z;
        msfVar.a();
        b(!z, (this.V || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public hpf getPendingDiamond() {
        return this.J.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, nxe nxeVar, boolean z) {
        e28 e28Var;
        int i;
        e28 e28Var2;
        String str;
        int i2;
        f2d f2dVar;
        int i3 = mxe.b;
        TL_wallet.walletTransaction wallettransaction2 = this.c0;
        boolean z2 = wallettransaction2 != null && mxe.j(wallettransaction2, wallettransaction);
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
        e28 c = e28.c(wallettransaction);
        if (c != null) {
            boolean z5 = (r9 = c.d) != 0 ? false : false;
            this.k0 = z5;
            this.U = false;
        }
        this.n0 = (c == null || wallettransaction.failed) ? false : true;
        TextView textView = this.w;
        textView.setVisibility(0);
        boolean z6 = wallettransaction.key_change;
        z1d z1dVar = z1d.a;
        int i4 = this.a;
        ImageView imageView = this.d;
        cg0 cg0Var = this.e;
        TextView textView2 = this.s;
        if (z6) {
            cg0Var.setVisibility(8);
            setIconColor(cs5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView2.setText(ki6.M0(2131742523, null));
            textView.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? ki6.M0(2131742333, null) : nxeVar.a(wallettransaction.peer.address));
            e28Var2 = c;
            i = i4;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            sd0 sd0Var = this.c;
            cs5 cs5Var = cs5.n;
            cs5 cs5Var2 = cs5.c;
            if (z7) {
                e28Var = c;
                qzc b2 = gj7.w1(i4).b2(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (b2 != null) {
                    cg0Var.setVisibility(0);
                    sd0Var.p(b2);
                    cg0Var.g(b2, sd0Var);
                    textView2.setText(n6f.r(b2));
                } else {
                    cg0Var.setVisibility(8);
                    if (!this.k0) {
                        cs5Var2 = cs5Var;
                    }
                    setIconColor(cs5Var2);
                    imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView2.setText(a(nxeVar, wallettransaction.peer.address));
                }
                i = i4;
            } else {
                e28Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    i = i4;
                    tub O0 = gj7.w1(i4).O0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (O0 != null) {
                        cg0Var.setVisibility(0);
                        sd0Var.o(O0);
                        cg0Var.g(O0, sd0Var);
                        textView2.setText(O0.title);
                    } else {
                        cg0Var.setVisibility(8);
                        if (!this.k0) {
                            cs5Var2 = cs5Var;
                        }
                        setIconColor(cs5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView2.setText(!isEmpty ? walletTransactionPeer2.domain : a(nxeVar, walletTransactionPeer2.address));
                    }
                } else {
                    i = i4;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        cg0Var.setVisibility(8);
                        if (this.k0) {
                            cs5Var2 = cs5Var;
                        }
                        setIconColor(cs5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView2.setText(ki6.M0(2131742345, null));
                    } else if (e28Var != null) {
                        cg0Var.setVisibility(8);
                        e28Var2 = e28Var;
                        if (e28Var2.c) {
                            cs5Var2 = cs5Var;
                        }
                        setIconColor(cs5Var2);
                        imageView.setImageResource(e28Var2.b);
                        textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? ki6.M0(2131742485, null) : a(nxeVar, wallettransaction.peer.address));
                    } else {
                        e28Var2 = e28Var;
                        if (walletTransactionPeer instanceof kxe) {
                            cg0Var.setVisibility(8);
                            setIconColor(cs5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? ki6.M0(2131742333, null) : a(nxeVar, wallettransaction.peer.address));
                        } else {
                            int i5 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                cg0Var.setVisibility(8);
                                setIconColor(cs5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView2.setText(ki6.M0(2131742343, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView2.setText(ki6.M0(2131742344, null));
                                }
                                textView.setText(p63.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action == z1dVar;
                                this.k0 = !z8;
                                cg0Var.setVisibility(8);
                                if (!z8) {
                                    cs5Var2 = cs5Var;
                                }
                                setIconColor(cs5Var2);
                                if (!z8) {
                                    i5 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i5);
                                textView2.setText(ki6.M0(2131742384, null));
                            } else {
                                cg0Var.setVisibility(8);
                                if (!this.k0) {
                                    cs5Var2 = cs5Var;
                                }
                                setIconColor(cs5Var2);
                                if (this.k0) {
                                    i5 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i5);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView2.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? ki6.M0(2131742333, null) : a(nxeVar, wallettransaction.peer.address));
                                } else {
                                    textView2.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            e28Var2 = e28Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView2.getText();
        Typeface typeface = dof.x;
        boolean z10 = (text instanceof Spanned) && ((dof[]) ((Spanned) text).getSpans(0, text.length(), dof.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView2.getText(), nxeVar.a(str2)) && textView2.length() > 9;
        this.l0 = z11;
        textView2.setSingleLine(!z11);
        textView2.setEllipsize((this.l0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView2.setMaxWidth((this.l0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : nm.M(120.0f));
        textView2.getLayoutParams().height = (this.l0 || z10) ? -2 : nm.M(18.0f);
        textView2.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(ki6.M0(2131742564, null));
        } else if (e28Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof kxe) {
                textView.setText(ki6.M0(2131749164, null));
            } else if (z9) {
                z1d z1dVar2 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(z1dVar2 == z1dVar ? ki6.M0(2131742417, null) : z1dVar2 == z1d.c ? ki6.M0(2131742387, null) : ki6.M0(2131742371, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.k0) {
                        i2 = 2131742517;
                        str = null;
                    } else {
                        str = null;
                        i2 = 2131742516;
                    }
                    textView.setText(ki6.M0(i2, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.k0;
                    if (nftitem != null) {
                        textView.setText(ki6.M0(z12 ? 2131742527 : 2131742479, null));
                    } else {
                        textView.setText(ki6.M0(z12 ? 2131742528 : 2131742480, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(e28Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && za5.e(i).g(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView3 = this.x;
        if (z14) {
            textView3.setText(u5f.a(textView3, ki6.M0(2131742436, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i6 = wallettransaction.date;
            textView3.setText(i6 == 0 ? "" : ki6.Q(i6));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        cg0 cg0Var2 = this.e0;
        LinearLayout linearLayout = this.d0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i7 = aje.s6;
            wie wieVar = this.b;
            int u0 = aje.u0(i7, wieVar);
            Drawable drawable = this.f0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.f0 = drawable;
            }
            cke.x(this, drawable, i7, wieVar, PorterDuff.Mode.SRC_IN);
            this.m0 = aje.Z(nm.M(8.0f), aje.q1(0.1f, u0));
            yje K = cke.K(0.1f, i7);
            wte wteVar = new wte((byte) 3);
            wte wteVar2 = new wte((byte) 4);
            int i8 = K.a;
            float f = K.d;
            wie wieVar2 = this.b;
            int P = cke.P(i8, -1, 2, f, wieVar2);
            wteVar2.b(P, this);
            wje w = cke.w(100, this);
            w.c(i8, -1, 2, f, wieVar2);
            w.n = wteVar;
            w.o = wteVar2;
            w.m = false;
            w.g = P;
            vo2 vo2Var = new vo2(this.m0, drawable);
            TL_wallet.nftItem nftitem3 = wallettransaction.nft;
            f2d f2dVar2 = nftitem3.image_small;
            if (f2dVar2 == null && (f2dVar = nftitem3.image) != null) {
                f2dVar2 = f2dVar;
            }
            boolean z15 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
            if (z15) {
                cg0Var2.c();
                q2b q2bVar = new q2b(cg0Var2, wallettransaction.nft.gift, 40, 0.25f);
                q2bVar.N = nm.M(8.0f);
                cg0Var2.setImageDrawable(q2bVar);
            } else if (f2dVar2 != null) {
                cg0Var2.m(yt5.p(zuf.c(f2dVar2)), "46_46", vo2Var, wallettransaction.nft);
            } else {
                cg0Var2.setImageDrawable(vo2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String j = z15 ? d28.j(nftitem4.gift) : nftitem4.name;
            TextView textView4 = this.g0;
            textView4.setText(j);
            textView4.setTypeface(this.n0 ? Typeface.DEFAULT : nm.o());
            Typeface o = this.n0 ? nm.o() : Typeface.DEFAULT;
            TextView textView5 = this.h0;
            textView5.setTypeface(o);
            if (this.n0) {
                textView5.setText(e28Var2.b());
            } else {
                textView5.setText(ki6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742616 : wallettransaction.nft.isUsername() ? 2131742614 : (z15 || wallettransaction.nft.isGift()) ? 2131742618 : 2131742619, null));
            }
        } else {
            linearLayout.setVisibility(8);
            cg0Var2.c();
        }
        boolean z16 = (e28Var2 == null || wallettransaction.nft == null) ? false : true;
        this.o0 = z16;
        setDateBelowNft(z16);
        boolean z17 = e28Var2 == null ? wallettransaction.nft != null : e28Var2.d != 0;
        long j2 = wallettransaction.amount;
        Drawable drawable2 = this.H;
        Drawable drawable3 = this.I;
        TextView textView6 = this.y;
        if (j2 == 0 && (wallettransaction.key_change || z9)) {
            textView6.setVisibility(8);
        } else if (e28Var2 != null && e28Var2.a == 9) {
            textView6.setVisibility(8);
        } else if (z17) {
            textView6.setVisibility(0);
            textView6.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.k0) {
                textView6.setText(ki6.M0(2131742529, null));
            } else {
                textView6.setText(ki6.M0(2131742481, null));
            }
        } else {
            textView6.setVisibility(0);
            textView6.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.k0;
            long abs = Math.abs(e28Var2 != null ? e28Var2.e : wallettransaction.amount);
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
        msf msfVar = this.J;
        msfVar.setVisibility(visibility);
        CharSequence text2 = textView6.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView7 = msfVar.a;
        textView7.setText(text2);
        textView7.setCompoundDrawablesRelative(null, null, null, null);
        msfVar.b.setImageDrawable(drawable2);
        msfVar.f = this.W;
        msfVar.a();
        b(z2, (this.V || this.W) ? 1.0f : 0.0f);
        this.i0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        dwe dweVar = this.r;
        removeCallbacks(dweVar);
        if (this.n) {
            int o = za5.e(this.a).o();
            this.x.setText(o > 0 ? ki6.a0(null, null, 2131742394, za5.c(o)) : ki6.M0(2131742393, null));
            if (o <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(dweVar, 1000L);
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
        msf msfVar = this.J;
        msfVar.f = false;
        msfVar.a();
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
        paint.setColor(aje.h0.getColor());
        paint.setAlpha(Math.round((1.0f - this.N) * aje.h0.getAlpha()));
        canvas.drawRect(ki6.a0 ? 0.0f : nm.M(71.0f), getHeight() - 1, getWidth() - (ki6.a0 ? nm.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.o0;
        LinearLayout linearLayout = this.d0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            msf msfVar = this.J;
            if (msfVar.getVisibility() == 0) {
                msfVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(nm.M(8.0f) + msfVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // tie
    public final void updateColors() {
        int i = aje.X5;
        wie wieVar = this.b;
        this.M.setColor(aje.q1(this.N, aje.u0(i, wieVar)));
        this.h.setStroke(nm.M(2.0f), aje.u0(i, wieVar));
        int i2 = aje.A6;
        this.s.setTextColor(aje.u0(i2, wieVar));
        this.w.setTextColor(aje.u0(i2, wieVar));
        int i3 = aje.t6;
        this.x.setTextColor(aje.u0(i3, wieVar));
        int u0 = (!this.j0 || this.V) ? this.k0 ? aje.u0(aje.dk, wieVar) : aje.u0(i2, wieVar) : aje.u0(i3, wieVar);
        this.J.a.setTextColor(u0);
        this.I.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        int u02 = aje.u0(aje.U6, wieVar);
        LinearLayout linearLayout = this.d0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != u02) {
                shapeDrawable.getPaint().setColor(u02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(aje.Z(nm.M(10.0f), u02));
        }
        this.g0.setTextColor(aje.u0(i2, wieVar));
        if (!this.n0) {
            i2 = i3;
        }
        this.h0.setTextColor(aje.u0(i2, wieVar));
    }
}
