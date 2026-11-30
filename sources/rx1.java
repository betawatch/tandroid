// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rx1 extends x77 {
    public final /* synthetic */ byte E0;
    public final /* synthetic */ Object F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rx1(Object obj, Context context, kqb kqbVar, byte b) {
        super(context, kqbVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override // x77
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
