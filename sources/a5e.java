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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class a5e extends FrameLayout implements ypd {
    public final Drawable H;
    public final Drawable I;
    public final m0f J;
    public final Paint K;
    private final Path L;
    public final GradientDrawable M;
    public float N;
    public float O;
    public a8b P;
    public final pze Q;
    public long R;
    public ValueAnimator S;
    public float T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final bqd b;
    public boolean b0;
    public final je0 c;
    public TL_wallet.walletTransaction c0;
    public final ImageView d;
    public final LinearLayout d0;
    public final vg0 e;
    public final vg0 e0;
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
    public final ptb r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public a5e(int i, bqd bqdVar, Context context) {
        super(context);
        this.c = new je0((bqd) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new ptb(this, (byte) 28);
        this.K = new Paint(1);
        this.L = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.M = gradientDrawable2;
        this.Q = new pze();
        this.a = i;
        this.b = bqdVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, hyg.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        vg0Var.setRoundRadius(an.M(23.0f));
        addView(vg0Var, hyg.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, hyg.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, hyg.d(-1, -1.0f, q28.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, hyg.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.r1("fonts/rmedium.ttf"));
        textView.setMaxWidth(an.M(120.0f));
        TextView l = dd9.l(linearLayout2, textView, hyg.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = l;
        l.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        l.setEllipsize(truncateAt);
        l.setIncludeFontPadding(false);
        l.setGravity(16);
        l.setTextSize(1, 13.0f);
        TextView l2 = dd9.l(linearLayout2, l, hyg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = l2;
        l2.setSingleLine(true);
        l2.setEllipsize(truncateAt);
        l2.setIncludeFontPadding(false);
        l2.setGravity(16);
        l2.setTextSize(1, 13.0f);
        linearLayout2.addView(l2, hyg.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.d0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, hyg.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        vg0 vg0Var2 = new vg0(context);
        this.e0 = vg0Var2;
        vg0Var2.setRoundRadius(an.M(8.0f));
        linearLayout3.addView(vg0Var2, hyg.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, hyg.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        g09.w(textView2, 1, 14.0f);
        TextView l3 = dd9.l(linearLayout4, textView2, hyg.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.h0 = l3;
        l3.setTextSize(1, 14.0f);
        linearLayout4.addView(l3, hyg.t(-1, -2, 55, 0, 0, 0, 0));
        m0f m0fVar = new m0f(context);
        this.J = m0fVar;
        this.y = m0fVar.a;
        Drawable e = w50.e(context, R.drawable.wallet_gram_small);
        this.H = e;
        e.setBounds(0, 0, an.M(16.0f), an.M(16.0f));
        Drawable e2 = w50.e(context, R.drawable.wallet_nft);
        this.I = e2;
        e2.setBounds(0, 0, an.M(16.0f), an.M(16.0f));
        linearLayout.addView(m0fVar, hyg.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(an.M(16.0f));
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
                layoutParams2.topMargin = an.M(z ? 4.0f : -2.0f);
                layoutParams2.bottomMargin = an.M(z ? 2.0f : 8.0f);
                layoutParams.topMargin = an.M(2.0f);
                layoutParams.bottomMargin = an.M(10.0f);
            }
        }
    }

    private void setIconColor(px5 px5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new v4e(px5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.N = f;
        this.M.setColor(fqd.q1(this.N, fqd.u0(fqd.X5, this.b)));
        c();
        setElevation(an.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.U) {
            f = 0.0f;
        }
        m0f m0fVar = this.J;
        m0fVar.d = f;
        if (f > 0.0f && m0fVar.c == null) {
            gxe gxeVar = new gxe(40, m0fVar.getContext(), true);
            m0fVar.c = gxeVar;
            gxeVar.setContinuousRotation(300.0f);
            m0fVar.addView(m0fVar.c, hyg.c(40.0f, 40));
        }
        gxe gxeVar2 = m0fVar.c;
        if (gxeVar2 != null && f == 0.0f) {
            gxeVar2.setPaused(true);
            m0fVar.removeView(m0fVar.c);
            m0fVar.c = null;
        }
        m0fVar.a();
        m0fVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(z4e z4eVar, String str) {
        int indexOf;
        String a = z4eVar.a(str);
        Typeface typeface = cwe.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new cwe(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.X5));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.U6));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        gxe pendingDiamond;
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
                        RectF a = zze.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        pze pzeVar = this.Q;
                        pzeVar.getClass();
                        float f3 = an.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = pzeVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = pzeVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (pzeVar.e(0.5f, 1.4f) * (pzeVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = pzeVar.e(60.0f, 240.0f);
                            } else {
                                e = pzeVar.e(0.0f, 6.2831855f);
                                e2 = pzeVar.e(40.0f, 160.0f);
                            }
                            pzeVar.a(centerX, centerY, e, e2 * f3, pzeVar.e(2.2f, 6.5f) * f3, pzeVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.b0 = !this.a0 && this.U;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, f);
                    this.S = ofFloat;
                    ofFloat.setDuration(260L);
                    this.S.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.S.addUpdateListener(new zqb(this, (byte) 17));
                    this.S.addListener(new xbb(this, (byte) 21));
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
        setTranslationY(an.M(4.0f) * this.O);
        float f2 = this.O;
        m0f m0fVar = this.J;
        m0fVar.e = f2;
        m0fVar.a();
    }

    public final void d() {
        a8b a8bVar = this.P;
        if (a8bVar != null) {
            a8bVar.d();
            this.P = null;
        }
        this.O = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gxe pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.b0 && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.b0 = false;
            this.a0 = true;
            RectF a = zze.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.b0(a.centerX(), a.centerY(), 1.5f);
        }
        pze pzeVar = this.Q;
        pzeVar.c(canvas);
        if (pzeVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.N;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.R;
            int i = fqd.xi;
            bqd bqdVar = this.b;
            int u0 = fqd.u0(i, bqdVar);
            Paint paint = this.K;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(fqd.u0(fqd.X5, bqdVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(an.M(52.0f), an.M(51.0f), an.M(8.0f) * f, paint);
            paint.setColor(u0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(an.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(an.M(52.0f), an.M(51.0f), an.M(7.0f) * f, paint);
            e(canvas, (uptimeMillis % 1000) * 0.36f, an.M(4.6f) * f);
            e(canvas, ((uptimeMillis % 6000) * 0.06f) + 120.0f, an.M(3.2f) * f);
            float f3 = (uptimeMillis % 1600) / 1600.0f;
            float width = getWidth() * 0.5f;
            float g = wr1.g(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = g - f4;
            float f6 = g + f4;
            int i2 = 16777215 & u0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, u0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(an.M(1.5f));
            canvas.drawRoundRect(an.M(1.0f), an.M(1.0f), getWidth() - an.M(1.0f), getHeight() - an.M(1.0f), an.M(16.0f), an.M(16.0f), paint);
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
        this.L.addCircle(an.M(52.0f), an.M(51.0f), an.M(10.0f) * this.N, Path.Direction.CW);
        canvas.clipPath(this.L, Region.Op.DIFFERENCE);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(an.M(52.0f), an.M(51.0f), (((float) Math.cos(radians)) * f2) + an.M(52.0f), (((float) Math.sin(radians)) * f2) + an.M(51.0f), this.K);
    }

    public final void f(boolean z) {
        this.W = z;
        m0f m0fVar = this.J;
        m0fVar.f = z;
        m0fVar.a();
        b(!z, (this.V || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public gxe getPendingDiamond() {
        return this.J.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, z4e z4eVar, boolean z) {
        x88 x88Var;
        int i;
        x88 x88Var2;
        String str;
        int i2;
        TLRPC.WebDocument webDocument;
        int i3 = y4e.b;
        TL_wallet.walletTransaction wallettransaction2 = this.c0;
        boolean z2 = wallettransaction2 != null && y4e.j(wallettransaction2, wallettransaction);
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
        x88 c = x88.c(wallettransaction);
        if (c != null) {
            boolean z5 = (r9 = c.d) != 0 ? false : false;
            this.k0 = z5;
            this.U = false;
        }
        this.n0 = (c == null || wallettransaction.failed) ? false : true;
        TextView textView = this.w;
        textView.setVisibility(0);
        boolean z6 = wallettransaction.key_change;
        hfc hfcVar = hfc.a;
        int i4 = this.a;
        ImageView imageView = this.d;
        vg0 vg0Var = this.e;
        TextView textView2 = this.s;
        if (z6) {
            vg0Var.setVisibility(8);
            setIconColor(px5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView2.setText(oo6.M0(2131742523, null));
            textView.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? oo6.M0(2131742333, null) : z4eVar.a(wallettransaction.peer.address));
            x88Var2 = c;
            i = i4;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            je0 je0Var = this.c;
            px5 px5Var = px5.n;
            px5 px5Var2 = px5.c;
            if (z7) {
                x88Var = c;
                TLRPC.User b2 = wp7.w1(i4).b2(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (b2 != null) {
                    vg0Var.setVisibility(0);
                    je0Var.q(b2);
                    vg0Var.g(b2, je0Var);
                    textView2.setText(nee.r(b2));
                } else {
                    vg0Var.setVisibility(8);
                    if (!this.k0) {
                        px5Var2 = px5Var;
                    }
                    setIconColor(px5Var2);
                    imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView2.setText(a(z4eVar, wallettransaction.peer.address));
                }
                i = i4;
            } else {
                x88Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    i = i4;
                    TLRPC.Chat O0 = wp7.w1(i4).O0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (O0 != null) {
                        vg0Var.setVisibility(0);
                        je0Var.p(O0);
                        vg0Var.g(O0, je0Var);
                        textView2.setText(O0.title);
                    } else {
                        vg0Var.setVisibility(8);
                        if (!this.k0) {
                            px5Var2 = px5Var;
                        }
                        setIconColor(px5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView2.setText(!isEmpty ? walletTransactionPeer2.domain : a(z4eVar, walletTransactionPeer2.address));
                    }
                } else {
                    i = i4;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        vg0Var.setVisibility(8);
                        if (this.k0) {
                            px5Var2 = px5Var;
                        }
                        setIconColor(px5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView2.setText(oo6.M0(2131742345, null));
                    } else if (x88Var != null) {
                        vg0Var.setVisibility(8);
                        x88Var2 = x88Var;
                        if (x88Var2.c) {
                            px5Var2 = px5Var;
                        }
                        setIconColor(px5Var2);
                        imageView.setImageResource(x88Var2.b);
                        textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? oo6.M0(2131742485, null) : a(z4eVar, wallettransaction.peer.address));
                    } else {
                        x88Var2 = x88Var;
                        if (walletTransactionPeer instanceof w4e) {
                            vg0Var.setVisibility(8);
                            setIconColor(px5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? oo6.M0(2131742333, null) : a(z4eVar, wallettransaction.peer.address));
                        } else {
                            int i5 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                vg0Var.setVisibility(8);
                                setIconColor(px5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView2.setText(oo6.M0(2131742343, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView2.setText(oo6.M0(2131742344, null));
                                }
                                textView.setText(k93.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action == hfcVar;
                                this.k0 = !z8;
                                vg0Var.setVisibility(8);
                                if (!z8) {
                                    px5Var2 = px5Var;
                                }
                                setIconColor(px5Var2);
                                if (!z8) {
                                    i5 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i5);
                                textView2.setText(oo6.M0(2131742384, null));
                            } else {
                                vg0Var.setVisibility(8);
                                if (!this.k0) {
                                    px5Var2 = px5Var;
                                }
                                setIconColor(px5Var2);
                                if (this.k0) {
                                    i5 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i5);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView2.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? oo6.M0(2131742333, null) : a(z4eVar, wallettransaction.peer.address));
                                } else {
                                    textView2.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            x88Var2 = x88Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView2.getText();
        Typeface typeface = cwe.x;
        boolean z10 = (text instanceof Spanned) && ((cwe[]) ((Spanned) text).getSpans(0, text.length(), cwe.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView2.getText(), z4eVar.a(str2)) && textView2.length() > 9;
        this.l0 = z11;
        textView2.setSingleLine(!z11);
        textView2.setEllipsize((this.l0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView2.setMaxWidth((this.l0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : an.M(120.0f));
        textView2.getLayoutParams().height = (this.l0 || z10) ? -2 : an.M(18.0f);
        textView2.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(oo6.M0(2131742564, null));
        } else if (x88Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof w4e) {
                textView.setText(oo6.M0(2131749164, null));
            } else if (z9) {
                hfc hfcVar2 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(hfcVar2 == hfcVar ? oo6.M0(2131742417, null) : hfcVar2 == hfc.c ? oo6.M0(2131742387, null) : oo6.M0(2131742371, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.k0) {
                        i2 = 2131742517;
                        str = null;
                    } else {
                        str = null;
                        i2 = 2131742516;
                    }
                    textView.setText(oo6.M0(i2, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.k0;
                    if (nftitem != null) {
                        textView.setText(oo6.M0(z12 ? 2131742527 : 2131742479, null));
                    } else {
                        textView.setText(oo6.M0(z12 ? 2131742528 : 2131742480, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(x88Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && bf5.e(i).g(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView3 = this.x;
        if (z14) {
            textView3.setText(sde.a(textView3, oo6.M0(2131742436, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i6 = wallettransaction.date;
            textView3.setText(i6 == 0 ? "" : oo6.Q(i6));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        vg0 vg0Var2 = this.e0;
        LinearLayout linearLayout = this.d0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i7 = fqd.s6;
            bqd bqdVar = this.b;
            int u0 = fqd.u0(i7, bqdVar);
            Drawable drawable = this.f0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.f0 = drawable;
            }
            hrd.x(this, drawable, i7, bqdVar, PorterDuff.Mode.SRC_IN);
            this.m0 = fqd.Z(an.M(8.0f), fqd.q1(0.1f, u0));
            drd K = hrd.K(0.1f, i7);
            mvd mvdVar = new mvd((byte) 4);
            mvd mvdVar2 = new mvd((byte) 5);
            int i8 = K.a;
            float f = K.d;
            bqd bqdVar2 = this.b;
            int P = hrd.P(i8, -1, 2, f, bqdVar2);
            mvdVar2.d(P, this);
            brd w = hrd.w(100, this);
            w.c(i8, -1, 2, f, bqdVar2);
            w.n = mvdVar;
            w.o = mvdVar2;
            w.m = false;
            w.g = P;
            jr2 jr2Var = new jr2(this.m0, drawable);
            TL_wallet.nftItem nftitem3 = wallettransaction.nft;
            TLRPC.WebDocument webDocument2 = nftitem3.image_small;
            if (webDocument2 == null && (webDocument = nftitem3.image) != null) {
                webDocument2 = webDocument;
            }
            boolean z15 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
            if (z15) {
                vg0Var2.c();
                vcb vcbVar = new vcb(vg0Var2, wallettransaction.nft.gift, 40, 0.25f);
                vcbVar.N = an.M(8.0f);
                vg0Var2.setImageDrawable(vcbVar);
            } else if (webDocument2 != null) {
                vg0Var2.m(mz5.p(b3f.c(webDocument2)), "46_46", jr2Var, wallettransaction.nft);
            } else {
                vg0Var2.setImageDrawable(jr2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String j = z15 ? w88.j(nftitem4.gift) : nftitem4.name;
            TextView textView4 = this.g0;
            textView4.setText(j);
            textView4.setTypeface(this.n0 ? Typeface.DEFAULT : an.o());
            Typeface o = this.n0 ? an.o() : Typeface.DEFAULT;
            TextView textView5 = this.h0;
            textView5.setTypeface(o);
            if (this.n0) {
                textView5.setText(x88Var2.b());
            } else {
                textView5.setText(oo6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742616 : wallettransaction.nft.isUsername() ? 2131742614 : (z15 || wallettransaction.nft.isGift()) ? 2131742618 : 2131742619, null));
            }
        } else {
            linearLayout.setVisibility(8);
            vg0Var2.c();
        }
        boolean z16 = (x88Var2 == null || wallettransaction.nft == null) ? false : true;
        this.o0 = z16;
        setDateBelowNft(z16);
        boolean z17 = x88Var2 == null ? wallettransaction.nft != null : x88Var2.d != 0;
        long j2 = wallettransaction.amount;
        Drawable drawable2 = this.H;
        Drawable drawable3 = this.I;
        TextView textView6 = this.y;
        if (j2 == 0 && (wallettransaction.key_change || z9)) {
            textView6.setVisibility(8);
        } else if (x88Var2 != null && x88Var2.a == 9) {
            textView6.setVisibility(8);
        } else if (z17) {
            textView6.setVisibility(0);
            textView6.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.k0) {
                textView6.setText(oo6.M0(2131742529, null));
            } else {
                textView6.setText(oo6.M0(2131742481, null));
            }
        } else {
            textView6.setVisibility(0);
            textView6.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.k0;
            long abs = Math.abs(x88Var2 != null ? x88Var2.e : wallettransaction.amount);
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
        m0f m0fVar = this.J;
        m0fVar.setVisibility(visibility);
        CharSequence text2 = textView6.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView7 = m0fVar.a;
        textView7.setText(text2);
        textView7.setCompoundDrawablesRelative(null, null, null, null);
        m0fVar.b.setImageDrawable(drawable2);
        m0fVar.f = this.W;
        m0fVar.a();
        b(z2, (this.V || this.W) ? 1.0f : 0.0f);
        this.i0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        ptb ptbVar = this.r;
        removeCallbacks(ptbVar);
        if (this.n) {
            int o = bf5.e(this.a).o();
            this.x.setText(o > 0 ? oo6.a0(null, null, 2131742394, bf5.c(o)) : oo6.M0(2131742393, null));
            if (o <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(ptbVar, 1000L);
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
        m0f m0fVar = this.J;
        m0fVar.f = false;
        m0fVar.a();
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
        paint.setColor(fqd.h0.getColor());
        paint.setAlpha(Math.round((1.0f - this.N) * fqd.h0.getAlpha()));
        canvas.drawRect(oo6.a0 ? 0.0f : an.M(71.0f), getHeight() - 1, getWidth() - (oo6.a0 ? an.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.o0;
        LinearLayout linearLayout = this.d0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            m0f m0fVar = this.J;
            if (m0fVar.getVisibility() == 0) {
                m0fVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(an.M(8.0f) + m0fVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.X5;
        bqd bqdVar = this.b;
        this.M.setColor(fqd.q1(this.N, fqd.u0(i, bqdVar)));
        this.h.setStroke(an.M(2.0f), fqd.u0(i, bqdVar));
        int i2 = fqd.A6;
        this.s.setTextColor(fqd.u0(i2, bqdVar));
        this.w.setTextColor(fqd.u0(i2, bqdVar));
        int i3 = fqd.t6;
        this.x.setTextColor(fqd.u0(i3, bqdVar));
        int u0 = (!this.j0 || this.V) ? this.k0 ? fqd.u0(fqd.dk, bqdVar) : fqd.u0(i2, bqdVar) : fqd.u0(i3, bqdVar);
        this.J.a.setTextColor(u0);
        this.I.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        int u02 = fqd.u0(fqd.U6, bqdVar);
        LinearLayout linearLayout = this.d0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != u02) {
                shapeDrawable.getPaint().setColor(u02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(fqd.Z(an.M(10.0f), u02));
        }
        this.g0.setTextColor(fqd.u0(i2, bqdVar));
        if (!this.n0) {
            i2 = i3;
        }
        this.h0.setTextColor(fqd.u0(i2, bqdVar));
    }
}
