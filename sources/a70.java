// default package

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a70 extends AudioTrack$StreamEventCallback {
    public final /* synthetic */ b70 a;

    public a70(b70 b70Var) {
        this.a = b70Var;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        this.a.c.i.e(-1, new yz((byte) 6));
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new yz((byte) 7));
    }

    public final void onTearDown(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new yz((byte) 6));
    }
}
