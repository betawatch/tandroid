// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ub9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ RecyclerView b;

    public /* synthetic */ ub9(RecyclerView recyclerView, byte b) {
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
                ac9 ac9Var = recyclerView.g0;
                if (ac9Var != null) {
                    ac9Var.m();
                }
                recyclerView.E0 = false;
                break;
        }
    }
}
