// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hf1 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ if1 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hf1(if1 if1Var, Context context, byte b) {
        super(context);
        this.N1 = b;
        this.O1 = if1Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final wqb getResourcesProvider() {
        byte b = this.N1;
        if1 if1Var = this.O1;
        switch (b) {
        }
        return if1Var.d;
    }
}
