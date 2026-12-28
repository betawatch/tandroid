// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ry1 extends vc7 {
    public final /* synthetic */ byte H0;
    public final /* synthetic */ Object I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ry1(Object obj, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.H0 = b;
        this.I0 = obj;
    }

    @Override // vc7
    public final void m(long j) {
        byte b = this.H0;
        Object obj = this.I0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                v22 v22Var = (v22) obj;
                z12 z12Var = v22Var.U1;
                v22Var.Z1 = j;
                z12Var.setEffect(j);
                break;
        }
    }
}
