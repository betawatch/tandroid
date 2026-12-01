// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m76 extends LimitPreviewView {
    public final /* synthetic */ n76 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m76(n76 n76Var, Context context, int i, int i2, int i3, float f, ysb ysbVar) {
        super(context, i, i2, i3, f, ysbVar);
        this.q0 = n76Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
