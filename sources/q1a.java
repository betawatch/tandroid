// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class q1a implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ r1a b;
    public final /* synthetic */ s1a c;
    public final /* synthetic */ View d;

    public /* synthetic */ q1a(r1a r1aVar, s1a s1aVar, View view) {
        this.b = r1aVar;
        this.c = s1aVar;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        s1a s1aVar = this.c;
        r1a r1aVar = this.b;
        switch (b) {
            case 0:
                r1aVar.getClass();
                if (view != null) {
                    view.post(new q1a(r1aVar, s1aVar, view));
                    break;
                }
                break;
            default:
                if (s1aVar != null) {
                    r1aVar.getClass();
                    qh7 qh7Var = s1aVar.b;
                    if (qh7Var != null) {
                        qh7Var.N0 = true;
                    }
                    ArrayList arrayList = s1aVar.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        p5c p5cVar = (p5c) obj;
                        if (p5cVar instanceof r1a) {
                            ((r1a) p5cVar).x.clear();
                        }
                    }
                } else {
                    r1aVar.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ q1a(r1a r1aVar, View view, s1a s1aVar) {
        this.b = r1aVar;
        this.d = view;
        this.c = s1aVar;
    }
}
