// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u91 extends r91 {
    public final /* synthetic */ da1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(da1 da1Var, Context context) {
        super(context);
        this.d = da1Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = cn.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
