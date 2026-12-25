// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class t52 extends ci6 {
    public final /* synthetic */ u52 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t52(u52 u52Var, Context context) {
        super(context);
        this.r = u52Var;
    }

    @Override // ci6
    public final int k(int i, View view) {
        return hd9.f(7.0f, ((w52) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override // ci6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
