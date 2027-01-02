// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i10 extends BroadcastReceiver {
    public final g64 a;
    public final reb b;
    public final /* synthetic */ mi4 c;

    public i10(mi4 mi4Var, reb rebVar, g64 g64Var) {
        this.c = mi4Var;
        this.b = rebVar;
        this.a = g64Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new lz(this, (byte) 5));
        }
    }
}
