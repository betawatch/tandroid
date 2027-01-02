// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ld6 implements uo6, wv4, fz6, x07, ct2 {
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

    public static /* synthetic */ void l(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void o(String str) {
        throw new IOException(str);
    }

    @Override // uo6
    public final int a(Object obj) {
        String str = ((mo6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // ct2
    public final void accept(Object obj) {
        ej8 ej8Var = (ej8) obj;
        switch (this.a) {
            case 24:
                ej8Var.C0();
                break;
            case 25:
                ej8Var.d0();
                break;
            case 26:
            default:
                ej8Var.C();
                break;
            case 27:
                ej8Var.E0();
                break;
        }
    }

    @Override // fz6
    public final void c(dy6 dy6Var, int i) {
        switch (this.a) {
            case 19:
                dy6Var.getClass();
                break;
            case 20:
                dy6Var.b(i);
                break;
            default:
                dy6Var.getClass();
                break;
        }
    }

    @Override // wv4
    public final Object j(Object obj) {
        switch (this.a) {
            case 13:
                return new bdc();
            case 14:
                return new mdc();
            case 15:
                return new sdc();
            default:
                return new tdc();
        }
    }

    @Override // x07
    public final Object k(gz6 gz6Var, ey6 ey6Var, int i) {
        switch (this.a) {
            case 22:
                gz6Var.getClass();
                throw new ClassCastException();
            case 23:
                gz6Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                gz6Var.getClass();
                throw new ClassCastException();
            case 26:
                return gz6Var.m(ey6Var);
        }
    }

    public /* synthetic */ ld6(byte b) {
        this.a = b;
    }
}
