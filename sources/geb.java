// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class geb extends FrameLayout {
    public wc8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ kjb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public geb(kjb kjbVar, Context context) {
        super(context);
        this.e = kjbVar;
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
