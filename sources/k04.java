// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k04 extends wy3 {
    public final /* synthetic */ uzc P1;
    public final /* synthetic */ d24 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k04(d24 d24Var, e eVar, Context context, ave aveVar, ArrayList arrayList, uzc uzcVar) {
        super(eVar, context, aveVar, arrayList);
        this.Q1 = d24Var;
        this.P1 = uzcVar;
    }

    @Override // wy3
    public final void B0(boolean z) {
        d24 d24Var = this.Q1;
        ArrayList arrayList = d24Var.t1;
        uzc uzcVar = this.P1;
        if (!z) {
            arrayList.remove(Long.valueOf(uzcVar.id));
        } else if (!arrayList.contains(Long.valueOf(uzcVar.id))) {
            arrayList.add(Long.valueOf(uzcVar.id));
        }
        d24Var.T();
    }

    @Override // wy3, ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}
