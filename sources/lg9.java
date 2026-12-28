// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lg9 extends r4 {
    public final /* synthetic */ byte d = 1;
    public final Object e;

    public lg9(mg9 mg9Var) {
        this.e = mg9Var;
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
        p38 p38Var;
        switch (this.d) {
            case 1:
                dff dffVar = (dff) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(dff.class.getName());
                p38 p38Var2 = dffVar.e;
                if (p38Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (p38Var = dffVar.e) != null) {
                    accessibilityEvent.setItemCount(p38Var.b());
                    accessibilityEvent.setFromIndex(dffVar.f);
                    accessibilityEvent.setToIndex(dffVar.f);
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
                mg9 mg9Var = (mg9) obj;
                boolean e = mg9Var.e();
                RecyclerView recyclerView = mg9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(dff.class.getName());
                dff dffVar = (dff) obj;
                p38 p38Var = dffVar.e;
                accessibilityNodeInfo.setScrollable(p38Var != null && p38Var.b() > 1);
                if (dffVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (dffVar.canScrollHorizontally(-1)) {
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
                mg9 mg9Var = (mg9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = mg9Var.e();
                    RecyclerView recyclerView = mg9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        ij2 ij2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                dff dffVar = (dff) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (dffVar.canScrollHorizontally(1)) {
                            dffVar.setCurrentItem(dffVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && dffVar.canScrollHorizontally(-1)) {
                        dffVar.setCurrentItem(dffVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public lg9(dff dffVar) {
        this.e = dffVar;
    }
}
