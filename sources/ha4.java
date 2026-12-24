// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ha4 extends cq6 {
    public final /* synthetic */ ia4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha4(ia4 ia4Var) {
        super((byte) 2);
        this.f = ia4Var;
    }

    @Override // cq6
    public final v4 M(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override // cq6
    public final v4 O(int i) {
        ia4 ia4Var = this.f;
        int i2 = i == 2 ? ia4Var.k : ia4Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return M(i2);
    }

    @Override // cq6
    public final boolean S(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        ia4 ia4Var = this.f;
        View view = ia4Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = cvc.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (ia4Var.l != i) {
                    return false;
                }
                ia4Var.l = TLObject.FLAG_31;
                ia4Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return ia4Var.k(i, i2);
                }
                if (ia4Var.k != i) {
                    return false;
                }
                ia4Var.k = TLObject.FLAG_31;
                view.invalidate();
                ia4Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = ia4Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = ia4Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    ia4Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    ia4Var.m(i4, 65536);
                }
                ia4Var.k = i;
                view.invalidate();
                ia4Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = ia4Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                ia4Var.l = TLObject.FLAG_31;
                ia4Var.m(i3, 8);
            }
            ia4Var.l = i;
            ia4Var.m(i, 8);
            return true;
        }
        return false;
    }
}
