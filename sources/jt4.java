// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jt4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ jt4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((lt4) view).e.incrementAndGet();
                return;
            default:
                vn4 vn4Var = (vn4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((kd9) vn4Var.b).iterator();
                    while (it.hasNext()) {
                        ((b15) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    vn4Var.forceLayout();
                }
        }
    }
}
