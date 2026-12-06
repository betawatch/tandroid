// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class es9 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ fs9 b;
    public final /* synthetic */ gs9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ es9(fs9 fs9Var, gs9 gs9Var, View view) {
        this.b = fs9Var;
        this.c = gs9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        gs9 gs9Var = this.c;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                fs9Var.getClass();
                if (view != null) {
                    view.post(new es9(fs9Var, gs9Var, view));
                    break;
                }
                break;
            default:
                if (gs9Var != null) {
                    fs9Var.getClass();
                    k97 k97Var = gs9Var.b;
                    if (k97Var != null) {
                        k97Var.N0 = true;
                    }
                    ArrayList arrayList = gs9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        dub dubVar = (dub) obj;
                        if (dubVar instanceof fs9) {
                            ((fs9) dubVar).x.clear();
                        }
                    }
                } else {
                    fs9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ es9(fs9 fs9Var, View view, gs9 gs9Var) {
        this.b = fs9Var;
        this.d = view;
        this.c = gs9Var;
    }
}
