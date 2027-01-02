// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j74 extends Exception {
    public static final ca9 b;
    public final int a;

    static {
        op5 op5Var = new op5(4, (byte) 6);
        op5Var.a0("ERROR_CODE_FAILED_RUNTIME_CHECK", 1001);
        op5Var.a0("ERROR_CODE_IO_UNSPECIFIED", 2000);
        op5Var.a0("ERROR_CODE_IO_NETWORK_CONNECTION_FAILED", 2001);
        op5Var.a0("ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT", 2002);
        op5Var.a0("ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE", 2003);
        op5Var.a0("ERROR_CODE_IO_BAD_HTTP_STATUS", 2004);
        op5Var.a0("ERROR_CODE_IO_FILE_NOT_FOUND", 2005);
        op5Var.a0("ERROR_CODE_IO_NO_PERMISSION", 2006);
        op5Var.a0("ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED", 2007);
        op5Var.a0("ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE", 2008);
        op5Var.a0("ERROR_CODE_DECODER_INIT_FAILED", 3001);
        op5Var.a0("ERROR_CODE_DECODING_FAILED", 3002);
        op5Var.a0("ERROR_CODE_DECODING_FORMAT_UNSUPPORTED", 3003);
        op5Var.a0("ERROR_CODE_ENCODER_INIT_FAILED", 4001);
        op5Var.a0("ERROR_CODE_ENCODING_FAILED", 4002);
        op5Var.a0("ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED", 4003);
        op5Var.a0("ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED", 5001);
        op5Var.a0("ERROR_CODE_AUDIO_PROCESSING_FAILED", 6001);
        op5Var.a0("ERROR_CODE_MUXING_FAILED", 7001);
        op5Var.a0("ERROR_CODE_MUXING_TIMEOUT", 7002);
        op5Var.a0("ERROR_CODE_MUXING_APPEND", 7003);
        b = op5Var.Y();
    }

    public j74(String str, Throwable th, int i, int i2) {
        super(str, th);
        this.a = i;
        SystemClock.elapsedRealtime();
    }

    public static j74 a(int i, Throwable th) {
        return new j74("Asset loader error", th, i, 0);
    }

    public static j74 b(j40 j40Var, String str) {
        StringBuilder p = qm8.p("Audio error: ", str, ", audioFormat=");
        p.append(j40Var.a);
        return new j74(p.toString(), j40Var, 6001, 0);
    }

    public static j74 c(Exception exc, int i, s24 s24Var) {
        return new j74("Codec exception: " + s24Var, exc, i, 0);
    }

    public static j74 d(Exception exc) {
        return exc instanceof RuntimeException ? new j74("Unexpected runtime error", exc, 1001, 0) : new j74("Unexpected error", exc, 1000, 0);
    }

    public static j74 e(kmf kmfVar) {
        return new j74("Video frame processing error", kmfVar, 5001, 0);
    }
}
