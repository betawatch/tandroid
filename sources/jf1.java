// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
