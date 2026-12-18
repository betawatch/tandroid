// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class d02 extends ui7 {
    public final /* synthetic */ j8d H0;
    public final /* synthetic */ ChatActivityEnterView I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d02(ChatActivityEnterView chatActivityEnterView, Context context, f6c f6cVar, j8d j8dVar) {
        super(context, f6cVar);
        this.I0 = chatActivityEnterView;
        this.H0 = j8dVar;
    }

    @Override // ui7
    public final void m(long j) {
        this.I0.setEffectId(j);
        j8d j8dVar = this.H0;
        if (j8dVar != null) {
            j8dVar.invalidate();
        }
    }
}
