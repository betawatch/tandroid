// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lu4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ lu4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((nu4) view).e.incrementAndGet();
                return;
            default:
                xo4 xo4Var = (xo4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((gf9) xo4Var.b).iterator();
                    while (it.hasNext()) {
                        ((e25) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    xo4Var.forceLayout();
                }
        }
    }
}
