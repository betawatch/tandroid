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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class m5c extends FrameLayout implements tqb {
    private final Path E;
    public final GradientDrawable F;
    public float G;
    public float H;
    public qsa I;
    public final lxc J;
    public long K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public TL_wallet.walletTransaction S;
    public final LinearLayout T;
    public final df0 U;
    public Drawable V;
    public final TextView W;
    public final int a;
    public final TextView a0;
    public final wqb b;
    public boolean b0;
    public final rc0 c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final df0 e;
    public boolean e0;
    public final TextView f;
    public ShapeDrawable f0;
    public boolean g0;
    public final TextView h;
    public boolean h0;
    public final TextView n;
    public final TextView r;
    public final Drawable s;
    public final Drawable w;
    public final cyc x;
    public final Paint y;

    public m5c(int i, wqb wqbVar, Context context) {
        super(context);
        this.c = new rc0((wqb) null);
        this.y = new Paint(1);
        this.E = new Path();
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.F = gradientDrawable;
        this.J = new lxc();
        this.a = i;
        this.b = wqbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, dve.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        df0 df0Var = new df0(context);
        this.e = df0Var;
        df0Var.setRoundRadius(hm.L(23.0f));
        addView(df0Var, dve.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, dve.d(-1, -1.0f, op7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, dve.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(hm.n1("fonts/rmedium.ttf"));
        textView.setMaxWidth(hm.L(120.0f));
        TextView m = um8.m(linearLayout2, textView, dve.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.h = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = um8.m(linearLayout2, m, dve.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.n = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, dve.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.T = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, dve.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        df0 df0Var2 = new df0(context);
        this.U = df0Var2;
        df0Var2.setRoundRadius(hm.L(8.0f));
        linearLayout3.addView(df0Var2, dve.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, dve.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.W = textView2;
        um8.v(textView2, 1, 14.0f);
        TextView m3 = um8.m(linearLayout4, textView2, dve.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.a0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, dve.t(-1, -2, 55, 0, 0, 0, 0));
        cyc cycVar = new cyc(context);
        this.x = cycVar;
        this.r = cycVar.a;
        Drawable e = b10.e(context, R.drawable.wallet_gram_small);
        this.s = e;
        e.setBounds(0, 0, hm.L(16.0f), hm.L(16.0f));
        Drawable e2 = b10.e(context, R.drawable.wallet_nft);
        this.w = e2;
        e2.setBounds(0, 0, hm.L(16.0f), hm.L(16.0f));
        linearLayout.addView(cycVar, dve.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable.setCornerRadius(hm.L(16.0f));
        setBackground(gradientDrawable);
        updateColors();
    }

    private void setDateBelowNft(boolean z) {
        View view = this.n;
        LinearLayout linearLayout = (LinearLayout) view.getParent();
        if (linearLayout != null) {
            int indexOfChild = linearLayout.indexOfChild(view);
            View view2 = this.T;
            if ((indexOfChild > linearLayout.indexOfChild(view2)) != z) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                linearLayout.removeView(view);
                linearLayout.addView(view, linearLayout.indexOfChild(view2) + (z ? 1 : 0), layoutParams);
                layoutParams2.topMargin = hm.L(z ? 4.0f : -2.0f);
                layoutParams2.bottomMargin = hm.L(z ? 2.0f : 8.0f);
                layoutParams.topMargin = hm.L(2.0f);
                layoutParams.bottomMargin = hm.L(10.0f);
            }
        }
    }

    private void setIconColor(in5 in5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new h5c(in5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.G = f;
        this.F.setColor(brb.p1(this.G, brb.v0(brb.d6, this.b)));
        c();
        setElevation(hm.L(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.N) {
            f = 0.0f;
        }
        cyc cycVar = this.x;
        cycVar.d = f;
        if (f > 0.0f && cycVar.c == null) {
            evc evcVar = new evc(40, cycVar.getContext(), true);
            cycVar.c = evcVar;
            evcVar.setContinuousRotation(300.0f);
            cycVar.addView(cycVar.c, dve.c(40.0f, 40));
        }
        evc evcVar2 = cycVar.c;
        if (evcVar2 != null && f == 0.0f) {
            evcVar2.setPaused(true);
            cycVar.removeView(cycVar.c);
            cycVar.c = null;
        }
        cycVar.a();
        cycVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(l5c l5cVar, String str) {
        int indexOf;
        String a = l5cVar.a(str);
        Typeface typeface = ztc.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new ztc(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.d6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.a7));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        evc pendingDiamond;
        float e;
        float e2;
        if (z && this.L != null && this.M == f) {
            return;
        }
        this.M = f;
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.L = null;
        }
        if (!z || f != 0.0f || this.G <= 0.0f || isAttachedToWindow()) {
            if (z) {
                float f2 = this.G;
                if (f2 != f) {
                    if (f == 0.0f && f2 > 0.0f && (wallettransaction = this.S) != null && !wallettransaction.failed && (pendingDiamond = getPendingDiamond()) != null) {
                        RectF a = vxc.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        lxc lxcVar = this.J;
                        lxcVar.getClass();
                        float f3 = hm.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = lxcVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = lxcVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (lxcVar.e(0.5f, 1.4f) * (lxcVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = lxcVar.e(60.0f, 240.0f);
                            } else {
                                e = lxcVar.e(0.0f, 6.2831855f);
                                e2 = lxcVar.e(40.0f, 160.0f);
                            }
                            lxcVar.a(centerX, centerY, e, e2 * f3, lxcVar.e(2.2f, 6.5f) * f3, lxcVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.R = !this.Q && this.N;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G, f);
                    this.L = ofFloat;
                    ofFloat.setDuration(260L);
                    this.L.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.L.addUpdateListener(new w1c(this, (byte) 4));
                    this.L.addListener(new ocb(this, (byte) 10));
                    this.L.start();
                    return;
                }
            }
            setPendingProgress(f);
        }
    }

    public final void c() {
        float f = (this.G * 0.035f) + 1.0f;
        setScaleX(((this.H * 0.012f) + 1.0f) * f);
        setScaleY((1.0f - (this.H * 0.04f)) * f);
        setTranslationY(hm.L(4.0f) * this.H);
        float f2 = this.H;
        cyc cycVar = this.x;
        cycVar.e = f2;
        cycVar.a();
    }

    public final void d() {
        qsa qsaVar = this.I;
        if (qsaVar != null) {
            qsaVar.d();
            this.I = null;
        }
        this.H = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        evc pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.R && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.R = false;
            this.Q = true;
            RectF a = vxc.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        lxc lxcVar = this.J;
        lxcVar.c(canvas);
        if (lxcVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.G;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.K;
            int i = brb.Fi;
            wqb wqbVar = this.b;
            int v0 = brb.v0(i, wqbVar);
            Paint paint = this.y;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(brb.v0(brb.d6, wqbVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(hm.L(52.0f), hm.L(51.0f), hm.L(8.0f) * f, paint);
            paint.setColor(v0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(hm.L(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(hm.L(52.0f), hm.L(51.0f), hm.L(7.0f) * f, paint);
            e(canvas, (uptimeMillis % 1000) * 0.36f, hm.L(4.6f) * f);
            e(canvas, ((uptimeMillis % 6000) * 0.06f) + 120.0f, hm.L(3.2f) * f);
            float f3 = (uptimeMillis % 1600) / 1600.0f;
            float width = getWidth() * 0.5f;
            float g = bq1.g(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = g - f4;
            float f6 = g + f4;
            int i2 = 16777215 & v0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, v0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(hm.L(1.5f));
            canvas.drawRoundRect(hm.L(1.0f), hm.L(1.0f), getWidth() - hm.L(1.0f), getHeight() - hm.L(1.0f), hm.L(16.0f), hm.L(16.0f), paint);
            paint.setShader(null);
            if (isAttachedToWindow() && isShown() && getWindowVisibility() == 0) {
                postInvalidateOnAnimation();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.G <= 0.0f || !(view == this.e || view == this.d)) {
            return super.drawChild(canvas, view, j);
        }
        int save = canvas.save();
        this.E.rewind();
        this.E.addCircle(hm.L(52.0f), hm.L(51.0f), hm.L(10.0f) * this.G, Path.Direction.CW);
        canvas.clipPath(this.E, Region.Op.DIFFERENCE);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(hm.L(52.0f), hm.L(51.0f), (((float) Math.cos(radians)) * f2) + hm.L(52.0f), (((float) Math.sin(radians)) * f2) + hm.L(51.0f), this.y);
    }

    public final void f(boolean z) {
        this.P = z;
        cyc cycVar = this.x;
        cycVar.f = z;
        cycVar.a();
        b(!z, (this.O || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public evc getPendingDiamond() {
        return this.x.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, l5c l5cVar, boolean z) {
        long j;
        TextView textView;
        String str;
        int i;
        boolean z2;
        TL_wallet.nftItem nftitem;
        boolean z3;
        long j2;
        TLRPC.WebDocument webDocument;
        int i2 = k5c.b;
        TL_wallet.walletTransaction wallettransaction2 = this.S;
        boolean z4 = wallettransaction2 != null && k5c.j(wallettransaction2, wallettransaction);
        if (!z4) {
            this.P = false;
            this.Q = false;
            this.R = false;
            this.K = SystemClock.uptimeMillis();
            d();
            this.J.a.clear();
        }
        this.S = wallettransaction;
        boolean z5 = wallettransaction.pending;
        this.O = z5 && !wallettransaction.failed;
        boolean z6 = wallettransaction.incoming;
        this.N = (z6 || wallettransaction.key_change || wallettransaction.nft != null) ? false : true;
        this.c0 = z5 || wallettransaction.failed;
        this.d0 = z6;
        ov7 c = ov7.c(wallettransaction);
        if (c != null) {
            boolean z7 = (r9 = c.d) != 0 ? false : false;
            this.d0 = z7;
            this.N = false;
        }
        this.g0 = (c == null || wallettransaction.failed) ? false : true;
        TextView textView2 = this.h;
        textView2.setVisibility(0);
        boolean z8 = wallettransaction.key_change;
        ImageView imageView = this.d;
        df0 df0Var = this.e;
        TextView textView3 = this.f;
        if (z8) {
            df0Var.setVisibility(8);
            setIconColor(in5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView3.setText(nd6.M0(2131742699, null));
            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? nd6.M0(2131742572, null) : l5cVar.a(wallettransaction.peer.address));
            j = 0;
            textView = textView3;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            j = 0;
            boolean z9 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            int i3 = this.a;
            rc0 rc0Var = this.c;
            in5 in5Var = in5.n;
            in5 in5Var2 = in5.c;
            if (z9) {
                TLRPC.User Y1 = ye7.t1(i3).Y1(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (Y1 != null) {
                    df0Var.setVisibility(0);
                    rc0Var.q(Y1);
                    df0Var.g(Y1, rc0Var);
                    String r = nec.r(Y1);
                    textView = textView3;
                    textView.setText(r);
                } else {
                    textView = textView3;
                    df0Var.setVisibility(8);
                    if (!this.d0) {
                        in5Var2 = in5Var;
                    }
                    setIconColor(in5Var2);
                    imageView.setImageResource(this.d0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView.setText(a(l5cVar, wallettransaction.peer.address));
                }
            } else {
                textView = textView3;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (N0 != null) {
                        df0Var.setVisibility(0);
                        rc0Var.p(N0);
                        df0Var.g(N0, rc0Var);
                        textView.setText(N0.title);
                    } else {
                        df0Var.setVisibility(8);
                        if (!this.d0) {
                            in5Var2 = in5Var;
                        }
                        setIconColor(in5Var2);
                        imageView.setImageResource(this.d0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView.setText(!isEmpty ? walletTransactionPeer2.domain : a(l5cVar, walletTransactionPeer2.address));
                    }
                } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                    df0Var.setVisibility(8);
                    if (this.d0) {
                        in5Var2 = in5Var;
                    }
                    setIconColor(in5Var2);
                    imageView.setImageResource(this.d0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView.setText(nd6.M0(2131742584, null));
                } else if (c != null) {
                    df0Var.setVisibility(8);
                    if (c.c) {
                        in5Var2 = in5Var;
                    }
                    setIconColor(in5Var2);
                    imageView.setImageResource(c.b);
                    textView.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? nd6.M0(2131742661, null) : a(l5cVar, wallettransaction.peer.address));
                } else if (walletTransactionPeer instanceof i5c) {
                    df0Var.setVisibility(8);
                    setIconColor(in5Var2);
                    imageView.setImageResource(R.drawable.wallet_transaction_out);
                    textView.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? nd6.M0(2131742572, null) : a(l5cVar, wallettransaction.peer.address));
                } else {
                    int i4 = R.drawable.wallet_transaction_out;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                        TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                        df0Var.setVisibility(8);
                        setIconColor(in5Var2);
                        if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                            imageView.setImageResource(R.drawable.wallet_transaction_walt);
                            textView.setText(nd6.M0(2131742582, null));
                        } else {
                            imageView.setImageResource(R.drawable.wallet_transaction_topup);
                            textView.setText(nd6.M0(2131742583, null));
                        }
                        textView2.setText(z53.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                    } else {
                        df0Var.setVisibility(8);
                        if (!this.d0) {
                            in5Var2 = in5Var;
                        }
                        setIconColor(in5Var2);
                        if (this.d0) {
                            i4 = R.drawable.wallet_transaction_in;
                        }
                        imageView.setImageResource(i4);
                        boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                        if (isEmpty2) {
                            textView.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? nd6.M0(2131742572, null) : a(l5cVar, wallettransaction.peer.address));
                        } else {
                            textView.setText(walletTransactionPeer3.domain);
                        }
                    }
                }
            }
        }
        String str2 = wallettransaction.peer.address;
        CharSequence text = textView.getText();
        Typeface typeface = ztc.x;
        boolean z10 = (text instanceof Spanned) && ((ztc[]) ((Spanned) text).getSpans(0, text.length(), ztc.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView.getText(), l5cVar.a(str2)) && textView.length() > 9;
        this.e0 = z11;
        textView.setSingleLine(!z11);
        textView.setEllipsize((this.e0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView.setMaxWidth((this.e0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : hm.L(120.0f));
        textView.getLayoutParams().height = (this.e0 || z10) ? -2 : hm.L(18.0f);
        textView.requestLayout();
        if (wallettransaction.failed) {
            textView2.setText(nd6.M0(2131742740, null));
        } else if (c == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
            if (walletTransactionPeer4 instanceof i5c) {
                textView2.setText(nd6.M0(2131749244, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer4).own_profile) {
                    if (this.d0) {
                        i = 2131742693;
                        str = null;
                    } else {
                        str = null;
                        i = 2131742692;
                    }
                    textView2.setText(nd6.M0(i, str));
                } else {
                    str = null;
                    TL_wallet.nftItem nftitem2 = wallettransaction.nft;
                    boolean z12 = this.d0;
                    if (nftitem2 != null) {
                        textView2.setText(nd6.M0(z12 ? 2131742703 : 2131742655, null));
                    } else {
                        textView2.setText(nd6.M0(z12 ? 2131742704 : 2131742656, null));
                    }
                }
                z2 = wallettransaction.pending;
                TextView textView4 = this.n;
                if (z2) {
                    int i5 = wallettransaction.date;
                    textView4.setText(i5 == 0 ? "" : nd6.Q(i5));
                } else {
                    textView4.setText(sdc.a(textView4, nd6.M0(2131742613, str)));
                }
                nftitem = wallettransaction.nft;
                df0 df0Var2 = this.U;
                LinearLayout linearLayout = this.T;
                if (nftitem == null) {
                    linearLayout.setVisibility(0);
                    int i6 = brb.y6;
                    wqb wqbVar = this.b;
                    int v0 = brb.v0(i6, wqbVar);
                    Drawable drawable = this.V;
                    if (drawable == null) {
                        drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                        this.V = drawable;
                    }
                    asb.x(this, drawable, i6, wqbVar, PorterDuff.Mode.SRC_IN);
                    this.f0 = brb.b0(hm.L(8.0f), brb.p1(0.1f, v0));
                    wrb K = asb.K(0.1f, i6);
                    okb okbVar = new okb((byte) 15);
                    okb okbVar2 = new okb((byte) 16);
                    int i7 = K.a;
                    float f = K.d;
                    wqb wqbVar2 = this.b;
                    int P = asb.P(i7, -1, 2, f, wqbVar2);
                    okbVar2.a(P, this);
                    urb w = asb.w(100, this);
                    w.c(i7, -1, 2, f, wqbVar2);
                    w.n = okbVar;
                    w.o = okbVar2;
                    w.m = false;
                    w.g = P;
                    go2 go2Var = new go2(this.f0, drawable);
                    TL_wallet.nftItem nftitem3 = wallettransaction.nft;
                    TLRPC.WebDocument webDocument2 = nftitem3.image_small;
                    if (webDocument2 == null && (webDocument = nftitem3.image) != null) {
                        webDocument2 = webDocument;
                    }
                    boolean z13 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
                    if (z13) {
                        df0Var2.b();
                        gxa gxaVar = new gxa(df0Var2, wallettransaction.nft.gift, 40, 0.25f);
                        gxaVar.K = hm.L(8.0f);
                        df0Var2.setImageDrawable(gxaVar);
                    } else if (webDocument2 != null) {
                        df0Var2.n(ep5.p(r0d.c(webDocument2)), "46_46", go2Var, wallettransaction.nft);
                    } else {
                        df0Var2.setImageDrawable(go2Var);
                    }
                    TL_wallet.nftItem nftitem4 = wallettransaction.nft;
                    String i8 = z13 ? nv7.i(nftitem4.gift) : nftitem4.name;
                    TextView textView5 = this.W;
                    textView5.setText(i8);
                    textView5.setTypeface(this.g0 ? Typeface.DEFAULT : hm.o());
                    Typeface o = this.g0 ? hm.o() : Typeface.DEFAULT;
                    TextView textView6 = this.a0;
                    textView6.setTypeface(o);
                    if (this.g0) {
                        textView6.setText(c.b());
                    } else {
                        textView6.setText(nd6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742792 : wallettransaction.nft.isUsername() ? 2131742790 : (z13 || wallettransaction.nft.isGift()) ? 2131742794 : 2131742795, null));
                    }
                } else {
                    linearLayout.setVisibility(8);
                    df0Var2.b();
                }
                boolean z14 = c == null && wallettransaction.nft != null;
                this.h0 = z14;
                setDateBelowNft(z14);
                z3 = c != null ? wallettransaction.nft != null : c.d != 0;
                j2 = wallettransaction.amount;
                Drawable drawable2 = this.s;
                Drawable drawable3 = this.w;
                TextView textView7 = this.r;
                if (j2 != j && wallettransaction.key_change) {
                    textView7.setVisibility(8);
                } else if (c == null && c.a == 9) {
                    textView7.setVisibility(8);
                } else if (z3) {
                    textView7.setVisibility(0);
                    textView7.setCompoundDrawablesRelative(null, null, drawable2, null);
                    boolean z15 = this.d0;
                    long abs = Math.abs(c != null ? c.e : wallettransaction.amount);
                    SpannableStringBuilder u = c.u(c.s(abs, false), 0.78571427f);
                    if (abs != j) {
                        if (z15) {
                            u.insert(0, (CharSequence) "+");
                        } else if (!z15) {
                            u.insert(0, (CharSequence) "–");
                        }
                    }
                    textView7.setText(u);
                } else {
                    textView7.setVisibility(0);
                    textView7.setCompoundDrawablesRelative(null, null, drawable3, null);
                    if (this.d0) {
                        textView7.setText(nd6.M0(2131742705, null));
                    } else {
                        textView7.setText(nd6.M0(2131742657, null));
                    }
                }
                int visibility = textView7.getVisibility();
                cyc cycVar = this.x;
                cycVar.setVisibility(visibility);
                CharSequence text2 = textView7.getText();
                if (z3) {
                    drawable2 = drawable3;
                }
                TextView textView8 = cycVar.a;
                textView8.setText(text2);
                textView8.setCompoundDrawablesRelative(null, null, null, null);
                cycVar.b.setImageDrawable(drawable2);
                cycVar.f = this.P;
                cycVar.a();
                b(z4, (!this.O || this.P) ? 1.0f : 0.0f);
                this.b0 = z;
                updateColors();
                invalidate();
            }
        } else if (wallettransaction.nft != null) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(c.b());
        }
        str = null;
        z2 = wallettransaction.pending;
        TextView textView42 = this.n;
        if (z2) {
        }
        nftitem = wallettransaction.nft;
        df0 df0Var22 = this.U;
        LinearLayout linearLayout2 = this.T;
        if (nftitem == null) {
        }
        if (c == null) {
        }
        this.h0 = z14;
        setDateBelowNft(z14);
        if (c != null) {
        }
        j2 = wallettransaction.amount;
        Drawable drawable22 = this.s;
        Drawable drawable32 = this.w;
        TextView textView72 = this.r;
        if (j2 != j) {
        }
        if (c == null) {
        }
        if (z3) {
        }
        int visibility2 = textView72.getVisibility();
        cyc cycVar2 = this.x;
        cycVar2.setVisibility(visibility2);
        CharSequence text22 = textView72.getText();
        if (z3) {
        }
        TextView textView82 = cycVar2.a;
        textView82.setText(text22);
        textView82.setCompoundDrawablesRelative(null, null, null, null);
        cycVar2.b.setImageDrawable(drawable22);
        cycVar2.f = this.P;
        cycVar2.a();
        b(z4, (!this.O || this.P) ? 1.0f : 0.0f);
        this.b0 = z;
        updateColors();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(true, (this.O || this.P) ? 1.0f : 0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        d();
        this.J.a.clear();
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.L = null;
        }
        this.P = false;
        cyc cycVar = this.x;
        cycVar.f = false;
        cycVar.a();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.b0 || this.G >= 1.0f) {
            return;
        }
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.y;
        paint.setStyle(style);
        paint.setColor(brb.j0.getColor());
        paint.setAlpha(Math.round((1.0f - this.G) * brb.j0.getAlpha()));
        canvas.drawRect(nd6.a0 ? 0.0f : hm.L(71.0f), getHeight() - 1, getWidth() - (nd6.a0 ? hm.L(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.h0;
        LinearLayout linearLayout = this.T;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            cyc cycVar = this.x;
            if (cycVar.getVisibility() == 0) {
                cycVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(hm.L(8.0f) + cycVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // tqb
    public final void updateColors() {
        int i = brb.d6;
        wqb wqbVar = this.b;
        this.F.setColor(brb.p1(this.G, brb.v0(i, wqbVar)));
        int i2 = brb.G6;
        this.f.setTextColor(brb.v0(i2, wqbVar));
        this.h.setTextColor(brb.v0(i2, wqbVar));
        int i3 = brb.z6;
        this.n.setTextColor(brb.v0(i3, wqbVar));
        int v0 = (!this.c0 || this.O) ? this.d0 ? brb.v0(brb.lk, wqbVar) : brb.v0(i2, wqbVar) : brb.v0(i3, wqbVar);
        this.x.a.setTextColor(v0);
        this.w.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        int v02 = brb.v0(brb.a7, wqbVar);
        LinearLayout linearLayout = this.T;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != v02) {
                shapeDrawable.getPaint().setColor(v02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(brb.b0(hm.L(10.0f), v02));
        }
        this.W.setTextColor(brb.v0(i2, wqbVar));
        if (!this.g0) {
            i2 = i3;
        }
        this.a0.setTextColor(brb.v0(i2, wqbVar));
    }
}
