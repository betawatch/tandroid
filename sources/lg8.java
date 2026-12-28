// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lg8 extends FrameLayout implements qd5 {
    public static final Rect o0 = new Rect();
    public boolean H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public final boolean M;
    public uu6 N;
    public yu6 O;
    public final Paint P;
    public AnimatorSet Q;
    public final wie R;
    public pxa S;
    public oxa T;
    public boolean U;
    public boolean V;
    public long W;
    public final hg8 a;
    public boolean a0;
    public final sx5 b;
    private Path b0;
    public final FrameLayout c;
    public Bitmap c0;
    public final ji2 d;
    public Float d0;
    public final ImageView e;
    public float e0;
    public final TextView f;
    public float f0;
    public float g0;
    public final ig8 h;
    public final z9 h0;
    public float i0;
    public jg8 j0;
    public SpannableString k0;
    public SpannableString l0;
    public int m0;
    public AnimatorSet n;
    public boolean n0;
    public boolean r;
    public boolean s;
    public final su7 w;
    public boolean x;
    public kg8 y;

    public lg8(Context context, wie wieVar) {
        super(context);
        this.w = new su7(this, (byte) 28);
        this.M = true;
        this.P = new Paint();
        this.b0 = new Path();
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = new z9(this);
        this.i0 = 1.0f;
        this.m0 = -1;
        this.R = wieVar;
        setWillNotDraw(false);
        sx5 sx5Var = new sx5((byte) 11, context, this);
        this.b = sx5Var;
        addView(sx5Var, nqh.c(80.0f, 80));
        hg8 hg8Var = new hg8(this, context);
        this.a = hg8Var;
        hg8Var.setBlurAllowed(true);
        sx5Var.addView(hg8Var, nqh.c(-1.0f, -1));
        ig8 ig8Var = new ig8(context, (byte) 0);
        ig8Var.b = new RectF();
        this.h = ig8Var;
        ig8Var.setWillNotDraw(false);
        ig8Var.setPadding(nm.M(5.0f), 0, nm.M(5.0f), 0);
        sx5Var.addView(ig8Var, nqh.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        ig8Var.addView(imageView, nqh.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ig8Var.addView(textView, nqh.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        ji2 ji2Var = new ji2(24, wieVar, context);
        this.d = ji2Var;
        ji2Var.setDrawBackgroundAsArc(7);
        ji2Var.b(aje.Q9, aje.R9, aje.P9);
        addView(ji2Var, nqh.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        ji2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, nqh.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.I = nm.M(80.0f);
    }

    private void setSquareLayout(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = i;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        ji2 ji2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ji2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = nm.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        ji2Var.setDrawBackgroundAsArc(6);
        this.H = true;
        requestLayout();
    }

    @Override // qd5
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.e0 == f && this.f0 == f2) {
                return;
            }
            this.e0 = f;
            this.f0 = f2;
            b();
            hg8 hg8Var = this.a;
            if (hg8Var.getImageReceiver().B()) {
                return;
            }
            hg8Var.invalidate();
        }
    }

    public final void b() {
        float f = 1.0f / this.e0;
        int width = getWidth();
        ji2 ji2Var = this.d;
        float right = width - ji2Var.getRight();
        float top = ji2Var.getTop();
        ji2Var.setPivotX(ji2Var.getWidth());
        ji2Var.setPivotY(0.0f);
        ji2Var.setScaleX(this.f0 * this.g0 * f);
        ji2Var.setScaleY(this.f0 * this.g0 * f);
        ji2Var.setTranslationX(right - (right * f));
        ji2Var.setTranslationY((top * f) - top);
        ig8 ig8Var = this.h;
        float left = ig8Var.getLeft();
        float height = this.b.getHeight() - ig8Var.getBottom();
        ig8Var.setPivotX(0.0f);
        ig8Var.setPivotY(ig8Var.getHeight());
        ig8Var.setScaleX(f);
        ig8Var.setScaleY(f);
        ig8Var.setTranslationX((left * f) - left);
        ig8Var.setTranslationY(height - (f * height));
    }

    public final void c() {
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.view.View
    public final void clearAnimation() {
        super.clearAnimation();
        AnimatorSet animatorSet = this.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q = null;
            ji2 ji2Var = this.d;
            float f = ji2Var.a.q ? 0.787f : 1.0f;
            sx5 sx5Var = this.b;
            sx5Var.setScaleX(f);
            sx5Var.setScaleY(ji2Var.a.q ? 0.787f : 1.0f);
            c();
        }
    }

    public final boolean d() {
        return this.d.a.q;
    }

    public final void e(int i, boolean z, boolean z2) {
        this.d.a.f(i, z, z2);
        boolean z3 = false;
        if (this.H) {
            AnimatorSet animatorSet = this.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Q = null;
            }
            sx5 sx5Var = this.b;
            if (z2) {
                this.Q = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(sx5Var, (Property<sx5, Float>) View.SCALE_X, z ? 0.787f : 1.0f);
                ofFloat.addUpdateListener(new ja6(this, (byte) 16));
                this.Q.playTogether(ofFloat, ObjectAnimator.ofFloat(sx5Var, (Property<sx5, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.Q.setDuration(200L);
                this.Q.addListener(new vl4(this, z, (byte) 19));
                this.Q.start();
            } else {
                sx5Var.setScaleX(z ? 0.787f : 1.0f);
                sx5Var.setScaleY(z ? 0.787f : 1.0f);
                c();
            }
        }
        uu6 uu6Var = this.N;
        if (uu6Var != null && uu6Var.c() && d()) {
            z3 = true;
        }
        setHighQuality(z3);
    }

    public final void f() {
        if (this.K) {
            return;
        }
        this.J = 0;
        this.K = true;
        setSquareLayout(-1);
    }

    public final void g(boolean z, Float f) {
        if (this.U != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.c0;
            hg8 hg8Var = this.a;
            if (isLaidOut) {
                this.c0 = nm.M3(hg8Var);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.i0 = 0.0f;
            } else {
                if (bitmap != null) {
                    bitmap.recycle();
                    this.c0 = null;
                }
                this.i0 = 1.0f;
            }
            this.U = z;
            this.d0 = f;
            hg8Var.setHasBlur(z);
            hg8Var.invalidate();
            if (z) {
                l(z);
            }
        }
    }

    public ji2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (!this.H || getVisibility() != 0 || getAlpha() != 1.0f || getScaleX() != 1.0f || getScaleY() != 1.0f || getClipToOutline()) {
            return 0;
        }
        sx5 sx5Var = this.b;
        if (sx5Var.getScaleX() == 1.0f && sx5Var.getScaleY() == 1.0f) {
            return 0;
        }
        return ro2.l(aje.u0(aje.R9, this.R), this.m0);
    }

    public cg0 getImageView() {
        return this.a;
    }

    public uu6 getPhotoEntry() {
        return this.N;
    }

    public Drawable getPlaceholder() {
        return this.h0;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(uu6 uu6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        jg8 jg8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        uu6 uu6Var2 = this.N;
        su7 su7Var = this.w;
        if (uu6Var2 != null && uu6Var2 != uu6Var) {
            ArrayList arrayList2 = uu6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(su7Var);
            }
            if (uu6Var2.Z != null && ((arrayList = uu6Var2.a0) == null || arrayList.isEmpty())) {
                uu6.b0.cancelRunnable(uu6Var2.Z);
                uu6Var2.Z = null;
                uu6Var2.X = false;
            }
        }
        this.N = uu6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((jg8Var = this.j0) == null || !((g72) ((ld1) jg8Var).b).w)) {
            uu6Var.j(su7Var, false);
        }
        uu6 uu6Var3 = this.N;
        boolean z6 = uu6Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        ig8 ig8Var = this.h;
        hg8 hg8Var = this.a;
        if (z6 && !uu6Var3.d()) {
            hg8Var.r();
            ig8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = nm.M(13.0f);
            textView.setText(nm.h0(this.N.E, false, false));
        } else if (this.N.c() && d()) {
            ig8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = nm.M(0.0f);
            textView.setText(ki6.M0(2131744921, null));
        } else {
            imageView.setVisibility(8);
            ig8Var.setVisibility(4);
        }
        uu6 uu6Var4 = this.N;
        String str = uu6Var4.g;
        z9 z9Var = this.h0;
        if (str != null) {
            hg8Var.p(str, null, z9Var);
        } else {
            String str2 = uu6Var4.c;
            if (str2 != null) {
                hg8Var.p(str2, null, z9Var);
            } else if (uu6Var4.I == null) {
                hg8Var.setImageDrawable(z9Var);
            } else if (!uu6Var4.b || uu6Var4.d()) {
                uu6 uu6Var5 = this.N;
                hg8Var.s(uu6Var5.J, uu6Var5.K, true);
                hg8Var.p("thumb://" + this.N.C + ":" + this.N.I, null, z9Var);
            } else {
                hg8Var.p("vthumb://" + this.N.C + ":" + this.N.I, null, z9Var);
            }
        }
        boolean z7 = z2 && PhotoViewer.S0(this.N.I);
        hg8Var.getImageReceiver().t0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        ig8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(uu6Var.M);
        if (uu6Var.c() && d()) {
            z5 = true;
        }
        setHighQuality(z5);
        j(uu6Var.N, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(yu6 yu6Var) {
        hg8 hg8Var;
        this.x = false;
        this.O = yu6Var;
        this.r = false;
        Drawable drawable = this.M ? this.h0 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = yu6Var.M;
        hg8 hg8Var2 = this.a;
        if (photoSize != null) {
            hg8Var2.m(yt5.i(photoSize, yu6Var.K), null, drawable, yu6Var);
        } else {
            TLRPC.PhotoSize photoSize2 = yu6Var.L;
            if (photoSize2 != null) {
                hg8Var2.m(yt5.i(photoSize2, yu6Var.K), "80_80", drawable, yu6Var);
            } else {
                String str = yu6Var.c;
                if (str != null) {
                    hg8Var2.p(str, null, drawable);
                } else {
                    if (TextUtils.isEmpty(yu6Var.D)) {
                        TLRPC.Document document = yu6Var.J;
                        if (document != null) {
                            xa7.N0(document);
                            TLRPC.VideoSize N0 = xa7.N0(yu6Var.J);
                            TLRPC.Document document2 = yu6Var.J;
                            if (N0 != null) {
                                hg8Var2.h(1, -1L, yt5.d(N0, yu6Var.J), yt5.c(og4.y(document2.thumbs, 90, false, null, false), yu6Var.J), yu6Var, null, "52_52", null);
                                hg8Var = hg8Var2;
                            } else {
                                hg8Var = hg8Var2;
                                hg8Var.m(yt5.c(og4.y(document2.thumbs, yv7.q5, false, null, false), yu6Var.J), null, drawable, yu6Var);
                            }
                        } else {
                            hg8Var = hg8Var2;
                            hg8Var.setImageDrawable(drawable);
                        }
                        boolean S0 = PhotoViewer.S0(yu6Var.g());
                        hg8Var.getImageReceiver().t0(!S0, true);
                        this.d.setAlpha(!S0 ? 0.0f : 1.0f);
                        this.h.setAlpha(S0 ? 0.0f : 1.0f);
                        requestLayout();
                        setHasSpoiler(false);
                        setHighQuality(false);
                        j(0L, false);
                    }
                    yt5 g = yt5.g(yu6Var.D);
                    if (yu6Var.H && yu6Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    hg8Var2.m(g, null, drawable, yu6Var);
                }
            }
        }
        hg8Var = hg8Var2;
        boolean S02 = PhotoViewer.S0(yu6Var.g());
        hg8Var.getImageReceiver().t0(!S02, true);
        this.d.setAlpha(!S02 ? 0.0f : 1.0f);
        this.h.setAlpha(S02 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(false);
        setHighQuality(false);
        j(0L, false);
    }

    public final void j(long j, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        if (z == this.a0 && j == this.W) {
            return;
        }
        this.W = j;
        this.a0 = z;
        if (j > 0) {
            spannableStringBuilder = new SpannableStringBuilder();
            if (this.k0 == null) {
                this.k0 = new SpannableString("⭐");
                so2 so2Var = new so2(R.drawable.star_small_inner, 0);
                so2Var.L = 0.7f;
                so2Var.M = 0.7f;
                SpannableString spannableString = this.k0;
                spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.k0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.l0 == null) {
                    this.l0 = new SpannableString("l");
                    so2 so2Var2 = new so2(R.drawable.msg_mini_lock2, 0);
                    SpannableString spannableString2 = this.l0;
                    spannableString2.setSpan(so2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.l0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        hg8 hg8Var = this.a;
        hg8Var.setBlurredText(spannableStringBuilder);
        hg8Var.invalidate();
        this.b.invalidate();
    }

    public final void k(boolean z) {
        ji2 ji2Var = this.d;
        float alpha = ji2Var.getAlpha();
        if (z) {
            if (alpha == 1.0f) {
                return;
            }
        } else if (alpha == 0.0f) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.n = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        animatorSet2.setInterpolator(new DecelerateInterpolator());
        this.n.setDuration(180L);
        AnimatorSet animatorSet3 = this.n;
        float[] fArr = {z ? 1.0f : 0.0f};
        ig8 ig8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(ig8Var, (Property<ig8, Float>) property, fArr), ObjectAnimator.ofFloat(ji2Var, (Property<ji2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new gx7(this, (byte) 11));
        this.n.start();
    }

    public final void l(boolean z) {
        hg8 hg8Var;
        sx5 sx5Var = this.b;
        if (sx5Var == null || (hg8Var = this.a) == null || hg8Var.getMeasuredHeight() <= 0 || hg8Var.getMeasuredWidth() <= 0) {
            return;
        }
        oxa oxaVar = this.T;
        if (z) {
            if (oxaVar == null) {
                this.T = oxa.e(sx5Var);
            }
        } else if (oxaVar != null) {
            oxaVar.b(this);
            this.T = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        oxa oxaVar = this.T;
        if (oxaVar != null) {
            if (oxaVar.i) {
                this.T = oxa.e(this);
            } else {
                oxaVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        oxa oxaVar = this.T;
        if (oxaVar != null) {
            oxaVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        uu6 uu6Var;
        yu6 yu6Var;
        if (this.n0) {
            return;
        }
        if (this.d.a.q || this.b.getScaleX() != 1.0f || (((uu6Var = this.N) != null && PhotoViewer.S0(uu6Var.I)) || ((yu6Var = this.O) != null && PhotoViewer.S0(yu6Var.g())))) {
            int l = ro2.l(aje.u0(aje.R9, this.R), this.m0);
            Paint paint = this.P;
            paint.setColor(l);
            hg8 hg8Var = this.a;
            canvas.drawRect(0.0f, 0.0f, hg8Var.getMeasuredWidth(), hg8Var.getMeasuredHeight(), paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        uu6 uu6Var = this.N;
        if (uu6Var != null && uu6Var.h() && this.N.d()) {
            sb.append(ki6.M0(2131753915, null));
        } else {
            uu6 uu6Var2 = this.N;
            if (uu6Var2 == null || !uu6Var2.b) {
                sb.append(ki6.M0(2131753901, null));
            } else {
                sb.append(ki6.M0(2131753886, null) + ", " + ki6.z(this.N.E));
            }
        }
        if (this.N != null) {
            sb.append(". ");
            sb.append(ki6.D0().y0().format(this.N.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, ki6.M0(2131747382, null)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.H) {
            if (this.K) {
                this.I = View.MeasureSpec.getSize(i);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.I, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.I + this.J, TLObject.FLAG_30));
        } else {
            if (this.L) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), TLObject.FLAG_30));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0073  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.c;
        Rect rect = o0;
        frameLayout.getHitRect(rect);
        boolean z = true;
        if (motionEvent.getAction() == 0) {
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.x = true;
                invalidate();
                return z ? super.onTouchEvent(motionEvent) : z;
            }
        } else if (this.x) {
            if (motionEvent.getAction() == 1) {
                getParent().requestDisallowInterceptTouchEvent(true);
                this.x = false;
                playSoundEffect(0);
                sendAccessibilityEvent(1);
                this.y.h(this);
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.x = false;
                invalidate();
            } else if (motionEvent.getAction() == 2 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.x = false;
                invalidate();
            }
        }
        z = false;
        if (z) {
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (i == R.id.acc_action_open_photo) {
            View view = (View) getParent();
            view.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, getLeft(), (getHeight() + getTop()) - 1, 0));
            view.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, getLeft(), (getHeight() + getTop()) - 1, 0));
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public void setDelegate(kg8 kg8Var) {
        this.y = kg8Var;
    }

    public void setFastScrollDelegate(jg8 jg8Var) {
        this.j0 = jg8Var;
    }

    public void setHasSpoiler(boolean z) {
        g(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && d();
        if (this.V != z2) {
            this.V = z2;
            uu6 uu6Var = this.N;
            if (uu6Var != null) {
                boolean z3 = uu6Var.b;
                ImageView imageView = this.e;
                ig8 ig8Var = this.h;
                TextView textView = this.f;
                if (z3 && !uu6Var.d()) {
                    this.a.r();
                    ig8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = nm.M(13.0f);
                    textView.setText(nm.h0(this.N.E, false, false));
                    return;
                }
                if (!this.N.c()) {
                    imageView.setVisibility(8);
                    ig8Var.setVisibility(4);
                } else {
                    ig8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = nm.M(0.0f);
                    textView.setText(ki6.M0(2131744921, null));
                }
            }
        }
    }

    public void setIsVertical(boolean z) {
        this.L = z;
    }

    public void setItemSize(int i) {
        this.I = i;
        this.J = nm.M(2.0f);
        this.K = false;
        setSquareLayout(this.I);
    }

    public void setMarkPulse(float f) {
        if (this.g0 != f) {
            this.g0 = f;
            b();
        }
    }

    public void setNum(int i) {
        this.d.setNum(i);
    }

    public void setOnCheckClickListener(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }

    public void setSquareFilledByGrid(boolean z) {
        if (this.n0 != z) {
            this.n0 = z;
            invalidate();
            this.a.invalidate();
        }
    }

    public void setUnderColor(int i) {
        if (this.m0 != i) {
            this.m0 = i;
            this.a.invalidate();
            invalidate();
        }
    }
}
