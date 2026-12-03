// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class rcb extends FrameLayout {
    public ob8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ xhb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rcb(xhb xhbVar, Context context) {
        super(context);
        this.e = xhbVar;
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
