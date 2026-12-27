// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hpb extends FrameLayout {
    public fm8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ wub e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hpb(wub wubVar, Context context) {
        super(context);
        this.e = wubVar;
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
