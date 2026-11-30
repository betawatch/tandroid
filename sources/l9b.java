// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class l9b extends FrameLayout {
    public m88 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ seb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9b(seb sebVar, Context context) {
        super(context);
        this.e = sebVar;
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
