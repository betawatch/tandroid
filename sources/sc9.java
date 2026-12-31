// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sc9 extends t4 {
    public final /* synthetic */ byte d = 1;
    public final Object e;

    public sc9(tc9 tc9Var) {
        this.e = tc9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r1.b() <= 1) goto L10;
     */
    @Override // t4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        boolean z;
        y08 y08Var;
        switch (this.d) {
            case 1:
                erf erfVar = (erf) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(erf.class.getName());
                y08 y08Var2 = erfVar.e;
                if (y08Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (y08Var = erfVar.e) != null) {
                    accessibilityEvent.setItemCount(y08Var.b());
                    accessibilityEvent.setFromIndex(erfVar.f);
                    accessibilityEvent.setToIndex(erfVar.f);
                    break;
                }
                break;
            default:
                super.b(view, accessibilityEvent);
                break;
        }
    }

    @Override // t4
    public final void c(View view, x4 x4Var) {
        byte b = this.d;
        Object obj = this.e;
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        switch (b) {
            case 0:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, x4Var.a);
                tc9 tc9Var = (tc9) obj;
                boolean e = tc9Var.e();
                RecyclerView recyclerView = tc9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, x4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = x4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                x4Var.i(erf.class.getName());
                erf erfVar = (erf) obj;
                y08 y08Var = erfVar.e;
                accessibilityNodeInfo.setScrollable(y08Var != null && y08Var.b() > 1);
                if (erfVar.canScrollHorizontally(1)) {
                    x4Var.a(TLObject.FLAG_12);
                }
                if (erfVar.canScrollHorizontally(-1)) {
                    x4Var.a(TLObject.FLAG_13);
                    break;
                }
                break;
        }
    }

    @Override // t4
    public final boolean d(View view, int i, Bundle bundle) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                tc9 tc9Var = (tc9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = tc9Var.e();
                    RecyclerView recyclerView = tc9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        xh2 xh2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                erf erfVar = (erf) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (erfVar.canScrollHorizontally(1)) {
                            erfVar.setCurrentItem(erfVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && erfVar.canScrollHorizontally(-1)) {
                        erfVar.setCurrentItem(erfVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public sc9(erf erfVar) {
        this.e = erfVar;
    }
}
