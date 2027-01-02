// default package

import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class caf extends qaf {
    public final /* synthetic */ byte f2 = 1;
    public final /* synthetic */ Runnable g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public caf(Activity activity, String str, String str2, r2c r2cVar, int i, prc prcVar, sn1 sn1Var) {
        super(activity, str, str2, null, null, r2cVar, i, false, prcVar);
        this.g2 = sn1Var;
    }

    @Override // qaf, ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        byte b = this.f2;
        Runnable runnable = this.g2;
        switch (b) {
            case 0:
                super.dismiss();
                x7b x7bVar = (x7b) runnable;
                if (x7bVar != null) {
                    x7bVar.run();
                    break;
                }
                break;
            case 1:
                super.dismiss();
                runnable.run();
                break;
            default:
                super.dismiss();
                ((sn1) runnable).run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public caf(Activity activity, String str, String str2, CharSequence charSequence, ArrayList arrayList, r2c r2cVar, int i, boolean z, Runnable runnable) {
        super(activity, str, str2, charSequence, arrayList, r2cVar, i, z, null);
        this.g2 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public caf(Context context, String str, String str2, CharSequence charSequence, x7b x7bVar) {
        super(context, str, str2, charSequence, null, null, 0, false, null);
        this.g2 = x7bVar;
    }
}
