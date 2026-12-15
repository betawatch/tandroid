// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class lv4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ lv4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((nv4) view).e.incrementAndGet();
                return;
            default:
                ls1 ls1Var = (ls1) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((th9) ls1Var.b).iterator();
                    while (it.hasNext()) {
                        ((g45) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    ls1Var.forceLayout();
                }
        }
    }
}
