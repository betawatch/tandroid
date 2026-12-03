// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ry1 extends ua7 {
    public final /* synthetic */ byte E0;
    public final /* synthetic */ Object F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ry1(Object obj, Context context, stb stbVar, byte b) {
        super(context, stbVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override // ua7
    public final void m(long j) {
        byte b = this.E0;
        Object obj = this.F0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                x22 x22Var = (x22) obj;
                z12 z12Var = x22Var.R1;
                x22Var.W1 = j;
                z12Var.setEffect(j);
                break;
        }
    }
}
