// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class c04 extends p04 {
    public final /* synthetic */ p04 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c04(p04 p04Var, e eVar, Context context, stb stbVar, ArrayList arrayList) {
        super(eVar, context, stbVar, arrayList);
        this.M1 = p04Var;
    }

    @Override // p04
    public final void B0() {
        this.M1.dismiss();
    }
}
