// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c6 extends g6 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(qn3 qn3Var, Context context, pp4 pp4Var) {
        super(context, null, pp4Var);
        this.e = qn3Var;
    }

    @Override // g6, vq9
    public final void e(wq9 wq9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(wq9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((o30) frameLayout).J0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * cm.M(-11.0f));
                    break;
                }
                break;
            default:
                super.e(wq9Var);
                ((qn3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(o30 o30Var, Context context, f6c f6cVar, pp4 pp4Var) {
        super(context, f6cVar, pp4Var);
        this.e = o30Var;
    }
}
