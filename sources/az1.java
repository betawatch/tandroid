// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class az1 extends ta7 {
    public final /* synthetic */ otc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az1(ChatActivityEnterView chatActivityEnterView, Context context, stb stbVar, otc otcVar) {
        super(context, stbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = otcVar;
    }

    @Override // ta7
    public final void m(long j) {
        this.F0.setEffectId(j);
        otc otcVar = this.E0;
        if (otcVar != null) {
            otcVar.invalidate();
        }
    }
}
