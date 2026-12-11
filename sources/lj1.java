// default package

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lj1 extends ca9 {
    public final /* synthetic */ byte r;
    public final /* synthetic */ Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj1(byte b, Context context, Object obj) {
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
                ((pj1) obj).f.invalidate();
                break;
            case 1:
            default:
                super.invalidate();
                break;
            case 2:
                super.invalidate();
                ((cf5) obj).invalidate();
                break;
            case 3:
                super.invalidate();
                ((ji5) obj).e.invalidate();
                break;
            case 4:
                super.invalidate();
                ((zl6) obj).h.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.r) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                if (!((mg2) this.s).C1) {
                    accessibilityNodeInfo.setText(jh6.M0(2131754745, null));
                    break;
                } else {
                    accessibilityNodeInfo.setText(jh6.M0(2131754746, null));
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
                ((pj1) obj).f.invalidate();
                break;
            case 1:
            case 2:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                super.invalidate(i, i2, i3, i4);
                ((ji5) obj).e.invalidate();
                break;
            case 4:
                super.invalidate(i, i2, i3, i4);
                ((zl6) obj).h.invalidate();
                break;
        }
    }
}
