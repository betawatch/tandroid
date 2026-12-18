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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mn8 extends FrameLayout implements wg5 {
    public static final Rect o0 = new Rect();
    public boolean H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public final boolean M;
    public p07 N;
    public t07 O;
    public final Paint P;
    public AnimatorSet Q;
    public final f6c R;
    public b7b S;
    public a7b T;
    public boolean U;
    public boolean V;
    public long W;
    public final in8 a;
    public boolean a0;
    public final la6 b;
    private Path b0;
    public final FrameLayout c;
    public Bitmap c0;
    public final ck2 d;
    public Float d0;
    public final ImageView e;
    public float e0;
    public final TextView f;
    public float f0;
    public float g0;
    public final jn8 h;
    public final ba h0;
    public float i0;
    public kn8 j0;
    public SpannableString k0;
    public SpannableString l0;
    public int m0;
    public AnimatorSet n;
    public boolean n0;
    public boolean r;
    public boolean s;
    public final p88 w;
    public boolean x;
    public ln8 y;

    public mn8(Context context, f6c f6cVar) {
        super(context);
        this.w = new p88(this, (byte) 20);
        this.M = true;
        this.P = new Paint();
        this.b0 = new Path();
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = new ba(this);
        this.i0 = 1.0f;
        this.m0 = -1;
        this.R = f6cVar;
        setWillNotDraw(false);
        la6 la6Var = new la6((byte) 9, context, this);
        this.b = la6Var;
        addView(la6Var, zdf.c(80.0f, 80));
        in8 in8Var = new in8(this, context);
        this.a = in8Var;
        in8Var.setBlurAllowed(true);
        la6Var.addView(in8Var, zdf.c(-1.0f, -1));
        jn8 jn8Var = new jn8(context, (byte) 0);
        jn8Var.b = new RectF();
        this.h = jn8Var;
        jn8Var.setWillNotDraw(false);
        jn8Var.setPadding(cm.M(5.0f), 0, cm.M(5.0f), 0);
        la6Var.addView(jn8Var, zdf.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        jn8Var.addView(imageView, zdf.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        jn8Var.addView(textView, zdf.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        ck2 ck2Var = new ck2(24, f6cVar, context);
        this.d = ck2Var;
        ck2Var.setDrawBackgroundAsArc(7);
        ck2Var.b(j6c.Q9, j6c.R9, j6c.P9);
        addView(ck2Var, zdf.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        ck2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, zdf.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.I = cm.M(80.0f);
    }

    private void setSquareLayout(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = i;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        ck2 ck2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ck2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = cm.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        ck2Var.setDrawBackgroundAsArc(6);
        this.H = true;
        requestLayout();
    }

    @Override // wg5
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.e0 == f && this.f0 == f2) {
                return;
            }
            this.e0 = f;
            this.f0 = f2;
            b();
            in8 in8Var = this.a;
            if (in8Var.getImageReceiver().B()) {
                return;
            }
            in8Var.invalidate();
        }
    }

    public final void b() {
        float f = 1.0f / this.e0;
        int width = getWidth();
        ck2 ck2Var = this.d;
        float right = width - ck2Var.getRight();
        float top = ck2Var.getTop();
        ck2Var.setPivotX(ck2Var.getWidth());
        ck2Var.setPivotY(0.0f);
        ck2Var.setScaleX(this.f0 * this.g0 * f);
        ck2Var.setScaleY(this.f0 * this.g0 * f);
        ck2Var.setTranslationX(right - (right * f));
        ck2Var.setTranslationY((top * f) - top);
        jn8 jn8Var = this.h;
        float left = jn8Var.getLeft();
        float height = this.b.getHeight() - jn8Var.getBottom();
        jn8Var.setPivotX(0.0f);
        jn8Var.setPivotY(jn8Var.getHeight());
        jn8Var.setScaleX(f);
        jn8Var.setScaleY(f);
        jn8Var.setTranslationX((left * f) - left);
        jn8Var.setTranslationY(height - (f * height));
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
            ck2 ck2Var = this.d;
            float f = ck2Var.a.q ? 0.787f : 1.0f;
            la6 la6Var = this.b;
            la6Var.setScaleX(f);
            la6Var.setScaleY(ck2Var.a.q ? 0.787f : 1.0f);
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
            la6 la6Var = this.b;
            if (z2) {
                this.Q = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(la6Var, (Property<la6, Float>) View.SCALE_X, z ? 0.787f : 1.0f);
                ofFloat.addUpdateListener(new yk6(this, (byte) 14));
                this.Q.playTogether(ofFloat, ObjectAnimator.ofFloat(la6Var, (Property<la6, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.Q.setDuration(200L);
                this.Q.addListener(new ro4((byte) 19, this, z));
                this.Q.start();
            } else {
                la6Var.setScaleX(z ? 0.787f : 1.0f);
                la6Var.setScaleY(z ? 0.787f : 1.0f);
                c();
            }
        }
        p07 p07Var = this.N;
        if (p07Var != null && p07Var.c() && d()) {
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
            in8 in8Var = this.a;
            if (isLaidOut) {
                this.c0 = cm.K3(in8Var);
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
            in8Var.setHasBlur(z);
            in8Var.invalidate();
            if (z) {
                l(z);
            }
        }
    }

    public ck2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (!this.H || getVisibility() != 0 || getAlpha() != 1.0f || getScaleX() != 1.0f || getScaleY() != 1.0f || getClipToOutline()) {
            return 0;
        }
        la6 la6Var = this.b;
        if (la6Var.getScaleX() == 1.0f && la6Var.getScaleY() == 1.0f) {
            return 0;
        }
        return lq2.k(j6c.u0(j6c.R9, this.R), this.m0);
    }

    public xf0 getImageView() {
        return this.a;
    }

    public p07 getPhotoEntry() {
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

    public final void h(p07 p07Var, boolean z, boolean z2, boolean z3, boolean z4) {
        kn8 kn8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        p07 p07Var2 = this.N;
        p88 p88Var = this.w;
        if (p07Var2 != null && p07Var2 != p07Var) {
            ArrayList arrayList2 = p07Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(p88Var);
            }
            if (p07Var2.Z != null && ((arrayList = p07Var2.a0) == null || arrayList.isEmpty())) {
                p07.b0.cancelRunnable(p07Var2.Z);
                p07Var2.Z = null;
                p07Var2.X = false;
            }
        }
        this.N = p07Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((kn8Var = this.j0) == null || !((q82) ((wf1) kn8Var).b).w)) {
            p07Var.j(p88Var, false);
        }
        p07 p07Var3 = this.N;
        boolean z6 = p07Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        jn8 jn8Var = this.h;
        in8 in8Var = this.a;
        if (z6 && !p07Var3.d()) {
            in8Var.r();
            jn8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cm.M(13.0f);
            textView.setText(cm.h0(this.N.E, false, false));
        } else if (this.N.c() && d()) {
            jn8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cm.M(0.0f);
            textView.setText(on6.M0(2131744963, null));
        } else {
            imageView.setVisibility(8);
            jn8Var.setVisibility(4);
        }
        p07 p07Var4 = this.N;
        String str = p07Var4.g;
        ba baVar = this.h0;
        if (str != null) {
            in8Var.p(str, null, baVar);
        } else {
            String str2 = p07Var4.c;
            if (str2 != null) {
                in8Var.p(str2, null, baVar);
            } else if (p07Var4.I == null) {
                in8Var.setImageDrawable(baVar);
            } else if (!p07Var4.b || p07Var4.d()) {
                p07 p07Var5 = this.N;
                in8Var.s(p07Var5.J, p07Var5.K, true);
                in8Var.p("thumb://" + this.N.C + ":" + this.N.I, null, baVar);
            } else {
                in8Var.p("vthumb://" + this.N.C + ":" + this.N.I, null, baVar);
            }
        }
        boolean z7 = z2 && PhotoViewer.Q0(this.N.I);
        in8Var.getImageReceiver().u0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        jn8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(p07Var.M);
        if (p07Var.c() && d()) {
            z5 = true;
        }
        setHighQuality(z5);
        j(p07Var.N, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(t07 t07Var) {
        in8 in8Var;
        this.x = false;
        this.O = t07Var;
        this.r = false;
        Drawable drawable = this.M ? this.h0 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = t07Var.M;
        in8 in8Var2 = this.a;
        if (photoSize != null) {
            in8Var2.m(qy5.i(photoSize, t07Var.K), null, drawable, t07Var);
        } else {
            TLRPC.PhotoSize photoSize2 = t07Var.L;
            if (photoSize2 != null) {
                in8Var2.m(qy5.i(photoSize2, t07Var.K), "80_80", drawable, t07Var);
            } else {
                String str = t07Var.c;
                if (str != null) {
                    in8Var2.p(str, null, drawable);
                } else {
                    if (TextUtils.isEmpty(t07Var.D)) {
                        TLRPC.Document document = t07Var.J;
                        if (document != null) {
                            ug7.K0(document);
                            TLRPC.VideoSize K0 = ug7.K0(t07Var.J);
                            TLRPC.Document document2 = t07Var.J;
                            if (K0 != null) {
                                in8Var2.h(1, -1L, qy5.d(K0, t07Var.J), qy5.c(kj4.x(document2.thumbs, 90, false, null, false), t07Var.J), t07Var, null, "52_52", null);
                                in8Var = in8Var2;
                            } else {
                                in8Var = in8Var2;
                                in8Var.m(qy5.c(kj4.x(document2.thumbs, v18.q5, false, null, false), t07Var.J), null, drawable, t07Var);
                            }
                        } else {
                            in8Var = in8Var2;
                            in8Var.setImageDrawable(drawable);
                        }
                        boolean Q0 = PhotoViewer.Q0(t07Var.g());
                        in8Var.getImageReceiver().u0(!Q0, true);
                        this.d.setAlpha(!Q0 ? 0.0f : 1.0f);
                        this.h.setAlpha(Q0 ? 0.0f : 1.0f);
                        requestLayout();
                        setHasSpoiler(false);
                        setHighQuality(false);
                        j(0L, false);
                    }
                    qy5 g = qy5.g(t07Var.D);
                    if (t07Var.H && t07Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    in8Var2.m(g, null, drawable, t07Var);
                }
            }
        }
        in8Var = in8Var2;
        boolean Q02 = PhotoViewer.Q0(t07Var.g());
        in8Var.getImageReceiver().u0(!Q02, true);
        this.d.setAlpha(!Q02 ? 0.0f : 1.0f);
        this.h.setAlpha(Q02 ? 0.0f : 1.0f);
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
                mq2 mq2Var = new mq2(R.drawable.star_small_inner, 0);
                mq2Var.L = 0.7f;
                mq2Var.M = 0.7f;
                SpannableString spannableString = this.k0;
                spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.k0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.l0 == null) {
                    this.l0 = new SpannableString("l");
                    mq2 mq2Var2 = new mq2(R.drawable.msg_mini_lock2, 0);
                    SpannableString spannableString2 = this.l0;
                    spannableString2.setSpan(mq2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.l0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        in8 in8Var = this.a;
        in8Var.setBlurredText(spannableStringBuilder);
        in8Var.invalidate();
        this.b.invalidate();
    }

    public final void k(boolean z) {
        ck2 ck2Var = this.d;
        float alpha = ck2Var.getAlpha();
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
        jn8 jn8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(jn8Var, (Property<jn8, Float>) property, fArr), ObjectAnimator.ofFloat(ck2Var, (Property<ck2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new ra8(this, (byte) 8));
        this.n.start();
    }

    public final void l(boolean z) {
        in8 in8Var;
        la6 la6Var = this.b;
        if (la6Var == null || (in8Var = this.a) == null || in8Var.getMeasuredHeight() <= 0 || in8Var.getMeasuredWidth() <= 0) {
            return;
        }
        a7b a7bVar = this.T;
        if (z) {
            if (a7bVar == null) {
                this.T = a7b.e(la6Var);
            }
        } else if (a7bVar != null) {
            a7bVar.b(this);
            this.T = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a7b a7bVar = this.T;
        if (a7bVar != null) {
            if (a7bVar.i) {
                this.T = a7b.e(this);
            } else {
                a7bVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a7b a7bVar = this.T;
        if (a7bVar != null) {
            a7bVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        p07 p07Var;
        t07 t07Var;
        if (this.n0) {
            return;
        }
        if (this.d.a.q || this.b.getScaleX() != 1.0f || (((p07Var = this.N) != null && PhotoViewer.Q0(p07Var.I)) || ((t07Var = this.O) != null && PhotoViewer.Q0(t07Var.g())))) {
            int k = lq2.k(j6c.u0(j6c.R9, this.R), this.m0);
            Paint paint = this.P;
            paint.setColor(k);
            in8 in8Var = this.a;
            canvas.drawRect(0.0f, 0.0f, in8Var.getMeasuredWidth(), in8Var.getMeasuredHeight(), paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        p07 p07Var = this.N;
        if (p07Var != null && p07Var.h() && this.N.d()) {
            sb.append(on6.M0(2131753947, null));
        } else {
            p07 p07Var2 = this.N;
            if (p07Var2 == null || !p07Var2.b) {
                sb.append(on6.M0(2131753933, null));
            } else {
                sb.append(on6.M0(2131753918, null) + ", " + on6.z(this.N.E));
            }
        }
        if (this.N != null) {
            sb.append(". ");
            sb.append(on6.D0().y0().format(this.N.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, on6.M0(2131747423, null)));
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(80.0f), TLObject.FLAG_30));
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

    public void setDelegate(ln8 ln8Var) {
        this.y = ln8Var;
    }

    public void setFastScrollDelegate(kn8 kn8Var) {
        this.j0 = kn8Var;
    }

    public void setHasSpoiler(boolean z) {
        g(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && d();
        if (this.V != z2) {
            this.V = z2;
            p07 p07Var = this.N;
            if (p07Var != null) {
                boolean z3 = p07Var.b;
                ImageView imageView = this.e;
                jn8 jn8Var = this.h;
                TextView textView = this.f;
                if (z3 && !p07Var.d()) {
                    this.a.r();
                    jn8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cm.M(13.0f);
                    textView.setText(cm.h0(this.N.E, false, false));
                    return;
                }
                if (!this.N.c()) {
                    imageView.setVisibility(8);
                    jn8Var.setVisibility(4);
                } else {
                    jn8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cm.M(0.0f);
                    textView.setText(on6.M0(2131744963, null));
                }
            }
        }
    }

    public void setIsVertical(boolean z) {
        this.L = z;
    }

    public void setItemSize(int i) {
        this.I = i;
        this.J = cm.M(2.0f);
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
