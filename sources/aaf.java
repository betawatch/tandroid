// default package

import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class aaf extends paf {
    public final /* synthetic */ byte f2 = 2;
    public final /* synthetic */ Runnable g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aaf(Activity activity, String str, String str2, h4c h4cVar, int i, trc trcVar, zn1 zn1Var) {
        super(activity, str, str2, null, null, h4cVar, i, false, trcVar);
        this.g2 = zn1Var;
    }

    @Override // paf, sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        byte b = this.f2;
        Runnable runnable = this.g2;
        switch (b) {
            case 0:
                super.dismiss();
                ocb ocbVar = (ocb) runnable;
                if (ocbVar != null) {
                    ocbVar.run();
                    break;
                }
                break;
            case 1:
                super.dismiss();
                runnable.run();
                break;
            default:
                super.dismiss();
                ((zn1) runnable).run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aaf(Activity activity, String str, String str2, CharSequence charSequence, ArrayList arrayList, h4c h4cVar, int i, boolean z, Runnable runnable) {
        super(activity, str, str2, charSequence, arrayList, h4cVar, i, z, null);
        this.g2 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aaf(Context context, String str, String str2, CharSequence charSequence, ocb ocbVar) {
        super(context, str, str2, charSequence, null, null, 0, false, null);
        this.g2 = ocbVar;
    }
}
