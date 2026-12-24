// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t02 extends fk7 {
    public final /* synthetic */ byte H0;
    public final /* synthetic */ Object I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t02(Object obj, Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
        this.H0 = b;
        this.I0 = obj;
    }

    @Override // fk7
    public final void m(long j) {
        byte b = this.H0;
        Object obj = this.I0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                a52 a52Var = (a52) obj;
                c42 c42Var = a52Var.U1;
                a52Var.Z1 = j;
                c42Var.setEffect(j);
                break;
        }
    }
}
