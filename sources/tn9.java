// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ RecyclerView b;

    public /* synthetic */ tn9(RecyclerView recyclerView, byte b) {
        this.a = b;
        this.b = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RecyclerView recyclerView = this.b;
        switch (b) {
            case 0:
                if (recyclerView.M && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.K) {
                        recyclerView.requestLayout();
                        break;
                    } else if (!recyclerView.P) {
                        recyclerView.s();
                        break;
                    } else {
                        recyclerView.O = true;
                        break;
                    }
                }
                break;
            default:
                zn9 zn9Var = recyclerView.g0;
                if (zn9Var != null) {
                    zn9Var.m();
                }
                recyclerView.E0 = false;
                break;
        }
    }
}
