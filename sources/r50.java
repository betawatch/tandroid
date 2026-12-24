// default package

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class r50 extends AudioTrack$StreamEventCallback {
    public final /* synthetic */ s50 a;

    public r50(s50 s50Var) {
        this.a = s50Var;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        this.a.c.i.e(-1, new sz((byte) 5));
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new sz((byte) 6));
    }

    public final void onTearDown(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new sz((byte) 5));
    }
}
