// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c54 extends o54 {
    public final /* synthetic */ o54 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c54(o54 o54Var, e eVar, Context context, h8c h8cVar, ArrayList arrayList) {
        super(eVar, context, h8cVar, arrayList);
        this.P1 = o54Var;
    }

    @Override // o54
    public final void C0() {
        this.P1.dismiss();
    }
}
