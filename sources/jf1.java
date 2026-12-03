// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class jf1 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ kf1 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jf1(kf1 kf1Var, Context context, byte b) {
        super(context);
        this.N1 = b;
        this.O1 = kf1Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final stb getResourcesProvider() {
        byte b = this.N1;
        kf1 kf1Var = this.O1;
        switch (b) {
        }
        return kf1Var.d;
    }
}
