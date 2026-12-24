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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class inc extends FrameLayout implements e8c {
    public final Drawable H;
    public final Drawable I;
    public final tid J;
    public final Paint K;
    private final Path L;
    public final GradientDrawable M;
    public float N;
    public float O;
    public g9b P;
    public final vhd Q;
    public long R;
    public ValueAnimator S;
    public float T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final h8c b;
    public boolean b0;
    public final le0 c;
    public TL_wallet.walletTransaction c0;
    public final ImageView d;
    public final LinearLayout d0;
    public final yg0 e;
    public final yg0 e0;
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
    public final vub r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public inc(int i, h8c h8cVar, Context context) {
        super(context);
        this.c = new le0((h8c) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new vub(this, (byte) 28);
        this.K = new Paint(1);
        this.L = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.M = gradientDrawable2;
        this.Q = new vhd();
        this.a = i;
        this.b = h8cVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, mgf.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        yg0 yg0Var = new yg0(context);
        this.e = yg0Var;
        yg0Var.setRoundRadius(cn.M(23.0f));
        addView(yg0Var, mgf.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, mgf.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, mgf.d(-1, -1.0f, j38.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, mgf.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cn.r1("fonts/rmedium.ttf"));
        textView.setMaxWidth(cn.M(120.0f));
        TextView l = dg9.l(linearLayout2, textView, mgf.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = l;
        l.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        l.setEllipsize(truncateAt);
        l.setIncludeFontPadding(false);
        l.setGravity(16);
        l.setTextSize(1, 13.0f);
        TextView l2 = dg9.l(linearLayout2, l, mgf.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = l2;
        l2.setSingleLine(true);
        l2.setEllipsize(truncateAt);
        l2.setIncludeFontPadding(false);
        l2.setGravity(16);
        l2.setTextSize(1, 13.0f);
        linearLayout2.addView(l2, mgf.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.d0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, mgf.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        yg0 yg0Var2 = new yg0(context);
        this.e0 = yg0Var2;
        yg0Var2.setRoundRadius(cn.M(8.0f));
        linearLayout3.addView(yg0Var2, mgf.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, mgf.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        j19.w(textView2, 1, 14.0f);
        TextView l3 = dg9.l(linearLayout4, textView2, mgf.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.h0 = l3;
        l3.setTextSize(1, 14.0f);
        linearLayout4.addView(l3, mgf.t(-1, -2, 55, 0, 0, 0, 0));
        tid tidVar = new tid(context);
        this.J = tidVar;
        this.y = tidVar.a;
        Drawable e = y50.e(context, R.drawable.wallet_gram_small);
        this.H = e;
        e.setBounds(0, 0, cn.M(16.0f), cn.M(16.0f));
        Drawable e2 = y50.e(context, R.drawable.wallet_nft);
        this.I = e2;
        e2.setBounds(0, 0, cn.M(16.0f), cn.M(16.0f));
        linearLayout.addView(tidVar, mgf.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(cn.M(16.0f));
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
                layoutParams2.topMargin = cn.M(z ? 4.0f : -2.0f);
                layoutParams2.bottomMargin = cn.M(z ? 2.0f : 8.0f);
                layoutParams.topMargin = cn.M(2.0f);
                layoutParams.bottomMargin = cn.M(10.0f);
            }
        }
    }

    private void setIconColor(ay5 ay5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new dnc(ay5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.N = f;
        this.M.setColor(l8c.q1(this.N, l8c.u0(l8c.X5, this.b)));
        c();
        setElevation(cn.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.U) {
            f = 0.0f;
        }
        tid tidVar = this.J;
        tidVar.d = f;
        if (f > 0.0f && tidVar.c == null) {
            ofd ofdVar = new ofd(40, tidVar.getContext(), true);
            tidVar.c = ofdVar;
            ofdVar.setContinuousRotation(300.0f);
            tidVar.addView(tidVar.c, mgf.c(40.0f, 40));
        }
        ofd ofdVar2 = tidVar.c;
        if (ofdVar2 != null && f == 0.0f) {
            ofdVar2.setPaused(true);
            tidVar.removeView(tidVar.c);
            tidVar.c = null;
        }
        tidVar.a();
        tidVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(hnc hncVar, String str) {
        int indexOf;
        String a = hncVar.a(str);
        Typeface typeface = jed.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new jed(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.X5));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.U6));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        ofd pendingDiamond;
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
                        RectF a = gid.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        vhd vhdVar = this.Q;
                        vhdVar.getClass();
                        float f3 = cn.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = vhdVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = vhdVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (vhdVar.e(0.5f, 1.4f) * (vhdVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = vhdVar.e(60.0f, 240.0f);
                            } else {
                                e = vhdVar.e(0.0f, 6.2831855f);
                                e2 = vhdVar.e(40.0f, 160.0f);
                            }
                            vhdVar.a(centerX, centerY, e, e2 * f3, vhdVar.e(2.2f, 6.5f) * f3, vhdVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.b0 = !this.a0 && this.U;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, f);
                    this.S = ofFloat;
                    ofFloat.setDuration(260L);
                    this.S.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.S.addUpdateListener(new usb(this, (byte) 16));
                    this.S.addListener(new qib(this, (byte) 20));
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
        setTranslationY(cn.M(4.0f) * this.O);
        float f2 = this.O;
        tid tidVar = this.J;
        tidVar.e = f2;
        tidVar.a();
    }

    public final void d() {
        g9b g9bVar = this.P;
        if (g9bVar != null) {
            g9bVar.d();
            this.P = null;
        }
        this.O = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ofd pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.b0 && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.b0 = false;
            this.a0 = true;
            RectF a = gid.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.b0(a.centerX(), a.centerY(), 1.5f);
        }
        vhd vhdVar = this.Q;
        vhdVar.c(canvas);
        if (vhdVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.N;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.R;
            int i = l8c.xi;
            h8c h8cVar = this.b;
            int u0 = l8c.u0(i, h8cVar);
            Paint paint = this.K;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(l8c.u0(l8c.X5, h8cVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(cn.M(52.0f), cn.M(51.0f), cn.M(8.0f) * f, paint);
            paint.setColor(u0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(cn.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(cn.M(52.0f), cn.M(51.0f), cn.M(7.0f) * f, paint);
            e(canvas, (uptimeMillis % 1000) * 0.36f, cn.M(4.6f) * f);
            e(canvas, ((uptimeMillis % 6000) * 0.06f) + 120.0f, cn.M(3.2f) * f);
            float f3 = (uptimeMillis % 1600) / 1600.0f;
            float width = getWidth() * 0.5f;
            float g = ds1.g(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = g - f4;
            float f6 = g + f4;
            int i2 = 16777215 & u0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, u0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(cn.M(1.5f));
            canvas.drawRoundRect(cn.M(1.0f), cn.M(1.0f), getWidth() - cn.M(1.0f), getHeight() - cn.M(1.0f), cn.M(16.0f), cn.M(16.0f), paint);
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
        this.L.addCircle(cn.M(52.0f), cn.M(51.0f), cn.M(10.0f) * this.N, Path.Direction.CW);
        canvas.clipPath(this.L, Region.Op.DIFFERENCE);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(cn.M(52.0f), cn.M(51.0f), (((float) Math.cos(radians)) * f2) + cn.M(52.0f), (((float) Math.sin(radians)) * f2) + cn.M(51.0f), this.K);
    }

    public final void f(boolean z) {
        this.W = z;
        tid tidVar = this.J;
        tidVar.f = z;
        tidVar.a();
        b(!z, (this.V || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public ofd getPendingDiamond() {
        return this.J.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, hnc hncVar, boolean z) {
        aa8 aa8Var;
        TextView textView;
        aa8 aa8Var2;
        String str;
        int i;
        TLRPC.WebDocument webDocument;
        int i2 = gnc.b;
        TL_wallet.walletTransaction wallettransaction2 = this.c0;
        boolean z2 = wallettransaction2 != null && gnc.j(wallettransaction2, wallettransaction);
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
        aa8 c = aa8.c(wallettransaction);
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
        yg0 yg0Var = this.e;
        TextView textView3 = this.s;
        if (z6) {
            yg0Var.setVisibility(8);
            setIconColor(ay5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView3.setText(xo6.M0(2131742520, null));
            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? xo6.M0(2131742330, null) : hncVar.a(wallettransaction.peer.address));
            aa8Var2 = c;
            textView = textView2;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            le0 le0Var = this.c;
            ay5 ay5Var = ay5.n;
            ay5 ay5Var2 = ay5.c;
            if (z7) {
                aa8Var = c;
                TLRPC.User a2 = pq7.v1(i3).a2(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (a2 != null) {
                    yg0Var.setVisibility(0);
                    le0Var.q(a2);
                    yg0Var.g(a2, le0Var);
                    textView3.setText(uwc.r(a2));
                } else {
                    yg0Var.setVisibility(8);
                    if (!this.k0) {
                        ay5Var2 = ay5Var;
                    }
                    setIconColor(ay5Var2);
                    imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView3.setText(a(hncVar, wallettransaction.peer.address));
                }
                textView = textView2;
            } else {
                aa8Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    textView = textView2;
                    TLRPC.Chat N0 = pq7.v1(i3).N0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (N0 != null) {
                        yg0Var.setVisibility(0);
                        le0Var.p(N0);
                        yg0Var.g(N0, le0Var);
                        textView3.setText(N0.title);
                    } else {
                        yg0Var.setVisibility(8);
                        if (!this.k0) {
                            ay5Var2 = ay5Var;
                        }
                        setIconColor(ay5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView3.setText(!isEmpty ? walletTransactionPeer2.domain : a(hncVar, walletTransactionPeer2.address));
                    }
                } else {
                    textView = textView2;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        yg0Var.setVisibility(8);
                        if (this.k0) {
                            ay5Var2 = ay5Var;
                        }
                        setIconColor(ay5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView3.setText(xo6.M0(2131742342, null));
                    } else if (aa8Var != null) {
                        yg0Var.setVisibility(8);
                        aa8Var2 = aa8Var;
                        if (aa8Var2.c) {
                            ay5Var2 = ay5Var;
                        }
                        setIconColor(ay5Var2);
                        imageView.setImageResource(aa8Var2.b);
                        textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? xo6.M0(2131742482, null) : a(hncVar, wallettransaction.peer.address));
                    } else {
                        aa8Var2 = aa8Var;
                        if (walletTransactionPeer instanceof enc) {
                            yg0Var.setVisibility(8);
                            setIconColor(ay5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView3.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? xo6.M0(2131742330, null) : a(hncVar, wallettransaction.peer.address));
                        } else {
                            int i4 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                yg0Var.setVisibility(8);
                                setIconColor(ay5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView3.setText(xo6.M0(2131742340, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView3.setText(xo6.M0(2131742341, null));
                                }
                                textView.setText(u93.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionDeposit;
                                this.k0 = !z8;
                                yg0Var.setVisibility(8);
                                if (!z8) {
                                    ay5Var2 = ay5Var;
                                }
                                setIconColor(ay5Var2);
                                if (!z8) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                textView3.setText(xo6.M0(2131742381, null));
                            } else {
                                yg0Var.setVisibility(8);
                                if (!this.k0) {
                                    ay5Var2 = ay5Var;
                                }
                                setIconColor(ay5Var2);
                                if (this.k0) {
                                    i4 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i4);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView3.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? xo6.M0(2131742330, null) : a(hncVar, wallettransaction.peer.address));
                                } else {
                                    textView3.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            aa8Var2 = aa8Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView3.getText();
        Typeface typeface = jed.x;
        boolean z10 = (text instanceof Spanned) && ((jed[]) ((Spanned) text).getSpans(0, text.length(), jed.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView3.getText(), hncVar.a(str2)) && textView3.length() > 9;
        this.l0 = z11;
        textView3.setSingleLine(!z11);
        textView3.setEllipsize((this.l0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView3.setMaxWidth((this.l0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : cn.M(120.0f));
        textView3.getLayoutParams().height = (this.l0 || z10) ? -2 : cn.M(18.0f);
        textView3.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(xo6.M0(2131742561, null));
        } else if (aa8Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof enc) {
                textView.setText(xo6.M0(2131749161, null));
            } else if (z9) {
                TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? xo6.M0(2131742414, null) : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? xo6.M0(2131742384, null) : xo6.M0(2131742368, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.k0) {
                        i = 2131742514;
                        str = null;
                    } else {
                        str = null;
                        i = 2131742513;
                    }
                    textView.setText(xo6.M0(i, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.k0;
                    if (nftitem != null) {
                        textView.setText(xo6.M0(z12 ? 2131742524 : 2131742476, null));
                    } else {
                        textView.setText(xo6.M0(z12 ? 2131742525 : 2131742477, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(aa8Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && lf5.e(i3).g(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView4 = this.x;
        if (z14) {
            textView4.setText(zvc.a(textView4, xo6.M0(2131742433, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i5 = wallettransaction.date;
            textView4.setText(i5 == 0 ? "" : xo6.Q(i5));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        yg0 yg0Var2 = this.e0;
        LinearLayout linearLayout = this.d0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i6 = l8c.s6;
            h8c h8cVar = this.b;
            int u0 = l8c.u0(i6, h8cVar);
            Drawable drawable = this.f0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.f0 = drawable;
            }
            n9c.x(this, drawable, i6, h8cVar, PorterDuff.Mode.SRC_IN);
            this.m0 = l8c.Z(cn.M(8.0f), l8c.q1(0.1f, u0));
            j9c K = n9c.K(0.1f, i6);
            w5c w5cVar = new w5c((byte) 8);
            w5c w5cVar2 = new w5c((byte) 9);
            int i7 = K.a;
            float f = K.d;
            h8c h8cVar2 = this.b;
            int P = n9c.P(i7, -1, 2, f, h8cVar2);
            w5cVar2.d(P, this);
            h9c w = n9c.w(100, this);
            w.c(i7, -1, 2, f, h8cVar2);
            w.n = w5cVar;
            w.o = w5cVar2;
            w.m = false;
            w.g = P;
            sr2 sr2Var = new sr2(this.m0, drawable);
            TL_wallet.nftItem nftitem3 = wallettransaction.nft;
            TLRPC.WebDocument webDocument2 = nftitem3.image_small;
            if (webDocument2 == null && (webDocument = nftitem3.image) != null) {
                webDocument2 = webDocument;
            }
            boolean z15 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
            if (z15) {
                yg0Var2.c();
                aeb aebVar = new aeb(yg0Var2, wallettransaction.nft.gift, 40, 0.25f);
                aebVar.N = cn.M(8.0f);
                yg0Var2.setImageDrawable(aebVar);
            } else if (webDocument2 != null) {
                yg0Var2.m(xz5.p(kld.c(webDocument2)), "46_46", sr2Var, wallettransaction.nft);
            } else {
                yg0Var2.setImageDrawable(sr2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String j = z15 ? z98.j(nftitem4.gift) : nftitem4.name;
            TextView textView5 = this.g0;
            textView5.setText(j);
            textView5.setTypeface(this.n0 ? Typeface.DEFAULT : cn.o());
            Typeface o = this.n0 ? cn.o() : Typeface.DEFAULT;
            TextView textView6 = this.h0;
            textView6.setTypeface(o);
            if (this.n0) {
                textView6.setText(aa8Var2.b());
            } else {
                textView6.setText(xo6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742613 : wallettransaction.nft.isUsername() ? 2131742611 : (z15 || wallettransaction.nft.isGift()) ? 2131742615 : 2131742616, null));
            }
        } else {
            linearLayout.setVisibility(8);
            yg0Var2.c();
        }
        boolean z16 = (aa8Var2 == null || wallettransaction.nft == null) ? false : true;
        this.o0 = z16;
        setDateBelowNft(z16);
        boolean z17 = aa8Var2 == null ? wallettransaction.nft != null : aa8Var2.d != 0;
        long j2 = wallettransaction.amount;
        Drawable drawable2 = this.H;
        Drawable drawable3 = this.I;
        TextView textView7 = this.y;
        if (j2 == 0 && (wallettransaction.key_change || z9)) {
            textView7.setVisibility(8);
        } else if (aa8Var2 != null && aa8Var2.a == 9) {
            textView7.setVisibility(8);
        } else if (z17) {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.k0) {
                textView7.setText(xo6.M0(2131742526, null));
            } else {
                textView7.setText(xo6.M0(2131742478, null));
            }
        } else {
            textView7.setVisibility(0);
            textView7.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.k0;
            long abs = Math.abs(aa8Var2 != null ? aa8Var2.e : wallettransaction.amount);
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
        tid tidVar = this.J;
        tidVar.setVisibility(visibility);
        CharSequence text2 = textView7.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView8 = tidVar.a;
        textView8.setText(text2);
        textView8.setCompoundDrawablesRelative(null, null, null, null);
        tidVar.b.setImageDrawable(drawable2);
        tidVar.f = this.W;
        tidVar.a();
        b(z2, (this.V || this.W) ? 1.0f : 0.0f);
        this.i0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        vub vubVar = this.r;
        removeCallbacks(vubVar);
        if (this.n) {
            int n = lf5.e(this.a).n();
            this.x.setText(n > 0 ? xo6.a0(null, null, 2131742391, lf5.c(n)) : xo6.M0(2131742390, null));
            if (n <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(vubVar, 1000L);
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
        tid tidVar = this.J;
        tidVar.f = false;
        tidVar.a();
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
        paint.setColor(l8c.h0.getColor());
        paint.setAlpha(Math.round((1.0f - this.N) * l8c.h0.getAlpha()));
        canvas.drawRect(xo6.a0 ? 0.0f : cn.M(71.0f), getHeight() - 1, getWidth() - (xo6.a0 ? cn.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.o0;
        LinearLayout linearLayout = this.d0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            tid tidVar = this.J;
            if (tidVar.getVisibility() == 0) {
                tidVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(cn.M(8.0f) + tidVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // e8c
    public final void updateColors() {
        int i = l8c.X5;
        h8c h8cVar = this.b;
        this.M.setColor(l8c.q1(this.N, l8c.u0(i, h8cVar)));
        this.h.setStroke(cn.M(2.0f), l8c.u0(i, h8cVar));
        int i2 = l8c.A6;
        this.s.setTextColor(l8c.u0(i2, h8cVar));
        this.w.setTextColor(l8c.u0(i2, h8cVar));
        int i3 = l8c.t6;
        this.x.setTextColor(l8c.u0(i3, h8cVar));
        int u0 = (!this.j0 || this.V) ? this.k0 ? l8c.u0(l8c.dk, h8cVar) : l8c.u0(i2, h8cVar) : l8c.u0(i3, h8cVar);
        this.J.a.setTextColor(u0);
        this.I.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        int u02 = l8c.u0(l8c.U6, h8cVar);
        LinearLayout linearLayout = this.d0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != u02) {
                shapeDrawable.getPaint().setColor(u02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(l8c.Z(cn.M(10.0f), u02));
        }
        this.g0.setTextColor(l8c.u0(i2, h8cVar));
        if (!this.n0) {
            i2 = i3;
        }
        this.h0.setTextColor(l8c.u0(i2, h8cVar));
    }
}
