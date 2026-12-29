// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class az1 extends be7 {
    public final /* synthetic */ iof H0;
    public final /* synthetic */ ChatActivityEnterView I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az1(ChatActivityEnterView chatActivityEnterView, Context context, ule uleVar, iof iofVar) {
        super(context, uleVar);
        this.I0 = chatActivityEnterView;
        this.H0 = iofVar;
    }

    @Override // be7
    public final void m(long j) {
        this.I0.setEffectId(j);
        iof iofVar = this.H0;
        if (iofVar != null) {
            iofVar.invalidate();
        }
    }
}
