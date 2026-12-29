// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class pgb extends FrameLayout {
    public tg8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ bmb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pgb(bmb bmbVar, Context context) {
        super(context);
        this.e = bmbVar;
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
