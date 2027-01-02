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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class c9f extends FrameLayout implements xue {
    public final Drawable H;
    public final Drawable I;
    public final x3g J;
    public final Paint K;
    private final Path L;
    public final GradientDrawable M;
    public float N;
    public float O;
    public eoa P;
    public final d3g Q;
    public long R;
    public ValueAnimator S;
    public float T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final ave b;
    public boolean b0;
    public final md0 c;
    public TL_wallet.walletTransaction c0;
    public final ImageView d;
    public final LinearLayout d0;
    public final vf0 e;
    public final vf0 e0;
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
    public final x7b r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public c9f(int i, ave aveVar, Context context) {
        super(context);
        this.c = new md0((ave) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new x7b(this, (byte) 29);
        this.K = new Paint(1);
        this.L = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.M = gradientDrawable2;
        this.Q = new d3g();
        this.a = i;
        this.b = aveVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, f2i.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        vf0 vf0Var = new vf0(context);
        this.e = vf0Var;
        vf0Var.setRoundRadius(pm.M(23.0f));
        addView(vf0Var, f2i.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, f2i.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, f2i.d(-1, -1.0f, jq7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, f2i.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.r1("fonts/rmedium.ttf"));
        textView.setMaxWidth(pm.M(120.0f));
        TextView i2 = dja.i(linearLayout2, textView, f2i.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = i2;
        i2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        i2.setEllipsize(truncateAt);
        i2.setIncludeFontPadding(false);
        i2.setGravity(16);
        i2.setTextSize(1, 13.0f);
        TextView i3 = dja.i(linearLayout2, i2, f2i.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = i3;
        i3.setSingleLine(true);
        i3.setEllipsize(truncateAt);
        i3.setIncludeFontPadding(false);
        i3.setGravity(16);
        i3.setTextSize(1, 13.0f);
        linearLayout2.addView(i3, f2i.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.d0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, f2i.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        vf0 vf0Var2 = new vf0(context);
        this.e0 = vf0Var2;
        vf0Var2.setRoundRadius(pm.M(8.0f));
        linearLayout3.addView(vf0Var2, f2i.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, f2i.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        qm8.w(textView2, 1, 14.0f);
        TextView i4 = dja.i(linearLayout4, textView2, f2i.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.h0 = i4;
        i4.setTextSize(1, 14.0f);
        linearLayout4.addView(i4, f2i.t(-1, -2, 55, 0, 0, 0, 0));
        x3g x3gVar = new x3g(context);
        this.J = x3gVar;
        this.y = x3gVar.a;
        Drawable e = b50.e(context, R.drawable.wallet_gram_small);
        this.H = e;
        e.setBounds(0, 0, pm.M(16.0f), pm.M(16.0f));
        Drawable e2 = b50.e(context, R.drawable.wallet_nft);
        this.I = e2;
        e2.setBounds(0, 0, pm.M(16.0f), pm.M(16.0f));
        linearLayout.addView(x3gVar, f2i.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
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

    private void setIconColor(zm5 zm5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new x8f(zm5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.N = f;
        this.M.setColor(eve.q1(this.N, eve.u0(eve.X5, this.b)));
        c();
        setElevation(pm.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.U) {
            f = 0.0f;
        }
        x3g x3gVar = this.J;
        x3gVar.d = f;
        if (f > 0.0f && x3gVar.c == null) {
            x0g x0gVar = new x0g(40, x3gVar.getContext(), true);
            x3gVar.c = x0gVar;
            x0gVar.setContinuousRotation(300.0f);
            x3gVar.addView(x3gVar.c, f2i.c(40.0f, 40));
        }
        x0g x0gVar2 = x3gVar.c;
        if (x0gVar2 != null && f == 0.0f) {
            x0gVar2.setPaused(true);
            x3gVar.removeView(x3gVar.c);
            x3gVar.c = null;
        }
        x3gVar.a();
        x3gVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(b9f b9fVar, String str) {
        int indexOf;
        String a = b9fVar.a(str);
        Typeface typeface = tzf.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new tzf(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.X5));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.U6));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        x0g pendingDiamond;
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
                        RectF a = n3g.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        d3g d3gVar = this.Q;
                        d3gVar.getClass();
                        float f3 = pm.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = d3gVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = d3gVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (d3gVar.e(0.5f, 1.4f) * (d3gVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = d3gVar.e(60.0f, 240.0f);
                            } else {
                                e = d3gVar.e(0.0f, 6.2831855f);
                                e2 = d3gVar.e(40.0f, 160.0f);
                            }
                            d3gVar.a(centerX, centerY, e, e2 * f3, d3gVar.e(2.2f, 6.5f) * f3, d3gVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.b0 = !this.a0 && this.U;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, f);
                    this.S = ofFloat;
                    ofFloat.setDuration(260L);
                    this.S.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.S.addUpdateListener(new w5b(this, (byte) 17));
                    this.S.addListener(new qna(this, (byte) 22));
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
        x3g x3gVar = this.J;
        x3gVar.e = f2;
        x3gVar.a();
    }

    public final void d() {
        eoa eoaVar = this.P;
        if (eoaVar != null) {
            eoaVar.d();
            this.P = null;
        }
        this.O = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        x0g pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.b0 && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.b0 = false;
            this.a0 = true;
            RectF a = n3g.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.b0(a.centerX(), a.centerY(), 1.5f);
        }
        d3g d3gVar = this.Q;
        d3gVar.c(canvas);
        if (d3gVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.N;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.R;
            int i = eve.xi;
            ave aveVar = this.b;
            int u0 = eve.u0(i, aveVar);
            Paint paint = this.K;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(eve.u0(eve.X5, aveVar));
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
            float g = op1.g(width, 2.0f, getWidth(), f3, -width);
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
        x3g x3gVar = this.J;
        x3gVar.f = z;
        x3gVar.a();
        b(!z, (this.V || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public x0g getPendingDiamond() {
        return this.J.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, b9f b9fVar, boolean z) {
        xw7 xw7Var;
        int i;
        xw7 xw7Var2;
        String str;
        int i2;
        scd scdVar;
        int i3 = a9f.b;
        TL_wallet.walletTransaction wallettransaction2 = this.c0;
        boolean z2 = wallettransaction2 != null && a9f.j(wallettransaction2, wallettransaction);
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
        xw7 c = xw7.c(wallettransaction);
        if (c != null) {
            boolean z5 = (r9 = c.d) != 0 ? false : false;
            this.k0 = z5;
            this.U = false;
        }
        this.n0 = (c == null || wallettransaction.failed) ? false : true;
        TextView textView = this.w;
        textView.setVisibility(0);
        boolean z6 = wallettransaction.key_change;
        dcd dcdVar = dcd.a;
        int i4 = this.a;
        ImageView imageView = this.d;
        vf0 vf0Var = this.e;
        TextView textView2 = this.s;
        if (z6) {
            vf0Var.setVisibility(8);
            setIconColor(zm5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView2.setText(md6.M0(2131742424, null));
            textView.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? md6.M0(2131742234, null) : b9fVar.a(wallettransaction.peer.address));
            xw7Var2 = c;
            i = i4;
        } else {
            hcd hcdVar = wallettransaction.peer;
            boolean z7 = hcdVar instanceof pcd;
            md0 md0Var = this.c;
            zm5 zm5Var = zm5.n;
            zm5 zm5Var2 = zm5.c;
            if (z7) {
                xw7Var = c;
                w8d b2 = rd7.w1(i4).b2(Long.valueOf(((pcd) wallettransaction.peer).user_id));
                if (b2 != null) {
                    vf0Var.setVisibility(0);
                    md0Var.p(b2);
                    vf0Var.h(b2, md0Var);
                    textView2.setText(hif.r(b2));
                } else {
                    vf0Var.setVisibility(8);
                    if (!this.k0) {
                        zm5Var2 = zm5Var;
                    }
                    setIconColor(zm5Var2);
                    imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView2.setText(a(b9fVar, wallettransaction.peer.address));
                }
                i = i4;
            } else {
                xw7Var = c;
                if (hcdVar instanceof jcd) {
                    i = i4;
                    jlb O0 = rd7.w1(i4).O0(Long.valueOf(((jcd) wallettransaction.peer).channel_id));
                    if (O0 != null) {
                        vf0Var.setVisibility(0);
                        md0Var.o(O0);
                        vf0Var.h(O0, md0Var);
                        textView2.setText(O0.title);
                    } else {
                        vf0Var.setVisibility(8);
                        if (!this.k0) {
                            zm5Var2 = zm5Var;
                        }
                        setIconColor(zm5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        hcd hcdVar2 = wallettransaction.peer;
                        textView2.setText(!isEmpty ? hcdVar2.domain : a(b9fVar, hcdVar2.address));
                    }
                } else {
                    i = i4;
                    if (hcdVar instanceof ncd) {
                        vf0Var.setVisibility(8);
                        if (this.k0) {
                            zm5Var2 = zm5Var;
                        }
                        setIconColor(zm5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView2.setText(md6.M0(2131742246, null));
                    } else if (xw7Var != null) {
                        vf0Var.setVisibility(8);
                        xw7Var2 = xw7Var;
                        if (xw7Var2.c) {
                            zm5Var2 = zm5Var;
                        }
                        setIconColor(zm5Var2);
                        imageView.setImageResource(xw7Var2.b);
                        textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? md6.M0(2131742386, null) : a(b9fVar, wallettransaction.peer.address));
                    } else {
                        xw7Var2 = xw7Var;
                        if (hcdVar instanceof y8f) {
                            vf0Var.setVisibility(8);
                            setIconColor(zm5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? md6.M0(2131742234, null) : a(b9fVar, wallettransaction.peer.address));
                        } else {
                            int i5 = R.drawable.wallet_transaction_out;
                            if (hcdVar instanceof lcd) {
                                lcd lcdVar = (lcd) hcdVar;
                                vf0Var.setVisibility(8);
                                setIconColor(zm5Var2);
                                if ("walt".equalsIgnoreCase(lcdVar.provider_name) || "wallet".equalsIgnoreCase(lcdVar.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView2.setText(md6.M0(2131742244, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView2.setText(md6.M0(2131742245, null));
                                }
                                textView.setText(y33.d(lcdVar.provider_name, Locale.getDefault()));
                            } else if (hcdVar instanceof mcd) {
                                boolean z8 = ((mcd) hcdVar).action == dcdVar;
                                this.k0 = !z8;
                                vf0Var.setVisibility(8);
                                if (!z8) {
                                    zm5Var2 = zm5Var;
                                }
                                setIconColor(zm5Var2);
                                if (!z8) {
                                    i5 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i5);
                                textView2.setText(md6.M0(2131742285, null));
                            } else {
                                vf0Var.setVisibility(8);
                                if (!this.k0) {
                                    zm5Var2 = zm5Var;
                                }
                                setIconColor(zm5Var2);
                                if (this.k0) {
                                    i5 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i5);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                hcd hcdVar3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView2.setText(TextUtils.isEmpty(hcdVar3.address) ? md6.M0(2131742234, null) : a(b9fVar, wallettransaction.peer.address));
                                } else {
                                    textView2.setText(hcdVar3.domain);
                                }
                            }
                        }
                    }
                }
            }
            xw7Var2 = xw7Var;
        }
        hcd hcdVar4 = wallettransaction.peer;
        boolean z9 = hcdVar4 instanceof mcd;
        String str2 = z9 ? null : hcdVar4.address;
        CharSequence text = textView2.getText();
        Typeface typeface = tzf.x;
        boolean z10 = (text instanceof Spanned) && ((tzf[]) ((Spanned) text).getSpans(0, text.length(), tzf.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView2.getText(), b9fVar.a(str2)) && textView2.length() > 9;
        this.l0 = z11;
        textView2.setSingleLine(!z11);
        textView2.setEllipsize((this.l0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView2.setMaxWidth((this.l0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : pm.M(120.0f));
        textView2.getLayoutParams().height = (this.l0 || z10) ? -2 : pm.M(18.0f);
        textView2.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(md6.M0(2131742465, null));
        } else if (xw7Var2 == null) {
            hcd hcdVar5 = wallettransaction.peer;
            if (hcdVar5 instanceof y8f) {
                textView.setText(md6.M0(2131749164, null));
            } else if (z9) {
                dcd dcdVar2 = ((mcd) hcdVar5).action;
                textView.setText(dcdVar2 == dcdVar ? md6.M0(2131742318, null) : dcdVar2 == dcd.c ? md6.M0(2131742288, null) : md6.M0(2131742272, null));
            } else if (!wallettransaction.key_change && !(hcdVar5 instanceof lcd)) {
                if ((hcdVar5 instanceof ncd) && ((ncd) hcdVar5).own_profile) {
                    if (this.k0) {
                        i2 = 2131742418;
                        str = null;
                    } else {
                        str = null;
                        i2 = 2131742417;
                    }
                    textView.setText(md6.M0(i2, str));
                } else {
                    bvd bvdVar = wallettransaction.nft;
                    boolean z12 = this.k0;
                    if (bvdVar != null) {
                        textView.setText(md6.M0(z12 ? 2131742428 : 2131742380, null));
                    } else {
                        textView.setText(md6.M0(z12 ? 2131742429 : 2131742381, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(xw7Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && l65.e(i).g(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView3 = this.x;
        if (z14) {
            textView3.setText(phf.a(textView3, md6.M0(2131742337, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i6 = wallettransaction.date;
            textView3.setText(i6 == 0 ? "" : md6.Q(i6));
        }
        bvd bvdVar2 = wallettransaction.nft;
        vf0 vf0Var2 = this.e0;
        LinearLayout linearLayout = this.d0;
        if (bvdVar2 != null) {
            linearLayout.setVisibility(0);
            int i7 = eve.s6;
            ave aveVar = this.b;
            int u0 = eve.u0(i7, aveVar);
            Drawable drawable = this.f0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.f0 = drawable;
            }
            fwe.x(this, drawable, i7, aveVar, PorterDuff.Mode.SRC_IN);
            this.m0 = eve.Z(pm.M(8.0f), eve.q1(0.1f, u0));
            bwe K = fwe.K(0.1f, i7);
            o7f o7fVar = new o7f((byte) 2);
            o7f o7fVar2 = new o7f((byte) 3);
            int i8 = K.a;
            float f = K.d;
            ave aveVar2 = this.b;
            int P = fwe.P(i8, -1, 2, f, aveVar2);
            o7fVar2.a(P, this);
            zve w = fwe.w(100, this);
            w.c(i8, -1, 2, f, aveVar2);
            w.n = o7fVar;
            w.o = o7fVar2;
            w.m = false;
            w.g = P;
            mm2 mm2Var = new mm2(this.m0, drawable);
            bvd bvdVar3 = wallettransaction.nft;
            scd scdVar2 = bvdVar3.image_small;
            if (scdVar2 == null && (scdVar = bvdVar3.image) != null) {
                scdVar2 = scdVar;
            }
            boolean z15 = bvdVar3.gift instanceof kxc;
            if (z15) {
                vf0Var2.c();
                qsa qsaVar = new qsa(vf0Var2, wallettransaction.nft.gift, 40, 0.25f);
                qsaVar.N = pm.M(8.0f);
                vf0Var2.setImageDrawable(qsaVar);
            } else if (scdVar2 != null) {
                vf0Var2.m(vo5.p(k6g.c(scdVar2)), "46_46", mm2Var, wallettransaction.nft);
            } else {
                vf0Var2.setImageDrawable(mm2Var);
            }
            bvd bvdVar4 = wallettransaction.nft;
            String j = z15 ? ww7.j(bvdVar4.gift) : bvdVar4.name;
            TextView textView4 = this.g0;
            textView4.setText(j);
            textView4.setTypeface(this.n0 ? Typeface.DEFAULT : pm.o());
            Typeface o = this.n0 ? pm.o() : Typeface.DEFAULT;
            TextView textView5 = this.h0;
            textView5.setTypeface(o);
            if (this.n0) {
                textView5.setText(xw7Var2.b());
            } else {
                textView5.setText(md6.M0(pci.a(wallettransaction.nft, "number/") ? 2131742517 : pci.a(wallettransaction.nft, "username/") ? 2131742515 : (z15 || pci.a(wallettransaction.nft, "gift/")) ? 2131742519 : 2131742520, null));
            }
        } else {
            linearLayout.setVisibility(8);
            vf0Var2.c();
        }
        boolean z16 = (xw7Var2 == null || wallettransaction.nft == null) ? false : true;
        this.o0 = z16;
        setDateBelowNft(z16);
        boolean z17 = xw7Var2 == null ? wallettransaction.nft != null : xw7Var2.d != 0;
        long j2 = wallettransaction.amount;
        Drawable drawable2 = this.H;
        Drawable drawable3 = this.I;
        TextView textView6 = this.y;
        if (j2 == 0 && (wallettransaction.key_change || z9)) {
            textView6.setVisibility(8);
        } else if (xw7Var2 != null && xw7Var2.a == 9) {
            textView6.setVisibility(8);
        } else if (z17) {
            textView6.setVisibility(0);
            textView6.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.k0) {
                textView6.setText(md6.M0(2131742430, null));
            } else {
                textView6.setText(md6.M0(2131742382, null));
            }
        } else {
            textView6.setVisibility(0);
            textView6.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.k0;
            long abs = Math.abs(xw7Var2 != null ? xw7Var2.e : wallettransaction.amount);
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
        x3g x3gVar = this.J;
        x3gVar.setVisibility(visibility);
        CharSequence text2 = textView6.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView7 = x3gVar.a;
        textView7.setText(text2);
        textView7.setCompoundDrawablesRelative(null, null, null, null);
        x3gVar.b.setImageDrawable(drawable2);
        x3gVar.f = this.W;
        x3gVar.a();
        b(z2, (this.V || this.W) ? 1.0f : 0.0f);
        this.i0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        x7b x7bVar = this.r;
        removeCallbacks(x7bVar);
        if (this.n) {
            int o = l65.e(this.a).o();
            this.x.setText(o > 0 ? md6.a0(null, null, 2131742295, l65.c(o)) : md6.M0(2131742294, null));
            if (o <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(x7bVar, 1000L);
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
        x3g x3gVar = this.J;
        x3gVar.f = false;
        x3gVar.a();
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
        paint.setColor(eve.h0.getColor());
        paint.setAlpha(Math.round((1.0f - this.N) * eve.h0.getAlpha()));
        canvas.drawRect(md6.a0 ? 0.0f : pm.M(71.0f), getHeight() - 1, getWidth() - (md6.a0 ? pm.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.o0;
        LinearLayout linearLayout = this.d0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            x3g x3gVar = this.J;
            if (x3gVar.getVisibility() == 0) {
                x3gVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(pm.M(8.0f) + x3gVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.X5;
        ave aveVar = this.b;
        this.M.setColor(eve.q1(this.N, eve.u0(i, aveVar)));
        this.h.setStroke(pm.M(2.0f), eve.u0(i, aveVar));
        int i2 = eve.A6;
        this.s.setTextColor(eve.u0(i2, aveVar));
        this.w.setTextColor(eve.u0(i2, aveVar));
        int i3 = eve.t6;
        this.x.setTextColor(eve.u0(i3, aveVar));
        int u0 = (!this.j0 || this.V) ? this.k0 ? eve.u0(eve.dk, aveVar) : eve.u0(i2, aveVar) : eve.u0(i3, aveVar);
        this.J.a.setTextColor(u0);
        this.I.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        int u02 = eve.u0(eve.U6, aveVar);
        LinearLayout linearLayout = this.d0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != u02) {
                shapeDrawable.getPaint().setColor(u02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(eve.Z(pm.M(10.0f), u02));
        }
        this.g0.setTextColor(eve.u0(i2, aveVar));
        if (!this.n0) {
            i2 = i3;
        }
        this.h0.setTextColor(eve.u0(i2, aveVar));
    }
}
