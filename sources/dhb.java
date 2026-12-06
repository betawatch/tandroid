// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class dhb extends lhb {
    public final /* synthetic */ jhb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dhb(jhb jhbVar, Context context, nvb nvbVar, ahb ahbVar) {
        super(context, nvbVar, ahbVar);
        this.N = jhbVar;
    }

    @Override // lhb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        jhb jhbVar = this.N;
        w95 w95Var = jhbVar.E;
        float y = getY();
        FrameLayout frameLayout = jhbVar.e;
        w95Var.setTranslationY((Math.min(ul.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        jhb jhbVar = this.N;
        w95 w95Var = jhbVar.E;
        float y = getY();
        FrameLayout frameLayout = jhbVar.e;
        w95Var.setTranslationY((Math.min(ul.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
