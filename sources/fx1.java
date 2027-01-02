// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fx1 extends h77 {
    public final /* synthetic */ byte H0;
    public final /* synthetic */ Object I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fx1(Object obj, Context context, ave aveVar, byte b) {
        super(context, aveVar);
        this.H0 = b;
        this.I0 = obj;
    }

    @Override // h77
    public final void m(long j) {
        byte b = this.H0;
        Object obj = this.I0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                f12 f12Var = (f12) obj;
                j02 j02Var = f12Var.U1;
                f12Var.Z1 = j;
                j02Var.setEffect(j);
                break;
        }
    }
}
