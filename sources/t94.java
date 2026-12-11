// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class t94 extends no6 {
    public final /* synthetic */ u94 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t94(u94 u94Var) {
        super((byte) 2);
        this.e = u94Var;
    }

    @Override // no6
    public final v4 N0(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override // no6
    public final v4 O0(int i) {
        u94 u94Var = this.e;
        int i2 = i == 2 ? u94Var.k : u94Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return N0(i2);
    }

    @Override // no6
    public final boolean S0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        u94 u94Var = this.e;
        View view = u94Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = qpc.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (u94Var.l != i) {
                    return false;
                }
                u94Var.l = TLObject.FLAG_31;
                u94Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return u94Var.k(i, i2);
                }
                if (u94Var.k != i) {
                    return false;
                }
                u94Var.k = TLObject.FLAG_31;
                view.invalidate();
                u94Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = u94Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = u94Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    u94Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    u94Var.m(i4, 65536);
                }
                u94Var.k = i;
                view.invalidate();
                u94Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = u94Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                u94Var.l = TLObject.FLAG_31;
                u94Var.m(i3, 8);
            }
            u94Var.l = i;
            u94Var.m(i, 8);
            return true;
        }
        return false;
    }
}
