// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class js8 extends Scroller {
    public final /* synthetic */ ks8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js8(ks8 ks8Var, Context context) {
        super(context);
        this.a = ks8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
