// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qy1 extends sa7 {
    public final /* synthetic */ byte E0;
    public final /* synthetic */ Object F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qy1(Object obj, Context context, rtb rtbVar, byte b) {
        super(context, rtbVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override // sa7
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
