// default package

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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kd extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(mi4 mi4Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.b = mi4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(22.0f);
        int i = nwb.Di;
        byte b = 0;
        ShapeDrawable b0 = nwb.b0(M, nwb.x0(null, i, false));
        hxb M2 = lxb.M(i);
        imageView.setBackground(b0);
        lxb.j(imageView, b0, M2, null, null);
        addView(imageView, k1f.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        dya dyaVar = new dya(context);
        dyaVar.setTypeface(bm.o());
        dyaVar.setTextSize(1, 20.0f);
        int i2 = nwb.j5;
        lxb.X(dyaVar, i2, null);
        dyaVar.setGravity(1);
        dyaVar.setText(mi4Var.U0(dyaVar));
        di7 di7Var = mi4Var.P1;
        if (di7Var != null && di7Var.n) {
            b = 26;
        }
        dyaVar.s = b;
        addView(dyaVar, k1f.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(mi4Var.Q1.isEmpty() ? kh6.M0(2131750597, null) : kh6.M0(2131750598, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        lxb.X(textView, i2, null);
        addView(textView, k1f.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        lxb.s(imageView2, nwb.C6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new kh3(this, (byte) 13));
        addView(imageView2, k1f.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final ff2 a() {
        return ((ff2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((yb2) this.b).e();
                break;
            default:
                super.addView(view, i, i2);
                break;
        }
    }

    public final void b(sm0 sm0Var, wm0 wm0Var) {
        t02 t02Var = (t02) this.b;
        t02Var.c(sm0Var, wm0Var);
        t02Var.setIgnoreFastWay(true);
        t02Var.setFadeHeightTop(bm.M(48.0f));
        t02Var.setFadeHeightBottom(bm.M(48.0f));
    }

    public final void c() {
        ff2[] ff2VarArr = (ff2[]) this.b;
        ff2 ff2Var = ff2VarArr[0];
        ff2 ff2Var2 = ff2VarArr[1];
        ff2VarArr[0] = ff2Var2;
        ff2VarArr[1] = ff2Var;
        ff2Var2.n = true;
        ff2Var2.setVisibility(0);
        ff2VarArr[0].setScaleX(0.8f);
        ff2VarArr[0].setScaleY(0.8f);
        ff2VarArr[0].setAlpha(0.0f);
        ff2VarArr[0].setTranslationY(bm.M(20.0f));
        ViewPropertyAnimator translationY = ff2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        t63 t63Var = t63.h;
        js8.t(translationY, t63Var, 320L);
        ff2 ff2Var3 = ff2VarArr[1];
        ff2Var3.n = false;
        ff2Var3.setVisibility(0);
        ff2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-bm.M(20.0f)).setInterpolator(t63Var).setDuration(320L).withEndAction(new ab2(ff2Var3, (byte) 3)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - bm.M(8.0f);
                x71 x71Var = (x71) this.b;
                ho hoVar = x71Var.c;
                int c = measuredWidth - ((int) hoVar.c());
                ho hoVar2 = x71Var.b;
                int c2 = (c + ((int) hoVar2.c())) / 2;
                if (!kh6.a0) {
                    hoVar2.setBounds(0, 0, c2, getHeight());
                    hoVar2.draw(canvas);
                    hoVar.setBounds(bm.M(8.0f) + c2, 0, getWidth(), getHeight());
                    hoVar.draw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 26:
                ei5 ei5Var = (ei5) this.b;
                et3 et3Var = ei5Var.q0;
                v45 v45Var = ei5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && et3Var != null) {
                    ei5Var.g0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (v45Var != null && !v45Var.r && v45Var.j(measuredWidth2, measuredHeight)) {
                        et3Var.b(v45Var.h(measuredWidth2, measuredHeight), -3);
                        v45Var.i();
                    }
                }
                super.dispatchDraw(canvas);
                bm.P(canvas, this, ei5Var.getThemedColor(nwb.d6), ei5Var.n0, 1.0f);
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
                yy2 yy2Var = (yy2) this.b;
                if (yy2Var.n || yy2Var.K) {
                    yy2Var.c();
                    return true;
                }
                yy2Var.b();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                rk1 rk1Var = (rk1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    rk1Var.x.X0.G0();
                    for (View view : rk1Var.b.getViewPages()) {
                        if (view instanceof pk1) {
                            ((pk1) view).a.G0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                l62 l62Var = (l62) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= l62Var.N0 && motionEvent.getY() <= l62Var.O0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 23:
                if (motionEvent.getActionMasked() == 0) {
                    float y = motionEvent.getY();
                    g05 g05Var = (g05) this.b;
                    if (y < g05Var.H1) {
                        g05Var.dismiss();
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
            case 10:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                l62 l62Var = (l62) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - l62Var.P0);
                boolean drawChild = l62Var.O ? false : super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            case 23:
                g05 g05Var = (g05) this.b;
                GradientDrawable gradientDrawable = g05Var.G1;
                if (view != g05Var.p1) {
                    return super.drawChild(canvas, view, j);
                }
                int i = g05Var.H1 + g05Var.C1;
                canvas.save();
                canvas.clipRect(0, i, getWidth(), getHeight());
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                if (g05Var.I1 <= 0.0f || gradientDrawable == null) {
                    return drawChild2;
                }
                gradientDrawable.setBounds(0, i, getWidth(), bm.M(14.0f) + i);
                gradientDrawable.setAlpha((int) (g05Var.I1 * 255.0f));
                gradientDrawable.draw(canvas);
                return drawChild2;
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
                wx3 wx3Var = (wx3) this.b;
                p7d p7dVar = wx3Var.i1;
                rx3 rx3Var = wx3Var.h1;
                super.onDetachedFromWindow();
                try {
                    if ((!wx3Var.C0() || rx3Var.getVisibility() != 0) && rx3Var.getParent() != null) {
                        removeView(rx3Var);
                        rx3Var.stopLoading();
                        rx3Var.loadUrl("about:blank");
                        rx3Var.destroy();
                    }
                    if (!p7dVar.f() && !wx3Var.C0()) {
                        if (wx3.N1 == wx3Var) {
                            wx3.N1 = null;
                        }
                        p7dVar.b();
                        break;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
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
                qf1 qf1Var = (qf1) this.b;
                if (qf1Var == null) {
                    qf1Var = new qf1();
                    this.b = qf1Var;
                    qf1Var.k = false;
                    qf1Var.m = 2.0f;
                }
                qf1Var.f = getMeasuredWidth();
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((qf1) this.b).a(bm.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((bm0) this.b).e.a(canvas);
                break;
            case 10:
                l62 l62Var = (l62) this.b;
                Paint paint = l62Var.r0;
                paint.setColor(nwb.w0(nwb.h5, l62Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - l62Var.P0, paint);
                break;
            case 12:
                super.onDraw(canvas);
                qa2 qa2Var = (qa2) this.b;
                if (qa2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - qa2Var.y, getWidth(), getHeight(), qa2Var.E);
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
                l62 l62Var = (l62) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= l62Var.N0 && motionEvent.getY() <= l62Var.O0)) {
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
        int i9 = 0;
        char c2 = 2;
        switch (this.a) {
            case 0:
                int childCount = getChildCount();
                int i10 = i3 - i;
                if (((de) this.b).I0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i10 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - bm.M(8.0f)) / 2);
                    int i11 = paddingRight - max;
                    if (!kh6.a0) {
                        paddingLeft = i11;
                        i11 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = bm.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i11, paddingTop, i11 + max, bm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, bm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i11, M2, i11 + max, bm.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, bm.M(40.0f) + M2);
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
                            if (kh6.a0) {
                                childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                childAt.layout((i10 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i10 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                            }
                            c = c2;
                            view = childAt;
                        } else if (num.intValue() != -2) {
                            c = c2;
                            if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (kh6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i10 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - bm.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i13 = left - measuredWidth;
                                    childAt.layout(i13, getPaddingTop(), childAt.getMeasuredWidth() + i13, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingLeft2 = findViewWithTag5 == null ? getPaddingLeft() : findViewWithTag5.getRight() + bm.M(8.0f);
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (kh6.a0) {
                                    childAt.layout((i10 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i10 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            }
                        } else if (kh6.a0) {
                            int paddingLeft3 = getPaddingLeft();
                            if (view != null) {
                                paddingLeft3 = op9.w(8.0f, view.getMeasuredWidth(), paddingLeft3);
                            }
                            c = c2;
                            childAt.layout(paddingLeft3, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft3, childAt.getMeasuredHeight() + getPaddingTop());
                        } else {
                            c = c2;
                            int paddingRight2 = (i10 - getPaddingRight()) - childAt.getMeasuredWidth();
                            if (view != null) {
                                paddingRight2 = js8.D(8.0f, view.getMeasuredWidth(), paddingRight2);
                            }
                            childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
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
                int min = Math.min(paddingLeft4, paddingTop2) - bm.M(24.0f);
                int min2 = Math.min(bm.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - bm.M(48.0f);
                ld0 ld0Var = (ld0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ld0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft4, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_31));
                int b = r2f.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - bm.M(48.0f), min2, min);
                dd0 dd0Var = ld0Var.c;
                dd0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int E = js8.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dd0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = bm.M(8.0f) + E;
                layoutParams2.topMargin = bm.M(4.0f) + op9.w(8.0f, E, b);
                layoutParams2.leftMargin = bm.M(4.0f);
                layoutParams2.rightMargin = bm.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = bm.M(36.0f);
                int i14 = ((i3 - i) - M4) / 2;
                int i15 = ((i4 - i2) - M4) / 2;
                ((bm0) this.b).e.f(i14, i15, i14 + M4, M4 + i15);
                break;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                ImageView imageView = chatAttachAlertPhotoLayout.D0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
                TextView textView = chatAttachAlertPhotoLayout.C0;
                if (getMeasuredWidth() == bm.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i16 = measuredHeight / 2;
                    measuredHeight2 = bm.M(17.0f) + measuredHeight + i16;
                    i8 = i16 - bm.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - bm.M(13.0f);
                    int i17 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i17 + bm.M(17.0f);
                    M = i17 - bm.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - bm.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - bm.M(12.0f);
                if (getMeasuredWidth() == bm.M(126.0f)) {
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
                qa2 qa2Var = (qa2) this.b;
                if (qa2Var.P && z) {
                    qa2Var.j0(qa2Var.R.e);
                    break;
                }
                break;
            case 20:
                qc4 qc4Var = (qc4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = qc4.n() + qc4Var.G0[intValue];
                        boolean z2 = childAt2 instanceof lf0;
                        int[] iArr = qc4Var.H0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, qc4Var.E0);
                        } else {
                            int M6 = (n + iArr[intValue]) - bm.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), qc4Var.E0 - bm.M(22.0f), M6, qc4Var.E0 - bm.M(6.0f));
                        }
                    }
                }
                break;
            case 23:
                g05 g05Var = (g05) this.b;
                l61 l61Var = g05Var.z1;
                int top = l61Var != null ? l61Var.getTop() : 0;
                super.onLayout(z, i, i2, i3, i4);
                if (l61Var != null && top != 0 && top != l61Var.getTop()) {
                    float translationY = l61Var.getTranslationY() + (top - l61Var.getTop());
                    View[] viewArr = {l61Var, g05Var.A1};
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
                fg5 fg5Var = (fg5) this.b;
                kd kdVar = fg5Var.b;
                int[] iArr2 = fg5Var.I;
                kdVar.getLocationOnScreen(iArr2);
                fg5Var.P = iArr2[0];
                fg5Var.O = iArr2[1] - bm.M(25.0f);
                break;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                ei5 ei5Var = (ei5) this.b;
                ei5Var.i0();
                ei5Var.j0();
                bu4 bu4Var = ei5Var.f;
                bb4 bb4Var = ei5Var.b;
                bu4Var.setTranslationY(bb4Var.f);
                ei5Var.k0();
                ei5Var.e.setTranslationY(bm.M(48.0f) + bb4Var.f);
                break;
            case 28:
                super.onLayout(z, i, i2, i3, i4);
                nr5 nr5Var = (nr5) this.b;
                TextView textView2 = nr5Var.b;
                if (textView2 != null) {
                    int measuredWidth4 = ((nr5Var.b.getMeasuredWidth() / 2) + textView2.getLeft()) - (nr5Var.c.getMeasuredWidth() / 2);
                    int top2 = (nr5Var.e.getTop() + ((nr5Var.b.getMeasuredHeight() - nr5Var.c.getMeasuredHeight()) / 2)) - bm.M(16.0f);
                    TextView textView3 = nr5Var.c;
                    textView3.layout(measuredWidth4, top2, textView3.getMeasuredWidth() + measuredWidth4, nr5Var.c.getMeasuredHeight() + top2);
                    break;
                }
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
                if (!((de) this.b).I0) {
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
                    int max = Math.max(0, (measuredWidth - bm.M(8.0f)) / 2);
                    while (r4 < childCount) {
                        View childAt2 = getChildAt(r4);
                        if (childAt2.getTag() != null) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(40.0f), TLObject.FLAG_30));
                        }
                        r4++;
                    }
                    break;
                }
                break;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                break;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 3:
                if (View.MeasureSpec.getSize(i) <= bm.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M((((wx3) this.b).z1 ? 22 : 0) + 84) + ((int) Math.min(r11.x1 / (r11.w1 / size), bm.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 18:
                a54 a54Var = ((a44) this.b).G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) a54Var.getParent()) != null ? (int) (r11.getMeasuredHeight() - a54Var.getY()) : bm.M(120.0f)) - a54Var.c1, TLObject.FLAG_30));
                break;
            case 19:
                a54 a54Var2 = ((v44) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (js8.E(8.0f, a54Var2.E0.getMeasuredHeight() - a54Var2.c1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 20:
                qc4 qc4Var = (qc4) this.b;
                int n = qc4.n() + (kh6.a0 ? qc4.l() : bm.M(14.0f));
                int i6 = 0;
                while (true) {
                    int[] iArr = qc4Var.H0;
                    if (i6 >= iArr.length) {
                        while (r4 < getChildCount()) {
                            View childAt3 = getChildAt(r4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof lf0;
                                int[] iArr2 = qc4Var.H0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qc4Var.E0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            r4++;
                        }
                        setMeasuredDimension(n, qc4Var.E0);
                        break;
                    } else {
                        n += iArr[i6] + (i6 > 0 ? bm.M(4.0f) : 0);
                        i6++;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(171.0f), TLObject.FLAG_30));
                break;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(156.0f), TLObject.FLAG_30));
                break;
            case 23:
                g05 g05Var = (g05) this.b;
                if (g05Var.d) {
                    i3 = bm.q.y - bm.m;
                    i4 = g05Var.e;
                } else {
                    i3 = bm.q.y;
                    i4 = bm.m;
                }
                int i7 = i3 - i4;
                if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) > 0) {
                    i7 = Math.min(i7, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                if (g05Var.d && !g05Var.K1) {
                    bm.f3(new ok4(g05Var, (byte) 19));
                }
                g05Var.K1 = g05Var.d;
                break;
            case 24:
                super.onMeasure(i, i2);
                ((u25) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 26:
                ei5 ei5Var = (ei5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (bm.R1() || size3 > size2) {
                    ei5Var.d0 = bm.M(144.0f);
                } else {
                    ei5Var.d0 = bm.M(56.0f);
                }
                aVar = ((e) ei5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ei5Var.s.getLayoutParams();
                aVar2 = ((e) ei5Var).actionBar;
                marginLayoutParams.topMargin = bm.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ei5Var.e.getLayoutParams();
                aVar3 = ((e) ei5Var).actionBar;
                marginLayoutParams2.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ei5Var.f.getLayoutParams();
                aVar4 = ((e) ei5Var).actionBar;
                marginLayoutParams3.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) ei5Var.h.getLayoutParams();
                aVar5 = ((e) ei5Var).actionBar;
                marginLayoutParams4.topMargin = aVar5.getMeasuredHeight();
                ei5Var.h.getLayoutParams().height = ei5Var.d0;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) ei5Var.d.getLayoutParams();
                aVar6 = ((e) ei5Var).actionBar;
                marginLayoutParams5.height = bm.M(53.0f) + aVar6.getMeasuredHeight() + ei5Var.d0;
                ei5Var.l0();
                super.onMeasure(i, i2);
                break;
            case 29:
                int size4 = View.MeasureSpec.getSize(i);
                ((wx5) this.b).x = (bm.R1() || View.MeasureSpec.getSize(i2) > size4) ? bm.M(144.0f) : bm.M(78.0f);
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
                yy2 yy2Var = (yy2) this.b;
                dm0.d(yy2Var.s, yy2Var.y);
                yy2Var.t.d();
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
                bringChildToFront((t02) this.b);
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
                vy0 vy0Var = (vy0) this.b;
                FrameLayout frameLayout = vy0Var.E;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(vy0Var.c.getHeight() - vy0Var.b.getY())) + vy0Var.r0);
                }
                vy0Var.a0(f);
                break;
            case 6:
            default:
                super.setTranslationY(f);
                break;
            case 7:
                super.setTranslationY(f);
                ((hh1) this.b).Y.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 25:
                super.setVisibility(i);
                ((fg5) this.b).d.setVisibility(i);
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
                x71 x71Var = (x71) this.b;
                return drawable == x71Var.c || drawable == x71Var.b || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kd(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(Context context) {
        super(context);
        this.a = (byte) 9;
        t02 t02Var = new t02(context);
        this.b = t02Var;
        addView(t02Var, k1f.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(Context context, iwb iwbVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new ff2[2];
        int i = 0;
        while (true) {
            ff2[] ff2VarArr = (ff2[]) this.b;
            if (i < ff2VarArr.length) {
                ff2VarArr[i] = new ff2(context, iwbVar);
                addView(((ff2[]) this.b)[i], k1f.e(-1, -1, dv7.D1));
                i++;
            } else {
                ff2VarArr[0].setVisibility(0);
                ((ff2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(Context context, String str, g83 g83Var) {
        super(context);
        this.a = (byte) 27;
        int M = bm.M(12.0f);
        int i = nwb.j5;
        Drawable b0 = nwb.b0(M, nwb.r1(0.06f, nwb.w0(i, g83Var)));
        hxb K = lxb.K(0.06f, i);
        setBackground(b0);
        lxb.j(this, b0, K, null, g83Var);
        LinearLayout j = op9.j(context, 1);
        addView(j, k1f.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        io ioVar = new io(context, false, true, true);
        this.b = ioVar;
        ioVar.b(0.6f, 450L, t63.h);
        ioVar.setTextSize(bm.M(17.0f));
        lxb.U(ioVar, i, g83Var);
        ioVar.setScaleProperty(0.7f);
        ioVar.setGravity(17);
        ioVar.setTypeface(bm.o());
        ioVar.setAllowCancel(true);
        j.addView(ioVar, k1f.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        lxb.X(textView, i, g83Var);
        textView.setGravity(17);
        j.addView(textView, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(qa2 qa2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = qa2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kd(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
