// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q12 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q12(w22 w22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = w22Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                canvas.save();
                canvas.clipRect(0.0f, this.b.Z2, getMeasuredWidth(), getMeasuredHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                w22 w22Var = this.b;
                if (w22Var.L1.getAlpha() > 0.0f) {
                    int top = w22Var.M1.getTop() + w22Var.o3.a;
                    float f = w22Var.a3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = w22Var.b3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = w22Var.a3 - (f2 + w22Var.Z2);
                            w22Var.Z2 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            w22Var.b3 = ofFloat;
                            ofFloat.addUpdateListener(new gt1(this, (byte) 3));
                            w22Var.b3.setInterpolator(j63.f);
                            w22Var.b3.setDuration(200L);
                            w22Var.b3.start();
                            w22Var.a3 = 0.0f;
                            break;
                        }
                    }
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 2:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                w22 w22Var = this.b;
                k22 k22Var = w22Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
                if (k22Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(of6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    c52 c52Var = w22Var.v1;
                    if (k22Var == c52Var) {
                        accessibilityNodeInfo.setText(of6.G(c52Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        g32 g32Var = w22Var.r1;
                        if (k22Var == g32Var) {
                            accessibilityNodeInfo.setText(of6.G(g32Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
                        }
                    }
                }
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                w22 w22Var = this.b;
                if (w22Var.I0 && w22Var.J0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), ol.M(36.0f) + (ol.M(80.0f) * Integer.bitCount(w22Var.J0))), TLObject.FLAG_30), i2);
                    break;
                } else {
                    super.onMeasure(i, i2);
                    break;
                }
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 1:
                super.setAlpha(f);
                invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 0:
                super.setTranslationY(f);
                this.b.H1.s();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
