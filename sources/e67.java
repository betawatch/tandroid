// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e67 extends nb2 {
    public final /* synthetic */ xs Ye;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e67(xs xsVar, Context context, int i, yy6 yy6Var, ave aveVar) {
        super(context, i, false, yy6Var, aveVar);
        this.Ye = xsVar;
    }

    @Override // nb2
    public final void P3(n57 n57Var, i57 i57Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.P3(n57Var, i57Var, z, z2, z3, z4);
        f67 f67Var = (f67) this.Ye.d;
        int i = f67.h0;
        f67Var.h(this);
    }

    @Override // nb2, android.view.View, lte
    public final void invalidate() {
        super.invalidate();
        ((f67) this.Ye.d).f.invalidate();
    }

    @Override // nb2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        f67 f67Var = (f67) this.Ye.d;
        int i5 = f67.h0;
        f67Var.h(this);
    }

    @Override // nb2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((f67) this.Ye.d).f.invalidate();
    }
}
