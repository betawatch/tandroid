// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ss9 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ts9 b;
    public final /* synthetic */ us9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ ss9(ts9 ts9Var, us9 us9Var, View view) {
        this.b = ts9Var;
        this.c = us9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        us9 us9Var = this.c;
        ts9 ts9Var = this.b;
        switch (b) {
            case 0:
                ts9Var.getClass();
                if (view != null) {
                    view.post(new ss9(ts9Var, us9Var, view));
                    break;
                }
                break;
            default:
                if (us9Var != null) {
                    ts9Var.getClass();
                    ca7 ca7Var = us9Var.b;
                    if (ca7Var != null) {
                        ca7Var.N0 = true;
                    }
                    ArrayList arrayList = us9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        vub vubVar = (vub) obj;
                        if (vubVar instanceof ts9) {
                            ((ts9) vubVar).x.clear();
                        }
                    }
                } else {
                    ts9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ ss9(ts9 ts9Var, View view, us9 us9Var) {
        this.b = ts9Var;
        this.d = view;
        this.c = us9Var;
    }
}
