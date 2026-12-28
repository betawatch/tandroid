// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lw4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ lw4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((nw4) view).e.incrementAndGet();
                return;
            default:
                zc zcVar = (zc) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((wg9) zcVar.c).iterator();
                    while (it.hasNext()) {
                        ((u55) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    zcVar.forceLayout();
                }
        }
    }
}
