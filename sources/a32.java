// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a32 extends i66 {
    public final /* synthetic */ h22 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a32(h22 h22Var, Context context) {
        super(context);
        this.r = h22Var;
    }

    @Override // i66
    public final int k(int i, View view) {
        int k = super.k(i, view);
        l32 l32Var = (l32) this.r.V;
        return s98.e(56.0f, l32Var.N.getPaddingTop() - l32Var.d.W.c, k);
    }

    @Override // i66
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
