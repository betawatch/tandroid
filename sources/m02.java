// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m02 extends vj7 {
    public final /* synthetic */ byte H0;
    public final /* synthetic */ Object I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m02(Object obj, Context context, krd krdVar, byte b) {
        super(context, krdVar);
        this.H0 = b;
        this.I0 = obj;
    }

    @Override // vj7
    public final void m(long j) {
        byte b = this.H0;
        Object obj = this.I0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                t42 t42Var = (t42) obj;
                v32 v32Var = t42Var.U1;
                t42Var.Z1 = j;
                v32Var.setEffect(j);
                break;
        }
    }
}
