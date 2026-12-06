// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class peb extends FrameLayout {
    public dd8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ tjb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public peb(tjb tjbVar, Context context) {
        super(context);
        this.e = tjbVar;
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
