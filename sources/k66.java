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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k66 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k66(tra traVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = traVar;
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
        ld2 ld2Var;
        nr5 nr5Var;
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
                qn6 qn6Var = (qn6) obj;
                int i5 = lvb.a7;
                int themedColor = qn6Var.getThemedColor(i5);
                int i6 = lvb.d6;
                int themedColor2 = qn6Var.getThemedColor(i6);
                xpc xpcVar = qn6Var.c;
                int f3 = mo2.f(xpcVar != null ? xpcVar.p(qn6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = qn6Var.Q;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), lvb.l0(f3));
                }
                if (qn6Var.R != 0) {
                    canvas.drawRect(getWidth() - qn6Var.R, 0.0f, getWidth(), getHeight(), lvb.l0(f3));
                }
                super.dispatchDraw(canvas);
                qn6Var.d0();
                h35 h35Var = qn6Var.W;
                int themedColor3 = qn6Var.getThemedColor(i5);
                int themedColor4 = qn6Var.getThemedColor(i6);
                xpc xpcVar2 = qn6Var.c;
                h35Var.a(mo2.f(xpcVar2 != null ? xpcVar2.p(qn6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                nn6 nn6Var = qn6Var.L;
                if (nn6Var != null) {
                    nn6Var.invalidate();
                    break;
                }
                break;
            case 18:
                d1a d1aVar = (d1a) obj;
                if (d1aVar.r <= 0.0f || d1aVar.e == null) {
                    canvas2 = canvas;
                } else {
                    d1aVar.f.reset();
                    float width = getWidth() / d1aVar.c.getWidth();
                    d1aVar.f.postScale(width, width);
                    d1aVar.d.setLocalMatrix(d1aVar.f);
                    d1aVar.e.setAlpha((int) (d1aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), d1aVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = d1aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (d1aVar.r * 255.0f));
                    canvas2.save();
                    float f4 = d1aVar.I;
                    float f5 = d1aVar.H;
                    float f6 = d1aVar.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + d1aVar.J);
                    float T1 = pl.T1(pl.T1(Math.min(d1aVar.K, d1aVar.L), Math.max(d1aVar.K, d1aVar.L), 0.75f), 1.0f, d1aVar.r);
                    canvas2.scale(T1, T1, ((d1aVar.F.getBounds().width() / 2.0f) * d1aVar.K) + (-d1aVar.I) + d1aVar.F.getBounds().left, ((d1aVar.F.getBounds().height() / 2.0f) * d1aVar.L) + (-d1aVar.J) + d1aVar.F.getBounds().top);
                    hm0 hm0Var = d1aVar.G;
                    if (hm0Var != null) {
                        hm0Var.setAlpha((int) (d1aVar.r * 255.0f));
                        d1aVar.G.draw(canvas2);
                    }
                    d1aVar.F.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 20:
                d5a d5aVar = (d5a) obj;
                if (d5aVar.s > 0.0f && d5aVar.n != null) {
                    d5aVar.r.reset();
                    float width2 = getWidth() / d5aVar.f.getWidth();
                    d5aVar.r.postScale(width2, width2);
                    d5aVar.h.setLocalMatrix(d5aVar.r);
                    d5aVar.n.setAlpha((int) (d5aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), d5aVar.n);
                }
                if (d5aVar.X && (ld2Var = d5aVar.P) != null) {
                    ld2Var.setVisibility(4);
                    d5aVar.X = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 21:
                v6a v6aVar = (v6a) obj;
                ImageReceiver imageReceiver2 = v6aVar.b;
                Rect rect = v6aVar.e;
                g8a g8aVar = v6aVar.Q;
                p7a p7aVar = v6aVar.a;
                if (v6aVar.n != null && v6aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    v6aVar.r.setAlpha((int) (v6aVar.J * 255.0f));
                    canvas3.drawBitmap(v6aVar.n, 0.0f, 0.0f, v6aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (p7aVar != null) {
                    Drawable drawable2 = p7aVar.F;
                    if (drawable2 != null) {
                        if (v6aVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(mo2.f(v6aVar.J, g8aVar.o1, g8aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(g8aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - v6aVar.J) * f));
                        RectF rectF = pl.P;
                        rectF.set(rect);
                        float f7 = p7aVar.O;
                        float max = (f7 != 0.0f || p7aVar.T > 0.0f) ? (((1.0f - Math.max(p7aVar.T * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = pl.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - v6aVar.J) * (1.0f - p7aVar.P));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((p7aVar.Q * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (v6aVar.J * pl.M(45.0f)) + v6aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = p7aVar.Q;
                        if (i8 == 0) {
                            rect2.offset(pl.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(pl.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-pl.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(pl.M(f8 * (-8.0f)), 0);
                        }
                        nr5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - v6aVar.J) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (g8aVar.b0.getX() + g8aVar.p0.getX() + v6aVar.E), g8aVar.b0.getY() + ((int) g8aVar.p0.getY()) + v6aVar.F);
                        g8aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        nr5Var = null;
                        if (p7aVar.s && (imageReceiver = p7aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - v6aVar.J);
                            p7aVar.h.j0(rect);
                            p7aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    nr5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(v6aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, nr5Var);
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
                    for (fd4 fd4Var : ((lr7) this.b).Z) {
                        fd4Var.a.e();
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
                for (fd4 fd4Var : ((lr7) obj).Z) {
                    fd4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                ky1 ky1Var = (ky1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && ky1Var.isShowing()) {
                    ky1Var.dismiss();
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
                ((d1a) obj).onBackPressed();
                return true;
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((d5a) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xoa[] xoaVarArr;
        xoa xoaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                pq6 pq6Var = (pq6) obj;
                oq6 oq6Var = pq6Var.S;
                if (oq6Var != null && (xoaVar = (xoaVarArr = oq6Var.n0)[0]) != null && xoaVar.h.getFastScroll() != null && xoaVarArr[0].h.getFastScroll().n) {
                    return pq6Var.S.K(motionEvent);
                }
                oq6 oq6Var2 = pq6Var.S;
                if (oq6Var2 == null || !oq6Var2.B(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return true;
            case 5:
                lr7 lr7Var = (lr7) obj;
                for (fd4 fd4Var : lr7Var.Z) {
                    fd4Var.a.e();
                }
                lr7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                tra traVar = (tra) obj;
                if (motionEvent.getActionMasked() != 0 || (!traVar.e0 && motionEvent.getY() < traVar.b0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 27:
                if (((t6b) obj).u0) {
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
                le8 le8Var = (le8) obj;
                he8 he8Var = le8Var.a;
                if (le8Var.O == null || view != he8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!le8Var.P) {
                    return drawChild;
                }
                le8Var.O.c(canvas, le8Var.b, he8Var.getMeasuredWidth(), he8Var.getMeasuredHeight(), 1.0f, false);
                ws6 ws6Var = le8Var.I;
                if (ws6Var == null || ws6Var.N <= 0) {
                    return drawChild;
                }
                he8Var.e(canvas);
                return drawChild;
            case 25:
                tra traVar = (tra) obj;
                if (traVar.e0) {
                    xl7 xl7Var = traVar.E;
                    f = traVar.M.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -traVar.T, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + traVar.U, traVar.b0));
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
                pl.f3(((no6) obj).r0, 500L);
                break;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((v6a) obj).b;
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
                pl.r(((no6) obj).r0);
                break;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((v6a) obj).b;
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
                eg8 eg8Var = (eg8) obj;
                Rect rect = eg8Var.G0;
                Rect rect2 = eg8Var.F0;
                Paint paint = eg8Var.H0;
                sta staVar = eg8Var.x0;
                Bitmap bitmap = eg8Var.C0;
                if (eg8Var.B0 != null) {
                    canvas.save();
                    float d = eg8Var.w0.d(eg8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, staVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, tg4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = eg8Var.A0.d(eg8Var.z0);
                    if (!eg8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(eg8Var.y0);
                            float max = Math.max(staVar.a / bitmap.getWidth(), staVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (eg8Var.J0 != null) {
                                canvas.rotate(-eg8Var.getOrientation());
                                int contentWidth = eg8Var.getContentWidth();
                                int contentHeight = eg8Var.getContentHeight();
                                if (((eg8Var.getOrientation() + eg8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = eg8Var.getContentHeight();
                                    contentHeight = eg8Var.getContentWidth();
                                }
                                os6 os6Var = eg8Var.J0;
                                float f = os6Var.e;
                                float f2 = os6Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = eg8Var.J0.c;
                                canvas.scale(f5, f5);
                                os6 os6Var2 = eg8Var.J0;
                                canvas.translate(os6Var2.a * f3, os6Var2.b * f4);
                                canvas.rotate(eg8Var.J0.d + r4.k);
                                if (eg8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(eg8Var.getOrientation());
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
                ara araVar = (ara) obj;
                Drawable drawable = araVar.j1;
                drawable.setBounds(0, araVar.l1 - araVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 28:
                dbb dbbVar = (dbb) obj;
                ImageReceiver imageReceiver = dbbVar.z0;
                sta staVar2 = dbbVar.x0;
                if (dbbVar.y0 != null) {
                    canvas.save();
                    float d3 = dbbVar.w0.d(dbbVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, staVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, tg4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) staVar2.a, (int) staVar2.b);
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
                accessibilityNodeInfo.setText(ag6.G(((ee8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(ag6.G(((sf8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                ara araVar = (ara) obj;
                if (motionEvent.getAction() != 0 || araVar.l1 == 0 || motionEvent.getY() >= araVar.l1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                araVar.dismiss();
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
                dm6 dm6Var = (dm6) obj;
                for (hua huaVar : dm6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) huaVar.getLayoutParams();
                    int M = pl.M(16.0f) + getHeight();
                    if (!huaVar.a() && dm6Var.c.getVisibility() == 0) {
                        M += pl.M(230.0f);
                    }
                    huaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                qn6 qn6Var = (qn6) obj;
                qn6Var.l0();
                qn6Var.j0();
                qn6Var.f0();
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                d1a d1aVar = (d1a) obj;
                k66 k66Var = d1aVar.s;
                bua buaVar = d1aVar.w;
                Drawable drawable = d1aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (d1aVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = d1aVar.I;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = d1aVar.J;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (d1aVar.M) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = pl.M(8.0f);
                            ViewGroup viewGroup = d1aVar.E;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(pl.M(6.0f));
                                d1aVar.y.setX(Math.min(buaVar.getWidth() - d1aVar.y.getWidth(), f4 - pl.M(10.0f)) - buaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - pl.M(6.0f));
                                f = 16.0f;
                                d1aVar.y.setX(Math.max(pl.M(8.0f), (pl.M(4.0f) + f5) - d1aVar.y.getMeasuredWidth()) - buaVar.getX());
                                z2 = true;
                            }
                            float x = d1aVar.y.getX();
                            d1aVar.H = z2 ? ((x + d1aVar.y.getWidth()) - pl.M(6.0f)) - f5 : (x + pl.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (d1aVar.G != null ? pl.M(21.0f) : 0);
                        float measuredHeight = d1aVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = k66Var.getMeasuredHeight() - pl.M(f);
                        ViewGroup viewGroup2 = d1aVar.E;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - pl.M(6.0f));
                            d1aVar.y.setY(((f8 - pl.M(4.0f)) - d1aVar.y.getMeasuredHeight()) - buaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(pl.M(6.0f));
                            d1aVar.y.setY(Math.min((k66Var.getHeight() - d1aVar.y.getMeasuredHeight()) - pl.M(f), M3) - buaVar.getY());
                        }
                        ny5 ny5Var = d1aVar.x;
                        ny5Var.N = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ny5Var.J;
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
                ((d5a) obj).d();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                v6a v6aVar = (v6a) obj;
                Context context = v6aVar.getContext();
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
                    Bitmap bitmap = v6aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || v6aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        v6aVar.f();
                        break;
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((ara) obj).z0();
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
                dm6 dm6Var = (dm6) obj;
                for (hua huaVar : dm6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) huaVar.getLayoutParams();
                    int M = pl.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!huaVar.a() && dm6Var.c.getVisibility() == 0) {
                        M += pl.M(230.0f);
                    }
                    huaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 5:
                lr7 lr7Var = (lr7) obj;
                int J0 = lr7Var.J0();
                int i4 = 0;
                while (true) {
                    hr7[] hr7VarArr = lr7Var.b;
                    if (i4 >= hr7VarArr.length) {
                        lr7Var.Z1();
                        ar7 ar7Var = lr7Var.L;
                        if (ar7Var != null && ar7Var.getLayoutParams().height != pl.M(8.0f) + J0) {
                            lr7Var.L.getLayoutParams().height = pl.M(8.0f) + J0;
                            lr7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        hr7 hr7Var = hr7VarArr[i4];
                        int M2 = pl.M(48.0f) + (i4 == 2 ? lr7Var.M0() : lr7Var.J0() - pl.M(9.0f));
                        gr7 gr7Var = hr7Var.g;
                        if (gr7Var != null && gr7Var.getPaddingTop() != M2) {
                            gr7 gr7Var2 = hr7Var.g;
                            gr7Var2.setPadding(0, M2, 0, gr7Var2.getPaddingBottom());
                        }
                        zq7 zq7Var = hr7Var.i;
                        if (zq7Var != null) {
                            zq7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 6:
                pa8 pa8Var = (pa8) obj;
                FrameLayout frameLayout = pa8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) pa8Var.M.getLayoutParams()).topMargin = pl.m;
                }
                super.onMeasure(i, i2);
                break;
            case 13:
                mr8 mr8Var = (mr8) obj;
                if (mr8Var.I0) {
                    mr8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    mr8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                super.onMeasure(i, i2);
                zr8 zr8Var = (zr8) ((my0) obj).d;
                ib4 ib4Var = zr8Var.i2;
                if (ib4Var == null) {
                    View view = zr8Var.s2;
                    if (view == null) {
                        f = 0.0f;
                        zr8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = zr8Var.s2.getMeasuredHeight();
                    }
                } else {
                    top = ib4Var.getTop();
                    measuredHeight = zr8Var.i2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                zr8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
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
                ara araVar = (ara) obj;
                y2a y2aVar = araVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - pl.m;
                getMeasuredWidth();
                int y = io9.y(54.0f, uh6.g(), io9.v(56.0f, pl.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = pl.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (y2aVar.getPaddingTop() != i3) {
                    araVar.m1 = true;
                    y2aVar.setPadding(0, i3, 0, pl.M(8.0f));
                    araVar.m1 = false;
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
                d1a d1aVar = (d1a) this.b;
                sl0.d(d1aVar.h, d1aVar.s);
                ViewGroup viewGroup = d1aVar.E;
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
                ((yrc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                return !((ara) obj).I && super.onTouchEvent(motionEvent);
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
                td9 td9Var = (td9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(td9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(td9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, td9Var.c1.getMeasuredWidth(), td9Var.c1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((ara) obj).m1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 29:
                if (!((zbb) obj).W1) {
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
                ((nia) obj).p0();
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
                o0b o0bVar = ((d2b) obj).V1;
                if (o0bVar != null && o0bVar.getVisibility() == 0) {
                    o0bVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k66(dbb dbbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = dbbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k66(eg8 eg8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = eg8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k66(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
