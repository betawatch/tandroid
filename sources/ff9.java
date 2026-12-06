// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ff9 extends r4 {
    public final /* synthetic */ byte d = 1;
    public final Object e;

    public ff9(gf9 gf9Var) {
        this.e = gf9Var;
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
        h18 h18Var;
        switch (this.d) {
            case 1:
                cqc cqcVar = (cqc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(cqc.class.getName());
                h18 h18Var2 = cqcVar.e;
                if (h18Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (h18Var = cqcVar.e) != null) {
                    accessibilityEvent.setItemCount(h18Var.b());
                    accessibilityEvent.setFromIndex(cqcVar.f);
                    accessibilityEvent.setToIndex(cqcVar.f);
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
                gf9 gf9Var = (gf9) obj;
                boolean e = gf9Var.e();
                RecyclerView recyclerView = gf9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(cqc.class.getName());
                cqc cqcVar = (cqc) obj;
                h18 h18Var = cqcVar.e;
                accessibilityNodeInfo.setScrollable(h18Var != null && h18Var.b() > 1);
                if (cqcVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (cqcVar.canScrollHorizontally(-1)) {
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
                gf9 gf9Var = (gf9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = gf9Var.e();
                    RecyclerView recyclerView = gf9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        ij2 ij2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                cqc cqcVar = (cqc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (cqcVar.canScrollHorizontally(1)) {
                            cqcVar.setCurrentItem(cqcVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && cqcVar.canScrollHorizontally(-1)) {
                        cqcVar.setCurrentItem(cqcVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public ff9(cqc cqcVar) {
        this.e = cqcVar;
    }
}
