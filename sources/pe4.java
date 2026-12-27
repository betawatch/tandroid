// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pe4 extends Exception {
    public static final tp9 b;
    public final int a;

    static {
        h06 h06Var = new h06(4);
        h06Var.F("ERROR_CODE_FAILED_RUNTIME_CHECK", 1001);
        h06Var.F("ERROR_CODE_IO_UNSPECIFIED", 2000);
        h06Var.F("ERROR_CODE_IO_NETWORK_CONNECTION_FAILED", 2001);
        h06Var.F("ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT", 2002);
        h06Var.F("ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE", 2003);
        h06Var.F("ERROR_CODE_IO_BAD_HTTP_STATUS", 2004);
        h06Var.F("ERROR_CODE_IO_FILE_NOT_FOUND", 2005);
        h06Var.F("ERROR_CODE_IO_NO_PERMISSION", 2006);
        h06Var.F("ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED", 2007);
        h06Var.F("ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE", 2008);
        h06Var.F("ERROR_CODE_DECODER_INIT_FAILED", 3001);
        h06Var.F("ERROR_CODE_DECODING_FAILED", 3002);
        h06Var.F("ERROR_CODE_DECODING_FORMAT_UNSUPPORTED", 3003);
        h06Var.F("ERROR_CODE_ENCODER_INIT_FAILED", 4001);
        h06Var.F("ERROR_CODE_ENCODING_FAILED", 4002);
        h06Var.F("ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED", 4003);
        h06Var.F("ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED", 5001);
        h06Var.F("ERROR_CODE_AUDIO_PROCESSING_FAILED", 6001);
        h06Var.F("ERROR_CODE_MUXING_FAILED", 7001);
        h06Var.F("ERROR_CODE_MUXING_TIMEOUT", 7002);
        h06Var.F("ERROR_CODE_MUXING_APPEND", 7003);
        b = h06Var.E();
    }

    public pe4(String str, Throwable th, int i, int i2) {
        super(str, th);
        this.a = i;
        SystemClock.elapsedRealtime();
    }

    public static pe4 a(int i, Throwable th) {
        return new pe4("Asset loader error", th, i, 0);
    }

    public static pe4 b(e50 e50Var, String str) {
        StringBuilder p = g09.p("Audio error: ", str, ", audioFormat=");
        p.append(e50Var.a);
        return new pe4(p.toString(), e50Var, 6001, 0);
    }

    public static pe4 c(Exception exc, int i, w94 w94Var) {
        return new pe4("Codec exception: " + w94Var, exc, i, 0);
    }

    public static pe4 d(Exception exc) {
        return exc instanceof RuntimeException ? new pe4("Unexpected runtime error", exc, 1001, 0) : new pe4("Unexpected error", exc, 1000, 0);
    }

    public static pe4 e(lie lieVar) {
        return new pe4("Video frame processing error", lieVar, 5001, 0);
    }
}
