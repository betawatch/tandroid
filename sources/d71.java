// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class d71 extends a71 {
    public final /* synthetic */ l71 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d71(l71 l71Var, Context context) {
        super(context);
        this.d = l71Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = gl.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 27));
    }
}
