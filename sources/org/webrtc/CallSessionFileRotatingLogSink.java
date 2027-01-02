package org.webrtc;

import org.webrtc.Logging;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public class CallSessionFileRotatingLogSink {
    private final NativeLifecycleLock lifecycleLock;

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    interface Natives {
        long addSink(String str, int i, int i2);

        void deleteSink(long j);

        byte[] getLogData(String str);
    }

    public CallSessionFileRotatingLogSink(String str, int i, Logging.Severity severity) {
        if (str != null) {
            this.lifecycleLock = new NativeLifecycleLock("CallSessionFileRotatingLogSink", CallSessionFileRotatingLogSinkJni.get().addSink(str, i, severity.ordinal()));
        } else {
            ld6.l("dirPath may not be null.");
            throw null;
        }
    }

    public static byte[] getLogData(String str) {
        if (str != null) {
            return CallSessionFileRotatingLogSinkJni.get().getLogData(str);
        }
        ld6.l("dirPath may not be null.");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dispose$0(long j) {
        CallSessionFileRotatingLogSinkJni.get().deleteSink(j);
    }

    public void dispose() {
        this.lifecycleLock.dispose(new gn0((byte) 19));
    }
}
