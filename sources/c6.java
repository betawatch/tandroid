// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c6 extends g6 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(vo3 vo3Var, Context context, vq4 vq4Var) {
        super(context, null, vq4Var);
        this.e = vo3Var;
    }

    @Override // g6, ns9
    public final void e(os9 os9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(os9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((p40) frameLayout).J0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * cn.M(-11.0f));
                    break;
                }
                break;
            default:
                super.e(os9Var);
                ((vo3) frameLayout).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(p40 p40Var, Context context, h8c h8cVar, vq4 vq4Var) {
        super(context, h8cVar, vq4Var);
        this.e = p40Var;
    }
}
