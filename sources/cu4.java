// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cu4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ cu4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((eu4) view).e.incrementAndGet();
                return;
            default:
                oo4 oo4Var = (oo4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((be9) oo4Var.b).iterator();
                    while (it.hasNext()) {
                        ((v15) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    oo4Var.forceLayout();
                }
        }
    }
}
