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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class un8 extends FrameLayout implements sh5 {
    public static final Rect o0 = new Rect();
    public boolean H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public final boolean M;
    public f17 N;
    public j17 O;
    public final Paint P;
    public AnimatorSet Q;
    public final bqd R;
    public s7b S;
    public r7b T;
    public boolean U;
    public boolean V;
    public long W;
    public final qn8 a;
    public boolean a0;
    public final ye6 b;
    private Path b0;
    public final FrameLayout c;
    public Bitmap c0;
    public final vk2 d;
    public Float d0;
    public final ImageView e;
    public float e0;
    public final TextView f;
    public float f0;
    public float g0;
    public final rn8 h;
    public final ba h0;
    public float i0;
    public sn8 j0;
    public SpannableString k0;
    public SpannableString l0;
    public int m0;
    public AnimatorSet n;
    public boolean n0;
    public boolean r;
    public boolean s;
    public final e28 w;
    public boolean x;
    public tn8 y;

    public un8(Context context, bqd bqdVar) {
        super(context);
        this.w = new e28(this, (byte) 26);
        this.M = true;
        this.P = new Paint();
        this.b0 = new Path();
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = new ba(this);
        this.i0 = 1.0f;
        this.m0 = -1;
        this.R = bqdVar;
        setWillNotDraw(false);
        ye6 ye6Var = new ye6((byte) 8, context, this);
        this.b = ye6Var;
        addView(ye6Var, hyg.c(80.0f, 80));
        qn8 qn8Var = new qn8(this, context);
        this.a = qn8Var;
        qn8Var.setBlurAllowed(true);
        ye6Var.addView(qn8Var, hyg.c(-1.0f, -1));
        rn8 rn8Var = new rn8(context, (byte) 0);
        rn8Var.b = new RectF();
        this.h = rn8Var;
        rn8Var.setWillNotDraw(false);
        rn8Var.setPadding(an.M(5.0f), 0, an.M(5.0f), 0);
        ye6Var.addView(rn8Var, hyg.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        rn8Var.addView(imageView, hyg.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        rn8Var.addView(textView, hyg.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        vk2 vk2Var = new vk2(24, bqdVar, context);
        this.d = vk2Var;
        vk2Var.setDrawBackgroundAsArc(7);
        vk2Var.b(fqd.Q9, fqd.R9, fqd.P9);
        addView(vk2Var, hyg.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        vk2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, hyg.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.I = an.M(80.0f);
    }

    private void setSquareLayout(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = i;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        vk2 vk2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) vk2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = an.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        vk2Var.setDrawBackgroundAsArc(6);
        this.H = true;
        requestLayout();
    }

    @Override // sh5
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.e0 == f && this.f0 == f2) {
                return;
            }
            this.e0 = f;
            this.f0 = f2;
            b();
            qn8 qn8Var = this.a;
            if (qn8Var.getImageReceiver().B()) {
                return;
            }
            qn8Var.invalidate();
        }
    }

    public final void b() {
        float f = 1.0f / this.e0;
        int width = getWidth();
        vk2 vk2Var = this.d;
        float right = width - vk2Var.getRight();
        float top = vk2Var.getTop();
        vk2Var.setPivotX(vk2Var.getWidth());
        vk2Var.setPivotY(0.0f);
        vk2Var.setScaleX(this.f0 * this.g0 * f);
        vk2Var.setScaleY(this.f0 * this.g0 * f);
        vk2Var.setTranslationX(right - (right * f));
        vk2Var.setTranslationY((top * f) - top);
        rn8 rn8Var = this.h;
        float left = rn8Var.getLeft();
        float height = this.b.getHeight() - rn8Var.getBottom();
        rn8Var.setPivotX(0.0f);
        rn8Var.setPivotY(rn8Var.getHeight());
        rn8Var.setScaleX(f);
        rn8Var.setScaleY(f);
        rn8Var.setTranslationX((left * f) - left);
        rn8Var.setTranslationY(height - (f * height));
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
            vk2 vk2Var = this.d;
            float f = vk2Var.a.q ? 0.787f : 1.0f;
            ye6 ye6Var = this.b;
            ye6Var.setScaleX(f);
            ye6Var.setScaleY(vk2Var.a.q ? 0.787f : 1.0f);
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
            ye6 ye6Var = this.b;
            if (z2) {
                this.Q = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ye6Var, (Property<ye6, Float>) View.SCALE_X, z ? 0.787f : 1.0f);
                ofFloat.addUpdateListener(new jg6(this, (byte) 16));
                this.Q.playTogether(ofFloat, ObjectAnimator.ofFloat(ye6Var, (Property<ye6, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.Q.setDuration(200L);
                this.Q.addListener(new op4((byte) 19, this, z));
                this.Q.start();
            } else {
                ye6Var.setScaleX(z ? 0.787f : 1.0f);
                ye6Var.setScaleY(z ? 0.787f : 1.0f);
                c();
            }
        }
        f17 f17Var = this.N;
        if (f17Var != null && f17Var.c() && d()) {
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
            qn8 qn8Var = this.a;
            if (isLaidOut) {
                this.c0 = an.M3(qn8Var);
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
            qn8Var.setHasBlur(z);
            qn8Var.invalidate();
            if (z) {
                l(z);
            }
        }
    }

    public vk2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (!this.H || getVisibility() != 0 || getAlpha() != 1.0f || getScaleX() != 1.0f || getScaleY() != 1.0f || getClipToOutline()) {
            return 0;
        }
        ye6 ye6Var = this.b;
        if (ye6Var.getScaleX() == 1.0f && ye6Var.getScaleY() == 1.0f) {
            return 0;
        }
        return fr2.l(fqd.u0(fqd.R9, this.R), this.m0);
    }

    public vg0 getImageView() {
        return this.a;
    }

    public f17 getPhotoEntry() {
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

    public final void h(f17 f17Var, boolean z, boolean z2, boolean z3, boolean z4) {
        sn8 sn8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        f17 f17Var2 = this.N;
        e28 e28Var = this.w;
        if (f17Var2 != null && f17Var2 != f17Var) {
            ArrayList arrayList2 = f17Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(e28Var);
            }
            if (f17Var2.Z != null && ((arrayList = f17Var2.a0) == null || arrayList.isEmpty())) {
                f17.b0.cancelRunnable(f17Var2.Z);
                f17Var2.Z = null;
                f17Var2.X = false;
            }
        }
        this.N = f17Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((sn8Var = this.j0) == null || !((f92) ((te1) sn8Var).b).w)) {
            f17Var.j(e28Var, false);
        }
        f17 f17Var3 = this.N;
        boolean z6 = f17Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        rn8 rn8Var = this.h;
        qn8 qn8Var = this.a;
        if (z6 && !f17Var3.d()) {
            qn8Var.r();
            rn8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = an.M(13.0f);
            textView.setText(an.h0(this.N.E, false, false));
        } else if (this.N.c() && d()) {
            rn8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = an.M(0.0f);
            textView.setText(oo6.M0(2131744921, null));
        } else {
            imageView.setVisibility(8);
            rn8Var.setVisibility(4);
        }
        f17 f17Var4 = this.N;
        String str = f17Var4.g;
        ba baVar = this.h0;
        if (str != null) {
            qn8Var.p(str, null, baVar);
        } else {
            String str2 = f17Var4.c;
            if (str2 != null) {
                qn8Var.p(str2, null, baVar);
            } else if (f17Var4.I == null) {
                qn8Var.setImageDrawable(baVar);
            } else if (!f17Var4.b || f17Var4.d()) {
                f17 f17Var5 = this.N;
                qn8Var.s(f17Var5.J, f17Var5.K, true);
                qn8Var.p("thumb://" + this.N.C + ":" + this.N.I, null, baVar);
            } else {
                qn8Var.p("vthumb://" + this.N.C + ":" + this.N.I, null, baVar);
            }
        }
        boolean z7 = z2 && PhotoViewer.R0(this.N.I);
        qn8Var.getImageReceiver().u0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        rn8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(f17Var.M);
        if (f17Var.c() && d()) {
            z5 = true;
        }
        setHighQuality(z5);
        j(f17Var.N, z);
    }

    public final void i(j17 j17Var) {
        this.x = false;
        this.O = j17Var;
        this.r = false;
        Drawable drawable = this.M ? this.h0 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = j17Var.M;
        qn8 qn8Var = this.a;
        if (photoSize != null) {
            qn8Var.m(mz5.i(photoSize, j17Var.K), null, drawable, j17Var);
        } else {
            TLRPC.PhotoSize photoSize2 = j17Var.L;
            if (photoSize2 != null) {
                qn8Var.m(mz5.i(photoSize2, j17Var.K), "80_80", drawable, j17Var);
            } else {
                String str = j17Var.c;
                if (str != null) {
                    qn8Var.p(str, null, drawable);
                } else if (TextUtils.isEmpty(j17Var.D)) {
                    TLRPC.Document document = j17Var.J;
                    if (document != null) {
                        hh7.N0(document);
                        TLRPC.VideoSize N0 = hh7.N0(j17Var.J);
                        TLRPC.Document document2 = j17Var.J;
                        if (N0 != null) {
                            this.a.h(1, -1L, mz5.d(N0, j17Var.J), mz5.c(gk4.y(document2.thumbs, 90, false, null, false), j17Var.J), j17Var, null, "52_52", null);
                        } else {
                            qn8Var.m(mz5.c(gk4.y(document2.thumbs, q28.q5, false, null, false), j17Var.J), null, drawable, j17Var);
                        }
                    } else {
                        qn8Var.setImageDrawable(drawable);
                    }
                } else {
                    mz5 g = mz5.g(j17Var.D);
                    if (j17Var.H && j17Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    qn8Var.m(g, null, drawable, j17Var);
                }
            }
        }
        boolean R0 = PhotoViewer.R0(j17Var.g());
        qn8Var.getImageReceiver().u0(!R0, true);
        this.d.setAlpha(R0 ? 0.0f : 1.0f);
        this.h.setAlpha(R0 ? 0.0f : 1.0f);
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
                gr2 gr2Var = new gr2(R.drawable.star_small_inner, 0);
                gr2Var.L = 0.7f;
                gr2Var.M = 0.7f;
                SpannableString spannableString = this.k0;
                spannableString.setSpan(gr2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.k0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.l0 == null) {
                    this.l0 = new SpannableString("l");
                    gr2 gr2Var2 = new gr2(R.drawable.msg_mini_lock2, 0);
                    SpannableString spannableString2 = this.l0;
                    spannableString2.setSpan(gr2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.l0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        qn8 qn8Var = this.a;
        qn8Var.setBlurredText(spannableStringBuilder);
        qn8Var.invalidate();
        this.b.invalidate();
    }

    public final void k(boolean z) {
        vk2 vk2Var = this.d;
        float alpha = vk2Var.getAlpha();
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
        rn8 rn8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(rn8Var, (Property<rn8, Float>) property, fArr), ObjectAnimator.ofFloat(vk2Var, (Property<vk2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new v48(this, (byte) 10));
        this.n.start();
    }

    public final void l(boolean z) {
        qn8 qn8Var;
        ye6 ye6Var = this.b;
        if (ye6Var == null || (qn8Var = this.a) == null || qn8Var.getMeasuredHeight() <= 0 || qn8Var.getMeasuredWidth() <= 0) {
            return;
        }
        r7b r7bVar = this.T;
        if (z) {
            if (r7bVar == null) {
                this.T = r7b.e(ye6Var);
            }
        } else if (r7bVar != null) {
            r7bVar.b(this);
            this.T = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        r7b r7bVar = this.T;
        if (r7bVar != null) {
            if (r7bVar.i) {
                this.T = r7b.e(this);
            } else {
                r7bVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r7b r7bVar = this.T;
        if (r7bVar != null) {
            r7bVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        f17 f17Var;
        j17 j17Var;
        if (this.n0) {
            return;
        }
        if (this.d.a.q || this.b.getScaleX() != 1.0f || (((f17Var = this.N) != null && PhotoViewer.R0(f17Var.I)) || ((j17Var = this.O) != null && PhotoViewer.R0(j17Var.g())))) {
            int l = fr2.l(fqd.u0(fqd.R9, this.R), this.m0);
            Paint paint = this.P;
            paint.setColor(l);
            qn8 qn8Var = this.a;
            canvas.drawRect(0.0f, 0.0f, qn8Var.getMeasuredWidth(), qn8Var.getMeasuredHeight(), paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        f17 f17Var = this.N;
        if (f17Var != null && f17Var.h() && this.N.d()) {
            sb.append(oo6.M0(2131753915, null));
        } else {
            f17 f17Var2 = this.N;
            if (f17Var2 == null || !f17Var2.b) {
                sb.append(oo6.M0(2131753901, null));
            } else {
                sb.append(oo6.M0(2131753886, null) + ", " + oo6.z(this.N.E));
            }
        }
        if (this.N != null) {
            sb.append(". ");
            sb.append(oo6.D0().y0().format(this.N.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, oo6.M0(2131747382, null)));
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(80.0f), TLObject.FLAG_30));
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
                this.y.c(this);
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

    public void setDelegate(tn8 tn8Var) {
        this.y = tn8Var;
    }

    public void setFastScrollDelegate(sn8 sn8Var) {
        this.j0 = sn8Var;
    }

    public void setHasSpoiler(boolean z) {
        g(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && d();
        if (this.V != z2) {
            this.V = z2;
            f17 f17Var = this.N;
            if (f17Var != null) {
                boolean z3 = f17Var.b;
                ImageView imageView = this.e;
                rn8 rn8Var = this.h;
                TextView textView = this.f;
                if (z3 && !f17Var.d()) {
                    this.a.r();
                    rn8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = an.M(13.0f);
                    textView.setText(an.h0(this.N.E, false, false));
                    return;
                }
                if (!this.N.c()) {
                    imageView.setVisibility(8);
                    rn8Var.setVisibility(4);
                } else {
                    rn8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = an.M(0.0f);
                    textView.setText(oo6.M0(2131744921, null));
                }
            }
        }
    }

    public void setIsVertical(boolean z) {
        this.L = z;
    }

    public void setItemSize(int i) {
        this.I = i;
        this.J = an.M(2.0f);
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
