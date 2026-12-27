// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qe4 extends Exception {
    public static final sq9 b;
    public final int a;

    static {
        j06 j06Var = new j06(4);
        j06Var.F("ERROR_CODE_FAILED_RUNTIME_CHECK", 1001);
        j06Var.F("ERROR_CODE_IO_UNSPECIFIED", 2000);
        j06Var.F("ERROR_CODE_IO_NETWORK_CONNECTION_FAILED", 2001);
        j06Var.F("ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT", 2002);
        j06Var.F("ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE", 2003);
        j06Var.F("ERROR_CODE_IO_BAD_HTTP_STATUS", 2004);
        j06Var.F("ERROR_CODE_IO_FILE_NOT_FOUND", 2005);
        j06Var.F("ERROR_CODE_IO_NO_PERMISSION", 2006);
        j06Var.F("ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED", 2007);
        j06Var.F("ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE", 2008);
        j06Var.F("ERROR_CODE_DECODER_INIT_FAILED", 3001);
        j06Var.F("ERROR_CODE_DECODING_FAILED", 3002);
        j06Var.F("ERROR_CODE_DECODING_FORMAT_UNSUPPORTED", 3003);
        j06Var.F("ERROR_CODE_ENCODER_INIT_FAILED", 4001);
        j06Var.F("ERROR_CODE_ENCODING_FAILED", 4002);
        j06Var.F("ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED", 4003);
        j06Var.F("ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED", 5001);
        j06Var.F("ERROR_CODE_AUDIO_PROCESSING_FAILED", 6001);
        j06Var.F("ERROR_CODE_MUXING_FAILED", 7001);
        j06Var.F("ERROR_CODE_MUXING_TIMEOUT", 7002);
        j06Var.F("ERROR_CODE_MUXING_APPEND", 7003);
        b = j06Var.E();
    }

    public qe4(String str, Throwable th, int i, int i2) {
        super(str, th);
        this.a = i;
        SystemClock.elapsedRealtime();
    }

    public static qe4 a(int i, Throwable th) {
        return new qe4("Asset loader error", th, i, 0);
    }

    public static qe4 b(e50 e50Var, String str) {
        StringBuilder p = g19.p("Audio error: ", str, ", audioFormat=");
        p.append(e50Var.a);
        return new qe4(p.toString(), e50Var, 6001, 0);
    }

    public static qe4 c(Exception exc, int i, x94 x94Var) {
        return new qe4("Codec exception: " + x94Var, exc, i, 0);
    }

    public static qe4 d(Exception exc) {
        return exc instanceof RuntimeException ? new qe4("Unexpected runtime error", exc, 1001, 0) : new qe4("Unexpected error", exc, 1000, 0);
    }

    public static qe4 e(ake akeVar) {
        return new qe4("Video frame processing error", akeVar, 5001, 0);
    }
}
