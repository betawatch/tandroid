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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class c5c extends FrameLayout implements hqb {
    private final Path E;
    public final GradientDrawable F;
    public float G;
    public float H;
    public hsa I;
    public final bxc J;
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
    public final de0 U;
    public Drawable V;
    public final TextView W;
    public final int a;
    public final TextView a0;
    public final kqb b;
    public boolean b0;
    public final rb0 c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final de0 e;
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
    public final sxc x;
    public final Paint y;

    public c5c(int i, kqb kqbVar, Context context) {
        super(context);
        this.c = new rb0((kqb) null);
        this.y = new Paint(1);
        this.E = new Path();
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.F = gradientDrawable;
        this.J = new bxc();
        this.a = i;
        this.b = kqbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, que.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        de0 de0Var = new de0(context);
        this.e = de0Var;
        de0Var.setRoundRadius(gl.M(23.0f));
        addView(de0Var, que.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, que.d(-1, -1.0f, ep7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, que.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o1("fonts/rmedium.ttf"));
        textView.setMaxWidth(gl.M(120.0f));
        TextView m = km8.m(linearLayout2, textView, que.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.h = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = km8.m(linearLayout2, m, que.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.n = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, que.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.T = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, que.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        de0 de0Var2 = new de0(context);
        this.U = de0Var2;
        de0Var2.setRoundRadius(gl.M(8.0f));
        linearLayout3.addView(de0Var2, que.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, que.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.W = textView2;
        km8.v(textView2, 1, 14.0f);
        TextView m3 = km8.m(linearLayout4, textView2, que.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.a0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, que.t(-1, -2, 55, 0, 0, 0, 0));
        sxc sxcVar = new sxc(context);
        this.x = sxcVar;
        this.r = sxcVar.a;
        Drawable e = b00.e(context, R.drawable.wallet_gram_small);
        this.s = e;
        e.setBounds(0, 0, gl.M(16.0f), gl.M(16.0f));
        Drawable e2 = b00.e(context, R.drawable.wallet_nft);
        this.w = e2;
        e2.setBounds(0, 0, gl.M(16.0f), gl.M(16.0f));
        linearLayout.addView(sxcVar, que.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable.setCornerRadius(gl.M(16.0f));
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
                layoutParams2.topMargin = gl.M(z ? 4.0f : -2.0f);
                layoutParams2.bottomMargin = gl.M(z ? 2.0f : 8.0f);
                layoutParams.topMargin = gl.M(2.0f);
                layoutParams.bottomMargin = gl.M(10.0f);
            }
        }
    }

    private void setIconColor(nm5 nm5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new x4c(nm5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.G = f;
        this.F.setColor(pqb.p1(this.G, pqb.v0(pqb.d6, this.b)));
        c();
        setElevation(gl.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.N) {
            f = 0.0f;
        }
        sxc sxcVar = this.x;
        sxcVar.d = f;
        if (f > 0.0f && sxcVar.c == null) {
            uuc uucVar = new uuc(40, sxcVar.getContext(), true);
            sxcVar.c = uucVar;
            uucVar.setContinuousRotation(300.0f);
            sxcVar.addView(sxcVar.c, que.c(40.0f, 40));
        }
        uuc uucVar2 = sxcVar.c;
        if (uucVar2 != null && f == 0.0f) {
            uucVar2.setPaused(true);
            sxcVar.removeView(sxcVar.c);
            sxcVar.c = null;
        }
        sxcVar.a();
        sxcVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(b5c b5cVar, String str) {
        int indexOf;
        String a = b5cVar.a(str);
        Typeface typeface = ptc.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new ptc(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.d6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.a7));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        uuc pendingDiamond;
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
                    byte b = 8;
                    if (f == 0.0f && f2 > 0.0f && (wallettransaction = this.S) != null && !wallettransaction.failed && (pendingDiamond = getPendingDiamond()) != null) {
                        RectF a = lxc.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        bxc bxcVar = this.J;
                        bxcVar.getClass();
                        float f3 = gl.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = bxcVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = bxcVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (bxcVar.e(0.5f, 1.4f) * (bxcVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = bxcVar.e(60.0f, 240.0f);
                            } else {
                                e = bxcVar.e(0.0f, 6.2831855f);
                                e2 = bxcVar.e(40.0f, 160.0f);
                            }
                            bxcVar.a(centerX, centerY, e, e2 * f3, bxcVar.e(2.2f, 6.5f) * f3, bxcVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.R = !this.Q && this.N;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G, f);
                    this.L = ofFloat;
                    ofFloat.setDuration(260L);
                    this.L.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.L.addUpdateListener(new h2c(this, (byte) 2));
                    this.L.addListener(new epb(this, b));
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
        setTranslationY(gl.M(4.0f) * this.H);
        float f2 = this.H;
        sxc sxcVar = this.x;
        sxcVar.e = f2;
        sxcVar.a();
    }

    public final void d() {
        hsa hsaVar = this.I;
        if (hsaVar != null) {
            hsaVar.d();
            this.I = null;
        }
        this.H = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        uuc pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.R && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.R = false;
            this.Q = true;
            RectF a = lxc.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        bxc bxcVar = this.J;
        bxcVar.c(canvas);
        if (bxcVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.G;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.K;
            int i = pqb.Fi;
            kqb kqbVar = this.b;
            int v0 = pqb.v0(i, kqbVar);
            Paint paint = this.y;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(pqb.v0(pqb.d6, kqbVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(gl.M(52.0f), gl.M(51.0f), gl.M(8.0f) * f, paint);
            paint.setColor(v0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(gl.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(gl.M(52.0f), gl.M(51.0f), gl.M(7.0f) * f, paint);
            e(canvas, (uptimeMillis % 1000) * 0.36f, gl.M(4.6f) * f);
            e(canvas, ((uptimeMillis % 6000) * 0.06f) + 120.0f, gl.M(3.2f) * f);
            float f3 = (uptimeMillis % 1600) / 1600.0f;
            float width = getWidth() * 0.5f;
            float g = dp1.g(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = g - f4;
            float f6 = g + f4;
            int i2 = 16777215 & v0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, v0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(gl.M(1.5f));
            canvas.drawRoundRect(gl.M(1.0f), gl.M(1.0f), getWidth() - gl.M(1.0f), getHeight() - gl.M(1.0f), gl.M(16.0f), gl.M(16.0f), paint);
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
        this.E.addCircle(gl.M(52.0f), gl.M(51.0f), gl.M(10.0f) * this.G, Path.Direction.CW);
        canvas.clipPath(this.E, Region.Op.DIFFERENCE);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(gl.M(52.0f), gl.M(51.0f), (((float) Math.cos(radians)) * f2) + gl.M(52.0f), (((float) Math.sin(radians)) * f2) + gl.M(51.0f), this.y);
    }

    public final void f(boolean z) {
        this.P = z;
        sxc sxcVar = this.x;
        sxcVar.f = z;
        sxcVar.a();
        b(!z, (this.O || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public uuc getPendingDiamond() {
        return this.x.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, b5c b5cVar, boolean z) {
        long j;
        TextView textView;
        String str;
        int i;
        boolean z2;
        TL_wallet.nftItem nftitem;
        boolean z3;
        long j2;
        TLRPC.WebDocument webDocument;
        int i2 = a5c.b;
        TL_wallet.walletTransaction wallettransaction2 = this.S;
        boolean z4 = wallettransaction2 != null && a5c.j(wallettransaction2, wallettransaction);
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
        fv7 c = fv7.c(wallettransaction);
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
        de0 de0Var = this.e;
        TextView textView3 = this.f;
        if (z8) {
            de0Var.setVisibility(8);
            setIconColor(nm5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView3.setText(sc6.M0(2131742723, null));
            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? sc6.M0(2131742596, null) : b5cVar.a(wallettransaction.peer.address));
            j = 0;
            textView = textView3;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            j = 0;
            boolean z9 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            int i3 = this.a;
            rb0 rb0Var = this.c;
            nm5 nm5Var = nm5.n;
            nm5 nm5Var2 = nm5.c;
            if (z9) {
                TLRPC.User X1 = ce7.s1(i3).X1(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (X1 != null) {
                    de0Var.setVisibility(0);
                    rb0Var.q(X1);
                    de0Var.g(X1, rb0Var);
                    String r = cec.r(X1);
                    textView = textView3;
                    textView.setText(r);
                } else {
                    textView = textView3;
                    de0Var.setVisibility(8);
                    if (!this.d0) {
                        nm5Var2 = nm5Var;
                    }
                    setIconColor(nm5Var2);
                    imageView.setImageResource(this.d0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView.setText(a(b5cVar, wallettransaction.peer.address));
                }
            } else {
                textView = textView3;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    TLRPC.Chat M0 = ce7.s1(i3).M0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (M0 != null) {
                        de0Var.setVisibility(0);
                        rb0Var.p(M0);
                        de0Var.g(M0, rb0Var);
                        textView.setText(M0.title);
                    } else {
                        de0Var.setVisibility(8);
                        if (!this.d0) {
                            nm5Var2 = nm5Var;
                        }
                        setIconColor(nm5Var2);
                        imageView.setImageResource(this.d0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView.setText(!isEmpty ? walletTransactionPeer2.domain : a(b5cVar, walletTransactionPeer2.address));
                    }
                } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                    de0Var.setVisibility(8);
                    if (this.d0) {
                        nm5Var2 = nm5Var;
                    }
                    setIconColor(nm5Var2);
                    imageView.setImageResource(this.d0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView.setText(sc6.M0(2131742608, null));
                } else if (c != null) {
                    de0Var.setVisibility(8);
                    if (c.c) {
                        nm5Var2 = nm5Var;
                    }
                    setIconColor(nm5Var2);
                    imageView.setImageResource(c.b);
                    textView.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? sc6.M0(2131742685, null) : a(b5cVar, wallettransaction.peer.address));
                } else if (walletTransactionPeer instanceof y4c) {
                    de0Var.setVisibility(8);
                    setIconColor(nm5Var2);
                    imageView.setImageResource(R.drawable.wallet_transaction_out);
                    textView.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? sc6.M0(2131742596, null) : a(b5cVar, wallettransaction.peer.address));
                } else {
                    int i4 = R.drawable.wallet_transaction_out;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                        TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                        de0Var.setVisibility(8);
                        setIconColor(nm5Var2);
                        if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                            imageView.setImageResource(R.drawable.wallet_transaction_walt);
                            textView.setText(sc6.M0(2131742606, null));
                        } else {
                            imageView.setImageResource(R.drawable.wallet_transaction_topup);
                            textView.setText(sc6.M0(2131742607, null));
                        }
                        textView2.setText(b53.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                    } else {
                        de0Var.setVisibility(8);
                        if (!this.d0) {
                            nm5Var2 = nm5Var;
                        }
                        setIconColor(nm5Var2);
                        if (this.d0) {
                            i4 = R.drawable.wallet_transaction_in;
                        }
                        imageView.setImageResource(i4);
                        boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                        if (isEmpty2) {
                            textView.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? sc6.M0(2131742596, null) : a(b5cVar, wallettransaction.peer.address));
                        } else {
                            textView.setText(walletTransactionPeer3.domain);
                        }
                    }
                }
            }
        }
        String str2 = wallettransaction.peer.address;
        CharSequence text = textView.getText();
        Typeface typeface = ptc.x;
        boolean z10 = (text instanceof Spanned) && ((ptc[]) ((Spanned) text).getSpans(0, text.length(), ptc.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView.getText(), b5cVar.a(str2)) && textView.length() > 9;
        this.e0 = z11;
        textView.setSingleLine(!z11);
        textView.setEllipsize((this.e0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView.setMaxWidth((this.e0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : gl.M(120.0f));
        textView.getLayoutParams().height = (this.e0 || z10) ? -2 : gl.M(18.0f);
        textView.requestLayout();
        if (wallettransaction.failed) {
            textView2.setText(sc6.M0(2131742764, null));
        } else if (c == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
            if (walletTransactionPeer4 instanceof y4c) {
                textView2.setText(sc6.M0(2131749268, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer4).own_profile) {
                    if (this.d0) {
                        i = 2131742717;
                        str = null;
                    } else {
                        str = null;
                        i = 2131742716;
                    }
                    textView2.setText(sc6.M0(i, str));
                } else {
                    str = null;
                    TL_wallet.nftItem nftitem2 = wallettransaction.nft;
                    boolean z12 = this.d0;
                    if (nftitem2 != null) {
                        textView2.setText(sc6.M0(z12 ? 2131742727 : 2131742679, null));
                    } else {
                        textView2.setText(sc6.M0(z12 ? 2131742728 : 2131742680, null));
                    }
                }
                z2 = wallettransaction.pending;
                TextView textView4 = this.n;
                if (z2) {
                    int i5 = wallettransaction.date;
                    textView4.setText(i5 == 0 ? "" : sc6.Q(i5));
                } else {
                    textView4.setText(hdc.a(textView4, sc6.M0(2131742637, str)));
                }
                nftitem = wallettransaction.nft;
                de0 de0Var2 = this.U;
                LinearLayout linearLayout = this.T;
                if (nftitem == null) {
                    linearLayout.setVisibility(0);
                    int i6 = pqb.y6;
                    kqb kqbVar = this.b;
                    int v0 = pqb.v0(i6, kqbVar);
                    Drawable drawable = this.V;
                    if (drawable == null) {
                        drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                        this.V = drawable;
                    }
                    nrb.x(this, drawable, i6, kqbVar, PorterDuff.Mode.SRC_IN);
                    this.f0 = pqb.b0(gl.M(8.0f), pqb.p1(0.1f, v0));
                    jrb K = nrb.K(0.1f, i6);
                    wtb wtbVar = new wtb((byte) 6);
                    wtb wtbVar2 = new wtb((byte) 7);
                    int i7 = K.a;
                    float f = K.d;
                    kqb kqbVar2 = this.b;
                    int P = nrb.P(i7, -1, 2, f, kqbVar2);
                    wtbVar2.d(P, this);
                    hrb w = nrb.w(100, this);
                    w.c(i7, -1, 2, f, kqbVar2);
                    w.n = wtbVar;
                    w.o = wtbVar2;
                    w.m = false;
                    w.g = P;
                    in2 in2Var = new in2(this.f0, drawable);
                    TL_wallet.nftItem nftitem3 = wallettransaction.nft;
                    TLRPC.WebDocument webDocument2 = nftitem3.image_small;
                    if (webDocument2 == null && (webDocument = nftitem3.image) != null) {
                        webDocument2 = webDocument;
                    }
                    boolean z13 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
                    if (z13) {
                        de0Var2.b();
                        ywa ywaVar = new ywa(de0Var2, wallettransaction.nft.gift, 40, 0.25f);
                        ywaVar.K = gl.M(8.0f);
                        de0Var2.setImageDrawable(ywaVar);
                    } else if (webDocument2 != null) {
                        de0Var2.n(io5.p(g0d.c(webDocument2)), "46_46", in2Var, wallettransaction.nft);
                    } else {
                        de0Var2.setImageDrawable(in2Var);
                    }
                    TL_wallet.nftItem nftitem4 = wallettransaction.nft;
                    String i8 = z13 ? ev7.i(nftitem4.gift) : nftitem4.name;
                    TextView textView5 = this.W;
                    textView5.setText(i8);
                    textView5.setTypeface(this.g0 ? Typeface.DEFAULT : gl.o());
                    Typeface o = this.g0 ? gl.o() : Typeface.DEFAULT;
                    TextView textView6 = this.a0;
                    textView6.setTypeface(o);
                    if (this.g0) {
                        textView6.setText(c.b());
                    } else {
                        textView6.setText(sc6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742816 : wallettransaction.nft.isUsername() ? 2131742814 : (z13 || wallettransaction.nft.isGift()) ? 2131742818 : 2131742819, null));
                    }
                } else {
                    linearLayout.setVisibility(8);
                    de0Var2.b();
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
                        textView7.setText(sc6.M0(2131742729, null));
                    } else {
                        textView7.setText(sc6.M0(2131742681, null));
                    }
                }
                int visibility = textView7.getVisibility();
                sxc sxcVar = this.x;
                sxcVar.setVisibility(visibility);
                CharSequence text2 = textView7.getText();
                if (z3) {
                    drawable2 = drawable3;
                }
                TextView textView8 = sxcVar.a;
                textView8.setText(text2);
                textView8.setCompoundDrawablesRelative(null, null, null, null);
                sxcVar.b.setImageDrawable(drawable2);
                sxcVar.f = this.P;
                sxcVar.a();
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
        de0 de0Var22 = this.U;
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
        sxc sxcVar2 = this.x;
        sxcVar2.setVisibility(visibility2);
        CharSequence text22 = textView72.getText();
        if (z3) {
        }
        TextView textView82 = sxcVar2.a;
        textView82.setText(text22);
        textView82.setCompoundDrawablesRelative(null, null, null, null);
        sxcVar2.b.setImageDrawable(drawable22);
        sxcVar2.f = this.P;
        sxcVar2.a();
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
        sxc sxcVar = this.x;
        sxcVar.f = false;
        sxcVar.a();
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
        paint.setColor(pqb.j0.getColor());
        paint.setAlpha(Math.round((1.0f - this.G) * pqb.j0.getAlpha()));
        canvas.drawRect(sc6.a0 ? 0.0f : gl.M(71.0f), getHeight() - 1, getWidth() - (sc6.a0 ? gl.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.h0;
        LinearLayout linearLayout = this.T;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            sxc sxcVar = this.x;
            if (sxcVar.getVisibility() == 0) {
                sxcVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(gl.M(8.0f) + sxcVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // hqb
    public final void updateColors() {
        int i = pqb.d6;
        kqb kqbVar = this.b;
        this.F.setColor(pqb.p1(this.G, pqb.v0(i, kqbVar)));
        int i2 = pqb.G6;
        this.f.setTextColor(pqb.v0(i2, kqbVar));
        this.h.setTextColor(pqb.v0(i2, kqbVar));
        int i3 = pqb.z6;
        this.n.setTextColor(pqb.v0(i3, kqbVar));
        int v0 = (!this.c0 || this.O) ? this.d0 ? pqb.v0(pqb.lk, kqbVar) : pqb.v0(i2, kqbVar) : pqb.v0(i3, kqbVar);
        this.x.a.setTextColor(v0);
        this.w.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        int v02 = pqb.v0(pqb.a7, kqbVar);
        LinearLayout linearLayout = this.T;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != v02) {
                shapeDrawable.getPaint().setColor(v02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(pqb.b0(gl.M(10.0f), v02));
        }
        this.W.setTextColor(pqb.v0(i2, kqbVar));
        if (!this.g0) {
            i2 = i3;
        }
        this.a0.setTextColor(pqb.v0(i2, kqbVar));
    }
}
