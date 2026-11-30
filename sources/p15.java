// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class p15 implements h15 {
    public final /* synthetic */ mk5 a;

    public p15(mk5 mk5Var) {
        this.a = mk5Var;
    }

    @Override // h15
    public final void onConnected(Bundle bundle) {
        me6 me6Var = (me6) this.a;
        me6Var.M = true;
        try {
            ((zm3) a.i()).checkLocationSettings(me6Var.O, new fe6(me6Var, (byte) 1));
        } catch (Throwable th) {
            yc4.g(th, true);
        }
    }

    @Override // h15
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
