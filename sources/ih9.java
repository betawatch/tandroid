// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ih9 extends r4 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public ih9(jh9 jh9Var) {
        this.e = jh9Var;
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
        k38 k38Var;
        switch (this.d) {
            case 1:
                rsc rscVar = (rsc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(rsc.class.getName());
                k38 k38Var2 = rscVar.e;
                if (k38Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (k38Var = rscVar.e) != null) {
                    accessibilityEvent.setItemCount(k38Var.b());
                    accessibilityEvent.setFromIndex(rscVar.f);
                    accessibilityEvent.setToIndex(rscVar.f);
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
                jh9 jh9Var = (jh9) obj;
                boolean e = jh9Var.e();
                RecyclerView recyclerView = jh9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(rsc.class.getName());
                rsc rscVar = (rsc) obj;
                k38 k38Var = rscVar.e;
                accessibilityNodeInfo.setScrollable(k38Var != null && k38Var.b() > 1);
                if (rscVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (rscVar.canScrollHorizontally(-1)) {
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
                jh9 jh9Var = (jh9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = jh9Var.e();
                    RecyclerView recyclerView = jh9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        yj2 yj2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                rsc rscVar = (rsc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (rscVar.canScrollHorizontally(1)) {
                            rscVar.setCurrentItem(rscVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && rscVar.canScrollHorizontally(-1)) {
                        rscVar.setCurrentItem(rscVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public ih9(rsc rscVar) {
        this.e = rscVar;
    }
}
