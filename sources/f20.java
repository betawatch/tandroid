// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class f20 extends BroadcastReceiver {
    public final sd4 a;
    public final a0c b;
    public final /* synthetic */ tq4 c;

    public f20(tq4 tq4Var, a0c a0cVar, sd4 sd4Var) {
        this.c = tq4Var;
        this.b = a0cVar;
        this.a = sd4Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new h00(this, (byte) 5));
        }
    }
}
