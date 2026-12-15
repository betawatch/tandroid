// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class fz1 extends cd7 {
    public final /* synthetic */ yxc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz1(ChatActivityEnterView chatActivityEnterView, Context context, ayb aybVar, yxc yxcVar) {
        super(context, aybVar);
        this.F0 = chatActivityEnterView;
        this.E0 = yxcVar;
    }

    @Override // cd7
    public final void m(long j) {
        this.F0.setEffectId(j);
        yxc yxcVar = this.E0;
        if (yxcVar != null) {
            yxcVar.invalidate();
        }
    }
}
