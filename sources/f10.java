// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f10 extends BroadcastReceiver {
    public final pc4 a;
    public final fzb b;
    public final /* synthetic */ pp4 c;

    public f10(pp4 pp4Var, fzb fzbVar, pc4 pc4Var) {
        this.c = pp4Var;
        this.b = fzbVar;
        this.a = pc4Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new a00(this, (byte) 3));
        }
    }
}
