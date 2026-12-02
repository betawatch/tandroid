// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class it4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ it4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((kt4) view).e.incrementAndGet();
                return;
            default:
                un4 un4Var = (un4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((ld9) un4Var.b).iterator();
                    while (it.hasNext()) {
                        ((a15) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    un4Var.forceLayout();
                }
        }
    }
}
