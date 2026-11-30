// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class sab extends FrameLayout {
    public t98 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ zfb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sab(zfb zfbVar, Context context) {
        super(context);
        this.e = zfbVar;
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
