// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u19 extends Scroller {
    public final /* synthetic */ v19 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u19(v19 v19Var, Context context) {
        super(context);
        this.a = v19Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.B0 ? 3 : 1));
    }
}
