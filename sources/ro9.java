// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ro9 extends r4 {
    public final /* synthetic */ byte d = 1;
    public final Object e;

    public ro9(so9 so9Var) {
        this.e = so9Var;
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
        ia8 ia8Var;
        switch (this.d) {
            case 1:
                ane aneVar = (ane) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(ane.class.getName());
                ia8 ia8Var2 = aneVar.e;
                if (ia8Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (ia8Var = aneVar.e) != null) {
                    accessibilityEvent.setItemCount(ia8Var.b());
                    accessibilityEvent.setFromIndex(aneVar.f);
                    accessibilityEvent.setToIndex(aneVar.f);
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
                so9 so9Var = (so9) obj;
                boolean e = so9Var.e();
                RecyclerView recyclerView = so9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(ane.class.getName());
                ane aneVar = (ane) obj;
                ia8 ia8Var = aneVar.e;
                accessibilityNodeInfo.setScrollable(ia8Var != null && ia8Var.b() > 1);
                if (aneVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (aneVar.canScrollHorizontally(-1)) {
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
                so9 so9Var = (so9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = so9Var.e();
                    RecyclerView recyclerView = so9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        ul2 ul2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                ane aneVar = (ane) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (aneVar.canScrollHorizontally(1)) {
                            aneVar.setCurrentItem(aneVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && aneVar.canScrollHorizontally(-1)) {
                        aneVar.setCurrentItem(aneVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public ro9(ane aneVar) {
        this.e = aneVar;
    }
}
