// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class to6 implements h07, j45, sa7, kc7, ly2 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint d(Object obj) {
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

    public static /* synthetic */ void k(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override // h07
    public final int a(Object obj) {
        String str = ((zz6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // ly2
    public final void accept(Object obj) {
        pw8 pw8Var = (pw8) obj;
        switch (this.a) {
            case 24:
                pw8Var.C0();
                break;
            case 25:
                pw8Var.d0();
                break;
            case 26:
            default:
                pw8Var.C();
                break;
            case 27:
                pw8Var.E0();
                break;
        }
    }

    @Override // sa7
    public final void e(r97 r97Var, int i) {
        switch (this.a) {
            case 19:
                r97Var.getClass();
                break;
            case 20:
                r97Var.b(i);
                break;
            default:
                r97Var.getClass();
                break;
        }
    }

    @Override // kc7
    public final Object j(ta7 ta7Var, s97 s97Var, int i) {
        switch (this.a) {
            case 22:
                ta7Var.getClass();
                throw new ClassCastException();
            case 23:
                ta7Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                ta7Var.getClass();
                throw new ClassCastException();
            case 26:
                return ta7Var.m(s97Var);
        }
    }

    @Override // j45
    public final Object l(Object obj) {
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

    public /* synthetic */ to6(byte b) {
        this.a = b;
    }
}
