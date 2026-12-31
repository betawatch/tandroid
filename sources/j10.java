// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class j10 extends BroadcastReceiver {
    public final y74 a;
    public final zjb b;
    public final /* synthetic */ gk4 c;

    public j10(gk4 gk4Var, zjb zjbVar, y74 y74Var) {
        this.c = gk4Var;
        this.b = zjbVar;
        this.a = y74Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new mz(this, (byte) 5));
        }
    }
}
