// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m0a extends ln8 {
    public final /* synthetic */ n0a Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0a(n0a n0aVar, Context context) {
        super(2, null, context);
        this.Q = n0aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        n0a n0aVar = this.Q;
        if (n0aVar.getParent() instanceof View) {
            ((View) n0aVar.getParent()).invalidate();
        }
    }
}
