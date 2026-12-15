// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class gi6 implements nt6, dz4, c47, t57, ew2, r57 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint f(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* bridge */ /* synthetic */ MediaRoute2Info g(Object obj) {
        return (MediaRoute2Info) obj;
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

    @Override // nt6
    public final int a(Object obj) {
        String str = ((ft6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // ew2
    public final void accept(Object obj) {
        ip8 ip8Var = (ip8) obj;
        switch (this.a) {
            case 20:
                ip8Var.C0();
                break;
            case 21:
                ip8Var.d0();
                break;
            case 22:
            default:
                ip8Var.I();
                break;
            case 23:
                ip8Var.E0();
                break;
            case 24:
                ip8Var.C();
                break;
        }
    }

    @Override // r57
    public final void b(ip8 ip8Var, a37 a37Var, List list) {
        switch (this.a) {
            case 28:
                ip8Var.w0(list);
                break;
            default:
                ip8Var.w0(list);
                break;
        }
    }

    @Override // c47
    public final void d(z27 z27Var, int i) {
        switch (this.a) {
            case 15:
                z27Var.getClass();
                break;
            case 16:
                z27Var.b(i);
                break;
            default:
                z27Var.getClass();
                break;
        }
    }

    @Override // t57
    public final Object k(d47 d47Var, a37 a37Var, int i) {
        switch (this.a) {
            case 18:
                d47Var.getClass();
                throw new ClassCastException();
            case 19:
                d47Var.getClass();
                throw new ClassCastException();
            case 22:
                return d47Var.m(a37Var);
            case 25:
                d47Var.getClass();
                throw new ClassCastException();
            default:
                suf sufVar = d47Var.e;
                d47Var.q(a37Var);
                sufVar.getClass();
                return nye.c(new mja(-6));
        }
    }

    @Override // dz4
    public final Object n(Object obj) {
        switch (this.a) {
            case 9:
                return new TLRPC.TL_messageEntityBold();
            case 10:
                return new TLRPC.TL_messageEntityItalic();
            case 11:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    public /* synthetic */ gi6(byte b) {
        this.a = b;
    }
}
