// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sy1 extends be7 {
    public final /* synthetic */ byte H0;
    public final /* synthetic */ Object I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sy1(Object obj, Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.H0 = b;
        this.I0 = obj;
    }

    @Override // be7
    public final void m(long j) {
        byte b = this.H0;
        Object obj = this.I0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                w22 w22Var = (w22) obj;
                a22 a22Var = w22Var.U1;
                w22Var.Z1 = j;
                a22Var.setEffect(j);
                break;
        }
    }
}
