// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gh9 extends r4 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public gh9(hh9 hh9Var) {
        this.e = hh9Var;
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
        h38 h38Var;
        switch (this.d) {
            case 1:
                psc pscVar = (psc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(psc.class.getName());
                h38 h38Var2 = pscVar.e;
                if (h38Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (h38Var = pscVar.e) != null) {
                    accessibilityEvent.setItemCount(h38Var.b());
                    accessibilityEvent.setFromIndex(pscVar.f);
                    accessibilityEvent.setToIndex(pscVar.f);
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
                hh9 hh9Var = (hh9) obj;
                boolean e = hh9Var.e();
                RecyclerView recyclerView = hh9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(psc.class.getName());
                psc pscVar = (psc) obj;
                h38 h38Var = pscVar.e;
                accessibilityNodeInfo.setScrollable(h38Var != null && h38Var.b() > 1);
                if (pscVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (pscVar.canScrollHorizontally(-1)) {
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
                hh9 hh9Var = (hh9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = hh9Var.e();
                    RecyclerView recyclerView = hh9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        yj2 yj2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                psc pscVar = (psc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (pscVar.canScrollHorizontally(1)) {
                            pscVar.setCurrentItem(pscVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && pscVar.canScrollHorizontally(-1)) {
                        pscVar.setCurrentItem(pscVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public gh9(psc pscVar) {
        this.e = pscVar;
    }
}
