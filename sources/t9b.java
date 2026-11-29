// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class t9b extends FrameLayout {
    public x88 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ bfb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9b(bfb bfbVar, Context context) {
        super(context);
        this.e = bfbVar;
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
