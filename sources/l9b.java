// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class l9b extends FrameLayout {
    public xb8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ veb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9b(veb vebVar, Context context) {
        super(context);
        this.e = vebVar;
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
