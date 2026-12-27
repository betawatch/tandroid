// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class u02 extends vj7 {
    public final /* synthetic */ bue H0;
    public final /* synthetic */ ChatActivityEnterView I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u02(ChatActivityEnterView chatActivityEnterView, Context context, krd krdVar, bue bueVar) {
        super(context, krdVar);
        this.I0 = chatActivityEnterView;
        this.H0 = bueVar;
    }

    @Override // vj7
    public final void m(long j) {
        this.I0.setEffectId(j);
        bue bueVar = this.H0;
        if (bueVar != null) {
            bueVar.invalidate();
        }
    }
}
