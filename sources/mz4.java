// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mz4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ mz4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((oz4) view).e.incrementAndGet();
                return;
            default:
                dt1 dt1Var = (dt1) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((oo9) dt1Var.b).iterator();
                    while (it.hasNext()) {
                        ((t85) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    dt1Var.forceLayout();
                }
        }
    }
}
