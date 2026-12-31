// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fq1 extends l04 {
    public final /* synthetic */ byte P1;
    public final /* synthetic */ Object Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fq1(Object obj, e eVar, Context context, wue wueVar, ArrayList arrayList, byte b) {
        super(eVar, context, wueVar, arrayList);
        this.P1 = b;
        this.Q1 = obj;
    }

    @Override // l04
    public final void B0() {
        byte b = this.P1;
        Object obj = this.Q1;
        switch (b) {
            case 1:
                ((l04) obj).dismiss();
                break;
            case 2:
                ((sq8) obj).dismiss();
                break;
        }
    }

    @Override // l04, sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        switch (this.P1) {
            case 0:
                super.dismiss();
                ((gq1) this.Q1).p.F6(false, true, 0.0f);
                break;
            default:
                super.dismiss();
                break;
        }
    }
}
