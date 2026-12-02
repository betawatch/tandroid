package org.webrtc;

import org.webrtc.AudioTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public class AudioTrack extends MediaStreamTrack {

    /* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
    interface Natives {
        void setVolume(long j, double d);
    }

    public AudioTrack(long j) {
        super(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setVolume$0(double d, long j) {
        AudioTrackJni.get().setVolume(j, d);
    }

    public long getNativeAudioTrack() {
        return getNativeMediaStreamTrack();
    }

    public void setVolume(final double d) {
        this.lifecycleLock.run(new NativeLifecycleLock.NativePointerRunnable() { // from class: m40
            @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
            public final void run(long j) {
                AudioTrack.lambda$setVolume$0(d, j);
            }
        });
    }
}
