// default package

import android.os.Handler;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rd3 implements lu3 {
    public final ju3 a;
    public gu3 b;
    public boolean c;
    public final /* synthetic */ sd3 d;

    public rd3(sd3 sd3Var, ju3 ju3Var) {
        this.d = sd3Var;
        this.a = ju3Var;
    }

    @Override // lu3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        gmc.X(handler, new pe2(this, (byte) 28));
    }
}
