// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class bz1 extends ua7 {
    public final /* synthetic */ otc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz1(ChatActivityEnterView chatActivityEnterView, Context context, stb stbVar, otc otcVar) {
        super(context, stbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = otcVar;
    }

    @Override // ua7
    public final void m(long j) {
        this.F0.setEffectId(j);
        otc otcVar = this.E0;
        if (otcVar != null) {
            otcVar.invalidate();
        }
    }
}
