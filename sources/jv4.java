// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jv4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ jv4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((lv4) view).e.incrementAndGet();
                return;
            default:
                ls1 ls1Var = (ls1) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((rh9) ls1Var.b).iterator();
                    while (it.hasNext()) {
                        ((e45) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    ls1Var.forceLayout();
                }
        }
    }
}
