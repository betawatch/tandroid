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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g56 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g56(wpa wpaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = wpaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = gl.a;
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
        yc2 yc2Var;
        lq5 lq5Var;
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
                String str = LaunchActivity.C1;
                View view = launchActivity.F0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr = launchActivity.y1;
                    if (iArr == null) {
                        iArr = new int[2];
                        launchActivity.y1 = iArr;
                    }
                    launchActivity.F0.getLocationInWindow(iArr);
                    int[] iArr2 = launchActivity.y1;
                    int i = iArr2[0];
                    int i2 = iArr2[1];
                    getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.y1;
                    int i3 = i - iArr3[0];
                    int i4 = i2 - iArr3[1];
                    canvas3.save();
                    canvas3.translate(i3, i4);
                    launchActivity.F0.getBackground().draw(canvas3);
                    canvas3.restore();
                    break;
                }
                break;
            case 2:
                mm6 mm6Var = (mm6) obj;
                int i5 = ctb.a7;
                int themedColor = mm6Var.getThemedColor(i5);
                int i6 = ctb.d6;
                int themedColor2 = mm6Var.getThemedColor(i6);
                jnc jncVar = mm6Var.c;
                int f3 = yn2.f(jncVar != null ? jncVar.o(mm6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = mm6Var.Q;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), ctb.l0(f3));
                }
                if (mm6Var.R != 0) {
                    canvas.drawRect(getWidth() - mm6Var.R, 0.0f, getWidth(), getHeight(), ctb.l0(f3));
                }
                super.dispatchDraw(canvas);
                mm6Var.c0();
                e25 e25Var = mm6Var.W;
                int themedColor3 = mm6Var.getThemedColor(i5);
                int themedColor4 = mm6Var.getThemedColor(i6);
                jnc jncVar2 = mm6Var.c;
                e25Var.a(yn2.f(jncVar2 != null ? jncVar2.o(mm6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                jm6 jm6Var = mm6Var.L;
                if (jm6Var != null) {
                    jm6Var.invalidate();
                    break;
                }
                break;
            case 18:
                fz9 fz9Var = (fz9) obj;
                if (fz9Var.r <= 0.0f || fz9Var.e == null) {
                    canvas2 = canvas;
                } else {
                    fz9Var.f.reset();
                    float width = getWidth() / fz9Var.c.getWidth();
                    fz9Var.f.postScale(width, width);
                    fz9Var.d.setLocalMatrix(fz9Var.f);
                    fz9Var.e.setAlpha((int) (fz9Var.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), fz9Var.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = fz9Var.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (fz9Var.r * 255.0f));
                    canvas2.save();
                    float f4 = fz9Var.I;
                    float f5 = fz9Var.H;
                    float f6 = fz9Var.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + fz9Var.J);
                    float S1 = gl.S1(gl.S1(Math.min(fz9Var.K, fz9Var.L), Math.max(fz9Var.K, fz9Var.L), 0.75f), 1.0f, fz9Var.r);
                    canvas2.scale(S1, S1, ((fz9Var.F.getBounds().width() / 2.0f) * fz9Var.K) + (-fz9Var.I) + fz9Var.F.getBounds().left, ((fz9Var.F.getBounds().height() / 2.0f) * fz9Var.L) + (-fz9Var.J) + fz9Var.F.getBounds().top);
                    ul0 ul0Var = fz9Var.G;
                    if (ul0Var != null) {
                        ul0Var.setAlpha((int) (fz9Var.r * 255.0f));
                        fz9Var.G.draw(canvas2);
                    }
                    fz9Var.F.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 20:
                e3a e3aVar = (e3a) obj;
                if (e3aVar.s > 0.0f && e3aVar.n != null) {
                    e3aVar.r.reset();
                    float width2 = getWidth() / e3aVar.f.getWidth();
                    e3aVar.r.postScale(width2, width2);
                    e3aVar.h.setLocalMatrix(e3aVar.r);
                    e3aVar.n.setAlpha((int) (e3aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), e3aVar.n);
                }
                if (e3aVar.X && (yc2Var = e3aVar.P) != null) {
                    yc2Var.setVisibility(4);
                    e3aVar.X = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 21:
                w4a w4aVar = (w4a) obj;
                ImageReceiver imageReceiver2 = w4aVar.b;
                Rect rect = w4aVar.e;
                h6a h6aVar = w4aVar.Q;
                q5a q5aVar = w4aVar.a;
                if (w4aVar.n != null && w4aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    w4aVar.r.setAlpha((int) (w4aVar.J * 255.0f));
                    canvas3.drawBitmap(w4aVar.n, 0.0f, 0.0f, w4aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (q5aVar != null) {
                    Drawable drawable2 = q5aVar.F;
                    if (drawable2 != null) {
                        if (w4aVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(yn2.f(w4aVar.J, h6aVar.o1, h6aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(h6aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - w4aVar.J) * f));
                        RectF rectF = gl.P;
                        rectF.set(rect);
                        float f7 = q5aVar.O;
                        float max = (f7 != 0.0f || q5aVar.T > 0.0f) ? (((1.0f - Math.max(q5aVar.T * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = gl.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - w4aVar.J) * (1.0f - q5aVar.P));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((q5aVar.Q * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (w4aVar.J * gl.M(45.0f)) + w4aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = q5aVar.Q;
                        if (i8 == 0) {
                            rect2.offset(gl.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(gl.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-gl.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(gl.M(f8 * (-8.0f)), 0);
                        }
                        lq5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - w4aVar.J) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (h6aVar.b0.getX() + h6aVar.p0.getX() + w4aVar.E), h6aVar.b0.getY() + ((int) h6aVar.p0.getY()) + w4aVar.F);
                        h6aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        lq5Var = null;
                        if (q5aVar.s && (imageReceiver = q5aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - w4aVar.J);
                            q5aVar.h.j0(rect);
                            q5aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    lq5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(w4aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, lq5Var);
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
                    for (bc4 bc4Var : ((gq7) this.b).Y) {
                        bc4Var.a.e();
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
                for (bc4 bc4Var : ((gq7) obj).Y) {
                    bc4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                xx1 xx1Var = (xx1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && xx1Var.isShowing()) {
                    xx1Var.dismiss();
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
                ((fz9) obj).onBackPressed();
                return true;
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((e3a) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zma[] zmaVarArr;
        zma zmaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                kp6 kp6Var = (kp6) obj;
                jp6 jp6Var = kp6Var.S;
                if (jp6Var != null && (zmaVar = (zmaVarArr = jp6Var.n0)[0]) != null && zmaVar.h.getFastScroll() != null && zmaVarArr[0].h.getFastScroll().n) {
                    return kp6Var.S.I(motionEvent);
                }
                jp6 jp6Var2 = kp6Var.S;
                if (jp6Var2 == null || !jp6Var2.A(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return true;
            case 5:
                gq7 gq7Var = (gq7) obj;
                for (bc4 bc4Var : gq7Var.Y) {
                    bc4Var.a.e();
                }
                gq7Var.a0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                wpa wpaVar = (wpa) obj;
                if (motionEvent.getActionMasked() != 0 || (!wpaVar.e0 && motionEvent.getY() < wpaVar.b0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 27:
                if (((l4b) obj).u0) {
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
                mc8 mc8Var = (mc8) obj;
                ic8 ic8Var = mc8Var.a;
                if (mc8Var.O == null || view != ic8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!mc8Var.P) {
                    return drawChild;
                }
                mc8Var.O.c(canvas, mc8Var.b, ic8Var.getMeasuredWidth(), ic8Var.getMeasuredHeight(), 1.0f, false);
                sr6 sr6Var = mc8Var.I;
                if (sr6Var == null || sr6Var.N <= 0) {
                    return drawChild;
                }
                ic8Var.e(canvas);
                return drawChild;
            case 25:
                wpa wpaVar = (wpa) obj;
                if (wpaVar.e0) {
                    xb9 xb9Var = wpaVar.E;
                    f = wpaVar.M.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -wpaVar.T, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + wpaVar.U, wpaVar.b0));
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
                gl.e3(((jn6) obj).r0, 500L);
                break;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((w4a) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.I();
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
                gl.r(((jn6) obj).r0);
                break;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((w4a) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.K();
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
                fe8 fe8Var = (fe8) obj;
                Rect rect = fe8Var.G0;
                Rect rect2 = fe8Var.F0;
                Paint paint = fe8Var.H0;
                pra praVar = fe8Var.x0;
                Bitmap bitmap = fe8Var.C0;
                if (fe8Var.B0 != null) {
                    canvas.save();
                    float d = fe8Var.w0.d(fe8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, praVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, of4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = fe8Var.A0.d(fe8Var.z0);
                    if (!fe8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(fe8Var.y0);
                            float max = Math.max(praVar.a / bitmap.getWidth(), praVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (fe8Var.J0 != null) {
                                canvas.rotate(-fe8Var.getOrientation());
                                int contentWidth = fe8Var.getContentWidth();
                                int contentHeight = fe8Var.getContentHeight();
                                if (((fe8Var.getOrientation() + fe8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = fe8Var.getContentHeight();
                                    contentHeight = fe8Var.getContentWidth();
                                }
                                kr6 kr6Var = fe8Var.J0;
                                float f = kr6Var.e;
                                float f2 = kr6Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = fe8Var.J0.c;
                                canvas.scale(f5, f5);
                                kr6 kr6Var2 = fe8Var.J0;
                                canvas.translate(kr6Var2.a * f3, kr6Var2.b * f4);
                                canvas.rotate(fe8Var.J0.d + r4.k);
                                if (fe8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(fe8Var.getOrientation());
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
                dpa dpaVar = (dpa) obj;
                Drawable drawable = dpaVar.j1;
                drawable.setBounds(0, dpaVar.l1 - dpaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 28:
                w8b w8bVar = (w8b) obj;
                ImageReceiver imageReceiver = w8bVar.z0;
                pra praVar2 = w8bVar.x0;
                if (w8bVar.y0 != null) {
                    canvas.save();
                    float d3 = w8bVar.w0.d(w8bVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, praVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, of4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) praVar2.a, (int) praVar2.b);
                    imageReceiver.h(canvas, null);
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
                accessibilityNodeInfo.setText(ve6.G(((fc8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(ve6.G(((td8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                dpa dpaVar = (dpa) obj;
                if (motionEvent.getAction() != 0 || dpaVar.l1 == 0 || motionEvent.getY() >= dpaVar.l1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                dpaVar.dismiss();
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
                yk6 yk6Var = (yk6) obj;
                for (bsa bsaVar : yk6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bsaVar.getLayoutParams();
                    int M = gl.M(16.0f) + getHeight();
                    if (!bsaVar.a() && yk6Var.c.getVisibility() == 0) {
                        M += gl.M(230.0f);
                    }
                    bsaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                mm6 mm6Var = (mm6) obj;
                mm6Var.k0();
                mm6Var.i0();
                mm6Var.e0();
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                fz9 fz9Var = (fz9) obj;
                g56 g56Var = fz9Var.s;
                vra vraVar = fz9Var.w;
                Drawable drawable = fz9Var.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (fz9Var.y != null) {
                        float f2 = bounds.left;
                        float f3 = fz9Var.I;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = fz9Var.J;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (fz9Var.M) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = gl.M(8.0f);
                            ViewGroup viewGroup = fz9Var.E;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(gl.M(6.0f));
                                fz9Var.y.setX(Math.min(vraVar.getWidth() - fz9Var.y.getWidth(), f4 - gl.M(10.0f)) - vraVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - gl.M(6.0f));
                                f = 16.0f;
                                fz9Var.y.setX(Math.max(gl.M(8.0f), (gl.M(4.0f) + f5) - fz9Var.y.getMeasuredWidth()) - vraVar.getX());
                                z2 = true;
                            }
                            float x = fz9Var.y.getX();
                            fz9Var.H = z2 ? ((x + fz9Var.y.getWidth()) - gl.M(6.0f)) - f5 : (x + gl.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (fz9Var.G != null ? gl.M(21.0f) : 0);
                        float measuredHeight = fz9Var.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = g56Var.getMeasuredHeight() - gl.M(f);
                        ViewGroup viewGroup2 = fz9Var.E;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - gl.M(6.0f));
                            fz9Var.y.setY(((f8 - gl.M(4.0f)) - fz9Var.y.getMeasuredHeight()) - vraVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(gl.M(6.0f));
                            fz9Var.y.setY(Math.min((g56Var.getHeight() - fz9Var.y.getMeasuredHeight()) - gl.M(f), M3) - vraVar.getY());
                        }
                        ix5 ix5Var = fz9Var.x;
                        ix5Var.M = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ix5Var.I;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        break;
                    }
                }
                break;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                int systemWindowInsetLeft = windowInsets != null ? windowInsets.getSystemWindowInsetLeft() : 0;
                rt rtVar = secretMediaViewer.e;
                rtVar.layout(systemWindowInsetLeft, 0, rtVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
                if (z) {
                    if (secretMediaViewer.J0 == null) {
                        secretMediaViewer.x0 = 1.0f;
                        secretMediaViewer.v0 = 0.0f;
                        secretMediaViewer.w0 = 0.0f;
                    }
                    secretMediaViewer.o(secretMediaViewer.x0);
                    break;
                }
                break;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                ((e3a) obj).d();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                w4a w4aVar = (w4a) obj;
                Context context = w4aVar.getContext();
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
                    Bitmap bitmap = w4aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || w4aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        w4aVar.f();
                        break;
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((dpa) obj).z0();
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
                yk6 yk6Var = (yk6) obj;
                for (bsa bsaVar : yk6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bsaVar.getLayoutParams();
                    int M = gl.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!bsaVar.a() && yk6Var.c.getVisibility() == 0) {
                        M += gl.M(230.0f);
                    }
                    bsaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 5:
                gq7 gq7Var = (gq7) obj;
                int s0 = gq7Var.s0();
                int i4 = 0;
                while (true) {
                    dq7[] dq7VarArr = gq7Var.b;
                    if (i4 >= dq7VarArr.length) {
                        gq7Var.g1();
                        wp7 wp7Var = gq7Var.K;
                        if (wp7Var != null && wp7Var.getLayoutParams().height != gl.M(8.0f) + s0) {
                            gq7Var.K.getLayoutParams().height = gl.M(8.0f) + s0;
                            gq7Var.K.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        dq7 dq7Var = dq7VarArr[i4];
                        int M2 = gl.M(48.0f) + (i4 == 2 ? gq7Var.u0() : gq7Var.s0() - gl.M(9.0f));
                        cq7 cq7Var = dq7Var.f;
                        if (cq7Var != null && cq7Var.getPaddingTop() != M2) {
                            cq7 cq7Var2 = dq7Var.f;
                            cq7Var2.setPadding(0, M2, 0, cq7Var2.getPaddingBottom());
                        }
                        vp7 vp7Var = dq7Var.h;
                        if (vp7Var != null) {
                            vp7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 6:
                q88 q88Var = (q88) obj;
                FrameLayout frameLayout = q88Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) q88Var.M.getLayoutParams()).topMargin = gl.m;
                }
                super.onMeasure(i, i2);
                break;
            case 13:
                np8 np8Var = (np8) obj;
                if (np8Var.I0) {
                    np8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    np8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                super.onMeasure(i, i2);
                aq8 aq8Var = (aq8) ((zx0) obj).d;
                pa4 pa4Var = aq8Var.i2;
                if (pa4Var == null) {
                    View view = aq8Var.s2;
                    if (view == null) {
                        f = 0.0f;
                        aq8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = aq8Var.s2.getMeasuredHeight();
                    }
                } else {
                    top = pa4Var.getTop();
                    measuredHeight = aq8Var.i2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                aq8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).Q3();
                break;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    if (gl.y) {
                        int i5 = gl.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += gl.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = gl.q.y;
                    if (size2 > i6) {
                        size2 = i6;
                    }
                }
                setMeasuredDimension(size, size2);
                WindowInsets windowInsets2 = secretMediaViewer.f0;
                if (windowInsets2 != null) {
                    size -= windowInsets2.getSystemWindowInsetLeft();
                }
                secretMediaViewer.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                break;
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 24:
                dpa dpaVar = (dpa) obj;
                b1a b1aVar = dpaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - gl.m;
                getMeasuredWidth();
                int y = mm9.y(54.0f, pg6.g(), mm9.v(56.0f, gl.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = gl.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (b1aVar.getPaddingTop() != i3) {
                    dpaVar.m1 = true;
                    b1aVar.setPadding(0, i3, 0, gl.M(8.0f));
                    dpaVar.m1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(y, size3), TLObject.FLAG_30));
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
                fz9 fz9Var = (fz9) this.b;
                fl0.d(fz9Var.h, fz9Var.s);
                ViewGroup viewGroup = fz9Var.E;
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
                ((mpc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                return !((dpa) obj).I && super.onTouchEvent(motionEvent);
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
                tb9 tb9Var = (tb9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(tb9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(tb9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, tb9Var.c1.getMeasuredWidth(), tb9Var.c1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((dpa) obj).m1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 29:
                if (!((t9b) obj).W1) {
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
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).Q3();
                break;
            case 23:
                super.setScaleX(f);
                ((qga) obj).o0();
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
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).H0();
                break;
            case 26:
                super.setTranslationY(f);
                hya hyaVar = ((wza) obj).V1;
                if (hyaVar != null && hyaVar.getVisibility() == 0) {
                    hyaVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g56(w8b w8bVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = w8bVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g56(fe8 fe8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = fe8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g56(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
