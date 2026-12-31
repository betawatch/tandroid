// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rx1 extends w97 {
    public final /* synthetic */ byte H0;
    public final /* synthetic */ Object I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rx1(Object obj, Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.H0 = b;
        this.I0 = obj;
    }

    @Override // w97
    public final void m(long j) {
        byte b = this.H0;
        Object obj = this.I0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                s12 s12Var = (s12) obj;
                w02 w02Var = s12Var.U1;
                s12Var.Z1 = j;
                w02Var.setEffect(j);
                break;
        }
    }
}
