// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hr8 extends Scroller {
    public final /* synthetic */ ir8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr8(ir8 ir8Var, Context context) {
        super(context);
        this.a = ir8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
