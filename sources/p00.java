// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class p00 extends BroadcastReceiver {
    public final p84 a;
    public final tmb b;
    public final /* synthetic */ qk4 c;

    public p00(qk4 qk4Var, tmb tmbVar, p84 p84Var) {
        this.c = qk4Var;
        this.b = tmbVar;
        this.a = p84Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new f00(this, (byte) 2));
        }
    }
}
