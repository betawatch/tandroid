// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class by1 extends z87 {
    public final /* synthetic */ orc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by1(ChatActivityEnterView chatActivityEnterView, Context context, trb trbVar, orc orcVar) {
        super(context, trbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = orcVar;
    }

    @Override // z87
    public final void m(long j) {
        this.F0.setEffectId(j);
        orc orcVar = this.E0;
        if (orcVar != null) {
            orcVar.invalidate();
        }
    }
}
