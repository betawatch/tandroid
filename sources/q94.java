// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class q94 extends in6 {
    public final /* synthetic */ r94 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q94(r94 r94Var) {
        super((byte) 2);
        this.e = r94Var;
    }

    @Override // in6
    public final boolean E0(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        r94 r94Var = this.e;
        View view = r94Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = gpc.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (r94Var.l != i) {
                    return false;
                }
                r94Var.l = TLObject.FLAG_31;
                r94Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return r94Var.k(i, i2);
                }
                if (r94Var.k != i) {
                    return false;
                }
                r94Var.k = TLObject.FLAG_31;
                view.invalidate();
                r94Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = r94Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = r94Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    r94Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    r94Var.m(i4, 65536);
                }
                r94Var.k = i;
                view.invalidate();
                r94Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = r94Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                r94Var.l = TLObject.FLAG_31;
                r94Var.m(i3, 8);
            }
            r94Var.l = i;
            r94Var.m(i, 8);
            return true;
        }
        return false;
    }

    @Override // in6
    public final v4 I(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.e.j(i).a));
    }

    @Override // in6
    public final v4 d0(int i) {
        r94 r94Var = this.e;
        int i2 = i == 2 ? r94Var.k : r94Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return I(i2);
    }
}
