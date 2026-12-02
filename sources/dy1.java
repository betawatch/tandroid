// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class dy1 extends z97 {
    public final /* synthetic */ byte E0;
    public final /* synthetic */ Object F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dy1(Object obj, Context context, atb atbVar, byte b) {
        super(context, atbVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override // z97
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
