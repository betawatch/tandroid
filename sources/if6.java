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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class if6 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if6(s3b s3bVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = s3bVar;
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
        eg2 eg2Var;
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
                String str = LaunchActivity.J1;
                View view = launchActivity.I0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr = launchActivity.F1;
                    if (iArr == null) {
                        iArr = new int[2];
                        launchActivity.F1 = iArr;
                    }
                    launchActivity.I0.getLocationInWindow(iArr);
                    int[] iArr2 = launchActivity.F1;
                    int i = iArr2[0];
                    int i2 = iArr2[1];
                    getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.F1;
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
                sw6 sw6Var = (sw6) obj;
                int i5 = l8c.U6;
                int themedColor = sw6Var.getThemedColor(i5);
                int i6 = l8c.X5;
                int themedColor2 = sw6Var.getThemedColor(i6);
                l5d l5dVar = sw6Var.c;
                int f3 = or2.f(l5dVar != null ? l5dVar.p(sw6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = sw6Var.T;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), l8c.k0(f3));
                }
                if (sw6Var.U != 0) {
                    canvas.drawRect(getWidth() - sw6Var.U, 0.0f, getWidth(), getHeight(), l8c.k0(f3));
                }
                super.dispatchDraw(canvas);
                sw6Var.k0();
                hb5 hb5Var = sw6Var.Z;
                int themedColor3 = sw6Var.getThemedColor(i5);
                int themedColor4 = sw6Var.getThemedColor(i6);
                l5d l5dVar2 = sw6Var.c;
                hb5Var.a(or2.f(l5dVar2 != null ? l5dVar2.p(sw6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                pw6 pw6Var = sw6Var.O;
                if (pw6Var != null) {
                    pw6Var.invalidate();
                    break;
                }
                break;
            case 18:
                qca qcaVar = (qca) obj;
                if (qcaVar.r <= 0.0f || qcaVar.e == null) {
                    canvas2 = canvas;
                } else {
                    qcaVar.f.reset();
                    float width = getWidth() / qcaVar.c.getWidth();
                    qcaVar.f.postScale(width, width);
                    qcaVar.d.setLocalMatrix(qcaVar.f);
                    qcaVar.e.setAlpha((int) (qcaVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), qcaVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = qcaVar.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (qcaVar.r * 255.0f));
                    canvas2.save();
                    float f4 = qcaVar.L;
                    float f5 = qcaVar.K;
                    float f6 = qcaVar.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + qcaVar.M);
                    float V1 = cn.V1(cn.V1(Math.min(qcaVar.N, qcaVar.O), Math.max(qcaVar.N, qcaVar.O), 0.75f), 1.0f, qcaVar.r);
                    canvas2.scale(V1, V1, ((qcaVar.I.getBounds().width() / 2.0f) * qcaVar.N) + (-qcaVar.L) + qcaVar.I.getBounds().left, ((qcaVar.I.getBounds().height() / 2.0f) * qcaVar.O) + (-qcaVar.M) + qcaVar.I.getBounds().top);
                    io0 io0Var = qcaVar.J;
                    if (io0Var != null) {
                        io0Var.setAlpha((int) (qcaVar.r * 255.0f));
                        qcaVar.J.draw(canvas2);
                    }
                    qcaVar.I.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 20:
                pga pgaVar = (pga) obj;
                if (pgaVar.s > 0.0f && pgaVar.n != null) {
                    pgaVar.r.reset();
                    float width2 = getWidth() / pgaVar.f.getWidth();
                    pgaVar.r.postScale(width2, width2);
                    pgaVar.h.setLocalMatrix(pgaVar.r);
                    pgaVar.n.setAlpha((int) (pgaVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), pgaVar.n);
                }
                if (pgaVar.b0 && (eg2Var = pgaVar.S) != null) {
                    eg2Var.setVisibility(4);
                    pgaVar.b0 = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 21:
                nia niaVar = (nia) obj;
                ImageReceiver imageReceiver2 = niaVar.b;
                Rect rect = niaVar.e;
                xja xjaVar = niaVar.T;
                hja hjaVar = niaVar.a;
                if (niaVar.n != null && niaVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    niaVar.r.setAlpha((int) (niaVar.M * 255.0f));
                    canvas3.drawBitmap(niaVar.n, 0.0f, 0.0f, niaVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (hjaVar != null) {
                    Drawable drawable2 = hjaVar.H;
                    if (drawable2 != null) {
                        if (niaVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(or2.f(niaVar.M, xjaVar.r1, xjaVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(xjaVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - niaVar.M) * f));
                        RectF rectF = cn.P;
                        rectF.set(rect);
                        float f7 = hjaVar.P;
                        float max = (f7 != 0.0f || hjaVar.U > 0.0f) ? (((1.0f - Math.max(hjaVar.U * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = cn.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - niaVar.M) * (1.0f - hjaVar.Q));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((hjaVar.R * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (niaVar.M * cn.M(45.0f)) + niaVar.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = hjaVar.R;
                        if (i8 == 0) {
                            rect2.offset(cn.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(cn.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-cn.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(cn.M(f8 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - niaVar.M) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (xjaVar.e0.getX() + xjaVar.s0.getX() + niaVar.H), xjaVar.e0.getY() + ((int) xjaVar.s0.getY()) + niaVar.I);
                        xjaVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (hjaVar.r && (imageReceiver = hjaVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - niaVar.M);
                        hjaVar.f.i0(rect);
                        hjaVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(niaVar.M);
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
                    for (ti4 ti4Var : ((c18) this.b).c0) {
                        ti4Var.a.e();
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
                for (ti4 ti4Var : ((c18) obj).c0) {
                    ti4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                m02 m02Var = (m02) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && m02Var.isShowing()) {
                    m02Var.dismiss();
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
                ((qca) obj).onBackPressed();
                return true;
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((pga) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                f07 f07Var = (f07) obj;
                e07 e07Var = f07Var.V;
                return (e07Var == null || !e07Var.t0()) ? super.dispatchTouchEvent(motionEvent) : f07Var.V.K(motionEvent);
            case 5:
                c18 c18Var = (c18) obj;
                for (ti4 ti4Var : c18Var.c0) {
                    ti4Var.a.e();
                }
                c18Var.e0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                s3b s3bVar = (s3b) obj;
                if (motionEvent.getActionMasked() != 0 || (!s3bVar.h0 && motionEvent.getY() < s3bVar.e0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 27:
                if (((djb) obj).x0) {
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
                yo8 yo8Var = (yo8) obj;
                uo8 uo8Var = yo8Var.a;
                if (yo8Var.T == null || view != uo8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!yo8Var.U) {
                    return drawChild;
                }
                yo8Var.T.c(canvas, yo8Var.b, uo8Var.getMeasuredWidth(), uo8Var.getMeasuredHeight(), 1.0f, false);
                a27 a27Var = yo8Var.N;
                if (a27Var == null || a27Var.N <= 0) {
                    return drawChild;
                }
                uo8Var.e(canvas);
                return drawChild;
            case 25:
                s3b s3bVar = (s3b) obj;
                if (s3bVar.h0) {
                    cv7 cv7Var = s3bVar.H;
                    f = s3bVar.P.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -s3bVar.W, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + s3bVar.a0, s3bVar.e0));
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
                cn.h3(((qx6) obj).u0, 500L);
                break;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((nia) obj).b;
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
                cn.r(((qx6) obj).u0);
                break;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((nia) obj).b;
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
                sq8 sq8Var = (sq8) obj;
                Rect rect = sq8Var.J0;
                Rect rect2 = sq8Var.I0;
                Paint paint = sq8Var.K0;
                c6b c6bVar = sq8Var.A0;
                Bitmap bitmap = sq8Var.F0;
                if (sq8Var.E0 != null) {
                    canvas.save();
                    float e = sq8Var.z0.e(sq8Var.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, c6bVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, rl4.h(1.0f, e, e * 4.0f, 0.25f));
                    float e2 = sq8Var.D0.e(sq8Var.C0);
                    if (!sq8Var.C0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(sq8Var.B0);
                            float max = Math.max(c6bVar.a / bitmap.getWidth(), c6bVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (sq8Var.M0 != null) {
                                canvas.rotate(-sq8Var.getOrientation());
                                int contentWidth = sq8Var.getContentWidth();
                                int contentHeight = sq8Var.getContentHeight();
                                if (((sq8Var.getOrientation() + sq8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = sq8Var.getContentHeight();
                                    contentHeight = sq8Var.getContentWidth();
                                }
                                s17 s17Var = sq8Var.M0;
                                float f = s17Var.e;
                                float f2 = s17Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = sq8Var.M0.c;
                                canvas.scale(f5, f5);
                                s17 s17Var2 = sq8Var.M0;
                                canvas.translate(s17Var2.a * f3, s17Var2.b * f4);
                                canvas.rotate(sq8Var.M0.d + r4.k);
                                if (sq8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(sq8Var.getOrientation());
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
                x2b x2bVar = (x2b) obj;
                Drawable drawable = x2bVar.m1;
                drawable.setBounds(0, x2bVar.o1 - x2bVar.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 28:
                mnb mnbVar = (mnb) obj;
                ImageReceiver imageReceiver = mnbVar.C0;
                c6b c6bVar2 = mnbVar.A0;
                if (mnbVar.B0 != null) {
                    canvas.save();
                    float e3 = mnbVar.z0.e(mnbVar.y0);
                    canvas.scale(1.0f - (e3 * 2.0f), 1.0f, c6bVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, rl4.h(1.0f, e3, 4.0f * e3, 0.25f));
                    imageReceiver.h0(0.0f, 0.0f, (int) c6bVar2.a, (int) c6bVar2.b);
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
                accessibilityNodeInfo.setText(xo6.G(((ro8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(xo6.G(((gq8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                x2b x2bVar = (x2b) obj;
                if (motionEvent.getAction() != 0 || x2bVar.o1 == 0 || motionEvent.getY() >= x2bVar.o1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                x2bVar.dismiss();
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
                ev6 ev6Var = (ev6) obj;
                for (o6b o6bVar : ev6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) o6bVar.getLayoutParams();
                    int M = cn.M(16.0f) + getHeight();
                    if (!o6bVar.a() && ev6Var.c.getVisibility() == 0) {
                        M += cn.M(230.0f);
                    }
                    o6bVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                sw6 sw6Var = (sw6) obj;
                sw6Var.s0();
                sw6Var.q0();
                sw6Var.m0();
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                qca qcaVar = (qca) obj;
                if6 if6Var = qcaVar.s;
                i6b i6bVar = qcaVar.w;
                Drawable drawable = qcaVar.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (qcaVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = qcaVar.L;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = qcaVar.M;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (qcaVar.P) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = cn.M(8.0f);
                            ViewGroup viewGroup = qcaVar.H;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(cn.M(6.0f));
                                qcaVar.y.setX(Math.min(i6bVar.getWidth() - qcaVar.y.getWidth(), f4 - cn.M(10.0f)) - i6bVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - cn.M(6.0f));
                                f = 16.0f;
                                qcaVar.y.setX(Math.max(cn.M(8.0f), (cn.M(4.0f) + f5) - qcaVar.y.getMeasuredWidth()) - i6bVar.getX());
                                z2 = true;
                            }
                            float x = qcaVar.y.getX();
                            qcaVar.K = z2 ? ((x + qcaVar.y.getWidth()) - cn.M(6.0f)) - f5 : (x + cn.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (qcaVar.J != null ? cn.M(21.0f) : 0);
                        float measuredHeight = qcaVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = if6Var.getMeasuredHeight() - cn.M(f);
                        ViewGroup viewGroup2 = qcaVar.H;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - cn.M(6.0f));
                            qcaVar.y.setY(((f8 - cn.M(4.0f)) - qcaVar.y.getMeasuredHeight()) - i6bVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(cn.M(6.0f));
                            qcaVar.y.setY(Math.min((if6Var.getHeight() - qcaVar.y.getMeasuredHeight()) - cn.M(f), M3) - i6bVar.getY());
                        }
                        g76 g76Var = qcaVar.x;
                        g76Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = g76Var.K;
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
                wga wgaVar = secretMediaViewer.e;
                wgaVar.layout(systemWindowInsetLeft, 0, wgaVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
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
                ((pga) obj).d();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                nia niaVar = (nia) obj;
                Context context = niaVar.getContext();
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
                    Bitmap bitmap = niaVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || niaVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        niaVar.f();
                        break;
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((x2b) obj).A0();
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
                ev6 ev6Var = (ev6) obj;
                for (o6b o6bVar : ev6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) o6bVar.getLayoutParams();
                    int M = cn.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!o6bVar.a() && ev6Var.c.getVisibility() == 0) {
                        M += cn.M(230.0f);
                    }
                    o6bVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 5:
                c18 c18Var = (c18) obj;
                int R0 = c18Var.R0();
                int i4 = 0;
                while (true) {
                    y08[] y08VarArr = c18Var.b;
                    if (i4 >= y08VarArr.length) {
                        c18Var.m2();
                        s08 s08Var = c18Var.O;
                        if (s08Var != null && s08Var.getLayoutParams().height != cn.M(8.0f) + R0) {
                            c18Var.O.getLayoutParams().height = cn.M(8.0f) + R0;
                            c18Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        y08 y08Var = y08VarArr[i4];
                        int M2 = cn.M(48.0f) + (i4 == 2 ? c18Var.U0() : c18Var.R0() - cn.M(9.0f));
                        x08 x08Var = y08Var.h;
                        if (x08Var != null && x08Var.getPaddingTop() != M2) {
                            x08 x08Var2 = y08Var.h;
                            x08Var2.setPadding(0, M2, 0, x08Var2.getPaddingBottom());
                        }
                        r08 r08Var = y08Var.j;
                        if (r08Var != null) {
                            r08Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 6:
                dl8 dl8Var = (dl8) obj;
                FrameLayout frameLayout = dl8Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) dl8Var.P.getLayoutParams()).topMargin = cn.m;
                }
                super.onMeasure(i, i2);
                break;
            case 13:
                z19 z19Var = (z19) obj;
                if (z19Var.L0) {
                    z19Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    z19Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                super.onMeasure(i, i2);
                n29 n29Var = (n29) ((j01) obj).d;
                xg4 xg4Var = n29Var.l2;
                if (xg4Var == null) {
                    View view = n29Var.v2;
                    if (view == null) {
                        f = 0.0f;
                        n29Var.k2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = n29Var.v2.getMeasuredHeight();
                    }
                } else {
                    top = xg4Var.getTop();
                    measuredHeight = n29Var.l2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                n29Var.k2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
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
                x2b x2bVar = (x2b) obj;
                bea beaVar = x2bVar.k1;
                int size3 = View.MeasureSpec.getSize(i2) - cn.m;
                getMeasuredWidth();
                int y = dg9.y(54.0f, sq6.g(), dg9.w(56.0f, cn.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = cn.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (beaVar.getPaddingTop() != i3) {
                    x2bVar.p1 = true;
                    beaVar.setPadding(0, i3, 0, cn.M(8.0f));
                    x2bVar.p1 = false;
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
                qca qcaVar = (qca) this.b;
                vn0.d(qcaVar.h, qcaVar.s);
                ViewGroup viewGroup = qcaVar.H;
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
                ((l7d) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                return !((x2b) obj).L && super.onTouchEvent(motionEvent);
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
                uo9 uo9Var = (uo9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(uo9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(uo9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, uo9Var.f1.getMeasuredWidth(), uo9Var.f1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((x2b) obj).p1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 29:
                if (!((iob) obj).Z1) {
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
                ((rua) obj).x0();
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
                vcb vcbVar = ((meb) obj).Y1;
                if (vcbVar != null && vcbVar.getVisibility() == 0) {
                    vcbVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if6(mnb mnbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = mnbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if6(sq8 sq8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = sq8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ if6(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
