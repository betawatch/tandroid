// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s91 extends p91 {
    public final /* synthetic */ ba1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s91(ba1 ba1Var, Context context) {
        super(context);
        this.d = ba1Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = cn.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
