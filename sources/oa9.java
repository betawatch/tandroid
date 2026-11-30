// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class oa9 extends r4 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public oa9(pa9 pa9Var) {
        this.e = pa9Var;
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
        rw7 rw7Var;
        switch (this.d) {
            case 1:
                wkc wkcVar = (wkc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(wkc.class.getName());
                rw7 rw7Var2 = wkcVar.e;
                if (rw7Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (rw7Var = wkcVar.e) != null) {
                    accessibilityEvent.setItemCount(rw7Var.b());
                    accessibilityEvent.setFromIndex(wkcVar.f);
                    accessibilityEvent.setToIndex(wkcVar.f);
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
                pa9 pa9Var = (pa9) obj;
                boolean e = pa9Var.e();
                RecyclerView recyclerView = pa9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(wkc.class.getName());
                wkc wkcVar = (wkc) obj;
                rw7 rw7Var = wkcVar.e;
                accessibilityNodeInfo.setScrollable(rw7Var != null && rw7Var.b() > 1);
                if (wkcVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (wkcVar.canScrollHorizontally(-1)) {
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
                pa9 pa9Var = (pa9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = pa9Var.e();
                    RecyclerView recyclerView = pa9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        wh2 wh2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                wkc wkcVar = (wkc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (wkcVar.canScrollHorizontally(1)) {
                            wkcVar.setCurrentItem(wkcVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && wkcVar.canScrollHorizontally(-1)) {
                        wkcVar.setCurrentItem(wkcVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public oa9(wkc wkcVar) {
        this.e = wkcVar;
    }
}
