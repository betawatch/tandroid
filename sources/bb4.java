// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bb4 extends Exception {
    public static final nh9 b;
    public final int a;

    static {
        tu5 tu5Var = new tu5(4);
        tu5Var.E("ERROR_CODE_FAILED_RUNTIME_CHECK", 1001);
        tu5Var.E("ERROR_CODE_IO_UNSPECIFIED", 2000);
        tu5Var.E("ERROR_CODE_IO_NETWORK_CONNECTION_FAILED", 2001);
        tu5Var.E("ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT", 2002);
        tu5Var.E("ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE", 2003);
        tu5Var.E("ERROR_CODE_IO_BAD_HTTP_STATUS", 2004);
        tu5Var.E("ERROR_CODE_IO_FILE_NOT_FOUND", 2005);
        tu5Var.E("ERROR_CODE_IO_NO_PERMISSION", 2006);
        tu5Var.E("ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED", 2007);
        tu5Var.E("ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE", 2008);
        tu5Var.E("ERROR_CODE_DECODER_INIT_FAILED", 3001);
        tu5Var.E("ERROR_CODE_DECODING_FAILED", 3002);
        tu5Var.E("ERROR_CODE_DECODING_FORMAT_UNSUPPORTED", 3003);
        tu5Var.E("ERROR_CODE_ENCODER_INIT_FAILED", 4001);
        tu5Var.E("ERROR_CODE_ENCODING_FAILED", 4002);
        tu5Var.E("ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED", 4003);
        tu5Var.E("ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED", 5001);
        tu5Var.E("ERROR_CODE_AUDIO_PROCESSING_FAILED", 6001);
        tu5Var.E("ERROR_CODE_MUXING_FAILED", 7001);
        tu5Var.E("ERROR_CODE_MUXING_TIMEOUT", 7002);
        tu5Var.E("ERROR_CODE_MUXING_APPEND", 7003);
        b = tu5Var.D();
    }

    public bb4(String str, Throwable th, int i, int i2) {
        super(str, th);
        this.a = i;
        SystemClock.elapsedRealtime();
    }

    public static bb4 a(int i, Throwable th) {
        return new bb4("Asset loader error", th, i, 0);
    }

    public static bb4 b(p40 p40Var, String str) {
        StringBuilder p = vs8.p("Audio error: ", str, ", audioFormat=");
        p.append(p40Var.a);
        return new bb4(p.toString(), p40Var, 6001, 0);
    }

    public static bb4 c(Exception exc, int i, h64 h64Var) {
        return new bb4("Codec exception: " + h64Var, exc, i, 0);
    }

    public static bb4 d(Exception exc) {
        return exc instanceof RuntimeException ? new bb4("Unexpected runtime error", exc, 1001, 0) : new bb4("Unexpected error", exc, 1000, 0);
    }

    public static bb4 e(laf lafVar) {
        return new bb4("Video frame processing error", lafVar, 5001, 0);
    }
}
