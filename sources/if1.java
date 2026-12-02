// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class if1 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ jf1 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ if1(jf1 jf1Var, Context context, byte b) {
        super(context);
        this.N1 = b;
        this.O1 = jf1Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final stb getResourcesProvider() {
        byte b = this.N1;
        jf1 jf1Var = this.O1;
        switch (b) {
        }
        return jf1Var.d;
    }
}
