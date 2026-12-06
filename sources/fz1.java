// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class fz1 extends kb7 {
    public final /* synthetic */ kvc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz1(ChatActivityEnterView chatActivityEnterView, Context context, nvb nvbVar, kvc kvcVar) {
        super(context, nvbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = kvcVar;
    }

    @Override // kb7
    public final void m(long j) {
        this.F0.setEffectId(j);
        kvc kvcVar = this.E0;
        if (kvcVar != null) {
            kvcVar.invalidate();
        }
    }
}
