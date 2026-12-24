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
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bm6 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm6(bwa bwaVar, Context context) {
        super(context);
        this.a = (byte) 24;
        this.b = bwaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        yd2 yd2Var;
        ImageReceiver imageReceiver;
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                qq6 qq6Var = (qq6) obj;
                int i = p0c.U6;
                int themedColor = qq6Var.getThemedColor(i);
                int i2 = p0c.X5;
                int themedColor2 = qq6Var.getThemedColor(i2);
                awc awcVar = qq6Var.c;
                int f2 = fp2.f(awcVar != null ? awcVar.q(qq6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i3 = qq6Var.Q;
                if (i3 != 0) {
                    canvas.drawRect(0.0f, 0.0f, i3, getHeight(), p0c.k0(f2));
                }
                if (qq6Var.R != 0) {
                    canvas.drawRect(getWidth() - qq6Var.R, 0.0f, getWidth(), getHeight(), p0c.k0(f2));
                }
                super.dispatchDraw(canvas);
                qq6Var.d0();
                u55 u55Var = qq6Var.W;
                int themedColor3 = qq6Var.getThemedColor(i);
                int themedColor4 = qq6Var.getThemedColor(i2);
                awc awcVar2 = qq6Var.c;
                u55Var.a(fp2.f(awcVar2 != null ? awcVar2.q(qq6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                nq6 nq6Var = qq6Var.L;
                if (nq6Var != null) {
                    nq6Var.invalidate();
                    break;
                }
                break;
            case 17:
                g5a g5aVar = (g5a) obj;
                if (g5aVar.r <= 0.0f || g5aVar.e == null) {
                    canvas2 = canvas;
                } else {
                    g5aVar.f.reset();
                    float width = getWidth() / g5aVar.c.getWidth();
                    g5aVar.f.postScale(width, width);
                    g5aVar.d.setLocalMatrix(g5aVar.f);
                    g5aVar.e.setAlpha((int) (g5aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), g5aVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = g5aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (g5aVar.r * 255.0f));
                    canvas2.save();
                    float f3 = g5aVar.I;
                    float f4 = g5aVar.H;
                    float f5 = g5aVar.r;
                    canvas2.translate((f4 * f5) + f3, (0.0f * f5) + g5aVar.J);
                    float V1 = bm.V1(bm.V1(Math.min(g5aVar.K, g5aVar.L), Math.max(g5aVar.K, g5aVar.L), 0.75f), 1.0f, g5aVar.r);
                    canvas2.scale(V1, V1, ((g5aVar.F.getBounds().width() / 2.0f) * g5aVar.K) + (-g5aVar.I) + g5aVar.F.getBounds().left, ((g5aVar.F.getBounds().height() / 2.0f) * g5aVar.L) + (-g5aVar.J) + g5aVar.F.getBounds().top);
                    qm0 qm0Var = g5aVar.G;
                    if (qm0Var != null) {
                        qm0Var.setAlpha((int) (g5aVar.r * 255.0f));
                        g5aVar.G.draw(canvas2);
                    }
                    g5aVar.F.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 19:
                e9a e9aVar = (e9a) obj;
                if (e9aVar.s > 0.0f && e9aVar.n != null) {
                    e9aVar.r.reset();
                    float width2 = getWidth() / e9aVar.f.getWidth();
                    e9aVar.r.postScale(width2, width2);
                    e9aVar.h.setLocalMatrix(e9aVar.r);
                    e9aVar.n.setAlpha((int) (e9aVar.s * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), e9aVar.n);
                }
                if (e9aVar.X && (yd2Var = e9aVar.P) != null) {
                    yd2Var.setVisibility(4);
                    e9aVar.X = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 20:
                Canvas canvas3 = canvas;
                yaa yaaVar = (yaa) obj;
                ImageReceiver imageReceiver2 = yaaVar.b;
                Rect rect = yaaVar.e;
                jca jcaVar = yaaVar.Q;
                sba sbaVar = yaaVar.a;
                if (yaaVar.n != null && yaaVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    yaaVar.r.setAlpha((int) (yaaVar.J * 255.0f));
                    canvas3.drawBitmap(yaaVar.n, 0.0f, 0.0f, yaaVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (sbaVar != null) {
                    Drawable drawable2 = sbaVar.E;
                    if (drawable2 != null) {
                        if (yaaVar.y) {
                            f = 2.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(fp2.f(yaaVar.J, jcaVar.o1, jcaVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 2.0f;
                            drawable2.setColorFilter(jcaVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - yaaVar.J) * 255.0f));
                        RectF rectF = bm.P;
                        rectF.set(rect);
                        float f6 = sbaVar.M;
                        float max = (f6 != 0.0f || sbaVar.R > 0.0f) ? (((1.0f - Math.max(sbaVar.R * 0.8f, f6)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = bm.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f) * max)), (int) (rectF.centerY() - ((rectF.height() / f) * max)), (int) (((rectF.width() / f) * max) + rectF.centerX()), (int) (((rectF.height() / f) * max) + rectF.centerY()));
                        float f7 = 1.0f - ((1.0f - yaaVar.J) * (1.0f - sbaVar.N));
                        canvas3.save();
                        if (f7 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f7, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f7) * (1.0f - ((sbaVar.O * f) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (yaaVar.J * bm.M(45.0f)) + yaaVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i4 = sbaVar.O;
                        if (i4 == 0) {
                            rect2.offset(bm.M(f7 * 8.0f), 0);
                        } else if (i4 == 1) {
                            rect2.offset(bm.M(f7 * 4.0f), 0);
                        } else if (i4 == 6) {
                            rect2.offset(-bm.M(f7 * (-4.0f)), 0);
                        } else if (i4 == 7) {
                            rect2.offset(bm.M(f7 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - yaaVar.J) * 255.0f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (jcaVar.b0.getX() + jcaVar.p0.getX() + yaaVar.E), jcaVar.b0.getY() + ((int) jcaVar.p0.getY()) + yaaVar.F);
                        jcaVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else if (sbaVar.r && (imageReceiver = sbaVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - yaaVar.J);
                        sbaVar.f.h0(rect);
                        sbaVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(yaaVar.J);
                    imageReceiver2.h0(rect);
                    imageReceiver2.g(canvas3);
                    break;
                }
                break;
            case 29:
                pkb pkbVar = (pkb) obj;
                if (pkbVar.E > 0.0f && pkbVar.s != null) {
                    pkbVar.w.reset();
                    float width3 = getWidth() / pkbVar.n.getWidth();
                    pkbVar.w.postScale(width3, width3);
                    pkbVar.r.setLocalMatrix(pkbVar.w);
                    pkbVar.s.setAlpha((int) (pkbVar.E * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), pkbVar.s);
                }
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 4:
                if (motionEvent.getActionMasked() == 8) {
                    for (ae4 ae4Var : ((su7) this.b).Z) {
                        ae4Var.a.e();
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
            case 4:
                for (ae4 ae4Var : ((su7) obj).Z) {
                    ae4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 21:
                jy1 jy1Var = (jy1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && jy1Var.isShowing()) {
                    jy1Var.dismiss();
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
            case 17:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((g5a) obj).onBackPressed();
                return true;
            case 19:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((e9a) obj).dismiss();
                return true;
            case 29:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((pkb) obj).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                bu6 bu6Var = (bu6) obj;
                au6 au6Var = bu6Var.S;
                return (au6Var == null || !au6Var.t0()) ? super.dispatchTouchEvent(motionEvent) : bu6Var.S.K(motionEvent);
            case 4:
                su7 su7Var = (su7) obj;
                for (ae4 ae4Var : su7Var.Z) {
                    ae4Var.a.e();
                }
                su7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 24:
                bwa bwaVar = (bwa) obj;
                if (motionEvent.getActionMasked() != 0 || (!bwaVar.e0 && motionEvent.getY() < bwaVar.b0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 26:
                if (((fbb) obj).u0) {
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
            case 7:
                li8 li8Var = (li8) obj;
                hi8 hi8Var = li8Var.a;
                if (li8Var.Q == null || view != hi8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!li8Var.R) {
                    return drawChild;
                }
                li8Var.Q.c(canvas, li8Var.b, hi8Var.getMeasuredWidth(), hi8Var.getMeasuredHeight(), 1.0f, false);
                xv6 xv6Var = li8Var.K;
                if (xv6Var == null || xv6Var.N <= 0) {
                    return drawChild;
                }
                hi8Var.e(canvas);
                return drawChild;
            case 24:
                bwa bwaVar = (bwa) obj;
                if (bwaVar.e0) {
                    bp7 bp7Var = bwaVar.E;
                    f = bwaVar.M.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -bwaVar.T, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + bwaVar.U, bwaVar.b0));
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
            case 2:
                super.onAttachedToWindow();
                bm.h3(((or6) obj).r0, 500L);
                break;
            case 20:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((yaa) obj).b;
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
            case 20:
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
            case 2:
                super.onDetachedFromWindow();
                bm.r(((or6) obj).r0);
                break;
            case 20:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((yaa) obj).b;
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
            case 9:
                dk8 dk8Var = (dk8) obj;
                Rect rect = dk8Var.G0;
                Rect rect2 = dk8Var.F0;
                Paint paint = dk8Var.H0;
                jya jyaVar = dk8Var.x0;
                Bitmap bitmap = dk8Var.C0;
                if (dk8Var.B0 != null) {
                    canvas.save();
                    float e = dk8Var.w0.e(dk8Var.v0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, jyaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, ho4.f(1.0f, e, e * 4.0f, 0.25f));
                    float e2 = dk8Var.A0.e(dk8Var.z0);
                    if (!dk8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(dk8Var.y0);
                            float max = Math.max(jyaVar.a / bitmap.getWidth(), jyaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (dk8Var.J0 != null) {
                                canvas.rotate(-dk8Var.getOrientation());
                                int contentWidth = dk8Var.getContentWidth();
                                int contentHeight = dk8Var.getContentHeight();
                                if (((dk8Var.getOrientation() + dk8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = dk8Var.getContentHeight();
                                    contentHeight = dk8Var.getContentWidth();
                                }
                                ov6 ov6Var = dk8Var.J0;
                                float f = ov6Var.e;
                                float f2 = ov6Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = dk8Var.J0.c;
                                canvas.scale(f5, f5);
                                ov6 ov6Var2 = dk8Var.J0;
                                canvas.translate(ov6Var2.a * f3, ov6Var2.b * f4);
                                canvas.rotate(dk8Var.J0.d + r4.k);
                                if (dk8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(dk8Var.getOrientation());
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
            case 23:
                hva hvaVar = (hva) obj;
                Drawable drawable = hvaVar.j1;
                drawable.setBounds(0, hvaVar.l1 - hvaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 27:
                rfb rfbVar = (rfb) obj;
                ImageReceiver imageReceiver = rfbVar.z0;
                jya jyaVar2 = rfbVar.x0;
                if (rfbVar.y0 != null) {
                    canvas.save();
                    float e3 = rfbVar.w0.e(rfbVar.v0);
                    canvas.scale(1.0f - (e3 * 2.0f), 1.0f, jyaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, ho4.f(1.0f, e3, 4.0f * e3, 0.25f));
                    imageReceiver.g0(0.0f, 0.0f, (int) jyaVar2.a, (int) jyaVar2.b);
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
            case 6:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(wi6.G(((ei8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            case 7:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
            case 8:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(wi6.G(((rj8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
            case 11:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 23:
                hva hvaVar = (hva) obj;
                if (motionEvent.getAction() != 0 || hvaVar.l1 == 0 || motionEvent.getY() >= hvaVar.l1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                hvaVar.dismiss();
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
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                cp6 cp6Var = (cp6) obj;
                for (uya uyaVar : cp6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uyaVar.getLayoutParams();
                    int M = bm.M(16.0f) + getHeight();
                    if (!uyaVar.a() && cp6Var.c.getVisibility() == 0) {
                        M += bm.M(230.0f);
                    }
                    uyaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                qq6 qq6Var = (qq6) obj;
                qq6Var.l0();
                qq6Var.j0();
                qq6Var.f0();
                break;
            case 17:
                super.onLayout(z, i, i2, i3, i4);
                g5a g5aVar = (g5a) obj;
                bm6 bm6Var = g5aVar.s;
                oya oyaVar = g5aVar.w;
                Drawable drawable = g5aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (g5aVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = g5aVar.I;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = g5aVar.J;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (g5aVar.M) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = bm.M(8.0f);
                            ViewGroup viewGroup = g5aVar.E;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(bm.M(6.0f));
                                g5aVar.y.setX(Math.min(oyaVar.getWidth() - g5aVar.y.getWidth(), f4 - bm.M(10.0f)) - oyaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - bm.M(6.0f));
                                f = 16.0f;
                                g5aVar.y.setX(Math.max(bm.M(8.0f), (bm.M(4.0f) + f5) - g5aVar.y.getMeasuredWidth()) - oyaVar.getX());
                                z2 = true;
                            }
                            float x = g5aVar.y.getX();
                            g5aVar.H = z2 ? ((x + g5aVar.y.getWidth()) - bm.M(6.0f)) - f5 : (x + bm.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (g5aVar.G != null ? bm.M(21.0f) : 0);
                        float measuredHeight = g5aVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = bm6Var.getMeasuredHeight() - bm.M(f);
                        ViewGroup viewGroup2 = g5aVar.E;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - bm.M(6.0f));
                            g5aVar.y.setY(((f8 - bm.M(4.0f)) - g5aVar.y.getMeasuredHeight()) - oyaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(bm.M(6.0f));
                            g5aVar.y.setY(Math.min((bm6Var.getHeight() - g5aVar.y.getMeasuredHeight()) - bm.M(f), M3) - oyaVar.getY());
                        }
                        g16 g16Var = g5aVar.x;
                        g16Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = g16Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        break;
                    }
                }
                break;
            case 18:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                int systemWindowInsetLeft = windowInsets != null ? windowInsets.getSystemWindowInsetLeft() : 0;
                k9a k9aVar = secretMediaViewer.e;
                k9aVar.layout(systemWindowInsetLeft, 0, k9aVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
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
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                ((e9a) obj).d();
                break;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                yaa yaaVar = (yaa) obj;
                Context context = yaaVar.getContext();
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
                    Bitmap bitmap = yaaVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || yaaVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        yaaVar.f();
                        break;
                    }
                }
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((hva) obj).A0();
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
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                cp6 cp6Var = (cp6) obj;
                for (uya uyaVar : cp6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uyaVar.getLayoutParams();
                    int M = bm.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!uyaVar.a() && cp6Var.c.getVisibility() == 0) {
                        M += bm.M(230.0f);
                    }
                    uyaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 4:
                su7 su7Var = (su7) obj;
                int K0 = su7Var.K0();
                int i4 = 0;
                while (true) {
                    ou7[] ou7VarArr = su7Var.b;
                    if (i4 >= ou7VarArr.length) {
                        su7Var.f2();
                        iu7 iu7Var = su7Var.L;
                        if (iu7Var != null && iu7Var.getLayoutParams().height != bm.M(8.0f) + K0) {
                            su7Var.L.getLayoutParams().height = bm.M(8.0f) + K0;
                            su7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        ou7 ou7Var = ou7VarArr[i4];
                        int M2 = bm.M(48.0f) + (i4 == 2 ? su7Var.N0() : su7Var.K0() - bm.M(9.0f));
                        nu7 nu7Var = ou7Var.h;
                        if (nu7Var != null && nu7Var.getPaddingTop() != M2) {
                            nu7 nu7Var2 = ou7Var.h;
                            nu7Var2.setPadding(0, M2, 0, nu7Var2.getPaddingBottom());
                        }
                        hu7 hu7Var = ou7Var.j;
                        if (hu7Var != null) {
                            hu7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 5:
                oe8 oe8Var = (oe8) obj;
                FrameLayout frameLayout = oe8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) oe8Var.M.getLayoutParams()).topMargin = bm.m;
                }
                super.onMeasure(i, i2);
                break;
            case 12:
                lv8 lv8Var = (lv8) obj;
                if (lv8Var.I0) {
                    lv8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    lv8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 13:
                super.onMeasure(i, i2);
                yv8 yv8Var = (yv8) ((sy0) obj).d;
                dc4 dc4Var = yv8Var.i2;
                if (dc4Var == null) {
                    View view = yv8Var.s2;
                    if (view == null) {
                        f = 0.0f;
                        yv8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = yv8Var.s2.getMeasuredHeight();
                    }
                } else {
                    top = dc4Var.getTop();
                    measuredHeight = yv8Var.i2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                yv8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
            case 15:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.g7;
                ((ProfileActivity) obj).e4();
                break;
            case 18:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    if (bm.y) {
                        int i5 = bm.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += bm.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = bm.q.y;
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
            case 20:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 23:
                hva hvaVar = (hva) obj;
                r6a r6aVar = hvaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - bm.m;
                getMeasuredWidth();
                int y = nu9.y(54.0f, qk6.g(), nu9.w(56.0f, bm.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = bm.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (r6aVar.getPaddingTop() != i3) {
                    hvaVar.m1 = true;
                    r6aVar.setPadding(0, i3, 0, bm.M(8.0f));
                    hvaVar.m1 = false;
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
            case 17:
                super.onSizeChanged(i, i2, i3, i4);
                g5a g5aVar = (g5a) this.b;
                dm0.d(g5aVar.h, g5aVar.s);
                ViewGroup viewGroup = g5aVar.E;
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
            case 11:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 14:
                ((byc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 23:
                return !((hva) obj).I && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        switch (this.a) {
            case 11:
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
            case 16:
                bi9 bi9Var = (bi9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(bi9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bi9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, bi9Var.c1.getMeasuredWidth(), bi9Var.c1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 23:
                if (!((hva) obj).m1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 28:
                if (!((ngb) obj).W1) {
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
            case 15:
                super.setScaleX(f);
                RectF rectF = ProfileActivity.g7;
                ((ProfileActivity) obj).e4();
                break;
            case 22:
                super.setScaleX(f);
                ((bna) obj).q0();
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
            case 10:
                super.setTranslationY(f);
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).I0();
                break;
            case 25:
                super.setTranslationY(f);
                y4b y4bVar = ((o6b) obj).V1;
                if (y4bVar != null && y4bVar.getVisibility() == 0) {
                    y4bVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm6(rfb rfbVar, Context context) {
        super(context);
        this.a = (byte) 27;
        this.b = rfbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm6(dk8 dk8Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.b = dk8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bm6(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
