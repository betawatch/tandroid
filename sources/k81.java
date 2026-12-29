// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k81 extends h81 {
    public final /* synthetic */ t81 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k81(t81 t81Var, Context context) {
        super(context);
        this.d = t81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = nm.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
