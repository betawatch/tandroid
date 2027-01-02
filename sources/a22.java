// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a22 extends i66 {
    public final /* synthetic */ b22 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a22(b22 b22Var, Context context) {
        super(context);
        this.r = b22Var;
    }

    @Override // i66
    public final int k(int i, View view) {
        return s98.e(7.0f, ((d22) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override // i66
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
