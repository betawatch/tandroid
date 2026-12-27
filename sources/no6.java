// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class no6 implements a07, f45, la7, dc7, ey2 {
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

    @Override // a07
    public final int a(Object obj) {
        String str = ((sz6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // ey2
    public final void accept(Object obj) {
        kw8 kw8Var = (kw8) obj;
        switch (this.a) {
            case 24:
                kw8Var.C0();
                break;
            case 25:
                kw8Var.d0();
                break;
            case 26:
            default:
                kw8Var.C();
                break;
            case 27:
                kw8Var.E0();
                break;
        }
    }

    @Override // la7
    public final void d(k97 k97Var, int i) {
        switch (this.a) {
            case 19:
                k97Var.getClass();
                break;
            case 20:
                k97Var.b(i);
                break;
            default:
                k97Var.getClass();
                break;
        }
    }

    @Override // f45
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

    @Override // dc7
    public final Object m(ma7 ma7Var, l97 l97Var, int i) {
        switch (this.a) {
            case 22:
                ma7Var.getClass();
                throw new ClassCastException();
            case 23:
                ma7Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                ma7Var.getClass();
                throw new ClassCastException();
            case 26:
                return ma7Var.m(l97Var);
        }
    }

    public /* synthetic */ no6(byte b) {
        this.a = b;
    }
}
