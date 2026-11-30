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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f36 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f36(ina inaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = inaVar;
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
        ec2 ec2Var;
        ko5 ko5Var;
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
                kk6 kk6Var = (kk6) obj;
                int i5 = pqb.a7;
                int themedColor = kk6Var.getThemedColor(i5);
                int i6 = pqb.d6;
                int themedColor2 = kk6Var.getThemedColor(i6);
                ykc ykcVar = kk6Var.c;
                int f3 = en2.f(ykcVar != null ? ykcVar.p(kk6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = kk6Var.Q;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), pqb.l0(f3));
                }
                if (kk6Var.R != 0) {
                    canvas.drawRect(getWidth() - kk6Var.R, 0.0f, getWidth(), getHeight(), pqb.l0(f3));
                }
                super.dispatchDraw(canvas);
                kk6Var.b0();
                l05 l05Var = kk6Var.W;
                int themedColor3 = kk6Var.getThemedColor(i5);
                int themedColor4 = kk6Var.getThemedColor(i6);
                ykc ykcVar2 = kk6Var.c;
                l05Var.a(en2.f(ykcVar2 != null ? ykcVar2.p(kk6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                hk6 hk6Var = kk6Var.L;
                if (hk6Var != null) {
                    hk6Var.invalidate();
                    break;
                }
                break;
            case 18:
                ww9 ww9Var = (ww9) obj;
                if (ww9Var.r <= 0.0f || ww9Var.e == null) {
                    canvas2 = canvas;
                } else {
                    ww9Var.f.reset();
                    float width = getWidth() / ww9Var.c.getWidth();
                    ww9Var.f.postScale(width, width);
                    ww9Var.d.setLocalMatrix(ww9Var.f);
                    ww9Var.e.setAlpha((int) (ww9Var.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ww9Var.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = ww9Var.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (ww9Var.r * 255.0f));
                    canvas2.save();
                    float f4 = ww9Var.I;
                    float f5 = ww9Var.H;
                    float f6 = ww9Var.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + ww9Var.J);
                    float S1 = gl.S1(gl.S1(Math.min(ww9Var.K, ww9Var.L), Math.max(ww9Var.K, ww9Var.L), 0.75f), 1.0f, ww9Var.r);
                    canvas2.scale(S1, S1, ((ww9Var.F.getBounds().width() / 2.0f) * ww9Var.K) + (-ww9Var.I) + ww9Var.F.getBounds().left, ((ww9Var.F.getBounds().height() / 2.0f) * ww9Var.L) + (-ww9Var.J) + ww9Var.F.getBounds().top);
                    jl0 jl0Var = ww9Var.G;
                    if (jl0Var != null) {
                        jl0Var.setAlpha((int) (ww9Var.r * 255.0f));
                        ww9Var.G.draw(canvas2);
                    }
                    ww9Var.F.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 20:
                v0a v0aVar = (v0a) obj;
                if (v0aVar.s > 0.0f && v0aVar.n != null) {
                    v0aVar.r.reset();
                    float width2 = getWidth() / v0aVar.f.getWidth();
                    v0aVar.r.postScale(width2, width2);
                    v0aVar.h.setLocalMatrix(v0aVar.r);
                    v0aVar.n.setAlpha((int) (v0aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), v0aVar.n);
                }
                if (v0aVar.X && (ec2Var = v0aVar.P) != null) {
                    ec2Var.setVisibility(4);
                    v0aVar.X = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 21:
                n2a n2aVar = (n2a) obj;
                ImageReceiver imageReceiver2 = n2aVar.b;
                Rect rect = n2aVar.e;
                y3a y3aVar = n2aVar.Q;
                h3a h3aVar = n2aVar.a;
                if (n2aVar.n != null && n2aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    n2aVar.r.setAlpha((int) (n2aVar.J * 255.0f));
                    canvas3.drawBitmap(n2aVar.n, 0.0f, 0.0f, n2aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (h3aVar != null) {
                    Drawable drawable2 = h3aVar.F;
                    if (drawable2 != null) {
                        if (n2aVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(en2.f(n2aVar.J, y3aVar.o1, y3aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(y3aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - n2aVar.J) * f));
                        RectF rectF = gl.P;
                        rectF.set(rect);
                        float f7 = h3aVar.O;
                        float max = (f7 != 0.0f || h3aVar.T > 0.0f) ? (((1.0f - Math.max(h3aVar.T * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = gl.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - n2aVar.J) * (1.0f - h3aVar.P));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((h3aVar.Q * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (n2aVar.J * gl.M(45.0f)) + n2aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = h3aVar.Q;
                        if (i8 == 0) {
                            rect2.offset(gl.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(gl.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-gl.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(gl.M(f8 * (-8.0f)), 0);
                        }
                        ko5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - n2aVar.J) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (y3aVar.b0.getX() + y3aVar.p0.getX() + n2aVar.E), y3aVar.b0.getY() + ((int) y3aVar.p0.getY()) + n2aVar.F);
                        y3aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        ko5Var = null;
                        if (h3aVar.s && (imageReceiver = h3aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - n2aVar.J);
                            h3aVar.h.j0(rect);
                            h3aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    ko5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(n2aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, ko5Var);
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
                    for (za4 za4Var : ((zn7) this.b).Y) {
                        za4Var.a.e();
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
                for (za4 za4Var : ((zn7) obj).Y) {
                    za4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                lx1 lx1Var = (lx1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && lx1Var.isShowing()) {
                    lx1Var.dismiss();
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
                ((ww9) obj).onBackPressed();
                return true;
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((v0a) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        nka[] nkaVarArr;
        nka nkaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                jn6 jn6Var = (jn6) obj;
                in6 in6Var = jn6Var.S;
                if (in6Var != null && (nkaVar = (nkaVarArr = in6Var.n0)[0]) != null && nkaVar.h.getFastScroll() != null && nkaVarArr[0].h.getFastScroll().n) {
                    return jn6Var.S.I(motionEvent);
                }
                in6 in6Var2 = jn6Var.S;
                if (in6Var2 == null || !in6Var2.A(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return true;
            case 5:
                zn7 zn7Var = (zn7) obj;
                for (za4 za4Var : zn7Var.Y) {
                    za4Var.a.e();
                }
                zn7Var.a0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                ina inaVar = (ina) obj;
                if (motionEvent.getActionMasked() != 0 || (!inaVar.e0 && motionEvent.getY() < inaVar.b0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 27:
                if (((b2b) obj).u0) {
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
                ba8 ba8Var = (ba8) obj;
                x98 x98Var = ba8Var.a;
                if (ba8Var.O == null || view != x98Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!ba8Var.P) {
                    return drawChild;
                }
                ba8Var.O.c(canvas, ba8Var.b, x98Var.getMeasuredWidth(), x98Var.getMeasuredHeight(), 1.0f, false);
                rp6 rp6Var = ba8Var.I;
                if (rp6Var == null || rp6Var.N <= 0) {
                    return drawChild;
                }
                x98Var.e(canvas);
                return drawChild;
            case 25:
                ina inaVar = (ina) obj;
                if (inaVar.e0) {
                    o99 o99Var = inaVar.E;
                    f = inaVar.M.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -inaVar.T, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + inaVar.U, inaVar.b0));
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
                gl.e3(((hl6) obj).r0, 500L);
                break;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((n2a) obj).b;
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
                gl.r(((hl6) obj).r0);
                break;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((n2a) obj).b;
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
                vb8 vb8Var = (vb8) obj;
                Rect rect = vb8Var.G0;
                Rect rect2 = vb8Var.F0;
                Paint paint = vb8Var.H0;
                cpa cpaVar = vb8Var.x0;
                Bitmap bitmap = vb8Var.C0;
                if (vb8Var.B0 != null) {
                    canvas.save();
                    float d = vb8Var.w0.d(vb8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, cpaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, me4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = vb8Var.A0.d(vb8Var.z0);
                    if (!vb8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(vb8Var.y0);
                            float max = Math.max(cpaVar.a / bitmap.getWidth(), cpaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (vb8Var.J0 != null) {
                                canvas.rotate(-vb8Var.getOrientation());
                                int contentWidth = vb8Var.getContentWidth();
                                int contentHeight = vb8Var.getContentHeight();
                                if (((vb8Var.getOrientation() + vb8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = vb8Var.getContentHeight();
                                    contentHeight = vb8Var.getContentWidth();
                                }
                                jp6 jp6Var = vb8Var.J0;
                                float f = jp6Var.e;
                                float f2 = jp6Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = vb8Var.J0.c;
                                canvas.scale(f5, f5);
                                jp6 jp6Var2 = vb8Var.J0;
                                canvas.translate(jp6Var2.a * f3, jp6Var2.b * f4);
                                canvas.rotate(vb8Var.J0.d + r4.k);
                                if (vb8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(vb8Var.getOrientation());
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
                pma pmaVar = (pma) obj;
                Drawable drawable = pmaVar.n1;
                drawable.setBounds(0, pmaVar.p1 - pmaVar.t0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 28:
                l6b l6bVar = (l6b) obj;
                ImageReceiver imageReceiver = l6bVar.z0;
                cpa cpaVar2 = l6bVar.x0;
                if (l6bVar.y0 != null) {
                    canvas.save();
                    float d3 = l6bVar.w0.d(l6bVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, cpaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, me4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) cpaVar2.a, (int) cpaVar2.b);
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
                accessibilityNodeInfo.setText(sc6.G(((u98) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(sc6.G(((jb8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                pma pmaVar = (pma) obj;
                if (motionEvent.getAction() != 0 || pmaVar.p1 == 0 || motionEvent.getY() >= pmaVar.p1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                pmaVar.dismiss();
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
                vi6 vi6Var = (vi6) obj;
                for (ppa ppaVar : vi6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ppaVar.getLayoutParams();
                    int M = gl.M(16.0f) + getHeight();
                    if (!ppaVar.a() && vi6Var.c.getVisibility() == 0) {
                        M += gl.M(230.0f);
                    }
                    ppaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                kk6 kk6Var = (kk6) obj;
                kk6Var.j0();
                kk6Var.h0();
                kk6Var.d0();
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                ww9 ww9Var = (ww9) obj;
                f36 f36Var = ww9Var.s;
                jpa jpaVar = ww9Var.w;
                Drawable drawable = ww9Var.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (ww9Var.y != null) {
                        float f2 = bounds.left;
                        float f3 = ww9Var.I;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = ww9Var.J;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (ww9Var.M) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = gl.M(8.0f);
                            ViewGroup viewGroup = ww9Var.E;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(gl.M(6.0f));
                                ww9Var.y.setX(Math.min(jpaVar.getWidth() - ww9Var.y.getWidth(), f4 - gl.M(10.0f)) - jpaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - gl.M(6.0f));
                                f = 16.0f;
                                ww9Var.y.setX(Math.max(gl.M(8.0f), (gl.M(4.0f) + f5) - ww9Var.y.getMeasuredWidth()) - jpaVar.getX());
                                z2 = true;
                            }
                            float x = ww9Var.y.getX();
                            ww9Var.H = z2 ? ((x + ww9Var.y.getWidth()) - gl.M(6.0f)) - f5 : (x + gl.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (ww9Var.G != null ? gl.M(21.0f) : 0);
                        float measuredHeight = ww9Var.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = f36Var.getMeasuredHeight() - gl.M(f);
                        ViewGroup viewGroup2 = ww9Var.E;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - gl.M(6.0f));
                            ww9Var.y.setY(((f8 - gl.M(4.0f)) - ww9Var.y.getMeasuredHeight()) - jpaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(gl.M(6.0f));
                            ww9Var.y.setY(Math.min((f36Var.getHeight() - ww9Var.y.getMeasuredHeight()) - gl.M(f), M3) - jpaVar.getY());
                        }
                        gv5 gv5Var = ww9Var.x;
                        gv5Var.M = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = gv5Var.I;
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
                st stVar = secretMediaViewer.e;
                stVar.layout(systemWindowInsetLeft, 0, stVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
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
                ((v0a) obj).d();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                n2a n2aVar = (n2a) obj;
                Context context = n2aVar.getContext();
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
                    Bitmap bitmap = n2aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || n2aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        n2aVar.f();
                        break;
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((pma) obj).F0();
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
                vi6 vi6Var = (vi6) obj;
                for (ppa ppaVar : vi6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ppaVar.getLayoutParams();
                    int M = gl.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!ppaVar.a() && vi6Var.c.getVisibility() == 0) {
                        M += gl.M(230.0f);
                    }
                    ppaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 5:
                zn7 zn7Var = (zn7) obj;
                int p0 = zn7Var.p0();
                int i4 = 0;
                while (true) {
                    wn7[] wn7VarArr = zn7Var.b;
                    if (i4 >= wn7VarArr.length) {
                        zn7Var.T0();
                        qn7 qn7Var = zn7Var.K;
                        if (qn7Var != null && qn7Var.getLayoutParams().height != gl.M(8.0f) + p0) {
                            zn7Var.K.getLayoutParams().height = gl.M(8.0f) + p0;
                            zn7Var.K.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        wn7 wn7Var = wn7VarArr[i4];
                        int M2 = gl.M(48.0f) + (i4 == 2 ? zn7Var.r0() : zn7Var.p0() - gl.M(9.0f));
                        vn7 vn7Var = wn7Var.f;
                        if (vn7Var != null && vn7Var.getPaddingTop() != M2) {
                            vn7 vn7Var2 = wn7Var.f;
                            vn7Var2.setPadding(0, M2, 0, vn7Var2.getPaddingBottom());
                        }
                        sa4 sa4Var = wn7Var.h;
                        if (sa4Var != null) {
                            sa4Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 6:
                g68 g68Var = (g68) obj;
                FrameLayout frameLayout = g68Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) g68Var.M.getLayoutParams()).topMargin = gl.m;
                }
                super.onMeasure(i, i2);
                break;
            case 13:
                an8 an8Var = (an8) obj;
                if (an8Var.K0) {
                    an8Var.t1 = View.MeasureSpec.getSize(i);
                } else {
                    an8Var.t1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                super.onMeasure(i, i2);
                on8 on8Var = (on8) ((ox0) obj).d;
                r94 r94Var = on8Var.m2;
                if (r94Var == null) {
                    View view = on8Var.w2;
                    if (view == null) {
                        f = 0.0f;
                        on8Var.l2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = on8Var.w2.getMeasuredHeight();
                    }
                } else {
                    top = r94Var.getTop();
                    measuredHeight = on8Var.m2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                on8Var.l2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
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
                pma pmaVar = (pma) obj;
                ry9 ry9Var = pmaVar.l1;
                int size3 = View.MeasureSpec.getSize(i2) - gl.m;
                getMeasuredWidth();
                int y = ck9.y(54.0f, me6.g(), ck9.w(56.0f, gl.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = gl.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (ry9Var.getPaddingTop() != i3) {
                    pmaVar.q1 = true;
                    ry9Var.setPadding(0, i3, 0, gl.M(8.0f));
                    pmaVar.q1 = false;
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
                ww9 ww9Var = (ww9) this.b;
                uk0.c(ww9Var.h, ww9Var.s);
                ViewGroup viewGroup = ww9Var.E;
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
                ((ymc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                return !((pma) obj).J && super.onTouchEvent(motionEvent);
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
                l99 l99Var = (l99) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(l99Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(l99Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, l99Var.c1.getMeasuredWidth(), l99Var.c1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((pma) obj).q1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 29:
                if (!((i7b) obj).a2) {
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
                ((gea) obj).n0();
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
                Drawable[] drawableArr = PhotoViewer.d9;
                ((PhotoViewer) obj).H0();
                break;
            case 26:
                super.setTranslationY(f);
                vva vvaVar = ((kxa) obj).Z1;
                if (vvaVar != null && vvaVar.getVisibility() == 0) {
                    vvaVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f36(l6b l6bVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = l6bVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f36(vb8 vb8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = vb8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f36(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
