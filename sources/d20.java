// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d20 extends BroadcastReceiver {
    public final md4 a;
    public final tzb b;
    public final /* synthetic */ lq4 c;

    public d20(lq4 lq4Var, tzb tzbVar, md4 md4Var) {
        this.c = lq4Var;
        this.b = tzbVar;
        this.a = md4Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new f00(this, (byte) 5));
        }
    }
}
