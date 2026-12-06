// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g04 extends t04 {
    public final /* synthetic */ t04 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g04(t04 t04Var, e eVar, Context context, nvb nvbVar, ArrayList arrayList) {
        super(eVar, context, nvbVar, arrayList);
        this.M1 = t04Var;
    }

    @Override // t04
    public final void B0() {
        this.M1.dismiss();
    }
}
