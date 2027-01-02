// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ia5 extends nd0 {
    public final /* synthetic */ vb5 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia5(vb5 vb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.b0 = vb5Var;
    }

    @Override // nd0, su8
    public final void c() {
        vb5 vb5Var = this.b0;
        l5 l5Var = vb5Var.m1;
        ja5 ja5Var = vb5Var.k1;
        long dialogId = ja5Var.getDialogId();
        if (dialogId > 0) {
            w8d b2 = rd7.w1(l5Var.a).b2(Long.valueOf(dialogId));
            ja5Var.H(null, vo5.m(l5Var.a, 0, b2), vo5.m(l5Var.a, 1, b2), false);
        }
    }
}
