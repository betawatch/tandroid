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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uo8 extends FrameLayout implements uh5 {
    public static final Rect o0 = new Rect();
    public boolean H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public final boolean M;
    public t17 N;
    public x17 O;
    public final Paint P;
    public AnimatorSet Q;
    public final krd R;
    public r8b S;
    public q8b T;
    public boolean U;
    public boolean V;
    public long W;
    public final qo8 a;
    public boolean a0;
    public final af6 b;
    private Path b0;
    public final FrameLayout c;
    public Bitmap c0;
    public final wk2 d;
    public Float d0;
    public final ImageView e;
    public float e0;
    public final TextView f;
    public float f0;
    public float g0;
    public final ro8 h;
    public final ba h0;
    public float i0;
    public so8 j0;
    public SpannableString k0;
    public SpannableString l0;
    public int m0;
    public AnimatorSet n;
    public boolean n0;
    public boolean r;
    public boolean s;
    public final s28 w;
    public boolean x;
    public to8 y;

    public uo8(Context context, krd krdVar) {
        super(context);
        this.w = new s28(this, (byte) 26);
        this.M = true;
        this.P = new Paint();
        this.b0 = new Path();
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = new ba(this);
        this.i0 = 1.0f;
        this.m0 = -1;
        this.R = krdVar;
        setWillNotDraw(false);
        af6 af6Var = new af6((byte) 8, context, this);
        this.b = af6Var;
        addView(af6Var, tzg.c(80.0f, 80));
        qo8 qo8Var = new qo8(this, context);
        this.a = qo8Var;
        qo8Var.setBlurAllowed(true);
        af6Var.addView(qo8Var, tzg.c(-1.0f, -1));
        ro8 ro8Var = new ro8(context, (byte) 0);
        ro8Var.b = new RectF();
        this.h = ro8Var;
        ro8Var.setWillNotDraw(false);
        ro8Var.setPadding(an.M(5.0f), 0, an.M(5.0f), 0);
        af6Var.addView(ro8Var, tzg.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        ro8Var.addView(imageView, tzg.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ro8Var.addView(textView, tzg.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        wk2 wk2Var = new wk2(24, krdVar, context);
        this.d = wk2Var;
        wk2Var.setDrawBackgroundAsArc(7);
        wk2Var.b(ord.Q9, ord.R9, ord.P9);
        addView(wk2Var, tzg.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        wk2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, tzg.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.I = an.M(80.0f);
    }

    private void setSquareLayout(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = i;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        wk2 wk2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) wk2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = an.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        wk2Var.setDrawBackgroundAsArc(6);
        this.H = true;
        requestLayout();
    }

    @Override // uh5
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.e0 == f && this.f0 == f2) {
                return;
            }
            this.e0 = f;
            this.f0 = f2;
            b();
            qo8 qo8Var = this.a;
            if (qo8Var.getImageReceiver().B()) {
                return;
            }
            qo8Var.invalidate();
        }
    }

    public final void b() {
        float f = 1.0f / this.e0;
        int width = getWidth();
        wk2 wk2Var = this.d;
        float right = width - wk2Var.getRight();
        float top = wk2Var.getTop();
        wk2Var.setPivotX(wk2Var.getWidth());
        wk2Var.setPivotY(0.0f);
        wk2Var.setScaleX(this.f0 * this.g0 * f);
        wk2Var.setScaleY(this.f0 * this.g0 * f);
        wk2Var.setTranslationX(right - (right * f));
        wk2Var.setTranslationY((top * f) - top);
        ro8 ro8Var = this.h;
        float left = ro8Var.getLeft();
        float height = this.b.getHeight() - ro8Var.getBottom();
        ro8Var.setPivotX(0.0f);
        ro8Var.setPivotY(ro8Var.getHeight());
        ro8Var.setScaleX(f);
        ro8Var.setScaleY(f);
        ro8Var.setTranslationX((left * f) - left);
        ro8Var.setTranslationY(height - (f * height));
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
            wk2 wk2Var = this.d;
            float f = wk2Var.a.q ? 0.787f : 1.0f;
            af6 af6Var = this.b;
            af6Var.setScaleX(f);
            af6Var.setScaleY(wk2Var.a.q ? 0.787f : 1.0f);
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
            af6 af6Var = this.b;
            if (z2) {
                this.Q = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(af6Var, (Property<af6, Float>) View.SCALE_X, z ? 0.787f : 1.0f);
                ofFloat.addUpdateListener(new lg6(this, (byte) 16));
                this.Q.playTogether(ofFloat, ObjectAnimator.ofFloat(af6Var, (Property<af6, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.Q.setDuration(200L);
                this.Q.addListener(new pp4((byte) 19, this, z));
                this.Q.start();
            } else {
                af6Var.setScaleX(z ? 0.787f : 1.0f);
                af6Var.setScaleY(z ? 0.787f : 1.0f);
                c();
            }
        }
        t17 t17Var = this.N;
        if (t17Var != null && t17Var.c() && d()) {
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
            qo8 qo8Var = this.a;
            if (isLaidOut) {
                this.c0 = an.M3(qo8Var);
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
            qo8Var.setHasBlur(z);
            qo8Var.invalidate();
            if (z) {
                l(z);
            }
        }
    }

    public wk2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (!this.H || getVisibility() != 0 || getAlpha() != 1.0f || getScaleX() != 1.0f || getScaleY() != 1.0f || getClipToOutline()) {
            return 0;
        }
        af6 af6Var = this.b;
        if (af6Var.getScaleX() == 1.0f && af6Var.getScaleY() == 1.0f) {
            return 0;
        }
        return gr2.l(ord.u0(ord.R9, this.R), this.m0);
    }

    public vg0 getImageView() {
        return this.a;
    }

    public t17 getPhotoEntry() {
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

    public final void h(t17 t17Var, boolean z, boolean z2, boolean z3, boolean z4) {
        so8 so8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        t17 t17Var2 = this.N;
        s28 s28Var = this.w;
        if (t17Var2 != null && t17Var2 != t17Var) {
            ArrayList arrayList2 = t17Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(s28Var);
            }
            if (t17Var2.Z != null && ((arrayList = t17Var2.a0) == null || arrayList.isEmpty())) {
                t17.b0.cancelRunnable(t17Var2.Z);
                t17Var2.Z = null;
                t17Var2.X = false;
            }
        }
        this.N = t17Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((so8Var = this.j0) == null || !((g92) ((ue1) so8Var).b).w)) {
            t17Var.j(s28Var, false);
        }
        t17 t17Var3 = this.N;
        boolean z6 = t17Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        ro8 ro8Var = this.h;
        qo8 qo8Var = this.a;
        if (z6 && !t17Var3.d()) {
            qo8Var.r();
            ro8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = an.M(13.0f);
            textView.setText(an.h0(this.N.E, false, false));
        } else if (this.N.c() && d()) {
            ro8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = an.M(0.0f);
            textView.setText(qo6.M0(2131744921, null));
        } else {
            imageView.setVisibility(8);
            ro8Var.setVisibility(4);
        }
        t17 t17Var4 = this.N;
        String str = t17Var4.g;
        ba baVar = this.h0;
        if (str != null) {
            qo8Var.p(str, null, baVar);
        } else {
            String str2 = t17Var4.c;
            if (str2 != null) {
                qo8Var.p(str2, null, baVar);
            } else if (t17Var4.I == null) {
                qo8Var.setImageDrawable(baVar);
            } else if (!t17Var4.b || t17Var4.d()) {
                t17 t17Var5 = this.N;
                qo8Var.s(t17Var5.J, t17Var5.K, true);
                qo8Var.p("thumb://" + this.N.C + ":" + this.N.I, null, baVar);
            } else {
                qo8Var.p("vthumb://" + this.N.C + ":" + this.N.I, null, baVar);
            }
        }
        boolean z7 = z2 && PhotoViewer.R0(this.N.I);
        qo8Var.getImageReceiver().u0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        ro8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(t17Var.M);
        if (t17Var.c() && d()) {
            z5 = true;
        }
        setHighQuality(z5);
        j(t17Var.N, z);
    }

    public final void i(x17 x17Var) {
        this.x = false;
        this.O = x17Var;
        this.r = false;
        Drawable drawable = this.M ? this.h0 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = x17Var.M;
        qo8 qo8Var = this.a;
        if (photoSize != null) {
            qo8Var.m(oz5.i(photoSize, x17Var.K), null, drawable, x17Var);
        } else {
            TLRPC.PhotoSize photoSize2 = x17Var.L;
            if (photoSize2 != null) {
                qo8Var.m(oz5.i(photoSize2, x17Var.K), "80_80", drawable, x17Var);
            } else {
                String str = x17Var.c;
                if (str != null) {
                    qo8Var.p(str, null, drawable);
                } else if (TextUtils.isEmpty(x17Var.D)) {
                    TLRPC.Document document = x17Var.J;
                    if (document != null) {
                        vh7.N0(document);
                        TLRPC.VideoSize N0 = vh7.N0(x17Var.J);
                        TLRPC.Document document2 = x17Var.J;
                        if (N0 != null) {
                            this.a.h(1, -1L, oz5.d(N0, x17Var.J), oz5.c(hk4.y(document2.thumbs, 90, false, null, false), x17Var.J), x17Var, null, "52_52", null);
                        } else {
                            qo8Var.m(oz5.c(hk4.y(document2.thumbs, e38.q5, false, null, false), x17Var.J), null, drawable, x17Var);
                        }
                    } else {
                        qo8Var.setImageDrawable(drawable);
                    }
                } else {
                    oz5 g = oz5.g(x17Var.D);
                    if (x17Var.H && x17Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    qo8Var.m(g, null, drawable, x17Var);
                }
            }
        }
        boolean R0 = PhotoViewer.R0(x17Var.g());
        qo8Var.getImageReceiver().u0(!R0, true);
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
                hr2 hr2Var = new hr2(R.drawable.star_small_inner, 0);
                hr2Var.L = 0.7f;
                hr2Var.M = 0.7f;
                SpannableString spannableString = this.k0;
                spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.k0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.l0 == null) {
                    this.l0 = new SpannableString("l");
                    hr2 hr2Var2 = new hr2(R.drawable.msg_mini_lock2, 0);
                    SpannableString spannableString2 = this.l0;
                    spannableString2.setSpan(hr2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.l0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        qo8 qo8Var = this.a;
        qo8Var.setBlurredText(spannableStringBuilder);
        qo8Var.invalidate();
        this.b.invalidate();
    }

    public final void k(boolean z) {
        wk2 wk2Var = this.d;
        float alpha = wk2Var.getAlpha();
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
        ro8 ro8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(ro8Var, (Property<ro8, Float>) property, fArr), ObjectAnimator.ofFloat(wk2Var, (Property<wk2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new j58(this, (byte) 10));
        this.n.start();
    }

    public final void l(boolean z) {
        qo8 qo8Var;
        af6 af6Var = this.b;
        if (af6Var == null || (qo8Var = this.a) == null || qo8Var.getMeasuredHeight() <= 0 || qo8Var.getMeasuredWidth() <= 0) {
            return;
        }
        q8b q8bVar = this.T;
        if (z) {
            if (q8bVar == null) {
                this.T = q8b.e(af6Var);
            }
        } else if (q8bVar != null) {
            q8bVar.b(this);
            this.T = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q8b q8bVar = this.T;
        if (q8bVar != null) {
            if (q8bVar.i) {
                this.T = q8b.e(this);
            } else {
                q8bVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q8b q8bVar = this.T;
        if (q8bVar != null) {
            q8bVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        t17 t17Var;
        x17 x17Var;
        if (this.n0) {
            return;
        }
        if (this.d.a.q || this.b.getScaleX() != 1.0f || (((t17Var = this.N) != null && PhotoViewer.R0(t17Var.I)) || ((x17Var = this.O) != null && PhotoViewer.R0(x17Var.g())))) {
            int l = gr2.l(ord.u0(ord.R9, this.R), this.m0);
            Paint paint = this.P;
            paint.setColor(l);
            qo8 qo8Var = this.a;
            canvas.drawRect(0.0f, 0.0f, qo8Var.getMeasuredWidth(), qo8Var.getMeasuredHeight(), paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        t17 t17Var = this.N;
        if (t17Var != null && t17Var.h() && this.N.d()) {
            sb.append(qo6.M0(2131753915, null));
        } else {
            t17 t17Var2 = this.N;
            if (t17Var2 == null || !t17Var2.b) {
                sb.append(qo6.M0(2131753901, null));
            } else {
                sb.append(qo6.M0(2131753886, null) + ", " + qo6.z(this.N.E));
            }
        }
        if (this.N != null) {
            sb.append(". ");
            sb.append(qo6.D0().y0().format(this.N.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, qo6.M0(2131747382, null)));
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

    public void setDelegate(to8 to8Var) {
        this.y = to8Var;
    }

    public void setFastScrollDelegate(so8 so8Var) {
        this.j0 = so8Var;
    }

    public void setHasSpoiler(boolean z) {
        g(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && d();
        if (this.V != z2) {
            this.V = z2;
            t17 t17Var = this.N;
            if (t17Var != null) {
                boolean z3 = t17Var.b;
                ImageView imageView = this.e;
                ro8 ro8Var = this.h;
                TextView textView = this.f;
                if (z3 && !t17Var.d()) {
                    this.a.r();
                    ro8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = an.M(13.0f);
                    textView.setText(an.h0(this.N.E, false, false));
                    return;
                }
                if (!this.N.c()) {
                    imageView.setVisibility(8);
                    ro8Var.setVisibility(4);
                } else {
                    ro8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = an.M(0.0f);
                    textView.setText(qo6.M0(2131744921, null));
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
