// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class l1a implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ m1a b;
    public final /* synthetic */ n1a c;
    public final /* synthetic */ View d;

    public /* synthetic */ l1a(m1a m1aVar, n1a n1aVar, View view) {
        this.b = m1aVar;
        this.c = n1aVar;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        n1a n1aVar = this.c;
        m1a m1aVar = this.b;
        switch (b) {
            case 0:
                m1aVar.getClass();
                if (view != null) {
                    view.post(new l1a(m1aVar, n1aVar, view));
                    break;
                }
                break;
            default:
                if (n1aVar != null) {
                    m1aVar.getClass();
                    hh7 hh7Var = n1aVar.b;
                    if (hh7Var != null) {
                        hh7Var.N0 = true;
                    }
                    ArrayList arrayList = n1aVar.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        rod rodVar = (rod) obj;
                        if (rodVar instanceof m1a) {
                            ((m1a) rodVar).x.clear();
                        }
                    }
                } else {
                    m1aVar.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ l1a(m1a m1aVar, View view, n1a n1aVar) {
        this.b = m1aVar;
        this.d = view;
        this.c = n1aVar;
    }
}
