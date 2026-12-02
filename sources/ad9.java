// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ad9 extends r4 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public ad9(bd9 bd9Var) {
        this.e = bd9Var;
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
        dz7 dz7Var;
        switch (this.d) {
            case 1:
                lnc lncVar = (lnc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(lnc.class.getName());
                dz7 dz7Var2 = lncVar.e;
                if (dz7Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (dz7Var = lncVar.e) != null) {
                    accessibilityEvent.setItemCount(dz7Var.b());
                    accessibilityEvent.setFromIndex(lncVar.f);
                    accessibilityEvent.setToIndex(lncVar.f);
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
                bd9 bd9Var = (bd9) obj;
                boolean e = bd9Var.e();
                RecyclerView recyclerView = bd9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(lnc.class.getName());
                lnc lncVar = (lnc) obj;
                dz7 dz7Var = lncVar.e;
                accessibilityNodeInfo.setScrollable(dz7Var != null && dz7Var.b() > 1);
                if (lncVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (lncVar.canScrollHorizontally(-1)) {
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
                bd9 bd9Var = (bd9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = bd9Var.e();
                    RecyclerView recyclerView = bd9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        qi2 qi2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                lnc lncVar = (lnc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (lncVar.canScrollHorizontally(1)) {
                            lncVar.setCurrentItem(lncVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && lncVar.canScrollHorizontally(-1)) {
                        lncVar.setCurrentItem(lncVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public ad9(lnc lncVar) {
        this.e = lncVar;
    }
}
