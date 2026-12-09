// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a81 extends x71 {
    public final /* synthetic */ i81 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a81(i81 i81Var, Context context) {
        super(context);
        this.d = i81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = bm.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 28));
    }
}
