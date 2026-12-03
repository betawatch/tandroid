// default package

import android.app.Activity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class bk1 extends qc9 {
    public final /* synthetic */ fk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk1(fk1 fk1Var, Activity activity, stb stbVar, jk1 jk1Var) {
        super(activity, stbVar, jk1Var);
        this.d0 = fk1Var;
    }

    @Override // woc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.x.Q0 && super.canScrollHorizontally(i);
    }
}
