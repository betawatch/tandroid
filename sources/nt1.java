// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class nt1 extends xxa {
    public final /* synthetic */ byte O0;
    public final Object P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt1(Context context, AtomicReference atomicReference) {
        super(context);
        this.O0 = (byte) 1;
        this.P0 = atomicReference;
    }

    @Override // xxa
    public final boolean k(CharSequence charSequence) {
        xxa xxaVar;
        switch (this.O0) {
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.P0;
                if (atomicReference != null && (xxaVar = (xxa) atomicReference.get()) != null) {
                    xxaVar.k(charSequence);
                }
                return l(charSequence, false);
            default:
                return super.k(charSequence);
        }
    }

    @Override // xxa, android.view.View
    public final void onAttachedToWindow() {
        switch (this.O0) {
            case 2:
                super.onAttachedToWindow();
                ((me8) this.P0).s.a();
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // xxa, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.O0) {
            case 2:
                super.onDetachedFromWindow();
                ((me8) this.P0).s.b();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // xxa, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.O0) {
            case 3:
                int rightDrawableX = getRightDrawableX();
                super.onDraw(canvas);
                if (rightDrawableX != getRightDrawableX()) {
                    ((ProfileActivity) this.P0).X3();
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // xxa, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.O0) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) this.P0;
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                if (isFocusable()) {
                    if (profileActivity.h != null || profileActivity.n != null) {
                        StringBuilder sb = new StringBuilder(getText());
                        if (profileActivity.n != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(profileActivity.n);
                        }
                        if (profileActivity.h != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(profileActivity.h);
                        }
                        accessibilityNodeInfo.setText(sb);
                        break;
                    }
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // xxa
    public final void setTextColor(int i) {
        switch (this.O0) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) this.P0;
                profileActivity.M5 = i;
                super.setTextColor(fp2.f(profileActivity.J5, i, p0c.u0(p0c.A6, profileActivity.A0)));
                break;
            default:
                super.setTextColor(i);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        xxa xxaVar;
        byte b = this.O0;
        Object obj = this.P0;
        switch (b) {
            case 0:
                super.setTranslationY(f);
                zv1 zv1Var = (zv1) obj;
                if (this == zv1Var.T2[0] && zv1Var.X2[1] != null) {
                    if (zv1Var.d5 && f < 0.0f) {
                        zv1Var.P2.setTranslationY(f / 2.0f);
                        break;
                    } else {
                        zv1Var.P2.setTranslationY(0.0f);
                        break;
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference != null && (xxaVar = (xxa) atomicReference.get()) != null) {
                    xxaVar.setTranslationY(f);
                }
                super.setTranslationY(f);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nt1(byte b, Context context, Object obj) {
        super(context);
        this.O0 = b;
        this.P0 = obj;
    }
}
