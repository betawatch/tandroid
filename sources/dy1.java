// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
