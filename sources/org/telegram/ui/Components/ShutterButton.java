package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class ShutterButton extends View {
    public Drawable a;
    public DecelerateInterpolator b;
    public Paint c;
    public Paint d;
    public rpa e;
    public spa f;
    public boolean h;
    public float n;
    public long r;
    public long s;
    public boolean w;
    public apa x;

    private void setHighlighted(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        if (z) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<ShutterButton, Float>) property2, 1.06f), ObjectAnimator.ofFloat(this, (Property<ShutterButton, Float>) property, 1.06f));
        } else {
            animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<ShutterButton, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this, (Property<ShutterButton, Float>) property, 1.0f));
            animatorSet.setStartDelay(40L);
        }
        animatorSet.setDuration(120L);
        animatorSet.setInterpolator(this.b);
        animatorSet.start();
    }

    public final void a(spa spaVar) {
        if (this.f != spaVar) {
            this.f = spaVar;
            this.r = System.currentTimeMillis();
            this.s = 0L;
            if (this.f != spa.b) {
                this.n = 0.0f;
            }
            invalidate();
        }
    }

    public rpa getDelegate() {
        return this.e;
    }

    public spa getState() {
        return this.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.d;
        Paint paint2 = this.c;
        int measuredWidth = getMeasuredWidth() / 2;
        int measuredHeight = getMeasuredHeight() / 2;
        Drawable drawable = this.a;
        drawable.setBounds(measuredWidth - gl.M(36.0f), measuredHeight - gl.M(36.0f), gl.M(36.0f) + measuredWidth, gl.M(36.0f) + measuredHeight);
        drawable.draw(canvas);
        if (!this.h && getScaleX() == 1.0f) {
            if (this.n != 0.0f) {
                this.n = 0.0f;
                return;
            }
            return;
        }
        float scaleX = (getScaleX() - 1.0f) / 0.06f;
        paint2.setAlpha((int) (255.0f * scaleX));
        float f = measuredWidth;
        float f2 = measuredHeight;
        canvas.drawCircle(f, f2, gl.M(26.0f), paint2);
        spa spaVar = this.f;
        float f3 = this.n;
        if (spaVar != spa.b) {
            if (f3 != 0.0f) {
                canvas.drawCircle(f, f2, gl.M(26.5f) * scaleX, paint);
                return;
            }
            return;
        }
        if (f3 != 1.0f) {
            long abs = Math.abs(System.currentTimeMillis() - this.r);
            if (abs > 17) {
                abs = 17;
            }
            long j = this.s + abs;
            this.s = j;
            if (j > 120) {
                this.s = 120L;
                j = 120;
            }
            this.n = this.b.getInterpolation(j / 120.0f);
            invalidate();
        }
        canvas.drawCircle(f, f2, gl.M(26.5f) * scaleX * this.n, paint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setLongClickable(true);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), ue6.M0(2131754922, null)));
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK.getId(), ue6.M0(2131754924, null)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(gl.M(84.0f), gl.M(84.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        if (r7.getTag() == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009e, code lost:
    
        if (r2 != 0.0f) goto L50;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        float f2;
        apa apaVar = this.x;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            gl.e3(apaVar, 800L);
            this.h = true;
            this.w = true;
            setHighlighted(true);
            return true;
        }
        if (action == 1) {
            setHighlighted(false);
            gl.r(apaVar);
            if (this.w) {
                ((d62) this.e).a();
            }
        } else if (action == 2) {
            if (x >= 0.0f && x <= getMeasuredWidth()) {
                x = 0.0f;
            }
            if (y >= 0.0f && y <= getMeasuredHeight()) {
                y = 0.0f;
            }
            d62 d62Var = (d62) this.e;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d62Var.e;
            k9d k9dVar = chatAttachAlertPhotoLayout.x0;
            FrameLayout frameLayout = d62Var.d;
            if (frameLayout.getWidth() < frameLayout.getHeight()) {
                f2 = x;
                f = y;
            } else {
                f = x;
                f2 = y;
            }
            if (d62Var.b || Math.abs(f2) <= Math.abs(f)) {
                if (f < 0.0f) {
                    boolean z = ChatAttachAlertPhotoLayout.J1;
                    chatAttachAlertPhotoLayout.M0(true);
                    k9dVar.b(true, (-f) / gl.M(200.0f));
                    d62Var.b = true;
                    return true;
                }
                if (d62Var.b) {
                    k9dVar.b(true, 0.0f);
                }
                if (x == 0.0f && y == 0.0f) {
                    d62Var.b = false;
                }
                if (!d62Var.b) {
                    if (x == 0.0f) {
                    }
                    gl.r(apaVar);
                    if (this.f == spa.b) {
                        this.w = false;
                        setHighlighted(false);
                        d62 d62Var2 = (d62) this.e;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = d62Var2.e;
                        File file = d62Var2.a;
                        if (file != null) {
                            file.delete();
                            d62Var2.a = null;
                        }
                        boolean z2 = ChatAttachAlertPhotoLayout.J1;
                        chatAttachAlertPhotoLayout2.E0();
                        CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout2.e0.getCameraSession(), true);
                        a(spa.a);
                        return true;
                    }
                }
            }
        } else if (action == 3) {
            setHighlighted(false);
            this.h = false;
            return true;
        }
        return true;
    }

    public void setDelegate(rpa rpaVar) {
        this.e = rpaVar;
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        invalidate();
    }
}
