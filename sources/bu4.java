// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bu4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ bu4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((du4) view).e.incrementAndGet();
                return;
            default:
                no4 no4Var = (no4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((ae9) no4Var.b).iterator();
                    while (it.hasNext()) {
                        ((u15) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    no4Var.forceLayout();
                }
        }
    }
}
