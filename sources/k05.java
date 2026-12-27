// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k05 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ k05(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((m05) view).e.incrementAndGet();
                return;
            default:
                dd ddVar = (dd) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((cp9) ddVar.c).iterator();
                    while (it.hasNext()) {
                        ((v95) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    ddVar.forceLayout();
                }
        }
    }
}
