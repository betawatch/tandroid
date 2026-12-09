// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sf1 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ tf1 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sf1(tf1 tf1Var, Context context, byte b) {
        super(context);
        this.N1 = b;
        this.O1 = tf1Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final iwb getResourcesProvider() {
        byte b = this.N1;
        tf1 tf1Var = this.O1;
        switch (b) {
        }
        return tf1Var.d;
    }
}
