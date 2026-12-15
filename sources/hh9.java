// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hh9 extends r4 {
    public final RecyclerView d;
    public final gh9 e = new gh9(this);

    public hh9(RecyclerView recyclerView) {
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
            ob6 ob6Var = (ob6) recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = ob6Var.b;
            yj2 yj2Var = recyclerView2.b;
            if (accessibilityEvent != null) {
                boolean z = true;
                if (!recyclerView2.canScrollVertically(1) && !ob6Var.b.canScrollVertically(-1) && !ob6Var.b.canScrollHorizontally(-1) && !ob6Var.b.canScrollHorizontally(1)) {
                    z = false;
                }
                accessibilityEvent.setScrollable(z);
                jg9 jg9Var = ob6Var.b.x;
                if (jg9Var != null) {
                    accessibilityEvent.setItemCount(jg9Var.b());
                }
            }
            if (ob6Var.r() > 0) {
                accessibilityEvent.setFromIndex(ob6Var.K0());
                accessibilityEvent.setToIndex(ob6Var.M0());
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
            qg9 layoutManager = recyclerView.getLayoutManager();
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
                qg9 layoutManager = recyclerView.getLayoutManager();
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
