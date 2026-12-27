// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ne4 extends xv6 {
    public final /* synthetic */ oe4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne4(oe4 oe4Var) {
        super((byte) 2);
        this.e = oe4Var;
    }

    @Override // xv6
    public final v4 D(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override // xv6
    public final v4 E(int i) {
        oe4 oe4Var = this.e;
        int i2 = i == 2 ? oe4Var.k : oe4Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return D(i2);
    }

    @Override // xv6
    public final boolean I(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        oe4 oe4Var = this.e;
        View view = oe4Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = sne.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (oe4Var.l != i) {
                    return false;
                }
                oe4Var.l = TLObject.FLAG_31;
                oe4Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return oe4Var.k(i, i2);
                }
                if (oe4Var.k != i) {
                    return false;
                }
                oe4Var.k = TLObject.FLAG_31;
                view.invalidate();
                oe4Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = oe4Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = oe4Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    oe4Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    oe4Var.m(i4, 65536);
                }
                oe4Var.k = i;
                view.invalidate();
                oe4Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = oe4Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                oe4Var.l = TLObject.FLAG_31;
                oe4Var.m(i3, 8);
            }
            oe4Var.l = i;
            oe4Var.m(i, 8);
            return true;
        }
        return false;
    }
}
