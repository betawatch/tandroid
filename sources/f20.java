// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class f20 extends BroadcastReceiver {
    public final ud4 a;
    public final h1c b;
    public final /* synthetic */ vq4 c;

    public f20(vq4 vq4Var, h1c h1cVar, ud4 ud4Var) {
        this.c = vq4Var;
        this.b = h1cVar;
        this.a = ud4Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new h00(this, (byte) 5));
        }
    }
}
