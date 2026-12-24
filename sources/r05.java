// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r05 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ r05(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((t05) view).e.incrementAndGet();
                return;
            default:
                dd ddVar = (dd) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((hq9) ddVar.c).iterator();
                    while (it.hasNext()) {
                        ((ca5) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    ddVar.forceLayout();
                }
        }
    }
}
