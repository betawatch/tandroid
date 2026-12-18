// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class pob extends FrameLayout {
    public xl8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ aub e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pob(aub aubVar, Context context) {
        super(context);
        this.e = aubVar;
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
