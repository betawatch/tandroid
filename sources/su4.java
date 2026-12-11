// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class su4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ su4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((uu4) view).e.incrementAndGet();
                return;
            default:
                cp4 cp4Var = (cp4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((lg9) cp4Var.b).iterator();
                    while (it.hasNext()) {
                        ((p35) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    cp4Var.forceLayout();
                }
        }
    }
}
