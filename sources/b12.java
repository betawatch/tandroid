// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class b12 extends fk7 {
    public final /* synthetic */ vad H0;
    public final /* synthetic */ ChatActivityEnterView I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b12(ChatActivityEnterView chatActivityEnterView, Context context, h8c h8cVar, vad vadVar) {
        super(context, h8cVar);
        this.I0 = chatActivityEnterView;
        this.H0 = vadVar;
    }

    @Override // fk7
    public final void m(long j) {
        this.I0.setEffectId(j);
        vad vadVar = this.H0;
        if (vadVar != null) {
            vadVar.invalidate();
        }
    }
}
