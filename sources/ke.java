// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ke extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke(wf4 wf4Var, Context context) {
        super(context);
        this.a = (byte) 22;
        this.b = wf4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pm.M(22.0f);
        int i = eve.xi;
        byte b = 0;
        ShapeDrawable Z = eve.Z(M, eve.v0(null, i, false));
        bwe M2 = fwe.M(i);
        imageView.setBackground(Z);
        fwe.j(imageView, Z, M2, null, null);
        addView(imageView, f2i.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        coa coaVar = new coa(context);
        coaVar.setTypeface(pm.o());
        coaVar.setTextSize(1, 20.0f);
        int i2 = eve.d5;
        fwe.X(coaVar, i2, null);
        coaVar.setGravity(1);
        coaVar.setText(wf4Var.V0(coaVar));
        xc7 xc7Var = wf4Var.S1;
        if (xc7Var != null && xc7Var.n) {
            b = 26;
        }
        coaVar.s = b;
        addView(coaVar, f2i.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(wf4Var.T1.isEmpty() ? md6.M0(2131750562, null) : md6.M0(2131750563, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        fwe.X(textView, i2, null);
        addView(textView, f2i.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        fwe.s(imageView2, eve.w6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new af3(this, (byte) 14));
        addView(imageView2, f2i.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final xc2 a() {
        return ((xc2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 14:
                super.addView(view, i, i2);
                ((r92) this.b).e();
                break;
            default:
                super.addView(view, i, i2);
                break;
        }
    }

    public final void b(bn0 bn0Var, en0 en0Var) {
        xy1 xy1Var = (xy1) this.b;
        xy1Var.c(bn0Var, en0Var);
        xy1Var.setIgnoreFastWay(true);
        xy1Var.setFadeHeightTop(pm.M(48.0f));
        xy1Var.setFadeHeightBottom(pm.M(48.0f));
    }

    public final void c() {
        xc2[] xc2VarArr = (xc2[]) this.b;
        xc2 xc2Var = xc2VarArr[0];
        xc2 xc2Var2 = xc2VarArr[1];
        xc2VarArr[0] = xc2Var2;
        xc2VarArr[1] = xc2Var;
        xc2Var2.n = true;
        xc2Var2.setVisibility(0);
        xc2VarArr[0].setScaleX(0.8f);
        xc2VarArr[0].setScaleY(0.8f);
        xc2VarArr[0].setAlpha(0.0f);
        xc2VarArr[0].setTranslationY(pm.M(20.0f));
        ViewPropertyAnimator translationY = xc2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        q33 q33Var = q33.h;
        qm8.u(translationY, q33Var, 320L);
        xc2 xc2Var3 = xc2VarArr[1];
        xc2Var3.n = false;
        xc2Var3.setVisibility(0);
        xc2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-pm.M(20.0f)).setInterpolator(q33Var).setDuration(320L).withEndAction(new w82(xc2Var3, (byte) 3)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 7:
                int measuredWidth = getMeasuredWidth() - pm.M(8.0f);
                p71 p71Var = (p71) this.b;
                wo woVar = p71Var.c;
                int c = measuredWidth - ((int) woVar.c());
                wo woVar2 = p71Var.b;
                int c2 = (c + ((int) woVar2.c())) / 2;
                if (!md6.a0) {
                    woVar2.setBounds(0, 0, c2, getHeight());
                    woVar2.draw(canvas);
                    woVar.setBounds(pm.M(8.0f) + c2, 0, getWidth(), getHeight());
                    woVar.draw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 28:
                qe5 qe5Var = (qe5) this.b;
                kr3 kr3Var = qe5Var.t0;
                o25 o25Var = qe5Var.u0;
                if (Build.VERSION.SDK_INT >= 31 && kr3Var != null) {
                    qe5Var.m0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (o25Var != null && !o25Var.r && o25Var.l(measuredWidth2, measuredHeight)) {
                        kr3Var.b(o25Var.j(measuredWidth2, measuredHeight), -3);
                        o25Var.k();
                    }
                }
                super.dispatchDraw(canvas);
                pm.P(canvas, this, qe5Var.getThemedColor(eve.X5), qe5Var.q0, 1.0f);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 17:
                if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                aw2 aw2Var = (aw2) this.b;
                if (aw2Var.n || aw2Var.K) {
                    aw2Var.c();
                    return true;
                }
                aw2Var.b();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 9:
                wj1 wj1Var = (wj1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    wj1Var.y.a1.I0();
                    for (View view : wj1Var.b.getViewPages()) {
                        if (view instanceof uj1) {
                            ((uj1) view).a.I0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 11:
                k42 k42Var = (k42) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= k42Var.Q0 && motionEvent.getY() <= k42Var.R0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 24:
                if (motionEvent.getActionMasked() == 0) {
                    float y = motionEvent.getY();
                    sx4 sx4Var = (sx4) this.b;
                    if (y < sx4Var.O1) {
                        sx4Var.dismiss();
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
        switch (this.a) {
            case 11:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                k42 k42Var = (k42) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - k42Var.S0);
                boolean drawChild = k42Var.R ? false : super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            case 24:
                sx4 sx4Var = (sx4) this.b;
                GradientDrawable gradientDrawable = sx4Var.N1;
                if (view != sx4Var.q1) {
                    if (view != sx4Var.E1) {
                        return super.drawChild(canvas, view, j);
                    }
                    if (sx4Var.H1 <= 0) {
                        return false;
                    }
                    int M = pm.M(96.0f) + sx4Var.O1;
                    canvas.save();
                    canvas.clipRect(0, M, getWidth(), sx4Var.H1 + M);
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild2;
                }
                int B0 = sx4Var.B0() + sx4Var.O1;
                canvas.save();
                canvas.clipRect(0, B0, getWidth(), getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                if (sx4Var.P1 > 0.0f && gradientDrawable != null) {
                    gradientDrawable.setBounds(0, B0, getWidth(), pm.M(14.0f) + B0);
                    gradientDrawable.setAlpha((int) (sx4Var.P1 * 255.0f));
                    gradientDrawable.draw(canvas);
                }
                return drawChild3;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 6:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 18:
                ew3 ew3Var = (ew3) this.b;
                i7g i7gVar = ew3Var.l1;
                aw3 aw3Var = ew3Var.k1;
                super.onDetachedFromWindow();
                try {
                    if ((!ew3Var.D0() || aw3Var.getVisibility() != 0) && aw3Var.getParent() != null) {
                        removeView(aw3Var);
                        aw3Var.stopLoading();
                        aw3Var.loadUrl("about:blank");
                        aw3Var.destroy();
                    }
                    if (!i7gVar.f() && !ew3Var.D0()) {
                        if (ew3.Q1 == ew3Var) {
                            ew3.Q1 = null;
                        }
                        i7gVar.b();
                        break;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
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
                af1 af1Var = (af1) this.b;
                if (af1Var == null) {
                    af1Var = new af1();
                    this.b = af1Var;
                    af1Var.k = false;
                    af1Var.m = 2.0f;
                }
                af1Var.f = getMeasuredWidth();
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((af1) this.b).a(pm.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((km0) this.b).e.a(canvas);
                break;
            case 11:
                k42 k42Var = (k42) this.b;
                Paint paint = k42Var.u0;
                paint.setColor(eve.u0(eve.b5, k42Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - k42Var.S0, paint);
                break;
            case 13:
                super.onDraw(canvas);
                m82 m82Var = (m82) this.b;
                if (m82Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - m82Var.y, getWidth(), getHeight(), m82Var.H);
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
            case 7:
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
            case 7:
                super.onInterceptTouchEvent(motionEvent);
                return true;
            case 11:
                k42 k42Var = (k42) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= k42Var.Q0 && motionEvent.getY() <= k42Var.R0)) {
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
                if (((bf) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i10 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - pm.M(8.0f)) / 2);
                    int i11 = paddingRight - max;
                    if (!md6.a0) {
                        paddingLeft = i11;
                        i11 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = pm.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i11, paddingTop, i11 + max, pm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, pm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i11, M2, i11 + max, pm.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, pm.M(40.0f) + M2);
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
                            if (md6.a0) {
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
                                if (md6.a0) {
                                    int paddingLeft2 = getPaddingLeft();
                                    if (view != null) {
                                        paddingLeft2 = s98.u(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                    }
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingRight2 = (i10 - getPaddingRight()) - childAt.getMeasuredWidth();
                                    if (view != null) {
                                        paddingRight2 = qm8.C(8.0f, view.getMeasuredWidth(), paddingRight2);
                                    }
                                    childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (md6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i10 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - pm.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i13 = left - measuredWidth;
                                    childAt.layout(i13, getPaddingTop(), childAt.getMeasuredWidth() + i13, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingLeft3 = findViewWithTag5 == null ? getPaddingLeft() : findViewWithTag5.getRight() + pm.M(8.0f);
                                    childAt.layout(paddingLeft3, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft3, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (md6.a0) {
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
                int min = Math.min(paddingLeft4, paddingTop2) - pm.M(24.0f);
                int min2 = Math.min(pm.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - pm.M(48.0f);
                xd0 xd0Var = (xd0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xd0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft4, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_31));
                int b = s3i.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - pm.M(48.0f), min2, min);
                qd0 qd0Var = xd0Var.c;
                qd0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int E = qm8.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qd0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = pm.M(8.0f) + E;
                layoutParams2.topMargin = pm.M(4.0f) + s98.u(8.0f, E, b);
                layoutParams2.leftMargin = pm.M(4.0f);
                layoutParams2.rightMargin = pm.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = pm.M(36.0f);
                int i14 = ((i3 - i) - M4) / 2;
                int i15 = ((i4 - i2) - M4) / 2;
                ((km0) this.b).e.f(i14, i15, i14 + M4, M4 + i15);
                break;
            case 12:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
                ImageView imageView = chatAttachAlertPhotoLayout.G0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
                TextView textView = chatAttachAlertPhotoLayout.F0;
                if (getMeasuredWidth() == pm.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i16 = measuredHeight / 2;
                    measuredHeight2 = pm.M(17.0f) + measuredHeight + i16;
                    i8 = i16 - pm.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - pm.M(13.0f);
                    int i17 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i17 + pm.M(17.0f);
                    M = i17 - pm.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - pm.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - pm.M(12.0f);
                if (getMeasuredWidth() == pm.M(126.0f)) {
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
            case 13:
                super.onLayout(z, i, i2, i3, i4);
                m82 m82Var = (m82) this.b;
                if (m82Var.S && z) {
                    m82Var.r0(m82Var.U.e);
                    break;
                }
                break;
            case 21:
                ea4 ea4Var = (ea4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = ea4.n() + ea4Var.K0[intValue];
                        boolean z2 = childAt2 instanceof vf0;
                        int[] iArr = ea4Var.L0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, ea4Var.I0);
                        } else {
                            int M6 = (n + iArr[intValue]) - pm.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), ea4Var.I0 - pm.M(22.0f), M6, ea4Var.I0 - pm.M(6.0f));
                        }
                    }
                }
                break;
            case 24:
                sx4 sx4Var = (sx4) this.b;
                e61 e61Var = sx4Var.A1;
                int top = e61Var != null ? e61Var.getTop() : 0;
                super.onLayout(z, i, i2, i3, i4);
                if (e61Var != null && top != 0 && top != e61Var.getTop()) {
                    float translationY = e61Var.getTranslationY() + (top - e61Var.getTop());
                    View[] viewArr = {e61Var, sx4Var.B1};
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
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                ad5 ad5Var = (ad5) this.b;
                ke keVar = ad5Var.b;
                int[] iArr2 = ad5Var.L;
                keVar.getLocationOnScreen(iArr2);
                ad5Var.S = iArr2[0];
                ad5Var.R = iArr2[1] - pm.M(25.0f);
                break;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                ((ya5) this.b).A0();
                break;
            case 28:
                super.onLayout(z, i, i2, i3, i4);
                qe5 qe5Var = (qe5) this.b;
                qe5Var.p0();
                qe5Var.r0();
                br4 br4Var = qe5Var.f;
                t84 t84Var = qe5Var.b;
                br4Var.setTranslationY(t84Var.f);
                qe5Var.s0();
                qe5Var.e.setTranslationY(pm.M(48.0f) + t84Var.f);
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
                if (!((bf) this.b).L0) {
                    int i5 = 0;
                    while (r7 < childCount) {
                        View childAt = getChildAt(r7);
                        if ((childAt instanceof TextView) && childAt.getTag() != null) {
                            i5 = childAt.getMeasuredWidth() + i5;
                        }
                        r7++;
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
                    int max = Math.max(0, (measuredWidth - pm.M(8.0f)) / 2);
                    while (r7 < childCount) {
                        View childAt2 = getChildAt(r7);
                        if (childAt2.getTag() != null) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(40.0f), TLObject.FLAG_30));
                        }
                        r7++;
                    }
                    break;
                }
                break;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
                break;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 3:
                if (View.MeasureSpec.getSize(i) <= pm.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 18:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M((((ew3) this.b).C1 ? 22 : 0) + 84) + ((int) Math.min(r3.A1 / (r3.z1 / size), pm.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 19:
                d24 d24Var = ((h14) this.b).J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) d24Var.getParent()) != null ? (int) (r3.getMeasuredHeight() - d24Var.getY()) : pm.M(120.0f)) - d24Var.f1, TLObject.FLAG_30));
                break;
            case 20:
                d24 d24Var2 = ((z14) this.b).U;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (qm8.E(8.0f, d24Var2.H0.getMeasuredHeight() - d24Var2.f1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 21:
                ea4 ea4Var = (ea4) this.b;
                int n = ea4.n() + (md6.a0 ? ea4.l() : pm.M(14.0f));
                int i6 = 0;
                while (true) {
                    int[] iArr = ea4Var.L0;
                    if (i6 >= iArr.length) {
                        while (r7 < getChildCount()) {
                            View childAt3 = getChildAt(r7);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof vf0;
                                int[] iArr2 = ea4Var.L0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ea4Var.I0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            r7++;
                        }
                        setMeasuredDimension(n, ea4Var.I0);
                        break;
                    } else {
                        n += iArr[i6] + (i6 > 0 ? pm.M(4.0f) : 0);
                        i6++;
                    }
                }
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(171.0f), TLObject.FLAG_30));
                break;
            case 23:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(156.0f), TLObject.FLAG_30));
                break;
            case 24:
                sx4 sx4Var = (sx4) this.b;
                if (sx4Var.d) {
                    i3 = pm.q.y - pm.m;
                    i4 = sx4Var.e;
                } else {
                    i3 = pm.q.y;
                    i4 = pm.m;
                }
                int i7 = i3 - i4;
                if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) > 0) {
                    i7 = Math.min(i7, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                if (sx4Var.d && !sx4Var.R1) {
                    pm.h3(new sh4(sx4Var, (byte) 20));
                }
                sx4Var.R1 = sx4Var.d;
                break;
            case 25:
                super.onMeasure(i, i2);
                ((b05) this.b).O.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 27:
                ya5 ya5Var = (ya5) this.b;
                boolean z2 = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ya5Var.l1.getLayoutParams();
                if (z2) {
                    int M = pm.M(80.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                } else {
                    int M2 = pm.M(16.0f);
                    marginLayoutParams.leftMargin = M2;
                    marginLayoutParams.rightMargin = M2;
                }
                int E = qm8.E(200.0f, View.MeasureSpec.getSize(i), 2);
                ya5Var.k1.setPadding(E, 0, E, 0);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(370.0f), TLObject.FLAG_30));
                measureChildWithMargins(ya5Var.m1, 0, 0, View.MeasureSpec.makeMeasureSpec(pm.M(64.0f), TLObject.FLAG_30), 0);
                break;
            case 28:
                qe5 qe5Var = (qe5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (pm.S1() || size3 > size2) {
                    qe5Var.g0 = pm.M(144.0f);
                } else {
                    qe5Var.g0 = pm.M(56.0f);
                }
                aVar = ((e) qe5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) qe5Var.s.getLayoutParams();
                aVar2 = ((e) qe5Var).actionBar;
                marginLayoutParams2.topMargin = pm.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) qe5Var.e.getLayoutParams();
                aVar3 = ((e) qe5Var).actionBar;
                marginLayoutParams3.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) qe5Var.f.getLayoutParams();
                aVar4 = ((e) qe5Var).actionBar;
                marginLayoutParams4.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) qe5Var.h.getLayoutParams();
                aVar5 = ((e) qe5Var).actionBar;
                marginLayoutParams5.topMargin = aVar5.getMeasuredHeight();
                qe5Var.h.getLayoutParams().height = qe5Var.g0;
                ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) qe5Var.d.getLayoutParams();
                aVar6 = ((e) qe5Var).actionBar;
                marginLayoutParams6.height = pm.M(53.0f) + aVar6.getMeasuredHeight() + qe5Var.g0;
                qe5Var.t0();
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
            case 17:
                super.onSizeChanged(i, i2, i3, i4);
                aw2 aw2Var = (aw2) this.b;
                mm0.d(aw2Var.s, aw2Var.y);
                aw2Var.t.d();
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 10:
                super.onViewAdded(view);
                bringChildToFront((xy1) this.b);
                break;
            default:
                super.onViewAdded(view);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 6:
                super.setTranslationY(f);
                ny0 ny0Var = (ny0) this.b;
                FrameLayout frameLayout = ny0Var.H;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(ny0Var.c.getHeight() - ny0Var.b.getY())) + ny0Var.u0);
                }
                ny0Var.a0(f);
                break;
            case 7:
            default:
                super.setTranslationY(f);
                break;
            case 8:
                super.setTranslationY(f);
                ((pg1) this.b).b0.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 26:
                super.setVisibility(i);
                ((ad5) this.b).d.setVisibility(i);
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 7:
                p71 p71Var = (p71) this.b;
                return drawable == p71Var.c || drawable == p71Var.b || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ke(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke(Context context) {
        super(context);
        this.a = (byte) 10;
        xy1 xy1Var = new xy1(context);
        this.b = xy1Var;
        addView(xy1Var, f2i.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke(Context context, ave aveVar) {
        super(context);
        this.a = (byte) 15;
        this.b = new xc2[2];
        int i = 0;
        while (true) {
            xc2[] xc2VarArr = (xc2[]) this.b;
            if (i < xc2VarArr.length) {
                xc2VarArr[i] = new xc2(context, aveVar);
                addView(((xc2[]) this.b)[i], f2i.e(-1, -1, jq7.D1));
                i++;
            } else {
                xc2VarArr[0].setVisibility(0);
                ((xc2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke(Context context, String str, e53 e53Var) {
        super(context);
        this.a = (byte) 29;
        int M = pm.M(12.0f);
        int i = eve.d5;
        Drawable Z = eve.Z(M, eve.q1(0.06f, eve.u0(i, e53Var)));
        bwe K = fwe.K(0.06f, i);
        setBackground(Z);
        fwe.j(this, Z, K, null, e53Var);
        LinearLayout j = s98.j(context, 1);
        addView(j, f2i.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        xo xoVar = new xo(context, false, true, true);
        this.b = xoVar;
        xoVar.b(0.6f, 450L, q33.h);
        xoVar.setTextSize(pm.M(17.0f));
        fwe.U(xoVar, i, e53Var);
        xoVar.setScaleProperty(0.7f);
        xoVar.setGravity(17);
        xoVar.setTypeface(pm.o());
        xoVar.setAllowCancel(true);
        j.addView(xoVar, f2i.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        fwe.X(textView, i, e53Var);
        textView.setGravity(17);
        j.addView(textView, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke(m82 m82Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = m82Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke(wp0 wp0Var, Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = wp0Var;
        final byte b = 0;
        setWillNotDraw(false);
        up0 up0Var = new up0(wp0Var, getContext());
        up0 up0Var2 = new up0(wp0Var, getContext());
        up0 up0Var3 = new up0(wp0Var, getContext());
        up0Var.e(R.drawable.filled_boost_plus, md6.M0(2131753619, null));
        up0Var2.e(R.drawable.filled_gift_premium, md6.M0(2131749212, null));
        up0Var3.e(R.drawable.filled_info, md6.M0(2131750753, null));
        up0Var.setOnClickListener(new View.OnClickListener(this) { // from class: tp0
            public final /* synthetic */ ke b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ave aveVar;
                byte b2 = b;
                ke keVar = this.b;
                switch (b2) {
                    case 0:
                        wp0 wp0Var2 = (wp0) keVar.b;
                        long j = wp0Var2.V;
                        ph1 ph1Var = wp0Var2.Y;
                        usd usdVar = wp0Var2.X;
                        int i = u56.Q2;
                        if (ph1Var != null && usdVar != null && wp0Var2.getParentActivity() != null) {
                            u56 u56Var = new u56(19, wp0Var2.getCurrentAccount(), wp0Var2.getResourceProvider(), wp0Var2.getParentActivity(), wp0Var2);
                            u56Var.n1(ph1Var);
                            u56Var.m1(usdVar, true);
                            u56Var.o1(j);
                            u56Var.a2 = null;
                            wp0Var2.showDialog(u56Var);
                            break;
                        }
                        break;
                    case 1:
                        wp0 wp0Var3 = (wp0) keVar.b;
                        wp0Var3.G0(true);
                        long j2 = wp0Var3.V;
                        aveVar = ((e) wp0Var3).resourceProvider;
                        ro0.z0(wp0Var3, aveVar, j2, null);
                        ro0.n1.J0 = new n1(keVar, (byte) 5);
                        break;
                    default:
                        wp0 wp0Var4 = (wp0) keVar.b;
                        u56 u56Var2 = new u56(31, wp0Var4.W, wp0Var4.getResourceProvider(), keVar.getContext(), wp0Var4);
                        u56Var2.m1(wp0Var4.X, true);
                        u56Var2.o1(wp0Var4.V);
                        wp0Var4.showDialog(u56Var2);
                        break;
                }
            }
        });
        final byte b2 = 1;
        up0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: tp0
            public final /* synthetic */ ke b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ave aveVar;
                byte b22 = b2;
                ke keVar = this.b;
                switch (b22) {
                    case 0:
                        wp0 wp0Var2 = (wp0) keVar.b;
                        long j = wp0Var2.V;
                        ph1 ph1Var = wp0Var2.Y;
                        usd usdVar = wp0Var2.X;
                        int i = u56.Q2;
                        if (ph1Var != null && usdVar != null && wp0Var2.getParentActivity() != null) {
                            u56 u56Var = new u56(19, wp0Var2.getCurrentAccount(), wp0Var2.getResourceProvider(), wp0Var2.getParentActivity(), wp0Var2);
                            u56Var.n1(ph1Var);
                            u56Var.m1(usdVar, true);
                            u56Var.o1(j);
                            u56Var.a2 = null;
                            wp0Var2.showDialog(u56Var);
                            break;
                        }
                        break;
                    case 1:
                        wp0 wp0Var3 = (wp0) keVar.b;
                        wp0Var3.G0(true);
                        long j2 = wp0Var3.V;
                        aveVar = ((e) wp0Var3).resourceProvider;
                        ro0.z0(wp0Var3, aveVar, j2, null);
                        ro0.n1.J0 = new n1(keVar, (byte) 5);
                        break;
                    default:
                        wp0 wp0Var4 = (wp0) keVar.b;
                        u56 u56Var2 = new u56(31, wp0Var4.W, wp0Var4.getResourceProvider(), keVar.getContext(), wp0Var4);
                        u56Var2.m1(wp0Var4.X, true);
                        u56Var2.o1(wp0Var4.V);
                        wp0Var4.showDialog(u56Var2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        up0Var3.setOnClickListener(new View.OnClickListener(this) { // from class: tp0
            public final /* synthetic */ ke b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ave aveVar;
                byte b22 = b3;
                ke keVar = this.b;
                switch (b22) {
                    case 0:
                        wp0 wp0Var2 = (wp0) keVar.b;
                        long j = wp0Var2.V;
                        ph1 ph1Var = wp0Var2.Y;
                        usd usdVar = wp0Var2.X;
                        int i = u56.Q2;
                        if (ph1Var != null && usdVar != null && wp0Var2.getParentActivity() != null) {
                            u56 u56Var = new u56(19, wp0Var2.getCurrentAccount(), wp0Var2.getResourceProvider(), wp0Var2.getParentActivity(), wp0Var2);
                            u56Var.n1(ph1Var);
                            u56Var.m1(usdVar, true);
                            u56Var.o1(j);
                            u56Var.a2 = null;
                            wp0Var2.showDialog(u56Var);
                            break;
                        }
                        break;
                    case 1:
                        wp0 wp0Var3 = (wp0) keVar.b;
                        wp0Var3.G0(true);
                        long j2 = wp0Var3.V;
                        aveVar = ((e) wp0Var3).resourceProvider;
                        ro0.z0(wp0Var3, aveVar, j2, null);
                        ro0.n1.J0 = new n1(keVar, (byte) 5);
                        break;
                    default:
                        wp0 wp0Var4 = (wp0) keVar.b;
                        u56 u56Var2 = new u56(31, wp0Var4.W, wp0Var4.getResourceProvider(), keVar.getContext(), wp0Var4);
                        u56Var2.m1(wp0Var4.X, true);
                        u56Var2.o1(wp0Var4.V);
                        wp0Var4.showDialog(u56Var2);
                        break;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(up0Var, f2i.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (rd7.w1(wp0Var.W).r4.g2.f && lc2.N(wp0Var.m0)) {
            linearLayout.addView(up0Var2, f2i.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(up0Var3, f2i.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, f2i.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ke(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
