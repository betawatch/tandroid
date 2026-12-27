// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o91 extends l91 {
    public final /* synthetic */ x91 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o91(x91 x91Var, Context context) {
        super(context);
        this.d = x91Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = an.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
