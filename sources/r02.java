// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class r02 extends qj7 {
    public final /* synthetic */ byte H0;
    public final /* synthetic */ Object I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r02(Object obj, Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
        this.H0 = b;
        this.I0 = obj;
    }

    @Override // qj7
    public final void m(long j) {
        byte b = this.H0;
        Object obj = this.I0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                y42 y42Var = (y42) obj;
                a42 a42Var = y42Var.U1;
                y42Var.Z1 = j;
                a42Var.setEffect(j);
                break;
        }
    }
}
