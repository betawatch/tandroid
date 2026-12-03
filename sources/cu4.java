// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
