// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ka4 extends yi9 {
    public final /* synthetic */ la4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka4(la4 la4Var) {
        super((byte) 3);
        this.e = la4Var;
    }

    @Override // yi9
    public final v4 H(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override // yi9
    public final v4 N(int i) {
        la4 la4Var = this.e;
        int i2 = i == 2 ? la4Var.k : la4Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return H(i2);
    }

    @Override // yi9
    public final boolean Q(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        la4 la4Var = this.e;
        View view = la4Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = trc.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (la4Var.l != i) {
                    return false;
                }
                la4Var.l = TLObject.FLAG_31;
                la4Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return la4Var.k(i, i2);
                }
                if (la4Var.k != i) {
                    return false;
                }
                la4Var.k = TLObject.FLAG_31;
                view.invalidate();
                la4Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = la4Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = la4Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    la4Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    la4Var.m(i4, 65536);
                }
                la4Var.k = i;
                view.invalidate();
                la4Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = la4Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                la4Var.l = TLObject.FLAG_31;
                la4Var.m(i3, 8);
            }
            la4Var.l = i;
            la4Var.m(i, 8);
            return true;
        }
        return false;
    }
}
