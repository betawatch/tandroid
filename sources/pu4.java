// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class pu4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ pu4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((ru4) view).e.incrementAndGet();
                return;
            default:
                yo4 yo4Var = (yo4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((qf9) yo4Var.b).iterator();
                    while (it.hasNext()) {
                        ((k25) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    yo4Var.forceLayout();
                }
        }
    }
}
