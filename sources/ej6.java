// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import java.io.IOException;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ej6 implements xu6, g05, k57, c77, ov2 {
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

    public static /* synthetic */ void n(String str) {
        throw new IOException(str);
    }

    @Override // xu6
    public final int a(Object obj) {
        String str = ((pu6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // ov2
    public final void accept(Object obj) {
        sq8 sq8Var = (sq8) obj;
        switch (this.a) {
            case 24:
                sq8Var.C0();
                break;
            case 25:
                sq8Var.d0();
                break;
            case 26:
            default:
                sq8Var.C();
                break;
            case 27:
                sq8Var.E0();
                break;
        }
    }

    @Override // k57
    public final void c(i47 i47Var, int i) {
        switch (this.a) {
            case 19:
                i47Var.getClass();
                break;
            case 20:
                i47Var.b(i);
                break;
            default:
                i47Var.getClass();
                break;
        }
    }

    @Override // g05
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

    @Override // c77
    public final Object o(l57 l57Var, j47 j47Var, int i) {
        switch (this.a) {
            case 22:
                l57Var.getClass();
                throw new ClassCastException();
            case 23:
                l57Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                l57Var.getClass();
                throw new ClassCastException();
            case 26:
                return l57Var.m(j47Var);
        }
    }

    public /* synthetic */ ej6(byte b) {
        this.a = b;
    }
}
