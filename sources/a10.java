// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class a10 extends BroadcastReceiver {
    public final j94 a;
    public final ktb b;
    public final /* synthetic */ sl4 c;

    public a10(sl4 sl4Var, ktb ktbVar, j94 j94Var) {
        this.c = sl4Var;
        this.b = ktbVar;
        this.a = j94Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new vz(this, (byte) 3));
        }
    }
}
