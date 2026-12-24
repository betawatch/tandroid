// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ltb extends ttb {
    public final /* synthetic */ rtb Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ltb(rtb rtbVar, Context context, h8c h8cVar, itb itbVar) {
        super(context, h8cVar, itbVar);
        this.Q = rtbVar;
    }

    @Override // ttb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        rtb rtbVar = this.Q;
        vh5 vh5Var = rtbVar.H;
        float y = getY();
        FrameLayout frameLayout = rtbVar.e;
        vh5Var.setTranslationY((Math.min(cn.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        rtb rtbVar = this.Q;
        vh5 vh5Var = rtbVar.H;
        float y = getY();
        FrameLayout frameLayout = rtbVar.e;
        vh5Var.setTranslationY((Math.min(cn.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
