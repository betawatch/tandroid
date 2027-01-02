// default package

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f60 extends AudioTrack$StreamEventCallback {
    public final /* synthetic */ g60 a;

    public f60(g60 g60Var) {
        this.a = g60Var;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        this.a.c.i.e(-1, new ez((byte) 6));
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new ez((byte) 7));
    }

    public final void onTearDown(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new ez((byte) 6));
    }
}
