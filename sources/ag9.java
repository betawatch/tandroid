// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ag9 extends r4 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public ag9(bg9 bg9Var) {
        this.e = bg9Var;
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
        b28 b28Var;
        switch (this.d) {
            case 1:
                mqc mqcVar = (mqc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(mqc.class.getName());
                b28 b28Var2 = mqcVar.e;
                if (b28Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (b28Var = mqcVar.e) != null) {
                    accessibilityEvent.setItemCount(b28Var.b());
                    accessibilityEvent.setFromIndex(mqcVar.f);
                    accessibilityEvent.setToIndex(mqcVar.f);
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
                bg9 bg9Var = (bg9) obj;
                boolean e = bg9Var.e();
                RecyclerView recyclerView = bg9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(mqc.class.getName());
                mqc mqcVar = (mqc) obj;
                b28 b28Var = mqcVar.e;
                accessibilityNodeInfo.setScrollable(b28Var != null && b28Var.b() > 1);
                if (mqcVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (mqcVar.canScrollHorizontally(-1)) {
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
                bg9 bg9Var = (bg9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = bg9Var.e();
                    RecyclerView recyclerView = bg9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        mj2 mj2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                mqc mqcVar = (mqc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (mqcVar.canScrollHorizontally(1)) {
                            mqcVar.setCurrentItem(mqcVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && mqcVar.canScrollHorizontally(-1)) {
                        mqcVar.setCurrentItem(mqcVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public ag9(mqc mqcVar) {
        this.e = mqcVar;
    }
}
