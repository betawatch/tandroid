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
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qa8 extends FrameLayout implements c95 {
    public static final Rect o0 = new Rect();
    public boolean H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public final boolean M;
    public vp6 N;
    public zp6 O;
    public final Paint P;
    public AnimatorSet Q;
    public final ave R;
    public wna S;
    public vna T;
    public boolean U;
    public boolean V;
    public long W;
    public final ma8 a;
    public boolean a0;
    public final ks5 b;
    private Path b0;
    public final FrameLayout c;
    public Bitmap c0;
    public final cg2 d;
    public Float d0;
    public final ImageView e;
    public float e0;
    public final TextView f;
    public float f0;
    public float g0;
    public final na8 h;
    public final ba h0;
    public float i0;
    public oa8 j0;
    public SpannableString k0;
    public SpannableString l0;
    public int m0;
    public AnimatorSet n;
    public boolean n0;
    public boolean r;
    public boolean s;
    public final xp7 w;
    public boolean x;
    public pa8 y;

    public qa8(Context context, ave aveVar) {
        super(context);
        this.w = new xp7(this, (byte) 26);
        this.M = true;
        this.P = new Paint();
        this.b0 = new Path();
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = new ba(this);
        this.i0 = 1.0f;
        this.m0 = -1;
        this.R = aveVar;
        setWillNotDraw(false);
        ks5 ks5Var = new ks5((byte) 11, context, this);
        this.b = ks5Var;
        addView(ks5Var, f2i.c(80.0f, 80));
        ma8 ma8Var = new ma8(this, context);
        this.a = ma8Var;
        ma8Var.setBlurAllowed(true);
        ks5Var.addView(ma8Var, f2i.c(-1.0f, -1));
        na8 na8Var = new na8(context, (byte) 0);
        na8Var.b = new RectF();
        this.h = na8Var;
        na8Var.setWillNotDraw(false);
        na8Var.setPadding(pm.M(5.0f), 0, pm.M(5.0f), 0);
        ks5Var.addView(na8Var, f2i.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        na8Var.addView(imageView, f2i.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        na8Var.addView(textView, f2i.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        cg2 cg2Var = new cg2(24, aveVar, context);
        this.d = cg2Var;
        cg2Var.setDrawBackgroundAsArc(7);
        cg2Var.b(eve.Q9, eve.R9, eve.P9);
        addView(cg2Var, f2i.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        cg2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, f2i.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.I = pm.M(80.0f);
    }

    private void setSquareLayout(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = i;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        cg2 cg2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) cg2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = pm.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        cg2Var.setDrawBackgroundAsArc(6);
        this.H = true;
        requestLayout();
    }

    @Override // c95
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.e0 == f && this.f0 == f2) {
                return;
            }
            this.e0 = f;
            this.f0 = f2;
            b();
            ma8 ma8Var = this.a;
            if (ma8Var.getImageReceiver().B()) {
                return;
            }
            ma8Var.invalidate();
        }
    }

    public final void b() {
        float f = 1.0f / this.e0;
        int width = getWidth();
        cg2 cg2Var = this.d;
        float right = width - cg2Var.getRight();
        float top = cg2Var.getTop();
        cg2Var.setPivotX(cg2Var.getWidth());
        cg2Var.setPivotY(0.0f);
        cg2Var.setScaleX(this.f0 * this.g0 * f);
        cg2Var.setScaleY(this.f0 * this.g0 * f);
        cg2Var.setTranslationX(right - (right * f));
        cg2Var.setTranslationY((top * f) - top);
        na8 na8Var = this.h;
        float left = na8Var.getLeft();
        float height = this.b.getHeight() - na8Var.getBottom();
        na8Var.setPivotX(0.0f);
        na8Var.setPivotY(na8Var.getHeight());
        na8Var.setScaleX(f);
        na8Var.setScaleY(f);
        na8Var.setTranslationX((left * f) - left);
        na8Var.setTranslationY(height - (f * height));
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
            cg2 cg2Var = this.d;
            float f = cg2Var.a.q ? 0.787f : 1.0f;
            ks5 ks5Var = this.b;
            ks5Var.setScaleX(f);
            ks5Var.setScaleY(cg2Var.a.q ? 0.787f : 1.0f);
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
            ks5 ks5Var = this.b;
            if (z2) {
                this.Q = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ks5Var, (Property<ks5, Float>) View.SCALE_X, z ? 0.787f : 1.0f);
                ofFloat.addUpdateListener(new x46(this, (byte) 16));
                this.Q.playTogether(ofFloat, ObjectAnimator.ofFloat(ks5Var, (Property<ks5, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.Q.setDuration(200L);
                this.Q.addListener(new ph4(this, z, (byte) 19));
                this.Q.start();
            } else {
                ks5Var.setScaleX(z ? 0.787f : 1.0f);
                ks5Var.setScaleY(z ? 0.787f : 1.0f);
                c();
            }
        }
        vp6 vp6Var = this.N;
        if (vp6Var != null && vp6Var.c() && d()) {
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
            ma8 ma8Var = this.a;
            if (isLaidOut) {
                this.c0 = pm.M3(ma8Var);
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
            ma8Var.setHasBlur(z);
            ma8Var.invalidate();
            if (z) {
                l(z);
            }
        }
    }

    public cg2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (!this.H || getVisibility() != 0 || getAlpha() != 1.0f || getScaleX() != 1.0f || getScaleY() != 1.0f || getClipToOutline()) {
            return 0;
        }
        ks5 ks5Var = this.b;
        if (ks5Var.getScaleX() == 1.0f && ks5Var.getScaleY() == 1.0f) {
            return 0;
        }
        return im2.l(eve.u0(eve.R9, this.R), this.m0);
    }

    public vf0 getImageView() {
        return this.a;
    }

    public vp6 getPhotoEntry() {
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

    public final void h(vp6 vp6Var, boolean z, boolean z2, boolean z3, boolean z4) {
        oa8 oa8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        vp6 vp6Var2 = this.N;
        xp7 xp7Var = this.w;
        if (vp6Var2 != null && vp6Var2 != vp6Var) {
            ArrayList arrayList2 = vp6Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(xp7Var);
            }
            if (vp6Var2.Z != null && ((arrayList = vp6Var2.a0) == null || arrayList.isEmpty())) {
                vp6.b0.cancelRunnable(vp6Var2.Z);
                vp6Var2.Z = null;
                vp6Var2.X = false;
            }
        }
        this.N = vp6Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((oa8Var = this.j0) == null || !((p52) ((rc1) oa8Var).b).w)) {
            vp6Var.j(xp7Var, false);
        }
        vp6 vp6Var3 = this.N;
        boolean z6 = vp6Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        na8 na8Var = this.h;
        ma8 ma8Var = this.a;
        if (z6 && !vp6Var3.d()) {
            ma8Var.r();
            na8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pm.M(13.0f);
            textView.setText(pm.h0(this.N.E, false, false));
        } else if (this.N.c() && d()) {
            na8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pm.M(0.0f);
            textView.setText(md6.M0(2131744888, null));
        } else {
            imageView.setVisibility(8);
            na8Var.setVisibility(4);
        }
        vp6 vp6Var4 = this.N;
        String str = vp6Var4.g;
        ba baVar = this.h0;
        if (str != null) {
            ma8Var.p(str, null, baVar);
        } else {
            String str2 = vp6Var4.c;
            if (str2 != null) {
                ma8Var.p(str2, null, baVar);
            } else if (vp6Var4.I == null) {
                ma8Var.setImageDrawable(baVar);
            } else if (!vp6Var4.b || vp6Var4.d()) {
                vp6 vp6Var5 = this.N;
                ma8Var.s(vp6Var5.J, vp6Var5.K, true);
                ma8Var.p("thumb://" + this.N.C + ":" + this.N.I, null, baVar);
            } else {
                ma8Var.p("vthumb://" + this.N.C + ":" + this.N.I, null, baVar);
            }
        }
        boolean z7 = z2 && PhotoViewer.S0(this.N.I);
        ma8Var.getImageReceiver().t0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        na8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(vp6Var.M);
        if (vp6Var.c() && d()) {
            z5 = true;
        }
        setHighQuality(z5);
        j(vp6Var.N, z);
    }

    public final void i(zp6 zp6Var) {
        this.x = false;
        this.O = zp6Var;
        this.r = false;
        Drawable drawable = this.M ? this.h0 : getResources().getDrawable(R.drawable.nophotos);
        qnc qncVar = zp6Var.M;
        ma8 ma8Var = this.a;
        if (qncVar != null) {
            ma8Var.m(vo5.h(qncVar, zp6Var.K), null, drawable, zp6Var);
        } else {
            qnc qncVar2 = zp6Var.L;
            if (qncVar2 != null) {
                ma8Var.m(vo5.h(qncVar2, zp6Var.K), "80_80", drawable, zp6Var);
            } else {
                String str = zp6Var.c;
                if (str != null) {
                    ma8Var.p(str, null, drawable);
                } else if (TextUtils.isEmpty(zp6Var.D)) {
                    dsb dsbVar = zp6Var.J;
                    if (dsbVar != null) {
                        n57.N0(dsbVar);
                        hbd N0 = n57.N0(zp6Var.J);
                        dsb dsbVar2 = zp6Var.J;
                        if (N0 != null) {
                            this.a.i(1, -1L, vo5.d(N0, zp6Var.J), vo5.c(sc4.y(dsbVar2.thumbs, 90, false, null, false), zp6Var.J), zp6Var, null, "52_52", null);
                        } else {
                            ma8Var.m(vo5.c(sc4.y(dsbVar2.thumbs, jq7.q5, false, null, false), zp6Var.J), null, drawable, zp6Var);
                        }
                    } else {
                        ma8Var.setImageDrawable(drawable);
                    }
                } else {
                    vo5 g = vo5.g(zp6Var.D);
                    if (zp6Var.H && zp6Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    ma8Var.m(g, null, drawable, zp6Var);
                }
            }
        }
        boolean S0 = PhotoViewer.S0(zp6Var.g());
        ma8Var.getImageReceiver().t0(!S0, true);
        this.d.setAlpha(S0 ? 0.0f : 1.0f);
        this.h.setAlpha(S0 ? 0.0f : 1.0f);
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
                jm2 jm2Var = new jm2(R.drawable.star_small_inner, 0);
                jm2Var.L = 0.7f;
                jm2Var.M = 0.7f;
                SpannableString spannableString = this.k0;
                spannableString.setSpan(jm2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.k0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.l0 == null) {
                    this.l0 = new SpannableString("l");
                    jm2 jm2Var2 = new jm2(R.drawable.msg_mini_lock2, 0);
                    SpannableString spannableString2 = this.l0;
                    spannableString2.setSpan(jm2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.l0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        ma8 ma8Var = this.a;
        ma8Var.setBlurredText(spannableStringBuilder);
        ma8Var.invalidate();
        this.b.invalidate();
    }

    public final void k(boolean z) {
        cg2 cg2Var = this.d;
        float alpha = cg2Var.getAlpha();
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
        na8 na8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(na8Var, (Property<na8, Float>) property, fArr), ObjectAnimator.ofFloat(cg2Var, (Property<cg2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new rr7(this, (byte) 11));
        this.n.start();
    }

    public final void l(boolean z) {
        ma8 ma8Var;
        ks5 ks5Var = this.b;
        if (ks5Var == null || (ma8Var = this.a) == null || ma8Var.getMeasuredHeight() <= 0 || ma8Var.getMeasuredWidth() <= 0) {
            return;
        }
        vna vnaVar = this.T;
        if (z) {
            if (vnaVar == null) {
                this.T = vna.e(ks5Var);
            }
        } else if (vnaVar != null) {
            vnaVar.b(this);
            this.T = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        vna vnaVar = this.T;
        if (vnaVar != null) {
            if (vnaVar.i) {
                this.T = vna.e(this);
            } else {
                vnaVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vna vnaVar = this.T;
        if (vnaVar != null) {
            vnaVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        vp6 vp6Var;
        zp6 zp6Var;
        if (this.n0) {
            return;
        }
        if (this.d.a.q || this.b.getScaleX() != 1.0f || (((vp6Var = this.N) != null && PhotoViewer.S0(vp6Var.I)) || ((zp6Var = this.O) != null && PhotoViewer.S0(zp6Var.g())))) {
            int l = im2.l(eve.u0(eve.R9, this.R), this.m0);
            Paint paint = this.P;
            paint.setColor(l);
            ma8 ma8Var = this.a;
            canvas.drawRect(0.0f, 0.0f, ma8Var.getMeasuredWidth(), ma8Var.getMeasuredHeight(), paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        vp6 vp6Var = this.N;
        if (vp6Var != null && vp6Var.h() && this.N.d()) {
            sb.append(md6.M0(2131753915, null));
        } else {
            vp6 vp6Var2 = this.N;
            if (vp6Var2 == null || !vp6Var2.b) {
                sb.append(md6.M0(2131753901, null));
            } else {
                sb.append(md6.M0(2131753886, null) + ", " + md6.z(this.N.E));
            }
        }
        if (this.N != null) {
            sb.append(". ");
            sb.append(md6.D0().y0().format(this.N.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, md6.M0(2131747349, null)));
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), TLObject.FLAG_30));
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
                this.y.d(this);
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

    public void setDelegate(pa8 pa8Var) {
        this.y = pa8Var;
    }

    public void setFastScrollDelegate(oa8 oa8Var) {
        this.j0 = oa8Var;
    }

    public void setHasSpoiler(boolean z) {
        g(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && d();
        if (this.V != z2) {
            this.V = z2;
            vp6 vp6Var = this.N;
            if (vp6Var != null) {
                boolean z3 = vp6Var.b;
                ImageView imageView = this.e;
                na8 na8Var = this.h;
                TextView textView = this.f;
                if (z3 && !vp6Var.d()) {
                    this.a.r();
                    na8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pm.M(13.0f);
                    textView.setText(pm.h0(this.N.E, false, false));
                    return;
                }
                if (!this.N.c()) {
                    imageView.setVisibility(8);
                    na8Var.setVisibility(4);
                } else {
                    na8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = pm.M(0.0f);
                    textView.setText(md6.M0(2131744888, null));
                }
            }
        }
    }

    public void setIsVertical(boolean z) {
        this.L = z;
    }

    public void setItemSize(int i) {
        this.I = i;
        this.J = pm.M(2.0f);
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
