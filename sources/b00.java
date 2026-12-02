// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
