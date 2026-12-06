// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class or8 extends Scroller {
    public final /* synthetic */ pr8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or8(pr8 pr8Var, Context context) {
        super(context);
        this.a = pr8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
