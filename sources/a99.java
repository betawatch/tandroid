// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a99 extends t4 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public a99(b99 b99Var) {
        this.e = b99Var;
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
        iy7 iy7Var;
        switch (this.d) {
            case 1:
                drf drfVar = (drf) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(drf.class.getName());
                iy7 iy7Var2 = drfVar.e;
                if (iy7Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (iy7Var = drfVar.e) != null) {
                    accessibilityEvent.setItemCount(iy7Var.b());
                    accessibilityEvent.setFromIndex(drfVar.f);
                    accessibilityEvent.setToIndex(drfVar.f);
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
                b99 b99Var = (b99) obj;
                boolean e = b99Var.e();
                RecyclerView recyclerView = b99Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, x4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = x4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                x4Var.i(drf.class.getName());
                drf drfVar = (drf) obj;
                iy7 iy7Var = drfVar.e;
                accessibilityNodeInfo.setScrollable(iy7Var != null && iy7Var.b() > 1);
                if (drfVar.canScrollHorizontally(1)) {
                    x4Var.a(TLObject.FLAG_12);
                }
                if (drfVar.canScrollHorizontally(-1)) {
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
                b99 b99Var = (b99) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = b99Var.e();
                    RecyclerView recyclerView = b99Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        bh2 bh2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                drf drfVar = (drf) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (drfVar.canScrollHorizontally(1)) {
                            drfVar.setCurrentItem(drfVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && drfVar.canScrollHorizontally(-1)) {
                        drfVar.setCurrentItem(drfVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public a99(drf drfVar) {
        this.e = drfVar;
    }
}
