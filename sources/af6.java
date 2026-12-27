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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class af6 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af6(k3b k3bVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = k3bVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = an.a;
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
        wf2 wf2Var;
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
                lw6 lw6Var = (lw6) obj;
                int i5 = ord.U6;
                int themedColor = lw6Var.getThemedColor(i5);
                int i6 = ord.X5;
                int themedColor2 = lw6Var.getThemedColor(i6);
                roe roeVar = lw6Var.c;
                int f3 = gr2.f(roeVar != null ? roeVar.o(lw6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = lw6Var.T;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), ord.k0(f3));
                }
                if (lw6Var.U != 0) {
                    canvas.drawRect(getWidth() - lw6Var.U, 0.0f, getWidth(), getHeight(), ord.k0(f3));
                }
                super.dispatchDraw(canvas);
                lw6Var.l0();
                bb5 bb5Var = lw6Var.Z;
                int themedColor3 = lw6Var.getThemedColor(i5);
                int themedColor4 = lw6Var.getThemedColor(i6);
                roe roeVar2 = lw6Var.c;
                bb5Var.a(gr2.f(roeVar2 != null ? roeVar2.o(lw6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                iw6 iw6Var = lw6Var.O;
                if (iw6Var != null) {
                    iw6Var.invalidate();
                    break;
                }
                break;
            case 18:
                ica icaVar = (ica) obj;
                if (icaVar.r <= 0.0f || icaVar.e == null) {
                    canvas2 = canvas;
                } else {
                    icaVar.f.reset();
                    float width = getWidth() / icaVar.c.getWidth();
                    icaVar.f.postScale(width, width);
                    icaVar.d.setLocalMatrix(icaVar.f);
                    icaVar.e.setAlpha((int) (icaVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), icaVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = icaVar.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (icaVar.r * 255.0f));
                    canvas2.save();
                    float f4 = icaVar.L;
                    float f5 = icaVar.K;
                    float f6 = icaVar.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + icaVar.M);
                    float V1 = an.V1(an.V1(Math.min(icaVar.N, icaVar.O), Math.max(icaVar.N, icaVar.O), 0.75f), 1.0f, icaVar.r);
                    canvas2.scale(V1, V1, ((icaVar.I.getBounds().width() / 2.0f) * icaVar.N) + (-icaVar.L) + icaVar.I.getBounds().left, ((icaVar.I.getBounds().height() / 2.0f) * icaVar.O) + (-icaVar.M) + icaVar.I.getBounds().top);
                    eo0 eo0Var = icaVar.J;
                    if (eo0Var != null) {
                        eo0Var.setAlpha((int) (icaVar.r * 255.0f));
                        icaVar.J.draw(canvas2);
                    }
                    icaVar.I.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 20:
                iga igaVar = (iga) obj;
                if (igaVar.s > 0.0f && igaVar.n != null) {
                    igaVar.r.reset();
                    float width2 = getWidth() / igaVar.f.getWidth();
                    igaVar.r.postScale(width2, width2);
                    igaVar.h.setLocalMatrix(igaVar.r);
                    igaVar.n.setAlpha((int) (igaVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), igaVar.n);
                }
                if (igaVar.b0 && (wf2Var = igaVar.S) != null) {
                    wf2Var.setVisibility(4);
                    igaVar.b0 = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 21:
                fia fiaVar = (fia) obj;
                ImageReceiver imageReceiver2 = fiaVar.b;
                Rect rect = fiaVar.e;
                pja pjaVar = fiaVar.T;
                zia ziaVar = fiaVar.a;
                if (fiaVar.n != null && fiaVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    fiaVar.r.setAlpha((int) (fiaVar.M * 255.0f));
                    canvas3.drawBitmap(fiaVar.n, 0.0f, 0.0f, fiaVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (ziaVar != null) {
                    Drawable drawable2 = ziaVar.H;
                    if (drawable2 != null) {
                        if (fiaVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(gr2.f(fiaVar.M, pjaVar.r1, pjaVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(pjaVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - fiaVar.M) * f));
                        RectF rectF = an.P;
                        rectF.set(rect);
                        float f7 = ziaVar.P;
                        float max = (f7 != 0.0f || ziaVar.U > 0.0f) ? (((1.0f - Math.max(ziaVar.U * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = an.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - fiaVar.M) * (1.0f - ziaVar.Q));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((ziaVar.R * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (fiaVar.M * an.M(45.0f)) + fiaVar.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = ziaVar.R;
                        if (i8 == 0) {
                            rect2.offset(an.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(an.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-an.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(an.M(f8 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - fiaVar.M) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (pjaVar.e0.getX() + pjaVar.s0.getX() + fiaVar.H), pjaVar.e0.getY() + ((int) pjaVar.s0.getY()) + fiaVar.I);
                        pjaVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (ziaVar.r && (imageReceiver = ziaVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - fiaVar.M);
                        ziaVar.f.i0(rect);
                        ziaVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(fiaVar.M);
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
                    for (mi4 mi4Var : ((y08) this.b).c0) {
                        mi4Var.a.e();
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
                for (mi4 mi4Var : ((y08) obj).c0) {
                    mi4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                f02 f02Var = (f02) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && f02Var.isShowing()) {
                    f02Var.dismiss();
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
                ((ica) obj).onBackPressed();
                return true;
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((iga) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                xz6 xz6Var = (xz6) obj;
                wz6 wz6Var = xz6Var.V;
                return (wz6Var == null || !wz6Var.t0()) ? super.dispatchTouchEvent(motionEvent) : xz6Var.V.K(motionEvent);
            case 5:
                y08 y08Var = (y08) obj;
                for (mi4 mi4Var : y08Var.c0) {
                    mi4Var.a.e();
                }
                y08Var.e0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                k3b k3bVar = (k3b) obj;
                if (motionEvent.getActionMasked() != 0 || (!k3bVar.h0 && motionEvent.getY() < k3bVar.e0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 27:
                if (((wib) obj).x0) {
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
                uo8 uo8Var = (uo8) obj;
                qo8 qo8Var = uo8Var.a;
                if (uo8Var.T == null || view != qo8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!uo8Var.U) {
                    return drawChild;
                }
                uo8Var.T.c(canvas, uo8Var.b, qo8Var.getMeasuredWidth(), qo8Var.getMeasuredHeight(), 1.0f, false);
                t17 t17Var = uo8Var.N;
                if (t17Var == null || t17Var.N <= 0) {
                    return drawChild;
                }
                qo8Var.e(canvas);
                return drawChild;
            case 25:
                k3b k3bVar = (k3b) obj;
                if (k3bVar.h0) {
                    yu7 yu7Var = k3bVar.H;
                    f = k3bVar.P.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -k3bVar.W, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + k3bVar.a0, k3bVar.e0));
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
                an.i3(((jx6) obj).u0, 500L);
                break;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((fia) obj).b;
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
                an.r(((jx6) obj).u0);
                break;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((fia) obj).b;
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
                nq8 nq8Var = (nq8) obj;
                Rect rect = nq8Var.J0;
                Rect rect2 = nq8Var.I0;
                Paint paint = nq8Var.K0;
                v5b v5bVar = nq8Var.A0;
                Bitmap bitmap = nq8Var.F0;
                if (nq8Var.E0 != null) {
                    canvas.save();
                    float e = nq8Var.z0.e(nq8Var.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, v5bVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, kl4.h(1.0f, e, e * 4.0f, 0.25f));
                    float e2 = nq8Var.D0.e(nq8Var.C0);
                    if (!nq8Var.C0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(nq8Var.B0);
                            float max = Math.max(v5bVar.a / bitmap.getWidth(), v5bVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (nq8Var.M0 != null) {
                                canvas.rotate(-nq8Var.getOrientation());
                                int contentWidth = nq8Var.getContentWidth();
                                int contentHeight = nq8Var.getContentHeight();
                                if (((nq8Var.getOrientation() + nq8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = nq8Var.getContentHeight();
                                    contentHeight = nq8Var.getContentWidth();
                                }
                                l17 l17Var = nq8Var.M0;
                                float f = l17Var.e;
                                float f2 = l17Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = nq8Var.M0.c;
                                canvas.scale(f5, f5);
                                l17 l17Var2 = nq8Var.M0;
                                canvas.translate(l17Var2.a * f3, l17Var2.b * f4);
                                canvas.rotate(nq8Var.M0.d + r4.k);
                                if (nq8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(nq8Var.getOrientation());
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
                p2b p2bVar = (p2b) obj;
                Drawable drawable = p2bVar.m1;
                drawable.setBounds(0, p2bVar.o1 - p2bVar.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 28:
                fnb fnbVar = (fnb) obj;
                ImageReceiver imageReceiver = fnbVar.C0;
                v5b v5bVar2 = fnbVar.A0;
                if (fnbVar.B0 != null) {
                    canvas.save();
                    float e3 = fnbVar.z0.e(fnbVar.y0);
                    canvas.scale(1.0f - (e3 * 2.0f), 1.0f, v5bVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, kl4.h(1.0f, e3, 4.0f * e3, 0.25f));
                    imageReceiver.h0(0.0f, 0.0f, (int) v5bVar2.a, (int) v5bVar2.b);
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
                accessibilityNodeInfo.setText(qo6.G(((no8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(qo6.G(((bq8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                p2b p2bVar = (p2b) obj;
                if (motionEvent.getAction() != 0 || p2bVar.o1 == 0 || motionEvent.getY() >= p2bVar.o1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                p2bVar.dismiss();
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
                xu6 xu6Var = (xu6) obj;
                for (h6b h6bVar : xu6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) h6bVar.getLayoutParams();
                    int M = an.M(16.0f) + getHeight();
                    if (!h6bVar.a() && xu6Var.c.getVisibility() == 0) {
                        M += an.M(230.0f);
                    }
                    h6bVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                lw6 lw6Var = (lw6) obj;
                lw6Var.t0();
                lw6Var.r0();
                lw6Var.n0();
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                ica icaVar = (ica) obj;
                af6 af6Var = icaVar.s;
                b6b b6bVar = icaVar.w;
                Drawable drawable = icaVar.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (icaVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = icaVar.L;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = icaVar.M;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (icaVar.P) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = an.M(8.0f);
                            ViewGroup viewGroup = icaVar.H;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(an.M(6.0f));
                                icaVar.y.setX(Math.min(b6bVar.getWidth() - icaVar.y.getWidth(), f4 - an.M(10.0f)) - b6bVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - an.M(6.0f));
                                f = 16.0f;
                                icaVar.y.setX(Math.max(an.M(8.0f), (an.M(4.0f) + f5) - icaVar.y.getMeasuredWidth()) - b6bVar.getX());
                                z2 = true;
                            }
                            float x = icaVar.y.getX();
                            icaVar.K = z2 ? ((x + icaVar.y.getWidth()) - an.M(6.0f)) - f5 : (x + an.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (icaVar.J != null ? an.M(21.0f) : 0);
                        float measuredHeight = icaVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = af6Var.getMeasuredHeight() - an.M(f);
                        ViewGroup viewGroup2 = icaVar.H;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - an.M(6.0f));
                            icaVar.y.setY(((f8 - an.M(4.0f)) - icaVar.y.getMeasuredHeight()) - b6bVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(an.M(6.0f));
                            icaVar.y.setY(Math.min((af6Var.getHeight() - icaVar.y.getMeasuredHeight()) - an.M(f), M3) - b6bVar.getY());
                        }
                        y66 y66Var = icaVar.x;
                        y66Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = y66Var.K;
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
                pga pgaVar = secretMediaViewer.e;
                pgaVar.layout(systemWindowInsetLeft, 0, pgaVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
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
                ((iga) obj).d();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                fia fiaVar = (fia) obj;
                Context context = fiaVar.getContext();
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
                    Bitmap bitmap = fiaVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || fiaVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        fiaVar.f();
                        break;
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((p2b) obj).A0();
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
                xu6 xu6Var = (xu6) obj;
                for (h6b h6bVar : xu6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) h6bVar.getLayoutParams();
                    int M = an.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!h6bVar.a() && xu6Var.c.getVisibility() == 0) {
                        M += an.M(230.0f);
                    }
                    h6bVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 5:
                y08 y08Var = (y08) obj;
                int R0 = y08Var.R0();
                int i4 = 0;
                while (true) {
                    u08[] u08VarArr = y08Var.b;
                    if (i4 >= u08VarArr.length) {
                        y08Var.m2();
                        o08 o08Var = y08Var.O;
                        if (o08Var != null && o08Var.getLayoutParams().height != an.M(8.0f) + R0) {
                            y08Var.O.getLayoutParams().height = an.M(8.0f) + R0;
                            y08Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        u08 u08Var = u08VarArr[i4];
                        int M2 = an.M(48.0f) + (i4 == 2 ? y08Var.U0() : y08Var.R0() - an.M(9.0f));
                        t08 t08Var = u08Var.h;
                        if (t08Var != null && t08Var.getPaddingTop() != M2) {
                            t08 t08Var2 = u08Var.h;
                            t08Var2.setPadding(0, M2, 0, t08Var2.getPaddingBottom());
                        }
                        n08 n08Var = u08Var.j;
                        if (n08Var != null) {
                            n08Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 6:
                yk8 yk8Var = (yk8) obj;
                FrameLayout frameLayout = yk8Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) yk8Var.P.getLayoutParams()).topMargin = an.m;
                }
                super.onMeasure(i, i2);
                break;
            case 13:
                w19 w19Var = (w19) obj;
                if (w19Var.L0) {
                    w19Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    w19Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                super.onMeasure(i, i2);
                j29 j29Var = (j29) ((zc) obj).d;
                qg4 qg4Var = j29Var.l2;
                if (qg4Var == null) {
                    View view = j29Var.v2;
                    if (view == null) {
                        f = 0.0f;
                        j29Var.k2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = j29Var.v2.getMeasuredHeight();
                    }
                } else {
                    top = qg4Var.getTop();
                    measuredHeight = j29Var.l2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                j29Var.k2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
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
                    if (an.y) {
                        int i5 = an.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += an.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = an.q.y;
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
                p2b p2bVar = (p2b) obj;
                tda tdaVar = p2bVar.k1;
                int size3 = View.MeasureSpec.getSize(i2) - an.m;
                getMeasuredWidth();
                int x = de9.x(54.0f, lq6.g(), de9.v(56.0f, an.M(56.0f), 1));
                int i7 = size3 / 5;
                if (x < i7 * 3) {
                    i3 = an.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (x < size3) {
                        i3 -= size3 - x;
                    }
                }
                if (tdaVar.getPaddingTop() != i3) {
                    p2bVar.p1 = true;
                    tdaVar.setPadding(0, i3, 0, an.M(8.0f));
                    p2bVar.p1 = false;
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
                ica icaVar = (ica) this.b;
                rn0.d(icaVar.h, icaVar.s);
                ViewGroup viewGroup = icaVar.H;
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
                ((sqe) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                return !((p2b) obj).L && super.onTouchEvent(motionEvent);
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
                oo9 oo9Var = (oo9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(oo9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(oo9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, oo9Var.f1.getMeasuredWidth(), oo9Var.f1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((p2b) obj).p1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 29:
                if (!((bob) obj).Z1) {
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
                ((jua) obj).x0();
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
                ocb ocbVar = ((geb) obj).Y1;
                if (ocbVar != null && ocbVar.getVisibility() == 0) {
                    ocbVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af6(fnb fnbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = fnbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af6(nq8 nq8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = nq8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ af6(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
