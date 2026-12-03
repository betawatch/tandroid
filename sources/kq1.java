// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class kq1 extends p04 {
    public final /* synthetic */ lq1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq1(lq1 lq1Var, e eVar, Activity activity, stb stbVar, ArrayList arrayList) {
        super(eVar, activity, stbVar, arrayList);
        this.M1 = lq1Var;
    }

    @Override // p04, ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        this.M1.p.y6(false, true, 0.0f);
    }
}
