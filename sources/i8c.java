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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class i8c extends FrameLayout implements otb {
    public final Drawable E;
    public final Drawable F;
    public final i1d G;
    public final Paint H;
    private final Path I;
    public final GradientDrawable J;
    public float K;
    public float L;
    public mva M;
    public final l0d N;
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
    public final rtb b;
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
    public final cyb r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public i8c(int i, rtb rtbVar, Context context) {
        super(context);
        this.c = new oc0((rtb) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new cyb(this, (byte) 6);
        this.H = new Paint(1);
        this.I = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.J = gradientDrawable2;
        this.N = new l0d();
        this.a = i;
        this.b = rtbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, sye.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        af0 af0Var = new af0(context);
        this.e = af0Var;
        af0Var.setRoundRadius(ol.M(23.0f));
        addView(af0Var, sye.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, sye.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, sye.d(-1, -1.0f, ds7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, sye.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ol.o1("fonts/rmedium.ttf"));
        textView.setMaxWidth(ol.M(120.0f));
        TextView m = np8.m(linearLayout2, textView, sye.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = np8.m(linearLayout2, m, sye.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, sye.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.a0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, sye.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        af0 af0Var2 = new af0(context);
        this.b0 = af0Var2;
        af0Var2.setRoundRadius(ol.M(8.0f));
        linearLayout3.addView(af0Var2, sye.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, sye.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        np8.v(textView2, 1, 14.0f);
        TextView m3 = np8.m(linearLayout4, textView2, sye.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.e0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, sye.t(-1, -2, 55, 0, 0, 0, 0));
        i1d i1dVar = new i1d(context);
        this.G = i1dVar;
        this.y = i1dVar.a;
        Drawable e = z00.e(context, R.drawable.wallet_gram_small);
        this.E = e;
        e.setBounds(0, 0, ol.M(16.0f), ol.M(16.0f));
        Drawable e2 = z00.e(context, R.drawable.wallet_nft);
        this.F = e2;
        e2.setBounds(0, 0, ol.M(16.0f), ol.M(16.0f));
        linearLayout.addView(i1dVar, sye.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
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

    private void setIconColor(ip5 ip5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new d8c(ip5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.K = f;
        this.J.setColor(wtb.p1(this.K, wtb.v0(wtb.d6, this.b)));
        c();
        setElevation(ol.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.R) {
            f = 0.0f;
        }
        i1d i1dVar = this.G;
        i1dVar.d = f;
        if (f > 0.0f && i1dVar.c == null) {
            eyc eycVar = new eyc(40, i1dVar.getContext(), true);
            i1dVar.c = eycVar;
            eycVar.setContinuousRotation(300.0f);
            i1dVar.addView(i1dVar.c, sye.c(40.0f, 40));
        }
        eyc eycVar2 = i1dVar.c;
        if (eycVar2 != null && f == 0.0f) {
            eycVar2.setPaused(true);
            i1dVar.removeView(i1dVar.c);
            i1dVar.c = null;
        }
        i1dVar.a();
        i1dVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(h8c h8cVar, String str) {
        int indexOf;
        String a = h8cVar.a(str);
        Typeface typeface = ywc.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new ywc(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.a7));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        eyc pendingDiamond;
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
                        RectF a = v0d.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        l0d l0dVar = this.N;
                        l0dVar.getClass();
                        float f3 = ol.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = l0dVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = l0dVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (l0dVar.e(0.5f, 1.4f) * (l0dVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = l0dVar.e(60.0f, 240.0f);
                            } else {
                                e = l0dVar.e(0.0f, 6.2831855f);
                                e2 = l0dVar.e(40.0f, 160.0f);
                            }
                            l0dVar.a(centerX, centerY, e, e2 * f3, l0dVar.e(2.2f, 6.5f) * f3, l0dVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.V = !this.U && this.R;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, f);
                    this.P = ofFloat;
                    ofFloat.setDuration(260L);
                    this.P.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.P.addUpdateListener(new s2c(this, b));
                    this.P.addListener(new jfb(this, (byte) 10));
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
        i1d i1dVar = this.G;
        i1dVar.e = f2;
        i1dVar.a();
    }

    public final void d() {
        mva mvaVar = this.M;
        if (mvaVar != null) {
            mvaVar.d();
            this.M = null;
        }
        this.L = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        eyc pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.V && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.V = false;
            this.U = true;
            RectF a = v0d.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        l0d l0dVar = this.N;
        l0dVar.c(canvas);
        if (l0dVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.K;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.O;
            int i = wtb.Fi;
            rtb rtbVar = this.b;
            int v0 = wtb.v0(i, rtbVar);
            Paint paint = this.H;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(wtb.v0(wtb.d6, rtbVar));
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
        i1d i1dVar = this.G;
        i1dVar.f = z;
        i1dVar.a();
        b(!z, (this.S || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public eyc getPendingDiamond() {
        return this.G.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, h8c h8cVar, boolean z) {
        gy7 gy7Var;
        TextView textView;
        gy7 gy7Var2;
        String str;
        int i;
        TLRPC.WebDocument webDocument;
        int i2 = g8c.b;
        TL_wallet.walletTransaction wallettransaction2 = this.W;
        boolean z2 = wallettransaction2 != null && g8c.j(wallettransaction2, wallettransaction);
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
        gy7 c = gy7.c(wallettransaction);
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
            setIconColor(ip5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView3.setText(of6.M0(2131742717, null));
            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? of6.M0(2131742531, null) : h8cVar.a(wallettransaction.peer.address));
            gy7Var2 = c;
            textView = textView2;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            oc0 oc0Var = this.c;
            ip5 ip5Var = ip5.n;
            ip5 ip5Var2 = ip5.c;
            if (z7) {
                gy7Var = c;
                TLRPC.User X1 = yg7.s1(i3).X1(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (X1 != null) {
                    af0Var.setVisibility(0);
                    oc0Var.q(X1);
                    af0Var.g(X1, oc0Var);
                    textView3.setText(lhc.r(X1));
                } else {
                    af0Var.setVisibility(8);
                    if (!this.h0) {
                        ip5Var2 = ip5Var;
                    }
                    setIconColor(ip5Var2);
                    imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView3.setText(a(h8cVar, wallettransaction.peer.address));
                }
                textView = textView2;
            } else {
                gy7Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    textView = textView2;
                    TLRPC.Chat M0 = yg7.s1(i3).M0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (M0 != null) {
                        af0Var.setVisibility(0);
                        oc0Var.p(M0);
                        af0Var.g(M0, oc0Var);
                        textView3.setText(M0.title);
                    } else {
                        af0Var.setVisibility(8);
                        if (!this.h0) {
                            ip5Var2 = ip5Var;
                        }
                        setIconColor(ip5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView3.setText(!isEmpty ? walletTransactionPeer2.domain : a(h8cVar, walletTransactionPeer2.address));
                    }
                } else {
                    textView = textView2;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        af0Var.setVisibility(8);
                        if (this.h0) {
                            ip5Var2 = ip5Var;
                        }
                        setIconColor(ip5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView3.setText(of6.M0(2131742543, null));
                    } else if (gy7Var != null) {
                        af0Var.setVisibility(8);
                        gy7Var2 = gy7Var;
                        if (gy7Var2.c) {
                            ip5Var2 = ip5Var;
                        }
                        setIconColor(ip5Var2);
                        imageView.setImageResource(gy7Var2.b);
                        textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? of6.M0(2131742679, null) : a(h8cVar, wallettransaction.peer.address));
                    } else {
                        gy7Var2 = gy7Var;
                        if (walletTransactionPeer instanceof e8c) {
                            af0Var.setVisibility(8);
                            setIconColor(ip5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? of6.M0(2131742531, null) : a(h8cVar, wallettransaction.peer.address));
                        } else {
                            int i4 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                af0Var.setVisibility(8);
                                setIconColor(ip5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView3.setText(of6.M0(2131742541, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView3.setText(of6.M0(2131742542, null));
                                }
                                textView.setText(r63.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionDeposit;
                                this.h0 = !z8;
                                af0Var.setVisibility(8);
                                if (!z8) {
                                    ip5Var2 = ip5Var;
                                }
                                setIconColor(ip5Var2);
                                if (!z8) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                textView3.setText(of6.M0(2131742582, null));
                            } else {
                                af0Var.setVisibility(8);
                                if (!this.h0) {
                                    ip5Var2 = ip5Var;
                                }
                                setIconColor(ip5Var2);
                                if (this.h0) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView3.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? of6.M0(2131742531, null) : a(h8cVar, wallettransaction.peer.address));
                                } else {
                                    textView3.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            gy7Var2 = gy7Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView3.getText();
        Typeface typeface = ywc.x;
        boolean z10 = (text instanceof Spanned) && ((ywc[]) ((Spanned) text).getSpans(0, text.length(), ywc.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView3.getText(), h8cVar.a(str2)) && textView3.length() > 9;
        this.i0 = z11;
        textView3.setSingleLine(!z11);
        textView3.setEllipsize((this.i0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView3.setMaxWidth((this.i0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : ol.M(120.0f));
        textView3.getLayoutParams().height = (this.i0 || z10) ? -2 : ol.M(18.0f);
        textView3.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(of6.M0(2131742758, null));
        } else if (gy7Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof e8c) {
                textView.setText(of6.M0(2131749268, null));
            } else if (z9) {
                TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? of6.M0(2131742612, null) : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? of6.M0(2131742585, null) : of6.M0(2131742569, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.h0) {
                        i = 2131742711;
                        str = null;
                    } else {
                        str = null;
                        i = 2131742710;
                    }
                    textView.setText(of6.M0(i, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.h0;
                    if (nftitem != null) {
                        textView.setText(of6.M0(z12 ? 2131742721 : 2131742673, null));
                    } else {
                        textView.setText(of6.M0(z12 ? 2131742722 : 2131742674, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(gy7Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && y65.c(i3).d(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView4 = this.x;
        if (z14) {
            textView4.setText(pgc.a(textView4, of6.M0(2131742631, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i5 = wallettransaction.date;
            textView4.setText(i5 == 0 ? "" : of6.Q(i5));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        af0 af0Var2 = this.b0;
        LinearLayout linearLayout = this.a0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i6 = wtb.y6;
            rtb rtbVar = this.b;
            int v0 = wtb.v0(i6, rtbVar);
            Drawable drawable = this.c0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.c0 = drawable;
            }
            uub.x(this, drawable, i6, rtbVar, PorterDuff.Mode.SRC_IN);
            this.j0 = wtb.b0(ol.M(8.0f), wtb.p1(0.1f, v0));
            qub K = uub.K(0.1f, i6);
            jnb jnbVar = new jnb((byte) 16);
            jnb jnbVar2 = new jnb((byte) 17);
            int i7 = K.a;
            float f = K.d;
            rtb rtbVar2 = this.b;
            int P = uub.P(i7, -1, 2, f, rtbVar2);
            jnbVar2.a(P, this);
            oub w = uub.w(100, this);
            w.c(i7, -1, 2, f, rtbVar2);
            w.n = jnbVar;
            w.o = jnbVar2;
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
                d0b d0bVar = new d0b(af0Var2, wallettransaction.nft.gift, 40, 0.25f);
                d0bVar.K = ol.M(8.0f);
                af0Var2.setImageDrawable(d0bVar);
            } else if (webDocument2 != null) {
                af0Var2.n(cr5.p(a4d.c(webDocument2)), "46_46", po2Var, wallettransaction.nft);
            } else {
                af0Var2.setImageDrawable(po2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String i8 = z15 ? fy7.i(nftitem4.gift) : nftitem4.name;
            TextView textView5 = this.d0;
            textView5.setText(i8);
            textView5.setTypeface(this.k0 ? Typeface.DEFAULT : ol.o());
            Typeface o = this.k0 ? ol.o() : Typeface.DEFAULT;
            TextView textView6 = this.e0;
            textView6.setTypeface(o);
            if (this.k0) {
                textView6.setText(gy7Var2.b());
            } else {
                textView6.setText(of6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742810 : wallettransaction.nft.isUsername() ? 2131742808 : (z15 || wallettransaction.nft.isGift()) ? 2131742812 : 2131742813, null));
            }
        } else {
            linearLayout.setVisibility(8);
            af0Var2.b();
        }
        boolean z16 = (gy7Var2 == null || wallettransaction.nft == null) ? false : true;
        this.l0 = z16;
        setDateBelowNft(z16);
        boolean z17 = gy7Var2 == null ? wallettransaction.nft != null : gy7Var2.d != 0;
        long j = wallettransaction.amount;
        Drawable drawable2 = this.E;
        Drawable drawable3 = this.F;
        TextView textView7 = this.y;
        if (j == 0 && (wallettransaction.key_change || z9)) {
            textView7.setVisibility(8);
        } else if (gy7Var2 != null && gy7Var2.a == 9) {
            textView7.setVisibility(8);
        } else if (z17) {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.h0) {
                textView7.setText(of6.M0(2131742723, null));
            } else {
                textView7.setText(of6.M0(2131742675, null));
            }
        } else {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.h0;
            long abs = Math.abs(gy7Var2 != null ? gy7Var2.e : wallettransaction.amount);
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
        i1d i1dVar = this.G;
        i1dVar.setVisibility(visibility);
        CharSequence text2 = textView7.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView8 = i1dVar.a;
        textView8.setText(text2);
        textView8.setCompoundDrawablesRelative(null, null, null, null);
        i1dVar.b.setImageDrawable(drawable2);
        i1dVar.f = this.T;
        i1dVar.a();
        b(z2, (this.S || this.T) ? 1.0f : 0.0f);
        this.f0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        cyb cybVar = this.r;
        removeCallbacks(cybVar);
        if (this.n) {
            int k = y65.c(this.a).k();
            this.x.setText(k > 0 ? of6.a0(null, null, 2131742589, y65.a(k)) : of6.M0(2131742588, null));
            if (k <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(cybVar, 1000L);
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
        i1d i1dVar = this.G;
        i1dVar.f = false;
        i1dVar.a();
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
        paint.setColor(wtb.j0.getColor());
        paint.setAlpha(Math.round((1.0f - this.K) * wtb.j0.getAlpha()));
        canvas.drawRect(of6.a0 ? 0.0f : ol.M(71.0f), getHeight() - 1, getWidth() - (of6.a0 ? ol.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.l0;
        LinearLayout linearLayout = this.a0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            i1d i1dVar = this.G;
            if (i1dVar.getVisibility() == 0) {
                i1dVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(ol.M(8.0f) + i1dVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // otb
    public final void updateColors() {
        int i = wtb.d6;
        rtb rtbVar = this.b;
        this.J.setColor(wtb.p1(this.K, wtb.v0(i, rtbVar)));
        this.h.setStroke(ol.M(2.0f), wtb.v0(i, rtbVar));
        int i2 = wtb.G6;
        this.s.setTextColor(wtb.v0(i2, rtbVar));
        this.w.setTextColor(wtb.v0(i2, rtbVar));
        int i3 = wtb.z6;
        this.x.setTextColor(wtb.v0(i3, rtbVar));
        int v0 = (!this.g0 || this.S) ? this.h0 ? wtb.v0(wtb.lk, rtbVar) : wtb.v0(i2, rtbVar) : wtb.v0(i3, rtbVar);
        this.G.a.setTextColor(v0);
        this.F.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        int v02 = wtb.v0(wtb.a7, rtbVar);
        LinearLayout linearLayout = this.a0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != v02) {
                shapeDrawable.getPaint().setColor(v02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(wtb.b0(ol.M(10.0f), v02));
        }
        this.d0.setTextColor(wtb.v0(i2, rtbVar));
        if (!this.k0) {
            i2 = i3;
        }
        this.e0.setTextColor(wtb.v0(i2, rtbVar));
    }
}
