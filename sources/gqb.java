// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class gqb extends FrameLayout {
    public fn8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ uvb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gqb(uvb uvbVar, Context context) {
        super(context);
        this.e = uvbVar;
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
