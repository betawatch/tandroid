// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h09 extends Scroller {
    public final /* synthetic */ i09 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h09(i09 i09Var, Context context) {
        super(context);
        this.a = i09Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.B0 ? 3 : 1));
    }
}
