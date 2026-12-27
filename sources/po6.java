// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import java.io.IOException;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class po6 implements o07, g45, za7, rc7, fy2 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint e(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* bridge */ /* synthetic */ MediaRoute2Info f(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static /* bridge */ /* synthetic */ MediaMetricsManager g(Object obj) {
        return (MediaMetricsManager) obj;
    }

    public static /* synthetic */ void h(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void j(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void o(String str) {
        throw new IOException(str);
    }

    @Override // o07
    public final int a(Object obj) {
        String str = ((g07) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // fy2
    public final void accept(Object obj) {
        kx8 kx8Var = (kx8) obj;
        switch (this.a) {
            case 24:
                kx8Var.C0();
                break;
            case 25:
                kx8Var.d0();
                break;
            case 26:
            default:
                kx8Var.C();
                break;
            case 27:
                kx8Var.E0();
                break;
        }
    }

    @Override // za7
    public final void d(y97 y97Var, int i) {
        switch (this.a) {
            case 19:
                y97Var.getClass();
                break;
            case 20:
                y97Var.b(i);
                break;
            default:
                y97Var.getClass();
                break;
        }
    }

    @Override // g45
    public final Object k(Object obj) {
        switch (this.a) {
            case 13:
                return new TLRPC.TL_messageEntityBold();
            case 14:
                return new TLRPC.TL_messageEntityItalic();
            case 15:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    @Override // rc7
    public final Object l(ab7 ab7Var, z97 z97Var, int i) {
        switch (this.a) {
            case 22:
                ab7Var.getClass();
                throw new ClassCastException();
            case 23:
                ab7Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                ab7Var.getClass();
                throw new ClassCastException();
            case 26:
                return ab7Var.m(z97Var);
        }
    }

    public /* synthetic */ po6(byte b) {
        this.a = b;
    }
}
