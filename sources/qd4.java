// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qd4 extends uu6 {
    public final /* synthetic */ rd4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd4(rd4 rd4Var) {
        super((byte) 2);
        this.e = rd4Var;
    }

    @Override // uu6
    public final v4 Y(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override // uu6
    public final v4 Z(int i) {
        rd4 rd4Var = this.e;
        int i2 = i == 2 ? rd4Var.k : rd4Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return Y(i2);
    }

    @Override // uu6
    public final boolean e0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        rd4 rd4Var = this.e;
        View view = rd4Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = c2d.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (rd4Var.l != i) {
                    return false;
                }
                rd4Var.l = TLObject.FLAG_31;
                rd4Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return rd4Var.k(i, i2);
                }
                if (rd4Var.k != i) {
                    return false;
                }
                rd4Var.k = TLObject.FLAG_31;
                view.invalidate();
                rd4Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = rd4Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = rd4Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    rd4Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    rd4Var.m(i4, 65536);
                }
                rd4Var.k = i;
                view.invalidate();
                rd4Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = rd4Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                rd4Var.l = TLObject.FLAG_31;
                rd4Var.m(i3, 8);
            }
            rd4Var.l = i;
            rd4Var.m(i, 8);
            return true;
        }
        return false;
    }
}
