// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class kfb extends FrameLayout {
    public ie8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ pkb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kfb(pkb pkbVar, Context context) {
        super(context);
        this.e = pkbVar;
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
