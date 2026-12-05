// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bqc extends lqc {
    public final /* synthetic */ mqc u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bqc(mqc mqcVar, Context context, boolean z, int i, hvb hvbVar) {
        super(i, hvbVar, context, z);
        this.u0 = mqcVar;
    }

    @Override // lqc
    public final void f(float f, int i, int i2) {
        super.f(f, i, i2);
        this.u0.y(f <= 0.5f ? i : i2, i < i2);
    }
}
