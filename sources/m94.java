// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class m94 extends hf9 {
    public final /* synthetic */ n94 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m94(n94 n94Var) {
        super((byte) 3);
        this.f = n94Var;
    }

    @Override // hf9
    public final v4 G0(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override // hf9
    public final v4 H0(int i) {
        n94 n94Var = this.f;
        int i2 = i == 2 ? n94Var.k : n94Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return G0(i2);
    }

    @Override // hf9
    public final boolean M0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        n94 n94Var = this.f;
        View view = n94Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = jnc.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (n94Var.l != i) {
                    return false;
                }
                n94Var.l = TLObject.FLAG_31;
                n94Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return n94Var.k(i, i2);
                }
                if (n94Var.k != i) {
                    return false;
                }
                n94Var.k = TLObject.FLAG_31;
                view.invalidate();
                n94Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = n94Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = n94Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    n94Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    n94Var.m(i4, 65536);
                }
                n94Var.k = i;
                view.invalidate();
                n94Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = n94Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                n94Var.l = TLObject.FLAG_31;
                n94Var.m(i3, 8);
            }
            n94Var.l = i;
            n94Var.m(i, 8);
            return true;
        }
        return false;
    }
}
