// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pz extends BroadcastReceiver {
    public final y64 a;
    public final ukb b;
    public final /* synthetic */ zi4 c;

    public pz(zi4 zi4Var, ukb ukbVar, y64 y64Var) {
        this.c = zi4Var;
        this.b = ukbVar;
        this.a = y64Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new oz(this, (byte) 0));
        }
    }
}
