// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class p00 extends BroadcastReceiver {
    public final q74 a;
    public final xjb b;
    public final /* synthetic */ bj4 c;

    public p00(bj4 bj4Var, xjb xjbVar, q74 q74Var) {
        this.c = bj4Var;
        this.b = xjbVar;
        this.a = q74Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new f00(this, (byte) 2));
        }
    }
}
