// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qp9 extends r4 {
    public final /* synthetic */ byte d = 1;
    public final Object e;

    public qp9(rp9 rp9Var) {
        this.e = rp9Var;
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
        ib8 ib8Var;
        switch (this.d) {
            case 1:
                poe poeVar = (poe) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(poe.class.getName());
                ib8 ib8Var2 = poeVar.e;
                if (ib8Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (ib8Var = poeVar.e) != null) {
                    accessibilityEvent.setItemCount(ib8Var.b());
                    accessibilityEvent.setFromIndex(poeVar.f);
                    accessibilityEvent.setToIndex(poeVar.f);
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
                rp9 rp9Var = (rp9) obj;
                boolean e = rp9Var.e();
                RecyclerView recyclerView = rp9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(poe.class.getName());
                poe poeVar = (poe) obj;
                ib8 ib8Var = poeVar.e;
                accessibilityNodeInfo.setScrollable(ib8Var != null && ib8Var.b() > 1);
                if (poeVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (poeVar.canScrollHorizontally(-1)) {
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
                rp9 rp9Var = (rp9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = rp9Var.e();
                    RecyclerView recyclerView = rp9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        vl2 vl2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                poe poeVar = (poe) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (poeVar.canScrollHorizontally(1)) {
                            poeVar.setCurrentItem(poeVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && poeVar.canScrollHorizontally(-1)) {
                        poeVar.setCurrentItem(poeVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public qp9(poe poeVar) {
        this.e = poeVar;
    }
}
