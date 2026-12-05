// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qy1 extends eb7 {
    public final /* synthetic */ byte E0;
    public final /* synthetic */ Object F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qy1(Object obj, Context context, hvb hvbVar, byte b) {
        super(context, hvbVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override // eb7
    public final void m(long j) {
        byte b = this.E0;
        Object obj = this.F0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                w22 w22Var = (w22) obj;
                y12 y12Var = w22Var.R1;
                w22Var.W1 = j;
                y12Var.setEffect(j);
                break;
        }
    }
}
