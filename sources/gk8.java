// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gk8 extends ik8 {
    public int K;
    public final /* synthetic */ dl8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk8(dl8 dl8Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.L = dl8Var;
        this.K = 0;
    }

    @Override // ik8
    public final void a() {
        dl8 dl8Var = this.L;
        if (dl8Var.getParentActivity() != null) {
            cn.o3(dl8Var.getParentActivity(), dl8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.K != actionBarButtonColor) {
            ImageView imageView = dl8Var.N;
            if (imageView != null) {
                this.K = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = dl8Var.O;
            if (imageView2 != null) {
                this.K = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        dl8Var.S0();
        dl8Var.L0();
    }
}
