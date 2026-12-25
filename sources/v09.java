// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v09 extends Scroller {
    public final /* synthetic */ w09 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v09(w09 w09Var, Context context) {
        super(context);
        this.a = w09Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.B0 ? 3 : 1));
    }
}
