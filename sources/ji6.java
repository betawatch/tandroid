// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ji6 implements qt6, gz4, f47, w57, ew2, u57 {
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

    @Override // qt6
    public final int a(Object obj) {
        String str = ((it6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // ew2
    public final void accept(Object obj) {
        lp8 lp8Var = (lp8) obj;
        switch (this.a) {
            case 20:
                lp8Var.C0();
                break;
            case 21:
                lp8Var.d0();
                break;
            case 22:
            default:
                lp8Var.I();
                break;
            case 23:
                lp8Var.E0();
                break;
            case 24:
                lp8Var.C();
                break;
        }
    }

    @Override // u57
    public final void b(lp8 lp8Var, d37 d37Var, List list) {
        switch (this.a) {
            case 28:
                lp8Var.w0(list);
                break;
            default:
                lp8Var.w0(list);
                break;
        }
    }

    @Override // f47
    public final void d(c37 c37Var, int i) {
        switch (this.a) {
            case 15:
                c37Var.getClass();
                break;
            case 16:
                c37Var.b(i);
                break;
            default:
                c37Var.getClass();
                break;
        }
    }

    @Override // w57
    public final Object k(g47 g47Var, d37 d37Var, int i) {
        switch (this.a) {
            case 18:
                g47Var.getClass();
                throw new ClassCastException();
            case 19:
                g47Var.getClass();
                throw new ClassCastException();
            case 22:
                return g47Var.m(d37Var);
            case 25:
                g47Var.getClass();
                throw new ClassCastException();
            default:
                wuf wufVar = g47Var.e;
                g47Var.q(d37Var);
                wufVar.getClass();
                return rye.c(new pja(-6));
        }
    }

    @Override // gz4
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

    public /* synthetic */ ji6(byte b) {
        this.a = b;
    }
}
