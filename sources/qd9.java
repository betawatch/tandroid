// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class qd9 extends r4 {
    public final /* synthetic */ byte d = 1;
    public final Object e;

    public qd9(rd9 rd9Var) {
        this.e = rd9Var;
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
        tz7 tz7Var;
        switch (this.d) {
            case 1:
                goc gocVar = (goc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(goc.class.getName());
                tz7 tz7Var2 = gocVar.e;
                if (tz7Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (tz7Var = gocVar.e) != null) {
                    accessibilityEvent.setItemCount(tz7Var.b());
                    accessibilityEvent.setFromIndex(gocVar.f);
                    accessibilityEvent.setToIndex(gocVar.f);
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
                rd9 rd9Var = (rd9) obj;
                boolean e = rd9Var.e();
                RecyclerView recyclerView = rd9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(goc.class.getName());
                goc gocVar = (goc) obj;
                tz7 tz7Var = gocVar.e;
                accessibilityNodeInfo.setScrollable(tz7Var != null && tz7Var.b() > 1);
                if (gocVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (gocVar.canScrollHorizontally(-1)) {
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
                rd9 rd9Var = (rd9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = rd9Var.e();
                    RecyclerView recyclerView = rd9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        dj2 dj2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                goc gocVar = (goc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (gocVar.canScrollHorizontally(1)) {
                            gocVar.setCurrentItem(gocVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && gocVar.canScrollHorizontally(-1)) {
                        gocVar.setCurrentItem(gocVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public qd9(goc gocVar) {
        this.e = gocVar;
    }
}
