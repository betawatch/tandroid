// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ch9 extends r4 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public ch9(dh9 dh9Var) {
        this.e = dh9Var;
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
        c38 c38Var;
        switch (this.d) {
            case 1:
                fsc fscVar = (fsc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(fsc.class.getName());
                c38 c38Var2 = fscVar.e;
                if (c38Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (c38Var = fscVar.e) != null) {
                    accessibilityEvent.setItemCount(c38Var.b());
                    accessibilityEvent.setFromIndex(fscVar.f);
                    accessibilityEvent.setToIndex(fscVar.f);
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
                dh9 dh9Var = (dh9) obj;
                boolean e = dh9Var.e();
                RecyclerView recyclerView = dh9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(fsc.class.getName());
                fsc fscVar = (fsc) obj;
                c38 c38Var = fscVar.e;
                accessibilityNodeInfo.setScrollable(c38Var != null && c38Var.b() > 1);
                if (fscVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (fscVar.canScrollHorizontally(-1)) {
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
                dh9 dh9Var = (dh9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = dh9Var.e();
                    RecyclerView recyclerView = dh9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        yj2 yj2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                fsc fscVar = (fsc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (fscVar.canScrollHorizontally(1)) {
                            fscVar.setCurrentItem(fscVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && fscVar.canScrollHorizontally(-1)) {
                        fscVar.setCurrentItem(fscVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public ch9(fsc fscVar) {
        this.e = fscVar;
    }
}
