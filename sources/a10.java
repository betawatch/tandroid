// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class a10 extends BroadcastReceiver {
    public final j94 a;
    public final ktb b;
    public final /* synthetic */ sl4 c;

    public a10(sl4 sl4Var, ktb ktbVar, j94 j94Var) {
        this.c = sl4Var;
        this.b = ktbVar;
        this.a = j94Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new vz(this, (byte) 3));
        }
    }
}
