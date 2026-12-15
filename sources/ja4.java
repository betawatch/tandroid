// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ja4 extends xi9 {
    public final /* synthetic */ ka4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja4(ka4 ka4Var) {
        super((byte) 3);
        this.e = ka4Var;
    }

    @Override // xi9
    public final v4 H(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override // xi9
    public final v4 N(int i) {
        ka4 ka4Var = this.e;
        int i2 = i == 2 ? ka4Var.k : ka4Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return H(i2);
    }

    @Override // xi9
    public final boolean Q(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        ka4 ka4Var = this.e;
        View view = ka4Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = rrc.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (ka4Var.l != i) {
                    return false;
                }
                ka4Var.l = TLObject.FLAG_31;
                ka4Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return ka4Var.k(i, i2);
                }
                if (ka4Var.k != i) {
                    return false;
                }
                ka4Var.k = TLObject.FLAG_31;
                view.invalidate();
                ka4Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = ka4Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = ka4Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    ka4Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    ka4Var.m(i4, 65536);
                }
                ka4Var.k = i;
                view.invalidate();
                ka4Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = ka4Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                ka4Var.l = TLObject.FLAG_31;
                ka4Var.m(i3, 8);
            }
            ka4Var.l = i;
            ka4Var.m(i, 8);
            return true;
        }
        return false;
    }
}
