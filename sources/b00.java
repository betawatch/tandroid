// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class b00 extends BroadcastReceiver {
    public final t74 a;
    public final amb b;
    public final /* synthetic */ wj4 c;

    public b00(wj4 wj4Var, amb ambVar, t74 t74Var) {
        this.c = wj4Var;
        this.b = ambVar;
        this.a = t74Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new rz(this, (byte) 2));
        }
    }
}
