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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class me extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(nn4 nn4Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.b = nn4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = an.M(22.0f);
        int i = ord.xi;
        byte b = 0;
        ShapeDrawable Z = ord.Z(M, ord.v0(null, i, false));
        msd M2 = qsd.M(i);
        imageView.setBackground(Z);
        qsd.j(imageView, Z, M2, null, null);
        addView(imageView, tzg.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        x8b x8bVar = new x8b(context);
        x8bVar.setTypeface(an.o());
        x8bVar.setTextSize(1, 20.0f);
        int i2 = ord.d5;
        qsd.X(x8bVar, i2, null);
        x8bVar.setGravity(1);
        x8bVar.setText(nn4Var.V0(x8bVar));
        qp7 qp7Var = nn4Var.S1;
        if (qp7Var != null && qp7Var.n) {
            b = 26;
        }
        x8bVar.s = b;
        addView(x8bVar, tzg.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(nn4Var.T1.isEmpty() ? qo6.M0(2131750562, null) : qo6.M0(2131750563, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, i2, null);
        addView(textView, tzg.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        qsd.s(imageView2, ord.w6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new pk3(this, (byte) 14));
        addView(imageView2, tzg.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final kh2 a() {
        return ((kh2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((wd2) this.b).e();
                break;
            default:
                super.addView(view, i, i2);
                break;
        }
    }

    public final void b(go0 go0Var, jo0 jo0Var) {
        i22 i22Var = (i22) this.b;
        i22Var.c(go0Var, jo0Var);
        i22Var.setIgnoreFastWay(true);
        i22Var.setFadeHeightTop(an.M(48.0f));
        i22Var.setFadeHeightBottom(an.M(48.0f));
    }

    public final void c() {
        kh2[] kh2VarArr = (kh2[]) this.b;
        kh2 kh2Var = kh2VarArr[0];
        kh2 kh2Var2 = kh2VarArr[1];
        kh2VarArr[0] = kh2Var2;
        kh2VarArr[1] = kh2Var;
        kh2Var2.n = true;
        kh2Var2.setVisibility(0);
        kh2VarArr[0].setScaleX(0.8f);
        kh2VarArr[0].setScaleY(0.8f);
        kh2VarArr[0].setAlpha(0.0f);
        kh2VarArr[0].setTranslationY(an.M(20.0f));
        ViewPropertyAnimator translationY = kh2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        d93 d93Var = d93.h;
        g19.u(translationY, d93Var, 320L);
        kh2 kh2Var3 = kh2VarArr[1];
        kh2Var3.n = false;
        kh2Var3.setVisibility(0);
        kh2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-an.M(20.0f)).setInterpolator(d93Var).setDuration(320L).withEndAction(new xc2(kh2Var3, (byte) 3)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - an.M(8.0f);
                l91 l91Var = (l91) this.b;
                hp hpVar = l91Var.c;
                int c = measuredWidth - ((int) hpVar.c());
                hp hpVar2 = l91Var.b;
                int c2 = (c + ((int) hpVar2.c())) / 2;
                if (!qo6.a0) {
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
                vo5 vo5Var = (vo5) this.b;
                kx3 kx3Var = vo5Var.t0;
                fb5 fb5Var = vo5Var.u0;
                if (Build.VERSION.SDK_INT >= 31 && kx3Var != null) {
                    vo5Var.o0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (fb5Var != null && !fb5Var.r && fb5Var.l(measuredWidth2, measuredHeight)) {
                        kx3Var.b(fb5Var.j(measuredWidth2, measuredHeight), -3);
                        fb5Var.k();
                    }
                }
                super.dispatchDraw(canvas);
                an.P(canvas, this, vo5Var.getThemedColor(ord.X5), vo5Var.q0, 1.0f);
                break;
            case 28:
                super.dispatchDraw(canvas);
                s sVar = (s) this.b;
                Matrix matrix = sVar.F1;
                RectF rectF = sVar.E1;
                Paint paint = sVar.G1;
                g36 g36Var = sVar.I;
                Bitmap bitmap = sVar.v1;
                if (bitmap != null && g36Var != null) {
                    float min = Math.min(1.0f, (AnimationUtils.currentAnimationTimeMillis() - sVar.w1) / 170.0f);
                    if (min < 1.0f) {
                        float f = min * min;
                        float f2 = 1.0f - (0.4f * f);
                        float width = g36Var.getWidth();
                        float height = g36Var.getHeight();
                        float left = (sVar.x1 * width) + g36Var.getLeft();
                        float top = (sVar.y1 * height) + g36Var.getTop();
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
                h13 h13Var = (h13) this.b;
                if (h13Var.n || h13Var.K) {
                    h13Var.c();
                    return true;
                }
                h13Var.b();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                fm1 fm1Var = (fm1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    fm1Var.y.a1.I0();
                    for (View view : fm1Var.b.getViewPages()) {
                        if (view instanceof dm1) {
                            ((dm1) view).a.I0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                a82 a82Var = (a82) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= a82Var.Q0 && motionEvent.getY() <= a82Var.R0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 23:
                if (motionEvent.getActionMasked() == 0) {
                    float y = motionEvent.getY();
                    d65 d65Var = (d65) this.b;
                    if (y < d65Var.O1) {
                        d65Var.dismiss();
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
        y6a y6aVar;
        y6a y6aVar2;
        switch (this.a) {
            case 10:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                a82 a82Var = (a82) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - a82Var.S0);
                boolean drawChild = a82Var.R ? false : super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            case 23:
                d65 d65Var = (d65) this.b;
                GradientDrawable gradientDrawable = d65Var.N1;
                if (view != d65Var.q1) {
                    if (view != d65Var.E1) {
                        return super.drawChild(canvas, view, j);
                    }
                    if (d65Var.H1 <= 0) {
                        return false;
                    }
                    int M = an.M(96.0f) + d65Var.O1;
                    canvas.save();
                    canvas.clipRect(0, M, getWidth(), d65Var.H1 + M);
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild2;
                }
                int B0 = d65Var.B0() + d65Var.O1;
                canvas.save();
                canvas.clipRect(0, B0, getWidth(), getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                if (d65Var.P1 > 0.0f && gradientDrawable != null) {
                    gradientDrawable.setBounds(0, B0, getWidth(), an.M(14.0f) + B0);
                    gradientDrawable.setAlpha((int) (d65Var.P1 * 255.0f));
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
                            b7a.c(path, fArr, (view.getWidth() / 2.0f) + view.getLeft(), (view.getHeight() / 2.0f) + view.getTop(), view.getWidth() / 2.0f);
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
                if (X && (y6aVar2 = ((s) this.b).V) != null && y6aVar2.j0 && y6aVar2.l0 == 5) {
                    return super.drawChild(canvas, view, j);
                }
                if (!X && (y6aVar = ((s) this.b).V) != null && y6aVar.q()) {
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
                    b7a.c(path11, fArr, left + f, (height / 2.0f) + top, f);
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
                        path7.addCircle(f3, xr1.g(f5, 0.06f, f4, height, top), f5 * 1.1f * width, direction);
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
                i24 i24Var = (i24) this.b;
                p5f p5fVar = i24Var.l1;
                d24 d24Var = i24Var.k1;
                super.onDetachedFromWindow();
                try {
                    if ((!i24Var.D0() || d24Var.getVisibility() != 0) && d24Var.getParent() != null) {
                        removeView(d24Var);
                        d24Var.stopLoading();
                        d24Var.loadUrl("about:blank");
                        d24Var.destroy();
                    }
                    if (!p5fVar.f() && !i24Var.D0()) {
                        if (i24.Q1 == i24Var) {
                            i24.Q1 = null;
                        }
                        p5fVar.b();
                        break;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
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
                dh1 dh1Var = (dh1) this.b;
                if (dh1Var == null) {
                    dh1Var = new dh1();
                    this.b = dh1Var;
                    dh1Var.k = false;
                    dh1Var.m = 2.0f;
                }
                dh1Var.f = getMeasuredWidth();
                RectF rectF = an.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((dh1) this.b).a(an.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((pn0) this.b).e.a(canvas);
                break;
            case 10:
                a82 a82Var = (a82) this.b;
                Paint paint = a82Var.u0;
                paint.setColor(ord.u0(ord.b5, a82Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - a82Var.S0, paint);
                break;
            case 12:
                super.onDraw(canvas);
                nc2 nc2Var = (nc2) this.b;
                if (nc2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - nc2Var.y, getWidth(), getHeight(), nc2Var.H);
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
                a82 a82Var = (a82) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= a82Var.Q0 && motionEvent.getY() <= a82Var.R0)) {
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
                    if (!qo6.a0) {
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
                            if (qo6.a0) {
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
                                if (qo6.a0) {
                                    int paddingLeft2 = getPaddingLeft();
                                    if (view != null) {
                                        paddingLeft2 = de9.v(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                    }
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingRight2 = (i10 - getPaddingRight()) - childAt.getMeasuredWidth();
                                    if (view != null) {
                                        paddingRight2 = g19.C(8.0f, view.getMeasuredWidth(), paddingRight2);
                                    }
                                    childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (qo6.a0) {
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
                                if (qo6.a0) {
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
                int b = x0h.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - an.M(48.0f), min2, min);
                ne0 ne0Var = ve0Var.c;
                ne0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int E = g19.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ne0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = an.M(8.0f) + E;
                layoutParams2.topMargin = an.M(4.0f) + de9.v(8.0f, E, b);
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
                nc2 nc2Var = (nc2) this.b;
                if (nc2Var.S && z) {
                    nc2Var.r0(nc2Var.U.e);
                    break;
                }
                break;
            case 20:
                qh4 qh4Var = (qh4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = qh4.n() + qh4Var.K0[intValue];
                        boolean z2 = childAt2 instanceof vg0;
                        int[] iArr = qh4Var.L0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, qh4Var.I0);
                        } else {
                            int M6 = (n + iArr[intValue]) - an.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), qh4Var.I0 - an.M(22.0f), M6, qh4Var.I0 - an.M(6.0f));
                        }
                    }
                }
                break;
            case 23:
                d65 d65Var = (d65) this.b;
                z71 z71Var = d65Var.A1;
                int top = z71Var != null ? z71Var.getTop() : 0;
                super.onLayout(z, i, i2, i3, i4);
                if (z71Var != null && top != 0 && top != z71Var.getTop()) {
                    float translationY = z71Var.getTranslationY() + (top - z71Var.getTop());
                    View[] viewArr = {z71Var, d65Var.B1};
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
                wm5 wm5Var = (wm5) this.b;
                me meVar = wm5Var.b;
                int[] iArr2 = wm5Var.L;
                meVar.getLocationOnScreen(iArr2);
                wm5Var.S = iArr2[0];
                wm5Var.R = iArr2[1] - an.M(25.0f);
                break;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                vo5 vo5Var = (vo5) this.b;
                vo5Var.q0();
                vo5Var.r0();
                iz4 iz4Var = vo5Var.f;
                bg4 bg4Var = vo5Var.b;
                iz4Var.setTranslationY(bg4Var.f);
                vo5Var.s0();
                vo5Var.e.setTranslationY(an.M(48.0f) + bg4Var.f);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M((((i24) this.b).C1 ? (byte) 22 : (byte) 0) + 84) + ((int) Math.min(r12.A1 / (r12.z1 / size), an.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 18:
                j94 j94Var = ((j84) this.b).J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) j94Var.getParent()) != null ? (int) (r12.getMeasuredHeight() - j94Var.getY()) : an.M(120.0f)) - j94Var.f1, TLObject.FLAG_30));
                break;
            case 19:
                j94 j94Var2 = ((e94) this.b).U;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (g19.E(8.0f, j94Var2.H0.getMeasuredHeight() - j94Var2.f1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 20:
                qh4 qh4Var = (qh4) this.b;
                int n = qh4.n() + (qo6.a0 ? qh4.l() : an.M(14.0f));
                int i7 = 0;
                while (true) {
                    int[] iArr = qh4Var.L0;
                    if (i7 >= iArr.length) {
                        while (i5 < getChildCount()) {
                            View childAt3 = getChildAt(i5);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof vg0;
                                int[] iArr2 = qh4Var.L0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qh4Var.I0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            i5++;
                        }
                        setMeasuredDimension(n, qh4Var.I0);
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
                d65 d65Var = (d65) this.b;
                if (d65Var.d) {
                    i3 = an.q.y - an.m;
                    i4 = d65Var.e;
                } else {
                    i3 = an.q.y;
                    i4 = an.m;
                }
                int i8 = i3 - i4;
                if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) > 0) {
                    i8 = Math.min(i8, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                if (d65Var.d && !d65Var.R1) {
                    an.h3(new bp4(d65Var, r2));
                }
                d65Var.R1 = d65Var.d;
                break;
            case 24:
                super.onMeasure(i, i2);
                ((r85) this.b).O.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 26:
                vo5 vo5Var = (vo5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (an.S1() || size3 > size2) {
                    vo5Var.g0 = an.M(144.0f);
                } else {
                    vo5Var.g0 = an.M(56.0f);
                }
                aVar = ((e) vo5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vo5Var.s.getLayoutParams();
                aVar2 = ((e) vo5Var).actionBar;
                marginLayoutParams.topMargin = an.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) vo5Var.e.getLayoutParams();
                aVar3 = ((e) vo5Var).actionBar;
                marginLayoutParams2.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) vo5Var.f.getLayoutParams();
                aVar4 = ((e) vo5Var).actionBar;
                marginLayoutParams3.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) vo5Var.h.getLayoutParams();
                aVar5 = ((e) vo5Var).actionBar;
                marginLayoutParams4.topMargin = aVar5.getMeasuredHeight();
                vo5Var.h.getLayoutParams().height = vo5Var.g0;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) vo5Var.d.getLayoutParams();
                aVar6 = ((e) vo5Var).actionBar;
                marginLayoutParams5.height = an.M(53.0f) + aVar6.getMeasuredHeight() + vo5Var.g0;
                vo5Var.t0();
                super.onMeasure(i, i2);
                break;
            case 29:
                int size4 = View.MeasureSpec.getSize(i);
                ((y46) this.b).x = (an.S1() || View.MeasureSpec.getSize(i2) > size4) ? an.M(144.0f) : an.M(78.0f);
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
                h13 h13Var = (h13) this.b;
                rn0.d(h13Var.s, h13Var.y);
                h13Var.t.d();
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
                bringChildToFront((i22) this.b);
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
                ((ui1) this.b).b0.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 25:
                super.setVisibility(i);
                ((wm5) this.b).d.setVisibility(i);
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
                l91 l91Var = (l91) this.b;
                return drawable == l91Var.c || drawable == l91Var.b || super.verifyDrawable(drawable);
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
        i22 i22Var = new i22(context);
        this.b = i22Var;
        addView(i22Var, tzg.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(Context context, krd krdVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new kh2[2];
        int i = 0;
        while (true) {
            kh2[] kh2VarArr = (kh2[]) this.b;
            if (i < kh2VarArr.length) {
                kh2VarArr[i] = new kh2(context, krdVar);
                addView(((kh2[]) this.b)[i], tzg.e(-1, -1, e38.D1));
                i++;
            } else {
                kh2VarArr[0].setVisibility(0);
                ((kh2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(Context context, String str, ua3 ua3Var) {
        super(context);
        this.a = (byte) 27;
        int M = an.M(12.0f);
        int i = ord.d5;
        Drawable Z = ord.Z(M, ord.q1(0.06f, ord.u0(i, ua3Var)));
        msd K = qsd.K(0.06f, i);
        setBackground(Z);
        qsd.j(this, Z, K, null, ua3Var);
        LinearLayout j = de9.j(context, 1);
        addView(j, tzg.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        ip ipVar = new ip(context, false, true, true);
        this.b = ipVar;
        ipVar.b(0.6f, 450L, d93.h);
        ipVar.setTextSize(an.M(17.0f));
        qsd.U(ipVar, i, ua3Var);
        ipVar.setScaleProperty(0.7f);
        ipVar.setGravity(17);
        ipVar.setTypeface(an.o());
        ipVar.setAllowCancel(true);
        j.addView(ipVar, tzg.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        qsd.X(textView, i, ua3Var);
        textView.setGravity(17);
        j.addView(textView, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(nc2 nc2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = nc2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ me(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
