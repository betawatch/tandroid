// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hi6 implements ot6, ez4, d47, u57, ew2, s57 {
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

    @Override // ot6
    public final int a(Object obj) {
        String str = ((gt6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // ew2
    public final void accept(Object obj) {
        jp8 jp8Var = (jp8) obj;
        switch (this.a) {
            case 20:
                jp8Var.C0();
                break;
            case 21:
                jp8Var.d0();
                break;
            case 22:
            default:
                jp8Var.I();
                break;
            case 23:
                jp8Var.E0();
                break;
            case 24:
                jp8Var.C();
                break;
        }
    }

    @Override // s57
    public final void b(jp8 jp8Var, b37 b37Var, List list) {
        switch (this.a) {
            case 28:
                jp8Var.w0(list);
                break;
            default:
                jp8Var.w0(list);
                break;
        }
    }

    @Override // d47
    public final void d(a37 a37Var, int i) {
        switch (this.a) {
            case 15:
                a37Var.getClass();
                break;
            case 16:
                a37Var.b(i);
                break;
            default:
                a37Var.getClass();
                break;
        }
    }

    @Override // u57
    public final Object k(e47 e47Var, b37 b37Var, int i) {
        switch (this.a) {
            case 18:
                e47Var.getClass();
                throw new ClassCastException();
            case 19:
                e47Var.getClass();
                throw new ClassCastException();
            case 22:
                return e47Var.m(b37Var);
            case 25:
                e47Var.getClass();
                throw new ClassCastException();
            default:
                uuf uufVar = e47Var.e;
                e47Var.q(b37Var);
                uufVar.getClass();
                return pye.c(new nja(-6));
        }
    }

    @Override // ez4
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

    public /* synthetic */ hi6(byte b) {
        this.a = b;
    }
}
