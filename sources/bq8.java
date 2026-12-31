// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bq8 extends Scroller {
    public final /* synthetic */ cq8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq8(cq8 cq8Var, Context context) {
        super(context);
        this.a = cq8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.B0 ? 3 : 1));
    }
}
