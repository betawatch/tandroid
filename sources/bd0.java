// default package

import android.app.Activity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bd0 extends jd0 {
    public final /* synthetic */ ad0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd0(kd0 kd0Var, Activity activity, ad0 ad0Var) {
        super(kd0Var, activity);
        this.T = ad0Var;
    }

    @Override // jd0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.T.invalidate();
    }
}
