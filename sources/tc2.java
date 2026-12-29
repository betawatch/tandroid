// default package

import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tc2 extends ClickableSpan {
    public final k2d a;
    public final /* synthetic */ uc2 b;

    public tc2(uc2 uc2Var, k2d k2dVar) {
        this.b = uc2Var;
        this.a = k2dVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        pd2 pd2Var = this.b.a;
        id2 id2Var = pd2Var.Eb;
        if (id2Var != null) {
            id2Var.W1(pd2Var, this.a, 0.0f, 0.0f);
        }
    }
}
