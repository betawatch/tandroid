// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ RecyclerView b;

    public /* synthetic */ nf9(RecyclerView recyclerView, byte b) {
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
                tf9 tf9Var = recyclerView.g0;
                if (tf9Var != null) {
                    tf9Var.m();
                }
                recyclerView.E0 = false;
                break;
        }
    }
}
