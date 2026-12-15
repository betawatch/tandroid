// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class rgb extends FrameLayout {
    public bf8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ wlb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rgb(wlb wlbVar, Context context) {
        super(context);
        this.e = wlbVar;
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
