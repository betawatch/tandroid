// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class di9 extends r4 {
    public final /* synthetic */ byte d = 1;
    public final Object e;

    public di9(ei9 ei9Var) {
        this.e = ei9Var;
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
        i58 i58Var;
        switch (this.d) {
            case 1:
                ajf ajfVar = (ajf) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(ajf.class.getName());
                i58 i58Var2 = ajfVar.e;
                if (i58Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (i58Var = ajfVar.e) != null) {
                    accessibilityEvent.setItemCount(i58Var.b());
                    accessibilityEvent.setFromIndex(ajfVar.f);
                    accessibilityEvent.setToIndex(ajfVar.f);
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
                ei9 ei9Var = (ei9) obj;
                boolean e = ei9Var.e();
                RecyclerView recyclerView = ei9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(ajf.class.getName());
                ajf ajfVar = (ajf) obj;
                i58 i58Var = ajfVar.e;
                accessibilityNodeInfo.setScrollable(i58Var != null && i58Var.b() > 1);
                if (ajfVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (ajfVar.canScrollHorizontally(-1)) {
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
                ei9 ei9Var = (ei9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = ei9Var.e();
                    RecyclerView recyclerView = ei9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        jj2 jj2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                ajf ajfVar = (ajf) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (ajfVar.canScrollHorizontally(1)) {
                            ajfVar.setCurrentItem(ajfVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && ajfVar.canScrollHorizontally(-1)) {
                        ajfVar.setCurrentItem(ajfVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public di9(ajf ajfVar) {
        this.e = ajfVar;
    }
}
