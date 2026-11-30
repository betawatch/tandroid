// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u74 extends wj6 {
    public final /* synthetic */ v74 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u74(v74 v74Var) {
        super((byte) 2);
        this.f = v74Var;
    }

    @Override // wj6
    public final boolean E(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        v74 v74Var = this.f;
        View view = v74Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = zjc.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (v74Var.l != i) {
                    return false;
                }
                v74Var.l = TLObject.FLAG_31;
                v74Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return v74Var.k(i, i2);
                }
                if (v74Var.k != i) {
                    return false;
                }
                v74Var.k = TLObject.FLAG_31;
                view.invalidate();
                v74Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = v74Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = v74Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    v74Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    v74Var.m(i4, 65536);
                }
                v74Var.k = i;
                view.invalidate();
                v74Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = v74Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                v74Var.l = TLObject.FLAG_31;
                v74Var.m(i3, 8);
            }
            v74Var.l = i;
            v74Var.m(i, 8);
            return true;
        }
        return false;
    }

    @Override // wj6
    public final v4 m(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override // wj6
    public final v4 p(int i) {
        v74 v74Var = this.f;
        int i2 = i == 2 ? v74Var.k : v74Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return m(i2);
    }
}
