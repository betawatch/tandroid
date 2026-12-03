// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class qcb extends FrameLayout {
    public nb8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ whb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qcb(whb whbVar, Context context) {
        super(context);
        this.e = whbVar;
    }

    public final void a(boolean z) {
        if (this.d != z) {
            this.d = z;
            invalidate();
            this.a.setIsVisible(z);
            this.e.A();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            super.dispatchDraw(canvas);
        }
    }
}
