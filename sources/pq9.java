// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class pq9 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ qq9 b;
    public final /* synthetic */ rq9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ pq9(qq9 qq9Var, rq9 rq9Var, View view) {
        this.b = qq9Var;
        this.c = rq9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        rq9 rq9Var = this.c;
        qq9 qq9Var = this.b;
        switch (b) {
            case 0:
                qq9Var.getClass();
                if (view != null) {
                    view.post(new pq9(qq9Var, rq9Var, view));
                    break;
                }
                break;
            default:
                if (rq9Var != null) {
                    qq9Var.getClass();
                    u87 u87Var = rq9Var.b;
                    if (u87Var != null) {
                        u87Var.N0 = true;
                    }
                    ArrayList arrayList = rq9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        jsb jsbVar = (jsb) obj;
                        if (jsbVar instanceof qq9) {
                            ((qq9) jsbVar).x.clear();
                        }
                    }
                } else {
                    qq9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ pq9(qq9 qq9Var, View view, rq9 rq9Var) {
        this.b = qq9Var;
        this.d = view;
        this.c = rq9Var;
    }
}
