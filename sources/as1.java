// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class as1 extends dv1 {
    public final /* synthetic */ wu1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as1(wu1 wu1Var, Context context, wue wueVar, ar1 ar1Var, en0 en0Var) {
        super(context, wueVar, ar1Var, en0Var);
        this.Q = wu1Var;
    }

    @Override // dv1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.Q.Sd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
