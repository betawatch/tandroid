package org.webrtc;

import org.webrtc.Logging;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public class CallSessionFileRotatingLogSink {
    private final NativeLifecycleLock lifecycleLock;

    /* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
    interface Natives {
        long addSink(String str, int i, int i2);

        void deleteSink(long j);

        byte[] getLogData(String str);
    }

    public CallSessionFileRotatingLogSink(String str, int i, Logging.Severity severity) {
        if (str != null) {
            this.lifecycleLock = new NativeLifecycleLock("CallSessionFileRotatingLogSink", CallSessionFileRotatingLogSinkJni.get().addSink(str, i, severity.ordinal()));
        } else {
            te6.i("dirPath may not be null.");
            throw null;
        }
    }

    public static byte[] getLogData(String str) {
        if (str != null) {
            return CallSessionFileRotatingLogSinkJni.get().getLogData(str);
        }
        te6.i("dirPath may not be null.");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dispose$0(long j) {
        CallSessionFileRotatingLogSinkJni.get().deleteSink(j);
    }

    public void dispose() {
        this.lifecycleLock.dispose(new cn0((byte) 17));
    }
}
