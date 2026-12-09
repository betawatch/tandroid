// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class az1 extends pc7 {
    public final /* synthetic */ byte E0;
    public final /* synthetic */ Object F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ az1(Object obj, Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override // pc7
    public final void m(long j) {
        byte b = this.E0;
        Object obj = this.F0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                f32 f32Var = (f32) obj;
                h22 h22Var = f32Var.R1;
                f32Var.W1 = j;
                h22Var.setEffect(j);
                break;
        }
    }
}
