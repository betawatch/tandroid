// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class nn9 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ on9 b;
    public final /* synthetic */ pn9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ nn9(on9 on9Var, pn9 pn9Var, View view) {
        this.b = on9Var;
        this.c = pn9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        pn9 pn9Var = this.c;
        on9 on9Var = this.b;
        switch (b) {
            case 0:
                on9Var.getClass();
                if (view != null) {
                    view.post(new nn9(on9Var, pn9Var, view));
                    break;
                }
                break;
            default:
                if (pn9Var != null) {
                    on9Var.getClass();
                    y57 y57Var = pn9Var.b;
                    if (y57Var != null) {
                        y57Var.N0 = true;
                    }
                    ArrayList arrayList = pn9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        apb apbVar = (apb) obj;
                        if (apbVar instanceof on9) {
                            ((on9) apbVar).x.clear();
                        }
                    }
                } else {
                    on9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ nn9(on9 on9Var, View view, pn9 pn9Var) {
        this.b = on9Var;
        this.d = view;
        this.c = pn9Var;
    }
}
