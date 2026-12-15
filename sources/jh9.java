// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jh9 extends r4 {
    public final RecyclerView d;
    public final ih9 e = new ih9(this);

    public jh9(RecyclerView recyclerView) {
        this.d = recyclerView;
    }

    @Override // r4
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        super.b(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || e()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            qb6 qb6Var = (qb6) recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = qb6Var.b;
            yj2 yj2Var = recyclerView2.b;
            if (accessibilityEvent != null) {
                boolean z = true;
                if (!recyclerView2.canScrollVertically(1) && !qb6Var.b.canScrollVertically(-1) && !qb6Var.b.canScrollHorizontally(-1) && !qb6Var.b.canScrollHorizontally(1)) {
                    z = false;
                }
                accessibilityEvent.setScrollable(z);
                lg9 lg9Var = qb6Var.b.x;
                if (lg9Var != null) {
                    accessibilityEvent.setItemCount(lg9Var.b());
                }
            }
            if (qb6Var.r() > 0) {
                accessibilityEvent.setFromIndex(qb6Var.K0());
                accessibilityEvent.setToIndex(qb6Var.M0());
            }
        }
    }

    @Override // r4
    public final void c(View view, v4 v4Var) {
        this.a.onInitializeAccessibilityNodeInfo(view, v4Var.a);
        if (e()) {
            return;
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView.getLayoutManager() != null) {
            sg9 layoutManager = recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = layoutManager.b;
            layoutManager.R(recyclerView2.b, recyclerView2.v0, v4Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0082 A[ADDED_TO_REGION] */
    @Override // r4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(View view, int i, Bundle bundle) {
        int E;
        int C;
        if (super.d(view, i, bundle)) {
            return true;
        }
        if (!e()) {
            RecyclerView recyclerView = this.d;
            if (recyclerView.getLayoutManager() != null) {
                sg9 layoutManager = recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = layoutManager.b;
                yj2 yj2Var = recyclerView2.b;
                if (i == 4096) {
                    E = recyclerView2.canScrollVertically(1) ? (layoutManager.n - layoutManager.E()) - layoutManager.B() : 0;
                    if (layoutManager.b.canScrollHorizontally(1)) {
                        C = (layoutManager.m - layoutManager.C()) - layoutManager.D();
                        if (E == 0) {
                        }
                        layoutManager.b.B0(C, E, null);
                        return true;
                    }
                    C = 0;
                    if (E == 0) {
                    }
                    layoutManager.b.B0(C, E, null);
                    return true;
                }
                if (i != 8192) {
                    E = 0;
                    C = 0;
                } else {
                    E = recyclerView2.canScrollVertically(-1) ? -((layoutManager.n - layoutManager.E()) - layoutManager.B()) : 0;
                    if (layoutManager.b.canScrollHorizontally(-1)) {
                        C = -((layoutManager.m - layoutManager.C()) - layoutManager.D());
                    }
                    C = 0;
                }
                if (E == 0 || C != 0) {
                    layoutManager.b.B0(C, E, null);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean e() {
        RecyclerView recyclerView = this.d;
        return recyclerView.c0() || recyclerView.v0.g;
    }
}
