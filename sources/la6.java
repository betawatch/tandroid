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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class la6 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la6(e2b e2bVar, Context context) {
        super(context);
        this.a = (byte) 26;
        this.b = e2bVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 1:
                Typeface typeface = cm.a;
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
        bf2 bf2Var;
        ImageReceiver imageReceiver;
        float f;
        float f2;
        Canvas canvas3 = canvas;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.dispatchDraw(canvas);
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.G1;
                View view = launchActivity.I0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr = launchActivity.C1;
                    if (iArr == null) {
                        iArr = new int[2];
                        launchActivity.C1 = iArr;
                    }
                    launchActivity.I0.getLocationInWindow(iArr);
                    int[] iArr2 = launchActivity.C1;
                    int i = iArr2[0];
                    int i2 = iArr2[1];
                    getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.C1;
                    int i3 = i - iArr3[0];
                    int i4 = i2 - iArr3[1];
                    canvas3.save();
                    canvas3.translate(i3, i4);
                    launchActivity.I0.getBackground().draw(canvas3);
                    canvas3.restore();
                    break;
                }
                break;
            case 3:
                iv6 iv6Var = (iv6) obj;
                int i5 = j6c.U6;
                int themedColor = iv6Var.getThemedColor(i5);
                int i6 = j6c.X5;
                int themedColor2 = iv6Var.getThemedColor(i6);
                b3d b3dVar = iv6Var.c;
                int f3 = lq2.f(b3dVar != null ? b3dVar.q(iv6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = iv6Var.T;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), j6c.j0(f3));
                }
                if (iv6Var.U != 0) {
                    canvas.drawRect(getWidth() - iv6Var.U, 0.0f, getWidth(), getHeight(), j6c.j0(f3));
                }
                super.dispatchDraw(canvas);
                iv6Var.k0();
                y95 y95Var = iv6Var.Z;
                int themedColor3 = iv6Var.getThemedColor(i5);
                int themedColor4 = iv6Var.getThemedColor(i6);
                b3d b3dVar2 = iv6Var.c;
                y95Var.a(lq2.f(b3dVar2 != null ? b3dVar2.q(iv6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                fv6 fv6Var = iv6Var.O;
                if (fv6Var != null) {
                    fv6Var.invalidate();
                    break;
                }
                break;
            case 19:
                cba cbaVar = (cba) obj;
                if (cbaVar.r <= 0.0f || cbaVar.e == null) {
                    canvas2 = canvas;
                } else {
                    cbaVar.f.reset();
                    float width = getWidth() / cbaVar.c.getWidth();
                    cbaVar.f.postScale(width, width);
                    cbaVar.d.setLocalMatrix(cbaVar.f);
                    cbaVar.e.setAlpha((int) (cbaVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), cbaVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = cbaVar.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (cbaVar.r * 255.0f));
                    canvas2.save();
                    float f4 = cbaVar.L;
                    float f5 = cbaVar.K;
                    float f6 = cbaVar.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + cbaVar.M);
                    float U1 = cm.U1(cm.U1(Math.min(cbaVar.N, cbaVar.O), Math.max(cbaVar.N, cbaVar.O), 0.75f), 1.0f, cbaVar.r);
                    canvas2.scale(U1, U1, ((cbaVar.I.getBounds().width() / 2.0f) * cbaVar.N) + (-cbaVar.L) + cbaVar.I.getBounds().left, ((cbaVar.I.getBounds().height() / 2.0f) * cbaVar.O) + (-cbaVar.M) + cbaVar.I.getBounds().top);
                    hn0 hn0Var = cbaVar.J;
                    if (hn0Var != null) {
                        hn0Var.setAlpha((int) (cbaVar.r * 255.0f));
                        cbaVar.J.draw(canvas2);
                    }
                    cbaVar.I.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 21:
                zea zeaVar = (zea) obj;
                if (zeaVar.s > 0.0f && zeaVar.n != null) {
                    zeaVar.r.reset();
                    float width2 = getWidth() / zeaVar.f.getWidth();
                    zeaVar.r.postScale(width2, width2);
                    zeaVar.h.setLocalMatrix(zeaVar.r);
                    zeaVar.n.setAlpha((int) (zeaVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), zeaVar.n);
                }
                if (zeaVar.b0 && (bf2Var = zeaVar.S) != null) {
                    bf2Var.setVisibility(4);
                    zeaVar.b0 = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 22:
                xga xgaVar = (xga) obj;
                ImageReceiver imageReceiver2 = xgaVar.b;
                Rect rect = xgaVar.e;
                iia iiaVar = xgaVar.T;
                rha rhaVar = xgaVar.a;
                if (xgaVar.n != null && xgaVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    xgaVar.r.setAlpha((int) (xgaVar.M * 255.0f));
                    canvas3.drawBitmap(xgaVar.n, 0.0f, 0.0f, xgaVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (rhaVar != null) {
                    Drawable drawable2 = rhaVar.H;
                    if (drawable2 != null) {
                        if (xgaVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(lq2.f(xgaVar.M, iiaVar.r1, iiaVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(iiaVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - xgaVar.M) * f));
                        RectF rectF = cm.P;
                        rectF.set(rect);
                        float f7 = rhaVar.P;
                        float max = (f7 != 0.0f || rhaVar.U > 0.0f) ? (((1.0f - Math.max(rhaVar.U * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = cm.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - xgaVar.M) * (1.0f - rhaVar.Q));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((rhaVar.R * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (xgaVar.M * cm.M(45.0f)) + xgaVar.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = rhaVar.R;
                        if (i8 == 0) {
                            rect2.offset(cm.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(cm.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-cm.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(cm.M(f8 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - xgaVar.M) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (iiaVar.e0.getX() + iiaVar.s0.getX() + xgaVar.H), iiaVar.e0.getY() + ((int) iiaVar.s0.getY()) + xgaVar.I);
                        iiaVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (rhaVar.r && (imageReceiver = rhaVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - xgaVar.M);
                        rhaVar.f.i0(rect);
                        rhaVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(xgaVar.M);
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
            case 6:
                if (motionEvent.getActionMasked() == 8) {
                    for (ph4 ph4Var : ((pz7) this.b).c0) {
                        ph4Var.a.e();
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
            case 6:
                for (ph4 ph4Var : ((pz7) obj).c0) {
                    ph4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 23:
                oz1 oz1Var = (oz1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && oz1Var.isShowing()) {
                    oz1Var.dismiss();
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
            case 19:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((cba) obj).onBackPressed();
                return true;
            case 20:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 21:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((zea) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                uy6 uy6Var = (uy6) obj;
                ty6 ty6Var = uy6Var.V;
                return (ty6Var == null || !ty6Var.s0()) ? super.dispatchTouchEvent(motionEvent) : uy6Var.V.J(motionEvent);
            case 6:
                pz7 pz7Var = (pz7) obj;
                for (ph4 ph4Var : pz7Var.c0) {
                    ph4Var.a.e();
                }
                pz7Var.e0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 26:
                e2b e2bVar = (e2b) obj;
                if (motionEvent.getActionMasked() != 0 || (!e2bVar.h0 && motionEvent.getY() < e2bVar.e0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 28:
                if (((fhb) obj).x0) {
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
            case 9:
                mn8 mn8Var = (mn8) obj;
                in8 in8Var = mn8Var.a;
                if (mn8Var.T == null || view != in8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!mn8Var.U) {
                    return drawChild;
                }
                mn8Var.T.c(canvas, mn8Var.b, in8Var.getMeasuredWidth(), in8Var.getMeasuredHeight(), 1.0f, false);
                p07 p07Var = mn8Var.N;
                if (p07Var == null || p07Var.N <= 0) {
                    return drawChild;
                }
                in8Var.e(canvas);
                return drawChild;
            case 26:
                e2b e2bVar = (e2b) obj;
                if (e2bVar.h0) {
                    qt7 qt7Var = e2bVar.H;
                    f = e2bVar.P.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -e2bVar.W, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + e2bVar.a0, e2bVar.e0));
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
            case 4:
                super.onAttachedToWindow();
                cm.g3(((fw6) obj).u0, 500L);
                break;
            case 22:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((xga) obj).b;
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
            case 22:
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
            case 4:
                super.onDetachedFromWindow();
                cm.r(((fw6) obj).u0);
                break;
            case 22:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((xga) obj).b;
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
            case 0:
                super.onDraw(canvas);
                sr8 sr8Var = (sr8) obj;
                Paint paint = sr8Var.f1;
                pa8 pa8Var = sr8Var.Y0;
                paint.setAlpha((int) ((1.0f - sr8Var.h1) * pa8Var.getAlpha() * 102.0f));
                RectF rectF = cm.P;
                pa8Var.b(rectF);
                float translationY = pa8Var.getTranslationY() + sr8Var.G0.getTranslationY() + pa8Var.getTop() + r4.getTop();
                float f = rectF.left;
                bb8 bb8Var = sr8Var.Z0;
                rectF.set(cm.U1(f, bb8Var.getLeft(), sr8Var.h1), cm.U1(rectF.top + translationY, bb8Var.getTop() - bb8Var.getTranslationY(), sr8Var.h1), cm.U1(rectF.right, bb8Var.getRight(), sr8Var.h1), cm.U1(translationY + rectF.bottom, bb8Var.getBottom() - bb8Var.getTranslationY(), sr8Var.h1));
                float M = cm.M(cm.X1(sr8Var.h1, 32, 16));
                Paint paint2 = sr8Var.g1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * sr8Var.h1));
                canvas.drawRoundRect(rectF, M, M, paint2);
                paint2.setAlpha(alpha);
                canvas.drawRoundRect(rectF, M, M, paint);
                break;
            case 11:
                ep8 ep8Var = (ep8) obj;
                Rect rect = ep8Var.J0;
                Rect rect2 = ep8Var.I0;
                Paint paint3 = ep8Var.K0;
                g4b g4bVar = ep8Var.A0;
                Bitmap bitmap = ep8Var.F0;
                if (ep8Var.E0 != null) {
                    canvas.save();
                    float d = ep8Var.z0.d(ep8Var.y0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, g4bVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, nk4.h(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = ep8Var.D0.d(ep8Var.C0);
                    if (!ep8Var.C0) {
                        canvas.save();
                        paint3.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(ep8Var.B0);
                            float max = Math.max(g4bVar.a / bitmap.getWidth(), g4bVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (ep8Var.M0 != null) {
                                canvas.rotate(-ep8Var.getOrientation());
                                int contentWidth = ep8Var.getContentWidth();
                                int contentHeight = ep8Var.getContentHeight();
                                if (((ep8Var.getOrientation() + ep8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = ep8Var.getContentHeight();
                                    contentHeight = ep8Var.getContentWidth();
                                }
                                h07 h07Var = ep8Var.M0;
                                float f2 = h07Var.e;
                                float f3 = h07Var.f;
                                float f4 = contentWidth;
                                float f5 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f2) / 2.0f, ((-contentHeight) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                                float f6 = ep8Var.M0.c;
                                canvas.scale(f6, f6);
                                h07 h07Var2 = ep8Var.M0;
                                canvas.translate(h07Var2.a * f4, h07Var2.b * f5);
                                canvas.rotate(ep8Var.M0.d + r4.k);
                                if (ep8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(ep8Var.getOrientation());
                            }
                            canvas.translate((-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f);
                            rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            canvas.drawBitmap(bitmap, rect2, rect, paint3);
                        }
                        canvas.restore();
                    }
                    canvas.restore();
                    break;
                }
                break;
            case 25:
                j1b j1bVar = (j1b) obj;
                Drawable drawable = j1bVar.m1;
                drawable.setBounds(0, j1bVar.o1 - j1bVar.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 29:
                olb olbVar = (olb) obj;
                ImageReceiver imageReceiver = olbVar.C0;
                g4b g4bVar2 = olbVar.A0;
                if (olbVar.B0 != null) {
                    canvas.save();
                    float d3 = olbVar.z0.d(olbVar.y0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, g4bVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, nk4.h(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.h0(0.0f, 0.0f, (int) g4bVar2.a, (int) g4bVar2.b);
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
            case 8:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(on6.G(((fn8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            case 9:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
            case 10:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(on6.G(((so8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
            case 13:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 25:
                j1b j1bVar = (j1b) obj;
                if (motionEvent.getAction() != 0 || j1bVar.o1 == 0 || motionEvent.getY() >= j1bVar.o1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                j1bVar.dismiss();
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
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ut6 ut6Var = (ut6) obj;
                for (r4b r4bVar : ut6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r4bVar.getLayoutParams();
                    int M = cm.M(16.0f) + getHeight();
                    if (!r4bVar.a() && ut6Var.c.getVisibility() == 0) {
                        M += cm.M(230.0f);
                    }
                    r4bVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                iv6 iv6Var = (iv6) obj;
                iv6Var.s0();
                iv6Var.q0();
                iv6Var.m0();
                break;
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                cba cbaVar = (cba) obj;
                la6 la6Var = cbaVar.s;
                l4b l4bVar = cbaVar.w;
                Drawable drawable = cbaVar.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (cbaVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = cbaVar.L;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = cbaVar.M;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (cbaVar.P) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = cm.M(8.0f);
                            ViewGroup viewGroup = cbaVar.H;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(cm.M(6.0f));
                                cbaVar.y.setX(Math.min(l4bVar.getWidth() - cbaVar.y.getWidth(), f4 - cm.M(10.0f)) - l4bVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - cm.M(6.0f));
                                f = 16.0f;
                                cbaVar.y.setX(Math.max(cm.M(8.0f), (cm.M(4.0f) + f5) - cbaVar.y.getMeasuredWidth()) - l4bVar.getX());
                                z2 = true;
                            }
                            float x = cbaVar.y.getX();
                            cbaVar.K = z2 ? ((x + cbaVar.y.getWidth()) - cm.M(6.0f)) - f5 : (x + cm.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (cbaVar.J != null ? cm.M(21.0f) : 0);
                        float measuredHeight = cbaVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = la6Var.getMeasuredHeight() - cm.M(f);
                        ViewGroup viewGroup2 = cbaVar.H;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - cm.M(6.0f));
                            cbaVar.y.setY(((f8 - cm.M(4.0f)) - cbaVar.y.getMeasuredHeight()) - l4bVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(cm.M(6.0f));
                            cbaVar.y.setY(Math.min((la6Var.getHeight() - cbaVar.y.getMeasuredHeight()) - cm.M(f), M3) - l4bVar.getY());
                        }
                        y56 y56Var = cbaVar.x;
                        y56Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = y56Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        break;
                    }
                }
                break;
            case 20:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                int systemWindowInsetLeft = windowInsets != null ? windowInsets.getSystemWindowInsetLeft() : 0;
                gfa gfaVar = secretMediaViewer.e;
                gfaVar.layout(systemWindowInsetLeft, 0, gfaVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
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
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                ((zea) obj).d();
                break;
            case 22:
                super.onLayout(z, i, i2, i3, i4);
                xga xgaVar = (xga) obj;
                Context context = xgaVar.getContext();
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
                    Bitmap bitmap = xgaVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || xgaVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        xgaVar.f();
                        break;
                    }
                }
                break;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                ((j1b) obj).y0();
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
            case 2:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                ut6 ut6Var = (ut6) obj;
                for (r4b r4bVar : ut6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r4bVar.getLayoutParams();
                    int M = cm.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!r4bVar.a() && ut6Var.c.getVisibility() == 0) {
                        M += cm.M(230.0f);
                    }
                    r4bVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 6:
                pz7 pz7Var = (pz7) obj;
                int U0 = pz7Var.U0();
                int i4 = 0;
                while (true) {
                    lz7[] lz7VarArr = pz7Var.b;
                    if (i4 >= lz7VarArr.length) {
                        pz7Var.m2();
                        fz7 fz7Var = pz7Var.O;
                        if (fz7Var != null && fz7Var.getLayoutParams().height != cm.M(8.0f) + U0) {
                            pz7Var.O.getLayoutParams().height = cm.M(8.0f) + U0;
                            pz7Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        lz7 lz7Var = lz7VarArr[i4];
                        int M2 = cm.M(48.0f) + (i4 == 2 ? pz7Var.X0() : pz7Var.U0() - cm.M(9.0f));
                        kz7 kz7Var = lz7Var.g;
                        if (kz7Var != null && kz7Var.getPaddingTop() != M2) {
                            kz7 kz7Var2 = lz7Var.g;
                            kz7Var2.setPadding(0, M2, 0, kz7Var2.getPaddingBottom());
                        }
                        ez7 ez7Var = lz7Var.i;
                        if (ez7Var != null) {
                            ez7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 7:
                qj8 qj8Var = (qj8) obj;
                FrameLayout frameLayout = qj8Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) qj8Var.P.getLayoutParams()).topMargin = cm.m;
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                m09 m09Var = (m09) obj;
                if (m09Var.L0) {
                    m09Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    m09Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 15:
                super.onMeasure(i, i2);
                z09 z09Var = (z09) ((kz0) obj).d;
                tf4 tf4Var = z09Var.l2;
                if (tf4Var == null) {
                    View view = z09Var.v2;
                    if (view == null) {
                        f = 0.0f;
                        z09Var.k2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = z09Var.v2.getMeasuredHeight();
                    }
                } else {
                    top = tf4Var.getTop();
                    measuredHeight = z09Var.l2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                z09Var.k2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
            case 17:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.v7;
                ((ProfileActivity) obj).j4();
                break;
            case 20:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                if (windowInsets != null) {
                    if (cm.y) {
                        int i5 = cm.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += cm.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = cm.q.y;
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
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 25:
                j1b j1bVar = (j1b) obj;
                mca mcaVar = j1bVar.k1;
                int size3 = View.MeasureSpec.getSize(i2) - cm.m;
                getMeasuredWidth();
                int y = le9.y(54.0f, jp6.g(), le9.w(56.0f, cm.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = cm.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (mcaVar.getPaddingTop() != i3) {
                    j1bVar.p1 = true;
                    mcaVar.setPadding(0, i3, 0, cm.M(8.0f));
                    j1bVar.p1 = false;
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
            case 19:
                super.onSizeChanged(i, i2, i3, i4);
                cba cbaVar = (cba) this.b;
                um0.d(cbaVar.h, cbaVar.s);
                ViewGroup viewGroup = cbaVar.H;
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
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    sr8 sr8Var = (sr8) obj;
                    if (sr8Var.i1) {
                        sr8Var.v0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            case 13:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 16:
                ((c5d) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 25:
                return !((j1b) obj).L && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        switch (this.a) {
            case 13:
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
            case 18:
                bn9 bn9Var = (bn9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(bn9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bn9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, bn9Var.f1.getMeasuredWidth(), bn9Var.f1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 25:
                if (!((j1b) obj).p1) {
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
            case 17:
                super.setScaleX(f);
                RectF rectF = ProfileActivity.v7;
                ((ProfileActivity) obj).j4();
                break;
            case 24:
                super.setScaleX(f);
                ((ata) obj).w0();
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
            case 12:
                super.setTranslationY(f);
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) obj).H0();
                break;
            case 27:
                super.setTranslationY(f);
                yab yabVar = ((pcb) obj).Y1;
                if (yabVar != null && yabVar.getVisibility() == 0) {
                    yabVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la6(olb olbVar, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = olbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la6(ep8 ep8Var, Context context) {
        super(context);
        this.a = (byte) 11;
        this.b = ep8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la6(sr8 sr8Var, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = sr8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ la6(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
