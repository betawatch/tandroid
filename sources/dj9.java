// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dj9 extends r4 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public dj9(ej9 ej9Var) {
        this.e = ej9Var;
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
        y48 y48Var;
        switch (this.d) {
            case 1:
                yvc yvcVar = (yvc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(yvc.class.getName());
                y48 y48Var2 = yvcVar.e;
                if (y48Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (y48Var = yvcVar.e) != null) {
                    accessibilityEvent.setItemCount(y48Var.b());
                    accessibilityEvent.setFromIndex(yvcVar.f);
                    accessibilityEvent.setToIndex(yvcVar.f);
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
                ej9 ej9Var = (ej9) obj;
                boolean e = ej9Var.e();
                RecyclerView recyclerView = ej9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(yvc.class.getName());
                yvc yvcVar = (yvc) obj;
                y48 y48Var = yvcVar.e;
                accessibilityNodeInfo.setScrollable(y48Var != null && y48Var.b() > 1);
                if (yvcVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (yvcVar.canScrollHorizontally(-1)) {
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
                ej9 ej9Var = (ej9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = ej9Var.e();
                    RecyclerView recyclerView = ej9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        yj2 yj2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                yvc yvcVar = (yvc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (yvcVar.canScrollHorizontally(1)) {
                            yvcVar.setCurrentItem(yvcVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && yvcVar.canScrollHorizontally(-1)) {
                        yvcVar.setCurrentItem(yvcVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public dj9(yvc yvcVar) {
        this.e = yvcVar;
    }
}
