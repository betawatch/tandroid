// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class do9 extends r4 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public do9(eo9 eo9Var) {
        this.e = eo9Var;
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
        x98 x98Var;
        switch (this.d) {
            case 1:
                z2d z2dVar = (z2d) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(z2d.class.getName());
                x98 x98Var2 = z2dVar.e;
                if (x98Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (x98Var = z2dVar.e) != null) {
                    accessibilityEvent.setItemCount(x98Var.b());
                    accessibilityEvent.setFromIndex(z2dVar.f);
                    accessibilityEvent.setToIndex(z2dVar.f);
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
                eo9 eo9Var = (eo9) obj;
                boolean e = eo9Var.e();
                RecyclerView recyclerView = eo9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(z2d.class.getName());
                z2d z2dVar = (z2d) obj;
                x98 x98Var = z2dVar.e;
                accessibilityNodeInfo.setScrollable(x98Var != null && x98Var.b() > 1);
                if (z2dVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (z2dVar.canScrollHorizontally(-1)) {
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
                eo9 eo9Var = (eo9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = eo9Var.e();
                    RecyclerView recyclerView = eo9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        bl2 bl2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                z2d z2dVar = (z2d) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (z2dVar.canScrollHorizontally(1)) {
                            z2dVar.setCurrentItem(z2dVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && z2dVar.canScrollHorizontally(-1)) {
                        z2dVar.setCurrentItem(z2dVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public do9(z2d z2dVar) {
        this.e = z2dVar;
    }
}
