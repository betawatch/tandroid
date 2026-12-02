// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class g86 extends LimitPreviewView {
    public final /* synthetic */ h86 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g86(h86 h86Var, Context context, int i, int i2, int i3, float f, stb stbVar) {
        super(context, i, i2, i3, f, stbVar);
        this.q0 = h86Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
