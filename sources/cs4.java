// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class cs4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ cs4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((es4) view).e.incrementAndGet();
                return;
            default:
                bd bdVar = (bd) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((l99) bdVar.b).iterator();
                    while (it.hasNext()) {
                        ((f15) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    bdVar.forceLayout();
                }
        }
    }
}
