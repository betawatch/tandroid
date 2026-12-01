// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dy1 extends aa7 {
    public final /* synthetic */ byte E0;
    public final /* synthetic */ Object F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dy1(Object obj, Context context, ysb ysbVar, byte b) {
        super(context, ysbVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override // aa7
    public final void m(long j) {
        byte b = this.E0;
        Object obj = this.F0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                j22 j22Var = (j22) obj;
                l12 l12Var = j22Var.R1;
                j22Var.W1 = j;
                l12Var.setEffect(j);
                break;
        }
    }
}
