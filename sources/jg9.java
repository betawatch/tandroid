// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jg9 extends r4 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public jg9(kg9 kg9Var) {
        this.e = kg9Var;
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
        m28 m28Var;
        switch (this.d) {
            case 1:
                wqc wqcVar = (wqc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(wqc.class.getName());
                m28 m28Var2 = wqcVar.e;
                if (m28Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (m28Var = wqcVar.e) != null) {
                    accessibilityEvent.setItemCount(m28Var.b());
                    accessibilityEvent.setFromIndex(wqcVar.f);
                    accessibilityEvent.setToIndex(wqcVar.f);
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
                kg9 kg9Var = (kg9) obj;
                boolean e = kg9Var.e();
                RecyclerView recyclerView = kg9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(wqc.class.getName());
                wqc wqcVar = (wqc) obj;
                m28 m28Var = wqcVar.e;
                accessibilityNodeInfo.setScrollable(m28Var != null && m28Var.b() > 1);
                if (wqcVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (wqcVar.canScrollHorizontally(-1)) {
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
                kg9 kg9Var = (kg9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = kg9Var.e();
                    RecyclerView recyclerView = kg9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        mj2 mj2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                wqc wqcVar = (wqc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (wqcVar.canScrollHorizontally(1)) {
                            wqcVar.setCurrentItem(wqcVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && wqcVar.canScrollHorizontally(-1)) {
                        wqcVar.setCurrentItem(wqcVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public jg9(wqc wqcVar) {
        this.e = wqcVar;
    }
}
