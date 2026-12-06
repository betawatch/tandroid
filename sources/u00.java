// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class u00 extends BroadcastReceiver {
    public final s84 a;
    public final oob b;
    public final /* synthetic */ dl4 c;

    public u00(dl4 dl4Var, oob oobVar, s84 s84Var) {
        this.c = dl4Var;
        this.b = oobVar;
        this.a = s84Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new k00(this, (byte) 2));
        }
    }
}
