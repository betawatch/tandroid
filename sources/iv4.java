// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iv4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ iv4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((kv4) view).e.incrementAndGet();
                return;
            default:
                ls1 ls1Var = (ls1) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((qh9) ls1Var.b).iterator();
                    while (it.hasNext()) {
                        ((d45) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    ls1Var.forceLayout();
                }
        }
    }
}
