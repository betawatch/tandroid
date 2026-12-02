// default package

import android.app.Activity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
