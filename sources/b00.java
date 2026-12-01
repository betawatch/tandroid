// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class b00 extends BroadcastReceiver {
    public final u74 a;
    public final zlb b;
    public final /* synthetic */ wj4 c;

    public b00(wj4 wj4Var, zlb zlbVar, u74 u74Var) {
        this.c = wj4Var;
        this.b = zlbVar;
        this.a = u74Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new rz(this, (byte) 2));
        }
    }
}
