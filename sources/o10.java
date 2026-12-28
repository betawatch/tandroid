// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class o10 extends BroadcastReceiver {
    public final y94 a;
    public final cpb b;
    public final /* synthetic */ sm4 c;

    public o10(sm4 sm4Var, cpb cpbVar, y94 y94Var) {
        this.c = sm4Var;
        this.b = cpbVar;
        this.a = y94Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new qz(this, (byte) 5));
        }
    }
}
