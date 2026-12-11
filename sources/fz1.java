// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class fz1 extends dc7 {
    public final /* synthetic */ uvc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz1(ChatActivityEnterView chatActivityEnterView, Context context, ewb ewbVar, uvc uvcVar) {
        super(context, ewbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = uvcVar;
    }

    @Override // dc7
    public final void m(long j) {
        this.F0.setEffectId(j);
        uvc uvcVar = this.E0;
        if (uvcVar != null) {
            uvcVar.invalidate();
        }
    }
}
