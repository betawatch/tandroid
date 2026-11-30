// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rx1 extends z87 {
    public final /* synthetic */ byte E0;
    public final /* synthetic */ Object F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rx1(Object obj, Context context, trb trbVar, byte b) {
        super(context, trbVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override // z87
    public final void m(long j) {
        byte b = this.E0;
        Object obj = this.F0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                s12 s12Var = (s12) obj;
                z02 z02Var = s12Var.F2;
                s12Var.K2 = j;
                z02Var.setEffect(j);
                break;
        }
    }
}
