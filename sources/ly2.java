// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ly2 extends LinearLayout {
    public final cg0 a;
    public final hua b;
    public final wie c;
    public rrc d;

    public ly2(Context context, wie wieVar) {
        super(context);
        this.c = wieVar;
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        hua huaVar = new hua(context);
        this.b = huaVar;
        huaVar.setTextSize(16);
        huaVar.setTextColor(-1);
        setOrientation(0);
        addView(cg0Var, nqh.t(24, 24, 17, 17, 0, 17, 0));
        addView(huaVar, nqh.t(-2, -2, 17, 0, 0, 12, 0));
    }
}
