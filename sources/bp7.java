// default package

import android.app.Activity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bp7 extends vaf {
    public final /* synthetic */ cp7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp7(cp7 cp7Var, Activity activity, ave aveVar) {
        super(activity, aveVar);
        this.x = cp7Var;
    }

    @Override // vaf, xue
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(eve.u0(eve.F6, this.x.getResourceProvider()));
    }
}
