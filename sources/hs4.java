// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hs4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ hs4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((js4) view).e.incrementAndGet();
                return;
            default:
                sm4 sm4Var = (sm4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((za9) sm4Var.b).iterator();
                    while (it.hasNext()) {
                        ((jz4) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    sm4Var.forceLayout();
                }
        }
    }
}
