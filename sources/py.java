// default package

import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class py extends cbd {
    public final /* synthetic */ byte J;
    public final /* synthetic */ Object K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ py(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override // cbd
    public final tad b(tad tadVar) {
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (tadVar == null || ((xy) obj).i(tadVar)) {
                    return tadVar;
                }
                int i = Build.VERSION.SDK_INT;
                jad iadVar = i >= 34 ? new iad(tadVar) : i >= 30 ? new had(tadVar) : i >= 29 ? new gad(tadVar) : new fad(tadVar);
                iadVar.c(8, nu5.e);
                return iadVar.b();
            default:
                return ((bw1) obj).Q6(tadVar);
        }
    }
}
