// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class h86 extends LimitPreviewView {
    public final /* synthetic */ i86 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h86(i86 i86Var, Context context, int i, int i2, int i3, float f, stb stbVar) {
        super(context, i, i2, i3, f, stbVar);
        this.q0 = i86Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
