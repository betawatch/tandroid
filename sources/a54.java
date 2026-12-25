// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a54 extends m54 {
    public final /* synthetic */ m54 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a54(m54 m54Var, e eVar, Context context, z6c z6cVar, ArrayList arrayList) {
        super(eVar, context, z6cVar, arrayList);
        this.P1 = m54Var;
    }

    @Override // m54
    public final void C0() {
        this.P1.dismiss();
    }
}
