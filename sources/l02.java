// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l02 extends hj7 {
    public final /* synthetic */ byte H0;
    public final /* synthetic */ Object I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l02(Object obj, Context context, bqd bqdVar, byte b) {
        super(context, bqdVar);
        this.H0 = b;
        this.I0 = obj;
    }

    @Override // hj7
    public final void m(long j) {
        byte b = this.H0;
        Object obj = this.I0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                s42 s42Var = (s42) obj;
                u32 u32Var = s42Var.U1;
                s42Var.Z1 = j;
                u32Var.setEffect(j);
                break;
        }
    }
}
