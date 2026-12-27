package org.webrtc;

import org.jni_zero.GEN_JNI;
import org.jni_zero.JniTestInstanceHolder;
import org.webrtc.Histogram;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
class HistogramJni implements Histogram.Natives {
    private static JniTestInstanceHolder sOverride;

    public static Histogram.Natives get() {
        Object obj;
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        return (jniTestInstanceHolder == null || (obj = jniTestInstanceHolder.value) == null) ? new HistogramJni() : (Histogram.Natives) obj;
    }

    public static void setInstanceForTesting(Histogram.Natives natives) {
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        if (jniTestInstanceHolder == null) {
            jniTestInstanceHolder = JniTestInstanceHolder.create();
            sOverride = jniTestInstanceHolder;
        }
        jniTestInstanceHolder.value = natives;
    }

    @Override // org.webrtc.Histogram.Natives
    public void addSample(long j, int i) {
        GEN_JNI.org_webrtc_Histogram_addSample(j, i);
    }

    @Override // org.webrtc.Histogram.Natives
    public long createCounts(String str, int i, int i2, int i3) {
        return GEN_JNI.org_webrtc_Histogram_createCounts(str, i, i2, i3);
    }

    @Override // org.webrtc.Histogram.Natives
    public long createEnumeration(String str, int i) {
        return GEN_JNI.org_webrtc_Histogram_createEnumeration(str, i);
    }
}
