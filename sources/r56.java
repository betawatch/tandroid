// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r56 extends LimitPreviewView {
    public final /* synthetic */ s56 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r56(s56 s56Var, Context context, int i, int i2, int i3, float f, ave aveVar) {
        super(context, i, i2, i3, f, aveVar);
        this.t0 = s56Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
