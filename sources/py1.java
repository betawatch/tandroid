// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class py1 extends fe7 {
    public final /* synthetic */ byte E0;
    public final /* synthetic */ Object F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ py1(Object obj, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override // fe7
    public final void m(long j) {
        byte b = this.E0;
        Object obj = this.F0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                u22 u22Var = (u22) obj;
                w12 w12Var = u22Var.R1;
                u22Var.W1 = j;
                w12Var.setEffect(j);
                break;
        }
    }
}
