// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pq1 extends t04 {
    public final /* synthetic */ qq1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq1(qq1 qq1Var, e eVar, Activity activity, nvb nvbVar, ArrayList arrayList) {
        super(eVar, activity, nvbVar, arrayList);
        this.M1 = qq1Var;
    }

    @Override // t04, qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        this.M1.p.y6(false, true, 0.0f);
    }
}
