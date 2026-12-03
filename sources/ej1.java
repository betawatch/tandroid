// default package

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ej1 extends n79 {
    public final /* synthetic */ byte r;
    public final /* synthetic */ Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ej1(byte b, Context context, Object obj) {
        super(context);
        this.r = b;
        this.s = obj;
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.r;
        Object obj = this.s;
        switch (b) {
            case 0:
                super.invalidate();
                ((hj1) obj).h.invalidate();
                break;
            case 1:
            default:
                super.invalidate();
                break;
            case 2:
                super.invalidate();
                ((id5) obj).invalidate();
                break;
            case 3:
                super.invalidate();
                ((rg5) obj).e.invalidate();
                break;
            case 4:
                super.invalidate();
                ((dk6) obj).h.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.r) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                if (!((eg2) this.s).C1) {
                    accessibilityNodeInfo.setText(of6.M0(2131754745, null));
                    break;
                } else {
                    accessibilityNodeInfo.setText(of6.M0(2131754746, null));
                    break;
                }
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        byte b = this.r;
        Object obj = this.s;
        switch (b) {
            case 0:
                super.invalidate(i, i2, i3, i4);
                ((hj1) obj).h.invalidate();
                break;
            case 1:
            case 2:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                super.invalidate(i, i2, i3, i4);
                ((rg5) obj).e.invalidate();
                break;
            case 4:
                super.invalidate(i, i2, i3, i4);
                ((dk6) obj).h.invalidate();
                break;
        }
    }
}
