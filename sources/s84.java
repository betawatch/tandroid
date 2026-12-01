// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class s84 extends yl6 {
    public final /* synthetic */ t84 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s84(t84 t84Var) {
        super((byte) 2);
        this.f = t84Var;
    }

    @Override // yl6
    public final v4 F0(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override // yl6
    public final v4 H0(int i) {
        t84 t84Var = this.f;
        int i2 = i == 2 ? t84Var.k : t84Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return F0(i2);
    }

    @Override // yl6
    public final boolean M0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        t84 t84Var = this.f;
        View view = t84Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = lmc.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (t84Var.l != i) {
                    return false;
                }
                t84Var.l = TLObject.FLAG_31;
                t84Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return t84Var.k(i, i2);
                }
                if (t84Var.k != i) {
                    return false;
                }
                t84Var.k = TLObject.FLAG_31;
                view.invalidate();
                t84Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = t84Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = t84Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    t84Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    t84Var.m(i4, 65536);
                }
                t84Var.k = i;
                view.invalidate();
                t84Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = t84Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                t84Var.l = TLObject.FLAG_31;
                t84Var.m(i3, 8);
            }
            t84Var.l = i;
            t84Var.m(i, 8);
            return true;
        }
        return false;
    }
}
