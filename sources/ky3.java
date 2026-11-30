// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ky3 extends xy3 {
    public final /* synthetic */ xy3 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky3(xy3 xy3Var, e eVar, Context context, trb trbVar, ArrayList arrayList) {
        super(eVar, context, trbVar, arrayList);
        this.Q1 = xy3Var;
    }

    @Override // xy3
    public final void H0() {
        this.Q1.dismiss();
    }
}
