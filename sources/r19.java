// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r19 extends Scroller {
    public final /* synthetic */ s19 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r19(s19 s19Var, Context context) {
        super(context);
        this.a = s19Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.B0 ? 3 : 1));
    }
}
