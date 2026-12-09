// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uu4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ uu4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((wu4) view).e.incrementAndGet();
                return;
            default:
                ep4 ep4Var = (ep4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((ug9) ep4Var.b).iterator();
                    while (it.hasNext()) {
                        ((p35) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    ep4Var.forceLayout();
                }
        }
    }
}
