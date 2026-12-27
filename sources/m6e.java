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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class m6e extends FrameLayout implements hrd {
    public final Drawable H;
    public final Drawable I;
    public final b2f J;
    public final Paint K;
    private final Path L;
    public final GradientDrawable M;
    public float N;
    public float O;
    public z8b P;
    public final e1f Q;
    public long R;
    public ValueAnimator S;
    public float T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final krd b;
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
    public final oub r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public m6e(int i, krd krdVar, Context context) {
        super(context);
        this.c = new je0((krd) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new oub(this, (byte) 28);
        this.K = new Paint(1);
        this.L = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.M = gradientDrawable2;
        this.Q = new e1f();
        this.a = i;
        this.b = krdVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, tzg.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        vg0Var.setRoundRadius(an.M(23.0f));
        addView(vg0Var, tzg.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_mini_autodelete_timer);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, tzg.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, tzg.d(-1, -1.0f, e38.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, tzg.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.r1("fonts/rmedium.ttf"));
        textView.setMaxWidth(an.M(120.0f));
        TextView l = de9.l(linearLayout2, textView, tzg.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = l;
        l.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        l.setEllipsize(truncateAt);
        l.setIncludeFontPadding(false);
        l.setGravity(16);
        l.setTextSize(1, 13.0f);
        TextView l2 = de9.l(linearLayout2, l, tzg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = l2;
        l2.setSingleLine(true);
        l2.setEllipsize(truncateAt);
        l2.setIncludeFontPadding(false);
        l2.setGravity(16);
        l2.setTextSize(1, 13.0f);
        linearLayout2.addView(l2, tzg.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.d0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, tzg.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        vg0 vg0Var2 = new vg0(context);
        this.e0 = vg0Var2;
        vg0Var2.setRoundRadius(an.M(8.0f));
        linearLayout3.addView(vg0Var2, tzg.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, tzg.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        g19.w(textView2, 1, 14.0f);
        TextView l3 = de9.l(linearLayout4, textView2, tzg.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.h0 = l3;
        l3.setTextSize(1, 14.0f);
        linearLayout4.addView(l3, tzg.t(-1, -2, 55, 0, 0, 0, 0));
        b2f b2fVar = new b2f(context);
        this.J = b2fVar;
        this.y = b2fVar.a;
        Drawable e = w50.e(context, R.drawable.wallet_gram_small);
        this.H = e;
        e.setBounds(0, 0, an.M(16.0f), an.M(16.0f));
        Drawable e2 = w50.e(context, R.drawable.wallet_nft);
        this.I = e2;
        e2.setBounds(0, 0, an.M(16.0f), an.M(16.0f));
        linearLayout.addView(b2fVar, tzg.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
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

    private void setIconColor(rx5 rx5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new h6e(rx5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.N = f;
        this.M.setColor(ord.q1(this.N, ord.u0(ord.X5, this.b)));
        c();
        setElevation(an.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.U) {
            f = 0.0f;
        }
        b2f b2fVar = this.J;
        b2fVar.d = f;
        if (f > 0.0f && b2fVar.c == null) {
            vye vyeVar = new vye(40, b2fVar.getContext(), true);
            b2fVar.c = vyeVar;
            vyeVar.setContinuousRotation(300.0f);
            b2fVar.addView(b2fVar.c, tzg.c(40.0f, 40));
        }
        vye vyeVar2 = b2fVar.c;
        if (vyeVar2 != null && f == 0.0f) {
            vyeVar2.setPaused(true);
            b2fVar.removeView(b2fVar.c);
            b2fVar.c = null;
        }
        b2fVar.a();
        b2fVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(l6e l6eVar, String str) {
        int indexOf;
        String a = l6eVar.a(str);
        Typeface typeface = qxe.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new qxe(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.X5));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.U6));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        vye pendingDiamond;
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
                        RectF a = o1f.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        e1f e1fVar = this.Q;
                        e1fVar.getClass();
                        float f3 = an.p;
                        for (int i = 0; i < 56; i++) {
                            int i2 = i % 10;
                            if (i2 <= 6) {
                                e = e1fVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = e1fVar.e(140.0f, 560.0f);
                            } else if (i2 <= 8) {
                                e = (e1fVar.e(0.5f, 1.4f) * (e1fVar.b.nextBoolean() ? 1 : -1)) + 3.1415927f;
                                e2 = e1fVar.e(60.0f, 240.0f);
                            } else {
                                e = e1fVar.e(0.0f, 6.2831855f);
                                e2 = e1fVar.e(40.0f, 160.0f);
                            }
                            e1fVar.a(centerX, centerY, e, e2 * f3, e1fVar.e(2.2f, 6.5f) * f3, e1fVar.e(0.8f, 1.4f), 2.4f);
                        }
                        this.b0 = !this.a0 && this.U;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, f);
                    this.S = ofFloat;
                    ofFloat.setDuration(260L);
                    this.S.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.S.addUpdateListener(new yrb(this, (byte) 17));
                    this.S.addListener(new wcb(this, (byte) 21));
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
        b2f b2fVar = this.J;
        b2fVar.e = f2;
        b2fVar.a();
    }

    public final void d() {
        z8b z8bVar = this.P;
        if (z8bVar != null) {
            z8bVar.d();
            this.P = null;
        }
        this.O = 0.0f;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vye pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.b0 && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.b0 = false;
            this.a0 = true;
            RectF a = o1f.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.b0(a.centerX(), a.centerY(), 1.5f);
        }
        e1f e1fVar = this.Q;
        e1fVar.c(canvas);
        if (e1fVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.N;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.R;
            int i = ord.xi;
            krd krdVar = this.b;
            int u0 = ord.u0(i, krdVar);
            Paint paint = this.K;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(ord.u0(ord.X5, krdVar));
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
            float g = xr1.g(width, 2.0f, getWidth(), f3, -width);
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
        b2f b2fVar = this.J;
        b2fVar.f = z;
        b2fVar.a();
        b(!z, (this.V || z) ? 1.0f : 0.0f);
    }

    public final /* synthetic */ void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public vye getPendingDiamond() {
        return this.J.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TL_wallet.walletTransaction wallettransaction, l6e l6eVar, boolean z) {
        v98 v98Var;
        int i;
        v98 v98Var2;
        String str;
        int i2;
        TLRPC.WebDocument webDocument;
        int i3 = k6e.b;
        TL_wallet.walletTransaction wallettransaction2 = this.c0;
        boolean z2 = wallettransaction2 != null && k6e.j(wallettransaction2, wallettransaction);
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
        v98 c = v98.c(wallettransaction);
        if (c != null) {
            boolean z5 = (r9 = c.d) != 0 ? false : false;
            this.k0 = z5;
            this.U = false;
        }
        this.n0 = (c == null || wallettransaction.failed) ? false : true;
        TextView textView = this.w;
        textView.setVisibility(0);
        boolean z6 = wallettransaction.key_change;
        pgc pgcVar = pgc.a;
        int i4 = this.a;
        ImageView imageView = this.d;
        vg0 vg0Var = this.e;
        TextView textView2 = this.s;
        if (z6) {
            vg0Var.setVisibility(8);
            setIconColor(rx5.x);
            imageView.setImageResource(R.drawable.wallet_transaction_key);
            textView2.setText(qo6.M0(2131742523, null));
            textView.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? qo6.M0(2131742333, null) : l6eVar.a(wallettransaction.peer.address));
            v98Var2 = c;
            i = i4;
        } else {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            boolean z7 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
            je0 je0Var = this.c;
            rx5 rx5Var = rx5.n;
            rx5 rx5Var2 = rx5.c;
            if (z7) {
                v98Var = c;
                TLRPC.User b2 = kq7.w1(i4).b2(Long.valueOf(((TL_wallet.walletTransactionPeerUser) wallettransaction.peer).user_id));
                if (b2 != null) {
                    vg0Var.setVisibility(0);
                    je0Var.q(b2);
                    vg0Var.g(b2, je0Var);
                    textView2.setText(zfe.r(b2));
                } else {
                    vg0Var.setVisibility(8);
                    if (!this.k0) {
                        rx5Var2 = rx5Var;
                    }
                    setIconColor(rx5Var2);
                    imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                    textView2.setText(a(l6eVar, wallettransaction.peer.address));
                }
                i = i4;
            } else {
                v98Var = c;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                    i = i4;
                    TLRPC.Chat O0 = kq7.w1(i4).O0(Long.valueOf(wallettransaction.peer.channel_id));
                    if (O0 != null) {
                        vg0Var.setVisibility(0);
                        je0Var.p(O0);
                        vg0Var.g(O0, je0Var);
                        textView2.setText(O0.title);
                    } else {
                        vg0Var.setVisibility(8);
                        if (!this.k0) {
                            rx5Var2 = rx5Var;
                        }
                        setIconColor(rx5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        boolean isEmpty = TextUtils.isEmpty(wallettransaction.peer.domain);
                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                        textView2.setText(!isEmpty ? walletTransactionPeer2.domain : a(l6eVar, walletTransactionPeer2.address));
                    }
                } else {
                    i = i4;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) {
                        vg0Var.setVisibility(8);
                        if (this.k0) {
                            rx5Var2 = rx5Var;
                        }
                        setIconColor(rx5Var2);
                        imageView.setImageResource(this.k0 ? R.drawable.wallet_transaction_in : R.drawable.wallet_transaction_out);
                        textView2.setText(qo6.M0(2131742345, null));
                    } else if (v98Var != null) {
                        vg0Var.setVisibility(8);
                        v98Var2 = v98Var;
                        if (v98Var2.c) {
                            rx5Var2 = rx5Var;
                        }
                        setIconColor(rx5Var2);
                        imageView.setImageResource(v98Var2.b);
                        textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? qo6.M0(2131742485, null) : a(l6eVar, wallettransaction.peer.address));
                    } else {
                        v98Var2 = v98Var;
                        if (walletTransactionPeer instanceof i6e) {
                            vg0Var.setVisibility(8);
                            setIconColor(rx5Var2);
                            imageView.setImageResource(R.drawable.wallet_transaction_out);
                            textView2.setText(TextUtils.isEmpty(wallettransaction.peer.address) ? qo6.M0(2131742333, null) : a(l6eVar, wallettransaction.peer.address));
                        } else {
                            int i5 = R.drawable.wallet_transaction_out;
                            if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnramp) {
                                TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = (TL_wallet.walletTransactionPeerOnramp) walletTransactionPeer;
                                vg0Var.setVisibility(8);
                                setIconColor(rx5Var2);
                                if ("walt".equalsIgnoreCase(wallettransactionpeeronramp.provider_name) || "wallet".equalsIgnoreCase(wallettransactionpeeronramp.provider_name)) {
                                    imageView.setImageResource(R.drawable.wallet_transaction_walt);
                                    textView2.setText(qo6.M0(2131742343, null));
                                } else {
                                    imageView.setImageResource(R.drawable.wallet_transaction_topup);
                                    textView2.setText(qo6.M0(2131742344, null));
                                }
                                textView.setText(l93.d(wallettransactionpeeronramp.provider_name, Locale.getDefault()));
                            } else if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) {
                                boolean z8 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action == pgcVar;
                                this.k0 = !z8;
                                vg0Var.setVisibility(8);
                                if (!z8) {
                                    rx5Var2 = rx5Var;
                                }
                                setIconColor(rx5Var2);
                                if (!z8) {
                                    i5 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i5);
                                textView2.setText(qo6.M0(2131742384, null));
                            } else {
                                vg0Var.setVisibility(8);
                                if (!this.k0) {
                                    rx5Var2 = rx5Var;
                                }
                                setIconColor(rx5Var2);
                                if (this.k0) {
                                    i5 = R.drawable.wallet_transaction_in;
                                }
                                imageView.setImageResource(i5);
                                boolean isEmpty2 = TextUtils.isEmpty(wallettransaction.peer.domain);
                                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                                if (isEmpty2) {
                                    textView2.setText(TextUtils.isEmpty(walletTransactionPeer3.address) ? qo6.M0(2131742333, null) : a(l6eVar, wallettransaction.peer.address));
                                } else {
                                    textView2.setText(walletTransactionPeer3.domain);
                                }
                            }
                        }
                    }
                }
            }
            v98Var2 = v98Var;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = wallettransaction.peer;
        boolean z9 = walletTransactionPeer4 instanceof TL_wallet.walletTransactionPeerStaking;
        String str2 = z9 ? null : walletTransactionPeer4.address;
        CharSequence text = textView2.getText();
        Typeface typeface = qxe.x;
        boolean z10 = (text instanceof Spanned) && ((qxe[]) ((Spanned) text).getSpans(0, text.length(), qxe.class)).length > 0;
        boolean z11 = !z10 && str2 != null && TextUtils.equals(textView2.getText(), l6eVar.a(str2)) && textView2.length() > 9;
        this.l0 = z11;
        textView2.setSingleLine(!z11);
        textView2.setEllipsize((this.l0 || z10) ? null : TextUtils.TruncateAt.MIDDLE);
        textView2.setMaxWidth((this.l0 || z10) ? ConnectionsManager.DEFAULT_DATACENTER_ID : an.M(120.0f));
        textView2.getLayoutParams().height = (this.l0 || z10) ? -2 : an.M(18.0f);
        textView2.requestLayout();
        if (wallettransaction.failed) {
            textView.setText(qo6.M0(2131742564, null));
        } else if (v98Var2 == null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer5 = wallettransaction.peer;
            if (walletTransactionPeer5 instanceof i6e) {
                textView.setText(qo6.M0(2131749164, null));
            } else if (z9) {
                pgc pgcVar2 = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer5).action;
                textView.setText(pgcVar2 == pgcVar ? qo6.M0(2131742417, null) : pgcVar2 == pgc.c ? qo6.M0(2131742387, null) : qo6.M0(2131742371, null));
            } else if (!wallettransaction.key_change && !(walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerOnramp)) {
                if ((walletTransactionPeer5 instanceof TL_wallet.walletTransactionPeerTelegramGift) && ((TL_wallet.walletTransactionPeerTelegramGift) walletTransactionPeer5).own_profile) {
                    if (this.k0) {
                        i2 = 2131742517;
                        str = null;
                    } else {
                        str = null;
                        i2 = 2131742516;
                    }
                    textView.setText(qo6.M0(i2, str));
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    boolean z12 = this.k0;
                    if (nftitem != null) {
                        textView.setText(qo6.M0(z12 ? 2131742527 : 2131742479, null));
                    } else {
                        textView.setText(qo6.M0(z12 ? 2131742528 : 2131742480, null));
                    }
                }
            }
        } else if (wallettransaction.nft != null) {
            textView.setVisibility(8);
        } else {
            textView.setText(v98Var2.b());
        }
        boolean z13 = !wallettransaction.pending && !wallettransaction.failed && z9 && df5.e(i).g(wallettransaction);
        this.n = z13;
        this.f.setVisibility(z13 ? 0 : 8);
        boolean z14 = wallettransaction.pending;
        TextView textView3 = this.x;
        if (z14) {
            textView3.setText(efe.a(textView3, qo6.M0(2131742436, null)));
        } else if (this.n) {
            i();
        } else {
            removeCallbacks(this.r);
            int i6 = wallettransaction.date;
            textView3.setText(i6 == 0 ? "" : qo6.Q(i6));
        }
        TL_wallet.nftItem nftitem2 = wallettransaction.nft;
        vg0 vg0Var2 = this.e0;
        LinearLayout linearLayout = this.d0;
        if (nftitem2 != null) {
            linearLayout.setVisibility(0);
            int i7 = ord.s6;
            krd krdVar = this.b;
            int u0 = ord.u0(i7, krdVar);
            Drawable drawable = this.f0;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
                this.f0 = drawable;
            }
            qsd.x(this, drawable, i7, krdVar, PorterDuff.Mode.SRC_IN);
            this.m0 = ord.Z(an.M(8.0f), ord.q1(0.1f, u0));
            msd K = qsd.K(0.1f, i7);
            zwd zwdVar = new zwd((byte) 4);
            zwd zwdVar2 = new zwd((byte) 5);
            int i8 = K.a;
            float f = K.d;
            krd krdVar2 = this.b;
            int P = qsd.P(i8, -1, 2, f, krdVar2);
            zwdVar2.d(P, this);
            ksd w = qsd.w(100, this);
            w.c(i8, -1, 2, f, krdVar2);
            w.n = zwdVar;
            w.o = zwdVar2;
            w.m = false;
            w.g = P;
            kr2 kr2Var = new kr2(this.m0, drawable);
            TL_wallet.nftItem nftitem3 = wallettransaction.nft;
            TLRPC.WebDocument webDocument2 = nftitem3.image_small;
            if (webDocument2 == null && (webDocument = nftitem3.image) != null) {
                webDocument2 = webDocument;
            }
            boolean z15 = nftitem3.gift instanceof TL_stars.TL_starGiftUnique;
            if (z15) {
                vg0Var2.c();
                udb udbVar = new udb(vg0Var2, wallettransaction.nft.gift, 40, 0.25f);
                udbVar.N = an.M(8.0f);
                vg0Var2.setImageDrawable(udbVar);
            } else if (webDocument2 != null) {
                vg0Var2.m(oz5.p(r4f.c(webDocument2)), "46_46", kr2Var, wallettransaction.nft);
            } else {
                vg0Var2.setImageDrawable(kr2Var);
            }
            TL_wallet.nftItem nftitem4 = wallettransaction.nft;
            String j = z15 ? u98.j(nftitem4.gift) : nftitem4.name;
            TextView textView4 = this.g0;
            textView4.setText(j);
            textView4.setTypeface(this.n0 ? Typeface.DEFAULT : an.o());
            Typeface o = this.n0 ? an.o() : Typeface.DEFAULT;
            TextView textView5 = this.h0;
            textView5.setTypeface(o);
            if (this.n0) {
                textView5.setText(v98Var2.b());
            } else {
                textView5.setText(qo6.M0(wallettransaction.nft.isPhoneNumber() ? 2131742616 : wallettransaction.nft.isUsername() ? 2131742614 : (z15 || wallettransaction.nft.isGift()) ? 2131742618 : 2131742619, null));
            }
        } else {
            linearLayout.setVisibility(8);
            vg0Var2.c();
        }
        boolean z16 = (v98Var2 == null || wallettransaction.nft == null) ? false : true;
        this.o0 = z16;
        setDateBelowNft(z16);
        boolean z17 = v98Var2 == null ? wallettransaction.nft != null : v98Var2.d != 0;
        long j2 = wallettransaction.amount;
        Drawable drawable2 = this.H;
        Drawable drawable3 = this.I;
        TextView textView6 = this.y;
        if (j2 == 0 && (wallettransaction.key_change || z9)) {
            textView6.setVisibility(8);
        } else if (v98Var2 != null && v98Var2.a == 9) {
            textView6.setVisibility(8);
        } else if (z17) {
            textView6.setVisibility(0);
            textView6.setCompoundDrawablesRelative(null, null, drawable3, null);
            if (this.k0) {
                textView6.setText(qo6.M0(2131742529, null));
            } else {
                textView6.setText(qo6.M0(2131742481, null));
            }
        } else {
            textView6.setVisibility(0);
            textView6.setCompoundDrawablesRelative(null, null, drawable2, null);
            boolean z18 = this.k0;
            long abs = Math.abs(v98Var2 != null ? v98Var2.e : wallettransaction.amount);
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
        b2f b2fVar = this.J;
        b2fVar.setVisibility(visibility);
        CharSequence text2 = textView6.getText();
        if (z17) {
            drawable2 = drawable3;
        }
        TextView textView7 = b2fVar.a;
        textView7.setText(text2);
        textView7.setCompoundDrawablesRelative(null, null, null, null);
        b2fVar.b.setImageDrawable(drawable2);
        b2fVar.f = this.W;
        b2fVar.a();
        b(z2, (this.V || this.W) ? 1.0f : 0.0f);
        this.i0 = z;
        updateColors();
        invalidate();
    }

    public final void i() {
        oub oubVar = this.r;
        removeCallbacks(oubVar);
        if (this.n) {
            int o = df5.e(this.a).o();
            this.x.setText(o > 0 ? qo6.a0(null, null, 2131742394, df5.c(o)) : qo6.M0(2131742393, null));
            if (o <= 0 || !isAttachedToWindow()) {
                return;
            }
            postDelayed(oubVar, 1000L);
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
        b2f b2fVar = this.J;
        b2fVar.f = false;
        b2fVar.a();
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
        paint.setColor(ord.h0.getColor());
        paint.setAlpha(Math.round((1.0f - this.N) * ord.h0.getAlpha()));
        canvas.drawRect(qo6.a0 ? 0.0f : an.M(71.0f), getHeight() - 1, getWidth() - (qo6.a0 ? an.M(71.0f) : 0), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.o0;
        LinearLayout linearLayout = this.d0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            b2f b2fVar = this.J;
            if (b2fVar.getVisibility() == 0) {
                b2fVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31), 0);
                i3 = -(an.M(8.0f) + b2fVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // hrd
    public final void updateColors() {
        int i = ord.X5;
        krd krdVar = this.b;
        this.M.setColor(ord.q1(this.N, ord.u0(i, krdVar)));
        this.h.setStroke(an.M(2.0f), ord.u0(i, krdVar));
        int i2 = ord.A6;
        this.s.setTextColor(ord.u0(i2, krdVar));
        this.w.setTextColor(ord.u0(i2, krdVar));
        int i3 = ord.t6;
        this.x.setTextColor(ord.u0(i3, krdVar));
        int u0 = (!this.j0 || this.V) ? this.k0 ? ord.u0(ord.dk, krdVar) : ord.u0(i2, krdVar) : ord.u0(i3, krdVar);
        this.J.a.setTextColor(u0);
        this.I.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        int u02 = ord.u0(ord.U6, krdVar);
        LinearLayout linearLayout = this.d0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != u02) {
                shapeDrawable.getPaint().setColor(u02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(ord.Z(an.M(10.0f), u02));
        }
        this.g0.setTextColor(ord.u0(i2, krdVar));
        if (!this.n0) {
            i2 = i3;
        }
        this.h0.setTextColor(ord.u0(i2, krdVar));
    }
}
