// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class ny1 extends z97 {
    public final /* synthetic */ tsc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny1(ChatActivityEnterView chatActivityEnterView, Context context, atb atbVar, tsc tscVar) {
        super(context, atbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = tscVar;
    }

    @Override // z97
    public final void m(long j) {
        this.F0.setEffectId(j);
        tsc tscVar = this.E0;
        if (tscVar != null) {
            tscVar.invalidate();
        }
    }
}
