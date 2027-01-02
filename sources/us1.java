// default package

import android.app.Activity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class us1 extends yh5 {
    public final /* synthetic */ ku1 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us1(ku1 ku1Var, Activity activity) {
        super(activity, 3);
        this.o1 = ku1Var;
    }

    @Override // yh5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - pm.M(120.0f)) + this.o1.V1);
    }
}
