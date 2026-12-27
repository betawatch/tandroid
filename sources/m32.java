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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m32 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s42 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m32(s42 s42Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = s42Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                canvas.save();
                canvas.clipRect(0.0f, this.b.c3, getMeasuredWidth(), getMeasuredHeight());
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
                s42 s42Var = this.b;
                if (s42Var.O1.getAlpha() > 0.0f) {
                    int top = s42Var.P1.getTop() + s42Var.r3.a;
                    float f = s42Var.d3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = s42Var.e3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = s42Var.d3 - (f2 + s42Var.c3);
                            s42Var.c3 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            s42Var.e3 = ofFloat;
                            ofFloat.addUpdateListener(new uu1(this, (byte) 4));
                            s42Var.e3.setInterpolator(c93.f);
                            s42Var.e3.setDuration(200L);
                            s42Var.e3.start();
                            s42Var.d3 = 0.0f;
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
                s42 s42Var = this.b;
                g42 g42Var = s42Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s42Var.s1;
                if (g42Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(oo6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    y62 y62Var = s42Var.y1;
                    if (g42Var == y62Var) {
                        accessibilityNodeInfo.setText(oo6.G(y62Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        c52 c52Var = s42Var.u1;
                        if (g42Var == c52Var) {
                            accessibilityNodeInfo.setText(oo6.G(c52Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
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
                s42 s42Var = this.b;
                if (s42Var.L0 && s42Var.M0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), an.M(36.0f) + (an.M(80.0f) * Integer.bitCount(s42Var.M0))), TLObject.FLAG_30), i2);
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
                this.b.K1.t();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
