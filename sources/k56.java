// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k56 extends xm8 {
    public final /* synthetic */ u56 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k56(u56 u56Var, Context context, ave aveVar) {
        super(aveVar, context, true);
        this.a0 = u56Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
