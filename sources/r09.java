// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r09 extends Scroller {
    public final /* synthetic */ s09 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r09(s09 s09Var, Context context) {
        super(context);
        this.a = s09Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.B0 ? 3 : 1));
    }
}
