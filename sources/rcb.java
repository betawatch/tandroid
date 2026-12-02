// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
