// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class du4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ du4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((fu4) view).e.incrementAndGet();
                return;
            default:
                po4 po4Var = (po4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((be9) po4Var.b).iterator();
                    while (it.hasNext()) {
                        ((w15) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    po4Var.forceLayout();
                }
        }
    }
}
