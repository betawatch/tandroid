// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ugb extends FrameLayout {
    public ef8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ dmb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ugb(dmb dmbVar, Context context) {
        super(context);
        this.e = dmbVar;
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
