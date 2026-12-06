// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class of1 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ pf1 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ of1(pf1 pf1Var, Context context, byte b) {
        super(context);
        this.N1 = b;
        this.O1 = pf1Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final nvb getResourcesProvider() {
        byte b = this.N1;
        pf1 pf1Var = this.O1;
        switch (b) {
        }
        return pf1Var.d;
    }
}
