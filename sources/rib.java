// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class rib extends FrameLayout {
    public vg8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ gob e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rib(gob gobVar, Context context) {
        super(context);
        this.e = gobVar;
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
