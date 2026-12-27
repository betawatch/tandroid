// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n52 extends wh6 {
    public final /* synthetic */ o52 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n52(o52 o52Var, Context context) {
        super(context);
        this.r = o52Var;
    }

    @Override // wh6
    public final int k(int i, View view) {
        return dd9.f(7.0f, ((q52) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override // wh6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
