package org.webrtc;

import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public class DtmfSender {
    private final NativeLifecycleLock lifecycleLock;

    /* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
    interface Natives {
        boolean canInsertDtmf(long j);

        int duration(long j);

        boolean insertDtmf(long j, String str, int i, int i2);

        int interToneGap(long j);

        String tones(long j);
    }

    public DtmfSender(long j) {
        this.lifecycleLock = new NativeLifecycleLock("DtmfSender", j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$canInsertDtmf$0(long j) {
        return Boolean.valueOf(DtmfSenderJni.get().canInsertDtmf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$duration$3(long j) {
        return Integer.valueOf(DtmfSenderJni.get().duration(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$insertDtmf$1(String str, int i, int i2, long j) {
        return Boolean.valueOf(DtmfSenderJni.get().insertDtmf(j, str, i, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$interToneGap$4(long j) {
        return Integer.valueOf(DtmfSenderJni.get().interToneGap(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$tones$2(long j) {
        return DtmfSenderJni.get().tones(j);
    }

    public boolean canInsertDtmf() {
        return ((Boolean) this.lifecycleLock.call(new jb3((byte) 27))).booleanValue();
    }

    public void dispose() {
        this.lifecycleLock.dispose(new dt3((byte) 0));
    }

    public int duration() {
        return ((Integer) this.lifecycleLock.call(new jb3((byte) 29))).intValue();
    }

    public boolean insertDtmf(String str, int i, int i2) {
        return ((Boolean) this.lifecycleLock.call((NativeLifecycleLock.NativePointerCallable) new et3(i, i2, str))).booleanValue();
    }

    public int interToneGap() {
        return ((Integer) this.lifecycleLock.call(new dt3((byte) 1))).intValue();
    }

    public String tones() {
        return (String) this.lifecycleLock.call(new jb3((byte) 28));
    }
}
