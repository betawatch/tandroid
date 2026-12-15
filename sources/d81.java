// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d81 extends a81 {
    public final /* synthetic */ l81 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d81(l81 l81Var, Context context) {
        super(context);
        this.d = l81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = bm.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 28));
    }
}
