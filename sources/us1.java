// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class us1 extends sw1 {
    public final /* synthetic */ gw1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us1(gw1 gw1Var, Context context) {
        super(context);
        this.d = gw1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        gw1 gw1Var = this.d;
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null) {
            ts1Var.invalidate();
        }
        if (getVisibility() != 8) {
            gw1Var.G7(true);
            FrameLayout frameLayout = gw1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            gw1Var.N7();
            gw1Var.P7();
            View view = gw1Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        FrameLayout frameLayout;
        super.setVisibility(i);
        if (i != 8 || (frameLayout = this.d.R) == null) {
            return;
        }
        frameLayout.setTranslationY(0.0f);
    }
}
