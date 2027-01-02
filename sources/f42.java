// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f42 extends i66 {
    public final /* synthetic */ h22 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f42(h22 h22Var, Context context) {
        super(context);
        this.r = h22Var;
    }

    @Override // i66
    public final int k(int i, View view) {
        int k = super.k(i, view);
        k42 k42Var = (k42) this.r.V;
        return k - (k42Var.j0.getPaddingTop() - (k42Var.L0 - k42Var.K0));
    }

    @Override // i66
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
