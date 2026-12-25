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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class me extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(sn4 sn4Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.b = sn4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cn.M(22.0f);
        int i = d7c.xi;
        byte b = 0;
        ShapeDrawable Z = d7c.Z(M, d7c.v0(null, i, false));
        b8c M2 = f8c.M(i);
        imageView.setBackground(Z);
        f8c.j(imageView, Z, M2, null, null);
        addView(imageView, eff.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        f8b f8bVar = new f8b(context);
        f8bVar.setTypeface(cn.o());
        f8bVar.setTextSize(1, 20.0f);
        int i2 = d7c.d5;
        f8c.X(f8bVar, i2, null);
        f8bVar.setGravity(1);
        f8bVar.setText(sn4Var.V0(f8bVar));
        ip7 ip7Var = sn4Var.S1;
        if (ip7Var != null && ip7Var.n) {
            b = 26;
        }
        f8bVar.s = b;
        addView(f8bVar, eff.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(sn4Var.T1.isEmpty() ? uo6.M0(2131750562, null) : uo6.M0(2131750563, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        f8c.X(textView, i2, null);
        addView(textView, eff.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        f8c.s(imageView2, d7c.w6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new vk3(this, (byte) 14));
        addView(imageView2, eff.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final rh2 a() {
        return ((rh2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((de2) this.b).e();
                break;
            default:
                super.addView(view, i, i2);
                break;
        }
    }

    public final void b(jo0 jo0Var, mo0 mo0Var) {
        n22 n22Var = (n22) this.b;
        n22Var.c(jo0Var, mo0Var);
        n22Var.setIgnoreFastWay(true);
        n22Var.setFadeHeightTop(cn.M(48.0f));
        n22Var.setFadeHeightBottom(cn.M(48.0f));
    }

    public final void c() {
        rh2[] rh2VarArr = (rh2[]) this.b;
        rh2 rh2Var = rh2VarArr[0];
        rh2 rh2Var2 = rh2VarArr[1];
        rh2VarArr[0] = rh2Var2;
        rh2VarArr[1] = rh2Var;
        rh2Var2.n = true;
        rh2Var2.setVisibility(0);
        rh2VarArr[0].setScaleX(0.8f);
        rh2VarArr[0].setScaleY(0.8f);
        rh2VarArr[0].setAlpha(0.0f);
        rh2VarArr[0].setTranslationY(cn.M(20.0f));
        ViewPropertyAnimator translationY = rh2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        k93 k93Var = k93.h;
        k09.u(translationY, k93Var, 320L);
        rh2 rh2Var3 = rh2VarArr[1];
        rh2Var3.n = false;
        rh2Var3.setVisibility(0);
        rh2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-cn.M(20.0f)).setInterpolator(k93Var).setDuration(320L).withEndAction(new dd2(rh2Var3, (byte) 3)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - cn.M(8.0f);
                p91 p91Var = (p91) this.b;
                jp jpVar = p91Var.c;
                int c = measuredWidth - ((int) jpVar.c());
                jp jpVar2 = p91Var.b;
                int c2 = (c + ((int) jpVar2.c())) / 2;
                if (!uo6.a0) {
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
                ap5 ap5Var = (ap5) this.b;
                ox3 ox3Var = ap5Var.t0;
                jb5 jb5Var = ap5Var.u0;
                if (Build.VERSION.SDK_INT >= 31 && ox3Var != null) {
                    ap5Var.n0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (jb5Var != null && !jb5Var.r && jb5Var.l(measuredWidth2, measuredHeight)) {
                        ox3Var.b(jb5Var.j(measuredWidth2, measuredHeight), -3);
                        jb5Var.k();
                    }
                }
                super.dispatchDraw(canvas);
                cn.P(canvas, this, ap5Var.getThemedColor(d7c.X5), ap5Var.q0, 1.0f);
                break;
            case 28:
                super.dispatchDraw(canvas);
                s sVar = (s) this.b;
                Matrix matrix = sVar.F1;
                RectF rectF = sVar.E1;
                Paint paint = sVar.G1;
                l36 l36Var = sVar.I;
                Bitmap bitmap = sVar.v1;
                if (bitmap != null && l36Var != null) {
                    float min = Math.min(1.0f, (AnimationUtils.currentAnimationTimeMillis() - sVar.w1) / 170.0f);
                    if (min < 1.0f) {
                        float f = min * min;
                        float f2 = 1.0f - (0.4f * f);
                        float width = l36Var.getWidth();
                        float height = l36Var.getHeight();
                        float left = (sVar.x1 * width) + l36Var.getLeft();
                        float top = (sVar.y1 * height) + l36Var.getTop();
                        float f3 = sVar.z1 * width * f2;
                        rectF.set(left - f3, top - f3, left + f3, f3 + top);
                        paint.setAlpha((int) ((1.0f - f) * 255.0f));
                        matrix.setRectToRect(sVar.D1, rectF, Matrix.ScaleToFit.FILL);
                        paint.getShader().setLocalMatrix(matrix);
                        canvas.drawCircle(((sVar.A1 - sVar.x1) * width * f2) + left, ((sVar.B1 - sVar.y1) * height * f2) + top, y50.y(sVar.C1, width, f2, 0.5f), paint);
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
                n13 n13Var = (n13) this.b;
                if (n13Var.n || n13Var.K) {
                    n13Var.c();
                    return true;
                }
                n13Var.b();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                jm1 jm1Var = (jm1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    jm1Var.y.a1.I0();
                    for (View view : jm1Var.b.getViewPages()) {
                        if (view instanceof hm1) {
                            ((hm1) view).a.I0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                f82 f82Var = (f82) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= f82Var.Q0 && motionEvent.getY() <= f82Var.R0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 23:
                if (motionEvent.getActionMasked() == 0) {
                    float y = motionEvent.getY();
                    g65 g65Var = (g65) this.b;
                    if (y < g65Var.Q1) {
                        g65Var.dismiss();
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
        f6a f6aVar;
        f6a f6aVar2;
        switch (this.a) {
            case 10:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                f82 f82Var = (f82) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - f82Var.S0);
                boolean drawChild = f82Var.R ? false : super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            case 23:
                g65 g65Var = (g65) this.b;
                GradientDrawable gradientDrawable = g65Var.P1;
                if (view != g65Var.s1) {
                    if (view != g65Var.G1) {
                        return super.drawChild(canvas, view, j);
                    }
                    if (g65Var.J1 <= 0) {
                        return false;
                    }
                    int M = cn.M(96.0f) + g65Var.Q1;
                    canvas.save();
                    canvas.clipRect(0, M, getWidth(), g65Var.J1 + M);
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild2;
                }
                int D0 = g65Var.D0() + g65Var.Q1;
                canvas.save();
                canvas.clipRect(0, D0, getWidth(), getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                if (g65Var.R1 > 0.0f && gradientDrawable != null) {
                    gradientDrawable.setBounds(0, D0, getWidth(), cn.M(14.0f) + D0);
                    gradientDrawable.setAlpha((int) (g65Var.R1 * 255.0f));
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
                            i6a.c(path, fArr, (view.getWidth() / 2.0f) + view.getLeft(), (view.getHeight() / 2.0f) + view.getTop(), view.getWidth() / 2.0f);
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
                if (X && (f6aVar2 = ((s) this.b).V) != null && f6aVar2.j0 && f6aVar2.l0 == 5) {
                    return super.drawChild(canvas, view, j);
                }
                if (!X && (f6aVar = ((s) this.b).V) != null && f6aVar.q()) {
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
                    i6a.c(path11, fArr, left + f, (height / 2.0f) + top, f);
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
                        path7.addCircle(f3, bs1.g(f5, 0.06f, f4, height, top), f5 * 1.1f * width, direction);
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
                l24 l24Var = (l24) this.b;
                bld bldVar = l24Var.l1;
                h24 h24Var = l24Var.k1;
                super.onDetachedFromWindow();
                try {
                    if ((!l24Var.D0() || h24Var.getVisibility() != 0) && h24Var.getParent() != null) {
                        removeView(h24Var);
                        h24Var.stopLoading();
                        h24Var.loadUrl("about:blank");
                        h24Var.destroy();
                    }
                    if (!bldVar.f() && !l24Var.D0()) {
                        if (l24.Q1 == l24Var) {
                            l24.Q1 = null;
                        }
                        bldVar.b();
                        break;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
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
                hh1 hh1Var = (hh1) this.b;
                if (hh1Var == null) {
                    hh1Var = new hh1();
                    this.b = hh1Var;
                    hh1Var.k = false;
                    hh1Var.m = 2.0f;
                }
                hh1Var.f = getMeasuredWidth();
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((hh1) this.b).a(cn.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((sn0) this.b).e.a(canvas);
                break;
            case 10:
                f82 f82Var = (f82) this.b;
                Paint paint = f82Var.u0;
                paint.setColor(d7c.u0(d7c.b5, f82Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - f82Var.S0, paint);
                break;
            case 12:
                super.onDraw(canvas);
                tc2 tc2Var = (tc2) this.b;
                if (tc2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - tc2Var.y, getWidth(), getHeight(), tc2Var.H);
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
                f82 f82Var = (f82) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= f82Var.Q0 && motionEvent.getY() <= f82Var.R0)) {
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
                    if (!uo6.a0) {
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
                            if (uo6.a0) {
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
                                if (uo6.a0) {
                                    int paddingLeft2 = getPaddingLeft();
                                    if (view != null) {
                                        paddingLeft2 = hd9.v(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                    }
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingRight2 = (i10 - getPaddingRight()) - childAt.getMeasuredWidth();
                                    if (view != null) {
                                        paddingRight2 = k09.C(8.0f, view.getMeasuredWidth(), paddingRight2);
                                    }
                                    childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (uo6.a0) {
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
                                if (uo6.a0) {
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
                int b = igf.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - cn.M(48.0f), min2, min);
                pe0 pe0Var = xe0Var.c;
                pe0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int E = k09.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pe0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = cn.M(8.0f) + E;
                layoutParams2.topMargin = cn.M(4.0f) + hd9.v(8.0f, E, b);
                layoutParams2.leftMargin = cn.M(4.0f);
                layoutParams2.rightMargin = cn.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = cn.M(36.0f);
                int i14 = ((i3 - i) - M4) / 2;
                int i15 = ((i4 - i2) - M4) / 2;
                ((sn0) this.b).e.f(i14, i15, i14 + M4, M4 + i15);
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
                tc2 tc2Var = (tc2) this.b;
                if (tc2Var.S && z) {
                    tc2Var.q0(tc2Var.U.e);
                    break;
                }
                break;
            case 20:
                vh4 vh4Var = (vh4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = vh4.n() + vh4Var.K0[intValue];
                        boolean z2 = childAt2 instanceof yg0;
                        int[] iArr = vh4Var.L0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, vh4Var.I0);
                        } else {
                            int M6 = (n + iArr[intValue]) - cn.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), vh4Var.I0 - cn.M(22.0f), M6, vh4Var.I0 - cn.M(6.0f));
                        }
                    }
                }
                break;
            case 23:
                g65 g65Var = (g65) this.b;
                d81 d81Var = g65Var.C1;
                int top = d81Var != null ? d81Var.getTop() : 0;
                super.onLayout(z, i, i2, i3, i4);
                if (d81Var != null && top != 0 && top != d81Var.getTop()) {
                    float translationY = d81Var.getTranslationY() + (top - d81Var.getTop());
                    View[] viewArr = {d81Var, g65Var.D1};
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
                bn5 bn5Var = (bn5) this.b;
                me meVar = bn5Var.b;
                int[] iArr2 = bn5Var.L;
                meVar.getLocationOnScreen(iArr2);
                bn5Var.S = iArr2[0];
                bn5Var.R = iArr2[1] - cn.M(25.0f);
                break;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                ap5 ap5Var = (ap5) this.b;
                ap5Var.p0();
                ap5Var.q0();
                mz4 mz4Var = ap5Var.f;
                gg4 gg4Var = ap5Var.b;
                mz4Var.setTranslationY(gg4Var.f);
                ap5Var.r0();
                ap5Var.e.setTranslationY(cn.M(48.0f) + gg4Var.f);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M((((l24) this.b).C1 ? 22 : 0) + 84) + ((int) Math.min(r11.A1 / (r11.z1 / size), cn.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 18:
                n94 n94Var = ((n84) this.b).J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) n94Var.getParent()) != null ? (int) (r11.getMeasuredHeight() - n94Var.getY()) : cn.M(120.0f)) - n94Var.f1, TLObject.FLAG_30));
                break;
            case 19:
                n94 n94Var2 = ((i94) this.b).U;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (k09.E(8.0f, n94Var2.H0.getMeasuredHeight() - n94Var2.f1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 20:
                vh4 vh4Var = (vh4) this.b;
                int n = vh4.n() + (uo6.a0 ? vh4.l() : cn.M(14.0f));
                int i6 = 0;
                while (true) {
                    int[] iArr = vh4Var.L0;
                    if (i6 >= iArr.length) {
                        while (r4 < getChildCount()) {
                            View childAt3 = getChildAt(r4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof yg0;
                                int[] iArr2 = vh4Var.L0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(vh4Var.I0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            r4++;
                        }
                        setMeasuredDimension(n, vh4Var.I0);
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
                g65 g65Var = (g65) this.b;
                if (g65Var.d) {
                    i3 = cn.q.y - cn.m;
                    i4 = g65Var.e;
                } else {
                    i3 = cn.q.y;
                    i4 = cn.m;
                }
                int i7 = i3 - i4;
                if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) > 0) {
                    i7 = Math.min(i7, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                if (g65Var.d && !g65Var.T1) {
                    cn.g3(new yo4(g65Var, (byte) 24));
                }
                g65Var.T1 = g65Var.d;
                break;
            case 24:
                super.onMeasure(i, i2);
                ((u85) this.b).O.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 26:
                ap5 ap5Var = (ap5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (cn.S1() || size3 > size2) {
                    ap5Var.g0 = cn.M(144.0f);
                } else {
                    ap5Var.g0 = cn.M(56.0f);
                }
                aVar = ((e) ap5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ap5Var.s.getLayoutParams();
                aVar2 = ((e) ap5Var).actionBar;
                marginLayoutParams.topMargin = cn.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ap5Var.e.getLayoutParams();
                aVar3 = ((e) ap5Var).actionBar;
                marginLayoutParams2.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ap5Var.f.getLayoutParams();
                aVar4 = ((e) ap5Var).actionBar;
                marginLayoutParams3.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) ap5Var.h.getLayoutParams();
                aVar5 = ((e) ap5Var).actionBar;
                marginLayoutParams4.topMargin = aVar5.getMeasuredHeight();
                ap5Var.h.getLayoutParams().height = ap5Var.g0;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) ap5Var.d.getLayoutParams();
                aVar6 = ((e) ap5Var).actionBar;
                marginLayoutParams5.height = cn.M(53.0f) + aVar6.getMeasuredHeight() + ap5Var.g0;
                ap5Var.s0();
                super.onMeasure(i, i2);
                break;
            case 29:
                int size4 = View.MeasureSpec.getSize(i);
                ((d56) this.b).x = (cn.S1() || View.MeasureSpec.getSize(i2) > size4) ? cn.M(144.0f) : cn.M(78.0f);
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
                n13 n13Var = (n13) this.b;
                un0.d(n13Var.s, n13Var.y);
                n13Var.t.d();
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
                bringChildToFront((n22) this.b);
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
                h01 h01Var = (h01) this.b;
                FrameLayout frameLayout = h01Var.H;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(h01Var.c.getHeight() - h01Var.b.getY())) + h01Var.u0);
                }
                h01Var.a0(f);
                break;
            case 6:
            default:
                super.setTranslationY(f);
                break;
            case 7:
                super.setTranslationY(f);
                ((yi1) this.b).b0.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 25:
                super.setVisibility(i);
                ((bn5) this.b).d.setVisibility(i);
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
                p91 p91Var = (p91) this.b;
                return drawable == p91Var.c || drawable == p91Var.b || super.verifyDrawable(drawable);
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
        n22 n22Var = new n22(context);
        this.b = n22Var;
        addView(n22Var, eff.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(Context context, z6c z6cVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new rh2[2];
        int i = 0;
        while (true) {
            rh2[] rh2VarArr = (rh2[]) this.b;
            if (i < rh2VarArr.length) {
                rh2VarArr[i] = new rh2(context, z6cVar);
                addView(((rh2[]) this.b)[i], eff.e(-1, -1, v28.D1));
                i++;
            } else {
                rh2VarArr[0].setVisibility(0);
                ((rh2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(Context context, String str, ab3 ab3Var) {
        super(context);
        this.a = (byte) 27;
        int M = cn.M(12.0f);
        int i = d7c.d5;
        Drawable Z = d7c.Z(M, d7c.q1(0.06f, d7c.u0(i, ab3Var)));
        b8c K = f8c.K(0.06f, i);
        setBackground(Z);
        f8c.j(this, Z, K, null, ab3Var);
        LinearLayout j = hd9.j(context, 1);
        addView(j, eff.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        kp kpVar = new kp(context, false, true, true);
        this.b = kpVar;
        kpVar.b(0.6f, 450L, k93.h);
        kpVar.setTextSize(cn.M(17.0f));
        f8c.U(kpVar, i, ab3Var);
        kpVar.setScaleProperty(0.7f);
        kpVar.setGravity(17);
        kpVar.setTypeface(cn.o());
        kpVar.setAllowCancel(true);
        j.addView(kpVar, eff.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        f8c.X(textView, i, ab3Var);
        textView.setGravity(17);
        j.addView(textView, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(tc2 tc2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = tc2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ me(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
