// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class opb extends FrameLayout {
    public jm8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ dvb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public opb(dvb dvbVar, Context context) {
        super(context);
        this.e = dvbVar;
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
