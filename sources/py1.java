// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class py1 extends r87 {
    public final /* synthetic */ byte E0;
    public final /* synthetic */ Object F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ py1(Object obj, Context context, wqb wqbVar, byte b) {
        super(context, wqbVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override // r87
    public final void m(long j) {
        byte b = this.E0;
        Object obj = this.F0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                o22 o22Var = (o22) obj;
                v12 v12Var = o22Var.F2;
                o22Var.K2 = j;
                v12Var.setEffect(j);
                break;
        }
    }
}
