// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
