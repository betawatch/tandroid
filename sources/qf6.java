// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import java.io.IOException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class qf6 implements ar6, qx4, m17, f37, zt2 {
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

    @Override // ar6
    public final int a(Object obj) {
        String str = ((sq6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // zt2
    public final void accept(Object obj) {
        yl8 yl8Var = (yl8) obj;
        switch (this.a) {
            case 24:
                yl8Var.C0();
                break;
            case 25:
                yl8Var.d0();
                break;
            case 26:
            default:
                yl8Var.C();
                break;
            case 27:
                yl8Var.E0();
                break;
        }
    }

    @Override // m17
    public final void c(k07 k07Var, int i) {
        switch (this.a) {
            case 19:
                k07Var.getClass();
                break;
            case 20:
                k07Var.b(i);
                break;
            default:
                k07Var.getClass();
                break;
        }
    }

    @Override // qx4
    public final Object k(Object obj) {
        switch (this.a) {
            case 13:
                return new jec();
            case 14:
                return new uec();
            case 15:
                return new zec();
            default:
                return new afc();
        }
    }

    @Override // f37
    public final Object m(n17 n17Var, l07 l07Var, int i) {
        switch (this.a) {
            case 22:
                n17Var.getClass();
                throw new ClassCastException();
            case 23:
                n17Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                n17Var.getClass();
                throw new ClassCastException();
            case 26:
                return n17Var.m(l07Var);
        }
    }

    public /* synthetic */ qf6(byte b) {
        this.a = b;
    }
}
