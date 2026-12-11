// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a81 extends x71 {
    public final /* synthetic */ i81 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a81(i81 i81Var, Context context) {
        super(context);
        this.d = i81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = am.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 28));
    }
}
