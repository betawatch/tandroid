// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class l05 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ l05(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((n05) view).e.incrementAndGet();
                return;
            default:
                dd ddVar = (dd) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((bq9) ddVar.c).iterator();
                    while (it.hasNext()) {
                        ((w95) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    ddVar.forceLayout();
                }
        }
    }
}
