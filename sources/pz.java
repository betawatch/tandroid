// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pz extends BroadcastReceiver {
    public final w64 a;
    public final njb b;
    public final /* synthetic */ si4 c;

    public pz(si4 si4Var, njb njbVar, w64 w64Var) {
        this.c = si4Var;
        this.b = njbVar;
        this.a = w64Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new oz(this, (byte) 0));
        }
    }
}
