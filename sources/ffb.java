// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ffb extends FrameLayout {
    public zd8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ kkb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffb(kkb kkbVar, Context context) {
        super(context);
        this.e = kkbVar;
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
