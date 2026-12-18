// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ RecyclerView b;

    public /* synthetic */ fn9(RecyclerView recyclerView, byte b) {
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
                ln9 ln9Var = recyclerView.g0;
                if (ln9Var != null) {
                    ln9Var.m();
                }
                recyclerView.E0 = false;
                break;
        }
    }
}
