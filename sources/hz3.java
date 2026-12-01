// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hz3 extends uz3 {
    public final /* synthetic */ uz3 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz3(uz3 uz3Var, e eVar, Context context, ysb ysbVar, ArrayList arrayList) {
        super(eVar, context, ysbVar, arrayList);
        this.M1 = uz3Var;
    }

    @Override // uz3
    public final void B0() {
        this.M1.dismiss();
    }
}
