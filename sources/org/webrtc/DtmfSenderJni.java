package org.webrtc;

import org.jni_zero.GEN_JNI;
import org.jni_zero.JniTestInstanceHolder;
import org.webrtc.DtmfSender;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public class DtmfSenderJni implements DtmfSender.Natives {
    private static JniTestInstanceHolder sOverride;

    public static DtmfSender.Natives get() {
        Object obj;
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        return (jniTestInstanceHolder == null || (obj = jniTestInstanceHolder.value) == null) ? new DtmfSenderJni() : (DtmfSender.Natives) obj;
    }

    public static void setInstanceForTesting(DtmfSender.Natives natives) {
        JniTestInstanceHolder jniTestInstanceHolder = sOverride;
        if (jniTestInstanceHolder == null) {
            jniTestInstanceHolder = JniTestInstanceHolder.create();
            sOverride = jniTestInstanceHolder;
        }
        jniTestInstanceHolder.value = natives;
    }

    @Override // org.webrtc.DtmfSender.Natives
    public boolean canInsertDtmf(long j) {
        return GEN_JNI.org_webrtc_DtmfSender_canInsertDtmf(j);
    }

    @Override // org.webrtc.DtmfSender.Natives
    public int duration(long j) {
        return GEN_JNI.org_webrtc_DtmfSender_duration(j);
    }

    @Override // org.webrtc.DtmfSender.Natives
    public boolean insertDtmf(long j, String str, int i, int i2) {
        return GEN_JNI.org_webrtc_DtmfSender_insertDtmf(j, str, i, i2);
    }

    @Override // org.webrtc.DtmfSender.Natives
    public int interToneGap(long j) {
        return GEN_JNI.org_webrtc_DtmfSender_interToneGap(j);
    }

    @Override // org.webrtc.DtmfSender.Natives
    public String tones(long j) {
        return (String) GEN_JNI.org_webrtc_DtmfSender_tones(j);
    }
}
