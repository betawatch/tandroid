// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ RecyclerView b;

    public /* synthetic */ c89(RecyclerView recyclerView, byte b) {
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
                i89 i89Var = recyclerView.g0;
                if (i89Var != null) {
                    i89Var.m();
                }
                recyclerView.E0 = false;
                break;
        }
    }
}
