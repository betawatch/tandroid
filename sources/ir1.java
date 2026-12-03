// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ir1 extends o04 {
    public final /* synthetic */ bw1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir1(bw1 bw1Var, e eVar, Activity activity, stb stbVar, ArrayList arrayList) {
        super(eVar, activity, stbVar, arrayList);
        this.M1 = bw1Var;
    }

    @Override // o04, ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        bw1 bw1Var = this.M1;
        bw1Var.getClass();
        bw1Var.y6(false, true, 0.0f);
    }
}
