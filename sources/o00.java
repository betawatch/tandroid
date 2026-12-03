// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class o00 extends BroadcastReceiver {
    public final o84 a;
    public final smb b;
    public final /* synthetic */ pk4 c;

    public o00(pk4 pk4Var, smb smbVar, o84 o84Var) {
        this.c = pk4Var;
        this.b = smbVar;
        this.a = o84Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new e00(this, (byte) 2));
        }
    }
}
