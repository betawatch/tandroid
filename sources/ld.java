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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ld extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(pm4 pm4Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.b = pm4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cm.M(22.0f);
        int i = j6c.xi;
        byte b = 0;
        ShapeDrawable Y = j6c.Y(M, j6c.v0(null, i, false));
        i7c M2 = m7c.M(i);
        imageView.setBackground(Y);
        m7c.j(imageView, Y, M2, null, null);
        addView(imageView, zdf.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        h7b h7bVar = new h7b(context);
        h7bVar.setTypeface(cm.o());
        h7bVar.setTextSize(1, 20.0f);
        int i2 = j6c.d5;
        m7c.X(h7bVar, i2, null);
        h7bVar.setGravity(1);
        h7bVar.setText(pm4Var.U0(h7bVar));
        ko7 ko7Var = pm4Var.S1;
        if (ko7Var != null && ko7Var.n) {
            b = 26;
        }
        h7bVar.s = b;
        addView(h7bVar, zdf.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(pm4Var.T1.isEmpty() ? on6.M0(2131750598, null) : on6.M0(2131750599, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        m7c.X(textView, i2, null);
        addView(textView, zdf.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        m7c.s(imageView2, j6c.w6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new kk3(this, (byte) 13));
        addView(imageView2, zdf.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final qg2 a() {
        return ((qg2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((dd2) this.b).e();
                break;
            default:
                super.addView(view, i, i2);
                break;
        }
    }

    public final void b(jn0 jn0Var, nn0 nn0Var) {
        s12 s12Var = (s12) this.b;
        s12Var.c(jn0Var, nn0Var);
        s12Var.setIgnoreFastWay(true);
        s12Var.setFadeHeightTop(cm.M(48.0f));
        s12Var.setFadeHeightBottom(cm.M(48.0f));
    }

    public final void c() {
        qg2[] qg2VarArr = (qg2[]) this.b;
        qg2 qg2Var = qg2VarArr[0];
        qg2 qg2Var2 = qg2VarArr[1];
        qg2VarArr[0] = qg2Var2;
        qg2VarArr[1] = qg2Var;
        qg2Var2.n = true;
        qg2Var2.setVisibility(0);
        qg2VarArr[0].setScaleX(0.8f);
        qg2VarArr[0].setScaleY(0.8f);
        qg2VarArr[0].setAlpha(0.0f);
        qg2VarArr[0].setTranslationY(cm.M(20.0f));
        ViewPropertyAnimator translationY = qg2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        i83 i83Var = i83.h;
        wz8.u(translationY, i83Var, 320L);
        qg2 qg2Var3 = qg2VarArr[1];
        qg2Var3.n = false;
        qg2Var3.setVisibility(0);
        qg2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-cm.M(20.0f)).setInterpolator(i83Var).setDuration(320L).withEndAction(new og2(qg2Var3, (byte) 0)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - cm.M(8.0f);
                r81 r81Var = (r81) this.b;
                jo joVar = r81Var.c;
                int c = measuredWidth - ((int) joVar.c());
                jo joVar2 = r81Var.b;
                int c2 = (c + ((int) joVar2.c())) / 2;
                if (!on6.a0) {
                    joVar2.setBounds(0, 0, c2, getHeight());
                    joVar2.draw(canvas);
                    joVar.setBounds(cm.M(8.0f) + c2, 0, getWidth(), getHeight());
                    joVar.draw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 26:
                xn5 xn5Var = (xn5) this.b;
                jw3 jw3Var = xn5Var.t0;
                ca5 ca5Var = xn5Var.u0;
                if (Build.VERSION.SDK_INT >= 31 && jw3Var != null) {
                    xn5Var.n0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (ca5Var != null && !ca5Var.r && ca5Var.j(measuredWidth2, measuredHeight)) {
                        jw3Var.b(ca5Var.h(measuredWidth2, measuredHeight), -3);
                        ca5Var.i();
                    }
                }
                super.dispatchDraw(canvas);
                cm.P(canvas, this, xn5Var.getThemedColor(j6c.X5), xn5Var.q0, 1.0f);
                break;
            case 28:
                super.dispatchDraw(canvas);
                s sVar = (s) this.b;
                Matrix matrix = sVar.C1;
                RectF rectF = sVar.B1;
                Paint paint = sVar.D1;
                i26 i26Var = sVar.I;
                Bitmap bitmap = sVar.s1;
                if (bitmap != null && i26Var != null) {
                    float min = Math.min(1.0f, (AnimationUtils.currentAnimationTimeMillis() - sVar.t1) / 170.0f);
                    if (min < 1.0f) {
                        float f = min * min;
                        float f2 = 1.0f - (0.4f * f);
                        float width = i26Var.getWidth();
                        float height = i26Var.getHeight();
                        float left = (sVar.u1 * width) + i26Var.getLeft();
                        float top = (sVar.v1 * height) + i26Var.getTop();
                        float f3 = sVar.w1 * width * f2;
                        rectF.set(left - f3, top - f3, left + f3, f3 + top);
                        paint.setAlpha((int) ((1.0f - f) * 255.0f));
                        matrix.setRectToRect(sVar.A1, rectF, Matrix.ScaleToFit.FILL);
                        paint.getShader().setLocalMatrix(matrix);
                        canvas.drawCircle(((sVar.x1 - sVar.u1) * width * f2) + left, ((sVar.y1 - sVar.v1) * height * f2) + top, y40.y(sVar.z1, width, f2, 0.5f), paint);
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
                n03 n03Var = (n03) this.b;
                if (n03Var.n || n03Var.K) {
                    n03Var.c();
                    return true;
                }
                n03Var.b();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                nl1 nl1Var = (nl1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    nl1Var.y.a1.I0();
                    for (View view : nl1Var.b.getViewPages()) {
                        if (view instanceof ll1) {
                            ((ll1) view).a.I0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                k72 k72Var = (k72) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= k72Var.Q0 && motionEvent.getY() <= k72Var.R0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 23:
                if (motionEvent.getActionMasked() == 0) {
                    float y = motionEvent.getY();
                    c55 c55Var = (c55) this.b;
                    if (y < c55Var.L1) {
                        c55Var.dismiss();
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
        r5a r5aVar;
        r5a r5aVar2;
        switch (this.a) {
            case 10:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                k72 k72Var = (k72) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - k72Var.S0);
                boolean drawChild = k72Var.R ? false : super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            case 23:
                c55 c55Var = (c55) this.b;
                GradientDrawable gradientDrawable = c55Var.K1;
                if (view != c55Var.t1) {
                    return super.drawChild(canvas, view, j);
                }
                int i = c55Var.L1 + c55Var.G1;
                canvas.save();
                canvas.clipRect(0, i, getWidth(), getHeight());
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                if (c55Var.M1 <= 0.0f || gradientDrawable == null) {
                    return drawChild2;
                }
                gradientDrawable.setBounds(0, i, getWidth(), cm.M(14.0f) + i);
                gradientDrawable.setAlpha((int) (c55Var.M1 * 255.0f));
                gradientDrawable.draw(canvas);
                return drawChild2;
            case 28:
                float[] fArr = ((s) this.b).V1;
                if (view != ((s) this.b).I || view.getWidth() <= 0) {
                    if (fArr != null && view.getWidth() != 0) {
                        s sVar = (s) this.b;
                        if (view == sVar.J) {
                            path = sVar.W1;
                            u5a.c(path, fArr, (view.getWidth() / 2.0f) + view.getLeft(), (view.getHeight() / 2.0f) + view.getTop(), view.getWidth() / 2.0f);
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
                if (U && (r5aVar2 = ((s) this.b).V) != null && r5aVar2.i0 && r5aVar2.k0 == 5) {
                    return super.drawChild(canvas, view, j);
                }
                if (!U && (r5aVar = ((s) this.b).V) != null && r5aVar.p()) {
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
                    u5a.c(path11, fArr, left + f, (height / 2.0f) + top, f);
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
                        path7.addCircle(f3, fr1.g(f5, 0.06f, f4, height, top), f5 * 1.1f * width, direction);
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
                f14 f14Var = (f14) this.b;
                vjd vjdVar = f14Var.l1;
                b14 b14Var = f14Var.k1;
                super.onDetachedFromWindow();
                try {
                    if ((!f14Var.C0() || b14Var.getVisibility() != 0) && b14Var.getParent() != null) {
                        removeView(b14Var);
                        b14Var.stopLoading();
                        b14Var.loadUrl("about:blank");
                        b14Var.destroy();
                    }
                    if (!vjdVar.f() && !f14Var.C0()) {
                        if (f14.Q1 == f14Var) {
                            f14.Q1 = null;
                        }
                        vjdVar.b();
                        break;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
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
                lg1 lg1Var = (lg1) this.b;
                if (lg1Var == null) {
                    lg1Var = new lg1();
                    this.b = lg1Var;
                    lg1Var.k = false;
                    lg1Var.m = 2.0f;
                }
                lg1Var.f = getMeasuredWidth();
                RectF rectF = cm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((lg1) this.b).a(cm.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((sm0) this.b).e.a(canvas);
                break;
            case 10:
                k72 k72Var = (k72) this.b;
                Paint paint = k72Var.u0;
                paint.setColor(j6c.u0(j6c.b5, k72Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - k72Var.S0, paint);
                break;
            case 12:
                super.onDraw(canvas);
                ub2 ub2Var = (ub2) this.b;
                if (ub2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - ub2Var.y, getWidth(), getHeight(), ub2Var.H);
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
                k72 k72Var = (k72) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= k72Var.Q0 && motionEvent.getY() <= k72Var.R0)) {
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
                if (((ee) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i10 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - cm.M(8.0f)) / 2);
                    int i11 = paddingRight - max;
                    if (!on6.a0) {
                        paddingLeft = i11;
                        i11 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = cm.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i11, paddingTop, i11 + max, cm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, cm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i11, M2, i11 + max, cm.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, cm.M(40.0f) + M2);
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
                            if (on6.a0) {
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
                                if (on6.a0) {
                                    int paddingLeft2 = getPaddingLeft();
                                    if (view != null) {
                                        paddingLeft2 = le9.w(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                    }
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingRight2 = (i10 - getPaddingRight()) - childAt.getMeasuredWidth();
                                    if (view != null) {
                                        paddingRight2 = wz8.C(8.0f, view.getMeasuredWidth(), paddingRight2);
                                    }
                                    childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (on6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i10 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - cm.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i13 = left - measuredWidth;
                                    childAt.layout(i13, getPaddingTop(), childAt.getMeasuredWidth() + i13, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingLeft3 = findViewWithTag5 == null ? getPaddingLeft() : findViewWithTag5.getRight() + cm.M(8.0f);
                                    childAt.layout(paddingLeft3, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft3, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (on6.a0) {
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
                int min = Math.min(paddingLeft4, paddingTop2) - cm.M(24.0f);
                int min2 = Math.min(cm.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - cm.M(48.0f);
                xd0 xd0Var = (xd0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xd0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft4, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_31));
                int b = dff.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - cm.M(48.0f), min2, min);
                pd0 pd0Var = xd0Var.c;
                pd0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int E = wz8.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pd0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = cm.M(8.0f) + E;
                layoutParams2.topMargin = cm.M(4.0f) + le9.w(8.0f, E, b);
                layoutParams2.leftMargin = cm.M(4.0f);
                layoutParams2.rightMargin = cm.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = cm.M(36.0f);
                int i14 = ((i3 - i) - M4) / 2;
                int i15 = ((i4 - i2) - M4) / 2;
                ((sm0) this.b).e.f(i14, i15, i14 + M4, M4 + i15);
                break;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
                ImageView imageView = chatAttachAlertPhotoLayout.G0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
                TextView textView = chatAttachAlertPhotoLayout.F0;
                if (getMeasuredWidth() == cm.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i16 = measuredHeight / 2;
                    measuredHeight2 = cm.M(17.0f) + measuredHeight + i16;
                    i8 = i16 - cm.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - cm.M(13.0f);
                    int i17 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i17 + cm.M(17.0f);
                    M = i17 - cm.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - cm.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - cm.M(12.0f);
                if (getMeasuredWidth() == cm.M(126.0f)) {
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
                ub2 ub2Var = (ub2) this.b;
                if (ub2Var.S && z) {
                    ub2Var.q0(ub2Var.U.e);
                    break;
                }
                break;
            case 20:
                tg4 tg4Var = (tg4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = tg4.n() + tg4Var.J0[intValue];
                        boolean z2 = childAt2 instanceof xf0;
                        int[] iArr = tg4Var.K0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, tg4Var.H0);
                        } else {
                            int M6 = (n + iArr[intValue]) - cm.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), tg4Var.H0 - cm.M(22.0f), M6, tg4Var.H0 - cm.M(6.0f));
                        }
                    }
                }
                break;
            case 23:
                c55 c55Var = (c55) this.b;
                f71 f71Var = c55Var.D1;
                int top = f71Var != null ? f71Var.getTop() : 0;
                super.onLayout(z, i, i2, i3, i4);
                if (f71Var != null && top != 0 && top != f71Var.getTop()) {
                    float translationY = f71Var.getTranslationY() + (top - f71Var.getTop());
                    View[] viewArr = {f71Var, c55Var.E1};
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
                yl5 yl5Var = (yl5) this.b;
                ld ldVar = yl5Var.b;
                int[] iArr2 = yl5Var.L;
                ldVar.getLocationOnScreen(iArr2);
                yl5Var.S = iArr2[0];
                yl5Var.R = iArr2[1] - cm.M(25.0f);
                break;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                xn5 xn5Var = (xn5) this.b;
                xn5Var.p0();
                xn5Var.q0();
                ky4 ky4Var = xn5Var.f;
                ef4 ef4Var = xn5Var.b;
                ky4Var.setTranslationY(ef4Var.f);
                xn5Var.r0();
                xn5Var.e.setTranslationY(cm.M(48.0f) + ef4Var.f);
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
                if (!((ee) this.b).L0) {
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
                    int max = Math.max(0, (measuredWidth - cm.M(8.0f)) / 2);
                    while (r4 < childCount) {
                        View childAt2 = getChildAt(r4);
                        if (childAt2.getTag() != null) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(40.0f), TLObject.FLAG_30));
                        }
                        r4++;
                    }
                    break;
                }
                break;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
                break;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 3:
                if (View.MeasureSpec.getSize(i) <= cm.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M((((f14) this.b).C1 ? 22 : 0) + 84) + ((int) Math.min(r11.A1 / (r11.z1 / size), cm.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 18:
                i84 i84Var = ((i74) this.b).J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) i84Var.getParent()) != null ? (int) (r11.getMeasuredHeight() - i84Var.getY()) : cm.M(120.0f)) - i84Var.f1, TLObject.FLAG_30));
                break;
            case 19:
                i84 i84Var2 = ((d84) this.b).U;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (wz8.E(8.0f, i84Var2.H0.getMeasuredHeight() - i84Var2.f1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 20:
                tg4 tg4Var = (tg4) this.b;
                int n = tg4.n() + (on6.a0 ? tg4.l() : cm.M(14.0f));
                int i6 = 0;
                while (true) {
                    int[] iArr = tg4Var.K0;
                    if (i6 >= iArr.length) {
                        while (r4 < getChildCount()) {
                            View childAt3 = getChildAt(r4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof xf0;
                                int[] iArr2 = tg4Var.K0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(tg4Var.H0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            r4++;
                        }
                        setMeasuredDimension(n, tg4Var.H0);
                        break;
                    } else {
                        n += iArr[i6] + (i6 > 0 ? cm.M(4.0f) : 0);
                        i6++;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(171.0f), TLObject.FLAG_30));
                break;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(156.0f), TLObject.FLAG_30));
                break;
            case 23:
                c55 c55Var = (c55) this.b;
                if (c55Var.d) {
                    i3 = cm.q.y - cm.m;
                    i4 = c55Var.e;
                } else {
                    i3 = cm.q.y;
                    i4 = cm.m;
                }
                int i7 = i3 - i4;
                if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) > 0) {
                    i7 = Math.min(i7, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                if (c55Var.d && !c55Var.O1) {
                    cm.f3(new s45(c55Var, b));
                }
                c55Var.O1 = c55Var.d;
                break;
            case 24:
                super.onMeasure(i, i2);
                ((o75) this.b).O.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 26:
                xn5 xn5Var = (xn5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (cm.R1() || size3 > size2) {
                    xn5Var.g0 = cm.M(144.0f);
                } else {
                    xn5Var.g0 = cm.M(56.0f);
                }
                aVar = ((e) xn5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xn5Var.s.getLayoutParams();
                aVar2 = ((e) xn5Var).actionBar;
                marginLayoutParams.topMargin = cm.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) xn5Var.e.getLayoutParams();
                aVar3 = ((e) xn5Var).actionBar;
                marginLayoutParams2.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) xn5Var.f.getLayoutParams();
                aVar4 = ((e) xn5Var).actionBar;
                marginLayoutParams3.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) xn5Var.h.getLayoutParams();
                aVar5 = ((e) xn5Var).actionBar;
                marginLayoutParams4.topMargin = aVar5.getMeasuredHeight();
                xn5Var.h.getLayoutParams().height = xn5Var.g0;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) xn5Var.d.getLayoutParams();
                aVar6 = ((e) xn5Var).actionBar;
                marginLayoutParams5.height = cm.M(53.0f) + aVar6.getMeasuredHeight() + xn5Var.g0;
                xn5Var.s0();
                super.onMeasure(i, i2);
                break;
            case 29:
                int size4 = View.MeasureSpec.getSize(i);
                ((y36) this.b).x = (cm.R1() || View.MeasureSpec.getSize(i2) > size4) ? cm.M(144.0f) : cm.M(78.0f);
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
                n03 n03Var = (n03) this.b;
                um0.d(n03Var.s, n03Var.y);
                n03Var.t.d();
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
                bringChildToFront((s12) this.b);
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
                jz0 jz0Var = (jz0) this.b;
                FrameLayout frameLayout = jz0Var.H;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(jz0Var.c.getHeight() - jz0Var.b.getY())) + jz0Var.u0);
                }
                jz0Var.Z(f);
                break;
            case 6:
            default:
                super.setTranslationY(f);
                break;
            case 7:
                super.setTranslationY(f);
                ((ci1) this.b).b0.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 25:
                super.setVisibility(i);
                ((yl5) this.b).d.setVisibility(i);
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
                r81 r81Var = (r81) this.b;
                return drawable == r81Var.c || drawable == r81Var.b || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ld(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(Context context) {
        super(context);
        this.a = (byte) 9;
        s12 s12Var = new s12(context);
        this.b = s12Var;
        addView(s12Var, zdf.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(Context context, f6c f6cVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new qg2[2];
        int i = 0;
        while (true) {
            qg2[] qg2VarArr = (qg2[]) this.b;
            if (i < qg2VarArr.length) {
                qg2VarArr[i] = new qg2(context, f6cVar);
                addView(((qg2[]) this.b)[i], zdf.e(-1, -1, v18.D1));
                i++;
            } else {
                qg2VarArr[0].setVisibility(0);
                ((qg2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(Context context, String str, y93 y93Var) {
        super(context);
        this.a = (byte) 27;
        int M = cm.M(12.0f);
        int i = j6c.d5;
        Drawable Y = j6c.Y(M, j6c.p1(0.06f, j6c.u0(i, y93Var)));
        i7c K = m7c.K(0.06f, i);
        setBackground(Y);
        m7c.j(this, Y, K, null, y93Var);
        LinearLayout k = le9.k(context, 1);
        addView(k, zdf.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        ko koVar = new ko(context, false, true, true);
        this.b = koVar;
        koVar.b(0.6f, 450L, i83.h);
        koVar.setTextSize(cm.M(17.0f));
        m7c.U(koVar, i, y93Var);
        koVar.setScaleProperty(0.7f);
        koVar.setGravity(17);
        koVar.setTypeface(cm.o());
        koVar.setAllowCancel(true);
        k.addView(koVar, zdf.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        m7c.X(textView, i, y93Var);
        textView.setGravity(17);
        k.addView(textView, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(ub2 ub2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = ub2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ld(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
