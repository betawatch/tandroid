// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import java.io.IOException;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nn6 implements lz6, h35, v97, mb7, kx2 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint d(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* bridge */ /* synthetic */ MediaRoute2Info e(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static /* bridge */ /* synthetic */ MediaMetricsManager g(Object obj) {
        return (MediaMetricsManager) obj;
    }

    public static /* synthetic */ void h(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void k(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void o(String str) {
        throw new IOException(str);
    }

    @Override // lz6
    public final int a(Object obj) {
        String str = ((dz6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // kx2
    public final void accept(Object obj) {
        cw8 cw8Var = (cw8) obj;
        switch (this.a) {
            case 24:
                cw8Var.C0();
                break;
            case 25:
                cw8Var.d0();
                break;
            case 26:
            default:
                cw8Var.C();
                break;
            case 27:
                cw8Var.E0();
                break;
        }
    }

    @Override // v97
    public final void f(u87 u87Var, int i) {
        switch (this.a) {
            case 19:
                u87Var.getClass();
                break;
            case 20:
                u87Var.b(i);
                break;
            default:
                u87Var.getClass();
                break;
        }
    }

    @Override // mb7
    public final Object i(w97 w97Var, v87 v87Var, int i) {
        switch (this.a) {
            case 22:
                w97Var.getClass();
                throw new ClassCastException();
            case 23:
                w97Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                w97Var.getClass();
                throw new ClassCastException();
            case 26:
                return w97Var.m(v87Var);
        }
    }

    @Override // h35
    public final Object m(Object obj) {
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

    public /* synthetic */ nn6(byte b) {
        this.a = b;
    }
}
