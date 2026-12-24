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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class jfc extends FrameLayout implements h0c {
    public final Drawable E;
    public final Drawable F;
    public final e9d G;
    public final Paint H;
    private final Path I;
    public final GradientDrawable J;
    public float K;
    public float L;
    public l1b M;
    public final g8d N;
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
    public final k0c b;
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
    public final eyb r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public jfc(int i, k0c k0cVar, Context context) {
        super(context);
        this.c = new ad0((k0c) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new eyb(this, (byte) 17);
        this.H = new Paint(1);
        this.I = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.J = gradientDrawable2;
        this.N = new g8d();
        this.a = i;
        this.b = k0cVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, n6f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(23.0f));
        addView(mf0Var, n6f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, n6f.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, n6f.d(-1, -1.0f, xw7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, n6f.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.r1("fonts/rmedium.ttf"));
        textView.setMaxWidth(bm.M(120.0f));
        TextView j = nu9.j(linearLayout2, textView, n6f.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = j;
        j.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        j.setEllipsize(truncateAt);
        j.setIncludeFontPadding(false);
        j.setGravity(16);
        j.setTextSize(1, 13.0f);
        TextView j2 = nu9.j(linearLayout2, j, n6f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = j2;
        j2.setSingleLine(true);
        j2.setEllipsize(truncateAt);
        j2.setIncludeFontPadding(false);
        j2.setGravity(16);
        j2.setTextSize(1, 13.0f);
        linearLayout2.addView(j2, n6f.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.a0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, n6f.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        mf0 mf0Var2 = new mf0(context);
        this.b0 = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(8.0f));
        linearLayout3.addView(mf0Var2, n6f.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, n6f.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        vu8.w(textView2, 1, 14.0f);
        TextView j3 = nu9.j(linearLayout4, textView2, n6f.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.e0 = j3;
        j3.setTextSize(1, 14.0f);
        linearLayout4.addView(j3, n6f.t(-1, -2, 55, 0, 0, 0, 0));
        e9d e9dVar = new e9d(context);
        this.G = e9dVar;
        this.y = e9dVar.a;
        Drawable e = o40.e(context, R.drawable.wallet_gram_small);
        this.E = e;
        e.setBounds(0, 0, bm.M(16.0f), bm.M(16.0f));
        Drawable e2 = o40.e(context, R.drawable.wallet_nft);
        this.F = e2;
        e2.setBounds(0, 0, bm.M(16.0f), bm.M(16.0f));
        linearLayout.addView(e9dVar, n6f.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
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

    private void setIconColor(ms5 ms5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new efc(ms5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.K = f;
        this.J.setColor(p0c.p1(this.K, p0c.u0(p0c.X5, this.b)));
        c();
        setElevation(bm.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.R) {
            f = 0.0f;
        }
        e9d e9dVar = this.G;
        e9dVar.d = f;
        if (f > 0.0f && e9dVar.c == null) {
            y5d y5dVar = new y5d(40, e9dVar.getContext(), true);
            e9dVar.c = y5dVar;
            y5dVar.setContinuousRotation(300.0f);
            e9dVar.addView(e9dVar.c, n6f.c(40.0f, 40));
        }
        y5d y5dVar2 = e9dVar.c;
        if (y5dVar2 != null && f == 0.0f) {
            y5dVar2.setPaused(true);
            e9dVar.removeView(e9dVar.c);
            e9dVar.c = null;
        }
        e9dVar.a();
        e9dVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(ifc ifcVar, String str) {
        int indexOf;
        String a = ifcVar.a(str);
        Typeface typeface = t4d.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new t4d(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.X5));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.U6));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        y5d pendingDiamond;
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
                        RectF a = q8d.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        g8d g8dVar = this.N;
                        g8dVar.getClass();
                        float f3 = bm.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = g8dVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = g8dVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (g8dVar.e(0.5f, 1.4f) * (g8dVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = g8dVar.e(60.0f, 240.0f);
                            } else {
                                e = g8dVar.e(0.0f, 6.2831855f);
                                e2 = g8dVar.e(40.0f, 160.0f);
                            }
                            g8dVar.a(centerX, centerY, e, e2 * f3, g8dVar.e(2.2f, 6.5f) * f3, g8dVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.V = !this.U && this.R;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, f);
                    this.P = ofFloat;
                    ofFloat.setDuration(260L);
                    this.P.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.P.addUpdateListener(new wlb(this, (byte) 14));
                    this.P.addListener(new eeb(this, (byte) 18));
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
        e9d e9dVar = this.G;
        e9dVar.e = f2;
        e9dVar.a();
    }

    public final void d() {
        l1b l1bVar = this.M;
        if (l1bVar != null) {
            l1bVar.d();
            this.M = null;
        }
        this.L = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        y5d pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.V && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.V = false;
            this.U = true;
            RectF a = q8d.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.b0(a.centerX(), a.centerY(), 1.5f);
        }
        g8d g8dVar = this.N;
        g8dVar.c(canvas);
        if (g8dVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.K;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.O;
            int i = p0c.xi;
            k0c k0cVar = this.b;
            int u0 = p0c.u0(i, k0cVar);
            Paint paint = this.H;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(p0c.u0(p0c.X5, k0cVar));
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
            float j = xr1.j(width, 2.0f, getWidth(), f3, -width);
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
        e9d e9dVar = this.G;
        e9dVar.f = z;
        e9dVar.a();
        b(!z, (this.S || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public y5d getPendingDiamond() {
        return this.G.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, ifc ifcVar, boolean z) {
        m38 m38Var;
        TextView textView;
        m38 m38Var2;
        String str;
        int i;
        TLRPC.WebDocument webDocument;
        int i2 = hfc.b;
        TL_wallet.walletTransaction wallettransaction2 = this.W;
        boolean z2 = wallettransaction2 != null && hfc.j(wallettransaction2, wallettransaction);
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
        m38 c = m38.c(wallettransaction);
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
            setIconColor(ms5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView3.setText(wi6.M0(2131742551, null));
            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? wi6.M0(2131742361, null) : ifcVar.a(wallettransaction.peer.address));
            m38Var2 = c;
            textView = textView2;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            ad0 ad0Var = this.c;
            ms5 ms5Var = ms5.n;
            ms5 ms5Var2 = ms5.c;
            if (z7) {
                m38Var = c;
                TLRPC.User Z1 = pk7.u1(i3).Z1(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (Z1 != null) {
                    mf0Var.setVisibility(0);
                    ad0Var.q(Z1);
                    mf0Var.g(Z1, ad0Var);
                    textView3.setText(moc.r(Z1));
                } else {
                    mf0Var.setVisibility(8);
                    if (!this.h0) {
                        ms5Var2 = ms5Var;
                    }
                    setIconColor(ms5Var2);
                    imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView3.setText(a(ifcVar, wallettransaction.peer.address));
                }
                textView = textView2;
            } else {
                m38Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    textView = textView2;
                    TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (M0 != null) {
                        mf0Var.setVisibility(0);
                        ad0Var.p(M0);
                        mf0Var.g(M0, ad0Var);
                        textView3.setText(M0.title);
                    } else {
                        mf0Var.setVisibility(8);
                        if (!this.h0) {
                            ms5Var2 = ms5Var;
                        }
                        setIconColor(ms5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView3.setText(!isEmpty ? walletTransactionPeer2.domain : a(ifcVar, walletTransactionPeer2.address));
                    }
                } else {
                    textView = textView2;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        mf0Var.setVisibility(8);
                        if (this.h0) {
                            ms5Var2 = ms5Var;
                        }
                        setIconColor(ms5Var2);
                        imageView.setImageResource(this.h0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView3.setText(wi6.M0(2131742373, null));
                    } else if (m38Var != null) {
                        mf0Var.setVisibility(8);
                        m38Var2 = m38Var;
                        if (m38Var2.c) {
                            ms5Var2 = ms5Var;
                        }
                        setIconColor(ms5Var2);
                        imageView.setImageResource(m38Var2.b);
                        textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? wi6.M0(2131742513, null) : a(ifcVar, wallettransaction.peer.address));
                    } else {
                        m38Var2 = m38Var;
                        if (walletTransactionPeer instanceof ffc) {
                            mf0Var.setVisibility(8);
                            setIconColor(ms5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? wi6.M0(2131742361, null) : a(ifcVar, wallettransaction.peer.address));
                        } else {
                            int i4 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                mf0Var.setVisibility(8);
                                setIconColor(ms5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView3.setText(wi6.M0(2131742371, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView3.setText(wi6.M0(2131742372, null));
                                }
                                textView.setText(i73.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionDeposit;
                                this.h0 = !z8;
                                mf0Var.setVisibility(8);
                                if (!z8) {
                                    ms5Var2 = ms5Var;
                                }
                                setIconColor(ms5Var2);
                                if (!z8) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                textView3.setText(wi6.M0(2131742412, null));
                            } else {
                                mf0Var.setVisibility(8);
                                if (!this.h0) {
                                    ms5Var2 = ms5Var;
                                }
                                setIconColor(ms5Var2);
                                if (this.h0) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView3.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? wi6.M0(2131742361, null) : a(ifcVar, wallettransaction.peer.address));
                                } else {
                                    textView3.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            m38Var2 = m38Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView3.getText();
        Typeface typeface = t4d.x;
        boolean z10 = (text instanceof Spanned) && ((t4d[]) ((Spanned) text).getSpans(0, text.length(), t4d.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView3.getText(), ifcVar.a(str2)) && textView3.length() > 9;
        this.i0 = z11;
        textView3.setSingleLine(!z11);
        textView3.setEllipsize((this.i0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView3.setMaxWidth((this.i0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : bm.M(120.0f));
        textView3.getLayoutParams().height = (this.i0 || z10) ? -2 : bm.M(18.0f);
        textView3.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(wi6.M0(2131742592, null));
        } else if (m38Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof ffc) {
                textView.setText(wi6.M0(2131749194, null));
            } else if (z9) {
                TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? wi6.M0(2131742445, null) : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? wi6.M0(2131742415, null) : wi6.M0(2131742399, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.h0) {
                        i = 2131742545;
                        str = null;
                    } else {
                        str = null;
                        i = 2131742544;
                    }
                    textView.setText(wi6.M0(i, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.h0;
                    if (nftitem != null) {
                        textView.setText(wi6.M0(z12 ? 2131742555 : 2131742507, null));
                    } else {
                        textView.setText(wi6.M0(z12 ? 2131742556 : 2131742508, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(m38Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && u95.e(i3).g(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView4 = this.x;
        if (z14) {
            textView4.setText(rnc.a(textView4, wi6.M0(2131742464, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i5 = wallettransaction.date;
            textView4.setText(i5 == 0 ? "" : wi6.Q(i5));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        mf0 mf0Var2 = this.b0;
        LinearLayout linearLayout = this.a0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i6 = p0c.s6;
            k0c k0cVar = this.b;
            int u0 = p0c.u0(i6, k0cVar);
            Drawable drawable = this.c0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.c0 = drawable;
            }
            r1c.x(this, drawable, i6, k0cVar, PorterDuff.Mode.SRC_IN);
            this.j0 = p0c.Z(bm.M(8.0f), p0c.p1(0.1f, u0));
            n1c K = r1c.K(0.1f, i6);
            cub cubVar = new cub((byte) 26);
            cub cubVar2 = new cub((byte) 27);
            int i7 = K.a;
            float f = K.d;
            k0c k0cVar2 = this.b;
            int P = r1c.P(i7, -1, 2, f, k0cVar2);
            cubVar2.d(P, this);
            l1c w = r1c.w(100, this);
            w.c(i7, -1, 2, f, k0cVar2);
            w.n = cubVar;
            w.o = cubVar2;
            w.m = false;
            w.g = P;
            jp2 jp2Var = new jp2(this.j0, drawable);
            TL_wallet.nftItem nftitem3 = wallettransaction.nft;
            TLRPC.WebDocument webDocument2 = nftitem3.image_small;
            if (webDocument2 == null && (webDocument = nftitem3.image) != null) {
                webDocument2 = webDocument;
            }
            boolean z15 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
            if (z15) {
                mf0Var2.c();
                c6b c6bVar = new c6b(mf0Var2, wallettransaction.nft.gift, 40, 0.25f);
                c6bVar.K = bm.M(8.0f);
                mf0Var2.setImageDrawable(c6bVar);
            } else if (webDocument2 != null) {
                mf0Var2.n(gu5.p(vbd.c(webDocument2)), "46_46", jp2Var, wallettransaction.nft);
            } else {
                mf0Var2.setImageDrawable(jp2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String j = z15 ? l38.j(nftitem4.gift) : nftitem4.name;
            TextView textView5 = this.d0;
            textView5.setText(j);
            textView5.setTypeface(this.k0 ? Typeface.DEFAULT : bm.o());
            Typeface o = this.k0 ? bm.o() : Typeface.DEFAULT;
            TextView textView6 = this.e0;
            textView6.setTypeface(o);
            if (this.k0) {
                textView6.setText(m38Var2.b());
            } else {
                textView6.setText(wi6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742644 : wallettransaction.nft.isUsername() ? 2131742642 : (z15 || wallettransaction.nft.isGift()) ? 2131742646 : 2131742647, null));
            }
        } else {
            linearLayout.setVisibility(8);
            mf0Var2.c();
        }
        boolean z16 = (m38Var2 == null || wallettransaction.nft == null) ? false : true;
        this.l0 = z16;
        setDateBelowNft(z16);
        boolean z17 = m38Var2 == null ? wallettransaction.nft != null : m38Var2.d != 0;
        long j2 = wallettransaction.amount;
        Drawable drawable2 = this.E;
        Drawable drawable3 = this.F;
        TextView textView7 = this.y;
        if (j2 == 0 && (wallettransaction.key_change || z9)) {
            textView7.setVisibility(8);
        } else if (m38Var2 != null && m38Var2.a == 9) {
            textView7.setVisibility(8);
        } else if (z17) {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.h0) {
                textView7.setText(wi6.M0(2131742557, null));
            } else {
                textView7.setText(wi6.M0(2131742509, null));
            }
        } else {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.h0;
            long abs = Math.abs(m38Var2 != null ? m38Var2.e : wallettransaction.amount);
            SpannableStringBuilder w2 = c.w(c.u(abs, false), 0.78571427f);
            if (abs != 0) {
                if (z18) {
                    w2.insert(0, (CharSequence) "+");
                } else if (!z18) {
                    w2.insert(0, (CharSequence) "–");
                }
            }
            textView7.setText(w2);
        }
        int visibility = textView7.getVisibility();
        e9d e9dVar = this.G;
        e9dVar.setVisibility(visibility);
        CharSequence text2 = textView7.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView8 = e9dVar.a;
        textView8.setText(text2);
        textView8.setCompoundDrawablesRelative(null, null, null, null);
        e9dVar.b.setImageDrawable(drawable2);
        e9dVar.f = this.T;
        e9dVar.a();
        b(z2, (this.S || this.T) ? 1.0f : 0.0f);
        this.f0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        eyb eybVar = this.r;
        removeCallbacks(eybVar);
        if (this.n) {
            int n = u95.e(this.a).n();
            this.x.setText(n > 0 ? wi6.a0(null, null, 2131742422, u95.c(n)) : wi6.M0(2131742421, null));
            if (n <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(eybVar, 1000L);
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
        e9d e9dVar = this.G;
        e9dVar.f = false;
        e9dVar.a();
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
        paint.setColor(p0c.h0.getColor());
        paint.setAlpha(Math.round((1.0f - this.K) * p0c.h0.getAlpha()));
        canvas.drawRect(wi6.a0 ? 0.0f : bm.M(71.0f), getHeight() - 1, getWidth() - (wi6.a0 ? bm.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.l0;
        LinearLayout linearLayout = this.a0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            e9d e9dVar = this.G;
            if (e9dVar.getVisibility() == 0) {
                e9dVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(bm.M(8.0f) + e9dVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // h0c
    public final void updateColors() {
        int i = p0c.X5;
        k0c k0cVar = this.b;
        this.J.setColor(p0c.p1(this.K, p0c.u0(i, k0cVar)));
        this.h.setStroke(bm.M(2.0f), p0c.u0(i, k0cVar));
        int i2 = p0c.A6;
        this.s.setTextColor(p0c.u0(i2, k0cVar));
        this.w.setTextColor(p0c.u0(i2, k0cVar));
        int i3 = p0c.t6;
        this.x.setTextColor(p0c.u0(i3, k0cVar));
        int u0 = (!this.g0 || this.S) ? this.h0 ? p0c.u0(p0c.dk, k0cVar) : p0c.u0(i2, k0cVar) : p0c.u0(i3, k0cVar);
        this.G.a.setTextColor(u0);
        this.F.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        int u02 = p0c.u0(p0c.U6, k0cVar);
        LinearLayout linearLayout = this.a0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != u02) {
                shapeDrawable.getPaint().setColor(u02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(p0c.Z(bm.M(10.0f), u02));
        }
        this.d0.setTextColor(p0c.u0(i2, k0cVar));
        if (!this.k0) {
            i2 = i3;
        }
        this.e0.setTextColor(p0c.u0(i2, k0cVar));
    }
}
