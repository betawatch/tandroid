// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gz3 extends tz3 {
    public final /* synthetic */ tz3 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz3(tz3 tz3Var, e eVar, Context context, atb atbVar, ArrayList arrayList) {
        super(eVar, context, atbVar, arrayList);
        this.M1 = tz3Var;
    }

    @Override // tz3
    public final void B0() {
        this.M1.dismiss();
    }
}
