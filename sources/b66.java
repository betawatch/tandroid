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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class b66 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b66(nqa nqaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = nqaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = pl.a;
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
        md2 md2Var;
        gr5 gr5Var;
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
                gn6 gn6Var = (gn6) obj;
                int i5 = wtb.a7;
                int themedColor = gn6Var.getThemedColor(i5);
                int i6 = wtb.d6;
                int themedColor2 = gn6Var.getThemedColor(i6);
                ioc iocVar = gn6Var.c;
                int f3 = mo2.f(iocVar != null ? iocVar.o(gn6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = gn6Var.Q;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), wtb.l0(f3));
                }
                if (gn6Var.R != 0) {
                    canvas.drawRect(getWidth() - gn6Var.R, 0.0f, getWidth(), getHeight(), wtb.l0(f3));
                }
                super.dispatchDraw(canvas);
                gn6Var.d0();
                z25 z25Var = gn6Var.W;
                int themedColor3 = gn6Var.getThemedColor(i5);
                int themedColor4 = gn6Var.getThemedColor(i6);
                ioc iocVar2 = gn6Var.c;
                z25Var.a(mo2.f(iocVar2 != null ? iocVar2.o(gn6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                dn6 dn6Var = gn6Var.L;
                if (dn6Var != null) {
                    dn6Var.invalidate();
                    break;
                }
                break;
            case 18:
                wz9 wz9Var = (wz9) obj;
                if (wz9Var.r <= 0.0f || wz9Var.e == null) {
                    canvas2 = canvas;
                } else {
                    wz9Var.f.reset();
                    float width = getWidth() / wz9Var.c.getWidth();
                    wz9Var.f.postScale(width, width);
                    wz9Var.d.setLocalMatrix(wz9Var.f);
                    wz9Var.e.setAlpha((int) (wz9Var.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), wz9Var.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = wz9Var.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (wz9Var.r * 255.0f));
                    canvas2.save();
                    float f4 = wz9Var.I;
                    float f5 = wz9Var.H;
                    float f6 = wz9Var.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + wz9Var.J);
                    float T1 = pl.T1(pl.T1(Math.min(wz9Var.K, wz9Var.L), Math.max(wz9Var.K, wz9Var.L), 0.75f), 1.0f, wz9Var.r);
                    canvas2.scale(T1, T1, ((wz9Var.F.getBounds().width() / 2.0f) * wz9Var.K) + (-wz9Var.I) + wz9Var.F.getBounds().left, ((wz9Var.F.getBounds().height() / 2.0f) * wz9Var.L) + (-wz9Var.J) + wz9Var.F.getBounds().top);
                    hm0 hm0Var = wz9Var.G;
                    if (hm0Var != null) {
                        hm0Var.setAlpha((int) (wz9Var.r * 255.0f));
                        wz9Var.G.draw(canvas2);
                    }
                    wz9Var.F.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 20:
                v3a v3aVar = (v3a) obj;
                if (v3aVar.s > 0.0f && v3aVar.n != null) {
                    v3aVar.r.reset();
                    float width2 = getWidth() / v3aVar.f.getWidth();
                    v3aVar.r.postScale(width2, width2);
                    v3aVar.h.setLocalMatrix(v3aVar.r);
                    v3aVar.n.setAlpha((int) (v3aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), v3aVar.n);
                }
                if (v3aVar.X && (md2Var = v3aVar.P) != null) {
                    md2Var.setVisibility(4);
                    v3aVar.X = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 21:
                n5a n5aVar = (n5a) obj;
                ImageReceiver imageReceiver2 = n5aVar.b;
                Rect rect = n5aVar.e;
                y6a y6aVar = n5aVar.Q;
                h6a h6aVar = n5aVar.a;
                if (n5aVar.n != null && n5aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    n5aVar.r.setAlpha((int) (n5aVar.J * 255.0f));
                    canvas3.drawBitmap(n5aVar.n, 0.0f, 0.0f, n5aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (h6aVar != null) {
                    Drawable drawable2 = h6aVar.F;
                    if (drawable2 != null) {
                        if (n5aVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(mo2.f(n5aVar.J, y6aVar.o1, y6aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(y6aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - n5aVar.J) * f));
                        RectF rectF = pl.P;
                        rectF.set(rect);
                        float f7 = h6aVar.O;
                        float max = (f7 != 0.0f || h6aVar.T > 0.0f) ? (((1.0f - Math.max(h6aVar.T * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = pl.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - n5aVar.J) * (1.0f - h6aVar.P));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((h6aVar.Q * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (n5aVar.J * pl.M(45.0f)) + n5aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = h6aVar.Q;
                        if (i8 == 0) {
                            rect2.offset(pl.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(pl.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-pl.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(pl.M(f8 * (-8.0f)), 0);
                        }
                        gr5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - n5aVar.J) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (y6aVar.b0.getX() + y6aVar.p0.getX() + n5aVar.E), y6aVar.b0.getY() + ((int) y6aVar.p0.getY()) + n5aVar.F);
                        y6aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        gr5Var = null;
                        if (h6aVar.s && (imageReceiver = h6aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - n5aVar.J);
                            h6aVar.h.j0(rect);
                            h6aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    gr5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(n5aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, gr5Var);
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
                    for (vc4 vc4Var : ((xq7) this.b).Z) {
                        vc4Var.a.e();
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
                for (vc4 vc4Var : ((xq7) obj).Z) {
                    vc4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                ly1 ly1Var = (ly1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && ly1Var.isShowing()) {
                    ly1Var.dismiss();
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
                ((wz9) obj).onBackPressed();
                return true;
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((v3a) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        pna[] pnaVarArr;
        pna pnaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                eq6 eq6Var = (eq6) obj;
                dq6 dq6Var = eq6Var.S;
                if (dq6Var != null && (pnaVar = (pnaVarArr = dq6Var.n0)[0]) != null && pnaVar.h.getFastScroll() != null && pnaVarArr[0].h.getFastScroll().n) {
                    return eq6Var.S.K(motionEvent);
                }
                dq6 dq6Var2 = eq6Var.S;
                if (dq6Var2 == null || !dq6Var2.B(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return true;
            case 5:
                xq7 xq7Var = (xq7) obj;
                for (vc4 vc4Var : xq7Var.Z) {
                    vc4Var.a.e();
                }
                xq7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                nqa nqaVar = (nqa) obj;
                if (motionEvent.getActionMasked() != 0 || (!nqaVar.e0 && motionEvent.getY() < nqaVar.b0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 27:
                if (((f5b) obj).u0) {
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
                dd8 dd8Var = (dd8) obj;
                zc8 zc8Var = dd8Var.a;
                if (dd8Var.O == null || view != zc8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!dd8Var.P) {
                    return drawChild;
                }
                dd8Var.O.c(canvas, dd8Var.b, zc8Var.getMeasuredWidth(), zc8Var.getMeasuredHeight(), 1.0f, false);
                ms6 ms6Var = dd8Var.I;
                if (ms6Var == null || ms6Var.N <= 0) {
                    return drawChild;
                }
                zc8Var.e(canvas);
                return drawChild;
            case 25:
                nqa nqaVar = (nqa) obj;
                if (nqaVar.e0) {
                    ml7 ml7Var = nqaVar.E;
                    f = nqaVar.M.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -nqaVar.T, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + nqaVar.U, nqaVar.b0));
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
                pl.f3(((do6) obj).r0, 500L);
                break;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((n5a) obj).b;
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
                pl.r(((do6) obj).r0);
                break;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((n5a) obj).b;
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
                we8 we8Var = (we8) obj;
                Rect rect = we8Var.G0;
                Rect rect2 = we8Var.F0;
                Paint paint = we8Var.H0;
                gsa gsaVar = we8Var.x0;
                Bitmap bitmap = we8Var.C0;
                if (we8Var.B0 != null) {
                    canvas.save();
                    float d = we8Var.w0.d(we8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, gsaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, en4.y(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = we8Var.A0.d(we8Var.z0);
                    if (!we8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(we8Var.y0);
                            float max = Math.max(gsaVar.a / bitmap.getWidth(), gsaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (we8Var.J0 != null) {
                                canvas.rotate(-we8Var.getOrientation());
                                int contentWidth = we8Var.getContentWidth();
                                int contentHeight = we8Var.getContentHeight();
                                if (((we8Var.getOrientation() + we8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = we8Var.getContentHeight();
                                    contentHeight = we8Var.getContentWidth();
                                }
                                es6 es6Var = we8Var.J0;
                                float f = es6Var.e;
                                float f2 = es6Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = we8Var.J0.c;
                                canvas.scale(f5, f5);
                                es6 es6Var2 = we8Var.J0;
                                canvas.translate(es6Var2.a * f3, es6Var2.b * f4);
                                canvas.rotate(we8Var.J0.d + r4.k);
                                if (we8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(we8Var.getOrientation());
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
                tpa tpaVar = (tpa) obj;
                Drawable drawable = tpaVar.j1;
                drawable.setBounds(0, tpaVar.l1 - tpaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 28:
                q9b q9bVar = (q9b) obj;
                ImageReceiver imageReceiver = q9bVar.z0;
                gsa gsaVar2 = q9bVar.x0;
                if (q9bVar.y0 != null) {
                    canvas.save();
                    float d3 = q9bVar.w0.d(q9bVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, gsaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, en4.y(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) gsaVar2.a, (int) gsaVar2.b);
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
                accessibilityNodeInfo.setText(qf6.G(((wc8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(qf6.G(((ke8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                tpa tpaVar = (tpa) obj;
                if (motionEvent.getAction() != 0 || tpaVar.l1 == 0 || motionEvent.getY() >= tpaVar.l1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                tpaVar.dismiss();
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
                tl6 tl6Var = (tl6) obj;
                for (vsa vsaVar : tl6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vsaVar.getLayoutParams();
                    int M = pl.M(16.0f) + getHeight();
                    if (!vsaVar.a() && tl6Var.c.getVisibility() == 0) {
                        M += pl.M(230.0f);
                    }
                    vsaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                gn6 gn6Var = (gn6) obj;
                gn6Var.l0();
                gn6Var.j0();
                gn6Var.f0();
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                wz9 wz9Var = (wz9) obj;
                b66 b66Var = wz9Var.s;
                psa psaVar = wz9Var.w;
                Drawable drawable = wz9Var.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (wz9Var.y != null) {
                        float f2 = bounds.left;
                        float f3 = wz9Var.I;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = wz9Var.J;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (wz9Var.M) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = pl.M(8.0f);
                            ViewGroup viewGroup = wz9Var.E;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(pl.M(6.0f));
                                wz9Var.y.setX(Math.min(psaVar.getWidth() - wz9Var.y.getWidth(), f4 - pl.M(10.0f)) - psaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - pl.M(6.0f));
                                f = 16.0f;
                                wz9Var.y.setX(Math.max(pl.M(8.0f), (pl.M(4.0f) + f5) - wz9Var.y.getMeasuredWidth()) - psaVar.getX());
                                z2 = true;
                            }
                            float x = wz9Var.y.getX();
                            wz9Var.H = z2 ? ((x + wz9Var.y.getWidth()) - pl.M(6.0f)) - f5 : (x + pl.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (wz9Var.G != null ? pl.M(21.0f) : 0);
                        float measuredHeight = wz9Var.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = b66Var.getMeasuredHeight() - pl.M(f);
                        ViewGroup viewGroup2 = wz9Var.E;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - pl.M(6.0f));
                            wz9Var.y.setY(((f8 - pl.M(4.0f)) - wz9Var.y.getMeasuredHeight()) - psaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(pl.M(6.0f));
                            wz9Var.y.setY(Math.min((b66Var.getHeight() - wz9Var.y.getMeasuredHeight()) - pl.M(f), M3) - psaVar.getY());
                        }
                        dy5 dy5Var = wz9Var.x;
                        dy5Var.M = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = dy5Var.I;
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
                fu fuVar = secretMediaViewer.e;
                fuVar.layout(systemWindowInsetLeft, 0, fuVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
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
                ((v3a) obj).d();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                n5a n5aVar = (n5a) obj;
                Context context = n5aVar.getContext();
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
                    Bitmap bitmap = n5aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || n5aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        n5aVar.f();
                        break;
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((tpa) obj).z0();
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
                tl6 tl6Var = (tl6) obj;
                for (vsa vsaVar : tl6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vsaVar.getLayoutParams();
                    int M = pl.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!vsaVar.a() && tl6Var.c.getVisibility() == 0) {
                        M += pl.M(230.0f);
                    }
                    vsaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 5:
                xq7 xq7Var = (xq7) obj;
                int x0 = xq7Var.x0();
                int i4 = 0;
                while (true) {
                    uq7[] uq7VarArr = xq7Var.b;
                    if (i4 >= uq7VarArr.length) {
                        xq7Var.x1();
                        nq7 nq7Var = xq7Var.L;
                        if (nq7Var != null && nq7Var.getLayoutParams().height != pl.M(8.0f) + x0) {
                            xq7Var.L.getLayoutParams().height = pl.M(8.0f) + x0;
                            xq7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        uq7 uq7Var = uq7VarArr[i4];
                        int M2 = pl.M(48.0f) + (i4 == 2 ? xq7Var.A0() : xq7Var.x0() - pl.M(9.0f));
                        tq7 tq7Var = uq7Var.g;
                        if (tq7Var != null && tq7Var.getPaddingTop() != M2) {
                            tq7 tq7Var2 = uq7Var.g;
                            tq7Var2.setPadding(0, M2, 0, tq7Var2.getPaddingBottom());
                        }
                        mq7 mq7Var = uq7Var.i;
                        if (mq7Var != null) {
                            mq7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 6:
                h98 h98Var = (h98) obj;
                FrameLayout frameLayout = h98Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) h98Var.M.getLayoutParams()).topMargin = pl.m;
                }
                super.onMeasure(i, i2);
                break;
            case 13:
                dq8 dq8Var = (dq8) obj;
                if (dq8Var.I0) {
                    dq8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    dq8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                super.onMeasure(i, i2);
                qq8 qq8Var = (qq8) ((my0) obj).d;
                jb4 jb4Var = qq8Var.i2;
                if (jb4Var == null) {
                    View view = qq8Var.s2;
                    if (view == null) {
                        f = 0.0f;
                        qq8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = qq8Var.s2.getMeasuredHeight();
                    }
                } else {
                    top = jb4Var.getTop();
                    measuredHeight = qq8Var.i2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                qq8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) obj).R3();
                break;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    if (pl.y) {
                        int i5 = pl.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += pl.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = pl.q.y;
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
                tpa tpaVar = (tpa) obj;
                s1a s1aVar = tpaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - pl.m;
                getMeasuredWidth();
                int x = ep9.x(54.0f, kh6.g(), ep9.v(56.0f, pl.M(56.0f), 1));
                int i7 = size3 / 5;
                if (x < i7 * 3) {
                    i3 = pl.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (x < size3) {
                        i3 -= size3 - x;
                    }
                }
                if (s1aVar.getPaddingTop() != i3) {
                    tpaVar.m1 = true;
                    s1aVar.setPadding(0, i3, 0, pl.M(8.0f));
                    tpaVar.m1 = false;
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
                wz9 wz9Var = (wz9) this.b;
                sl0.d(wz9Var.h, wz9Var.s);
                ViewGroup viewGroup = wz9Var.E;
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
                ((kqc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                return !((tpa) obj).I && super.onTouchEvent(motionEvent);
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
                mc9 mc9Var = (mc9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(mc9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(mc9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, mc9Var.c1.getMeasuredWidth(), mc9Var.c1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((tpa) obj).m1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 29:
                if (!((nab) obj).W1) {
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
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) obj).R3();
                break;
            case 23:
                super.setScaleX(f);
                ((gha) obj).p0();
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
                bza bzaVar = ((q0b) obj).V1;
                if (bzaVar != null && bzaVar.getVisibility() == 0) {
                    bzaVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b66(q9b q9bVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = q9bVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b66(we8 we8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = we8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b66(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
