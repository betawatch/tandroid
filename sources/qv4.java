// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qv4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ qv4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((sv4) view).e.incrementAndGet();
                return;
            default:
                es1 es1Var = (es1) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((oj9) es1Var.b).iterator();
                    while (it.hasNext()) {
                        ((p45) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    es1Var.forceLayout();
                }
        }
    }
}
