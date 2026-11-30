// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s61 extends p61 {
    public final /* synthetic */ a71 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s61(a71 a71Var, Context context) {
        super(context);
        this.d = a71Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = gl.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 27));
    }
}
