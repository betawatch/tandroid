// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class me4 extends vv6 {
    public final /* synthetic */ ne4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me4(ne4 ne4Var) {
        super((byte) 2);
        this.e = ne4Var;
    }

    @Override // vv6
    public final v4 D(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override // vv6
    public final v4 E(int i) {
        ne4 ne4Var = this.e;
        int i2 = i == 2 ? ne4Var.k : ne4Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return D(i2);
    }

    @Override // vv6
    public final boolean I(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        ne4 ne4Var = this.e;
        View view = ne4Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = dme.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (ne4Var.l != i) {
                    return false;
                }
                ne4Var.l = TLObject.FLAG_31;
                ne4Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return ne4Var.k(i, i2);
                }
                if (ne4Var.k != i) {
                    return false;
                }
                ne4Var.k = TLObject.FLAG_31;
                view.invalidate();
                ne4Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = ne4Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = ne4Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    ne4Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    ne4Var.m(i4, 65536);
                }
                ne4Var.k = i;
                view.invalidate();
                ne4Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = ne4Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                ne4Var.l = TLObject.FLAG_31;
                ne4Var.m(i3, 8);
            }
            ne4Var.l = i;
            ne4Var.m(i, 8);
            return true;
        }
        return false;
    }
}
