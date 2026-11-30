// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class by1 extends x77 {
    public final /* synthetic */ eqc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by1(ChatActivityEnterView chatActivityEnterView, Context context, kqb kqbVar, eqc eqcVar) {
        super(context, kqbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = eqcVar;
    }

    @Override // x77
    public final void m(long j) {
        this.F0.setEffectId(j);
        eqc eqcVar = this.E0;
        if (eqcVar != null) {
            eqcVar.invalidate();
        }
    }
}
