// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class r45 implements j45 {
    public final /* synthetic */ wn5 a;

    public r45(wn5 wn5Var) {
        this.a = wn5Var;
    }

    @Override // j45
    public final void onConnected(Bundle bundle) {
        zh6 zh6Var = (zh6) this.a;
        zh6Var.M = true;
        try {
            ((uo3) a.i()).checkLocationSettings(zh6Var.O, new sh6(zh6Var, (byte) 1));
        } catch (Throwable th) {
            if4.g(th, true);
        }
    }

    @Override // j45
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
