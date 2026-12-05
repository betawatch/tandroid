// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p00 extends BroadcastReceiver {
    public final o84 a;
    public final gob b;
    public final /* synthetic */ bl4 c;

    public p00(bl4 bl4Var, gob gobVar, o84 o84Var) {
        this.c = bl4Var;
        this.b = gobVar;
        this.a = o84Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new f00(this, (byte) 2));
        }
    }
}
