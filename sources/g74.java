// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g74 extends pk6 {
    public final /* synthetic */ h74 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g74(h74 h74Var) {
        super((byte) 2);
        this.f = h74Var;
    }

    @Override // pk6
    public final x4 f(int i) {
        return new x4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override // pk6
    public final x4 l(int i) {
        h74 h74Var = this.f;
        int i2 = i == 2 ? h74Var.k : h74Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return f(i2);
    }

    @Override // pk6
    public final boolean z(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        h74 h74Var = this.f;
        View view = h74Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = eqf.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (h74Var.l != i) {
                    return false;
                }
                h74Var.l = TLObject.FLAG_31;
                h74Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return h74Var.k(i, i2);
                }
                if (h74Var.k != i) {
                    return false;
                }
                h74Var.k = TLObject.FLAG_31;
                view.invalidate();
                h74Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = h74Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = h74Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    h74Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    h74Var.m(i4, 65536);
                }
                h74Var.k = i;
                view.invalidate();
                h74Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = h74Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                h74Var.l = TLObject.FLAG_31;
                h74Var.m(i3, 8);
            }
            h74Var.l = i;
            h74Var.m(i, 8);
            return true;
        }
        return false;
    }
}
