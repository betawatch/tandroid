// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class it4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ it4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((kt4) view).e.incrementAndGet();
                return;
            default:
                un4 un4Var = (un4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((ld9) un4Var.b).iterator();
                    while (it.hasNext()) {
                        ((a15) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    un4Var.forceLayout();
                }
        }
    }
}
