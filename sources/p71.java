// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p71 extends m71 {
    public final /* synthetic */ x71 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p71(x71 x71Var, Context context) {
        super(context);
        this.d = x71Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = ol.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 27));
    }
}
