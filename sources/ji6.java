// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ji6 implements qt6, f05, c47, u57, nv2 {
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

    public static /* synthetic */ void i(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void l(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override // qt6
    public final int a(Object obj) {
        String str = ((it6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // nv2
    public final void accept(Object obj) {
        ap8 ap8Var = (ap8) obj;
        switch (this.a) {
            case 24:
                ap8Var.C0();
                break;
            case 25:
                ap8Var.d0();
                break;
            case 26:
            default:
                ap8Var.C();
                break;
            case 27:
                ap8Var.E0();
                break;
        }
    }

    @Override // c47
    public final void c(b37 b37Var, int i) {
        switch (this.a) {
            case 19:
                b37Var.getClass();
                break;
            case 20:
                b37Var.b(i);
                break;
            default:
                b37Var.getClass();
                break;
        }
    }

    @Override // u57
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        switch (this.a) {
            case 22:
                d47Var.getClass();
                throw new ClassCastException();
            case 23:
                d47Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                d47Var.getClass();
                throw new ClassCastException();
            case 26:
                return d47Var.m(c37Var);
        }
    }

    @Override // f05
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

    public /* synthetic */ ji6(byte b) {
        this.a = b;
    }
}
