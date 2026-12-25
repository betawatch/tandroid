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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s32 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y42 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s32(y42 y42Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = y42Var;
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
                y42 y42Var = this.b;
                if (y42Var.O1.getAlpha() > 0.0f) {
                    int top = y42Var.P1.getTop() + y42Var.r3.a;
                    float f = y42Var.d3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = y42Var.e3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = y42Var.d3 - (f2 + y42Var.c3);
                            y42Var.c3 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            y42Var.e3 = ofFloat;
                            ofFloat.addUpdateListener(new av1(this, (byte) 4));
                            y42Var.e3.setInterpolator(k93.f);
                            y42Var.e3.setDuration(200L);
                            y42Var.e3.start();
                            y42Var.d3 = 0.0f;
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
                y42 y42Var = this.b;
                m42 m42Var = y42Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
                if (m42Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(uo6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    e72 e72Var = y42Var.y1;
                    if (m42Var == e72Var) {
                        accessibilityNodeInfo.setText(uo6.G(e72Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        i52 i52Var = y42Var.u1;
                        if (m42Var == i52Var) {
                            accessibilityNodeInfo.setText(uo6.G(i52Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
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
                y42 y42Var = this.b;
                if (y42Var.L0 && y42Var.M0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), cn.M(36.0f) + (cn.M(80.0f) * Integer.bitCount(y42Var.M0))), TLObject.FLAG_30), i2);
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
