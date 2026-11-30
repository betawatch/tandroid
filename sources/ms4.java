// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ms4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ ms4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((os4) view).e.incrementAndGet();
                return;
            default:
                xm4 xm4Var = (xm4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((gc9) xm4Var.b).iterator();
                    while (it.hasNext()) {
                        ((e05) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    xm4Var.forceLayout();
                }
        }
    }
}
