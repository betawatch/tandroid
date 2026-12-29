// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class mw4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ mw4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((ow4) view).e.incrementAndGet();
                return;
            default:
                zc zcVar = (zc) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((oi9) zcVar.c).iterator();
                    while (it.hasNext()) {
                        ((v55) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    zcVar.forceLayout();
                }
        }
    }
}
