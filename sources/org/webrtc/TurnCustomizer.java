package org.webrtc;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public class TurnCustomizer {
    private final NativeLifecycleLock lifecycleLock;

    /* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
    interface Natives {
        void freeTurnCustomizer(long j);
    }

    public TurnCustomizer(long j) {
        this.lifecycleLock = new NativeLifecycleLock("TurnCustomizer", j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dispose$0(long j) {
        TurnCustomizerJni.get().freeTurnCustomizer(j);
    }

    public void dispose() {
        this.lifecycleLock.dispose(new llb((byte) 25));
    }

    public long getNativeTurnCustomizer() {
        return this.lifecycleLock.getNativePointer();
    }
}
