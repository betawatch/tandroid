package org.webrtc;

import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public class RtpReceiver {
    private final MediaStreamTrack cachedTrack;
    final NativeLifecycleLock lifecycleLock;
    private long nativeObserver;

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    interface Natives {
        String getId(long j);

        RtpParameters getParameters(long j);

        long getTrack(long j);

        void setFrameDecryptor(long j, long j2);

        long setObserver(long j, Observer observer);

        void unsetObserver(long j, long j2);
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public interface Observer {
        void onFirstPacketReceived(MediaStreamTrack.MediaType mediaType);

        void onFirstPacketReceivedAfterReceptiveChange(MediaStreamTrack.MediaType mediaType);
    }

    public RtpReceiver(long j) {
        this.lifecycleLock = new NativeLifecycleLock("RtpReceiver", j);
        this.cachedTrack = MediaStreamTrack.createMediaStreamTrack(RtpReceiverJni.get().getTrack(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$SetObserver$3(long j) {
        if (this.nativeObserver != 0) {
            RtpReceiverJni.get().unsetObserver(j, this.nativeObserver);
            this.nativeObserver = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$SetObserver$4(Observer observer, long j) {
        if (this.nativeObserver != 0) {
            RtpReceiverJni.get().unsetObserver(j, this.nativeObserver);
        }
        this.nativeObserver = RtpReceiverJni.get().setObserver(j, observer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispose$2(long j) {
        this.cachedTrack.dispose();
        if (this.nativeObserver != 0) {
            RtpReceiverJni.get().unsetObserver(j, this.nativeObserver);
            this.nativeObserver = 0L;
        }
        JniCommon.nativeReleaseRef(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ RtpParameters lambda$getParameters$0(long j) {
        return RtpReceiverJni.get().getParameters(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$id$1(long j) {
        return RtpReceiverJni.get().getId(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setFrameDecryptor$5(FrameDecryptor frameDecryptor, long j) {
        RtpReceiverJni.get().setFrameDecryptor(j, frameDecryptor.getNativeFrameDecryptor());
    }

    public void SetObserver(Observer observer) {
        NativeLifecycleLock nativeLifecycleLock = this.lifecycleLock;
        if (observer == null) {
            nativeLifecycleLock.runIfAlive(new f8a(this));
        } else {
            nativeLifecycleLock.run(new g8a((Object) this, (Object) observer, (byte) 0));
        }
    }

    public void dispose() {
        this.lifecycleLock.dispose(new f8a(this));
    }

    public long getNativeRtpReceiver() {
        return this.lifecycleLock.getNativePointer();
    }

    public RtpParameters getParameters() {
        return (RtpParameters) this.lifecycleLock.call(new xt9((byte) 10));
    }

    public String id() {
        return (String) this.lifecycleLock.call(new xt9((byte) 11));
    }

    public void setFrameDecryptor(FrameDecryptor frameDecryptor) {
        this.lifecycleLock.run(new dp9((Object) frameDecryptor, (byte) 17));
    }

    public MediaStreamTrack track() {
        return this.cachedTrack;
    }
}
