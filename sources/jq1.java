// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jq1 extends o04 {
    public final /* synthetic */ kq1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq1(kq1 kq1Var, e eVar, Activity activity, stb stbVar, ArrayList arrayList) {
        super(eVar, activity, stbVar, arrayList);
        this.M1 = kq1Var;
    }

    @Override // o04, ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        this.M1.p.y6(false, true, 0.0f);
    }
}
