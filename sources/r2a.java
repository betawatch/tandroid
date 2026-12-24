// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class r2a implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ s2a b;
    public final /* synthetic */ t2a c;
    public final /* synthetic */ View d;

    public /* synthetic */ r2a(s2a s2aVar, t2a t2aVar, View view) {
        this.b = s2aVar;
        this.c = t2aVar;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        t2a t2aVar = this.c;
        s2a s2aVar = this.b;
        switch (b) {
            case 0:
                s2aVar.getClass();
                if (view != null) {
                    view.post(new r2a(s2aVar, t2aVar, view));
                    break;
                }
                break;
            default:
                if (t2aVar != null) {
                    s2aVar.getClass();
                    fi7 fi7Var = t2aVar.b;
                    if (fi7Var != null) {
                        fi7Var.N0 = true;
                    }
                    ArrayList arrayList = t2aVar.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        w6c w6cVar = (w6c) obj;
                        if (w6cVar instanceof s2a) {
                            ((s2a) w6cVar).x.clear();
                        }
                    }
                } else {
                    s2aVar.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ r2a(s2a s2aVar, View view, t2a t2aVar) {
        this.b = s2aVar;
        this.d = view;
        this.c = t2aVar;
    }
}
