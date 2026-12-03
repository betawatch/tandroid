// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pd9 extends r4 {
    public final /* synthetic */ byte d = 1;
    public final Object e;

    public pd9(qd9 qd9Var) {
        this.e = qd9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r1.b() <= 1) goto L10;
     */
    @Override // r4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        boolean z;
        sz7 sz7Var;
        switch (this.d) {
            case 1:
                foc focVar = (foc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(foc.class.getName());
                sz7 sz7Var2 = focVar.e;
                if (sz7Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (sz7Var = focVar.e) != null) {
                    accessibilityEvent.setItemCount(sz7Var.b());
                    accessibilityEvent.setFromIndex(focVar.f);
                    accessibilityEvent.setToIndex(focVar.f);
                    break;
                }
                break;
            default:
                super.b(view, accessibilityEvent);
                break;
        }
    }

    @Override // r4
    public final void c(View view, v4 v4Var) {
        byte b = this.d;
        Object obj = this.e;
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        switch (b) {
            case 0:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, v4Var.a);
                qd9 qd9Var = (qd9) obj;
                boolean e = qd9Var.e();
                RecyclerView recyclerView = qd9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(foc.class.getName());
                foc focVar = (foc) obj;
                sz7 sz7Var = focVar.e;
                accessibilityNodeInfo.setScrollable(sz7Var != null && sz7Var.b() > 1);
                if (focVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (focVar.canScrollHorizontally(-1)) {
                    v4Var.a(TLObject.FLAG_13);
                    break;
                }
                break;
        }
    }

    @Override // r4
    public final boolean d(View view, int i, Bundle bundle) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                qd9 qd9Var = (qd9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = qd9Var.e();
                    RecyclerView recyclerView = qd9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        dj2 dj2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                foc focVar = (foc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (focVar.canScrollHorizontally(1)) {
                            focVar.setCurrentItem(focVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && focVar.canScrollHorizontally(-1)) {
                        focVar.setCurrentItem(focVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public pd9(foc focVar) {
        this.e = focVar;
    }
}
