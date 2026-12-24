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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class me extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(un4 un4Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.b = un4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cn.M(22.0f);
        int i = l8c.xi;
        byte b = 0;
        ShapeDrawable Z = l8c.Z(M, l8c.v0(null, i, false));
        j9c M2 = n9c.M(i);
        imageView.setBackground(Z);
        n9c.j(imageView, Z, M2, null, null);
        addView(imageView, mgf.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        e9b e9bVar = new e9b(context);
        e9bVar.setTypeface(cn.o());
        e9bVar.setTextSize(1, 20.0f);
        int i2 = l8c.d5;
        n9c.X(e9bVar, i2, null);
        e9bVar.setGravity(1);
        e9bVar.setText(un4Var.V0(e9bVar));
        vp7 vp7Var = un4Var.S1;
        if (vp7Var != null && vp7Var.n) {
            b = 26;
        }
        e9bVar.s = b;
        addView(e9bVar, mgf.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(un4Var.T1.isEmpty() ? xo6.M0(2131750562, null) : xo6.M0(2131750563, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        n9c.X(textView, i2, null);
        addView(textView, mgf.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        n9c.s(imageView2, l8c.w6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new xk3(this, (byte) 14));
        addView(imageView2, mgf.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final th2 a() {
        return ((th2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((ee2) this.b).e();
                break;
            default:
                super.addView(view, i, i2);
                break;
        }
    }

    public final void b(ko0 ko0Var, no0 no0Var) {
        p22 p22Var = (p22) this.b;
        p22Var.c(ko0Var, no0Var);
        p22Var.setIgnoreFastWay(true);
        p22Var.setFadeHeightTop(cn.M(48.0f));
        p22Var.setFadeHeightBottom(cn.M(48.0f));
    }

    public final void c() {
        th2[] th2VarArr = (th2[]) this.b;
        th2 th2Var = th2VarArr[0];
        th2 th2Var2 = th2VarArr[1];
        th2VarArr[0] = th2Var2;
        th2VarArr[1] = th2Var;
        th2Var2.n = true;
        th2Var2.setVisibility(0);
        th2VarArr[0].setScaleX(0.8f);
        th2VarArr[0].setScaleY(0.8f);
        th2VarArr[0].setAlpha(0.0f);
        th2VarArr[0].setTranslationY(cn.M(20.0f));
        ViewPropertyAnimator translationY = th2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        m93 m93Var = m93.h;
        j19.u(translationY, m93Var, 320L);
        th2 th2Var3 = th2VarArr[1];
        th2Var3.n = false;
        th2Var3.setVisibility(0);
        th2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-cn.M(20.0f)).setInterpolator(m93Var).setDuration(320L).withEndAction(new mg2(th2Var3, (byte) 2)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - cn.M(8.0f);
                r91 r91Var = (r91) this.b;
                jp jpVar = r91Var.c;
                int c = measuredWidth - ((int) jpVar.c());
                jp jpVar2 = r91Var.b;
                int c2 = (c + ((int) jpVar2.c())) / 2;
                if (!xo6.a0) {
                    jpVar2.setBounds(0, 0, c2, getHeight());
                    jpVar2.draw(canvas);
                    jpVar.setBounds(cn.M(8.0f) + c2, 0, getWidth(), getHeight());
                    jpVar.draw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 26:
                ep5 ep5Var = (ep5) this.b;
                qx3 qx3Var = ep5Var.t0;
                lb5 lb5Var = ep5Var.u0;
                if (Build.VERSION.SDK_INT >= 31 && qx3Var != null) {
                    ep5Var.n0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (lb5Var != null && !lb5Var.r && lb5Var.l(measuredWidth2, measuredHeight)) {
                        qx3Var.b(lb5Var.j(measuredWidth2, measuredHeight), -3);
                        lb5Var.k();
                    }
                }
                super.dispatchDraw(canvas);
                cn.P(canvas, this, ep5Var.getThemedColor(l8c.X5), ep5Var.q0, 1.0f);
                break;
            case 28:
                super.dispatchDraw(canvas);
                s sVar = (s) this.b;
                Matrix matrix = sVar.C1;
                RectF rectF = sVar.B1;
                Paint paint = sVar.D1;
                p36 p36Var = sVar.I;
                Bitmap bitmap = sVar.s1;
                if (bitmap != null && p36Var != null) {
                    float min = Math.min(1.0f, (AnimationUtils.currentAnimationTimeMillis() - sVar.t1) / 170.0f);
                    if (min < 1.0f) {
                        float f = min * min;
                        float f2 = 1.0f - (0.4f * f);
                        float width = p36Var.getWidth();
                        float height = p36Var.getHeight();
                        float left = (sVar.u1 * width) + p36Var.getLeft();
                        float top = (sVar.v1 * height) + p36Var.getTop();
                        float f3 = sVar.w1 * width * f2;
                        rectF.set(left - f3, top - f3, left + f3, f3 + top);
                        paint.setAlpha((int) ((1.0f - f) * 255.0f));
                        matrix.setRectToRect(sVar.A1, rectF, Matrix.ScaleToFit.FILL);
                        paint.getShader().setLocalMatrix(matrix);
                        canvas.drawCircle(((sVar.x1 - sVar.u1) * width * f2) + left, ((sVar.y1 - sVar.v1) * height * f2) + top, y50.y(sVar.z1, width, f2, 0.5f), paint);
                        sVar.H.postInvalidateOnAnimation();
                        break;
                    } else {
                        sVar.s1 = null;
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
                p13 p13Var = (p13) this.b;
                if (p13Var.n || p13Var.K) {
                    p13Var.c();
                    return true;
                }
                p13Var.b();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                lm1 lm1Var = (lm1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    lm1Var.y.a1.I0();
                    for (View view : lm1Var.b.getViewPages()) {
                        if (view instanceof jm1) {
                            ((jm1) view).a.I0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                h82 h82Var = (h82) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= h82Var.Q0 && motionEvent.getY() <= h82Var.R0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 23:
                if (motionEvent.getActionMasked() == 0) {
                    float y = motionEvent.getY();
                    j65 j65Var = (j65) this.b;
                    if (y < j65Var.L1) {
                        j65Var.dismiss();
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
        f7a f7aVar;
        f7a f7aVar2;
        switch (this.a) {
            case 10:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                h82 h82Var = (h82) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - h82Var.S0);
                boolean drawChild = h82Var.R ? false : super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            case 23:
                j65 j65Var = (j65) this.b;
                GradientDrawable gradientDrawable = j65Var.K1;
                if (view != j65Var.t1) {
                    return super.drawChild(canvas, view, j);
                }
                int i = j65Var.L1 + j65Var.G1;
                canvas.save();
                canvas.clipRect(0, i, getWidth(), getHeight());
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                if (j65Var.M1 <= 0.0f || gradientDrawable == null) {
                    return drawChild2;
                }
                gradientDrawable.setBounds(0, i, getWidth(), cn.M(14.0f) + i);
                gradientDrawable.setAlpha((int) (j65Var.M1 * 255.0f));
                gradientDrawable.draw(canvas);
                return drawChild2;
            case 28:
                float[] fArr = ((s) this.b).V1;
                if (view != ((s) this.b).I || view.getWidth() <= 0) {
                    if (fArr != null && view.getWidth() != 0) {
                        s sVar = (s) this.b;
                        if (view == sVar.J) {
                            path = sVar.W1;
                            i7a.c(path, fArr, (view.getWidth() / 2.0f) + view.getLeft(), (view.getHeight() / 2.0f) + view.getTop(), view.getWidth() / 2.0f);
                            canvas.save();
                            path2 = ((s) this.b).W1;
                            canvas.clipPath(path2);
                            boolean drawChild3 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild3;
                        }
                    }
                    return super.drawChild(canvas, view, j);
                }
                boolean U = ((s) this.b).U();
                if (U && (f7aVar2 = ((s) this.b).V) != null && f7aVar2.i0 && f7aVar2.k0 == 5) {
                    return super.drawChild(canvas, view, j);
                }
                if (!U && (f7aVar = ((s) this.b).V) != null && f7aVar.p()) {
                    return super.drawChild(canvas, view, j);
                }
                if (!U && ((s) this.b).u()) {
                    return super.drawChild(canvas, view, j);
                }
                float width = view.getWidth();
                float height = view.getHeight();
                float left = view.getLeft();
                float top = view.getTop();
                if (U) {
                    fArr = null;
                }
                path3 = ((s) this.b).W1;
                path3.rewind();
                s sVar2 = (s) this.b;
                if (fArr != null) {
                    path11 = sVar2.W1;
                    float f = width / 2.0f;
                    i7a.c(path11, fArr, left + f, (height / 2.0f) + top, f);
                } else {
                    path4 = sVar2.W1;
                    float f2 = width / 2.0f;
                    path4.addCircle(left + f2, (height / 2.0f) + top, f2, Path.Direction.CW);
                }
                if (!U) {
                    s sVar3 = (s) this.b;
                    if ((sVar3.Z0 > 0.001f || sVar3.f1 > 0.001f) && sVar3.K1 > 0.0f) {
                        path6 = sVar3.H1;
                        path6.rewind();
                        path7 = ((s) this.b).H1;
                        s sVar4 = (s) this.b;
                        float f3 = (sVar4.I1 * width) + left;
                        float f4 = sVar4.J1;
                        float f5 = sVar4.K1;
                        Path.Direction direction = Path.Direction.CW;
                        path7.addCircle(f3, ds1.g(f5, 0.06f, f4, height, top), f5 * 1.1f * width, direction);
                        path8 = ((s) this.b).H1;
                        s sVar5 = (s) this.b;
                        path8.addCircle((sVar5.I1 * width) + left, (sVar5.J1 * height) + top, (sVar5.K1 * width) + 1.0f, direction);
                        path9 = ((s) this.b).W1;
                        path10 = ((s) this.b).H1;
                        path9.op(path10, Path.Op.UNION);
                    }
                }
                canvas.save();
                path5 = ((s) this.b).W1;
                canvas.clipPath(path5);
                boolean drawChild4 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild4;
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
                n24 n24Var = (n24) this.b;
                kmd kmdVar = n24Var.l1;
                i24 i24Var = n24Var.k1;
                super.onDetachedFromWindow();
                try {
                    if ((!n24Var.D0() || i24Var.getVisibility() != 0) && i24Var.getParent() != null) {
                        removeView(i24Var);
                        i24Var.stopLoading();
                        i24Var.loadUrl("about:blank");
                        i24Var.destroy();
                    }
                    if (!kmdVar.f() && !n24Var.D0()) {
                        if (n24.Q1 == n24Var) {
                            n24.Q1 = null;
                        }
                        kmdVar.b();
                        break;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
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
                jh1 jh1Var = (jh1) this.b;
                if (jh1Var == null) {
                    jh1Var = new jh1();
                    this.b = jh1Var;
                    jh1Var.k = false;
                    jh1Var.m = 2.0f;
                }
                jh1Var.f = getMeasuredWidth();
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((jh1) this.b).a(cn.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((tn0) this.b).e.a(canvas);
                break;
            case 10:
                h82 h82Var = (h82) this.b;
                Paint paint = h82Var.u0;
                paint.setColor(l8c.u0(l8c.b5, h82Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - h82Var.S0, paint);
                break;
            case 12:
                super.onDraw(canvas);
                vc2 vc2Var = (vc2) this.b;
                if (vc2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - vc2Var.y, getWidth(), getHeight(), vc2Var.H);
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
                h82 h82Var = (h82) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= h82Var.Q0 && motionEvent.getY() <= h82Var.R0)) {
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
                if (((ef) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i10 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - cn.M(8.0f)) / 2);
                    int i11 = paddingRight - max;
                    if (!xo6.a0) {
                        paddingLeft = i11;
                        i11 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = cn.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i11, paddingTop, i11 + max, cn.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, cn.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i11, M2, i11 + max, cn.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, cn.M(40.0f) + M2);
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
                            if (xo6.a0) {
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
                                if (xo6.a0) {
                                    int paddingLeft2 = getPaddingLeft();
                                    if (view != null) {
                                        paddingLeft2 = dg9.w(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                    }
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingRight2 = (i10 - getPaddingRight()) - childAt.getMeasuredWidth();
                                    if (view != null) {
                                        paddingRight2 = j19.C(8.0f, view.getMeasuredWidth(), paddingRight2);
                                    }
                                    childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (xo6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i10 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - cn.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i13 = left - measuredWidth;
                                    childAt.layout(i13, getPaddingTop(), childAt.getMeasuredWidth() + i13, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingLeft3 = findViewWithTag5 == null ? getPaddingLeft() : findViewWithTag5.getRight() + cn.M(8.0f);
                                    childAt.layout(paddingLeft3, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft3, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (xo6.a0) {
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
                int min = Math.min(paddingLeft4, paddingTop2) - cn.M(24.0f);
                int min2 = Math.min(cn.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - cn.M(48.0f);
                xe0 xe0Var = (xe0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xe0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft4, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_31));
                int b = qhf.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - cn.M(48.0f), min2, min);
                pe0 pe0Var = xe0Var.c;
                pe0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int E = j19.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pe0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = cn.M(8.0f) + E;
                layoutParams2.topMargin = cn.M(4.0f) + dg9.w(8.0f, E, b);
                layoutParams2.leftMargin = cn.M(4.0f);
                layoutParams2.rightMargin = cn.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = cn.M(36.0f);
                int i14 = ((i3 - i) - M4) / 2;
                int i15 = ((i4 - i2) - M4) / 2;
                ((tn0) this.b).e.f(i14, i15, i14 + M4, M4 + i15);
                break;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
                ImageView imageView = chatAttachAlertPhotoLayout.G0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
                TextView textView = chatAttachAlertPhotoLayout.F0;
                if (getMeasuredWidth() == cn.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i16 = measuredHeight / 2;
                    measuredHeight2 = cn.M(17.0f) + measuredHeight + i16;
                    i8 = i16 - cn.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - cn.M(13.0f);
                    int i17 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i17 + cn.M(17.0f);
                    M = i17 - cn.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - cn.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - cn.M(12.0f);
                if (getMeasuredWidth() == cn.M(126.0f)) {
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
                vc2 vc2Var = (vc2) this.b;
                if (vc2Var.S && z) {
                    vc2Var.q0(vc2Var.U.e);
                    break;
                }
                break;
            case 20:
                xh4 xh4Var = (xh4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = xh4.n() + xh4Var.K0[intValue];
                        boolean z2 = childAt2 instanceof yg0;
                        int[] iArr = xh4Var.L0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, xh4Var.I0);
                        } else {
                            int M6 = (n + iArr[intValue]) - cn.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), xh4Var.I0 - cn.M(22.0f), M6, xh4Var.I0 - cn.M(6.0f));
                        }
                    }
                }
                break;
            case 23:
                j65 j65Var = (j65) this.b;
                f81 f81Var = j65Var.D1;
                int top = f81Var != null ? f81Var.getTop() : 0;
                super.onLayout(z, i, i2, i3, i4);
                if (f81Var != null && top != 0 && top != f81Var.getTop()) {
                    float translationY = f81Var.getTranslationY() + (top - f81Var.getTop());
                    View[] viewArr = {f81Var, j65Var.E1};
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
                fn5 fn5Var = (fn5) this.b;
                me meVar = fn5Var.b;
                int[] iArr2 = fn5Var.L;
                meVar.getLocationOnScreen(iArr2);
                fn5Var.S = iArr2[0];
                fn5Var.R = iArr2[1] - cn.M(25.0f);
                break;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                ep5 ep5Var = (ep5) this.b;
                ep5Var.p0();
                ep5Var.q0();
                oz4 oz4Var = ep5Var.f;
                ig4 ig4Var = ep5Var.b;
                oz4Var.setTranslationY(ig4Var.f);
                ep5Var.r0();
                ep5Var.e.setTranslationY(cn.M(48.0f) + ig4Var.f);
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
        byte b = 1;
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                int childCount = getChildCount();
                if (!((ef) this.b).L0) {
                    int i5 = 0;
                    while (r4 < childCount) {
                        View childAt = getChildAt(r4);
                        if ((childAt instanceof TextView) && childAt.getTag() != null) {
                            i5 = childAt.getMeasuredWidth() + i5;
                        }
                        r4++;
                    }
                    if (i5 > measuredWidth) {
                        View findViewWithTag = findViewWithTag(-2);
                        View findViewWithTag2 = findViewWithTag(-4);
                        View findViewWithTag3 = findViewWithTag(-3);
                        if (findViewWithTag != null && findViewWithTag3 != null) {
                            if (findViewWithTag.getMeasuredWidth() >= findViewWithTag3.getMeasuredWidth()) {
                                findViewWithTag.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredWidth() - (i5 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            } else {
                                findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i5 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            }
                        } else if (findViewWithTag2 != null && findViewWithTag3 != null) {
                            if (findViewWithTag2.getMeasuredWidth() >= findViewWithTag3.getMeasuredWidth()) {
                                findViewWithTag2.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredWidth() - (i5 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            } else {
                                findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i5 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            }
                        }
                    }
                } else {
                    int max = Math.max(0, (measuredWidth - cn.M(8.0f)) / 2);
                    while (r4 < childCount) {
                        View childAt2 = getChildAt(r4);
                        if (childAt2.getTag() != null) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(40.0f), TLObject.FLAG_30));
                        }
                        r4++;
                    }
                    break;
                }
                break;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
                break;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 3:
                if (View.MeasureSpec.getSize(i) <= cn.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M((((n24) this.b).C1 ? 22 : 0) + 84) + ((int) Math.min(r11.A1 / (r11.z1 / size), cn.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 18:
                p94 p94Var = ((p84) this.b).J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) p94Var.getParent()) != null ? (int) (r11.getMeasuredHeight() - p94Var.getY()) : cn.M(120.0f)) - p94Var.f1, TLObject.FLAG_30));
                break;
            case 19:
                p94 p94Var2 = ((k94) this.b).U;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (j19.E(8.0f, p94Var2.H0.getMeasuredHeight() - p94Var2.f1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 20:
                xh4 xh4Var = (xh4) this.b;
                int n = xh4.n() + (xo6.a0 ? xh4.l() : cn.M(14.0f));
                int i6 = 0;
                while (true) {
                    int[] iArr = xh4Var.L0;
                    if (i6 >= iArr.length) {
                        while (r4 < getChildCount()) {
                            View childAt3 = getChildAt(r4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof yg0;
                                int[] iArr2 = xh4Var.L0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(xh4Var.I0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            r4++;
                        }
                        setMeasuredDimension(n, xh4Var.I0);
                        break;
                    } else {
                        n += iArr[i6] + (i6 > 0 ? cn.M(4.0f) : 0);
                        i6++;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(171.0f), TLObject.FLAG_30));
                break;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(156.0f), TLObject.FLAG_30));
                break;
            case 23:
                j65 j65Var = (j65) this.b;
                if (j65Var.d) {
                    i3 = cn.q.y - cn.m;
                    i4 = j65Var.e;
                } else {
                    i3 = cn.q.y;
                    i4 = cn.m;
                }
                int i7 = i3 - i4;
                if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) > 0) {
                    i7 = Math.min(i7, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                if (j65Var.d && !j65Var.O1) {
                    cn.g3(new z55(j65Var, b));
                }
                j65Var.O1 = j65Var.d;
                break;
            case 24:
                super.onMeasure(i, i2);
                ((w85) this.b).O.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 26:
                ep5 ep5Var = (ep5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (cn.S1() || size3 > size2) {
                    ep5Var.g0 = cn.M(144.0f);
                } else {
                    ep5Var.g0 = cn.M(56.0f);
                }
                aVar = ((e) ep5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ep5Var.s.getLayoutParams();
                aVar2 = ((e) ep5Var).actionBar;
                marginLayoutParams.topMargin = cn.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ep5Var.e.getLayoutParams();
                aVar3 = ((e) ep5Var).actionBar;
                marginLayoutParams2.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ep5Var.f.getLayoutParams();
                aVar4 = ((e) ep5Var).actionBar;
                marginLayoutParams3.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) ep5Var.h.getLayoutParams();
                aVar5 = ((e) ep5Var).actionBar;
                marginLayoutParams4.topMargin = aVar5.getMeasuredHeight();
                ep5Var.h.getLayoutParams().height = ep5Var.g0;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) ep5Var.d.getLayoutParams();
                aVar6 = ((e) ep5Var).actionBar;
                marginLayoutParams5.height = cn.M(53.0f) + aVar6.getMeasuredHeight() + ep5Var.g0;
                ep5Var.s0();
                super.onMeasure(i, i2);
                break;
            case 29:
                int size4 = View.MeasureSpec.getSize(i);
                ((g56) this.b).x = (cn.S1() || View.MeasureSpec.getSize(i2) > size4) ? cn.M(144.0f) : cn.M(78.0f);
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
                p13 p13Var = (p13) this.b;
                vn0.d(p13Var.s, p13Var.y);
                p13Var.t.d();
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
                bringChildToFront((p22) this.b);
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
                i01 i01Var = (i01) this.b;
                FrameLayout frameLayout = i01Var.H;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(i01Var.c.getHeight() - i01Var.b.getY())) + i01Var.u0);
                }
                i01Var.a0(f);
                break;
            case 6:
            default:
                super.setTranslationY(f);
                break;
            case 7:
                super.setTranslationY(f);
                ((aj1) this.b).b0.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 25:
                super.setVisibility(i);
                ((fn5) this.b).d.setVisibility(i);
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
                r91 r91Var = (r91) this.b;
                return drawable == r91Var.c || drawable == r91Var.b || super.verifyDrawable(drawable);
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
        p22 p22Var = new p22(context);
        this.b = p22Var;
        addView(p22Var, mgf.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(Context context, h8c h8cVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new th2[2];
        int i = 0;
        while (true) {
            th2[] th2VarArr = (th2[]) this.b;
            if (i < th2VarArr.length) {
                th2VarArr[i] = new th2(context, h8cVar);
                addView(((th2[]) this.b)[i], mgf.e(-1, -1, j38.D1));
                i++;
            } else {
                th2VarArr[0].setVisibility(0);
                ((th2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(Context context, String str, cb3 cb3Var) {
        super(context);
        this.a = (byte) 27;
        int M = cn.M(12.0f);
        int i = l8c.d5;
        Drawable Z = l8c.Z(M, l8c.q1(0.06f, l8c.u0(i, cb3Var)));
        j9c K = n9c.K(0.06f, i);
        setBackground(Z);
        n9c.j(this, Z, K, null, cb3Var);
        LinearLayout j = dg9.j(context, 1);
        addView(j, mgf.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        kp kpVar = new kp(context, false, true, true);
        this.b = kpVar;
        kpVar.b(0.6f, 450L, m93.h);
        kpVar.setTextSize(cn.M(17.0f));
        n9c.U(kpVar, i, cb3Var);
        kpVar.setScaleProperty(0.7f);
        kpVar.setGravity(17);
        kpVar.setTypeface(cn.o());
        kpVar.setAllowCancel(true);
        j.addView(kpVar, mgf.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        n9c.X(textView, i, cb3Var);
        textView.setGravity(17);
        j.addView(textView, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(vc2 vc2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = vc2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ me(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
