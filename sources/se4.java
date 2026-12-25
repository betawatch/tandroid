// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class se4 extends bw6 {
    public final /* synthetic */ te4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se4(te4 te4Var) {
        super((byte) 2);
        this.e = te4Var;
    }

    @Override // bw6
    public final v4 Y(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override // bw6
    public final v4 Z(int i) {
        te4 te4Var = this.e;
        int i2 = i == 2 ? te4Var.k : te4Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return Y(i2);
    }

    @Override // bw6
    public final boolean c0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        te4 te4Var = this.e;
        View view = te4Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = b3d.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (te4Var.l != i) {
                    return false;
                }
                te4Var.l = TLObject.FLAG_31;
                te4Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return te4Var.k(i, i2);
                }
                if (te4Var.k != i) {
                    return false;
                }
                te4Var.k = TLObject.FLAG_31;
                view.invalidate();
                te4Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = te4Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = te4Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    te4Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    te4Var.m(i4, 65536);
                }
                te4Var.k = i;
                view.invalidate();
                te4Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = te4Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                te4Var.l = TLObject.FLAG_31;
                te4Var.m(i3, 8);
            }
            te4Var.l = i;
            te4Var.m(i, 8);
            return true;
        }
        return false;
    }
}
