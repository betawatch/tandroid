// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fh9 extends r4 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public fh9(gh9 gh9Var) {
        this.e = gh9Var;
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
        g38 g38Var;
        switch (this.d) {
            case 1:
                nsc nscVar = (nsc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(nsc.class.getName());
                g38 g38Var2 = nscVar.e;
                if (g38Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (g38Var = nscVar.e) != null) {
                    accessibilityEvent.setItemCount(g38Var.b());
                    accessibilityEvent.setFromIndex(nscVar.f);
                    accessibilityEvent.setToIndex(nscVar.f);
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
                gh9 gh9Var = (gh9) obj;
                boolean e = gh9Var.e();
                RecyclerView recyclerView = gh9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(nsc.class.getName());
                nsc nscVar = (nsc) obj;
                g38 g38Var = nscVar.e;
                accessibilityNodeInfo.setScrollable(g38Var != null && g38Var.b() > 1);
                if (nscVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (nscVar.canScrollHorizontally(-1)) {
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
                gh9 gh9Var = (gh9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = gh9Var.e();
                    RecyclerView recyclerView = gh9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        yj2 yj2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                nsc nscVar = (nsc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (nscVar.canScrollHorizontally(1)) {
                            nscVar.setCurrentItem(nscVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && nscVar.canScrollHorizontally(-1)) {
                        nscVar.setCurrentItem(nscVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public fh9(nsc nscVar) {
        this.e = nscVar;
    }
}
