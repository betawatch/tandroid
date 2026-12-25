// default package

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ff6 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff6(s2b s2bVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = s2bVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = cn.a;
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).dispatchApplyWindowInsets(windowInsets);
                }
                return windowInsets;
            default:
                return super.dispatchApplyWindowInsets(windowInsets);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        dg2 dg2Var;
        ImageReceiver imageReceiver;
        float f;
        float f2;
        Canvas canvas3 = canvas;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.I1;
                View view = launchActivity.I0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr = launchActivity.E1;
                    if (iArr == null) {
                        iArr = new int[2];
                        launchActivity.E1 = iArr;
                    }
                    launchActivity.I0.getLocationInWindow(iArr);
                    int[] iArr2 = launchActivity.E1;
                    int i = iArr2[0];
                    int i2 = iArr2[1];
                    getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.E1;
                    int i3 = i - iArr3[0];
                    int i4 = i2 - iArr3[1];
                    canvas3.save();
                    canvas3.translate(i3, i4);
                    launchActivity.I0.getBackground().draw(canvas3);
                    canvas3.restore();
                    break;
                }
                break;
            case 2:
                pw6 pw6Var = (pw6) obj;
                int i5 = d7c.U6;
                int themedColor = pw6Var.getThemedColor(i5);
                int i6 = d7c.X5;
                int themedColor2 = pw6Var.getThemedColor(i6);
                a4d a4dVar = pw6Var.c;
                int f3 = mr2.f(a4dVar != null ? a4dVar.p(pw6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = pw6Var.T;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), d7c.k0(f3));
                }
                if (pw6Var.U != 0) {
                    canvas.drawRect(getWidth() - pw6Var.U, 0.0f, getWidth(), getHeight(), d7c.k0(f3));
                }
                super.dispatchDraw(canvas);
                pw6Var.k0();
                fb5 fb5Var = pw6Var.Z;
                int themedColor3 = pw6Var.getThemedColor(i5);
                int themedColor4 = pw6Var.getThemedColor(i6);
                a4d a4dVar2 = pw6Var.c;
                fb5Var.a(mr2.f(a4dVar2 != null ? a4dVar2.p(pw6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                mw6 mw6Var = pw6Var.O;
                if (mw6Var != null) {
                    mw6Var.invalidate();
                    break;
                }
                break;
            case 18:
                qba qbaVar = (qba) obj;
                if (qbaVar.r <= 0.0f || qbaVar.e == null) {
                    canvas2 = canvas;
                } else {
                    qbaVar.f.reset();
                    float width = getWidth() / qbaVar.c.getWidth();
                    qbaVar.f.postScale(width, width);
                    qbaVar.d.setLocalMatrix(qbaVar.f);
                    qbaVar.e.setAlpha((int) (qbaVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), qbaVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = qbaVar.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (qbaVar.r * 255.0f));
                    canvas2.save();
                    float f4 = qbaVar.L;
                    float f5 = qbaVar.K;
                    float f6 = qbaVar.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + qbaVar.M);
                    float V1 = cn.V1(cn.V1(Math.min(qbaVar.N, qbaVar.O), Math.max(qbaVar.N, qbaVar.O), 0.75f), 1.0f, qbaVar.r);
                    canvas2.scale(V1, V1, ((qbaVar.I.getBounds().width() / 2.0f) * qbaVar.N) + (-qbaVar.L) + qbaVar.I.getBounds().left, ((qbaVar.I.getBounds().height() / 2.0f) * qbaVar.O) + (-qbaVar.M) + qbaVar.I.getBounds().top);
                    ho0 ho0Var = qbaVar.J;
                    if (ho0Var != null) {
                        ho0Var.setAlpha((int) (qbaVar.r * 255.0f));
                        qbaVar.J.draw(canvas2);
                    }
                    qbaVar.I.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 20:
                qfa qfaVar = (qfa) obj;
                if (qfaVar.s > 0.0f && qfaVar.n != null) {
                    qfaVar.r.reset();
                    float width2 = getWidth() / qfaVar.f.getWidth();
                    qfaVar.r.postScale(width2, width2);
                    qfaVar.h.setLocalMatrix(qfaVar.r);
                    qfaVar.n.setAlpha((int) (qfaVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), qfaVar.n);
                }
                if (qfaVar.b0 && (dg2Var = qfaVar.S) != null) {
                    dg2Var.setVisibility(4);
                    qfaVar.b0 = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 21:
                mha mhaVar = (mha) obj;
                ImageReceiver imageReceiver2 = mhaVar.b;
                Rect rect = mhaVar.e;
                xia xiaVar = mhaVar.T;
                gia giaVar = mhaVar.a;
                if (mhaVar.n != null && mhaVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    mhaVar.r.setAlpha((int) (mhaVar.M * 255.0f));
                    canvas3.drawBitmap(mhaVar.n, 0.0f, 0.0f, mhaVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (giaVar != null) {
                    Drawable drawable2 = giaVar.H;
                    if (drawable2 != null) {
                        if (mhaVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(mr2.f(mhaVar.M, xiaVar.r1, xiaVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(xiaVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - mhaVar.M) * f));
                        RectF rectF = cn.P;
                        rectF.set(rect);
                        float f7 = giaVar.P;
                        float max = (f7 != 0.0f || giaVar.U > 0.0f) ? (((1.0f - Math.max(giaVar.U * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = cn.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - mhaVar.M) * (1.0f - giaVar.Q));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((giaVar.R * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (mhaVar.M * cn.M(45.0f)) + mhaVar.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = giaVar.R;
                        if (i8 == 0) {
                            rect2.offset(cn.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(cn.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-cn.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(cn.M(f8 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - mhaVar.M) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (xiaVar.e0.getX() + xiaVar.s0.getX() + mhaVar.H), xiaVar.e0.getY() + ((int) xiaVar.s0.getY()) + mhaVar.I);
                        xiaVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (giaVar.r && (imageReceiver = giaVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - mhaVar.M);
                        giaVar.f.i0(rect);
                        giaVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(mhaVar.M);
                    imageReceiver2.i0(rect);
                    imageReceiver2.g(canvas3);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 5:
                if (motionEvent.getActionMasked() == 8) {
                    for (ri4 ri4Var : ((o08) this.b).c0) {
                        ri4Var.a.e();
                    }
                }
                return super.dispatchGenericMotionEvent(motionEvent);
            default:
                return super.dispatchGenericMotionEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                for (ri4 ri4Var : ((o08) obj).c0) {
                    ri4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                k02 k02Var = (k02) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && k02Var.isShowing()) {
                    k02Var.dismiss();
                }
                return super.dispatchKeyEvent(keyEvent);
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((qba) obj).onBackPressed();
                return true;
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((qfa) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                qz6 qz6Var = (qz6) obj;
                pz6 pz6Var = qz6Var.V;
                return (pz6Var == null || !pz6Var.t0()) ? super.dispatchTouchEvent(motionEvent) : qz6Var.V.K(motionEvent);
            case 5:
                o08 o08Var = (o08) obj;
                for (ri4 ri4Var : o08Var.c0) {
                    ri4Var.a.e();
                }
                o08Var.e0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                s2b s2bVar = (s2b) obj;
                if (motionEvent.getActionMasked() != 0 || (!s2bVar.h0 && motionEvent.getY() < s2bVar.e0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 27:
                if (((eib) obj).x0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r0.f == false) goto L10;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                yn8 yn8Var = (yn8) obj;
                un8 un8Var = yn8Var.a;
                if (yn8Var.T == null || view != un8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!yn8Var.U) {
                    return drawChild;
                }
                yn8Var.T.c(canvas, yn8Var.b, un8Var.getMeasuredWidth(), un8Var.getMeasuredHeight(), 1.0f, false);
                l17 l17Var = yn8Var.N;
                if (l17Var == null || l17Var.N <= 0) {
                    return drawChild;
                }
                un8Var.e(canvas);
                return drawChild;
            case 25:
                s2b s2bVar = (s2b) obj;
                if (s2bVar.h0) {
                    ou7 ou7Var = s2bVar.H;
                    f = s2bVar.P.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -s2bVar.W, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + s2bVar.a0, s2bVar.e0));
                canvas.translate(f, 0.0f);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restoreToCount(save);
                return drawChild2;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                cn.h3(((nx6) obj).u0, 500L);
                break;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((mha) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.H();
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        switch (this.a) {
            case 21:
                break;
            default:
                super.onConfigurationChanged(configuration);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onDetachedFromWindow();
                cn.r(((nx6) obj).u0);
                break;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((mha) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.J();
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                sp8 sp8Var = (sp8) obj;
                Rect rect = sp8Var.J0;
                Rect rect2 = sp8Var.I0;
                Paint paint = sp8Var.K0;
                d5b d5bVar = sp8Var.A0;
                Bitmap bitmap = sp8Var.F0;
                if (sp8Var.E0 != null) {
                    canvas.save();
                    float e = sp8Var.z0.e(sp8Var.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, d5bVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, pl4.h(1.0f, e, e * 4.0f, 0.25f));
                    float e2 = sp8Var.D0.e(sp8Var.C0);
                    if (!sp8Var.C0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(sp8Var.B0);
                            float max = Math.max(d5bVar.a / bitmap.getWidth(), d5bVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (sp8Var.M0 != null) {
                                canvas.rotate(-sp8Var.getOrientation());
                                int contentWidth = sp8Var.getContentWidth();
                                int contentHeight = sp8Var.getContentHeight();
                                if (((sp8Var.getOrientation() + sp8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = sp8Var.getContentHeight();
                                    contentHeight = sp8Var.getContentWidth();
                                }
                                d17 d17Var = sp8Var.M0;
                                float f = d17Var.e;
                                float f2 = d17Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = sp8Var.M0.c;
                                canvas.scale(f5, f5);
                                d17 d17Var2 = sp8Var.M0;
                                canvas.translate(d17Var2.a * f3, d17Var2.b * f4);
                                canvas.rotate(sp8Var.M0.d + r4.k);
                                if (sp8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(sp8Var.getOrientation());
                            }
                            canvas.translate((-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f);
                            rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            canvas.drawBitmap(bitmap, rect2, rect, paint);
                        }
                        canvas.restore();
                    }
                    canvas.restore();
                    break;
                }
                break;
            case 24:
                x1b x1bVar = (x1b) obj;
                Drawable drawable = x1bVar.m1;
                drawable.setBounds(0, x1bVar.o1 - x1bVar.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 28:
                nmb nmbVar = (nmb) obj;
                ImageReceiver imageReceiver = nmbVar.C0;
                d5b d5bVar2 = nmbVar.A0;
                if (nmbVar.B0 != null) {
                    canvas.save();
                    float e3 = nmbVar.z0.e(nmbVar.y0);
                    canvas.scale(1.0f - (e3 * 2.0f), 1.0f, d5bVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, pl4.h(1.0f, e3, 4.0f * e3, 0.25f));
                    imageReceiver.h0(0.0f, 0.0f, (int) d5bVar2.a, (int) d5bVar2.b);
                    imageReceiver.g(canvas);
                    canvas.restore();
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
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(uo6.G(((rn8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            case 8:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
            case 9:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(uo6.G(((gp8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 24:
                x1b x1bVar = (x1b) obj;
                if (motionEvent.getAction() != 0 || x1bVar.o1 == 0 || motionEvent.getY() >= x1bVar.o1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                x1bVar.dismiss();
                return true;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        boolean z2;
        Activity activity;
        byte b = this.a;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                bv6 bv6Var = (bv6) obj;
                for (p5b p5bVar : bv6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) p5bVar.getLayoutParams();
                    int M = cn.M(16.0f) + getHeight();
                    if (!p5bVar.a() && bv6Var.c.getVisibility() == 0) {
                        M += cn.M(230.0f);
                    }
                    p5bVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                pw6 pw6Var = (pw6) obj;
                pw6Var.s0();
                pw6Var.q0();
                pw6Var.m0();
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                qba qbaVar = (qba) obj;
                ff6 ff6Var = qbaVar.s;
                j5b j5bVar = qbaVar.w;
                Drawable drawable = qbaVar.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (qbaVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = qbaVar.L;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = qbaVar.M;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (qbaVar.P) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = cn.M(8.0f);
                            ViewGroup viewGroup = qbaVar.H;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(cn.M(6.0f));
                                qbaVar.y.setX(Math.min(j5bVar.getWidth() - qbaVar.y.getWidth(), f4 - cn.M(10.0f)) - j5bVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - cn.M(6.0f));
                                f = 16.0f;
                                qbaVar.y.setX(Math.max(cn.M(8.0f), (cn.M(4.0f) + f5) - qbaVar.y.getMeasuredWidth()) - j5bVar.getX());
                                z2 = true;
                            }
                            float x = qbaVar.y.getX();
                            qbaVar.K = z2 ? ((x + qbaVar.y.getWidth()) - cn.M(6.0f)) - f5 : (x + cn.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (qbaVar.J != null ? cn.M(21.0f) : 0);
                        float measuredHeight = qbaVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = ff6Var.getMeasuredHeight() - cn.M(f);
                        ViewGroup viewGroup2 = qbaVar.H;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - cn.M(6.0f));
                            qbaVar.y.setY(((f8 - cn.M(4.0f)) - qbaVar.y.getMeasuredHeight()) - j5bVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(cn.M(6.0f));
                            qbaVar.y.setY(Math.min((ff6Var.getHeight() - qbaVar.y.getMeasuredHeight()) - cn.M(f), M3) - j5bVar.getY());
                        }
                        d76 d76Var = qbaVar.x;
                        d76Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = d76Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        break;
                    }
                }
                break;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                int systemWindowInsetLeft = windowInsets != null ? windowInsets.getSystemWindowInsetLeft() : 0;
                xfa xfaVar = secretMediaViewer.e;
                xfaVar.layout(systemWindowInsetLeft, 0, xfaVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
                if (z) {
                    if (secretMediaViewer.M0 == null) {
                        secretMediaViewer.A0 = 1.0f;
                        secretMediaViewer.y0 = 0.0f;
                        secretMediaViewer.z0 = 0.0f;
                    }
                    secretMediaViewer.o(secretMediaViewer.A0);
                    break;
                }
                break;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                ((qfa) obj).d();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                mha mhaVar = (mha) obj;
                Context context = mhaVar.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                if (activity != null) {
                    View decorView = activity.getWindow().getDecorView();
                    Bitmap bitmap = mhaVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || mhaVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        mhaVar.f();
                        break;
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((x1b) obj).A0();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        float top;
        int measuredHeight;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                bv6 bv6Var = (bv6) obj;
                for (p5b p5bVar : bv6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) p5bVar.getLayoutParams();
                    int M = cn.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!p5bVar.a() && bv6Var.c.getVisibility() == 0) {
                        M += cn.M(230.0f);
                    }
                    p5bVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 5:
                o08 o08Var = (o08) obj;
                int R0 = o08Var.R0();
                int i4 = 0;
                while (true) {
                    k08[] k08VarArr = o08Var.b;
                    if (i4 >= k08VarArr.length) {
                        o08Var.m2();
                        e08 e08Var = o08Var.O;
                        if (e08Var != null && e08Var.getLayoutParams().height != cn.M(8.0f) + R0) {
                            o08Var.O.getLayoutParams().height = cn.M(8.0f) + R0;
                            o08Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        k08 k08Var = k08VarArr[i4];
                        int M2 = cn.M(48.0f) + (i4 == 2 ? o08Var.U0() : o08Var.R0() - cn.M(9.0f));
                        j08 j08Var = k08Var.h;
                        if (j08Var != null && j08Var.getPaddingTop() != M2) {
                            j08 j08Var2 = k08Var.h;
                            j08Var2.setPadding(0, M2, 0, j08Var2.getPaddingBottom());
                        }
                        d08 d08Var = k08Var.j;
                        if (d08Var != null) {
                            d08Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 6:
                ck8 ck8Var = (ck8) obj;
                FrameLayout frameLayout = ck8Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) ck8Var.P.getLayoutParams()).topMargin = cn.m;
                }
                super.onMeasure(i, i2);
                break;
            case 13:
                a19 a19Var = (a19) obj;
                if (a19Var.L0) {
                    a19Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    a19Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                super.onMeasure(i, i2);
                n19 n19Var = (n19) ((i01) obj).d;
                vg4 vg4Var = n19Var.l2;
                if (vg4Var == null) {
                    View view = n19Var.v2;
                    if (view == null) {
                        f = 0.0f;
                        n19Var.k2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = n19Var.v2.getMeasuredHeight();
                    }
                } else {
                    top = vg4Var.getTop();
                    measuredHeight = n19Var.l2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                n19Var.k2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).o4();
                break;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                if (windowInsets != null) {
                    if (cn.y) {
                        int i5 = cn.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += cn.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = cn.q.y;
                    if (size2 > i6) {
                        size2 = i6;
                    }
                }
                setMeasuredDimension(size, size2);
                WindowInsets windowInsets2 = secretMediaViewer.i0;
                if (windowInsets2 != null) {
                    size -= windowInsets2.getSystemWindowInsetLeft();
                }
                secretMediaViewer.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                break;
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 24:
                x1b x1bVar = (x1b) obj;
                bda bdaVar = x1bVar.k1;
                int size3 = View.MeasureSpec.getSize(i2) - cn.m;
                getMeasuredWidth();
                int x = hd9.x(54.0f, pq6.g(), hd9.v(56.0f, cn.M(56.0f), 1));
                int i7 = size3 / 5;
                if (x < i7 * 3) {
                    i3 = cn.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (x < size3) {
                        i3 -= size3 - x;
                    }
                }
                if (bdaVar.getPaddingTop() != i3) {
                    x1bVar.p1 = true;
                    bdaVar.setPadding(0, i3, 0, cn.M(8.0f));
                    x1bVar.p1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(x, size3), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 18:
                super.onSizeChanged(i, i2, i3, i4);
                qba qbaVar = (qba) this.b;
                un0.d(qbaVar.h, qbaVar.s);
                ViewGroup viewGroup = qbaVar.H;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 15:
                ((b6d) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                return !((x1b) obj).L && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        switch (this.a) {
            case 12:
                ((PopupNotificationActivity) getContext()).j(null);
                super.requestDisallowInterceptTouchEvent(z);
                break;
            default:
                super.requestDisallowInterceptTouchEvent(z);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                un9 un9Var = (un9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(un9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(un9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, un9Var.f1.getMeasuredWidth(), un9Var.f1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((x1b) obj).p1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 29:
                if (!((jnb) obj).Z1) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // android.view.View
    public final void setScaleX(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                super.setScaleX(f);
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).o4();
                break;
            case 23:
                super.setScaleX(f);
                ((rta) obj).x0();
                break;
            default:
                super.setScaleX(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                super.setTranslationY(f);
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) obj).I0();
                break;
            case 26:
                super.setTranslationY(f);
                xbb xbbVar = ((ndb) obj).Y1;
                if (xbbVar != null && xbbVar.getVisibility() == 0) {
                    xbbVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff6(nmb nmbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = nmbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff6(sp8 sp8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = sp8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ff6(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
