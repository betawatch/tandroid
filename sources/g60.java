// default package

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class g60 extends AudioTrack$StreamEventCallback {
    public final /* synthetic */ h60 a;

    public g60(h60 h60Var) {
        this.a = h60Var;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        this.a.c.i.e(-1, new fz((byte) 6));
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new fz((byte) 7));
    }

    public final void onTearDown(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new fz((byte) 6));
    }
}
