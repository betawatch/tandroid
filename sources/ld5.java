// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ld5 extends ig5 {
    public final /* synthetic */ od5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld5(od5 od5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = od5Var;
    }

    @Override // ig5
    public final void d(ig5 ig5Var) {
        td5 td5Var = this.h0.N;
        td5 td5Var2 = td5.o5;
        td5Var.v1(ig5Var);
    }

    @Override // ig5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (ul.Q1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
