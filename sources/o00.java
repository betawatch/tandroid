// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class o00 extends BroadcastReceiver {
    public final o84 a;
    public final tmb b;
    public final /* synthetic */ qk4 c;

    public o00(qk4 qk4Var, tmb tmbVar, o84 o84Var) {
        this.c = qk4Var;
        this.b = tmbVar;
        this.a = o84Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new e00(this, (byte) 2));
        }
    }
}
