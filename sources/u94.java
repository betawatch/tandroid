// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class u94 extends oo6 {
    public final /* synthetic */ v94 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u94(v94 v94Var) {
        super((byte) 2);
        this.e = v94Var;
    }

    @Override // oo6
    public final boolean F0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        v94 v94Var = this.e;
        View view = v94Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = aqc.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (v94Var.l != i) {
                    return false;
                }
                v94Var.l = TLObject.FLAG_31;
                v94Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return v94Var.k(i, i2);
                }
                if (v94Var.k != i) {
                    return false;
                }
                v94Var.k = TLObject.FLAG_31;
                view.invalidate();
                v94Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = v94Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = v94Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    v94Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    v94Var.m(i4, 65536);
                }
                v94Var.k = i;
                view.invalidate();
                v94Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = v94Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                v94Var.l = TLObject.FLAG_31;
                v94Var.m(i3, 8);
            }
            v94Var.l = i;
            v94Var.m(i, 8);
            return true;
        }
        return false;
    }

    @Override // oo6
    public final v4 e0(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override // oo6
    public final v4 p0(int i) {
        v94 v94Var = this.e;
        int i2 = i == 2 ? v94Var.k : v94Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return e0(i2);
    }
}
