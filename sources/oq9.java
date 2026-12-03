// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class oq9 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pq9 b;
    public final /* synthetic */ qq9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ oq9(pq9 pq9Var, qq9 qq9Var, View view) {
        this.b = pq9Var;
        this.c = qq9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        qq9 qq9Var = this.c;
        pq9 pq9Var = this.b;
        switch (b) {
            case 0:
                pq9Var.getClass();
                if (view != null) {
                    view.post(new oq9(pq9Var, qq9Var, view));
                    break;
                }
                break;
            default:
                if (qq9Var != null) {
                    pq9Var.getClass();
                    s87 s87Var = qq9Var.b;
                    if (s87Var != null) {
                        s87Var.N0 = true;
                    }
                    ArrayList arrayList = qq9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        isb isbVar = (isb) obj;
                        if (isbVar instanceof pq9) {
                            ((pq9) isbVar).x.clear();
                        }
                    }
                } else {
                    pq9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ oq9(pq9 pq9Var, View view, qq9 qq9Var) {
        this.b = pq9Var;
        this.d = view;
        this.c = qq9Var;
    }
}
