// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class o00 extends BroadcastReceiver {
    public final o84 a;
    public final tmb b;
    public final /* synthetic */ qk4 c;

    public o00(qk4 qk4Var, tmb tmbVar, o84 o84Var) {
        this.c = qk4Var;
        this.b = tmbVar;
        this.a = o84Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new e00(this, (byte) 2));
        }
    }
}
