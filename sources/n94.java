// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class n94 extends if9 {
    public final /* synthetic */ o94 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n94(o94 o94Var) {
        super((byte) 3);
        this.f = o94Var;
    }

    @Override // if9
    public final v4 G0(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override // if9
    public final v4 H0(int i) {
        o94 o94Var = this.f;
        int i2 = i == 2 ? o94Var.k : o94Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return G0(i2);
    }

    @Override // if9
    public final boolean M0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        o94 o94Var = this.f;
        View view = o94Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = knc.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (o94Var.l != i) {
                    return false;
                }
                o94Var.l = TLObject.FLAG_31;
                o94Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return o94Var.k(i, i2);
                }
                if (o94Var.k != i) {
                    return false;
                }
                o94Var.k = TLObject.FLAG_31;
                view.invalidate();
                o94Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = o94Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = o94Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    o94Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    o94Var.m(i4, 65536);
                }
                o94Var.k = i;
                view.invalidate();
                o94Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = o94Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                o94Var.l = TLObject.FLAG_31;
                o94Var.m(i3, 8);
            }
            o94Var.l = i;
            o94Var.m(i, 8);
            return true;
        }
        return false;
    }
}
