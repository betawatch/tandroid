// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class nqb extends FrameLayout {
    public jn8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ bwb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nqb(bwb bwbVar, Context context) {
        super(context);
        this.e = bwbVar;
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
