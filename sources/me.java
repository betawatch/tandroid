// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class me extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(mn4 mn4Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.b = mn4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = an.M(22.0f);
        int i = fqd.xi;
        byte b = 0;
        ShapeDrawable Z = fqd.Z(M, fqd.v0(null, i, false));
        drd M2 = hrd.M(i);
        imageView.setBackground(Z);
        hrd.j(imageView, Z, M2, null, null);
        addView(imageView, hyg.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        y7b y7bVar = new y7b(context);
        y7bVar.setTypeface(an.o());
        y7bVar.setTextSize(1, 20.0f);
        int i2 = fqd.d5;
        hrd.X(y7bVar, i2, null);
        y7bVar.setGravity(1);
        y7bVar.setText(mn4Var.V0(y7bVar));
        cp7 cp7Var = mn4Var.S1;
        if (cp7Var != null && cp7Var.n) {
            b = 26;
        }
        y7bVar.s = b;
        addView(y7bVar, hyg.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(mn4Var.T1.isEmpty() ? oo6.M0(2131750562, null) : oo6.M0(2131750563, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        hrd.X(textView, i2, null);
        addView(textView, hyg.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        hrd.s(imageView2, fqd.w6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new ok3(this, (byte) 14));
        addView(imageView2, hyg.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final jh2 a() {
        return ((jh2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((vd2) this.b).e();
                break;
            default:
                super.addView(view, i, i2);
                break;
        }
    }

    public final void b(go0 go0Var, jo0 jo0Var) {
        h22 h22Var = (h22) this.b;
        h22Var.c(go0Var, jo0Var);
        h22Var.setIgnoreFastWay(true);
        h22Var.setFadeHeightTop(an.M(48.0f));
        h22Var.setFadeHeightBottom(an.M(48.0f));
    }

    public final void c() {
        jh2[] jh2VarArr = (jh2[]) this.b;
        jh2 jh2Var = jh2VarArr[0];
        jh2 jh2Var2 = jh2VarArr[1];
        jh2VarArr[0] = jh2Var2;
        jh2VarArr[1] = jh2Var;
        jh2Var2.n = true;
        jh2Var2.setVisibility(0);
        jh2VarArr[0].setScaleX(0.8f);
        jh2VarArr[0].setScaleY(0.8f);
        jh2VarArr[0].setAlpha(0.0f);
        jh2VarArr[0].setTranslationY(an.M(20.0f));
        ViewPropertyAnimator translationY = jh2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        c93 c93Var = c93.h;
        g09.u(translationY, c93Var, 320L);
        jh2 jh2Var3 = jh2VarArr[1];
        jh2Var3.n = false;
        jh2Var3.setVisibility(0);
        jh2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-an.M(20.0f)).setInterpolator(c93Var).setDuration(320L).withEndAction(new wc2(jh2Var3, (byte) 3)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - an.M(8.0f);
                k91 k91Var = (k91) this.b;
                hp hpVar = k91Var.c;
                int c = measuredWidth - ((int) hpVar.c());
                hp hpVar2 = k91Var.b;
                int c2 = (c + ((int) hpVar2.c())) / 2;
                if (!oo6.a0) {
                    hpVar2.setBounds(0, 0, c2, getHeight());
                    hpVar2.draw(canvas);
                    hpVar.setBounds(an.M(8.0f) + c2, 0, getWidth(), getHeight());
                    hpVar.draw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 26:
                to5 to5Var = (to5) this.b;
                jx3 jx3Var = to5Var.t0;
                eb5 eb5Var = to5Var.u0;
                if (Build.VERSION.SDK_INT >= 31 && jx3Var != null) {
                    to5Var.o0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (eb5Var != null && !eb5Var.r && eb5Var.l(measuredWidth2, measuredHeight)) {
                        jx3Var.b(eb5Var.j(measuredWidth2, measuredHeight), -3);
                        eb5Var.k();
                    }
                }
                super.dispatchDraw(canvas);
                an.P(canvas, this, to5Var.getThemedColor(fqd.X5), to5Var.q0, 1.0f);
                break;
            case 28:
                super.dispatchDraw(canvas);
                s sVar = (s) this.b;
                Matrix matrix = sVar.F1;
                RectF rectF = sVar.E1;
                Paint paint = sVar.G1;
                e36 e36Var = sVar.I;
                Bitmap bitmap = sVar.v1;
                if (bitmap != null && e36Var != null) {
                    float min = Math.min(1.0f, (AnimationUtils.currentAnimationTimeMillis() - sVar.w1) / 170.0f);
                    if (min < 1.0f) {
                        float f = min * min;
                        float f2 = 1.0f - (0.4f * f);
                        float width = e36Var.getWidth();
                        float height = e36Var.getHeight();
                        float left = (sVar.x1 * width) + e36Var.getLeft();
                        float top = (sVar.y1 * height) + e36Var.getTop();
                        float f3 = sVar.z1 * width * f2;
                        rectF.set(left - f3, top - f3, left + f3, f3 + top);
                        paint.setAlpha((int) ((1.0f - f) * 255.0f));
                        matrix.setRectToRect(sVar.D1, rectF, Matrix.ScaleToFit.FILL);
                        paint.getShader().setLocalMatrix(matrix);
                        canvas.drawCircle(((sVar.A1 - sVar.x1) * width * f2) + left, ((sVar.B1 - sVar.y1) * height * f2) + top, w50.y(sVar.C1, width, f2, 0.5f), paint);
                        sVar.H.postInvalidateOnAnimation();
                        break;
                    } else {
                        sVar.v1 = null;
                        paint.setShader(null);
                        bitmap.recycle();
                        break;
                    }
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 16:
                if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                g13 g13Var = (g13) this.b;
                if (g13Var.n || g13Var.K) {
                    g13Var.c();
                    return true;
                }
                g13Var.b();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                em1 em1Var = (em1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    em1Var.y.a1.I0();
                    for (View view : em1Var.b.getViewPages()) {
                        if (view instanceof cm1) {
                            ((cm1) view).a.I0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                z72 z72Var = (z72) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= z72Var.Q0 && motionEvent.getY() <= z72Var.R0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 23:
                if (motionEvent.getActionMasked() == 0) {
                    float y = motionEvent.getY();
                    c65 c65Var = (c65) this.b;
                    if (y < c65Var.O1) {
                        c65Var.dismiss();
                        return true;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Path path;
        Path path2;
        Path path3;
        Path path4;
        Path path5;
        Path path6;
        Path path7;
        Path path8;
        Path path9;
        Path path10;
        Path path11;
        y5a y5aVar;
        y5a y5aVar2;
        switch (this.a) {
            case 10:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                z72 z72Var = (z72) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - z72Var.S0);
                boolean drawChild = z72Var.R ? false : super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            case 23:
                c65 c65Var = (c65) this.b;
                GradientDrawable gradientDrawable = c65Var.N1;
                if (view != c65Var.q1) {
                    if (view != c65Var.E1) {
                        return super.drawChild(canvas, view, j);
                    }
                    if (c65Var.H1 <= 0) {
                        return false;
                    }
                    int M = an.M(96.0f) + c65Var.O1;
                    canvas.save();
                    canvas.clipRect(0, M, getWidth(), c65Var.H1 + M);
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild2;
                }
                int B0 = c65Var.B0() + c65Var.O1;
                canvas.save();
                canvas.clipRect(0, B0, getWidth(), getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                if (c65Var.P1 > 0.0f && gradientDrawable != null) {
                    gradientDrawable.setBounds(0, B0, getWidth(), an.M(14.0f) + B0);
                    gradientDrawable.setAlpha((int) (c65Var.P1 * 255.0f));
                    gradientDrawable.draw(canvas);
                }
                return drawChild3;
            case 28:
                float[] fArr = ((s) this.b).Y1;
                if (view != ((s) this.b).I || view.getWidth() <= 0) {
                    if (fArr != null && view.getWidth() != 0) {
                        s sVar = (s) this.b;
                        if (view == sVar.J) {
                            path = sVar.Z1;
                            b6a.c(path, fArr, (view.getWidth() / 2.0f) + view.getLeft(), (view.getHeight() / 2.0f) + view.getTop(), view.getWidth() / 2.0f);
                            canvas.save();
                            path2 = ((s) this.b).Z1;
                            canvas.clipPath(path2);
                            boolean drawChild4 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild4;
                        }
                    }
                    return super.drawChild(canvas, view, j);
                }
                boolean X = ((s) this.b).X();
                if (X && (y5aVar2 = ((s) this.b).V) != null && y5aVar2.j0 && y5aVar2.l0 == 5) {
                    return super.drawChild(canvas, view, j);
                }
                if (!X && (y5aVar = ((s) this.b).V) != null && y5aVar.q()) {
                    return super.drawChild(canvas, view, j);
                }
                if (!X && ((s) this.b).u()) {
                    return super.drawChild(canvas, view, j);
                }
                float width = view.getWidth();
                float height = view.getHeight();
                float left = view.getLeft();
                float top = view.getTop();
                if (X) {
                    fArr = null;
                }
                path3 = ((s) this.b).Z1;
                path3.rewind();
                s sVar2 = (s) this.b;
                if (fArr != null) {
                    path11 = sVar2.Z1;
                    float f = width / 2.0f;
                    b6a.c(path11, fArr, left + f, (height / 2.0f) + top, f);
                } else {
                    path4 = sVar2.Z1;
                    float f2 = width / 2.0f;
                    path4.addCircle(left + f2, (height / 2.0f) + top, f2, Path.Direction.CW);
                }
                if (!X) {
                    s sVar3 = (s) this.b;
                    if ((sVar3.c1 > 0.001f || sVar3.i1 > 0.001f) && sVar3.N1 > 0.0f) {
                        path6 = sVar3.K1;
                        path6.rewind();
                        path7 = ((s) this.b).K1;
                        s sVar4 = (s) this.b;
                        float f3 = (sVar4.L1 * width) + left;
                        float f4 = sVar4.M1;
                        float f5 = sVar4.N1;
                        Path.Direction direction = Path.Direction.CW;
                        path7.addCircle(f3, wr1.g(f5, 0.06f, f4, height, top), f5 * 1.1f * width, direction);
                        path8 = ((s) this.b).K1;
                        s sVar5 = (s) this.b;
                        path8.addCircle((sVar5.L1 * width) + left, (sVar5.M1 * height) + top, (sVar5.N1 * width) + 1.0f, direction);
                        path9 = ((s) this.b).Z1;
                        path10 = ((s) this.b).K1;
                        path9.op(path10, Path.Op.UNION);
                    }
                }
                canvas.save();
                path5 = ((s) this.b).Z1;
                canvas.clipPath(path5);
                boolean drawChild5 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild5;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 5:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 17:
                h24 h24Var = (h24) this.b;
                a4f a4fVar = h24Var.l1;
                c24 c24Var = h24Var.k1;
                super.onDetachedFromWindow();
                try {
                    if ((!h24Var.D0() || c24Var.getVisibility() != 0) && c24Var.getParent() != null) {
                        removeView(c24Var);
                        c24Var.stopLoading();
                        c24Var.loadUrl("about:blank");
                        c24Var.destroy();
                    }
                    if (!a4fVar.f() && !h24Var.D0()) {
                        if (h24.Q1 == h24Var) {
                            h24.Q1 = null;
                        }
                        a4fVar.b();
                        break;
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.onDraw(canvas);
                ch1 ch1Var = (ch1) this.b;
                if (ch1Var == null) {
                    ch1Var = new ch1();
                    this.b = ch1Var;
                    ch1Var.k = false;
                    ch1Var.m = 2.0f;
                }
                ch1Var.f = getMeasuredWidth();
                RectF rectF = an.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((ch1) this.b).a(an.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((pn0) this.b).e.a(canvas);
                break;
            case 10:
                z72 z72Var = (z72) this.b;
                Paint paint = z72Var.u0;
                paint.setColor(fqd.u0(fqd.b5, z72Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - z72Var.S0, paint);
                break;
            case 12:
                super.onDraw(canvas);
                mc2 mc2Var = (mc2) this.b;
                if (mc2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - mc2Var.y, getWidth(), getHeight(), mc2Var.H);
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(RadioButton.class.getName());
                accessibilityNodeInfo.setChecked(((RadioButton) this.b).f);
                accessibilityNodeInfo.setCheckable(true);
                break;
            case 6:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 6:
                super.onInterceptTouchEvent(motionEvent);
                return true;
            case 10:
                z72 z72Var = (z72) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= z72Var.Q0 && motionEvent.getY() <= z72Var.R0)) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        char c;
        int i5;
        int i6;
        int left;
        int measuredWidth;
        int measuredWidth2;
        int measuredHeight;
        int M;
        int measuredHeight2;
        int i7;
        int i8;
        char c2 = 2;
        int i9 = 0;
        switch (this.a) {
            case 0:
                int childCount = getChildCount();
                int i10 = i3 - i;
                if (((df) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i10 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - an.M(8.0f)) / 2);
                    int i11 = paddingRight - max;
                    if (!oo6.a0) {
                        paddingLeft = i11;
                        i11 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = an.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i11, paddingTop, i11 + max, an.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, an.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i11, M2, i11 + max, an.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, an.M(40.0f) + M2);
                        break;
                    }
                } else {
                    View view = null;
                    int i12 = 0;
                    while (i12 < childCount) {
                        View childAt = getChildAt(i12);
                        Integer num = (Integer) childAt.getTag();
                        if (num == null) {
                            c = c2;
                            int measuredWidth3 = childAt.getMeasuredWidth();
                            int measuredHeight3 = childAt.getMeasuredHeight();
                            if (view != null) {
                                i6 = ((view.getMeasuredWidth() - measuredWidth3) / 2) + view.getLeft();
                                i5 = ((view.getMeasuredHeight() - measuredHeight3) / 2) + view.getTop();
                            } else {
                                i5 = 0;
                                i6 = 0;
                            }
                            childAt.layout(i6, i5, measuredWidth3 + i6, measuredHeight3 + i5);
                        } else if (num.intValue() == -1) {
                            if (oo6.a0) {
                                c = c2;
                                childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                c = c2;
                                childAt.layout((i10 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i10 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                            }
                            view = childAt;
                        } else {
                            c = c2;
                            if (num.intValue() == -2) {
                                if (oo6.a0) {
                                    int paddingLeft2 = getPaddingLeft();
                                    if (view != null) {
                                        paddingLeft2 = dd9.v(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                    }
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingRight2 = (i10 - getPaddingRight()) - childAt.getMeasuredWidth();
                                    if (view != null) {
                                        paddingRight2 = g09.C(8.0f, view.getMeasuredWidth(), paddingRight2);
                                    }
                                    childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (oo6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i10 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - an.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i13 = left - measuredWidth;
                                    childAt.layout(i13, getPaddingTop(), childAt.getMeasuredWidth() + i13, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingLeft3 = findViewWithTag5 == null ? getPaddingLeft() : findViewWithTag5.getRight() + an.M(8.0f);
                                    childAt.layout(paddingLeft3, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft3, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (oo6.a0) {
                                    childAt.layout((i10 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i10 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            }
                        }
                        i12++;
                        c2 = c;
                    }
                    break;
                }
                break;
            case 2:
                int paddingLeft4 = ((i3 - i) - getPaddingLeft()) - getPaddingRight();
                int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
                int min = Math.min(paddingLeft4, paddingTop2) - an.M(24.0f);
                int min2 = Math.min(an.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - an.M(48.0f);
                ve0 ve0Var = (ve0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ve0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft4, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_31));
                int b = lzg.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - an.M(48.0f), min2, min);
                ne0 ne0Var = ve0Var.c;
                ne0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int E = g09.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ne0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = an.M(8.0f) + E;
                layoutParams2.topMargin = an.M(4.0f) + dd9.v(8.0f, E, b);
                layoutParams2.leftMargin = an.M(4.0f);
                layoutParams2.rightMargin = an.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = an.M(36.0f);
                int i14 = ((i3 - i) - M4) / 2;
                int i15 = ((i4 - i2) - M4) / 2;
                ((pn0) this.b).e.f(i14, i15, i14 + M4, M4 + i15);
                break;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
                ImageView imageView = chatAttachAlertPhotoLayout.G0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
                TextView textView = chatAttachAlertPhotoLayout.F0;
                if (getMeasuredWidth() == an.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i16 = measuredHeight / 2;
                    measuredHeight2 = an.M(17.0f) + measuredHeight + i16;
                    i8 = i16 - an.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - an.M(13.0f);
                    int i17 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i17 + an.M(17.0f);
                    M = i17 - an.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - an.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - an.M(12.0f);
                if (getMeasuredWidth() == an.M(126.0f)) {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), getMeasuredHeight(), (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + getMeasuredHeight());
                } else {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), measuredHeight4, (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + measuredHeight4);
                }
                shutterButton.layout(measuredWidth2 - (shutterButton.getMeasuredWidth() / 2), measuredHeight - (shutterButton.getMeasuredHeight() / 2), (shutterButton.getMeasuredWidth() / 2) + measuredWidth2, (shutterButton.getMeasuredHeight() / 2) + measuredHeight);
                imageView.layout(i7 - (imageView.getMeasuredWidth() / 2), measuredHeight2 - (imageView.getMeasuredHeight() / 2), (imageView.getMeasuredWidth() / 2) + i7, (imageView.getMeasuredHeight() / 2) + measuredHeight2);
                while (i9 < 2) {
                    ImageView imageView2 = imageViewArr[i9];
                    imageView2.layout(M - (imageView2.getMeasuredWidth() / 2), i8 - (imageViewArr[i9].getMeasuredHeight() / 2), (imageViewArr[i9].getMeasuredWidth() / 2) + M, (imageViewArr[i9].getMeasuredHeight() / 2) + i8);
                    i9++;
                }
                break;
            case 12:
                super.onLayout(z, i, i2, i3, i4);
                mc2 mc2Var = (mc2) this.b;
                if (mc2Var.S && z) {
                    mc2Var.r0(mc2Var.U.e);
                    break;
                }
                break;
            case 20:
                ph4 ph4Var = (ph4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = ph4.n() + ph4Var.K0[intValue];
                        boolean z2 = childAt2 instanceof vg0;
                        int[] iArr = ph4Var.L0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, ph4Var.I0);
                        } else {
                            int M6 = (n + iArr[intValue]) - an.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), ph4Var.I0 - an.M(22.0f), M6, ph4Var.I0 - an.M(6.0f));
                        }
                    }
                }
                break;
            case 23:
                c65 c65Var = (c65) this.b;
                y71 y71Var = c65Var.A1;
                int top = y71Var != null ? y71Var.getTop() : 0;
                super.onLayout(z, i, i2, i3, i4);
                if (y71Var != null && top != 0 && top != y71Var.getTop()) {
                    float translationY = y71Var.getTranslationY() + (top - y71Var.getTop());
                    View[] viewArr = {y71Var, c65Var.B1};
                    while (i9 < 2) {
                        View view2 = viewArr[i9];
                        view2.animate().cancel();
                        view2.setTranslationY(translationY);
                        view2.animate().translationY(0.0f).setStartDelay(0L).setDuration(250L).setInterpolator(kb.w).start();
                        i9++;
                    }
                    break;
                }
                break;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                um5 um5Var = (um5) this.b;
                me meVar = um5Var.b;
                int[] iArr2 = um5Var.L;
                meVar.getLocationOnScreen(iArr2);
                um5Var.S = iArr2[0];
                um5Var.R = iArr2[1] - an.M(25.0f);
                break;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                to5 to5Var = (to5) this.b;
                to5Var.q0();
                to5Var.r0();
                hz4 hz4Var = to5Var.f;
                ag4 ag4Var = to5Var.b;
                hz4Var.setTranslationY(ag4Var.f);
                to5Var.s0();
                to5Var.e.setTranslationY(an.M(48.0f) + ag4Var.f);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        int i5 = 0;
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                int childCount = getChildCount();
                if (!((df) this.b).L0) {
                    int i6 = 0;
                    while (i5 < childCount) {
                        View childAt = getChildAt(i5);
                        if ((childAt instanceof TextView) && childAt.getTag() != null) {
                            i6 = childAt.getMeasuredWidth() + i6;
                        }
                        i5++;
                    }
                    if (i6 > measuredWidth) {
                        View findViewWithTag = findViewWithTag(-2);
                        View findViewWithTag2 = findViewWithTag(-4);
                        View findViewWithTag3 = findViewWithTag(-3);
                        if (findViewWithTag != null && findViewWithTag3 != null) {
                            if (findViewWithTag.getMeasuredWidth() >= findViewWithTag3.getMeasuredWidth()) {
                                findViewWithTag.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredWidth() - (i6 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            } else {
                                findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i6 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            }
                        } else if (findViewWithTag2 != null && findViewWithTag3 != null) {
                            if (findViewWithTag2.getMeasuredWidth() >= findViewWithTag3.getMeasuredWidth()) {
                                findViewWithTag2.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredWidth() - (i6 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            } else {
                                findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i6 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            }
                        }
                    }
                } else {
                    int max = Math.max(0, (measuredWidth - an.M(8.0f)) / 2);
                    while (i5 < childCount) {
                        View childAt2 = getChildAt(i5);
                        if (childAt2.getTag() != null) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(40.0f), TLObject.FLAG_30));
                        }
                        i5++;
                    }
                    break;
                }
                break;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
                break;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 3:
                if (View.MeasureSpec.getSize(i) <= an.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M((((h24) this.b).C1 ? (byte) 22 : (byte) 0) + 84) + ((int) Math.min(r12.A1 / (r12.z1 / size), an.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 18:
                i94 i94Var = ((i84) this.b).J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) i94Var.getParent()) != null ? (int) (r12.getMeasuredHeight() - i94Var.getY()) : an.M(120.0f)) - i94Var.f1, TLObject.FLAG_30));
                break;
            case 19:
                i94 i94Var2 = ((d94) this.b).U;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (g09.E(8.0f, i94Var2.H0.getMeasuredHeight() - i94Var2.f1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 20:
                ph4 ph4Var = (ph4) this.b;
                int n = ph4.n() + (oo6.a0 ? ph4.l() : an.M(14.0f));
                int i7 = 0;
                while (true) {
                    int[] iArr = ph4Var.L0;
                    if (i7 >= iArr.length) {
                        while (i5 < getChildCount()) {
                            View childAt3 = getChildAt(i5);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof vg0;
                                int[] iArr2 = ph4Var.L0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ph4Var.I0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            i5++;
                        }
                        setMeasuredDimension(n, ph4Var.I0);
                        break;
                    } else {
                        n += iArr[i7] + (i7 > 0 ? an.M(4.0f) : 0);
                        i7++;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(171.0f), TLObject.FLAG_30));
                break;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(156.0f), TLObject.FLAG_30));
                break;
            case 23:
                c65 c65Var = (c65) this.b;
                if (c65Var.d) {
                    i3 = an.q.y - an.m;
                    i4 = c65Var.e;
                } else {
                    i3 = an.q.y;
                    i4 = an.m;
                }
                int i8 = i3 - i4;
                if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) > 0) {
                    i8 = Math.min(i8, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                if (c65Var.d && !c65Var.R1) {
                    an.h3(new ap4(c65Var, r2));
                }
                c65Var.R1 = c65Var.d;
                break;
            case 24:
                super.onMeasure(i, i2);
                ((q85) this.b).O.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 26:
                to5 to5Var = (to5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (an.S1() || size3 > size2) {
                    to5Var.g0 = an.M(144.0f);
                } else {
                    to5Var.g0 = an.M(56.0f);
                }
                aVar = ((e) to5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) to5Var.s.getLayoutParams();
                aVar2 = ((e) to5Var).actionBar;
                marginLayoutParams.topMargin = an.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) to5Var.e.getLayoutParams();
                aVar3 = ((e) to5Var).actionBar;
                marginLayoutParams2.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) to5Var.f.getLayoutParams();
                aVar4 = ((e) to5Var).actionBar;
                marginLayoutParams3.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) to5Var.h.getLayoutParams();
                aVar5 = ((e) to5Var).actionBar;
                marginLayoutParams4.topMargin = aVar5.getMeasuredHeight();
                to5Var.h.getLayoutParams().height = to5Var.g0;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) to5Var.d.getLayoutParams();
                aVar6 = ((e) to5Var).actionBar;
                marginLayoutParams5.height = an.M(53.0f) + aVar6.getMeasuredHeight() + to5Var.g0;
                to5Var.t0();
                super.onMeasure(i, i2);
                break;
            case 29:
                int size4 = View.MeasureSpec.getSize(i);
                ((w46) this.b).x = (an.S1() || View.MeasureSpec.getSize(i2) > size4) ? an.M(144.0f) : an.M(78.0f);
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 16:
                super.onSizeChanged(i, i2, i3, i4);
                g13 g13Var = (g13) this.b;
                rn0.d(g13Var.s, g13Var.y);
                g13Var.t.d();
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 9:
                super.onViewAdded(view);
                bringChildToFront((h22) this.b);
                break;
            default:
                super.onViewAdded(view);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 5:
                super.setTranslationY(f);
                d01 d01Var = (d01) this.b;
                FrameLayout frameLayout = d01Var.H;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(d01Var.c.getHeight() - d01Var.b.getY())) + d01Var.u0);
                }
                d01Var.a0(f);
                break;
            case 6:
            default:
                super.setTranslationY(f);
                break;
            case 7:
                super.setTranslationY(f);
                ((ti1) this.b).b0.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 25:
                super.setVisibility(i);
                ((um5) this.b).d.setVisibility(i);
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 6:
                k91 k91Var = (k91) this.b;
                return drawable == k91Var.c || drawable == k91Var.b || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ me(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(Context context) {
        super(context);
        this.a = (byte) 9;
        h22 h22Var = new h22(context);
        this.b = h22Var;
        addView(h22Var, hyg.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(Context context, bqd bqdVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new jh2[2];
        int i = 0;
        while (true) {
            jh2[] jh2VarArr = (jh2[]) this.b;
            if (i < jh2VarArr.length) {
                jh2VarArr[i] = new jh2(context, bqdVar);
                addView(((jh2[]) this.b)[i], hyg.e(-1, -1, q28.D1));
                i++;
            } else {
                jh2VarArr[0].setVisibility(0);
                ((jh2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(Context context, String str, ta3 ta3Var) {
        super(context);
        this.a = (byte) 27;
        int M = an.M(12.0f);
        int i = fqd.d5;
        Drawable Z = fqd.Z(M, fqd.q1(0.06f, fqd.u0(i, ta3Var)));
        drd K = hrd.K(0.06f, i);
        setBackground(Z);
        hrd.j(this, Z, K, null, ta3Var);
        LinearLayout j = dd9.j(context, 1);
        addView(j, hyg.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        ip ipVar = new ip(context, false, true, true);
        this.b = ipVar;
        ipVar.b(0.6f, 450L, c93.h);
        ipVar.setTextSize(an.M(17.0f));
        hrd.U(ipVar, i, ta3Var);
        ipVar.setScaleProperty(0.7f);
        ipVar.setGravity(17);
        ipVar.setTypeface(an.o());
        ipVar.setAllowCancel(true);
        j.addView(ipVar, hyg.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        hrd.X(textView, i, ta3Var);
        textView.setGravity(17);
        j.addView(textView, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(mc2 mc2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = mc2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ me(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
