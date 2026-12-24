// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ue4 extends ew6 {
    public final /* synthetic */ ve4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue4(ve4 ve4Var) {
        super((byte) 2);
        this.e = ve4Var;
    }

    @Override // ew6
    public final v4 Y(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override // ew6
    public final v4 Z(int i) {
        ve4 ve4Var = this.e;
        int i2 = i == 2 ? ve4Var.k : ve4Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return Y(i2);
    }

    @Override // ew6
    public final boolean c0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        ve4 ve4Var = this.e;
        View view = ve4Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = m4d.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (ve4Var.l != i) {
                    return false;
                }
                ve4Var.l = TLObject.FLAG_31;
                ve4Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return ve4Var.k(i, i2);
                }
                if (ve4Var.k != i) {
                    return false;
                }
                ve4Var.k = TLObject.FLAG_31;
                view.invalidate();
                ve4Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = ve4Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = ve4Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    ve4Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    ve4Var.m(i4, 65536);
                }
                ve4Var.k = i;
                view.invalidate();
                ve4Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = ve4Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                ve4Var.l = TLObject.FLAG_31;
                ve4Var.m(i3, 8);
            }
            ve4Var.l = i;
            ve4Var.m(i, 8);
            return true;
        }
        return false;
    }
}
